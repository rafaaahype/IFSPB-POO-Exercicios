package Semana07;

public class EncadeamentoExcecoes {

    public static int converterTextoParaNumero(String texto) throws ProcessamentoDadosException {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            // Relança a nova exceção passando 'e' (a original) como segundo argumento
            throw new ProcessamentoDadosException("Falha ao processar o valor informado: '" + texto + "'", e);
        }
    }

    public static void main(String[] args) {
        try {
            converterTextoParaNumero("ABC123");
        } catch (ProcessamentoDadosException e) {
            System.out.println("Exceção capturada: " + e.getMessage());

            Throwable causaOriginal = e.getCause();

            if (causaOriginal != null) {
                System.out.println("Tipo da causa original: " + causaOriginal.getClass().getName());
                System.out.println("Mensagem da causa original: " + causaOriginal.getMessage());
            }

            System.out.println("\n--- Stack Trace Completo ---");
            e.printStackTrace();
        }
    }
}

