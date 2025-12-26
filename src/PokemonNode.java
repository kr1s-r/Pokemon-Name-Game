// Name: Kris Ranganathan
// Date: December 10th-22nd 2022
// Project: Pokemon Guessing Game

public class PokemonNode {
    private Pokemon pokemon;
    private PokemonNode next; 

    public PokemonNode(Pokemon pokemon) {
        this.pokemon = pokemon;
    }

    public Pokemon getPokemon() {
        return pokemon;
    }

    public void setPokemon(Pokemon pokemon) {
        this.pokemon = pokemon;
    }

    public PokemonNode getNext() {
        return next;
    }

    public void setNext(PokemonNode newNode) {
        this.next = newNode;
    }
}
