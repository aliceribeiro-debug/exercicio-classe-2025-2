public class Principal {
    public static void main(String[] args) {

        Pessoa p1 = new Pessoa("Alice", 21);
        p1.apresentar();

        Carro c1 = new Carro("Civic", 2025);
        c1.mostrarCarro();

        ContaBancaria conta = new ContaBancaria("Alice", 1000);
        conta.depositar(500);
        conta.exibirSaldo();

        Animal cachorro = new Animal("Rex", "Cachorro");
        cachorro.apresentar();

        Livro livro = new Livro("O hobbit", "J.R.R. Tolkien", 331);
        livro.exibirInfo();

        Produto produto = new Produto("Notebook", 3500.00);
        produto.aplicarDesconto(10);

        Aluno aluno = new Aluno("Maria", 9.5);
        aluno.verificarAprovacao();

        Viagem viagem = new Viagem("Paris", 7);
        viagem.exibirResumo();

        Casa casa = new Casa("Varre-Sai, Centro", 3);
        casa.exibirDetalhes();

        Funcionario funcionario = new Funcionario("Joao", 2.000);
        funcionario.fazerPagamento();
    }
}
