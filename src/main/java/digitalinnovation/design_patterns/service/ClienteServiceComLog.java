package digitalinnovation.design_patterns.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import digitalinnovation.design_patterns.model.Cliente;

@Service
@Primary
public class ClienteServiceComLog implements ClienteService {

    private final ClienteService delegate;

    public ClienteServiceComLog(ClienteService delegate) {
        this.delegate = delegate;
    }

    @Override
    public Iterable<Cliente> buscarTodos() {
        System.out.println("[LOG] Buscando todos os clientes...");
        return delegate.buscarTodos();
    }

    @Override
    public Cliente buscarPorId(Long id) {
        System.out.println("[LOG] Buscando cliente por ID: " + id);
        return delegate.buscarPorId(id);
    }

    @Override
    public void inserir(Cliente cliente) {
        System.out.println("[LOG] Inserindo cliente: " + cliente.getNome());
        delegate.inserir(cliente);
    }

    @Override
    public void atualizar(Long id, Cliente cliente) {
        System.out.println("[LOG] Atualizando cliente ID: " + id + " com nome: " + cliente.getNome());
        delegate.atualizar(id, cliente);
    }

    @Override
    public void deletar(Long id) {
        System.out.println("[LOG] Deletando cliente ID: " + id);
        delegate.deletar(id);
    }
}
