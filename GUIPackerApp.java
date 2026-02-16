import javax.swing.*;
import java.awt.event.*;
import java.io.*;

// Packer Logic  
class MarvellousPacker {
    private String PackName;
    private String DirName;

    public MarvellousPacker(String packName, String dirName) {
        this.PackName = packName;
        this.DirName = dirName;
    }

    public void PackingActivity() {
        try {
            System.out.println("-----------------------------------------------------------------------------");
            System.out.println("----------------------Marvellous Packer Unpacker-----------------------------");
            System.out.println("-----------------------------------------------------------------------------");
            System.out.println("--------------------------Packing Activity-----------------------------------");
            System.out.println("-----------------------------------------------------------------------------");

            int i = 0, j = 0, iRet = 0, iCountFile = 0;

            File fobj = new File(DirName);

            // Check the existence of directory
            if ((fobj.exists()) && (fobj.isDirectory())) {
                System.out.println(DirName + " is successfully opened");

                File Packobj = new File(PackName);

                // Create a packed file
                boolean bRet = Packobj.createNewFile();

                if (bRet == false) {
                    System.out.println("Unable to create pack file");
                    return;
                }

                System.out.println("Packed file gets successfully created with name : " + PackName);

                // Retrieve all files from directory
                File Arr[] = fobj.listFiles();

                // Packed file object
                FileOutputStream foobj = new FileOutputStream(Packobj);

                // Buffer for read and write activity
                byte Buffer[] = new byte[1024];

                String Header = null;

                // Directory traversal
                for (i = 0; i < Arr.length; i++) {
                    Header = Arr[i].getName() + " " + Arr[i].length();

                    // Loop to form 100 bytes header
                    for (j = Header.length(); j < 100; j++) {
                        Header = Header + " ";
                    }

                    // Write Header into packed file
                    foobj.write(Header.getBytes());

                    // Open file from directory for reading
                    FileInputStream fiobj = new FileInputStream(Arr[i]);

                    // Write contents of file into packed file
                    while ((iRet = fiobj.read(Buffer)) != -1) {
                        foobj.write(Buffer, 0, iRet);
                        System.out.println("File name Scanned : " + Arr[i].getName());
                        System.out.println("File size read is : " + iRet);
                    }

                    fiobj.close();
                    iCountFile++;
                }

                System.out.println("Packing activity done");

                System.out.println("-----------------------------------------------------------------------------");
                System.out.println("------------------------------Statistical Report-----------------------------");
                System.out.println("-----------------------------------------------------------------------------");
                System.out.println("Total files packed : " + iCountFile);
                System.out.println("-----------------------------------------------------------------------------");
                System.out.println("-----------------------Thank you for using our Application-------------------");
                System.out.println("-----------------------------------------------------------------------------");
            } else {
                System.out.println("There is no such directory");
            }
        } catch (Exception eobj) {
            System.out.println("Exception occurred: " + eobj);
        }
    }
}

// GUI Class 
class Packer implements ActionListener {
    public JFrame fobj;
    public JLabel FolderLabel, FileLabel;
    public JTextField folderField, fileField;
    public JButton packButton;

    public Packer(String Title, int Width, int Height) {
        fobj = new JFrame();

        FolderLabel = new JLabel("Folder Name");
        FolderLabel.setBounds(50, 50, 100, 30);

        folderField = new JTextField();
        folderField.setBounds(150, 50, 150, 30);

        FileLabel = new JLabel("File Name");
        FileLabel.setBounds(50, 100, 100, 30);

        fileField = new JTextField();
        fileField.setBounds(150, 100, 150, 30);

        packButton = new JButton("PACK");
        packButton.setBounds(150, 150, 100, 30);

        fobj.add(packButton);
        fobj.add(folderField);
        fobj.add(fileField);
        fobj.add(FolderLabel);
        fobj.add(FileLabel);

        packButton.addActionListener(this);

        fobj.setLayout(null);
        fobj.setTitle(Title);
        fobj.setSize(Width, Height);
        fobj.setVisible(true);
        fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent aobj) {
        String folder = folderField.getText();
        String file = fileField.getText();

        if (folder.isEmpty() || file.isEmpty()) {
            JOptionPane.showMessageDialog(fobj, "Please enter both folder and file names!");
            return;
        }

        // Combine GUI with logic
        try {
            MarvellousPacker mobj = new MarvellousPacker(file, folder);
            mobj.PackingActivity();
            JOptionPane.showMessageDialog(fobj, "Packing Completed Successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(fobj, "Error during packing: " + e.getMessage());
        }
    }
}// End of GUI 

// Main Class
class GUIPackerApp {
    public static void main(String[] args) {
        new Packer("Marvellous Packer", 400, 300);
    }
}// End of main class
