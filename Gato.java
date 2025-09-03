package classeAbstrata;

public class Gato extends Animal {

	public Gato(String nome, String raca, String sexo) {
		super(nome, raca, sexo);
	}

	@Override
	public void dormir() {
		System.out.println("O gato está dormindo");
	}

	@Override
	public void caminhar() {
		System.out.println("o gato está caminhando");
	}

	@Override
	public void correr() {
		System.out.println("o gato está correndo");
	}

	@Override
	public void emitirSom() {
		System.out.println("o gato está miando");
	}

}
