package view;

import java.awt.Font;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import controller.mainMVC;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class View_CreationAdherent extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNum;
	private JTextField txtNom;
	private JTextField txtPrenom;
	private JTextField txtEmail;

	public static void main(String[] args) {
		try {
			View_CreationAdherent frame = new View_CreationAdherent();
			frame.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public View_CreationAdherent() {
		setTitle("Création adhérent");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 700, 500);
		setLocationRelativeTo(null);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblTitre = new JLabel("Créer un nouvel adhérent");
		lblTitre.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblTitre.setBounds(210, 30, 280, 30);
		contentPane.add(lblTitre);

		JLabel lblNum = new JLabel("Numéro :");
		lblNum.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNum.setBounds(160, 110, 100, 25);
		contentPane.add(lblNum);

		txtNum = new JTextField();
		txtNum.setBounds(270, 110, 200, 25);
		contentPane.add(txtNum);
		txtNum.setColumns(10);

		JLabel lblNom = new JLabel("Nom :");
		lblNom.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNom.setBounds(160, 160, 100, 25);
		contentPane.add(lblNom);

		txtNom = new JTextField();
		txtNom.setBounds(270, 160, 200, 25);
		contentPane.add(txtNom);
		txtNom.setColumns(10);

		JLabel lblPrenom = new JLabel("Prénom :");
		lblPrenom.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblPrenom.setBounds(160, 210, 100, 25);
		contentPane.add(lblPrenom);

		txtPrenom = new JTextField();
		txtPrenom.setBounds(270, 210, 200, 25);
		contentPane.add(txtPrenom);
		txtPrenom.setColumns(10);

		JLabel lblEmail = new JLabel("Email :");
		lblEmail.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblEmail.setBounds(160, 260, 100, 25);
		contentPane.add(lblEmail);

		txtEmail = new JTextField();
		txtEmail.setBounds(270, 260, 200, 25);
		contentPane.add(txtEmail);
		txtEmail.setColumns(10);

		JButton btnValider = new JButton("Valider");
		btnValider.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				validerCreation();
			}
		});
		btnValider.setBounds(140, 350, 120, 35);
		contentPane.add(btnValider);

		JButton btnVider = new JButton("Vider");
		btnVider.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				viderChamps();
			}
		});
		btnVider.setBounds(290, 350, 120, 35);
		contentPane.add(btnVider);

		JButton btnRetour = new JButton("Retour");
		btnRetour.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				View_Accueil accueil = new View_Accueil();
				accueil.setVisible(true);
				dispose();
			}
		});
		btnRetour.setBounds(440, 350, 120, 35);
		contentPane.add(btnRetour);
	}

	private void validerCreation() {
		try {
			String num = txtNum.getText().trim();
			String nom = txtNom.getText().trim();
			String prenom = txtPrenom.getText().trim();
			String email = txtEmail.getText().trim();

			if (num.isEmpty() || nom.isEmpty() || prenom.isEmpty() || email.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs.");
				return;
			}

			mainMVC.getM().ajouterAdherent(num, nom, prenom, email);
			JOptionPane.showMessageDialog(this, "Adhérent ajouté avec succès.");
			viderChamps();

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Erreur BDD : " + e.getMessage());
			e.printStackTrace();
		}
	}

	private void viderChamps() {
		txtNum.setText("");
		txtNom.setText("");
		txtPrenom.setText("");
		txtEmail.setText("");
	}
}