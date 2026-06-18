package biblioteca;

public class Emprestimo {
    private Livro livro;
    private Usuario usuario;
    private boolean ativo;

    public Emprestimo(Livro livro, Usuario usuario) {
        this.livro = livro;
        this.usuario = usuario;
        this.ativo = true;
        this.livro.setDisponivel(false);
    }

    public void finalizarDevolucao() {
        this.ativo = false;
        this.livro.setDisponivel(true);
    }

    public Livro getLivro() { return livro; }
    public Usuario getUsuario() { return usuario; }
    public boolean isAtivo() { return ativo; }

    @Override
    public String toString() {
        return "Livro: " + livro.getTitulo() + " | Emprestado para: " + usuario.getNome();
    }
}