package httpServer.Handler;
import httpServer.Enums.Status;

import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;

import java.io.OutputStream;
import java.io.IOException;

public class Response{
	private OutputStream rawResponse;

	//TODO protocol enum
	private String protocol;
	private Status status;
	
	public Map<String,String> resHeaders;
	//TODO add an enum for these
	public Map<String,String> repHeaders;

	private String body;

	public Response(OutputStream res, String protocol){
		rawResponse = res;
		resHeaders = new HashMap<>();
		repHeaders = new HashMap<>();
		
		this.protocol = protocol;
	}

	public void flush(){
		String response = "";

		response += protocol + " ";
		response += status.getStatusCode() + " ";
		response += status.getReasonPhrase() + "\r\n";
			
		Iterator<String> it = resHeaders.keySet().iterator();
		while(it.hasNext()){
			String key = it.next();
			response += key + ": " + resHeaders.get(key) + "\r\n";
		}

		it = repHeaders.keySet().iterator();
		while(it.hasNext()){
			String key = it.next();
			response += key + ": " + repHeaders.get(key) + "\r\n";
		}

		response += "\r\n" + body;
		System.out.println(response);

		try{
			rawResponse.write(response.getBytes());
			rawResponse.flush();
			rawResponse.close();
		}
		catch(IOException e){
			e.printStackTrace();
		}
	}

	public void setStatus(Status status){
		this.status = status;
	}
	
	public void setBody(String body){
		this.body = body;
		this.repHeaders.put("Content-Length",String.valueOf(body.length()));
	}
}
