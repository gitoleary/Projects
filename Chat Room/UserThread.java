import java.io.*;
import java.net.*;
import java.util.*;

public class UserThread extends Thread{
	private Socket socket;
	private ChatServer server;
	private PrintWriter writer;

	public UserThread(Socket socket, ChatServer server){
		this.socket = socket; 
		this.server = server;
	}

	public void run(){
		try{
			InputStream input = socket.getInputStream();
			BufferedReader reader = new BufferedReader(new InputStreamReader(input));

			OutputStream output = socket.getOutputStream();
			writer = new PrintWriter(output,true);

			printUsers();

			String userName = reader.readLine();
			server.addUserName(userName);

			String serverMessage = "New user connected: " + userName;
			server.broadcast(serverMessage, this);

			String clientMessage;

			do{
				clientMessage = reader.readLine();
				if(clientMessage == null){
					// Client disconnected without sending "bye"
					break;
				}
				serverMessage = "[" + userName + "]: " + clientMessage;
				server.broadcast(serverMessage, this); 
			}while(!clientMessage.equals("bye"));

			server.removeUser(userName, this);
			// close sockets
			socket.close();

			serverMessage = userName + " has left.";
			server.broadcast(serverMessage, this);
		}catch(IOException e){
			System.out.println("Error in UserThread: " + e.getMessage());
			e.printStackTrace();
		}
	}

	void printUsers(){
		if(server.hasUsers()){
			writer.println("Connected users: " + server.getUserNames());
		}else{
			writer.println("No other users connected");
		}
	}

	void sendMessage(String message){
		writer.println(message);
	}
}
