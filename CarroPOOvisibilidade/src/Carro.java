public class Carro {
    public String modelo;
    public String cor;
    public String marca;
    public boolean parado;

    public void status() {
        System.out.println("Modelo:" + this.modelo);
        System.out.println("Cor: " + this.cor);
        System.out.println("Marca: " + this.marca);
    }

    public void parar() {
        this.parado = true;
        System.out.println("O carro está parado! Não é possível se mover! ");
    }

    public void andar() {
       System.out.println("Não está parado, é possível se mover! ");
        }
    }
