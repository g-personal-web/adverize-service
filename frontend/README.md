# Advertize Frontend

This is a standalone React + TypeScript frontend (Vite) to interact with the Advertize backend service.

## Run locally

Requirements:
- Node 18 or 20 (LTS) recommended
- npm or yarn

Install and start:

```bash
cd frontend
npm install
npm run dev
```

The dev server listens on port `3002` by default.

## Configuration
- To point the frontend at a different backend URL, set the environment variable `REACT_APP_API_BASE`, e.g.:

```bash
REACT_APP_API_BASE=http://localhost:8080/api npm run dev
```

## Pages
- Search: simple search UI for `/api/search?q=...`
- Product: fetch `/api/product/{asin}` by ASIN

## Docker

You can build a small container image that builds the Vite site and serves the static `dist` with Nginx.

Build and run:

```bash
cd frontend
# build image (tags as advertize-frontend)
docker build -t advertize-frontend .

# run container (serves on port 80 inside container -> map to 3002 on host)
docker run -p 3002:80 --rm advertize-frontend
```

If your backend is running on `http://host.docker.internal:8080`, you can set the API base at build time by passing a build arg and using it in your code, or run the container with an environment variable and adjust the app to use it. The simplest local approach is to point the frontend to `http://host.docker.internal:8080/api` when running the container.

