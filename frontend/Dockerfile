FROM node:20-alpine AS build

WORKDIR /app

# Install dependencies first (uses package-lock if present)
COPY package.json package-lock.json* ./
# Use `npm ci` when a lockfile exists, otherwise fall back to `npm install`.
# Avoid `--silent` so errors appear during CI builds.
RUN if [ -f package-lock.json ]; then \
			npm ci --no-audit --no-fund; \
		else \
			npm install --no-audit --no-fund; \
		fi

# Copy source and build
COPY . .
RUN npm run build

FROM nginx:stable-alpine

# Copy built static files from builder
COPY --from=build /app/dist /usr/share/nginx/html

EXPOSE 80

CMD ["nginx", "-g", "daemon off;"]
