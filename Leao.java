package classeAbstrata;

public class Leao extends Animal {

	public Leao(String nome, String raca, String sexo) {
		super(nome, raca, sexo);
	}

	@Override
	public void dormir() {
		System.out.println("O leão está dormindo");
	}

	@Override
	public void caminhar() {
		System.out.println("o leão está caminhando");
	}

	@Override
	public void correr() {
		System.out.println("o leão está correndo");
	}

	@Override
	public void emitirSom() {
		System.out.println("o leão está rugindo");
	}

}
