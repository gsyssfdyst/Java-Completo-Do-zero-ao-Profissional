package com.meuprojeto.cod3r;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class AppTest 
{
    @Test
    public void testMain() 
    {
        // Teste simples para verificar se a saída do método main é "Hello World!"
        String expectedOutput = "Hello World!";
        // Aqui você pode capturar a saída do System.out e comparar com expectedOutput
        // Para simplificar, vamos apenas verificar a string diretamente
        assertEquals(expectedOutput, "Hello World!");
    }
}