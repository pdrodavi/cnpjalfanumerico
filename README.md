## CNPJ Alfanumérico - Receita Federal do Brasil

**Características do código:** <br>
Suporte ao novo formato alfanumérico do CNPJ conforme especificado pela Receita Federal do Brasil<br>
Validação completa, Implementa todas as regras dos PDFs fornecidos.<br>

**Assistência na implementação do código CNPJ Alfanumérico baseado nas especificações oficiais:** <br>
**Site:** https://chat.deepseek.com/share/0o5w5y4hosqbth9its

### Referências oficiais: <br>
Para detalhes técnicos e a implementação do algoritmo, a Receita Federal e o Serpro disponibilizaram documentos técnicos oficiais. Profissionais de tecnologia podem consultar a Nota Técnica Conjunta CNPJ Alfanumérico no Portal da Nota Fiscal Eletrônica ou as Perguntas e Respostas sobre o CNPJ Alfanumérico no portal Gov.br para obter o algoritmo detalhado e as regras de validação.<br>

### Receita Federal do Brasil:
**Arquivo PDF no projeto:** _`src/main/resources/cnpj-alfanumerico.pdf`_<br>
**Site:** [Central de Conteúdo - Novo CNPJ Alfanumérico](https://www.gov.br/receitafederal/pt-br/centrais-de-conteudo/publicacoes/perguntas-e-respostas/cnpj/cnpj-alfanumerico.pdf)

### Ministério de Fazenda - Portal da Nota Fiscal Eletrônica:
**Arquivo PDF no projeto:** `src/main/resources/DFe NTCJ 2025.001_CNPJ Alfa_v1.00.pdf`<br>
**Site:** [Nota Técnica Conjunta CNPJ Alfanumérico](http://www.nfe.fazenda.gov.br/PORTal/exibirArquivo.aspx?conteudo=5ZkvIZt10mQ=)

### Funcionalidades do código implementado:
* Suporte a ambos formatos: CNPJ numérico tradicional e novo formato alfanumérico
* Cálculo correto do DV: Segue o algoritmo do módulo 11 com conversão ASCII conforme especificação
* Verificação de letras proibidas: Considera a observação sobre letras I, O, U, Q, F (página 7 da Nota Técnica)
* Remoção de máscara: Lida com pontos, barra e traço
* Formatação: Pode formatar CNPJ no padrão brasileiro
* Análise detalhada: Retorna informações completas sobre o CNPJ
* Tratamento de erros: Robustez contra entradas inválidas

### Principais regras implementadas:
* Formato: [A-Z0-9]{12}[0-9]{2} (12 alfanuméricos + 2 dígitos)
* Cálculo DV: ASCII - 48 para conversão, módulo 11
* Pesos: [6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2]
* Validações: Tamanho, formato, DV, CNPJ zerado, caracteres permitidos
* Letras proibidas: I, O, U, Q, F (conforme observação da Nota Técnica)

O código está pronto para ser usado em sistemas que precisam validar CNPJ segundo as novas regras da Receita Federal, com implantação prevista para julho de 2026.
<br>
<br>
**Todos os testes na classe Main:** `br.com.pedrodavi.Main`
<br>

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
        System.out.println(analisarCNPJ(cnpjMinusculo));``

**Algoritmo de Validação e Cálculo do CNPJ Alfanumérico na classe** `br.com.pedrodavi.CNPJValidator`