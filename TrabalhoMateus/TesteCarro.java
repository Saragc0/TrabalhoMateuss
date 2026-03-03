public class TesteCarro {

    public static void main(String[] args) {

        Carro c1 = new Carro("Civic", "Honda", 2015);

        System.out.println(c1);
        System.out.println("É antigo? " + c1.ehAntigo());
    }
}