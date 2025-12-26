// Name: Kris Ranganathan
// Date: December 10th-22nd 2022
// Project: Pokemon Guessing Game

public class Pokedex {
    private PokemonNode head;

    /**
     * Adds a given element to the end of the linked list
     * @param pokemon the element that is added to the list
     */
    public void add(Pokemon pokemon) {
        if (head == null) {
            head = new PokemonNode(pokemon);
            return;
        }

        PokemonNode current = head;
        while (current.getNext() != null) {
            current = current.getNext();
        }

        current.setNext(new PokemonNode(pokemon));
    }

    /**
     * This method finds the number of elements in the linked list
     * @return returns the number of pokemon in the list
     */
    public int getSize() {
        if (isEmpty()) return 0;

        PokemonNode current = head;
        int length = 1;

        while (current.getNext() != null) {
            current = current.getNext();
            length++;
        }

        return length;
    }

    /**
     * This method finds the pokemon according to the id param
     * @param id this is the id that is needed for finding the pokemon
     * @return returns an empty string if pokemon is not in list o returns the name of the pokemon if found
     */
    public String getRandomId(int id) {
        if (isEmpty()) return "";

        PokemonNode current = head;
        while (current != null) {
            if (current.getPokemon().getId() == id) {
                return current.getPokemon().getName();
            }
            current = current.getNext();
        }

        return "";
    }

    /**
     * This methods finds the pokemon type according the pokemon param given
     * @param pokemon this is the pokemon needed to find the type
     * @return if type is not found return an empty string else return the pokemon type if found
     */
    public String getPokeType(String pokemon) {
        if (isEmpty()) return "";

        PokemonNode current = head;
        while (current != null) {
            if (current.getPokemon().getName().equals(pokemon)) {
                return current.getPokemon().getType();
            }
            current = current.getNext();
        }

        return "";
    }

    /**
     * Outputs the pokemon in a formatted way
     * Used for debugging
     */
    void printList() {
        if (isEmpty()) return;
        
        String output = "";
        PokemonNode current = head;

        while (current != null) {
            if (current.getNext() != null) {
                output += current.getPokemon().printPokemon() + ", ";
            } else {
                output += current.getPokemon().printPokemon();
            }

            current = current.getNext();
        }

        System.out.println("\nPokedex: [" + output + "]");
    }

    /**
     * Prints the head and addresses of each node in the list
     * Used for debugging
     */
    public void printObjects() {
        if (isEmpty()) return;
        
        PokemonNode current = head;
        System.out.println("\nObject addresses:");
        while (current != null) {
          System.out.println("- " + current);
          current = current.getNext();
        }

        System.out.println("\nHead pointer: " + head);
    }

    /**
     * This method is a helper function to check if the linked list is empty
     * @return if list is empty return true else return false
     */
    boolean isEmpty() {
        if (head == null) {
            System.out.println("No List");
            return true;
        }

        return false;
    }
}
