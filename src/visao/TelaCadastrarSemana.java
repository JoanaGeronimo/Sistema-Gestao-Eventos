/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package visao;

import com.formdev.flatlaf.FlatLightLaf;
import controle.ControleCursos;
import controle.ControleEventos;
import controle.ControleLogin;
import controle.ControleOrganizadores;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.table.DefaultTableModel;
import modelo.Cursos;
import modelo.Eventos;
import modelo.Organizadores;
import modelo.Semanas;

/**
 *
 * @author Aluno
 */
public class TelaCadastrarSemana extends javax.swing.JDialog {

    private TelaPrincipal telaPrincipalEventoInstance;
    ControleOrganizadores organizadoresdao = new ControleOrganizadores();
    ControleEventos eventosdao = new ControleEventos();
    boolean salvar = false;
    Semanas semanaatual;
    Eventos eventosSelecionado;
    boolean isLoggedIn = ControleLogin.isLoggedIn();
    boolean isAdmin = ControleLogin.isAdmin();

    int codigo = 0;
    List<Organizadores> listaorganizadores = new ArrayList<>();
    List<Eventos> listaeventos = new ArrayList<>();
    SimpleDateFormat data = new SimpleDateFormat("dd/MM/yyyy");
    int cont = 0;

    public TelaCadastrarSemana(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        ajustarInterface();
        carregarCursos();
        atualizarTabelaOrganizadores();
        atualizarTabelaProgramacao();
        comboStatus.addItem("A - Ativo");
        comboStatus.addItem("D - Desativado");
        this.setLocationRelativeTo(null);

    }

    private void carregarCursos() {
        ControleCursos cursosDAO = new ControleCursos();
        List<Cursos> listaCursos = cursosDAO.getTodosCursos();

        DefaultComboBoxModel<Cursos> model = new DefaultComboBoxModel<>();

        model.addElement(null);
        for (Cursos curso : listaCursos) {
            model.addElement(curso);
        }

        comboCurso.setModel(model);

        comboCurso.setSelectedItem(null);
    }

    private boolean validarCampos() {
        if (nomesemana.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "O campo 'Nome da Semana' é obrigatório.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (local.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "O campo 'Local' é obrigatório.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (dateinicio.getDate() == null) {
            JOptionPane.showMessageDialog(this, "O campo 'Data de Início' é obrigatório.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (datefim.getDate() == null) {
            JOptionPane.showMessageDialog(this, "O campo 'Data de Fim' é obrigatório.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (comboStatus.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Selecione um status.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    public boolean isSalvou() {

        return salvar;

    }

    private void atualizarTabelaProgramacao() {
        DefaultTableModel modelo = (DefaultTableModel) tabelaprogramacao.getModel();
        modelo.setRowCount(0);  // Limpa a tabela antes de preencher

        for (Eventos e : listaeventos) {
            modelo.addRow(new Object[]{
                e.getTitulo(),
                e.getCargahoraria(),
                data.format(e.getDataevento()),
                e.getNumerovagas()
            });
        }
    }

    private void atualizarTabelaOrganizadores() {
        DefaultTableModel modelo = (DefaultTableModel) tabelaorganizadores.getModel();
        modelo.setRowCount(0);

        for (Organizadores o : listaorganizadores) {
            String nomeCurso = (o.getCursos() != null) ? o.getCursos().getNomecurso() : "Sem Curso";
            modelo.addRow(new Object[]{o.getNome(), nomeCurso});
        }

    }

    private void ajustarInterface() {

        if (isLoggedIn) {
            if (isAdmin) {
                adicionar.setVisible(true);
                excluir.setVisible(true);
                adicionar1.setVisible(true);
                excluir1.setVisible(true);
                btnsalvar.setVisible(true);

            } else {
                adicionar.setVisible(false);
                excluir.setVisible(false);
                adicionar1.setVisible(false);
                excluir1.setVisible(false);
                btnsalvar.setVisible(false);
                labelorganizador.setVisible(false);
                labelcurso.setVisible(false);
                comboCurso.setVisible(false);
                txtorganizador.setVisible(false);
            }
        } else {
            adicionar.setVisible(false);
            excluir.setVisible(false);
            adicionar1.setVisible(false);
            excluir1.setVisible(false);
            btnsalvar.setVisible(false);
            labelorganizador.setVisible(false);
            labelcurso.setVisible(false);
            comboCurso.setVisible(false);
            txtorganizador.setVisible(false);
            
        }
    }

    public void esconderBotoes() {
        adicionar.setVisible(false);
        excluir.setVisible(false);
        adicionar1.setVisible(false);
        excluir1.setVisible(false);
        btnsalvar.setVisible(false);
        txtorganizador.setVisible(false);
        labelorganizador.setVisible(false);
        labelcurso.setVisible(false);
        comboCurso.setVisible(false);

    }

    public void tirarEdicao() {

        nomesemana.setEnabled(false);

        comboStatus.setEnabled(false);

        apresentacao.setEnabled(false);

        local.setEditable(false);
        local.setEnabled(false);

        tabelaorganizadores.setEnabled(false); // Desabilita a tabela completamente
        tabelaorganizadores.getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION); // Limita a seleção a uma linha
        tabelaorganizadores.setRowSelectionAllowed(false); // Desabilita a seleção de linhas
        tabelaorganizadores.setColumnSelectionAllowed(false);

        dateinicio.setEnabled(false);
        datefim.setEnabled(false);

    }

    public Semanas getSemanaAtual() {
        semanaatual = new Semanas();
        semanaatual.setNome(nomesemana.getText());
        semanaatual.setLocal(local.getText());
        semanaatual.setObservacao(apresentacao.getText());
        semanaatual.setInicio(dateinicio.getDate());
        semanaatual.setFim(datefim.getDate());

        String statusSelecionado = (String) comboStatus.getSelectedItem();
        if (statusSelecionado != null) {
            semanaatual.setAtiva(statusSelecionado.startsWith("A") ? "A" : "D");
        }

        for (Organizadores o : listaorganizadores) {
            o.setSemana(semanaatual); 
        }
        for (Eventos e : listaeventos) {
            e.setSemanas(semanaatual); 
        }

        semanaatual.setListaEventos(listaeventos);
        semanaatual.setListaOrganizadores(listaorganizadores);

        if (this.codigo != 0) {
            semanaatual.setIdsemana(this.codigo);
        }

        return semanaatual;
    }

    public void setSemanaAtual(Semanas semanaatual) {
        this.codigo = semanaatual.getIdsemana();
        dateinicio.setDate(semanaatual.getInicio());
        datefim.setDate(semanaatual.getFim());

        nomesemana.setText(semanaatual.getNome());
        local.setText(semanaatual.getLocal());
        apresentacao.setText(semanaatual.getObservacao());

        listaeventos.clear();
        listaeventos.addAll(semanaatual.getListaEventos());
        listaorganizadores.clear();
        listaorganizadores.addAll(semanaatual.getListaOrganizadores());

        if (semanaatual.getAtiva() != null) {
            comboStatus.setSelectedItem(semanaatual.getAtiva());
        } else {
            comboStatus.setSelectedItem(null);
        }

        atualizarTabelaOrganizadores();
        atualizarTabelaProgramacao();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel7 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        labelUser = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        nomecurso = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaprogramacao = new javax.swing.JTable();
        btnsalvar = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        nomesemana = new javax.swing.JTextField();
        datefim = new com.toedter.calendar.JDateChooser();
        dateinicio = new com.toedter.calendar.JDateChooser();
        local = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabelaorganizadores = new javax.swing.JTable();
        excluir = new javax.swing.JLabel();
        adicionar = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        excluir1 = new javax.swing.JLabel();
        adicionar1 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        comboStatus = new javax.swing.JComboBox<>();
        labelcurso = new javax.swing.JLabel();
        txtorganizador = new javax.swing.JTextField();
        comboCurso = new javax.swing.JComboBox<>();
        labelorganizador = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        apresentacao = new javax.swing.JTextArea();
        jPanel2 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();

        jLabel7.setText("jLabel7");

        jLabel14.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setText("Desenvolvido por Joana");
        jLabel14.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 102, 0));
        jPanel1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        jPanel1.setForeground(new java.awt.Color(153, 255, 153));
        jPanel1.setMaximumSize(new java.awt.Dimension(10000, 10000));
        jPanel1.setMinimumSize(new java.awt.Dimension(80, 80));
        jPanel1.setName(""); // NOI18N
        jPanel1.setPreferredSize(new java.awt.Dimension(553, 70));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/if.png"))); // NOI18N

        labelUser.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/adicionar-usuario(1).png"))); // NOI18N
        labelUser.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        labelUser.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                labelUserMouseClicked(evt);
            }
        });

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("Semanas");
        jLabel17.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel17.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel17MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel17)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 1128, Short.MAX_VALUE)
                .addComponent(labelUser)
                .addGap(16, 16, 16))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel11)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelUser)
                    .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(229, 234, 241));

        nomecurso.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        nomecurso.setText("Nome da Semana");

        jLabel4.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        jLabel4.setText("Período do evento:");

        jLabel1.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        jLabel1.setText("-");

        jLabel8.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        jLabel8.setText("Apresentação");

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Programação", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Liberation Sans", 1, 18))); // NOI18N

        tabelaprogramacao.setFont(new java.awt.Font("Liberation Sans", 0, 16)); // NOI18N
        tabelaprogramacao.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nome", "Carga Horaria", "Data", "Numero Vagas"
            }
        ));
        jScrollPane1.setViewportView(tabelaprogramacao);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 755, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnsalvar.setBackground(new java.awt.Color(0, 160, 0));
        btnsalvar.setFont(new java.awt.Font("Liberation Sans", 1, 15)); // NOI18N
        btnsalvar.setForeground(new java.awt.Color(255, 255, 255));
        btnsalvar.setText("Salvar");
        btnsalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsalvarActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(0, 160, 0));
        jButton4.setFont(new java.awt.Font("Liberation Sans", 1, 15)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Sair");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        jLabel9.setText("Local:");

        nomesemana.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N

        local.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Organizadores", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Liberation Sans", 1, 18))); // NOI18N

        tabelaorganizadores.setFont(new java.awt.Font("Liberation Sans", 0, 16)); // NOI18N
        tabelaorganizadores.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Nome", "Curso"
            }
        ));
        jScrollPane2.setViewportView(tabelaorganizadores);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 757, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        excluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/excluir.png"))); // NOI18N
        excluir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        excluir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                excluirMouseClicked(evt);
            }
        });

        adicionar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/adicionar-botao(1).png"))); // NOI18N
        adicionar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        adicionar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                adicionarMouseClicked(evt);
            }
        });

        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/lupa.png"))); // NOI18N
        jLabel6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
        });

        excluir1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/excluir.png"))); // NOI18N
        excluir1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        excluir1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                excluir1MouseClicked(evt);
            }
        });

        adicionar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/adicionar-botao(1).png"))); // NOI18N
        adicionar1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        adicionar1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                adicionar1MouseClicked(evt);
            }
        });

        jLabel16.setFont(new java.awt.Font("Liberation Sans", 1, 14)); // NOI18N
        jLabel16.setText("Status");

        comboStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboStatusActionPerformed(evt);
            }
        });

        labelcurso.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        labelcurso.setText("Curso");

        labelorganizador.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        labelorganizador.setText("Nome do Organizador");

        apresentacao.setColumns(20);
        apresentacao.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        apresentacao.setLineWrap(true);
        apresentacao.setRows(5);
        apresentacao.setWrapStyleWord(true);
        jScrollPane3.setViewportView(apresentacao);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnsalvar, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 446, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(nomecurso, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(comboStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel9)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(local))
                                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel4)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(dateinicio, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jLabel1)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(datefim, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(nomesemana)))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 52, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(adicionar1, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(excluir1, javax.swing.GroupLayout.Alignment.TRAILING)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(labelorganizador)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtorganizador, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(63, 63, 63)
                                .addComponent(labelcurso)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(comboCurso, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(46, 46, 46))
                            .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(excluir, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(adicionar, javax.swing.GroupLayout.Alignment.TRAILING))))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(nomecurso, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(nomesemana, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(dateinicio, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(datefim, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(9, 9, 9)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(local, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, 42, Short.MAX_VALUE)
                            .addComponent(btnsalvar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(54, 54, 54)
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(excluir, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(adicionar)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(comboCurso, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelcurso)
                            .addComponent(txtorganizador, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelorganizador))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(12, 12, 12)
                                .addComponent(adicionar1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(excluir1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(23, 23, 23))))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel15.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("Desenvolvido por Joana");
        jLabel15.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, 17, Short.MAX_VALUE)
                .addGap(28, 28, 28))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1344, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        this.setVisible(false);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void btnsalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsalvarActionPerformed

        if (validarCampos()) {
            this.salvar = true;
            this.setVisible(false);
        }
    }//GEN-LAST:event_btnsalvarActionPerformed

    private void comboStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboStatusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboStatusActionPerformed

    private void jLabel17MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel17MouseClicked
        TelaPrincipal tela = new TelaPrincipal(null, true);
        tela.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_jLabel17MouseClicked

    private void labelUserMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_labelUserMouseClicked
        System.out.println("isLoggedIn: " + ControleLogin.isLoggedIn()); // Adiciona esta linha para depuração
        if (ControleLogin.isLoggedIn()) {
            TelaMenu tela = new TelaMenu(null, true);
            tela.setVisible(true);
        } else {
            TelaLogin tela = new TelaLogin(null, true);
            tela.setVisible(true);
            ajustarInterface();
        }

    }//GEN-LAST:event_labelUserMouseClicked

    private void adicionarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_adicionarMouseClicked
        TelaPesquisarEvento tela = new TelaPesquisarEvento(null, true);
        tela.setVisible(true);

        // Obtém o evento selecionado
        eventosSelecionado = tela.getEventoSelecionada();

        if (eventosSelecionado == null) {
            JOptionPane.showMessageDialog(null, "Nenhum evento foi selecionado.");
        } else {
            // Associa o evento à semana
            eventosSelecionado.setSemanas(semanaatual); // Definir o id da semana no evento

            // Adiciona o evento à lista
            listaeventos.add(eventosSelecionado);

            // Atualiza a tabela
            atualizarTabelaProgramacao();
        }
    }//GEN-LAST:event_adicionarMouseClicked

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
        TelaCadastrarEvento tela = new TelaCadastrarEvento(null, true);
        int linha = tabelaprogramacao.getSelectedRow();
        if (linha != -1) {
            Eventos evento = listaeventos.get(linha);
            tela.setEventoAtual(evento);

            tela.tirarEdicao();
            tela.esconderBotoes();
            if(!ControleLogin.isAdmin())
            {
            tela.exibirBotoesEvento();
            }

            tela.setVisible(true);
            tela.getEventoAtual();
        } else {
            JOptionPane.showMessageDialog(null, "Por favor, selecione um evento para visualizar.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jLabel6MouseClicked

    private void adicionar1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_adicionar1MouseClicked

        Organizadores organizador = new Organizadores();
        organizador.setNome(txtorganizador.getText());

        // Permite que o curso seja null
        Cursos cursoSelecionado = (Cursos) comboCurso.getSelectedItem();
        organizador.setCursos(cursoSelecionado);

        int contador = 1;
        listaorganizadores.add(organizador);

        for (Organizadores o : listaorganizadores) {
            o.setIdorganizador(contador);
            contador += 1;
        }

        atualizarTabelaOrganizadores();

    }//GEN-LAST:event_adicionar1MouseClicked

    private void excluir1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_excluir1MouseClicked
        int linha = tabelaorganizadores.getSelectedRow();
        if (linha != -1) {
            listaorganizadores.remove(linha);

            atualizarTabelaOrganizadores();

        } else {
            JOptionPane.showMessageDialog(null, "Por favor, selecione uma linha da tabela.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_excluir1MouseClicked

    private void excluirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_excluirMouseClicked
        int linha = tabelaprogramacao.getSelectedRow();
        if (linha != -1) {
            listaeventos.remove(linha);

            atualizarTabelaProgramacao();

        } else {
            JOptionPane.showMessageDialog(null, "Por favor, selecione uma linha da tabela.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_excluirMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (UnsupportedLookAndFeelException e) {
            try {
                for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                    if ("Nimbus".equals(info.getName())) {
                        javax.swing.UIManager.setLookAndFeel(info.getClassName());
                        break;

                    }
                }
            } catch (ClassNotFoundException ex) {
                java.util.logging.Logger.getLogger(TelaPrincipal.class
                        .getName()).log(java.util.logging.Level.SEVERE, null, ex);

            } catch (InstantiationException ex) {
                java.util.logging.Logger.getLogger(TelaPrincipal.class
                        .getName()).log(java.util.logging.Level.SEVERE, null, ex);

            } catch (IllegalAccessException ex) {
                java.util.logging.Logger.getLogger(TelaPrincipal.class
                        .getName()).log(java.util.logging.Level.SEVERE, null, ex);

            } catch (javax.swing.UnsupportedLookAndFeelException ex) {
                java.util.logging.Logger.getLogger(TelaPrincipal.class
                        .getName()).log(java.util.logging.Level.SEVERE, null, ex);
            }
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                TelaCadastrarSemana dialog = new TelaCadastrarSemana(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel adicionar;
    private javax.swing.JLabel adicionar1;
    private javax.swing.JTextArea apresentacao;
    private javax.swing.JButton btnsalvar;
    private javax.swing.JComboBox<Cursos> comboCurso;
    private javax.swing.JComboBox<String> comboStatus;
    private com.toedter.calendar.JDateChooser datefim;
    private com.toedter.calendar.JDateChooser dateinicio;
    private javax.swing.JLabel excluir;
    private javax.swing.JLabel excluir1;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel labelUser;
    private javax.swing.JLabel labelcurso;
    private javax.swing.JLabel labelorganizador;
    private javax.swing.JTextField local;
    private javax.swing.JLabel nomecurso;
    private javax.swing.JTextField nomesemana;
    private javax.swing.JTable tabelaorganizadores;
    private javax.swing.JTable tabelaprogramacao;
    private javax.swing.JTextField txtorganizador;
    // End of variables declaration//GEN-END:variables
}
