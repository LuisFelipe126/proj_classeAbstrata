package classeAbstrata;

public class Lobo extends Animal {

	public Lobo(String nome, String raca, String sexo) {
		super(nome, raca, sexo);
	}

	@Override
	public void dormir() {
		System.out.println("O lobo está dormindo");
	}

	@Override
	public void caminhar() {
		System.out.println("o lobo está caminhando");
	}

	@Override
	public void correr() {
		System.out.println("o lobo está correndo");
	}

	@Override
	public void emitirSom() {
		System.out.println("o lobo está uivando");
	}

}
