package view;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class View_Accueil extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public View_Accueil() {
		setTitle("Bibliothèque - Accueil");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 915, 596);
		setLocationRelativeTo(null);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnCreerAdherent = new JButton("Créer adhérent");
		btnCreerAdherent.setBounds(353, 180, 200, 40);
		contentPane.add(btnCreerAdherent);

		btnCreerAdherent.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				View_CreationAdherent creation = new View_CreationAdherent();
				creation.setVisible(true);
				dispose();
			}
		});

		JLabel lblTitre = new JLabel("Gestion de la Bibliothèque");
		lblTitre.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblTitre.setBounds(332, 54, 320, 30);
		contentPane.add(lblTitre);

		JButton btnProfil = new JButton("Profil adhérent");
		btnProfil.setBounds(353, 131, 200, 40);
		contentPane.add(btnProfil);

		JButton btnListeLivres = new JButton("Liste des livres");
		btnListeLivres.setBounds(353, 231, 200, 40);
		contentPane.add(btnListeLivres);

		JButton btnEmprunterLivre = new JButton("Emprunter un livre");
		btnEmprunterLivre.setBounds(353, 282, 200, 40);
		contentPane.add(btnEmprunterLivre);
		
		JButton btnRendreLivre = new JButton("Rendre un livre");
		btnRendreLivre.setBounds(353, 333, 200, 40);
		contentPane.add(btnRendreLivre);

		btnRendreLivre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					View_RendreLivre rendre = new View_RendreLivre();
					rendre.setVisible(true);
					dispose();
				} catch (Exception ex) {
					ex.printStackTrace();
				}
			}
		});

		btnEmprunterLivre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					View_EmprunterLivre emprunt = new View_EmprunterLivre();
					emprunt.setVisible(true);
					dispose();
				} catch (Exception ex) {
					ex.printStackTrace();
				}
			}
		});
		
		btnProfil.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					View_Profil profil = new View_Profil();
					profil.setVisible(true);
					dispose(); // ferme la page d'accueil
				} catch (Exception ex) {
					ex.printStackTrace();
				}
			}
		});

		btnListeLivres.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					View_Livre livre = new View_Livre();
					livre.setVisible(true);
					dispose(); // ferme la page d'accueil
				} catch (Exception ex) {
					ex.printStackTrace();
				}
			}
		});
	}
}