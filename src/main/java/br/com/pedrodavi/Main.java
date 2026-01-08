package br.com.pedrodavi;


import static br.com.pedrodavi.CNPJValidator.*;

public class Main {

    public static void main(String[] args) {
        // Testes com exemplos da documentação

        System.out.println("=== TESTES DE VALIDAÇÃO CNPJ ===");
        System.out.println();

        // Exemplo da documentação: 12.ABC.345/01DE-35
        String cnpjAlfa = "12.ABC.345/01DE-35";
        System.out.println("Teste 1 - CNPJ Alfanumérico (exemplo doc): " + cnpjAlfa);
        System.out.println("Válido: " + isValid(cnpjAlfa));
        System.out.println("Formato: " + formatarCNPJ(cnpjAlfa));
        System.out.println("Análise detalhada:");
        System.out.println(analisarCNPJ(cnpjAlfa));
        System.out.println();

        // Exemplo da documentação: 12.ABC.345/01DE-AA - Últimos dígitos não numéricos
        String cnpjAlfa2 = "12.ABC.345/01DE-AA";
        System.out.println("Teste 1.2 - CNPJ Alfanumérico (exemplo doc): " + cnpjAlfa2);
        System.out.println("Válido: " + isValid(cnpjAlfa2));
        System.out.println("Formato: " + formatarCNPJ(cnpjAlfa2));
        System.out.println("Análise detalhada:");
        System.out.println(analisarCNPJ(cnpjAlfa2));
        System.out.println();

        // CNPJ numérico válido (exemplo conhecido)
        String cnpjNumerico = "11.444.777/0001-61";
        System.out.println("Teste 2 - CNPJ Numérico válido: " + cnpjNumerico);
        System.out.println("Válido: " + isValid(cnpjNumerico));
        System.out.println("Formato: " + formatarCNPJ(cnpjNumerico));
        System.out.println("Análise detalhada:");
        System.out.println(analisarCNPJ(cnpjNumerico));
        System.out.println();

        // CNPJ inválido (DV incorreto)
        String cnpjInvalido = "12.ABC.345/01DE-99";
        System.out.println("Teste 3 - CNPJ Alfanumérico inválido: " + cnpjInvalido);
        System.out.println("Válido: " + isValid(cnpjInvalido));
        System.out.println("Análise detalhada:");
        System.out.println(analisarCNPJ(cnpjInvalido));
        System.out.println();

        // CNPJ zerado (inválido)
        String cnpjZerado = "00.000.000/0000-00";
        System.out.println("Teste 4 - CNPJ Zerado: " + cnpjZerado);
        System.out.println("Válido: " + isValid(cnpjZerado));
        System.out.println("Análise detalhada:");
        System.out.println(analisarCNPJ(cnpjZerado));
        System.out.println();

        // CNPJ com letras proibidas
        String cnpjComLetraProibida = "12.ABI.345/01DE-35";
        System.out.println("Teste 5 - CNPJ com letra proibida (I): " + cnpjComLetraProibida);
        System.out.println("Válido: " + isValid(cnpjComLetraProibida));
        System.out.println("Análise detalhada:");
        System.out.println(analisarCNPJ(cnpjComLetraProibida));
        System.out.println();

        // Teste cálculo de DV
        System.out.println("=== TESTES DE CÁLCULO DE DV ===");
        String cnpjSemDV = "12ABC34501DE";
        try {
            String dvCalculado = calcularDV(cnpjSemDV);
            System.out.println("CNPJ sem DV: " + cnpjSemDV);
            System.out.println("DV calculado: " + dvCalculado);
            System.out.println("CNPJ completo: " + cnpjSemDV + dvCalculado);
            System.out.println("Formato: " + formatarCNPJ(cnpjSemDV + dvCalculado));
        } catch (Exception e) {
            System.out.println("Erro no cálculo: " + e.getMessage());
        }
        System.out.println();

        // Teste com caracteres minúsculos
        String cnpjMinusculo = "12.abc.345/01de-35";
        System.out.println("Teste 6 - CNPJ com letras minúsculas: " + cnpjMinusculo);
        System.out.println("Válido: " + isValid(cnpjMinusculo));
        System.out.println("Análise detalhada:");
        System.out.println(analisarCNPJ(cnpjMinusculo));

        System.out.println();
        System.out.println("=== TESTES DE VALIDAÇÃO CNPJ (NOVOS) ===");
        System.out.println();

        // Teste 1: CNPJ Alfanumérico válido da documentação
        testarCNPJ("12.ABC.345/01DE-35", "CNPJ Alfanumérico válido da documentação", true);

        // Teste 2: CNPJ Numérico válido tradicional
        testarCNPJ("11.444.777/0001-61", "CNPJ Numérico válido tradicional", true);

        // Teste 3: CNPJ com DV incorreto
        testarCNPJ("12.ABC.345/01DE-99", "CNPJ Alfanumérico com DV incorreto", false);

        // Teste 3.1: CNPJ com DV incorreto
        testarCNPJ("12.ABC.345/01DE-9A", "CNPJ Alfanumérico com DV com letra", false);

        // Teste 4: CNPJ zerado
        testarCNPJ("00.000.000/0000-00", "CNPJ zerado", false);

        // Teste 5: CNPJ com letra proibida 'I'
        testarCNPJ("12.ABI.345/01DE-35", "CNPJ com letra proibida 'I'", false);

        // Teste 6: CNPJ com letra proibida 'O'
        testarCNPJ("12.ABO.345/01DE-35", "CNPJ com letra proibida 'O'", false);

        // Teste 7: CNPJ com letra proibida 'U'
        testarCNPJ("12.ABU.345/01DE-35", "CNPJ com letra proibida 'U'", false);

        // Teste 8: CNPJ com letra proibida 'Q'
        testarCNPJ("12.ABQ.345/01DE-35", "CNPJ com letra proibida 'Q'", false);

        // Teste 9: CNPJ com letra proibida 'F'
        testarCNPJ("12.ABF.345/01DE-35", "CNPJ com letra proibida 'F'", false);

        // Teste 10: CNPJ com letras minúsculas (deve normalizar para maiúsculas)
        testarCNPJ("12.abc.345/01de-35", "CNPJ com letras minúsculas", true);

        // Teste 11: CNPJ sem máscara
        testarCNPJ("12ABC34501DE35", "CNPJ Alfanumérico sem máscara", true);

        // Teste 12: CNPJ com caracteres especiais não permitidos
        testarCNPJ("12.ABC.345/01DE-35@", "CNPJ com caracteres especiais", false);

        // Teste 13: CNPJ com espaço em branco
        testarCNPJ("12.ABC.345/01DE 35", "CNPJ com espaço", false);

        // Teste 14: CNPJ muito curto
        testarCNPJ("12.ABC.345/01D", "CNPJ muito curto", false);

        // Teste 15: CNPJ muito longo
        testarCNPJ("12.ABC.345/01DE-351", "CNPJ muito longo", false);

        // Teste 16: CNPJ apenas números válido
        testarCNPJ("12.345.678/0001-95", "CNPJ numérico válido exemplo", false); // Este DV precisa ser calculado corretamente

        // Teste 17: CNPJ com hífen no lugar errado
        testarCNPJ("12-ABC-345/01DE35", "CNPJ com máscara incorreta", false);

        // Teste 18: CNPJ com apenas letras na raiz
        testarCNPJ("AB.CDE.FGH/IJKL-35", "CNPJ com apenas letras na raiz", false); // DV precisa ser calculado

        // Teste 19: CNPJ com raiz alfanumérica e ordem numérica (Exemplo 1 da pergunta 23)
        testarCNPJ("AA345678/0001-14", "CNPJ raiz alfanumérica e ordem numérica", false); // DV precisa ser calculado

        // Teste 20: CNPJ com raiz alfanumérica e ordem alfanumérica (Exemplo 2 da pergunta 23)
        testarCNPJ("AA345678/000A-29", "CNPJ raiz e ordem alfanumérica", false); // DV precisa ser calculado

        // Teste 21: CNPJ com raiz numérica e ordem alfanumérica (Exemplo 3 da pergunta 23)
        testarCNPJ("12.345.678/000A-08", "CNPJ raiz numérica e ordem alfanumérica", false); // DV precisa ser calculado

        // Teste 22: CNPJ nulo
        testarCNPJ(null, "CNPJ nulo", false);

        // Teste 23: CNPJ vazio
        testarCNPJ("", "CNPJ vazio", false);

        // Teste 24: CNPJ com apenas espaços
        testarCNPJ("   ", "CNPJ com apenas espaços", false);

        System.out.println("\n=== TESTES DE CÁLCULO DE DV ===");

        // Teste cálculo DV 1: Exemplo da documentação
        testarCalculoDV("12ABC34501DE", "35", "Exemplo da documentação");

        // Teste cálculo DV 2: CNPJ apenas numérico
        testarCalculoDV("123456780001", "95", "CNPJ apenas numérico");

        // Teste cálculo DV 3: Mistura complexa
        testarCalculoDV("A1B2C3D4E5F6", "", "Mistura complexa");

        // Teste cálculo DV 4: Raiz com letras, ordem numérica
        testarCalculoDV("AA3456780001", "", "Raiz alfanumérica, ordem numérica");

        // Teste cálculo DV 5: Raiz numérica, ordem alfanumérica
        testarCalculoDV("12345678000A", "", "Raiz numérica, ordem alfanumérica");

        System.out.println("\n=== TESTES DE FORMATAÇÃO ===");

        // Testes de formatação
        testarFormatacao("12ABC34501DE35", "12.ABC.345/01DE-35");
        testarFormatacao("11444777000161", "11.444.777/0001-61");
        testarFormatacao("12345678000195", "12.345.678/0001-95");

        System.out.println("\n=== TESTES DE DETECÇÃO DE TIPO ===");

        // Testes de detecção de tipo
        testarTipo("12.ABC.345/01DE-35", false); // Alfanumérico
        testarTipo("11.444.777/0001-61", true);  // Numérico
        testarTipo("12345678000195", true);      // Numérico sem máscara
        testarTipo("AA345678000114", false);     // Alfanumérico

        System.out.println("\n=== TESTES DE ANÁLISE DETALHADA ===");

        // Testes de análise detalhada com cenários específicos
        System.out.println("\nAnálise detalhada - CNPJ válido numérico:");
        CNPJInfo info1 = analisarCNPJ("11.444.777/0001-61");
        System.out.println(info1);

        System.out.println("\nAnálise detalhada - CNPJ válido alfanumérico:");
        CNPJInfo info2 = analisarCNPJ("12.ABC.345/01DE-35");
        System.out.println(info2);

        System.out.println("\nAnálise detalhada - CNPJ inválido (letra proibida):");
        CNPJInfo info3 = analisarCNPJ("12.ABI.345/01DE-35");
        System.out.println(info3);

        System.out.println("\nAnálise detalhada - CNPJ inválido (DV errado):");
        CNPJInfo info4 = analisarCNPJ("12.ABC.345/01DE-99");
        System.out.println(info4);

        System.out.println("\n=== TESTES DE CENÁRIOS REAIS ===");

        // Cenários reais baseados nas perguntas e respostas do PDF
        System.out.println("\nCenário 1: Empresa existente mantém CNPJ numérico");
        testarCNPJ("12.345.678/0001-95", "Empresa existente - mantém CNPJ", false); // DV precisa ser calculado

        System.out.println("\nCenário 2: Nova empresa com CNPJ alfanumérico");
        // Exemplo hipotético - precisaria do DV calculado
        System.out.println("Nova empresa receberá CNPJ no formato: AB1C23DE/F4G5-XX");
        System.out.println("(DV precisa ser calculado para validação)");

        System.out.println("\nCenário 3: Filial de empresa existente pode ter CNPJ alfanumérico");
        System.out.println("Matriz: 12.345.678/0001-95 (numérico)");
        System.out.println("Filial pode ser: 12.345.678/000A-XX (alfanumérico)");

        System.out.println("\n=== TESTES DE PERFORMANCE ===");

        // Teste de performance com múltiplas validações
        System.out.println("\nTestando performance com 1000 validações...");
        long startTime = System.currentTimeMillis();

        for (int i = 0; i < 1000; i++) {
            isValid("12.ABC.345/01DE-35");
            isValid("11.444.777/0001-61");
            isValid("00.000.000/0000-00");
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Tempo total para 3000 validações: " + (endTime - startTime) + "ms");

        System.out.println("\n=== TESTES CONCLUÍDOS ===");
    }

    // Métodos auxiliares para os testes
    private static void testarCNPJ(String cnpj, String descricao, boolean esperadoValido) {
        System.out.println("\n" + descricao + ":");
        System.out.println("CNPJ: " + (cnpj != null ? cnpj : "null"));
        boolean valido = isValid(cnpj);
        System.out.println("Resultado: " + (valido ? "VÁLIDO" : "INVÁLIDO"));
        System.out.println("Esperado: " + (esperadoValido ? "VÁLIDO" : "INVÁLIDO"));
        System.out.println("Status: " + (valido == esperadoValido ? "✓ CORRETO" : "✗ INCORRETO"));
    }

    private static void testarCalculoDV(String cnpjSemDV, String dvEsperado, String descricao) {
        System.out.println("\n" + descricao + ":");
        System.out.println("CNPJ sem DV: " + cnpjSemDV);
        try {
            String dvCalculado = calcularDV(cnpjSemDV);
            System.out.println("DV calculado: " + dvCalculado);
            System.out.println("DV esperado: " + dvEsperado);

            if (dvEsperado.isEmpty()) {
                System.out.println("Status: ✓ Cálculo realizado (sem verificação de valor esperado)");
            } else if (Character.isLetter(dvCalculado.charAt(0))) {
                System.out.println("Erro: Dígito verificador não pode conter letras");
            }
            else {
                System.out.println("Status: " +
                        (dvCalculado.equals(dvEsperado) ? "✓ CORRETO" : "✗ INCORRETO"));
            }
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
            System.out.println("Status: ✗ ERRO NO CÁLCULO");
        }
    }

    private static void testarFormatacao(String cnpjSemMascara, String formatoEsperado) {
        System.out.println("\nFormatação - Entrada: " + cnpjSemMascara);
        String formatado = formatarCNPJ(cnpjSemMascara);
        System.out.println("Resultado: " + formatado);
        System.out.println("Esperado: " + formatoEsperado);
        System.out.println("Status: " +
                (formatado.equals(formatoEsperado) ? "✓ CORRETO" : "✗ INCORRETO"));
    }

    private static void testarTipo(String cnpj, boolean esperadoNumerico) {
        System.out.println("\nTipo - CNPJ: " + cnpj);
        boolean isNumerico = isCNPJNumerico(cnpj);
        System.out.println("Resultado: " + (isNumerico ? "NUMÉRICO" : "ALFANUMÉRICO"));
        System.out.println("Esperado: " + (esperadoNumerico ? "NUMÉRICO" : "ALFANUMÉRICO"));
        System.out.println("Status: " +
                (isNumerico == esperadoNumerico ? "✓ CORRETO" : "✗ INCORRETO"));
    }
}