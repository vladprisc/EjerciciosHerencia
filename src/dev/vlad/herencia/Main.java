package dev.vlad.herencia;

public class Main {

	public static void main(String[] args) {
		
		Pokemon pokemon = new Pokemon();
		pokemon.nombre = "";
		pokemon.nivel = 0;
		pokemon.vida = 100;
		
		Pikachu pikachu = new Pikachu();
		pikachu.nombre = "Pikachu";
		pikachu.nivel = 1;
		pikachu.vida = 100;
		
		Charmander charmander = new Charmander();
		charmander.nombre = "Charmander";
		charmander.nivel = 1;
		charmander.vida = 100;

		PokemonAgua pokemonagua = new PokemonAgua();
		pokemonagua.nombre = "Pokemon Acuático";
		pokemonagua.nivel = 1;
		pokemonagua.vida = 100;
		pokemonagua.temperaturaAgua = 20;
		
		pokemon.mostrarInfo();
		pikachu.mostrarInfo();
		charmander.mostrarInfo();
		pokemonagua.mostrarInfo();
		

	}

}
