# Pokémon Name Game (Java)

A Java-based guessing game where players identify Pokémon from partially hidden and scrambled names. The game dynamically retrieves Pokémon data using the PokeAPI and features a scoring system with progressive difficulty. There is a finite number of guesses and hints are available if need be.

## 🏆 High Score

**Current High Score:** 1430

<p>
  <img src="./highscore.png" width="300"/>
</p>

---

## 🎮 Features

- A Pokémon name is randomly selected each round
- Some letters are hidden with asterisks (\*)
- Players guess the Pokémon name
- After a limited number of incorrect guesses, hints about the Pokémon type are revealed
- Even after more guesses (after given the hints), the player loses the game
- Correct guesses award points; the score multiplier increases as players progress

---

## 🌐 About PokeAPI

This project fetches Pokémon data dynamically using the [PokeAPI](https://pokeapi.co/).

- Retrieves over 200 Pokémon entries, including names and types
- Parses JSON responses using the `org.json` library
- Makes HTTP GET requests with `HttpURLConnection`
- Data is used to generate hints and enforce scoring logic

---

## 📁 Project Structure

Your code should be organized as follows:

```
Pokemon-Name-Game/
├── .vscode/    # settings.json file
├── bin/        # Compiled .class files
├── lib/        # Where json-[version-number].jar will be stored
├── src/        # Java source files
└── README.md   # README.md file
└── .gitignore  # gitignore file
└── poke.txt    # pokemon names (if not using API)
```

---

## ⚙️ VS Code Configuration & External Libraries

### VS Code Project Settings

To ensure that source files are compiled correctly and output to the `bin/` folder, a `settings.json` file is created inside a `.vscode/` directory.

```json
{
  "java.project.sourcePaths": ["src"],
  "java.project.outputPath": "bin",
  "java.project.referencedLibraries": ["lib/**/*.jar"]
}
```

### External JSON Library

This project uses the JSON-Java (org.json) library to parse and process data retrieved from the PokeAPI

- Library source: https://github.com/stleary/JSON-java
- The JAR file should be placed in the lib/ directory:

```
lib/json-[version-number].jar
```

---

## ▶️ How to run

### Compiling

To compile all Java files in the `src` folder and output to `bin`:

```cmd
javac -cp "lib/*" -d bin src/*.java
```

### Running

To run the game:

```cmd
java -cp "bin;lib/*" Main     # Windows
java -cp "bin:lib/*" Main     # macOS/Linux
```

---

## 🛠️ Technologies Used

- Java
- HTTP networking (`HttpURLConnection`)
- JSON parsing (`org.json`)
- REST API integration ([PokeAPI](#-about-pokeapi))
