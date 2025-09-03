package classeAbstrata;

public class Cachorro extends Animal {

	public Cachorro(String nome, String raca, String sexo) {
		super(nome, raca, sexo);
	}

	@Override
	public void dormir() {
		System.out.println("O cachorro está dormindo");
	}

	@Override
	public void caminhar() {
		System.out.println("o cachorro está caminhando");
	}

	@Override
	public void correr() {
		System.out.println("o cachorro está correndo");
	}

	@Override
	public void emitirSom() {
		System.out.println("o cachorro está rugindo");
	}

}
