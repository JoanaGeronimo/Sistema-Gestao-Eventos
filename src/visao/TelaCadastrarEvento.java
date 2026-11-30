/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package visao;

import com.formdev.flatlaf.FlatLightLaf;
import controle.ControleLogin;
import controle.ControleMatriculas;
import controle.ControleParticipantes;
import controle.ControleSemanas;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.table.DefaultTableModel;
import modelo.Eventos;
import modelo.Matriculas;
import modelo.Participantes;
import modelo.Responsaveis;

public class TelaCadastrarEvento extends javax.swing.JDialog {

    private static TelaPrincipal telaPrincipalEvento;
    Eventos eventoatual;
    int codigo = 0;
    private ControleSemanas semanadao;
    boolean salvar = false;
    Participantes participanteSelecionado;
    List<Responsaveis> listaResponsaveis = new ArrayList<>();
    List<Participantes> listaParticipantes = new ArrayList<>();

    public TelaCadastrarEvento(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocationRelativeTo(null);
        ajustarInterface();
        atualizarTabelaResponsaveis();
    }

    public boolean isSalvou() {

        return salvar;

    }

    private void atualizarTabelaResponsaveis() {
        DefaultTableModel modelo = (DefaultTableModel) tabelaresponsaveis.getModel();
        modelo.setRowCount(0); // Limpa a tabela

        for (Responsaveis r : listaResponsaveis) {
            modelo.addRow(new Object[]{
                r.getParticipantes().getNome(),
                r.getParticipantes().getEmail()
            });
        }

    }

    public void esconderBotoes() {
        adicionar.setVisible(false);
        excluir.setVisible(false);
        btnsalvar.setVisible(false);
        btncancelar.setVisible(false);
    }

    public void tirarEdicao() {

        nome.setEnabled(false);
        cargahoraria.setEnabled(false);
        vagas.setEnabled(false);
        dataevento.setEnabled(false);

        tabelaresponsaveis.setEnabled(false);
        tabelaresponsaveis.getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tabelaresponsaveis.setRowSelectionAllowed(false);
        tabelaresponsaveis.setColumnSelectionAllowed(false);

    }

    private void ajustarInterface() {

        boolean isLoggedIn = ControleLogin.isLoggedIn();
        boolean isAdmin = ControleLogin.isAdmin();
        if (isLoggedIn) {
            if (isAdmin) {
                adicionar.setVisible(true);
                excluir.setVisible(true);
                btnsalvar.setVisible(true);
                btncancelar.setVisible(false);
                btninscricao.setVisible(false);
                btnvisualizar.setVisible(true);

            } else {
                adicionar.setVisible(false);
                excluir.setVisible(false);
                btnsalvar.setVisible(true);
                btninscricao.setVisible(true);
                btnvisualizar.setVisible(false);
            }
        } else {
            adicionar.setVisible(false);
            excluir.setVisible(false);
            btnsalvar.setVisible(false);
            btncancelar.setVisible(false);
            btnsair.setVisible(true);
            btninscricao.setVisible(true);
            btnvisualizar.setVisible(false);
        }
    }

    public Eventos getEventoAtual() {

        eventoatual = new Eventos();
        eventoatual.setDataevento(dataevento.getDate());
        eventoatual.setTitulo(nome.getText());

        try {
            int vagasEvento = Integer.parseInt(vagas.getText().trim());
            eventoatual.setNumerovagas(vagasEvento);

            int carga = Integer.parseInt(cargahoraria.getText().trim());
            eventoatual.setCargahoraria(carga);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Erro ao processar os campos numéricos. Certifique-se de que 'Vagas' e 'Carga Horária' são números válidos.", "Erro", JOptionPane.ERROR_MESSAGE);
            return null; // Retorna nulo em caso de erro
        }

        for (Responsaveis r : listaResponsaveis) {
            r.setEventos(eventoatual);
        }

        eventoatual.setListaResponsaveis(listaResponsaveis);

        if (this.codigo != 0) {
            eventoatual.setIdeventos(this.codigo);
        }
        return eventoatual;
    }

    public void setEventoAtual(Eventos eventoatual) {
        this.codigo = eventoatual.getIdeventos();
        dataevento.setDate(eventoatual.getDataevento());

        nome.setText(eventoatual.getTitulo());
        cargahoraria.setText(String.valueOf(eventoatual.getCargahoraria()));
        vagas.setText(String.valueOf(eventoatual.getNumerovagas()));

        listaResponsaveis.clear();
        listaResponsaveis.addAll(eventoatual.getListaResponsaveis());

        atualizarTabelaResponsaveis();
    }

    public Eventos obterEventoAtual() {
        if (eventoatual == null) {
            eventoatual = getEventoAtual();
        }
        return eventoatual;
    }

    private boolean validarCampos() {
        if (nome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "O campo 'Nome' é obrigatório.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (dataevento.getDate() == null) {
            JOptionPane.showMessageDialog(this, "O campo 'Data do Evento' é obrigatório.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (vagas.getText().trim().isEmpty() || !vagas.getText().matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "O campo 'Vagas' deve ser preenchido com um número válido.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (cargahoraria.getText().trim().isEmpty() || !cargahoraria.getText().matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "O campo 'Carga Horária' deve ser preenchido com um número válido.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        labelnome = new javax.swing.JLabel();
        nome = new javax.swing.JTextField();
        vagas = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cargahoraria = new javax.swing.JTextField();
        labelcarga = new javax.swing.JLabel();
        dataevento = new com.toedter.calendar.JDateChooser();
        jLabel9 = new javax.swing.JLabel();
        btnsalvar = new javax.swing.JButton();
        btninscricao = new javax.swing.JButton();
        btnsair = new javax.swing.JButton();
        btncancelar = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaresponsaveis = new javax.swing.JTable();
        excluir = new javax.swing.JLabel();
        adicionar = new javax.swing.JLabel();
        btnvisualizar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 102, 0));
        jPanel1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        jPanel1.setForeground(new java.awt.Color(153, 255, 153));
        jPanel1.setMaximumSize(new java.awt.Dimension(10000, 10000));
        jPanel1.setMinimumSize(new java.awt.Dimension(80, 80));
        jPanel1.setName(""); // NOI18N
        jPanel1.setPreferredSize(new java.awt.Dimension(553, 70));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Semanas");
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/adicionar-usuario(1).png"))); // NOI18N
        jLabel3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
        });

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/if.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 1093, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel11))
                .addContainerGap(10, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(553, 70));

        jLabel5.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Desenvolvido por Joana");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 1278, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 70, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel2, java.awt.BorderLayout.PAGE_END);

        jPanel3.setBackground(new java.awt.Color(229, 234, 241));

        jPanel5.setBackground(new java.awt.Color(229, 234, 241));

        jLabel7.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        jLabel7.setText("Dados do Evento");

        labelnome.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        labelnome.setText("Nome do Evento");

        nome.setFont(new java.awt.Font("Liberation Sans", 0, 16)); // NOI18N

        vagas.setFont(new java.awt.Font("Liberation Sans", 0, 16)); // NOI18N
        vagas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                vagasActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        jLabel6.setText("Numero de Vagas");

        cargahoraria.setFont(new java.awt.Font("Liberation Sans", 0, 16)); // NOI18N
        cargahoraria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cargahorariaActionPerformed(evt);
            }
        });

        labelcarga.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        labelcarga.setText("Carga Horária");

        jLabel9.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        jLabel9.setText("Data do Evento");

        btnsalvar.setBackground(new java.awt.Color(0, 160, 0));
        btnsalvar.setFont(new java.awt.Font("Liberation Sans", 1, 15)); // NOI18N
        btnsalvar.setForeground(new java.awt.Color(255, 255, 255));
        btnsalvar.setText("Salvar");
        btnsalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsalvarActionPerformed(evt);
            }
        });

        btninscricao.setBackground(new java.awt.Color(0, 160, 0));
        btninscricao.setFont(new java.awt.Font("Liberation Sans", 1, 15)); // NOI18N
        btninscricao.setForeground(new java.awt.Color(255, 255, 255));
        btninscricao.setText("Inscrever-se");
        btninscricao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btninscricaoActionPerformed(evt);
            }
        });

        btnsair.setBackground(new java.awt.Color(0, 160, 0));
        btnsair.setFont(new java.awt.Font("Liberation Sans", 1, 15)); // NOI18N
        btnsair.setForeground(new java.awt.Color(255, 255, 255));
        btnsair.setText("Sair");
        btnsair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsairActionPerformed(evt);
            }
        });

        btncancelar.setBackground(new java.awt.Color(0, 160, 0));
        btncancelar.setFont(new java.awt.Font("Liberation Sans", 1, 15)); // NOI18N
        btncancelar.setForeground(new java.awt.Color(255, 255, 255));
        btncancelar.setText("Cancelar Inscrição");
        btncancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncancelarActionPerformed(evt);
            }
        });

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Responsáveis", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Liberation Sans", 1, 18))); // NOI18N

        tabelaresponsaveis.setFont(new java.awt.Font("Liberation Sans", 0, 16)); // NOI18N
        tabelaresponsaveis.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Nome", "Email"
            }
        ));
        jScrollPane1.setViewportView(tabelaresponsaveis);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 701, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 345, Short.MAX_VALUE)
                .addContainerGap())
        );

        excluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/excluir.png"))); // NOI18N
        excluir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        adicionar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/adicionar-botao(1).png"))); // NOI18N
        adicionar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        adicionar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                adicionarMouseClicked(evt);
            }
        });

        btnvisualizar.setBackground(new java.awt.Color(0, 160, 0));
        btnvisualizar.setFont(new java.awt.Font("Liberation Sans", 1, 15)); // NOI18N
        btnvisualizar.setForeground(new java.awt.Color(255, 255, 255));
        btnvisualizar.setText("Visualizar Matriculas");
        btnvisualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnvisualizarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(btninscricao)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnsalvar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnsair))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(btncancelar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnvisualizar))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cargahoraria, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelcarga))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(vagas, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6)))
                    .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(nome, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 435, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel5Layout.createSequentialGroup()
                            .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel7)
                                .addComponent(labelnome))
                            .addGap(75, 75, 75)))
                    .addComponent(jLabel9)
                    .addComponent(dataevento, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(adicionar)
                    .addComponent(excluir))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(35, 35, 35)
                                .addComponent(jLabel7)
                                .addGap(18, 18, 18)
                                .addComponent(labelnome)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addComponent(nome, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(labelcarga, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jLabel6))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(cargahoraria, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(vagas, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(33, 33, 33)
                                .addComponent(jLabel9))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(54, 54, 54)
                                .addComponent(excluir, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(adicionar)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(dataevento, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(23, 23, 23)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btninscricao, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnsalvar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnsair, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btncancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnvisualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(36, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        getContentPane().add(jPanel3, java.awt.BorderLayout.LINE_END);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void vagasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vagasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_vagasActionPerformed

    private void cargahorariaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cargahorariaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cargahorariaActionPerformed

    private void btnsalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsalvarActionPerformed

        this.salvar = true;
        this.setVisible(false);

    }//GEN-LAST:event_btnsalvarActionPerformed

    private void btninscricaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btninscricaoActionPerformed

        if (ControleLogin.isLoggedIn()) {
            String usuarioLogado = ControleLogin.getLoggedUserId();
            ControleParticipantes participantedao = new ControleParticipantes();
            Participantes participanteLogado = participantedao.getParticipantePorUsuario(usuarioLogado);

            Eventos eventoAtualParaInscricao = obterEventoAtual();

            ControleMatriculas controleMatriculas = new ControleMatriculas();
            Matriculas novaMatricula = new Matriculas();
            novaMatricula.setEventos(eventoAtualParaInscricao);
            novaMatricula.setParticipantes(participanteLogado);
            novaMatricula.setData(new Date());
            novaMatricula.setStatus("A");

            try {
                controleMatriculas.adicionar(novaMatricula);
                JOptionPane.showMessageDialog(this, "Inscrição realizada com sucesso!");
                exibirBotoesEvento();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro ao realizar a inscrição: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
            List<Matriculas> listaMatriculas = eventoAtualParaInscricao.getListaMatriculas();
            listaMatriculas.add(novaMatricula);
            eventoAtualParaInscricao.setListaMatriculas(listaMatriculas);
            participanteLogado.setListaMatriculas(listaMatriculas);
            participantedao.alterar(participanteLogado);
        } else {
            TelaLogin tela = new TelaLogin(null, true);
            tela.setVisible(true);
            exibirBotoesEvento();
        }

    }//GEN-LAST:event_btninscricaoActionPerformed

    private void btnsairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsairActionPerformed
        this.setVisible(false);
    }//GEN-LAST:event_btnsairActionPerformed

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked

        TelaPrincipal tela = new TelaPrincipal(null, true);
        tela.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_jLabel2MouseClicked

    public void exibirBotoesEvento() {
        Eventos eventoAtual = obterEventoAtual();
        if (eventoAtual == null) {
            JOptionPane.showMessageDialog(this, "Erro ao obter o evento atual.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!ControleLogin.isLoggedIn()) {
            btninscricao.setVisible(true);
            btncancelar.setVisible(false);
            return;
        }

        String usuarioLogado = ControleLogin.getLoggedUserId();
        ControleParticipantes participantedao = new ControleParticipantes();
        Participantes participanteLogado = participantedao.getParticipantePorUsuario(usuarioLogado);

        if (participanteLogado == null) {
            JOptionPane.showMessageDialog(this, "Erro ao recuperar os dados do participante logado.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        ControleMatriculas controleMatriculas = new ControleMatriculas();
        Matriculas matriculaExistente = controleMatriculas.getMatriculaPorParticipanteEvento(participanteLogado, eventoAtual);

        if (matriculaExistente != null) {
            btninscricao.setVisible(false);
            btncancelar.setVisible(true);
        } else {
            btninscricao.setVisible(true);
            btncancelar.setVisible(false);
        }
    }
    private void btncancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncancelarActionPerformed
        if (ControleLogin.isLoggedIn()) {
            String usuarioLogado = ControleLogin.getLoggedUserId();
            ControleParticipantes participantedao = new ControleParticipantes();
            Participantes participanteLogado = participantedao.getParticipantePorUsuario(usuarioLogado);

            Eventos eventoAtualParaCancelar = obterEventoAtual();

            ControleMatriculas controleMatriculas = new ControleMatriculas();

            Matriculas matriculaExistente = controleMatriculas.getMatriculaPorParticipanteEvento(participanteLogado, eventoAtualParaCancelar);

            if (matriculaExistente != null) {
                int confirmacao = JOptionPane.showConfirmDialog(
                        this,
                        "Tem certeza de que deseja cancelar sua inscrição?",
                        "Confirmar",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirmacao == JOptionPane.YES_OPTION) {
                    try {
                        controleMatriculas.remover(matriculaExistente);

                        List<Matriculas> listaMatriculasParticipante = participanteLogado.getListaMatriculas();
                        listaMatriculasParticipante.remove(matriculaExistente);
                        participanteLogado.setListaMatriculas(listaMatriculasParticipante);

                        participantedao.alterar(participanteLogado);

                        JOptionPane.showMessageDialog(this, "Sua inscrição foi cancelada com sucesso!");
                        exibirBotoesEvento();
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(this, "Erro ao cancelar a inscrição: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Você não está inscrito neste evento.", "Atenção", JOptionPane.WARNING_MESSAGE);
            }
        } else {
            TelaLogin tela = new TelaLogin(null, true);
            tela.setVisible(true);
            exibirBotoesEvento();
        }

    }//GEN-LAST:event_btncancelarActionPerformed

    private void adicionarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_adicionarMouseClicked
        TelaPesquisarParticipantes tela = new TelaPesquisarParticipantes(null, true);
        tela.setVisible(true);

        Participantes participantesSelecionado = tela.getParticipanteSelecionado();

        if (participantesSelecionado == null) {
            JOptionPane.showMessageDialog(null, "Nenhum participante foi selecionado.");
        } else {
            Responsaveis responsavel = new Responsaveis();
            responsavel.setParticipantes(participantesSelecionado);

            int proximoIdResponsavel = listaResponsaveis.stream()
                    .mapToInt(Responsaveis::getIdresponsaveis)
                    .max()
                    .orElse(0) + 1;

            responsavel.setIdresponsaveis(proximoIdResponsavel);

            listaResponsaveis.add(responsavel);
            atualizarTabelaResponsaveis();
        }
    }//GEN-LAST:event_adicionarMouseClicked

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
        System.out.println("isLoggedIn: " + ControleLogin.isLoggedIn());
        if (ControleLogin.isLoggedIn()) {
            TelaMenu tela = new TelaMenu(null, true);
            tela.setVisible(true);
            ajustarInterface();
            if (!ControleLogin.isAdmin()) {
                exibirBotoesEvento();
            }
            else{
                tela.esconderBotoes();
            }

        } else {
            TelaLogin tela = new TelaLogin(null, true);
            tela.setVisible(true);
            ajustarInterface();
            if (!ControleLogin.isAdmin()) {
                exibirBotoesEvento();
            }
        }

    }//GEN-LAST:event_jLabel3MouseClicked

    private void btnvisualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnvisualizarActionPerformed
        Eventos eventoSelecionado = obterEventoAtual();

        if (eventoSelecionado == null) {
            JOptionPane.showMessageDialog(this, "Nenhum evento selecionado.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        TelaPesquisarMatriculas telaMatriculas = new TelaPesquisarMatriculas(null, true, eventoSelecionado);
        telaMatriculas.setVisible(true);
    }//GEN-LAST:event_btnvisualizarActionPerformed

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

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                TelaCadastrarEvento dialog = new TelaCadastrarEvento(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton btncancelar;
    private javax.swing.JButton btninscricao;
    private javax.swing.JButton btnsair;
    private javax.swing.JButton btnsalvar;
    private javax.swing.JButton btnvisualizar;
    private javax.swing.JTextField cargahoraria;
    private com.toedter.calendar.JDateChooser dataevento;
    private javax.swing.JLabel excluir;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel labelcarga;
    private javax.swing.JLabel labelnome;
    private javax.swing.JTextField nome;
    private javax.swing.JTable tabelaresponsaveis;
    private javax.swing.JTextField vagas;
    // End of variables declaration//GEN-END:variables
}
