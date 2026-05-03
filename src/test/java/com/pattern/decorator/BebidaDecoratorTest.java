package com.pattern.decorator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BebidaDecoratorTest {

    @Nested
    @DisplayName("Bebidas base")
    class BebidasBaseTest {

        @Test
        @DisplayName("Café expresso deve custar R$5.00")
        void expressoDeveCustar5() {
            Bebida expresso = new CafeExpresso();
            assertEquals(5.00, expresso.getPreco(), 0.01);
            assertEquals("Café Expresso", expresso.getDescricao());
        }

        @Test
        @DisplayName("Café americano deve custar R$4.00")
        void americanoDeveCustar4() {
            Bebida americano = new CafeAmericano();
            assertEquals(4.00, americano.getPreco(), 0.01);
        }

        @Test
        @DisplayName("Cappuccino deve custar R$7.50")
        void cappuccinoDeveCustar750() {
            Bebida cappuccino = new Cappuccino();
            assertEquals(7.50, cappuccino.getPreco(), 0.01);
        }
    }

    @Nested
    @DisplayName("Adicionais individuais")
    class AdicionaisIndividuaisTest {

        @Test
        @DisplayName("Expresso com leite extra deve custar R$6.50")
        void expressoComLeite() {
            Bebida pedido = new LeiteExtra(new CafeExpresso());
            assertEquals(6.50, pedido.getPreco(), 0.01);
            assertTrue(pedido.getDescricao().contains("Leite Extra"));
        }

        @Test
        @DisplayName("Expresso com chocolate deve custar R$7.00")
        void expressoComChocolate() {
            Bebida pedido = new Chocolate(new CafeExpresso());
            assertEquals(7.00, pedido.getPreco(), 0.01);
        }

        @Test
        @DisplayName("Expresso com canela deve custar R$5.75")
        void expressoComCanela() {
            Bebida pedido = new Canela(new CafeExpresso());
            assertEquals(5.75, pedido.getPreco(), 0.01);
        }

        @Test
        @DisplayName("Expresso com chantilly deve custar R$7.50")
        void expressoComChantilly() {
            Bebida pedido = new ChantillyDecorator(new CafeExpresso());
            assertEquals(7.50, pedido.getPreco(), 0.01);
        }
    }

    @Nested
    @DisplayName("Múltiplos adicionais (empilhamento)")
    class MultiplosAdicionaisTest {

        @Test
        @DisplayName("Expresso com leite e chocolate deve somar corretamente")
        void expressoComLeiteEChocolate() {
            Bebida pedido = new Chocolate(new LeiteExtra(new CafeExpresso()));
            assertEquals(8.50, pedido.getPreco(), 0.01);
            assertTrue(pedido.getDescricao().contains("Leite Extra"));
            assertTrue(pedido.getDescricao().contains("Chocolate"));
        }

        @Test
        @DisplayName("Cappuccino completo com todos os adicionais")
        void cappuccinoCompleto() {
            Bebida pedido = new ChantillyDecorator(
                    new Canela(
                            new Chocolate(
                                    new LeiteExtra(new Cappuccino()))));
            // 7.50 + 1.50 + 2.00 + 0.75 + 2.50 = 14.25
            assertEquals(14.25, pedido.getPreco(), 0.01);
        }

        @Test
        @DisplayName("Deve permitir adicional duplicado (ex: leite duplo)")
        void devePermitirAdicionalDuplicado() {
            Bebida pedido = new LeiteExtra(new LeiteExtra(new CafeExpresso()));
            assertEquals(8.00, pedido.getPreco(), 0.01);
            // Deve conter "Leite Extra" duas vezes na descrição
            String desc = pedido.getDescricao();
            long count = desc.chars().filter(c -> c == '+').count();
            assertTrue(count >= 2, "Deve conter pelo menos 2 adicionais na descricao");
            assertTrue(desc.contains("Leite Extra"));
        }
    }

    @Nested
    @DisplayName("Detalhes do pedido")
    class DetalhesPedidoTest {

        @Test
        @DisplayName("Deve formatar detalhes corretamente")
        void deveFormatarDetalhes() {
            Bebida pedido = new Chocolate(new CafeExpresso());
            String detalhes = pedido.detalhesPedido();
            assertTrue(detalhes.contains("Café Expresso"));
            assertTrue(detalhes.contains("Chocolate"));
            assertTrue(detalhes.contains("R$"));
        }
    }

    @Nested
    @DisplayName("Validações")
    class ValidacoesTest {

        @Test
        @DisplayName("Não deve aceitar bebida nula no decorator")
        void naoDeveAceitarBebidaNula() {
            assertThrows(IllegalArgumentException.class, () -> new LeiteExtra(null));
            assertThrows(IllegalArgumentException.class, () -> new Chocolate(null));
            assertThrows(IllegalArgumentException.class, () -> new Canela(null));
            assertThrows(IllegalArgumentException.class, () -> new ChantillyDecorator(null));
        }
    }
}
