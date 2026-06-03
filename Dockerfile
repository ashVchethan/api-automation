# Use Maven + Java image
FROM maven:3.9.6-eclipse-temurin-17

# Set working directory
WORKDIR /app

# Copy everything
COPY . .

# Resolve dependencies (cache optimization)
RUN mvn dependency:resolve

# Default command: run tests
CMD ["mvn", "clean", "test"]