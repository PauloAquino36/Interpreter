package interpreter;

public class Loja {

    public static String formula = "precoBase - precoBase * desconto / 100";

    public static double calcularPrecoFinal(double precoBase, double desconto) {
        String expressao;
        expressao = formula.replace("precoBase", Double.toString(precoBase));
        expressao = expressao.replace("desconto", Double.toString(desconto));
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}
