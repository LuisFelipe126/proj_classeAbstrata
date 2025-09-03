package classeAbstrata;

public class ObjetoAnimais {

	public static void main(String[] args) {
		Cachorro toto = new Cachorro("totó", "cachorro", "macho");
		toto.caminhar();
		toto.correr();
		toto.dormir();
		toto.emitirSom();

		System.out.println("----------------------");

		Gato dionisio = new Gato("dionísio", "felino", "macho");
		dionisio.caminhar();
		dionisio.correr();
		dionisio.dormir();
		dionisio.emitirSom();

		System.out.println("----------------------");

		Leao alex = new Leao("alex", "felino", "macho");
		alex.caminhar();
		alex.correr();
		alex.dormir();
		alex.emitirSom();

		System.out.println("----------------------");

		Lobo mogli = new Lobo("mogli", "lobo", "macho");
		mogli.caminhar();
		mogli.correr();
		mogli.dormir();
		mogli.emitirSom();

		System.out.println("----------------------");

		Tigre vitaly = new Tigre("vitaly", "felino", "macho");
		vitaly.caminhar();
		vitaly.correr();
		vitaly.dormir();
		vitaly.emitirSom();

		System.out.println("----------------------");

	}

}
