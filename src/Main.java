public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Arthur", "macedo.nobrega2@gmail.com");
        Pedido pedido = new Pedido(1, "EM ANDAMENTO", cliente);

        pedido.adicionarObserver(new DashboardService());
        pedido.adicionarObserver(new EmailService());
        pedido.adicionarObserver(new EstoqueService());
        pedido.adicionarObserver(new FaturamentoService());
        pedido.adicionarObserver(new LogService());

        pedido.atualizarStatus("PAGO");
        pedido.atualizarStatus("EM_SEPARACAO");
        pedido.atualizarStatus("ENVIADO");
        pedido.atualizarStatus("CANCELADO");

    }
}