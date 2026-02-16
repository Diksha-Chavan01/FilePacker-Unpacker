import javax.swing.*;
import java.awt.event.*;
import java.io.*;

// Unpacker Logic 
class MarvellousUnpacker {
    private String PackName;

    public MarvellousUnpacker(String packName) {
        this.PackName = packName;
    }

    public void UnpackingActivity() {
        try {
            System.out.println("-----------------------------------------------------------------------------");
            System.out.println("----------------------Marvellous Packer Unpacker-----------------------------");
            System.out.println("-----------------------------------------------------------------------------");
            System.out.println("--------------------------Unpacking Activity---------------------------------");
            System.out.println("-----------------------------------------------------------------------------");

            String Header;
            File fobjnew;
            int FileSize, iRet, iCountFile = 0;
            File fobj = new File(PackName);

            if (!fobj.exists()) {
                System.out.println("Unable to access Packed File");
                return;
            }

            System.out.println("Packed file gets successfully opened");
            FileInputStream fiobj = new FileInputStream(fobj);
            byte HeaderBuffer[] = new byte[100];

            while ((iRet = fiobj.read(HeaderBuffer, 0, 100)) != -1) {
                Header = new String(HeaderBuffer).trim();
                String Tokens[] = Header.split(" ");

                fobjnew = new File(Tokens[0]);
                fobjnew.createNewFile();

                FileSize = Integer.parseInt(Tokens[1]);
                byte Buffer[] = new byte[FileSize];
                FileOutputStream foobj = new FileOutputStream(fobjnew);

                fiobj.read(Buffer, 0, FileSize);
                foobj.write(Buffer, 0, FileSize);

                System.out.println("File unpacked: " + Tokens[0]);
                foobj.close();
                iCountFile++;
            }

            fiobj.close();
            System.out.println("Unpacking done. Total files unpacked : " + iCountFile);

        } catch (Exception eobj) {
            System.out.println("Exception: " + eobj);
        }
    }
}

// GUI Class
class GUIUnpacker implements ActionListener {
    JFrame frame;
    JLabel lblFile;
    JTextField txtFile;
    JButton btnUnpack;
    JTextArea console;

    public GUIUnpacker(String title, int width, int height) {
        frame = new JFrame(title);
        frame.setLayout(null);

        lblFile = new JLabel("Packed File Name:");
        lblFile.setBounds(50, 40, 120, 25);

        txtFile = new JTextField();
        txtFile.setBounds(180, 40, 160, 25);

        btnUnpack = new JButton("UNPACK");
        btnUnpack.setBounds(140, 80, 100, 30);
        btnUnpack.addActionListener(this);

        console = new JTextArea();
        console.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(console);
        scrollPane.setBounds(30, 130, 330, 180);

        frame.add(lblFile);
        frame.add(txtFile);
        frame.add(btnUnpack);
        frame.add(scrollPane);

        frame.setSize(width, height);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        String file = txtFile.getText();

        if (file.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please enter the packed file name!");
            return;
        }

        try {
            redirectConsole();
            MarvellousUnpacker unpacker = new MarvellousUnpacker(file);
            unpacker.UnpackingActivity();
            JOptionPane.showMessageDialog(frame, "Unpacking Completed Successfully!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
        }
    }

    private void redirectConsole() {
        OutputStream out = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                console.append(String.valueOf((char) b));
            }
        };
        System.setOut(new PrintStream(out, true));
    }
}// End of GUI

// Main class
public class GUIUnpackerApp {
    public static void main(String[] args) {
        new GUIUnpacker("Marvellous Unpacker", 400, 380);
    }
}// End of main class
