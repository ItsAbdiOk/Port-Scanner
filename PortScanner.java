import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class PortScanner {
    public static void main(String[] args) {
        int Failed = 0;
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the Target IP: ");
        String targetIP = scanner.nextLine();

        System.out.print("Enter the Starting Port: ");
        int StartPort = scanner.nextInt();

        System.out.print("Enter the End Port: ");
        int endPort = scanner.nextInt();
        scanner.close();
        System.out.println("Scanning...");
        
        for (int port = StartPort; port <= endPort; port++) {            
            try {
                Socket socket = new Socket();
                socket.connect(new InetSocketAddress(targetIP, port), 200);
                System.out.println("Connection successful! The Port "+ port +"  is OPEN");
                socket.close();                
            } catch (IOException e) {
                Failed++;                
            }
    }
        if (Failed == (endPort - StartPort + 1)){
            System.out.println("Connection Failed. All port is CLOSED");
        }
        }
}
