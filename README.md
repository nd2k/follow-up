# Follow-Up App

Baby-tracking application with a Spring Boot backend and Svelte frontend.

## Prerequisites

- Docker and Docker Compose
- Java 25 (for local backend development)
- Node.js and pnpm (for frontend development)
- Git

## Quick Start

### 1. Start PostgreSQL Database

```bash
# Start PostgreSQL in a Docker container
docker run --name followup-postgres \
  -e POSTGRES_DB=followup \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=*** \
  -p 5432:5432 \
  -d postgres:16-alpine

# Verify the container is running
docker ps

# Check the database is accessible (will show "Did not find any relations" on first run - this is normal)
docker exec -it followup-postgres psql -U postgres -d followup -c "\dt"
```

### 2. Configure Environment Variables

Create a `.env` file in the **backend** directory:

```bash
# Navigate to backend directory
cd backend

# Create .env file (copy and paste this entire block)
cat > .env << 'EOF'
DB_URL=jdbc:postgresql://localhost:5432/followup
DB_USER=postgres
DB_PASSWORD=***
PORT=8080
CORS_ALLOWED_ORIGIN=http://localhost:5173
JWT_SECRET=HojmS440BnYuyIrNCTnU5IeR2IXneqwOt8ZNzyc9fqccKDyQDh1b8tWvaqE0C02nljgRv6maA2pEnD3ags6N63
USER1_EMAIL=nicolas.decat@gmail.com
USER1_PASSWORD=Licorne47
USER1_NAME=Nicolas
USER2_EMAIL=adele.bedore89@gmail.com
USER2_PASSWORD=Licorne47
USER2_NAME=Adèle
EOF
```

### 3. Start the Backend

**Important:** Ensure PostgreSQL is running before starting the backend. The database connection will fail if PostgreSQL is not accessible.

```bash
# Navigate to backend directory
cd backend

# Load environment variables and start the Spring Boot application
export $(grep -v '^#' .env | xargs)
./mvnw spring-boot:run
```

The backend will start on `http://localhost:8080`

### 4. Start the Frontend

```bash
# Navigate to frontend directory (in a new terminal)
cd frontend

# Install dependencies
pnpm install

# Start the development server
pnpm run dev
```

The frontend will start on `http://localhost:5173`

## Development Commands

### Database Management

```bash
# Connect to PostgreSQL interactively
docker exec -it followup-postgres psql -U postgres -d followup

# List all tables
docker exec -it followup-postgres psql -U postgres -d followup -c "\dt"

# Describe a table
docker exec -it followup-postgres psql -U postgres -d followup -c "\d table_name"

# Stop the database container
docker stop followup-postgres

# Start the database container again
docker start followup-postgres

# Remove the database container (WARNING: deletes all data)
docker rm -f followup-postgres
```

### Backend

```bash
# From backend directory
./mvnw spring-boot:run          # Start the backend
./mvnw clean package            # Build the application
./mvnw test                    # Run tests
```

### Frontend

```bash
# From frontend directory
pnpm run dev                   # Start development server
pnpm run build                 # Build for production
pnpm run preview               # Preview production build
pnpm run check                 # Run type checking
pnpm run format                # Format code with Prettier
```

## Full Local Setup (All Steps)

```bash
# 1. Start PostgreSQL
docker run --name followup-postgres \
  -e POSTGRES_DB=followup \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=*** \
  -p 5432:5432 \
  -d postgres:16-alpine

# 2. Create .env file in backend directory
cd backend
cat > .env << 'EOF'
DB_URL=jdbc:postgresql://localhost:5432/followup
DB_USER=postgres
DB_PASSWORD=***
PORT=8080
CORS_ALLOWED_ORIGIN=http://localhost:5173
JWT_SECRET=W+xKBes0aalh1Ipg485hggSaLMYziJG3wpB6KE/TOy4=
USER1_EMAIL=nicolas.decat@gmail.com
USER1_PASSWORD=Licorne47
USER1_NAME=Nicolas
USER2_EMAIL=adele.bedore89@gmail.com
USER2_PASSWORD=Licorne47
USER2_NAME=Adèle
EOF

# 3. Start backend
export $(grep -v '^#' .env | xargs)
./mvnw spring-boot:run

# 4. Start frontend (in a new terminal)
cd frontend
pnpm install
pnpm run dev
```

## Accessing the Application

- Frontend: http://localhost:5173
- Backend API: http://localhost:8080

## Troubleshooting

### PostgreSQL connection refused
- Check if the container is running: `docker ps`
- Check the logs: `docker logs followup-postgres`
- Verify the port mapping: `docker port followup-postgres`
- Test connection from host: `psql -h localhost -U postgres -d followup`
- Ensure port 5432 is not blocked by firewall

### Backend won't start
- Ensure PostgreSQL is running: `docker ps | grep followup-postgres`
- Check that all environment variables are set: `export $(grep -v '^#' .env | xargs) && env | grep DB_`
- Verify Java version: `java -version` (should be 25)
- Check database connection: `docker exec -it followup-postgres psql -U postgres -d followup -c "SELECT 1"`
- Verify database exists: `docker exec -it followup-postgres psql -U postgres -c "\l" | grep followup`
- **Important:** Ensure `spring.jpa.database-platform` is set in `application.yml` (e.g., `org.hibernate.dialect.PostgreSQLDialect`)

### Frontend won't connect to backend
- Ensure the backend is running on port 8080
- Check CORS configuration in `.env`
- Verify the frontend is configured to call the correct API endpoint

### Reset everything
```bash
# Stop and remove the database container
docker stop followup-postgres && docker rm followup-postgres

# Remove backend build artifacts
cd backend && ./mvnw clean

# Remove frontend dependencies
rm -rf frontend/node_modules frontend/.svelte-kit frontend/build
```