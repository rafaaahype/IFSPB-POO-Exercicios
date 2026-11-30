# RESOLUÇÃO 

Questão 1: 

Throwable: É a classe base de tudo que pode ser lançado (throw) ou capturado (catch) no mecanismo de exceções do Java. Concentra informações como mensagem e stack trace.

Exception: Representa condições excepcionais que uma aplicação pode precisar tratar ou recuperar. Subclasses diretas de Exception (fora de RuntimeException) são checked exceptions: o compilador exige tratameto como try-catch ou declaração com throws.

RuntimeException: Herda de Exception, mas representa unchecked exceptions (exceções não verificadas em tempo de compilação). EM geral, indicam falhas de lógica ou uso incorreto da API (como NullPointerException ou IllegalArgumentException) e não exigem throws obrigatório.

Error: Também é unchecked e indica problemas graves ou anormais na JVM ou no ambiente (como OutOfMemoryError ou StackOverflowError). A aplicação geralmente não deve tentar capturar ou se recuperar deles.
