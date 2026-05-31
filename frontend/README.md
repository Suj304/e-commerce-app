# Frontend (Vite + React)

Prerequisites: Node 18+, npm

Run locally:

```bash
cd frontend
npm install
npm run dev
```

The dev server runs on `http://localhost:5173` by default. Configure proxy to `http://localhost:8080` if needed.

Note: This project includes a Vite dev proxy so requests to `/api/*` are forwarded to `http://localhost:8080` when running `npm run dev`.
