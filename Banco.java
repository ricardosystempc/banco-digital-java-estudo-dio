// Banco.java
import java.util.ArrayList;

public class Banco {
    private String nome;
    private ArrayList<Conta> contas;

    public Banco(String nome) {
        this.nome = nome;
        this.contas = new ArrayList<>();
    }

    public void adicionarConta(Conta conta) {
        contas.add(conta);
    }

    public Conta buscarConta(int numero) {
        for (Conta c : contas) {
            if (c.getNumero() == numero) {
                return c;
            }
        }
        return null;
    }

    public Cliente buscarCliente(String cpf) {
        for (Conta c : contas) {
            if (c.getCliente().getCpf().equals(cpf)) {
                return c.getCliente();
            }
        }
        return null;
    }

    public void listarContas() {
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
        } else {
            for (Conta c : contas) {
                System.out.println("Conta: " + c.getNumero() + " | Cliente: " + c.getCliente().getNome());
            }
        }
    }

    public String getNome() {
        return nome;
    }
}
