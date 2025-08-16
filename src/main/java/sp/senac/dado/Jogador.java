package sp.senac.dado;

public class Jogador {
    private String nome;
    private int vidas;

    public Jogador(String nome) {
        this.nome = nome;
        this.vidas = 5;
    }

    public int rolarDado(Dado dado) {
        int resultado = dado.rolar();

        if (resultado % 2 != 0) {
            perderVida();
        } else {
            ganharVida();
        }

        return resultado;
    }

    public boolean estaVivo() {
        return vidas > 0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getVidas() {
        return vidas;
    }

    public void setVidas(int vidas) {
        this.vidas = vidas;
    }

    public void perderVida() {
        if (vidas > 0) {
            vidas--;
        }
    }

    public void ganharVida() {
        if (vidas < 5) {
            vidas++;
        }
    }
}
