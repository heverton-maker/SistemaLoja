/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dados;

import java.util.ArrayList;
import java.util.List;
import modelo.Cliente;
import modelo.Produto;
import modelo.Venda;

public class BancoDados {
    // Listas que simulam as tabelas do banco de dados em memória
    private static List<Cliente> clientes = new ArrayList<>();
    private static List<Produto> produtos = new ArrayList<>();
    private static List<Venda> vendas = new ArrayList<>();

    // Contadores para gerar IDs automáticos sem repetição
    private static int proxIdCliente = 1;
    private static int proxIdProduto = 1;
    private static int proxIdVenda = 1;
    
    
    static {
        incluirCliente("Ana Silva", 25);
        incluirCliente("Carlos Souza", 32);

        incluirProduto("Mouse Gamer", 150.00, 10);
        incluirProduto("Teclado Mecânico", 320.00, 5);
        incluirProduto("Monitor 24\"", 899.90, 3);
        incluirProduto("Headset USB", 210.00, 8);
    }

    // CRUD CLIENTE 
    public static void incluirCliente(String nome, int idade) {
        Cliente c = new Cliente(proxIdCliente++, nome, idade);
        clientes.add(c);
    }

    public static List<Cliente> listarClientes() {
        return clientes;
    }

    // Consulta por parte do nome 
    public static List<Cliente> pesquisarClientes(String termo) {
        List<Cliente> resultado = new ArrayList<>();
        for (Cliente c : clientes) {
            if (c.getNome().equals(termo)) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public static boolean alterarCliente(int id, String novoNome, int novaIdade) {
        for (Cliente c : clientes) {
            if (c.getId() == id) {
                c.setNome(novoNome);
                c.setIdade(novaIdade);
                return true;
            }
        }
        return false;
    }

    public static boolean excluirCliente(int id) {
        return clientes.removeIf(c -> c.getId() == id);
    }

    // CRUD  PRODUTO 
    public static void incluirProduto(String nome, double preco, int estoque) {
        Produto p = new Produto(proxIdProduto++, nome, preco, estoque);
        produtos.add(p);
    }

    public static List<Produto> listarProdutos() {
        return produtos;
    }

    public static List<Produto> pesquisarProdutos(String termo) {
        List<Produto> resultado = new ArrayList<>();
        for (Produto p : produtos) {
            if (p.getNome().equals(termo)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public static boolean alterarProduto(int id, String novoNome, double novoPreco, int novoEstoque) {
        for (Produto p : produtos) {
            if (p.getId() == id) {
                p.setNome(novoNome);
                p.setPreco(novoPreco);
                p.setEstoque(novoEstoque);
                return true;
            }
        }
        return false;
    }

    public static boolean excluirProduto(int id) {
        return produtos.removeIf(p -> p.getId() == id);
    }

    //VENDA

    // Registra a venda somente se houver estoque suficiente
    public static boolean registrarVenda(Cliente cliente, Produto produto, int quantidade) {
        if (quantidade <= 0 || produto.getEstoque() < quantidade) {
            return false;
        }
        produto.setEstoque(produto.getEstoque() - quantidade);
        Venda v = new Venda(proxIdVenda++, cliente, produto, quantidade);
        vendas.add(v);
        return true;
    }

    public static List<Venda> listarVendas() {
        return vendas;
    }
}