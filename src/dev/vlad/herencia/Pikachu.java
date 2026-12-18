package dev.vlad.herencia;

public class Pikachu extends Pokemon{
		
		public Pikachu() {
			super("Pikachu", 1, 100);
		}
		
		public Pikachu(String nombre, int nivel, int vida) {
			super(nombre, nivel, vida);
		}
		
		@Override
		public void atacar() {
			System.out.println("¡Pikachu ataca usando Impactrueno!");
		}
}
	

