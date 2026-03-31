package view;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JOptionPane;

import controller.mainMVC;
import model.LIVRE;
import model.ADHERENT;
import model.AUTEUR;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.SQLException;
import java.util.ArrayList;

public class View_Livre extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextArea textArea;

	public View_Livre() {
		setTitle("Liste des livres");
		setBounds(100, 100, 900, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		getContentPane().setLayout(null);

		textArea = new JTextArea();
		textArea.setEditable(false);

		JScrollPane scrollPane = new JScrollPane(textArea);
		scrollPane.setBounds(40, 40, 800, 400);
		getContentPane().add(scrollPane);

		JButton btnAfficher = new JButton("Afficher les livres");
		btnAfficher.setBounds(120, 470, 200, 40);
		getContentPane().add(btnAfficher);

		JButton btnRetour = new JButton("Retour");
		btnRetour.setBounds(500, 470, 200, 40);
		getContentPane().add(btnRetour);

		btnAfficher.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				afficherLivres();
			}
		});

		btnRetour.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				View_Accueil accueil = new View_Accueil();
				accueil.setVisible(true);
				dispose();
			}
		});

		// Affichage automatique à l'ouverture
		afficherLivres();
	}

	private void afficherLivres() {
		try {
			mainMVC.getM().getall();
			ArrayList<LIVRE> liste = mainMVC.getM().getListlivre();

			textArea.setText("");
			textArea.append("===== LISTE DES LIVRES =====\n\n");

			for (LIVRE livre : liste) {
				String isbn = livre.getISBN();
				String titre = livre.getTitre();
				float prix = livre.getPrix();

				AUTEUR auteur = livre.getAuteur();
				String nomAuteur = "Inconnu";
				if (auteur != null) {
					nomAuteur = auteur.getPrenom() + " " + auteur.getNom();
				}

				ADHERENT emprunteur = livre.getEmprunteur();
				String statut;
				if (emprunteur == null) {
					statut = "Disponible";
				} else {
					statut = "Déjà réservé par : " + emprunteur.getPrenom() + " " + emprunteur.getNom()
							+ " (" + emprunteur.getNum() + ")";
				}

				textArea.append("ISBN : " + isbn + "\n");
				textArea.append("Titre : " + titre + "\n");
				textArea.append("Prix : " + prix + " €\n");
				textArea.append("Auteur : " + nomAuteur + "\n");
				textArea.append("Statut : " + statut + "\n");
				textArea.append("--------------------------------------------------\n");
			}

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Erreur BDD : " + e.getMessage());
			e.printStackTrace();
		}
	}
}