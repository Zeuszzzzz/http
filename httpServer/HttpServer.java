package httpServer;
import httpServer.Handler.HttpHandler;
import httpServer.Handler.Request;
import httpServer.Handler.Response;
import httpServer.Enums.Methods;
import httpServer.Enums.Status;

import java.util.Map;
import java.util.HashMap;

import java.net.ServerSocket;
import java.net.Socket;
import java.net.InetAddress;

import java.io.OutputStream;
import java.io.InputStream;
import java.io.IOException;

public class HttpServer{
	private ServerSocket server;
	private final Map<String,HttpHandler> GetHandlers;
	private final String HTTP_VERSION;
	/*
	 * Default options:
	 * 	Address=Loopback Address
	 * 	Port=8080
	 * 	BackLog=0
	 * 	Version=Http/1.1
	 */
	public HttpServer() throws IOException{
		server = new ServerSocket(8080, 0, InetAddress.getLoopbackAddress());
		HTTP_VERSION = "HTTP/1.1";

		GetHandlers = new HashMap<>();
	}
	
	public void start() throws IOException{
		System.out.println("HTTP Server running at " + server.getInetAddress().getHostAddress());
		while(true){
			Socket client = server.accept();
			InputStream rawRequest = client.getInputStream();
			OutputStream rawResponse = client.getOutputStream();

			Request req = Request.parse(rawRequest,client);
			Response res = new Response(rawResponse,HTTP_VERSION);

			//only should happen if the req doesn't match an http req
			if(req == null){
				res.setStatus(Status.BadRequest_400);
				res.repHeaders.put("Content-Type", "text/html");
				res.setBody("Not a proper http request");
				res.flush();
			}
			else{
				switch(req.getMethod()){
					case Methods.GET:
						HttpHandler handler = GetHandlers.get(req.endpoint); 
						if(handler == null){System.out.println("End Point not defined");}
						else{handler.handler(req,res);}
						break;
					default:
						System.out.println("Method not defined");
						break;
				}
			}
		}
	}
	//if multiple handlers are added to one endpoint then the first handler will be used
	public void get(String endpoint, HttpHandler handler){
		GetHandlers.put(endpoint,handler);
	}
}
