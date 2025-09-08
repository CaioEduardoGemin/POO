public class Main {
    public static void main(String[] args) {
        // Teste de formas geométricas
        FormaGeometrica circulo = new Circulo(3);
        FormaGeometrica retangulo = new Retangulo(4, 5);
        System.out.println("Área do círculo: " + circulo.calcularArea());
        System.out.println("Área do retângulo: " + retangulo.calcularArea());

        // Teste de autenticação
        Autenticavel usuario = new Usuario("senha123");
        Autenticavel admin = new Administrador("admin456");
        System.out.println("Usuário autenticado? " + usuario.autenticar("senha123"));
        System.out.println("Administrador autenticado? " + admin.autenticar("admin456"));

        // Teste de impressão
        Imprimivel recibo = new Recibo();
        Imprimivel relatorio = new Relatorio();
        recibo.imprimir();
        relatorio.imprimir();
    }
}
