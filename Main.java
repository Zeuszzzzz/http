import httpServer.HttpServer;
import httpServer.Enums.Status;

import java.io.IOException;
public class Main{
	public static void main(String args[]) throws IOException{
		HttpServer server = new HttpServer();
		server.get("/",(req,res)->{
			System.out.println(req.endpoint);

			res.setStatus(Status.Ok_200);
			res.repHeaders.put("Content-Type","text/html");
			res.setBody("Hello");	
			res.flush();
		});
		server.get("/shutdown",(req,res)->{
			res.flush();
			System.exit(0);
		});
		server.start();
	}
}
