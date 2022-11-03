import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

/**
 * Application pour tester certains evenements de la souris
 *@author Tin Pham
 */

public class Application extends JFrame {
	/** identifiant de classe **/
	private static final long serialVersionUID = 1L;
	/** conteneur principal sur lequel les composants sont places **/
	private JPanel contentPane;

	/**
	 * Demarrage
	 * @param args Parametres de commande d'execution
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Application frame = new Application();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}//fin main

	/**
	 * Constructeur de l'interface (de l'application)
	 */
	public Application() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 824, 627);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(135, 206, 250));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		FormesColorees formesSouris = new FormesColorees();
		formesSouris.setBounds(17, 11, 408, 198);
		contentPane.add(formesSouris);
		
		LigneElastique ligneSouris = new LigneElastique();
		ligneSouris.setBounds(17, 220, 408, 321);
		contentPane.add(ligneSouris);
		
		JButton btnQuitter = new JButton("Quitter");
		btnQuitter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnQuitter.setBounds(178, 552, 89, 28);
		contentPane.add(btnQuitter);
		
		FormesColorees formesColorees = new FormesColorees();
		formesColorees.setBounds(455, 11, 343, 198);
		contentPane.add(formesColorees);
		
		LigneElastique ligneElastique = new LigneElastique();
		ligneElastique.setBounds(455, 220, 343, 321);
		contentPane.add(ligneElastique);
	}//fin constructeur
}
