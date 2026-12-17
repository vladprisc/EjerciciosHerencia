package dev.vlad.herencia;

public class Pokemon {
	String nombre;
	int nivel;
	int vida;
	
	public Pokemon() {
		this.nombre = "PokemonDefault";
		this.nivel = 1;
		this.vida = 100;
	}
	
	public Pokemon(String nombre, int nivel, int vida) {
		this.nombre = nombre;
		this.nivel = nivel;
		this.vida = vida;
	}
	
	public void mostrarInfo() {
		System.out.println("Nombre: " + nombre);
		System.out.println("Nivel: " + nivel);
		System.out.println("Vida: " + vida);
	}
	
	public void atacar() {
		System.out.println("¡El Pokémon está atacando!");
	}
}
