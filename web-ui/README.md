# Drone Simulator Studio (React)

Interface web React pour piloter une flotte de drones avec animation de trajectoire.

## Fonctions

- Modes: basique, concurrent, reseau (simule)
- Animation pas a pas des deplacements
- Gestion des drones (ajouter, supprimer, position, orientation, commandes)
- Legende claire des orientations (`N/E/S/W` + fleches)
- Reglage carte, obstacles, vitesse

## Lancer en local

```bash
cd web-ui
npm install
npm run dev
```

Puis ouvrir l'URL affichee par Vite (souvent `http://localhost:5173`).

## Build production

```bash
cd web-ui
npm run build
npm run preview
```
