package br.com.pedrodavi;

import java.util.regex.Pattern;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CNPJValidator {
    
    // Constantes conforme especificação
    private static final int TAMANHO_CNPJ_SEM_DV = 12;
    private static final int TAMANHO_CNPJ_COMPLETO = 14;
    
    // Regex conforme Nota Técnica 2025.001 (página 7)
    private static final String REGEX_CNPJ_SEM_DV = "^[A-Z0-9]{12}$";
    private static final String REGEX_CNPJ_COMPLETO = "^[A-Z0-9]{12}[0-9]{2}$";
    private static final String REGEX_CARACTERES_MASCARA = "[./-]";
    private static final String REGEX_CARACTERES_NAO_PERMITIDOS = "[^A-Z0-9./-]";
    
    // Valor base para cálculo ASCII (48 = '0')
    private static final int VALOR_BASE_ASCII = 48;
    
    // Pesos para cálculo do DV (conforme exemplo na página 5-6)
    private static final int[] PESOS_DV = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
    
    // CNPJ zerado (não válido)
    private static final String CNPJ_ZERADO = "00000000000000";
    
    // Letras que podem ser proibidas (conforme observação página 7)
    // I, O, U, Q e F (ainda precisa confirmação oficial)
    private static final Set<Character> LETRAS_PROIBIDAS = new HashSet<>(
        Arrays.asList('I', 'O', 'U', 'Q', 'F'));
    
    // Compilação dos patterns para melhor performance
    private static final Pattern patternCNPJSemDV = Pattern.compile(REGEX_CNPJ_SEM_DV);
    private static final Pattern patternCNPJCompleto = Pattern.compile(REGEX_CNPJ_COMPLETO);
    private static final Pattern patternCaracteresNaoPermitidos = 
        Pattern.compile(REGEX_CARACTERES_NAO_PERMITIDOS, Pattern.CASE_INSENSITIVE);
    
    /**
     * Remove máscara do CNPJ (pontos, barra e traço)
     */
    public static String removeMascaraCNPJ(String cnpj) {
        if (cnpj == null) {
            return "";
        }
        return cnpj.replaceAll(REGEX_CARACTERES_MASCARA, "");
    }
    
    /**
     * Verifica se o CNPJ contém apenas caracteres permitidos
     */
    private static boolean contemCaracteresPermitidos(String cnpj) {
        if (cnpj == null || cnpj.isEmpty()) {
            return false;
        }
        return !patternCaracteresNaoPermitidos.matcher(cnpj).find();
    }
    
    /**
     * Verifica se o CNPJ contém letras proibidas
     * Conforme observação na página 7 da Nota Técnica
     */
    private static boolean contemLetrasProibidas(String cnpjSemMascara) {
        if (cnpjSemMascara == null || cnpjSemMascara.length() < TAMANHO_CNPJ_SEM_DV) {
            return false;
        }
        
        // Verifica apenas as primeiras 12 posições (posições alfanuméricas)
        String parteAlfanumerica = cnpjSemMascara.substring(0, TAMANHO_CNPJ_SEM_DV);
        
        for (int i = 0; i < parteAlfanumerica.length(); i++) {
            char c = Character.toUpperCase(parteAlfanumerica.charAt(i));
            if (LETRAS_PROIBIDAS.contains(c)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Converte caractere para valor numérico conforme tabela ASCII
     * Conforme especificação nas páginas 4-5
     */
    private static int converterCaractereParaValor(char caractere) {
        // Converte para maiúscula para garantir consistência
        char c = Character.toUpperCase(caractere);
        
        // Se for dígito (0-9), retorna o valor numérico
        if (Character.isDigit(c)) {
            return Character.getNumericValue(c);
        }
        
        // Se for letra (A-Z), calcula conforme ASCII: valor = ASCII - 48
        if (Character.isLetter(c) && c >= 'A' && c <= 'Z') {
            return (int) c - VALOR_BASE_ASCII;
        }
        
        // Caractere inválido
        throw new IllegalArgumentException("Caractere inválido no CNPJ: " + c);
    }
    
    /**
     * Calcula os dígitos verificadores do CNPJ
     * Conforme algoritmo descrito nas páginas 5-6
     */
    public static String calcularDV(String cnpjSemDV) {
        if (cnpjSemDV == null || cnpjSemDV.length() != TAMANHO_CNPJ_SEM_DV) {
            throw new IllegalArgumentException(
                "CNPJ sem DV deve ter exatamente " + TAMANHO_CNPJ_SEM_DV + " caracteres");
        }
        
        // Verifica formato
        if (!patternCNPJSemDV.matcher(cnpjSemDV).matches()) {
            throw new IllegalArgumentException("Formato inválido para cálculo do DV");
        }
        
        // Verifica se não é a raiz zerada
        String raizZerada = CNPJ_ZERADO.substring(0, TAMANHO_CNPJ_SEM_DV);
        if (cnpjSemDV.equals(raizZerada)) {
            throw new IllegalArgumentException("Não é possível calcular DV para CNPJ zerado");
        }
        
        // Cálculo do primeiro dígito verificador
        int somatorioDV1 = 0;
        int somatorioDV2 = 0;
        
        // Primeiro cálculo (sem o primeiro DV)
        for (int i = 0; i < TAMANHO_CNPJ_SEM_DV; i++) {
            int valorCaractere = converterCaractereParaValor(cnpjSemDV.charAt(i));
            
            // Usa pesos DV[i+1] para o primeiro cálculo
            somatorioDV1 += valorCaractere * PESOS_DV[i + 1];
            
            // Usa pesos DV[i] para preparar segundo cálculo
            somatorioDV2 += valorCaractere * PESOS_DV[i];
        }
        
        int dv1 = somatorioDV1 % 11;
        dv1 = (dv1 < 2) ? 0 : 11 - dv1;
        
        // Segundo cálculo (incluindo o primeiro DV)
        somatorioDV2 += dv1 * PESOS_DV[TAMANHO_CNPJ_SEM_DV];
        
        int dv2 = somatorioDV2 % 11;
        dv2 = (dv2 < 2) ? 0 : 11 - dv2;
        
        return String.valueOf(dv1) + dv2;
    }
    
    /**
     * Valida um CNPJ (com ou sem máscara)
     * Conforme especificação completa
     */
    public static boolean isValid(String cnpj) {
        try {
            // 1. Verifica se não é nulo ou vazio
            if (cnpj == null || cnpj.trim().isEmpty()) {
                return false;
            }
            
            // 2. Verifica caracteres permitidos
            if (!contemCaracteresPermitidos(cnpj)) {
                return false;
            }
            
            // 3. Remove máscara
            String cnpjSemMascara = removeMascaraCNPJ(cnpj);
            
            // 4. Verifica tamanho
            if (cnpjSemMascara.length() != TAMANHO_CNPJ_COMPLETO) {
                return false;
            }
            
            // 5. Verifica se não é CNPJ zerado
            if (cnpjSemMascara.equals(CNPJ_ZERADO)) {
                return false;
            }
            
            // 6. Verifica formato
            if (!patternCNPJCompleto.matcher(cnpjSemMascara).matches()) {
                return false;
            }
            
            // 7. Verifica letras proibidas (se aplicável)
            if (contemLetrasProibidas(cnpjSemMascara)) {
                return false;
            }
            
            // 8. Extrai e valida dígitos verificadores
            String parteSemDV = cnpjSemMascara.substring(0, TAMANHO_CNPJ_SEM_DV);
            String dvInformado = cnpjSemMascara.substring(TAMANHO_CNPJ_SEM_DV);
            String dvCalculado = calcularDV(parteSemDV);
            
            return dvInformado.equals(dvCalculado);
            
        } catch (Exception e) {
            // Qualquer exceção indica CNPJ inválido
            return false;
        }
    }
    
    /**
     * Formata CNPJ com máscara padrão: XX.XXX.XXX/XXXX-XX
     */
    public static String formatarCNPJ(String cnpj) {
        if (cnpj == null) {
            return "";
        }
        
        String cnpjSemMascara = removeMascaraCNPJ(cnpj);
        
        if (cnpjSemMascara.length() != TAMANHO_CNPJ_COMPLETO) {
            return cnpj; // Retorna original se não tiver tamanho correto
        }
        
        // Formata: XX.XXX.XXX/XXXX-XX
        return String.format("%s.%s.%s/%s-%s",
            cnpjSemMascara.substring(0, 2),
            cnpjSemMascara.substring(2, 5),
            cnpjSemMascara.substring(5, 8),
            cnpjSemMascara.substring(8, 12),
            cnpjSemMascara.substring(12));
    }
    
    /**
     * Valida e retorna informações detalhadas sobre o CNPJ
     */
    public static CNPJInfo analisarCNPJ(String cnpj) {
        CNPJInfo info = new CNPJInfo();
        info.cnpjOriginal = cnpj;
        info.cnpjSemMascara = removeMascaraCNPJ(cnpj);
        
        if (cnpj == null || cnpj.trim().isEmpty()) {
            info.valido = false;
            info.mensagemErro = "CNPJ nulo ou vazio";
            return info;
        }
        
        try {
            // Verifica caracteres permitidos
            if (!contemCaracteresPermitidos(cnpj)) {
                info.valido = false;
                info.mensagemErro = "Contém caracteres não permitidos";
                return info;
            }
            
            // Verifica tamanho após remover máscara
            if (info.cnpjSemMascara.length() != TAMANHO_CNPJ_COMPLETO) {
                info.valido = false;
                info.mensagemErro = "Tamanho inválido após remover máscara";
                return info;
            }
            
            // Verifica se é CNPJ zerado
            if (info.cnpjSemMascara.equals(CNPJ_ZERADO)) {
                info.valido = false;
                info.mensagemErro = "CNPJ zerado não é válido";
                return info;
            }

            if (Character.isLetter(info.cnpjSemMascara.charAt(12)) || Character.isLetter(info.cnpjSemMascara.charAt(13))) {
                info.valido = false;
                info.mensagemErro = "Dígito verificador não pode conter letras";
                return info;
            }
            
            // Verifica formato
            if (!patternCNPJCompleto.matcher(info.cnpjSemMascara).matches()) {
                info.valido = false;
                info.mensagemErro = "Formato inválido";
                return info;
            }
            
            // Verifica letras proibidas
            if (contemLetrasProibidas(info.cnpjSemMascara)) {
                info.valido = false;
                info.mensagemErro = "Contém letras proibidas (I, O, U, Q, F)";
                info.contemLetrasProibidas = true;
                return info;
            }
            
            // Extrai partes do CNPJ
            info.raiz = info.cnpjSemMascara.substring(0, 8);
            info.ordem = info.cnpjSemMascara.substring(8, 12);
            info.dv = info.cnpjSemMascara.substring(12);
            
            // Verifica tipo (numérico ou alfanumérico)
            info.tipo = isCNPJNumerico(info.cnpjSemMascara) ? "Numérico" : "Alfanumérico";
            
            // Calcula DV
            String parteSemDV = info.cnpjSemMascara.substring(0, TAMANHO_CNPJ_SEM_DV);
            info.dvCalculado = calcularDV(parteSemDV);
            
            // Valida DV
            info.valido = info.dv.equals(info.dvCalculado);
            
            if (!info.valido) {
                info.mensagemErro = "Dígito verificador inválido";
            }

            
        } catch (Exception e) {
            info.valido = false;
            info.mensagemErro = "Erro na validação: " + e.getMessage();
        }
        
        return info;
    }
    
    /**
     * Verifica se um CNPJ é completamente numérico
     */
    public static boolean isCNPJNumerico(String cnpj) {
        if (cnpj == null) {
            return false;
        }
        
        String cnpjSemMascara = removeMascaraCNPJ(cnpj);
        
        // Verifica se todos os primeiros 12 caracteres são dígitos
        for (int i = 0; i < Math.min(TAMANHO_CNPJ_SEM_DV, cnpjSemMascara.length()); i++) {
            if (!Character.isDigit(cnpjSemMascara.charAt(i))) {
                return false;
            }
        }
        return true;
    }

}