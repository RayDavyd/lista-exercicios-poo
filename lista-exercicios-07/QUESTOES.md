# Questões – Tratamento de Exceções em Java

## 1. Hierarquia das exceções

- **Throwable:** classe principal de erros e exceções em Java.
- **Exception:** representa situações que podem ser tratadas pelo programa.
- **RuntimeException:** exceções que acontecem durante a execução, como acessar um índice inválido.
- **Error:** representa erros graves da JVM ou do sistema, geralmente difíceis de tratar.

## 2. Try-with-resources

É um recurso que fecha automaticamente recursos utilizados pelo programa, como arquivos e conexões, mesmo quando ocorre uma exceção.

É compatível com as interfaces **AutoCloseable** e **Closeable**.

## 3. Multi-catch

Permite tratar diferentes tipos de exceções em um único bloco `catch`.

O cuidado principal é não colocar no mesmo multi-catch exceções que tenham relação de herança entre si.
