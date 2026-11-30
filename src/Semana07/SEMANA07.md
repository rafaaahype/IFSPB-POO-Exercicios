# RESOLUÇÃO 

Questão 1: 

Throwable: É a classe base de tudo que pode ser lançado (throw) ou capturado (catch) no mecanismo de exceções do Java. Concentra informações como mensagem e stack trace.

Exception: Representa condições excepcionais que uma aplicação pode precisar tratar ou recuperar. Subclasses diretas de Exception (fora de RuntimeException) são checked exceptions: o compilador exige tratameto como try-catch ou declaração com throws.

RuntimeException: Herda de Exception, mas representa unchecked exceptions (exceções não verificadas em tempo de compilação). EM geral, indicam falhas de lógica ou uso incorreto da API (como NullPointerException ou IllegalArgumentException) e não exigem throws obrigatório.

Error: Também é unchecked e indica problemas graves ou anormais na JVM ou no ambiente (como OutOfMemoryError ou StackOverflowError). A aplicação geralmente não deve tentar capturar ou se recuperar deles.

Questão 2:

O try-with-resources é uma estrutura do Java (a partir da versão 7) que fecha automaticamente os recursos declarados detro dos parênteses do try ao final da execução, mesmo se ocorrer uma exceção.

Quando usar: Sempre que manipular recursos que exigem fechamento após o uso -- como arquivos/fluxos de E/S, conexões de banco de dados, sockets de rede ou classes personalizadas -- para evitar vazamento de memória e dispensar o bloco finally

Interfaces compatíveis: Qualquer classe que implemente java.lang.AutoCloseable (interface base) ou java.io.Closeable (subinterface voltada para operações de I/O)

Questão 3:

O multi-catch é um recursos que permite cpaturar múltiplas exceções diferentes dentro de um único bloco catch, separando-as pelo operador pipe (|). Isso eliminar a duplicação de código quando o tratamento é idêntico para erros distintos.

Principal cuidado ao utilizá-lo:

As exceções agrupadas no mesmo bloco catch não podem ter relação de herança entre si (superclasse e subclasse)

Erro de compilação: Se você tentara capturar uma exceção filha junto com sua exceção pai (por exemplo, FileNotFoundException | IOException), o compilador exibirá um erro dizendo que a exceção mais específia já é capturada pela mais geral.

Variável implicitamente final: Como detalhe adicional, o parâmetro da exceção no multi-catch (como ex no exemplo) torna-se implicitamente final, ou seja, você não pode reatribuir um novo objeto a essa variável dentro do bloco catch.
