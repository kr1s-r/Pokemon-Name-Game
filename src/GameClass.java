// Name: Kris Ranganathan
// Date: December 10th-22nd 2022
// Project: Pokemon Guessing Game

// Import Libraries
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.util.Scanner;
import java.util.Random;

// Import external packages
import org.json.JSONArray;
import org.json.JSONObject;

public class GameClass {
    // Initalize Imports
    private static Scanner input = new Scanner(System.in);

    // CONSTANTS
    private static String TYPE_URL = "https://pokeapi.co/api/v2/pokemon-form/";
    private static String POKEMON_URL = "https://pokeapi.co/api/v2/";
    private static int score = 0;
    private static final int guessesToShowHint = 3;
    private static final int guessLimit = 5;

    // Initialize Linked list
    private static Pokedex pokedex = new Pokedex();

    /**
     * Main game method that calls method to fetch data and start game loop
    */
    public static void game() {
      // fetch and parse data from a website
      String pokedexDirectory = "pokedex/2/";
      String data = fetchData(POKEMON_URL, pokedexDirectory);
      parse(data);

      /* If API is not working, you can use the poke.txt file instead
        - just comment out the 3 lines above and uncomment the line below 
      */
      // get();
      
      boolean gameIsRunning = true;
      while (gameIsRunning) {
        // generate random pokemon
        // customize pokemon string to block certain character
        String randomPokemon = randomPokemon();
        String randomPokemonHint = randomPokemonHint(randomPokemon);
        String pokemonGuess = "";
        
        // generate a new pokemon if user is correct, else exit loop
        gameIsRunning = gameLoop(randomPokemon, randomPokemonHint, pokemonGuess);
      }
    }

    /**
     * This method runs the main game loop of the game
     * After the user guesses the correct pokemon, the method calls itself again
     * If the user guesses incorrect then a hint is displayed after a certain amount of guesses
     * @param randomPokemon retrives a random pokemon from the linked list
     * @param randomPokemonHint this is the pokemon var with characters blocked out for the user to guess
     * @param pokemonGuess this is the guess that the user makes (empty string until user guesses)
     * @return returns the status of the game (true if keep playing, false we lost the game)
     */
    public static boolean gameLoop(String randomPokemon, String randomPokemonHint, String pokemonGuess) {
      int guessCounter = 0;
      
      while (guessCounter < guessLimit) {
        writeOutput(randomPokemonHint);
        pokemonGuess = input.nextLine();
        
        // if user guesses correctly
        // increment score
        if (pokemonGuess.equalsIgnoreCase(randomPokemon)) {
          System.out.println("Correct\n");
          score = generateScore(score);
          return true;
        }

        // else is incorrect
        System.out.println("Incorrect\n");
        guessCounter++;

        if (guessCounter >= guessesToShowHint && guessCounter < guessLimit) {
          String pokemonType = getPokemonType(randomPokemon);
          System.out.println("Hint: This is a " + pokemonType + " type pokemon");
        }
      }

      // lost the game
      System.out.println("You lost the game. Thanks for playing!");
      System.out.println("The pokemon was " + randomPokemon);
      return false;
    }

    /**
     * Takes in a pokemon with hidden characters
     * displays score and pokemon with hidden characters for user to guess
     * @param pokemon this is the pokemon that has hidden characters to display to the user
     */
    public static void writeOutput(String pokemon) {
      System.out.println("-------------------\n");
      System.out.println("Whos that Pokemon?");
      System.out.println("Score: " + score + "\n");
      System.out.println(pokemon);
      System.out.print("Enter Guess: ");
    }

    /**
     * Generates a random number within 1 and the list size
     * and retrives the pokemon whos id matches the random number
     * @return return a random pokemon from the linked list
     */
    public static String randomPokemon() {
      Random rand = new Random();
      int min = 1;
      int max = pokedex.getSize();
      int randomId = rand.nextInt((max - min) + 1) + min;
      return pokedex.getRandomId(randomId);
    }

    /**
     * this method returns the pokemon type of a certain pokemon
     * ex. pikachu would be an electric type, charmander would be a fire type
     * @param pokemon this is the pokemon taken in to find the type
     * @return returns the specific pokemon type
     */
    public static String getPokemonType(String pokemon) {
      return pokedex.getPokeType(pokemon);
    }

    /**
     * replaces characters in the pokemon name with asterisks 
     * so that the user has to guess the pokemon 
     * @param pokemon this is a pokemon that has been retrieved from the list
     * @return returns the pokemon parameter with characters replaces with *
     */
    public static String randomPokemonHint(String pokemon) {
      Random rand = new Random();
      String pokemonHint = pokemon;
      char blockedStr = '*';
      int amountCharHidden = Integer.parseInt(amountOfHiddenChar(pokemon));

      for (int i = 0; i < amountCharHidden; i++) {
        // generate random index
        int randomIndex = rand.nextInt(pokemon.length());

        // if asterisk is already in random index
        // and character at random index is not "-"
        // then replaces the character with an asterisks
        if (pokemonHint.indexOf('*') != randomIndex && pokemon.charAt(randomIndex) != '-') {
          pokemonHint = pokemonHint.substring(0, randomIndex) + blockedStr + pokemonHint.substring(randomIndex+1);
        }

        // else reduce the loop index by 1 
        // so that the correct amount of characters is blocked
        else i--;
      }

      return pokemonHint;
    }

    /**
     * this method finds the amount of characters that should be replaced according to the score multiplier
     * the score multiplier is how much the score increments by according the users score
     * the score multiplier is defined further in the generateScoreMultiplier() method
     * @param pokemon this is the pokemon that's retrieved from the list
     * @return returns the amount of characters that should be replaced by asterisks
     */
    public static String amountOfHiddenChar(String pokemon) {
      int scoreMultiplier = generateScoreMultiplier(score);
      
      // if score multiplier is less than the amount of characters, set it equal to each other
      for (int i = 0; i < pokemon.length(); i++) {
        if (scoreMultiplier < pokemon.length()) {
          return Integer.toString(scoreMultiplier);
        } 
      }

      return Integer.toString(pokemon.length()-1);
    }

    /**
     * the score multiplier is initialized at 1 but can be changed as the score increases
     * if the score is withing a certain range the score multiplier will change
     * ex1. if your score is 50, your score multiplier is 1
     *      this means if you guess correctly next round, 
     *      your score increments by 10 to become 60
     * 
     * ex2. if your score is 400, your score multiplier is 2,
     *      the next time you guess correctly,
     *      your score increments by 20 instead of by 10 and becomes 420 since score increment doubles (10*2)
     * the score increment is defined in the generateScore() method
     * @param score this is the current score that the user has
     * @return returns the score multiplier according to the user's score
     */
    public static int generateScoreMultiplier(int score) {
      // score multiplier is initialized at 1, meaning score increment is constant at 10
      int scoreMultiplier = 1;
      
      // if 100 <= score < 500, score multiplier is 2
      if (score >= 100 && score < 500) scoreMultiplier = 2;
      // else if 500 <= score < 5000, score multiplier is 3
      else if (score >= 500 && score < 5000) scoreMultiplier = 3;
      // else if score is greater than 5000, score multiplier is 4
      else if (score >= 5000) scoreMultiplier = 4;
  
      return scoreMultiplier;
    }

    /**
     * this method gets the new score the user will have
     * ex. user has 150 points (scoreMultiplier is 2)
     *     when guessed correctly, the new score of the user is 170
     *     since 170 = 150 + 10*2
     * @param score this is the current score the user has
     * @return returns the new score the user will have if the user guesses correctly
     */
    public static int generateScore(int score) {
      int scoreIncrement = 10;
      int scoreMultiplier = generateScoreMultiplier(score);

      // new score = old score + increment*multiplier
      return score + scoreIncrement*scoreMultiplier;
    }

    /**
     * This method fetchs data from pokeAPI (api that store pokemon info)
     * @param urlPrefix this is website link that is being accessed
     * @param urlDirectory this is the directory that we are accessing in the link
     * @return returns the JSON data from website as a string
     */
    public static String fetchData(String urlPrefix, String urlDirectory) {
        HttpURLConnection connection = null;
        BufferedReader reader;
        String line;
        StringBuffer responseContent = new StringBuffer();
        
        try {
          // open connection to URL  
          URL url = new URI(urlPrefix + urlDirectory).toURL();
          connection = (HttpURLConnection) url.openConnection();
    
          // Request Setup
          connection.setRequestMethod("GET");
          connection.setConnectTimeout(5000);
          connection.setReadTimeout(5000);
          connection.setRequestProperty("User-Agent", "Mozilla/5.0");
            
          int status = connection.getResponseCode();
          
          // if there's an error from the server
          if (status > 299) {
            reader = new BufferedReader(new InputStreamReader(connection.getErrorStream()));
            
            while ((line = reader.readLine()) != null) {
              responseContent.append(line);
            }
            reader.close();
          }   
          
          // else add data to string buffer
          else {
            reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            while ((line = reader.readLine()) != null) {
              responseContent.append(line);
            }
            reader.close();
          }
        } 
        
        // catch any exception
        catch (Exception e) {
          e.printStackTrace();
        }

        // close connection
        finally {
          if (connection != null) connection.disconnect();
        }
        
        // return value as string
        return responseContent.toString(); 
    }

    /**
     * This method sorts through all the JSON and finds the data we need to add to the linked list
     * @param responseBody this is the json string from the pokeAPI website
     */
    public static void parse(String responseBody) {
        // Parse JSON to get pokemon
        // Looks through objects and pokemon_entries array
        JSONObject pokedexObj = new JSONObject(responseBody);
        JSONArray pokemonEntries = pokedexObj.getJSONArray("pokemon_entries");

        // loops through all the entries
        for (int i = 0; i < pokemonEntries.length(); i++) {
          // finds pokemon species object
          JSONObject pokemon = pokemonEntries.getJSONObject(i);
          JSONObject pokemonSpecies = pokemon.getJSONObject("pokemon_species");

          // gets id and name pokemon
          int id = (Integer) pokemon.get("entry_number");
          String name = pokemonSpecies.getString("name");

          // fetch new data from a new directory
          // parse new object of the data
          // looks through the pokemon types
          String data = fetchData(TYPE_URL, id + "/");
          JSONObject pokemonForm = new JSONObject(data);
          JSONArray typesArray = pokemonForm.getJSONArray("types");

          // gets the pokemon tyoe
          JSONObject pokemonTypes = typesArray.getJSONObject(0).getJSONObject("type");
          String type = pokemonTypes.getString("name");

          // add all the data to the linked list
          pokedex.add(new Pokemon(id, name, type));
        }
    }

    /**
     * This method reads the text file and adds data to linked list
     * @throws a file not found exception
     */
    public static void get() {
      File file = new File("poke.txt");

      try (Scanner text = new Scanner(file)) {
        while (text.hasNextLine()) {
          String line = text.nextLine();
          String[] lines = line.split("\\s+");
          int id = Integer.parseInt(lines[0]);
          String name = lines[1];
          String type = lines[2];
          
          pokedex.add(new Pokemon(id, name, type));
        }
      }

      catch (FileNotFoundException e) {
        System.out.println("File not found:");
        e.printStackTrace();
      }

    }

    public static Pokedex getPokedex() {
      return pokedex;
    }
}
