import model.Auto;

public class Main {
    public static void main(String[] args) {

/*        Student student1 = new Student("Marko Marić", 25);
        Student student2 = new Student("Juanito Ivić", 24);

        student1.prikazPodataka();
        System.out.println(student2.getIme());
        student2.setIme("Juanito Juarez de la Marca");
        student2.prikazPodataka();
        student1.setOcjena(2.6);
        student1.setOcjena(8.6);
        student1.prikazPodataka();

        Object objekt1 = student2;
        if (student1 instanceof Object) {
            System.out.println("Dio je klase Objekt");
            Object obj = (Object) student1;// casting pretvaranje objekta iz jedne klase u drugu

            */
        Auto auto1 = new Auto("VW", 2019);
        Auto auto2 = new Auto("Rimac", 2024);

        auto1.prikazPodataka();
        auto1.setGodinaProizvodnje(2025);
        auto1.prikazPodataka();
    }

}
