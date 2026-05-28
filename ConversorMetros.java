public class ConversorMetros {
    private double longitudMetro;
    public ConversorMetros(double longitudMetro){
        this.longitudMetro=longitudMetro;
    }
    public void setLongitudMetro(double longitudMetro){this.longitudMetro=longitudMetro;}
    //Método 1
    private double aCentimetros(){
        final double CENTIMETROS = 100;
        return longitudMetro*CENTIMETROS;
    }
    //Método 2
    private double aMilimetros(){
        final double MILIMETROS = 1000;
        return longitudMetro*MILIMETROS;
    }
    //Método 3
    private double aPulgadas(){
        final double PULGADAS = 39.3701;
        return longitudMetro * PULGADAS;
    }
    //Método 4
    private double aPies(){
        final double PIE = 3.28084;
        return longitudMetro*PIE;
    }
    //Método 5
    private double aYardas(){
        final double YARDAS = 1.09361;
        return longitudMetro*YARDAS;
    }
    public void imprimirConversiones(){
        System.out.println("CONVERSIONES DE METROS \n");
        System.out.println("La unidad a convertir: " + longitudMetro + " metros");
        System.out.println(longitudMetro + " metros equivale a " + aCentimetros() + " centimetros");
        System.out.println(longitudMetro + " metros equivale a " + aMilimetros() + " milimetros");
        System.out.println(longitudMetro + " metros equivale a " + aPulgadas() + " pulgadas");
        System.out.println(longitudMetro + " metros equivale a " + aPies() + " pies");
        System.out.println(longitudMetro + " metros equivale a " + aYardas() + " yardas");
    }
}
