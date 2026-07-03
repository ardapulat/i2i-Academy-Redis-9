# Redis Integration Project

This project demonstrates how to use Redis with a Java application for fast data storage and retrieval.

## Project Purpose

The main purpose of this project is to understand:

* What Redis is
* How Redis works as an in-memory data store
* How a Java application connects to Redis
* How data can be stored, retrieved, updated, and deleted
* How Redis can improve application performance

## Technologies Used

* Java
* Maven
* Redis
* Jedis
* Docker
* Git
* GitHub

## Project Structure

```text
i2i-Academy-Redis-9/
│
├── src/
│   ├── main/
│   │   └── java/
│   └── test/
│
├── pom.xml
├── .gitignore
└── README.md
```

## Prerequisites

Before running the project, make sure the following tools are installed:

* Java
* Maven
* Docker
* Git

## Running Redis with Docker

Start a Redis container:

```bash
docker run --name redis-server -p 6379:6379 -d redis
```

Check whether the container is running:

```bash
docker ps
```

Open the Redis command-line interface:

```bash
docker exec -it redis-server redis-cli
```

Test the Redis connection:

```bash
PING
```

Expected response:

```text
PONG
```

## Running the Java Project

Compile the project:

```bash
mvn clean compile
```

Run the project:

```bash
mvn exec:java
```

The application connects to Redis through:

```text
localhost:6379
```

## Redis Operations

The project demonstrates basic Redis operations such as:

* Setting a key and value
* Reading data using a key
* Updating an existing value
* Deleting data
* Checking whether a key exists

Example Redis commands:

```text
SET user Arda
GET user
EXISTS user
DEL user
```

## What I Learned

During this assignment, I learned how Redis stores data in memory and provides fast access to frequently used information.

I also learned how to:

* Run Redis inside a Docker container
* Connect a Java application to Redis
* Use Maven dependencies
* Perform basic CRUD operations
* Test Redis commands using Redis CLI
* Manage the project with Git and GitHub

## Repository

GitHub repository:

```text
https://github.com/ardapulat/i2i-Academy-Redis-9
```
