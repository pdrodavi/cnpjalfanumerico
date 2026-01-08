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
    }
}