import { useEffect, useMemo, useRef, useState } from 'react';

const ORIENTATIONS = ['N', 'E', 'S', 'W'];
const COMMANDS_HINT = 'L=Tourner gauche, R=Tourner droite, M=Avancer, B=Reculer';
const MODE_LABELS = {
  basic: 'Basique (sequentiel)',
  concurrent: 'Concurrent (multidrone)',
  network: 'Reseau (client/serveur simule)'
};
const ORIENTATION_SYMBOL = {
  N: '↑',
  E: '→',
  S: '↓',
  W: '←'
};
const ORIENTATION_TEXT = {
  N: 'Nord',
  E: 'Est',
  S: 'Sud',
  W: 'Ouest'
};

const DEFAULT_DRONES = [
  { id: 0, x: 0, y: 5, orientation: 'N', commands: 'LMLMLMLMM', color: '#ff6b35' },
  { id: 1, x: 5, y: 0, orientation: 'S', commands: 'MMRMMRMRRM', color: '#26c6da' }
];

function App() {
  const [mapWidth, setMapWidth] = useState(20);
  const [mapHeight, setMapHeight] = useState(20);
  const [obstacleDensity, setObstacleDensity] = useState(15);
  const [mode, setMode] = useState('basic');
  const [speed, setSpeed] = useState(180);
  const [drones, setDrones] = useState(DEFAULT_DRONES);
  const [frames, setFrames] = useState(() => [{ drones: cloneDrones(DEFAULT_DRONES), activeDroneId: null, tick: 0 }]);
  const [obstacles, setObstacles] = useState(() => generateObstacles(20, 20, 15, DEFAULT_DRONES));
  const [currentFrame, setCurrentFrame] = useState(0);
  const [isPlaying, setIsPlaying] = useState(false);
    const [isLoading, setIsLoading] = useState(false);
  const [logs, setLogs] = useState(['Bienvenue dans Drone Simulator Studio.']);

  const timerRef = useRef(null);

  const current = frames[currentFrame] ?? frames[0];
  const displayedDrones = current?.drones ?? drones;

  const trailByDrone = useMemo(() => {
    const trail = new Map();
    for (let i = 0; i <= currentFrame; i += 1) {
      const frame = frames[i];
      if (!frame) continue;
      frame.drones.forEach((dr) => {
        if (!trail.has(dr.id)) trail.set(dr.id, []);
        trail.get(dr.id).push({ x: dr.x, y: dr.y });
      });
    }
    return trail;
  }, [frames, currentFrame]);

  // Synchroniser la frame 0 avec l'état des drones quand on les édite
  useEffect(() => {
    if (!isPlaying && currentFrame === 0) {
      setFrames([{ drones: cloneDrones(drones), activeDroneId: null, tick: 0 }]);
    }
  }, [drones, isPlaying, currentFrame]);

  useEffect(() => {
    if (!isPlaying) {
      if (timerRef.current) {
        clearInterval(timerRef.current);
        timerRef.current = null;
      }
      return;
    }

    timerRef.current = setInterval(() => {
      setCurrentFrame((prev) => {
        if (prev >= frames.length - 1) {
          setIsPlaying(false);
          return prev;
        }
        return prev + 1;
      });
    }, speed);

    return () => {
      if (timerRef.current) {
        clearInterval(timerRef.current);
        timerRef.current = null;
      }
    };
  }, [isPlaying, speed, frames.length]);

  function runSimulation() {
    const validation = validateDrones(drones, mapWidth, mapHeight);
    if (!validation.ok) {
      setLogs((prev) => [`Erreur: ${validation.message}`, ...prev].slice(0, 16));
      return;
    }

      setIsLoading(true);
      setLogs((prev) => ['Appel API... POST /api/simulate', ...prev].slice(0, 16));

      const request = {
        mapWidth,
        mapHeight,
        mode,
        obstacleDensity,
        drones: drones.map((dr) => ({
          id: dr.id,
          x: dr.x,
          y: dr.y,
          orientation: dr.orientation,
          commands: dr.commands.toUpperCase()
        }))
      };

      fetch('http://localhost:8080/api/simulate', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(request)
      })
        .then((res) => {
          if (!res.ok) throw new Error(`HTTP ${res.status}`);
          return res.json();
        })
        .then((data) => {
          if (!data.success) {
            throw new Error(data.error || 'Simulation failed');
          }

          const uiFrames = data.frames.map((frame) => ({
            drones: frame.drones.map((dr) => ({
              id: dr.id,
              x: dr.x,
              y: dr.y,
              orientation: dr.orientation,
              commands: dr.commands,
              color: drones.find((d) => d.id === dr.id)?.color || randomColor(dr.id)
            })),
            activeDroneId: frame.activeDroneId,
            tick: frame.tick
          }));

          setFrames(uiFrames);
          setCurrentFrame(0);
          setIsPlaying(true);
          setLogs((prev) => ['Simulation reussie!', ...data.logs.reverse().slice(0, 14), ...prev].slice(0, 16));
        })
        .catch((err) => {
          setLogs((prev) =>
            [
              `Erreur API: ${err.message}`,
              'Assurez-vous que le backend Java tourne sur http://localhost:8080',
              ...prev
            ].slice(0, 16)
          );
        })
        .finally(() => {
          setIsLoading(false);
        });
  }

  function resetSimulation() {
    const clean = cloneDrones(drones);
    setFrames([{ drones: clean, activeDroneId: null, tick: 0 }]);
    setCurrentFrame(0);
    setIsPlaying(false);
    setLogs((prev) => ['Simulation reinitialisee.', ...prev].slice(0, 16));
  }

  function randomizeObstacles() {
    const fresh = generateObstacles(mapWidth, mapHeight, obstacleDensity, drones);
    setObstacles(fresh);
    setLogs((prev) => ['Nouveaux obstacles generes.', ...prev].slice(0, 16));
  }

  function addDrone() {
    const id = drones.length ? Math.max(...drones.map((d) => d.id)) + 1 : 0;
    const color = randomColor(id);
    const candidate = { id, x: 0, y: 0, orientation: 'N', commands: 'MMRMM', color };
    setDrones((prev) => [...prev, candidate]);
    setLogs((prev) => [`Drone ${id} ajoute.`, ...prev].slice(0, 16));
  }

  function removeDrone(id) {
    setDrones((prev) => prev.filter((dr) => dr.id !== id));
    setLogs((prev) => [`Drone ${id} supprime.`, ...prev].slice(0, 16));
  }

  function updateDrone(id, patch) {
    setDrones((prev) => prev.map((dr) => (dr.id === id ? { ...dr, ...patch } : dr)));
  }

  function stepForward() {
    setCurrentFrame((prev) => Math.min(prev + 1, frames.length - 1));
  }

  function stepBack() {
    setCurrentFrame((prev) => Math.max(prev - 1, 0));
  }

  return (
    <div className="app-shell">
      <div className="ambient-glow" />
      <header className="hero">
        <div>
          <p className="eyebrow">Drone Simulator Studio</p>
          <h1>Interface creative pour piloter et visualiser ta flotte</h1>
          <p className="subtitle">
            Visualise les trajectoires en temps reel, choisis le mode, et controle les drones sans lire des symboles
            ambigus.
          </p>
        </div>
        <div className="mode-switcher">
          {Object.entries(MODE_LABELS).map(([value, label]) => (
            <button
              key={value}
              className={mode === value ? 'chip active' : 'chip'}
              onClick={() => setMode(value)}
              type="button"
            >
              {label}
            </button>
          ))}
        </div>
      </header>

      <main className="layout-grid">
        <section className="panel controls">
          <h2>Command Center</h2>
          <div className="field-grid">
            <label>
              Largeur
              <input type="number" min="5" max="40" value={mapWidth} onChange={(e) => setMapWidth(intVal(e, 20))} />
            </label>
            <label>
              Hauteur
              <input type="number" min="5" max="40" value={mapHeight} onChange={(e) => setMapHeight(intVal(e, 20))} />
            </label>
            <label>
              Obstacles: {obstacleDensity}%
              <input
                type="range"
                min="0"
                max="45"
                value={obstacleDensity}
                onChange={(e) => setObstacleDensity(intVal(e, 15))}
              />
            </label>
            <label>
              Vitesse animation: {speed}ms
              <input type="range" min="60" max="800" step="20" value={speed} onChange={(e) => setSpeed(intVal(e, 180))} />
            </label>
          </div>

          <div className="action-row">
            <button className="btn primary" type="button" onClick={runSimulation}>Lancer simulation</button>
              <button className="btn" type="button" onClick={() => setIsPlaying((p) => !p)} disabled={isLoading}>{isPlaying ? 'Pause' : 'Play'}</button>
            <button className="btn" type="button" onClick={resetSimulation}>Reset</button>
            <button className="btn" type="button" onClick={randomizeObstacles}>Regenerer obstacles</button>
          </div>

          <div className="action-row compact">
            <button className="btn" type="button" onClick={stepBack}>Step -</button>
            <button className="btn" type="button" onClick={stepForward}>Step +</button>
            <span>
              Frame {currentFrame + 1}/{frames.length}
            </span>
          </div>

          <p className="helper">{COMMANDS_HINT}</p>
        </section>

        <section className="panel map-panel">
          <h2>Live Map</h2>
          <div className="legend">
            {ORIENTATIONS.map((o) => (
              <div key={o} className="legend-item">
                <span className="legend-symbol">{ORIENTATION_SYMBOL[o]}</span>
                <span>
                  {o} = {ORIENTATION_TEXT[o]}
                </span>
              </div>
            ))}
            <div className="legend-item">
              <span className="legend-obstacle">#</span>
              <span>Obstacle</span>
            </div>
          </div>

          <Grid
            width={mapWidth}
            height={mapHeight}
            obstacles={obstacles}
            drones={displayedDrones}
            trails={trailByDrone}
            activeDroneId={current?.activeDroneId ?? null}
          />
        </section>

        <section className="panel drone-manager">
          <div className="manager-head">
            <h2>Gestion des drones</h2>
            <button className="btn primary" type="button" onClick={addDrone}>Ajouter drone</button>
          </div>

          <div className="drone-list">
            {drones.map((dr) => (
              <article key={dr.id} className="drone-card">
                <div className="drone-head">
                  <span className="swatch" style={{ background: dr.color }} />
                  <h3>Drone {dr.id}</h3>
                  <button className="delete" type="button" onClick={() => removeDrone(dr.id)}>Supprimer</button>
                </div>
                <div className="row-grid">
                  <label>
                    X
                    <input
                      type="number"
                      min="0"
                      max={Math.max(0, mapWidth - 1)}
                      value={dr.x}
                      onChange={(e) => updateDrone(dr.id, { x: clamp(intVal(e, dr.x), 0, mapWidth - 1) })}
                    />
                  </label>
                  <label>
                    Y
                    <input
                      type="number"
                      min="0"
                      max={Math.max(0, mapHeight - 1)}
                      value={dr.y}
                      onChange={(e) => updateDrone(dr.id, { y: clamp(intVal(e, dr.y), 0, mapHeight - 1) })}
                    />
                  </label>
                  <label>
                    Orientation
                    <select value={dr.orientation} onChange={(e) => updateDrone(dr.id, { orientation: e.target.value })}>
                      {ORIENTATIONS.map((o) => (
                        <option key={o} value={o}>
                          {o} - {ORIENTATION_TEXT[o]}
                        </option>
                      ))}
                    </select>
                  </label>
                </div>
                <label>
                  Commandes
                  <input
                    type="text"
                    value={dr.commands}
                    onChange={(e) => updateDrone(dr.id, { commands: sanitizeCommands(e.target.value) })}
                    placeholder="Ex: LMLMLMLMM"
                  />
                </label>
              </article>
            ))}
          </div>
        </section>

        <section className="panel logs">
          <h2>Journal simulation</h2>
          <ul>
            {logs.map((line, idx) => (
              <li key={`${line}-${idx}`}>{line}</li>
            ))}
          </ul>
        </section>
      </main>
    </div>
  );
}

function Grid({ width, height, obstacles, drones, trails, activeDroneId }) {
  const cells = [];
  const droneByCell = new Map();
  drones.forEach((dr) => {
    droneByCell.set(`${dr.x},${dr.y}`, dr);
  });

  const trailByCell = new Map();
  trails.forEach((points, droneId) => {
    points.forEach((p, idx) => {
      const key = `${p.x},${p.y}`;
      if (!trailByCell.has(key)) trailByCell.set(key, []);
      trailByCell.get(key).push({ droneId, age: points.length - idx });
    });
  });

  for (let y = 0; y < height; y += 1) {
    for (let x = 0; x < width; x += 1) {
      const key = `${x},${y}`;
      const hasObstacle = obstacles.has(key);
      const drone = droneByCell.get(key);
      const trailsOnCell = trailByCell.get(key) ?? [];

      cells.push(
        <div className={`cell ${hasObstacle ? 'obstacle' : ''}`} key={key}>
          {!hasObstacle && trailsOnCell.length > 0 && (
            <span
              className="trail"
              style={{ opacity: Math.min(0.7, 0.12 * trailsOnCell.length) }}
              aria-hidden="true"
            />
          )}
          {drone && (
            <span
              className={drone.id === activeDroneId ? 'drone active' : 'drone'}
              style={{ color: drone.color }}
              title={`Drone ${drone.id}: ${drone.orientation}`}
            >
              {ORIENTATION_SYMBOL[drone.orientation]}
            </span>
          )}
        </div>
      );
    }
  }

  return (
    <div className="map-frame">
      <div className="grid" style={{ gridTemplateColumns: `repeat(${width}, minmax(0, 1fr))` }}>
        {cells}
      </div>
    </div>
  );
}

function simulate(mode, initialDrones, width, height, obstacles) {
  const drones = cloneDrones(initialDrones);
  const logs = [`Mode: ${MODE_LABELS[mode]}`];
  const frames = [{ drones: cloneDrones(drones), activeDroneId: null, tick: 0 }];

  if (mode === 'basic') {
    let tick = 1;
    drones.forEach((drone) => {
      logs.push(`Drone ${drone.id} commence en ${drone.x} ${drone.y} ${drone.orientation}`);
      for (const command of drone.commands) {
        executeCommand(drone, command, width, height, obstacles);
        frames.push({ drones: cloneDrones(drones), activeDroneId: drone.id, tick: tick++ });
      }
      logs.push(`Drone ${drone.id} termine en ${drone.x} ${drone.y} ${drone.orientation}`);
    });
  } else {
    const maxSteps = drones.reduce((max, dr) => Math.max(max, dr.commands.length), 0);
    let tick = 1;

    for (let step = 0; step < maxSteps; step += 1) {
      drones.forEach((drone) => {
        if (step >= drone.commands.length) return;
        executeCommand(drone, drone.commands[step], width, height, obstacles);
        frames.push({ drones: cloneDrones(drones), activeDroneId: drone.id, tick: tick++ });
      });
    }

    if (mode === 'network') {
      logs.push('[SERVEUR] Demarrage sur localhost:5000');
      logs.push(`[SERVEUR] ${drones.length} drones recus et traites.`);
      logs.push('[CLIENT] Resultats recus avec succes.');
    }

    drones.forEach((dr) => logs.push(`Drone ${dr.id} final: ${dr.x} ${dr.y} ${dr.orientation}`));
  }

  return { frames, logs };
}

function executeCommand(drone, command, width, height, obstacles) {
  if (command === 'L') {
    drone.orientation = ORIENTATIONS[(ORIENTATIONS.indexOf(drone.orientation) + 3) % 4];
    return;
  }
  if (command === 'R') {
    drone.orientation = ORIENTATIONS[(ORIENTATIONS.indexOf(drone.orientation) + 1) % 4];
    return;
  }

  let deltaX = 0;
  let deltaY = 0;
  const directionFactor = command === 'B' ? -1 : 1;

  switch (drone.orientation) {
    case 'N':
      deltaY = -directionFactor;
      break;
    case 'S':
      deltaY = directionFactor;
      break;
    case 'E':
      deltaX = directionFactor;
      break;
    case 'W':
      deltaX = -directionFactor;
      break;
    default:
      break;
  }

  const nx = wrap(drone.x + deltaX, width);
  const ny = wrap(drone.y + deltaY, height);

  if (!obstacles.has(`${nx},${ny}`)) {
    drone.x = nx;
    drone.y = ny;
  }
}

function generateObstacles(width, height, densityPercent, drones) {
  const set = new Set();
  const density = densityPercent / 100;
  const protectedCells = new Set(drones.map((d) => `${d.x},${d.y}`));

  for (let y = 0; y < height; y += 1) {
    for (let x = 0; x < width; x += 1) {
      const key = `${x},${y}`;
      if (protectedCells.has(key)) continue;
      if (Math.random() < density) set.add(key);
    }
  }

  return set;
}

function validateDrones(drones, width, height) {
  if (!drones.length) {
    return { ok: false, message: 'Ajoute au moins un drone.' };
  }

  for (const drone of drones) {
    if (drone.x < 0 || drone.x >= width || drone.y < 0 || drone.y >= height) {
      return { ok: false, message: `Drone ${drone.id}: position hors carte.` };
    }
    if (!ORIENTATIONS.includes(drone.orientation)) {
      return { ok: false, message: `Drone ${drone.id}: orientation invalide.` };
    }
    if (!/^[LRMB]*$/.test(drone.commands.toUpperCase())) {
      return { ok: false, message: `Drone ${drone.id}: commandes invalides (autorise: L R M B).` };
    }
  }

  return { ok: true };
}

function sanitizeCommands(value) {
  return value.toUpperCase().replace(/[^LRMB]/g, '');
}

function wrap(value, max) {
  return ((value % max) + max) % max;
}

function clamp(value, min, max) {
  return Math.min(max, Math.max(min, value));
}

function intVal(event, fallback) {
  const val = Number.parseInt(event.target.value, 10);
  return Number.isNaN(val) ? fallback : val;
}

function cloneDrones(drones) {
  return drones.map((dr) => ({ ...dr }));
}

function randomColor(seed) {
  const palette = ['#ff6b35', '#26c6da', '#ffd166', '#90be6d', '#f94144', '#4cc9f0', '#f77f00'];
  return palette[seed % palette.length];
}

export default App;
