package networking;

import java.net.InetAddress;
import java.util.concurrent.locks.Lock;

import javax.swing.Spring;

public class BasicDemo {

    public static void main(String[] args) throws Exception{
        
        InetAddress local = InetAddress.getLocalHost();

        System.out.println("Host Name: " + local.getHostName());

        System.out.println("IP Address: " + local.getHostAddress());

        InetAddress google = local.getByName("google.com");

        System.out.println("Google IP: " + google.getHostAddress());
    }

}







