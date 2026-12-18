package dev.vlad.herencia;

public class Charmander extends Pokemon{
	
	public Charmander() {
		super("Charmander", 1, 100);
	}
	
	public Charmander(String nombre, int nivel, int vida) {
		super(nombre, nivel, vida);
	}
	
	@Override
	public void atacar() {
		System.out.println("¡Charmander ataca usando Lanzallamas!");
	}
	
}

