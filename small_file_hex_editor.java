import java.awt.*;  
import java.awt.event.*;  
import javax.swing.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

public class small_file_hex_editor extends JFrame implements ActionListener {  

	private JButton[] mybuttons;
	private ArrayList<Integer> mybytes = null;	
	small_file_hex_editor() {
		
		super("small_file_hex_editor");

		mybytes = new ArrayList<>();
 
		setVisible(false);  
	}

        public boolean ReadFile() {
		String fileName = ".\\test.txt";

        	// Use try-with-resources to automatically close the stream
        	try (FileInputStream fis = new FileInputStream(fileName)) {
            		int dataByte; // Variable to store each byte (as an integer)

            		System.out.println("Reading file: " + fileName);

            		// Read one byte at a time. The read() method returns -1 when the end of the file is reached.
            		while ((dataByte = fis.read()) != -1) {
                		mybytes.add(dataByte); 
            		}

            		System.out.println("\nFinished reading file.");
			return true;

        	} catch (IOException ex) {
            		// Catch an IOException if the file is not found or other I/O errors occur
            		System.err.println("An I/O error occurred: " + ex.getMessage());
            		ex.printStackTrace();
			return false;
        	}
	}//ReadFile

	public void MakeButtons() {	
		System.out.println("mybytes.size=" + mybytes.size());
		mybuttons = new JButton[mybytes.size()];
		int xx  = 10;
		int yy  = 30;
		int buttonindex = 0;
		int col = 0;
		
		while (buttonindex < mybytes.size())
		{

			mybuttons[buttonindex] = new JButton();
			mybuttons[buttonindex].setActionCommand(Integer.toString(buttonindex));
			mybuttons[buttonindex].setBounds(xx, yy, 60, 60);
			mybuttons[buttonindex].addActionListener(this);
			String hexstr = String.format("x%02x", mybytes.get(buttonindex));
			if (mybytes.get(buttonindex) >= 32 && mybytes.get(buttonindex) <= 126)
			{
				int myint = mybytes.get(buttonindex);
				char mychar = (char) myint;
				mybuttons[buttonindex].setText("<html>" + hexstr + "<br>" + String.valueOf(mybytes.get(buttonindex)) + "<br>" + mychar + "</html>");
			}
			else
				mybuttons[buttonindex].setText("<html>" + hexstr + "<br>" + String.valueOf(mybytes.get(buttonindex)) + "</html>");
			add(mybuttons[buttonindex]);
			buttonindex++;
			col++;
			if (col != 15)
			{
				xx += 70;
			}
			else
			{
				col = 0;
				xx = 10;
				yy += 70;
			}
		}
    
		setSize(1150,350);  
		setLayout(null);  
		setVisible(true);
	}
  
	public void actionPerformed(ActionEvent e) {  
		
		Object myobj = e.getSource();
		JButton mybutton = (JButton)myobj;
		String actstr = mybutton.getActionCommand();
		int ii = Integer.parseInt(actstr);

                System.out.println(ii);
		
	}  
	
	public static void main(String[] args) {  
		small_file_hex_editor myframe = new small_file_hex_editor();
		myframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		boolean readok = myframe.ReadFile();
		if (readok)
		{
			System.out.println("readok=" + readok);
			myframe.MakeButtons();
		}
	}  
}//class

