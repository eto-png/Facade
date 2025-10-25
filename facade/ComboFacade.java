package facade;

import model.*;

public class ComboFacade {
    private Combo combo;

    /**
     * Cria um combo baseado no código fornecido
     * @param codigo número do combo (1, 2 ou 3)
     */
    public void criarCombo(int codigo) {
        switch (codigo) {
            case 1:
                combo = new Combo(
                        new Burger("Big Cheddar", 18.00),
                        new Bebida("Guaraná", 8.00),
                        new Sobremesa("Sundae", 9.90)
                );
                break;
            case 2:
                combo = new Combo(
                        new Burger("Mega Bacon", 16.00),
                        new Bebida("Guaraná", 7.50),
                        new Sobremesa("Torta de Maçã", 9.00)
                );
                // TODO: Criar Super Combo
                // Mega Bacon (R$ 16.00) + Guaraná (R$ 7.50) + Torta de Maçã (R$ 9.00)
                break;
            case 3:
                combo = new Combo(
                        new Burger("Mini Burger", 12.00),
                        new Bebida("Suca Laranja", 6.00),
                        new Sobremesa("Sorvete", 4.90)
                );
                // TODO: Criar Combo Kids
                // Mini Burger (R$ 12.00) + Suco Laranja (R$ 6.00) + Sorvete (R$ 4.90)
                break;
            default:
                System.out.println("Código de combo inválido!");
                break;
        }
    }

    /**
     * Exibe todos os itens do combo
     */
    public void exibirItens() {
        if (combo == null) {
            System.out.println("Nenhum combo criado ainda!");
            return;
        }

        System.out.println("\n=== Detalhes do Pedido ===");
        System.out.println("Burger: " + combo.getBurger().getNome() + " - R$ " + combo.getBurger().getPreco());
        System.out.println("Bebida: " + combo.getBebida().getNome() + " - R$ " + combo.getBebida().getPreco());
        System.out.println("Sobremesa: " + combo.getSobremesa().getNome() + " - R$ " + combo.getSobremesa().getPreco());
        // TODO: Exibir burger
        // TODO: Exibir bebida
        // TODO: Exibir sobremesa
        System.out.println("==========================");
    }

    /**
     * Retorna o preço total do combo
     * @return preço total
     */
    public double getPrecoTotal() {
        // TODO: Retornar o preço total do combo
        // Dica: use combo.getPrecoTotal()
        return combo.getPrecoTotal(); // SUBSTITUIR
    }
}