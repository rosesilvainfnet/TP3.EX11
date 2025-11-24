class Circulo {

    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    public double calcularArea() {
        return Math.PI * this.raio * this.raio;
    }
}

class Esfera {

    private double raio;

    public Esfera(double raio) {
        this.raio = raio;
    }

    public double calcularVolume() {
        return (4.0 / 3.0) * Math.PI * this.raio * this.raio * this.raio;
    }
}

class SistemaGeometria {

    public static void main(String[] args) {

        Circulo circuloTeste = new Circulo(5.0);

        Esfera esferaTeste = new Esfera(3.0);

        System.out.println("--- Teste de Cálculos Geométricos ---");

        double area = circuloTeste.calcularArea();
        System.out.printf("\nCírculo (Raio %.1f):\n", 5.0);
        System.out.printf("Área Calculada: %.4f\n", area);

        double volume = esferaTeste.calcularVolume();
        System.out.printf("\nEsfera (Raio %.1f):\n", 3.0);
        System.out.printf("Volume Calculado: %.4f\n", volume);
    }
}