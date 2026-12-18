package dev.vlad.herencia;

public class Main {

	public static void main(String[] args) {
		
		Pokemon[] arrayPokemon = {
			new Pikachu(),
			new Charmander(),
			new Squirtle(),
		};
		
			for (Pokemon pokemon : arrayPokemon) {
				pokemon.atacar();
			}
	}

}
