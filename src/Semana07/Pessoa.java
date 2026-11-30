package Semana07;

class Pessoa {
    private int idade;

    public void setIdade(int idade) throws IdadeInvalidaException {
        if (idade < 0 || idade > 150) {
            throw new IdadeInvalidaException("Idade inválida: " + idade + ". A idade deve estar entre 0 e 150 anos.");
        }
        this.idade = idade;
    }

    public int getIdade() {
        return idade;
    }
}

