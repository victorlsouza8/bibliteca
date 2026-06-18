package biblioteca;
import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Livro> livros;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Emprestimo> emprestimos;

    public Biblioteca() {
        livros = new ArrayList<>();
        usuarios = new ArrayList<>();
        emprestimos = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) { livros.add(livro); }
    public ArrayList<Livro> getLivros() { return livros; }

    public boolean removerLivro(int codigo) {
        return livros.removeIf(l -> l.getCodigo() == codigo);
    }

    public ArrayList<Livro> pesquisarPorTitulo(String termo) {
        ArrayList<Livro> resultado = new ArrayList<>();
        for (Livro l : livros) {
            if (l.getTitulo().toLowerCase().contains(termo.toLowerCase())) {
                resultado.add(l);
            }
        }
        return resultado;
    }

    public Livro buscarLivroPorCodigo(int codigo) {
        for (Livro l : livros) {
            if (l.getCodigo() == codigo) return l;
        }
        return null;
    }

    public void adicionarUsuario(Usuario usuario) { usuarios.add(usuario); }
    public ArrayList<Usuario> getUsuarios() { return usuarios; }

    public Usuario buscarUsuarioPorId(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) return u;
        }
        return null;
    }

    public boolean registrarEmprestimo(Livro livro, Usuario usuario) {
        if (livro != null && livro.isDisponivel() && usuario != null) {
            emprestimos.add(new Emprestimo(livro, usuario));
            return true;
        }
        return false;
    }

    public boolean registrarDevolucao(int codigoLivro) {
        for (Emprestimo e : emprestimos) {
            if (e.isAtivo() && e.getLivro().getCodigo() == codigoLivro) {
                e.finalizarDevolucao();
                return true;
            }
        }
        return false;
    }

    public ArrayList<Emprestimo> getEmprestimosAtivos() {
        ArrayList<Emprestimo> ativos = new ArrayList<>();
        for (Emprestimo e : emprestimos) {
            if (e.isAtivo()) ativos.add(e);
        }
        return ativos;
    }
}