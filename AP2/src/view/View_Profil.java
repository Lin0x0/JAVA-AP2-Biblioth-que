package view;

import java.awt.EventQueue;
import java.sql.SQLException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.JScrollPane;

import controller.mainMVC;
import model.ADHERENT;
import model.LIVRE;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class View_Profil extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNumCarte;
	private JTextField txtNom;
	private JTextField txtPrenom;
	private JTextField txtEmail;
	private JList<String> listLivres;
	private DefaultListModel<String> modeleListe;

	private ADHERENT adherentCourant;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					View_Profil frame = new View_Profil();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public View_Profil() throws SQLException {
		setTitle("Profil adhérent");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 820, 520);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblTitre = new JLabel("Page Profil Adhérent");
		lblTitre.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblTitre.setBounds(280, 20, 250, 25);
		contentPane.add(lblTitre);

		JLabel lblNumCarte = new JLabel("N° de carte :");
		lblNumCarte.setBounds(220, 70, 100, 20);
		contentPane.add(lblNumCarte);

		txtNumCarte = new JTextField();
		txtNumCarte.setBounds(320, 70, 140, 22);
		contentPane.add(txtNumCarte);
		txtNumCarte.setColumns(10);

		JButton btnRechercher = new JButton("Rechercher");
		btnRechercher.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				rechercherAdherent();
			}
		});
		btnRechercher.setBounds(480, 69, 120, 25);
		contentPane.add(btnRechercher);

		JPanel panel = new JPanel();
		panel.setBounds(70, 120, 660, 310);
		contentPane.add(panel);
		panel.setLayout(null);

		JLabel lblNom = new JLabel("Nom :");
		lblNom.setBounds(40, 30, 80, 20);
		panel.add(lblNom);

		txtNom = new JTextField();
		txtNom.setEditable(false);
		txtNom.setBounds(130, 30, 180, 22);
		panel.add(txtNom);
		txtNom.setColumns(10);

		JLabel lblPrenom = new JLabel("Prénom :");
		lblPrenom.setBounds(40, 80, 80, 20);
		panel.add(lblPrenom);

		txtPrenom = new JTextField();
		txtPrenom.setEditable(false);
		txtPrenom.setBounds(130, 80, 180, 22);
		panel.add(txtPrenom);
		txtPrenom.setColumns(10);

		JLabel lblEmail = new JLabel("Email :");
		lblEmail.setBounds(40, 130, 80, 20);
		panel.add(lblEmail);

		txtEmail = new JTextField();
		txtEmail.setBounds(130, 130, 250, 22);
		panel.add(txtEmail);
		txtEmail.setColumns(10);

		JButton btnEnregistrer = new JButton("Enregistrer email");
		btnEnregistrer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				modifierEmail();
			}
		});
		btnEnregistrer.setBounds(130, 180, 160, 25);
		panel.add(btnEnregistrer);

		JLabel lblLivres = new JLabel("Livres empruntés :");
		lblLivres.setBounds(430, 30, 140, 20);
		panel.add(lblLivres);

		modeleListe = new DefaultListModel<String>();
		listLivres = new JList<String>(modeleListe);

		JScrollPane scrollPane = new JScrollPane(listLivres);
		scrollPane.setBounds(400, 60, 220, 180);
		panel.add(scrollPane);

		JButton btnVider = new JButton("Vider");
		btnVider.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				viderChamps();
			}
		});
		btnVider.setBounds(40, 260, 100, 25);
		panel.add(btnVider);
		
		JButton Accueil = new JButton("Retour");
		Accueil.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					View_Accueil accueil = new View_Accueil();
					accueil.setVisible(true);
					dispose();
				}
			});
		Accueil.setBounds(67, 37, 89, 23);
		contentPane.add(Accueil);
	}

	private void rechercherAdherent() {
		try {
			String num = txtNumCarte.getText().trim();

			if (num.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Veuillez saisir un numéro de carte.");
				return;
			}

			adherentCourant = mainMVC.getM().chercherAdherentParNumero(num);

			if (adherentCourant == null) {
				JOptionPane.showMessageDialog(this, "Aucun adhérent trouvé pour le numéro : " + num);
				viderChamps();
				return;
			}

			txtNom.setText(adherentCourant.getNom());
			txtPrenom.setText(adherentCourant.getPrenom());
			txtEmail.setText(adherentCourant.getEmail());

			modeleListe.clear();
			if (adherentCourant.getListLivre().isEmpty()) {
				modeleListe.addElement("Aucun livre emprunté");
			} else {
				for (LIVRE livre : adherentCourant.getListLivre()) {
					modeleListe.addElement(livre.getTitre() + " (" + livre.getISBN() + ")");
				}
			}

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Erreur BDD : " + e.getMessage());
			e.printStackTrace();
		}
	}

	private void modifierEmail() {
		try {
			if (adherentCourant == null) {
				JOptionPane.showMessageDialog(this, "Veuillez d'abord rechercher un adhérent.");
				return;
			}

			String nouvelEmail = txtEmail.getText().trim();

			if (nouvelEmail.isEmpty()) {
				JOptionPane.showMessageDialog(this, "L'email ne peut pas être vide.");
				return;
			}

			mainMVC.getM().updateEmail(adherentCourant.getNum(), nouvelEmail);
			JOptionPane.showMessageDialog(this, "Email mis à jour avec succès.");

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Erreur lors de la mise à jour : " + e.getMessage());
			e.printStackTrace();
		}
	}

	private void viderChamps() {
		adherentCourant = null;
		txtNom.setText("");
		txtPrenom.setText("");
		txtEmail.setText("");
		modeleListe.clear();
	}
}