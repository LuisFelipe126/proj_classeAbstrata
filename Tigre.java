package classeAbstrata;

public class Tigre extends Animal {

	public Tigre(String nome, String raca, String sexo) {
		super(nome, raca, sexo);
	}

	@Override
	public void dormir() {
		System.out.println("O tigre está dormindo");
	}

	@Override
	public void caminhar() {
		System.out.println("o tigre está caminhando");
	}

	@Override
	public void correr() {
		System.out.println("o tigre está correndo");
	}

	@Override
	public void emitirSom() {
		System.out.println("o tigre está rugindo");
	}

}
