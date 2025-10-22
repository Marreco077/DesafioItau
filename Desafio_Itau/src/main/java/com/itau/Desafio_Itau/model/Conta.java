public class Conta {
    private static final double TARIFA_BASICA = 0.92;
    private static final double ILUM_PUBLICA = 2.5/100;
    private static final double ICMS = 22.0/100;
    private static final int LIMITE_ISENCAO = 90;

    private int leiturAnterior;
    private int leiturAtual;
    private String mesRef;

    public Conta(String mes, int leiturAtual, int leiturAnterior){
        //TODO;
    }

    public int consumo(){
        //TODO;
    }

    private double valorImpostos(double valorBase){
        //TODO;
    }

    private double valorConsumo(){
        //TODO;
    }

    private double valorContribuicao(){
        //TODO;
    }

    public double valorTotal(){
        //TODO;
    }

    public boolean maisCaraQue(Conta outra){
        //TODO;
    }

    @Override
    public int hashCode(){
        //TODO;
    }

    @Override
    public boolean equals(Object obj){
        //TODO;
    }

    @Override
    public String toString(){
        //TODO;
    }
}