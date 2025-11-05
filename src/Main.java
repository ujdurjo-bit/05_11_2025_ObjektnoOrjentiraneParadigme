
public class Main {
    public static void main(String[] args) {

        Student student1 = new Student( "Marko Marić", 25);
        Student student2 = new Student( "Juanito Ivić",  24);

        student1.prikazPodataka();
        System.out.println(student2.getIme());
        student2.setIme("Juanito Juarez de la Marca");
        student2.prikazPodataka();
        student1.setOcjena(5.6);
        student1.prikazPodataka();


        }
    }
