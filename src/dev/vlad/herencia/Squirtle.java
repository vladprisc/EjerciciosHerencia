package dev.vlad.herencia;

public class Squirtle extends Pokemon{
	
	public Squirtle() {
		super("Squirtle", 1, 100);
	}
	
	public Squirtle(String nombre, int nivel, int vida) {
		super(nombre, nivel, vida);
	}

	@Override
	public void atacar() {
		System.out.println("¡Squirtle ataca usando Hidrobomba!");
	}
	
}
