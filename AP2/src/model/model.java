package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class model {
	private ArrayList<ADHERENT> listadherent;
	private ArrayList<AUTEUR> listauteur;
	private ArrayList<LIVRE> listlivre;

	private Connection conn;

	public ArrayList<ADHERENT> getListadherent() {
		return listadherent;
	}

	public void setListadherent(ArrayList<ADHERENT> listadherent) {
		this.listadherent = listadherent;
	}

	public ArrayList<AUTEUR> getListauteur() {
		return listauteur;
	}

	public void setListauteur(ArrayList<AUTEUR> listauteur) {
		this.listauteur = listauteur;
	}

	public ArrayList<LIVRE> getListlivre() {
		return listlivre;
	}

	public void setListlivre(ArrayList<LIVRE> listlivre) {
		this.listlivre = listlivre;
	}

	public model() throws ClassNotFoundException, SQLException {
		listlivre = new ArrayList<LIVRE>();
		listadherent = new ArrayList<ADHERENT>();
		listauteur = new ArrayList<AUTEUR>();

		String BDD = "ap2_2026";
		String url = "jdbc:mysql://localhost:3306/" + BDD
				+ "?useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC";
		String user = "root";
		String mdp = "root";

		Class.forName("com.mysql.jdbc.Driver");
		conn = DriverManager.getConnection(url, user, mdp);
		System.out.println("Connexion BDD OK");
	}

	public void getall() throws SQLException {
		listlivre.clear();
		listauteur.clear();
		listadherent.clear();

		Statement stmt = conn.createStatement();

		// AUTEURS
		ResultSet resultat = stmt.executeQuery("SELECT num, nom, prenom, date_naissance, description FROM auteur");
		while (resultat.next()) {
			AUTEUR a = new AUTEUR(
					resultat.getString(1),
					resultat.getString(2),
					resultat.getString(3),
					resultat.getString(4),
					resultat.getString(5));
			listauteur.add(a);
		}

		// ADHERENTS
		resultat = stmt.executeQuery("SELECT * FROM adherent");
		while (resultat.next()) {
			ADHERENT ad = new ADHERENT(
					resultat.getString(1),
					resultat.getString(2),
					resultat.getString(3),
					resultat.getString(4),
					new ArrayList<LIVRE>());
			listadherent.add(ad);
		}

		// LIVRES
		resultat = stmt.executeQuery("SELECT * FROM livre");
		while (resultat.next()) {
			AUTEUR a = null;
			ADHERENT ad = null;

			String numAuteur = resultat.getString("auteur");
			if (numAuteur != null) {
				a = findAuteur(numAuteur);
			}

			String numAdherent = resultat.getString("adherent");
			if (numAdherent != null) {
				ad = findAdherent(numAdherent);
			}

			LIVRE l = new LIVRE(
					resultat.getString("ISBN"),
					resultat.getString("titre"),
					resultat.getFloat("prix"),
					a,
					ad);

			listlivre.add(l);

			if (ad != null) {
				ad.getListLivre().add(l);
			}
		}
	}

	public AUTEUR findAuteur(String num) {
		for (int i = 0; i < listauteur.size(); i++) {
			if (num.equals(listauteur.get(i).getNum())) {
				return listauteur.get(i);
			}
		}
		return null;
	}

	public ADHERENT findAdherent(String num) {
		for (int i = 0; i < listadherent.size(); i++) {
			if (num.equals(listadherent.get(i).getNum())) {
				return listadherent.get(i);
			}
		}
		return null;
	}

	public LIVRE findLivre(String num) {
		for (int i = 0; i < listlivre.size(); i++) {
			if (num.equals(listlivre.get(i).getISBN())) {
				return listlivre.get(i);
			}
		}
		return null;
	}

	public ADHERENT chercherAdherentParNumero(String num) throws SQLException {
		getall();
		return findAdherent(num);
	}

	public void updateEmail(String numAdherent, String emailAdherent) throws SQLException {
		String requete = "UPDATE adherent SET email = ? WHERE num = ?";
		PreparedStatement pstmt = conn.prepareStatement(requete);
		pstmt.setString(1, emailAdherent);
		pstmt.setString(2, numAdherent);
		pstmt.executeUpdate();

		ADHERENT ad = findAdherent(numAdherent);
		if (ad != null) {
			ad.setEmail(emailAdherent);
		}
	}
	public void ajouterAdherent(String num, String nom, String prenom, String email) throws SQLException {
		String requeteCheck = "SELECT * FROM adherent WHERE num = ?";
		PreparedStatement pstmtCheck = conn.prepareStatement(requeteCheck);
		pstmtCheck.setString(1, num);
		ResultSet rs = pstmtCheck.executeQuery();

		if (rs.next()) {
			throw new SQLException("Un adhérent avec ce numéro existe déjà.");
		}

		String requeteInsert = "INSERT INTO adherent (num, nom, prenom, email) VALUES (?, ?, ?, ?)";
		PreparedStatement pstmtInsert = conn.prepareStatement(requeteInsert);
		pstmtInsert.setString(1, num);
		pstmtInsert.setString(2, nom);
		pstmtInsert.setString(3, prenom);
		pstmtInsert.setString(4, email);
		pstmtInsert.executeUpdate();

		ADHERENT nouvelAdherent = new ADHERENT(num, nom, prenom, email, new ArrayList<LIVRE>());
		listadherent.add(nouvelAdherent);
	}
	public ArrayList<LIVRE> getLivresDisponibles() throws SQLException {
		getall();

		ArrayList<LIVRE> disponibles = new ArrayList<LIVRE>();

		for (LIVRE livre : listlivre) {
			if (livre.getEmprunteur() == null) {
				disponibles.add(livre);
			}
		}

		return disponibles;
	}

	public void emprunterLivre(String isbn, String numAdherent) throws SQLException {
		String requeteCheckLivre = "SELECT adherent FROM livre WHERE ISBN = ?";
		PreparedStatement pstmtCheckLivre = conn.prepareStatement(requeteCheckLivre);
		pstmtCheckLivre.setString(1, isbn);
		ResultSet rsLivre = pstmtCheckLivre.executeQuery();

		if (!rsLivre.next()) {
			throw new SQLException("Livre introuvable.");
		}

		String dejaEmprunte = rsLivre.getString("adherent");
		if (dejaEmprunte != null) {
			throw new SQLException("Ce livre est déjà emprunté.");
		}

		String requeteCheckAdherent = "SELECT num FROM adherent WHERE num = ?";
		PreparedStatement pstmtCheckAdherent = conn.prepareStatement(requeteCheckAdherent);
		pstmtCheckAdherent.setString(1, numAdherent);
		ResultSet rsAdherent = pstmtCheckAdherent.executeQuery();

		if (!rsAdherent.next()) {
			throw new SQLException("Adhérent introuvable.");
		}

		String requeteUpdate = "UPDATE livre SET adherent = ? WHERE ISBN = ?";
		PreparedStatement pstmtUpdate = conn.prepareStatement(requeteUpdate);
		pstmtUpdate.setString(1, numAdherent);
		pstmtUpdate.setString(2, isbn);
		pstmtUpdate.executeUpdate();

		getall();
	}
	
	public ArrayList<LIVRE> getLivresEmpruntesParAdherent(String numAdherent) throws SQLException {
		getall();

		ArrayList<LIVRE> empruntes = new ArrayList<LIVRE>();

		for (LIVRE livre : listlivre) {
			if (livre.getEmprunteur() != null && livre.getEmprunteur().getNum().equals(numAdherent)) {
				empruntes.add(livre);
			}
		}

		return empruntes;
	}

	public void rendreLivre(String isbn, String numAdherent) throws SQLException {
		String requeteCheckLivre = "SELECT adherent FROM livre WHERE ISBN = ?";
		PreparedStatement pstmtCheckLivre = conn.prepareStatement(requeteCheckLivre);
		pstmtCheckLivre.setString(1, isbn);
		ResultSet rsLivre = pstmtCheckLivre.executeQuery();

		if (!rsLivre.next()) {
			throw new SQLException("Livre introuvable.");
		}

		String emprunteurActuel = rsLivre.getString("adherent");

		if (emprunteurActuel == null) {
			throw new SQLException("Ce livre n'est pas emprunté.");
		}

		if (!emprunteurActuel.equals(numAdherent)) {
			throw new SQLException("Ce livre n'est pas emprunté par cet adhérent.");
		}

		String requeteUpdate = "UPDATE livre SET adherent = NULL WHERE ISBN = ?";
		PreparedStatement pstmtUpdate = conn.prepareStatement(requeteUpdate);
		pstmtUpdate.setString(1, isbn);
		pstmtUpdate.executeUpdate();

		getall();
	}
	
}

