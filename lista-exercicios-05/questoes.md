1. A partir do Java 8, as interfaces passaram a permitir métodos com corpo. O default permite criar métodos com uma implementação pronta, que pode ser modificada pelas classes. Já o static permite criar métodos que podem ser chamados diretamente pela interface.




2. As interfaces ajudam a deixar o código mais organizado e fácil de manter, pois permitem trocar uma classe por outra sem precisar alterar todo o sistema. Por exemplo, em um sistema de pagamentos, podemos criar uma interface Pagamento e implementá-la nas classes Pix, Cartao e Boleto. Assim, cada classe realiza o pagamento de uma forma, seguindo o mesmo padrão.