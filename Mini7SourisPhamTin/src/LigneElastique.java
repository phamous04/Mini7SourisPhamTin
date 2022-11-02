import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.Line2D;

import javax.swing.JPanel;

/**
 * Permet d'afficher une ligne dont l'extremite est determinee par le mouvement
 * du curseur
 *
 */
public class LigneElastique extends JPanel {
	/** identifiant de classe **/
	private static final long serialVersionUID = 1L;
	/** extremites de la ligne a tracer **/
	private int x1 = 0, y1 = 0, x2 = 0, y2 = 0;
	/** la ligne tracee par l'utilisateur **/
	private Line2D.Double ligne;
	/** variable permettant d'afficher le point rouge **/
	private boolean afficher = false;

	/**
	 * Constructeur
	 */
	public LigneElastique() {
		addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				afficher = true;
				x1 = e.getX();
				y1 = e.getY();

				if (e.getClickCount() == 2) {
					x1 = 0;
					y1 = 0;
					x2 = 0;
					y2 = 0;
				}

				repaint();
			}
		});
		addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseMoved(MouseEvent e) {

				x2 = e.getX();
				y2 = e.getY();

				afficher = true;
				repaint();
			}
		});
		setBackground(new Color(190, 190, 210));
	}// fin constructeur

	/**
	 * Methode qui dessinera la ligne en fonction du dernier clic et de la position
	 * du curseur
	 * 
	 * @param g Le contexte graphique
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;

		ligne = new Line2D.Double(x1, y1, x2, y2);
		g2d.setColor(Color.red);
		if (afficher) {
			g2d.draw(ligne);
		}

	}// fin paintComponent

}// fin classe
