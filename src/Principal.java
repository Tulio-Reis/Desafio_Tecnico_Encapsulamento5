public class Principal {

    public static void main(String[] args) {
        ItemPedido itemPedido1 = new ItemPedido("detergente", 2.99, 1);
        ItemPedido itemPedido2 = new ItemPedido("Desinfetante", 8.99, 1);
        ItemPedido itemPedido3 = new ItemPedido("Sabão", 3.99, 1);

        double carrinho = itemPedido1.calcularTotal() + itemPedido2.calcularTotal() + itemPedido3.calcularTotal();

        itemPedido1.calcularTotal();
        System.out.println("Valor total do pedido é " + itemPedido1.calcularTotal());
        itemPedido2.calcularTotal();
        System.out.println("Valor total do pedido é " + itemPedido2.calcularTotal());
        itemPedido3.calcularTotal();
        System.out.println("Valor total do pedido é " + itemPedido3.calcularTotal());
        System.out.println("Valor total das compras é de " + carrinho);


    }
}
