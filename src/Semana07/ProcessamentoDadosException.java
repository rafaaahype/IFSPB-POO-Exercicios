package Semana07;

class ProcessamentoDadosException extends Exception {
    public ProcessamentoDadosException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
