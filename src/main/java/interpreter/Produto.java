package interpreter;

public class Produto {
    private double precoBase;
    private double percentualDesconto;

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        this.precoBase = precoBase;
    }

    public double getPercentualDesconto() {
        return percentualDesconto;
    }

    public void setPercentualDesconto(double percentualDesconto) {
        this.percentualDesconto = percentualDesconto;
    }

    public double calcularPrecoFinal() {
        return Loja.calcularPrecoFinal(this.precoBase, this.percentualDesconto);
    }
}
