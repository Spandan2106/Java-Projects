# Number Guessing Game (Web Application)

A simple and interactive web-based number guessing game built with Spring Boot and Thymeleaf, featuring a modern UI with animations.

## Table of Contents
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
  - [Project Structure](#project-structure)
  - [Running the Application Locally](#running-the-application-locally)
- [How to Play](#how-to-play)
- [Future Enhancements](#future-enhancements)

## Features
- **Interactive Gameplay**: Guess a number between 1 and 100 within 5 attempts.
- **Real-time Feedback**: Get hints (higher/lower) after each guess.
- **Modern UI**: Clean, responsive design with CSS animations for a better user experience.
- **Session Management**: Each player's game state is managed independently using HTTP sessions.
- **New Game Option**: Easily start a new game at any time.

## Technologies Used
- **Backend**:
  - Java 17+
  - Spring Boot 3.2.5 (for rapid web application development)
- **Frontend**:
  - HTML5
  - CSS3 (with custom animations)
  - Thymeleaf (for server-side rendering of HTML)
- **Build Tool**:
  - Apache Maven
- **Web Server**:
  - Embedded Tomcat (provided by Spring Boot)

## Prerequisites
Before you begin, ensure you have the following installed on your system:
- **Java Development Kit (JDK)**: Version 17 or higher.
  - You can download it from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [Adoptium](https://adoptium.net/).
- **Apache Maven**: Version 3.6 or higher.
  - Download and installation instructions can be found on the [Apache Maven website](https://maven.apache.org/install.html).
  - Make sure `mvn` is added to your system's PATH environment variable.

## Getting Started

### Project Structure
The project follows a standard Maven and Spring Boot directory structure:

```
guessing-game/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── example/
        │           └── guessinggame/
        │               ├── GuessingGameApplication.java  (Main Spring Boot entry point)
        │               └── GameController.java         (Handles web requests and game logic)
        └── resources/
            └── templates/
                └── game.html                         (Thymeleaf template for the game UI)
```

### Running the Application Locally
1.  **Clone the repository (if applicable) or ensure you have the project files.**
2.  **Navigate to the project root directory** in your terminal or command prompt. This is the directory containing the `pom.xml` file.
    ```bash
    cd E:\TMSL\GitHub\Java Projects\No_Guess_Games
    ```
3.  **Run the Spring Boot application** using Maven:
    ```bash
    mvn spring-boot:run
    ```
4.  Once the application starts (you'll see messages indicating Tomcat started on port 8080), open your web browser and go to:
    ```
    http://localhost:8080
    ```

## How to Play
1.  Upon opening the game in your browser, a random number between 1 and 100 will be chosen.
2.  You have 5 attempts to guess the correct number.
3.  Enter your guess in the input field and click "Submit Guess".
4.  The game will tell you if your guess was too high, too low, or correct.
5.  If you guess correctly or run out of attempts, the game will end, and you'll see an option to "Start a New Game".

## Future Enhancements
- Add a score tracking system for multiple rounds.
- Implement user authentication and leaderboards.
- Allow customization of the number range and attempts.
- Improve accessibility features.
- Add more complex animations or sound effects.