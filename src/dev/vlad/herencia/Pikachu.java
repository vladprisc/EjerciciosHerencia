package dev.vlad.herencia;

public class Pikachu extends Pokemon{
	
	int voltaje;
	
	public Pikachu(String nombre, int nivel, int vida, int voltaje) {
		super(nombre, nivel, vida);
		this.voltaje = 50;
	}
	
	public void atacar() {
		System.out.println("¡Pikachu ha utilizado un ataque genérico!");
		}
	public void atacar(int fuerza) {
		System.out.println("¡El ataque de Pikachu ha hecho " + fuerza + " de daño!");
		}
	public void atacar(String objetivo) {
		System.out.println("¡Pikachu ataca a " + objetivo);
	}

}
	

