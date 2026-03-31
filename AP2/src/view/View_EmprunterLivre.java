package view;

import java.awt.Font;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JList;
import javax.swing.border.EmptyBorder;

import controller.mainMVC;
import model.ADHERENT;
import model.LIVRE;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class View_EmprunterLivre extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNumAdherent;
	private JTextField txtNomAdherent;
	private JTextField txtPrenomAdherent;

	private DefaultListModel<String> modeleLivres;
	private JList<String> listeLivres;

	private ArrayList<LIVRE> livresDisponibles;
	private ADHERENT adherentCourant;

	public View_EmprunterLivre() {
		setTitle("Emprunter un livre");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 850, 520);
		setLocationRelativeTo(null);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblTitre = new JLabel("Page Emprunter un livre");
		lblTitre.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblTitre.setBounds(280, 20, 260, 25);
		contentPane.add(lblTitre);

		JButton btnRetour = new JButton("Retour");
		btnRetour.setBounds(30, 25, 100, 25);
		contentPane.add(btnRetour);

		JLabel lblNumAdherent = new JLabel("N° carte :");
		lblNumAdherent.setBounds(160, 80, 100, 20);
		contentPane.add(lblNumAdherent);

		txtNumAdherent = new JTextField();
		txtNumAdherent.setBounds(260, 80, 150, 22);
		contentPane.add(txtNumAdherent);
		txtNumAdherent.setColumns(10);

		JButton btnRechercher = new JButton("Rechercher");
		btnRechercher.setBounds(430, 79, 120, 25);
		contentPane.add(btnRechercher);

		JLabel lblNom = new JLabel("Nom :");
		lblNom.setBounds(160, 130, 60, 20);
		contentPane.add(lblNom);

		txtNomAdherent = new JTextField();
		txtNomAdherent.setEditable(false);
		txtNomAdherent.setBounds(260, 130, 180, 22);
		contentPane.add(txtNomAdherent);
		txtNomAdherent.setColumns(10);

		JLabel lblPrenom = new JLabel("Prénom :");
		lblPrenom.setBounds(160, 170, 60, 20);
		contentPane.add(lblPrenom);

		txtPrenomAdherent = new JTextField();
		txtPrenomAdherent.setEditable(false);
		txtPrenomAdherent.setBounds(260, 170, 180, 22);
		contentPane.add(txtPrenomAdherent);
		txtPrenomAdherent.setColumns(10);

		JLabel lblLivres = new JLabel("Livres disponibles :");
		lblLivres.setBounds(160, 220, 150, 20);
		contentPane.add(lblLivres);

		modeleLivres = new DefaultListModel<String>();
		listeLivres = new JList<String>(modeleLivres);

		JScrollPane scrollPane = new JScrollPane(listeLivres);
		scrollPane.setBounds(160, 250, 500, 150);
		contentPane.add(scrollPane);

		JButton btnChargerLivres = new JButton("Afficher livres disponibles");
		btnChargerLivres.setBounds(160, 420, 210, 30);
		contentPane.add(btnChargerLivres);

		JButton btnEmprunter = new JButton("Emprunter");
		btnEmprunter.setBounds(410, 420, 140, 30);
		contentPane.add(btnEmprunter);

		JButton btnVider = new JButton("Vider");
		btnVider.setBounds(580, 420, 100, 30);
		contentPane.add(btnVider);

		btnRetour.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				View_Accueil accueil = new View_Accueil();
				accueil.setVisible(true);
				dispose();
			}
		});

		btnRechercher.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				rechercherAdherent();
			}
		});

		btnChargerLivres.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				chargerLivresDisponibles();
			}
		});

		btnEmprunter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				emprunterLivre();
			}
		});

		btnVider.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				viderChamps();
			}
		});

		livresDisponibles = new ArrayList<LIVRE>();
	}

	private void rechercherAdherent() {
		try {
			String num = txtNumAdherent.getText().trim();

			if (num.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Veuillez saisir un numéro d'adhérent.");
				return;
			}

			adherentCourant = mainMVC.getM().chercherAdherentParNumero(num);

			if (adherentCourant == null) {
				JOptionPane.showMessageDialog(this, "Aucun adhérent trouvé.");
				txtNomAdherent.setText("");
				txtPrenomAdherent.setText("");
				return;
			}

			txtNomAdherent.setText(adherentCourant.getNom());
			txtPrenomAdherent.setText(adherentCourant.getPrenom());

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Erreur BDD : " + e.getMessage());
			e.printStackTrace();
		}
	}

	private void chargerLivresDisponibles() {
		try {
			mainMVC.getM().getall();
			livresDisponibles = mainMVC.getM().getLivresDisponibles();

			modeleLivres.clear();

			if (livresDisponibles.isEmpty()) {
				modeleLivres.addElement("Aucun livre disponible");
				return;
			}

			for (LIVRE livre : livresDisponibles) {
				modeleLivres.addElement(livre.getISBN() + " - " + livre.getTitre());
			}

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Erreur BDD : " + e.getMessage());
			e.printStackTrace();
		}
	}

	private void emprunterLivre() {
		try {
			if (adherentCourant == null) {
				JOptionPane.showMessageDialog(this, "Veuillez d'abord rechercher un adhérent.");
				return;
			}

			int index = listeLivres.getSelectedIndex();

			if (index == -1 || livresDisponibles.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Veuillez sélectionner un livre.");
				return;
			}

			LIVRE livreChoisi = livresDisponibles.get(index);

			mainMVC.getM().emprunterLivre(livreChoisi.getISBN(), adherentCourant.getNum());

			JOptionPane.showMessageDialog(this, "Livre emprunté avec succès.");

			chargerLivresDisponibles();

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Erreur lors de l'emprunt : " + e.getMessage());
			e.printStackTrace();
		}
	}

	private void viderChamps() {
		adherentCourant = null;
		txtNumAdherent.setText("");
		txtNomAdherent.setText("");
		txtPrenomAdherent.setText("");
		modeleLivres.clear();
		livresDisponibles.clear();
	}
}