public class Main {
    public static void main(String[] args){
        ConversorMetros longitud1 = new ConversorMetros(10);
        ConversorMetros longitud2 = new ConversorMetros(3.5);
        longitud1.imprimirConversiones();
        System.out.println();
        longitud2.imprimirConversiones();
        System.out.println();
        longitud1.setLongitudMetro(20);
        longitud1.imprimirConversiones();
    }
}
