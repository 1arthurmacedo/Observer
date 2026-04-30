import java.util.ArrayList;
import java.util.List;

public class Pedido implements PedidoSubject{
    private int id;
    private String status;
    Cliente cliente;
    List<PedidoObserver> observers = new ArrayList<>();

    public Pedido(int id, String status, Cliente cliente) {
        this.id = id;
        this.status = status;
        this.cliente = cliente;
    }

    public int getId() {
        return id;
    }
    public String getStatus() {
        return status;
    }
    @Override
    public void adicionarObserver(PedidoObserver observer) {
        observers.add(observer);
    }
    @Override
    public void removerObserver(PedidoObserver observer) {
        observers.remove(observer);
    }
    @Override
    public void notificarObservers() {
        for (PedidoObserver observer : observers) {
            observer.atualizar(this);
        }
    }
    void atualizarStatus(String novoStatus) {
        if (novoStatus == null || novoStatus.isEmpty()) {
            throw new IllegalArgumentException("O status tem que ser válido.");
        } else {
            status = novoStatus;
            this.notificarObservers();
        }
    }


}
