import java.awt.CardLayout;
import java.awt.Container;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Base64;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class Frame extends JFrame {
	private int width = 600;
	private int height = 600;
	private File users;
	JFrame frame;
	public Frame()  {
		frame = new JFrame("Food App");
		frame.setSize(width, height);
		
		frame.setVisible(true);
//		Path temp = Paths.get("https://powayusd-my.sharepoint.com/:x:/r/personal/ronann05867_stu_powayusd_com/Documents/Users%20(1).xlsx?d=w056578d00d734c19a2dbf5bef6c1f928&csf=1&web=1&e=nHwPOY");
//		URI data = temp.toUri();
//		
//		
//		try {
//			URL link = data.toURL();
//			InputStream x = link.openStream();
//			FileOutputStream file= new FileOutputStream("users.csv"); 
//			byte[] buffer = new byte[1024];
//			int bytesRead;
//			while ((bytesRead = x.read(buffer, 0, 1024)) != -1) {
//		        file.write(buffer, 0, bytesRead);
//		    }
//			users = Files.copy(x, Paths.get("users.csv"), StandardCopyOption.REPLACE_EXISTING);
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
	}
	
	
	public String encryptUser(User u) throws IOException {
		
		try (ByteArrayOutputStream bos = new ByteArrayOutputStream(); 
			     ObjectOutputStream oos = new ObjectOutputStream(bos)) {
			    oos.writeObject(u);
			    return Base64.getEncoder().encodeToString(bos.toByteArray());
		}
		
		
	}
	public User decrypt(String x) throws IOException, ClassNotFoundException {
		byte[] decoded = Base64.getDecoder().decode(x);
		 try (ByteArrayInputStream bis = new ByteArrayInputStream(decoded);
		         ObjectInputStream in = new ObjectInputStream(bis)) {
		        return (User) in.readObject();
		    } 
	} 
	public static void main(String[] args) {
		new Frame();
	}
}
