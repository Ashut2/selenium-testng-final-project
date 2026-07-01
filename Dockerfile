# DevOps Final Project - Selenium WebDriver + TestNG test suite, containerized.
#
# Build:  docker build -t selenium-testng-final-project .
# Run:    docker run --rm -v "$(pwd)/screenshots:/app/screenshots" selenium-testng-final-project

FROM maven:3.9-eclipse-temurin-17

# Install Google Chrome (headless) for the containerized test run
RUN apt-get update && apt-get install -y wget gnupg2 curl unzip \
    && wget -q -O - https://dl-ssl.google.com/linux/linux_signing_key.pub | gpg --dearmor -o /usr/share/keyrings/google-chrome.gpg \
    && echo "deb [arch=amd64 signed-by=/usr/share/keyrings/google-chrome.gpg] http://dl.google.com/linux/chrome/deb/ stable main" > /etc/apt/sources.list.d/google-chrome.list \
    && apt-get update \
    && apt-get install -y google-chrome-stable \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app

# Copy pom.xml first to leverage Docker layer caching for dependencies
COPY pom.xml .
RUN mvn -B dependency:go-offline

# Copy the rest of the project
COPY . .

# Run the TestNG suite (headless Chrome, configured in BaseTest.java)
CMD ["mvn", "test"]
