public class bichinhoVirtual {
    private String nome;
    private int fome;
    private int energia;

    public void BichinhoVirtual(String nome) {
        this.nome = nome;
        this.fome = 0;
        this.energia = 100;
    }

    public String getNome() {
        return nome;
    }

    public int getFome() {
        return fome;
    }

    public int getEnergia() {
        return energia;
    }

    public String getHumor() {
        if (fome > 50 || energia < 50) {
            return "Triste";
        }
        return "Feliz";
    }

    public void alimentar(int valor) {
        this.fome = Math.max(0, this.fome - valor);
    }

    public void brincar(int valor) {
        this.fome = Math.min(100, this.fome + valor);
        this.energia = Math.max(0, this.energia - valor);
    }

    public void dormir(int valor) {
        this.energia = Math.min(100, this.energia + valor);
    }
}
