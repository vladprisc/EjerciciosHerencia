package dev.vlad.herencia;

public abstract class Pokemon {
	protected String nombre;
	protected int nivel;
	protected int vida;
	protected final int nivelMax = 100;
	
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
	
	public void curar() {
		this.vida = 100;
		System.out.println("¡El Pokémon se ha curado al máximo!");
	}
	
	public void curar(int cantidad) {
		this.vida = this.vida + cantidad;
		if (this.vida > nivelMax) {
	        this.vida = nivelMax;
	    }
		System.out.println("¡El Pokémon se ha curado " + cantidad +"!");
	}
	
	public abstract void atacar();
	
}
