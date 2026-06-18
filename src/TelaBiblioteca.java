package biblioteca;
import javax.swing.*;
import java.awt.*;

public class TelaBiblioteca extends JFrame {

    private JTextField txtCodigo, txtTitulo, txtAutor, txtAno, txtPesquisa;

    private JTextField txtIdUsuario, txtNomeUsuario;

    private JTextField txtOpCodLivro, txtOpIdUsuario;

    private JTextArea areaConsole;
    private JLabel lblContadorLivros;
    private Biblioteca biblioteca;

    public TelaBiblioteca() {
        biblioteca = new Biblioteca();

        setTitle("Sistema Gerencial de Biblioteca");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout(5, 5));

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Cadastros Básicos", criarPainelCadastros());
        abas.addTab("Empréstimos & Devoluções", criarPainelOperacoes());
        add(abas, BorderLayout.CENTER);

        areaConsole = new JTextArea();
        areaConsole.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaConsole);
        scroll.setBorder(BorderFactory.createTitledBorder("Painel de Visualização de Dados"));
        scroll.setPreferredSize(new Dimension(800, 220));
        add(scroll, BorderLayout.SOUTH);
    }

    private JPanel criarPainelCadastros() {
        JPanel painelGeral = new JPanel(new GridLayout(1, 2, 10, 10));

        JPanel painelLivros = new JPanel(new GridLayout(8, 2, 5, 5));
        painelLivros.setBorder(BorderFactory.createTitledBorder("Gerenciar Livros"));

        painelLivros.add(new JLabel("Código:")); txtCodigo = new JTextField(); painelLivros.add(txtCodigo);
        painelLivros.add(new JLabel("Título:"));  txtTitulo = new JTextField(); painelLivros.add(txtTitulo);
        painelLivros.add(new JLabel("Autor:"));   txtAutor = new JTextField();  painelLivros.add(txtAutor);
        painelLivros.add(new JLabel("Ano:"));     txtAno = new JTextField();    painelLivros.add(txtAno);

        JButton btnCadastrar = new JButton("Cadastrar Livro");
        JButton btnListar = new JButton("Listar Tudo");
        painelLivros.add(btnCadastrar); painelLivros.add(btnListar);

        painelLivros.add(new JLabel("Buscar Título:")); txtPesquisa = new JTextField(); painelLivros.add(txtPesquisa);
        JButton btnBuscar = new JButton("Buscar");
        JButton btnRemover = new JButton("Remover p/ Cód.");
        painelLivros.add(btnBuscar); painelLivros.add(btnRemover);

        JPanel painelUsuarios = new JPanel(new GridLayout(5, 2, 5, 5));
        painelUsuarios.setBorder(BorderFactory.createTitledBorder("Gerenciar Usuários"));

        painelUsuarios.add(new JLabel("ID Usuário:")); txtIdUsuario = new JTextField(); painelUsuarios.add(txtIdUsuario);
        painelUsuarios.add(new JLabel("Nome:"));       txtNomeUsuario = new JTextField(); painelUsuarios.add(txtNomeUsuario);

        JButton btnCadUsuario = new JButton("Cadastrar Usuário");
        JButton btnListarUser = new JButton("Listar Usuários");
        painelUsuarios.add(btnCadUsuario); painelUsuarios.add(btnListarUser);

        lblContadorLivros = new JLabel("Livros em Acervo: 0");
        painelUsuarios.add(lblContadorLivros);
        JButton btnLimpar = new JButton("Limpar Form");
        painelUsuarios.add(btnLimpar);

        painelGeral.add(painelLivros);
        painelGeral.add(painelUsuarios);

        btnCadastrar.addActionListener(e -> cadastrarLivro());
        btnListar.addActionListener(e -> listarLivros());
        btnBuscar.addActionListener(e -> pesquisarLivro());
        btnRemover.addActionListener(e -> removerLivro());
        btnCadUsuario.addActionListener(e -> cadastrarUsuario());
        btnListarUser.addActionListener(e -> listarUsuarios());
        btnLimpar.addActionListener(e -> limparCampos());

        return painelGeral;
    }

    private JPanel criarPainelOperacoes() {
        JPanel painelOp = new JPanel(new GridLayout(4, 2, 10, 10));
        painelOp.setBorder(BorderFactory.createTitledBorder("Painel de Movimentações"));

        painelOp.add(new JLabel("Código do Livro:")); txtOpCodLivro = new JTextField(); painelOp.add(txtOpCodLivro);
        painelOp.add(new JLabel("ID do Usuário (apenas empréstimo):")); txtOpIdUsuario = new JTextField(); painelOp.add(txtOpIdUsuario);

        JButton btnEmprestar = new JButton("Efetuar Empréstimo");
        JButton btnDevolver = new JButton("Efetuar Devolução");
        painelOp.add(btnEmprestar); painelOp.add(btnDevolver);

        JButton btnRelatorio = new JButton("Ver Livros Emprestados");
        painelOp.add(btnRelatorio);

        btnEmprestar.addActionListener(e -> realizarEmprestimo());
        btnDevolver.addActionListener(e -> realizarDevolucao());
        btnRelatorio.addActionListener(e -> listarEmprestados());

        return painelOp;
    }

    private void cadastrarLivro() {
        try {
            int codigo = Integer.parseInt(txtCodigo.getText());
            String titulo = txtTitulo.getText();
            String autor = txtAutor.getText();
            int ano = Integer.parseInt(txtAno.getText());

            Livro livro = new Livro(codigo, titulo, autor, ano);
            biblioteca.adicionarLivro(livro);

            JOptionPane.showMessageDialog(this, "Livro cadastrado com sucesso!");
            atualizarContador();
            limparCampos();
            listarLivros();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Erro: Verifique os campos numéricos (Código/Ano).", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void listarLivros() {
        areaConsole.setText("--- LISTA DE LIVROS NO ACERVO ---\n");
        for (Livro livro : biblioteca.getLivros()) {
            areaConsole.append(livro + "\n");
        }
    }

    private void pesquisarLivro() {
        String termo = txtPesquisa.getText();
        areaConsole.setText("--- RESULTADO DA BUSCA POR: '" + termo + "' ---\n");
        for (Livro livro : biblioteca.pesquisarPorTitulo(termo)) {
            areaConsole.append(livro + "\n");
        }
    }

    private void removerLivro() {
        try {
            int codigo = Integer.parseInt(txtCodigo.getText());
            boolean removido = biblioteca.removerLivro(codigo);
            if (removido) {
                JOptionPane.showMessageDialog(this, "Livro removido do acervo.");
                atualizarContador();
                listarLivros();
            } else {
                JOptionPane.showMessageDialog(this, "Livro não encontrado.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Insira um Código válido no campo para remover.");
        }
    }

    private void cadastrarUsuario() {
        try {
            int id = Integer.parseInt(txtIdUsuario.getText());
            String nome = txtNomeUsuario.getText();
            Usuario usuario = new Usuario(id, nome);
            biblioteca.adicionarUsuario(usuario);
            JOptionPane.showMessageDialog(this, "Usuário registrado!");
            listarUsuarios();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID inválido.");
        }
    }

    private void listarUsuarios() {
        areaConsole.setText("--- USUÁRIOS CADASTRADOS ---\n");
        for (Usuario u : biblioteca.getUsuarios()) {
            areaConsole.append(u + "\n");
        }
    }

    private void realizarEmprestimo() {
        try {
            int codLivro = Integer.parseInt(txtOpCodLivro.getText());
            int idUser = Integer.parseInt(txtOpIdUsuario.getText());

            Livro l = biblioteca.buscarLivroPorCodigo(codLivro);
            Usuario u = biblioteca.buscarUsuarioPorId(idUser);

            if (biblioteca.registrarEmprestimo(l, u)) {
                JOptionPane.showMessageDialog(this, "Empréstimo concedido com sucesso!");
                listarEmprestados();
            } else {
                JOptionPane.showMessageDialog(this, "Não foi possível realizar o empréstimo.\nVerifique se o livro está disponível ou se os IDs estão corretos.", "Falha", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Preencha os códigos numéricos corretamente.");
        }
    }

    private void realizarDevolucao() {
        try {
            int codLivro = Integer.parseInt(txtOpCodLivro.getText());
            if (biblioteca.registrarDevolucao(codLivro)) {
                JOptionPane.showMessageDialog(this, "Devolvido com sucesso!");
                listarLivros();
            } else {
                JOptionPane.showMessageDialog(this, "Nenhum empréstimo ativo encontrado para este livro.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Código numérico inválido.");
        }
    }

    private void listarEmprestados() {
        areaConsole.setText("--- RELATÓRIO DE LIVROS EMPRESTADOS ---\n");
        for (Emprestimo e : biblioteca.getEmprestimosAtivos()) {
            areaConsole.append(e + "\n");
        }
    }

    private void atualizarContador() {
        lblContadorLivros.setText("Livros em Acervo: " + biblioteca.getLivros().size());
    }

    private void limparCampos() {
        txtCodigo.setText(""); txtTitulo.setText(""); txtAutor.setText(""); txtAno.setText("");
        txtIdUsuario.setText(""); txtNomeUsuario.setText(""); txtPesquisa.setText("");
        txtOpCodLivro.setText(""); txtOpIdUsuario.setText("");
    }
}