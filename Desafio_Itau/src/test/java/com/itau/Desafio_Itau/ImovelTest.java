package com.itau.Desafio_Itau;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.itau.Desafio_Itau.model.Conta;
import com.itau.Desafio_Itau.model.Imovel;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ImovelTest {
    
    @Test
    void testAddConta() {
        Imovel imovel = new Imovel(101);
        Conta conta = new Conta("Janeiro", 1100, 1000);

        int resultado = imovel.addConta(conta);

        assertEquals(1, resultado);
    }

    @Test
    void testValorMedio() {
        Imovel imovel = new Imovel(102);
        imovel.addConta(new Conta("Janeiro", 1100, 1000));
        imovel.addConta(new Conta("Fevereiro", 1200, 1100));
        double media = imovel.valorMedio();
        assertTrue(media > 0);
    }

    @Test
    void testContaMaisCara() {
        Imovel imovel = new Imovel(103);
        imovel.addConta(new Conta("Janeiro", 1100, 1000));
        imovel.addConta(new Conta("Fevereiro", 1400, 1100));
        double maisCara = imovel.contaMaisCara();
        assertTrue(maisCara >= 0);
    }

    @Test
    void testResumoMesesAcima() {
        Imovel imovel = new Imovel(104);
        imovel.addConta(new Conta("Janeiro", 1100, 1000));
        imovel.addConta(new Conta("Fevereiro", 1400, 1100));
        String resumo = imovel.resumoMesesAcima();
        assertNotNull(resumo);
    }

    @Test
    void testResumoAnual() {
        Imovel imovel = new Imovel(105);
        imovel.addConta(new Conta("Janeiro", 1100, 1000));
        imovel.addConta(new Conta("Fevereiro", 1400, 1100));
        String resumo = imovel.resumoAnual();
        assertNotNull(resumo);
        assertTrue(resumo.contains("Janeiro") || resumo.contains("Fevereiro"));
    }

    @Test
    void testHashCode() {
        Imovel imovel1 = new Imovel(106);
        Imovel imovel2 = new Imovel(106);
        assertEquals(imovel1.hashCode(), imovel2.hashCode());
    }

    @Test
    void testEquals() {
        Imovel imovel1 = new Imovel(107);
        Imovel imovel2 = new Imovel(107);
        Imovel imovel3 = new Imovel(108);
        assertEquals(imovel1, imovel2);
        assertNotEquals(imovel1, imovel3);
    }

    @Test
    void testToString() {
        Imovel imovel = new Imovel(109);
        String texto = imovel.toString();
        assertNotNull(texto);
        assertTrue(texto.contains("109"));
    }
}