import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

import javax.swing.JPanel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

/**
 * Permet a un utilisateur d'afficher des formes
 * en fonction du nombre de clics effectues
 *@author Tin Pham
 */
public class FormesColorees extends JPanel {
	/** identifiant de classe **/
	private static final long serialVersionUID = 1L;
	/** compteur de clics faits par l'utilisateur **/
	private int nbClics=0;
	/** drapeau permettant de gerr l'affichage du texte **/
	private boolean afficherTexte=false;

	/**
	 * Constructeur
	 */
	public FormesColorees() {
		addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getButton() == MouseEvent.BUTTON1) {
					nbClics = nbClics +1;
					if(nbClics == 4) {
						nbClics = 0;
					}
				}
				repaint();
			}
		});
		addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseMoved(MouseEvent e) {
				afficherTexte=true;
				repaint();
			}
		});
		setBackground(Color.black);
	}//fin constructeur
	
	/**
	 * Methode qui dessine les formes en fonction
	 * du nombre de clics
	 * @param g Le contexte graphique
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;

		Ellipse2D.Double cercleRouge = new Ellipse2D.Double(10, 15, 40, 80);
		g2d.setColor(Color.red);
		if(nbClics >= 1) {
		g2d.fill(cercleRouge);
		}
		
		Rectangle2D.Double recBleu = new Rectangle2D.Double(100, 95, 140, 80);
		g2d.setColor(Color.blue);
		if(nbClics >= 2) {
		g2d.fill(recBleu);
		}

		Ellipse2D.Double cercleJaune = new Ellipse2D.Double(250, 15, 100, 100);
		g2d.setColor(Color.yellow);
		if(nbClics >= 3) {
		g2d.fill(cercleJaune);
		}
		
		g2d.setColor(Color.red);
		if(afficherTexte) {
		g2d.drawString("Test de survol", 100, 80 );
		}
	} //fin methode

	
} //fin classe
