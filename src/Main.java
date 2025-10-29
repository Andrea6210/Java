//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public static void main() {

   Auto auto = new Auto("2000","EH444EH","Opel","Corsa");


    System.out.println("Dati della mia auto:");
    System.out.println("Cilindrata: " + auto.getCilindrata());
    System.out.println("Marca: " + auto.getMarca());
    System.out.println("Modello: " + auto.getModello());
    System.out.println("Targa: " + auto.getTarga());

}
