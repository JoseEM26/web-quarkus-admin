# ================================================================
# Stage 1: Build — Node 20 + Angular CLI
# ================================================================
FROM node:20-alpine AS builder

WORKDIR /app

# Instala dependencias primero para cache de capas
COPY package*.json ./
RUN npm ci --silent

# Build de producción
COPY . .
RUN npx ng build --configuration=production

# ================================================================
# Stage 2: Serve — nginx alpine (ultra-ligero)
# ================================================================
FROM nginx:alpine

# Angular 17 (application builder) emite en dist/<proj>/browser/
COPY --from=builder /app/dist/angular-frontend/browser /usr/share/nginx/html

# Config nginx: SPA routing
COPY nginx.conf /etc/nginx/conf.d/default.conf

EXPOSE 80
