package httpServer.Handler;

import httpServer.Enums.Methods;
import httpServer.Enums.HttpVersions;

import java.lang.IllegalArgumentException;

import java.util.HashMap;
import java.util.Map;

import java.net.Socket;

import java.io.InputStream;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Request{
	//TODO method enum
	private Methods method;
	public String endpoint;
	//TODO protocol enum
	public HttpVersions httpVersion;

	public String rawHeaders;
	public Map<String,String> reqHeaders;
	public Map<String,String> repHeaders;	
	//replace headers map with the split reqheaders and repheaders	
	//TODO add an enum for the repHeaders

	public String body;

	private Request(Methods method, String endpoint, HttpVersions httpVersion, String rawHeaders, HashMap<String,String> reqHeaders, HashMap<String,String> repHeaders, String body){
		this.method = method;
		this.endpoint = endpoint;
		this.httpVersion = httpVersion;

		this.rawHeaders = rawHeaders;
		this.reqHeaders = reqHeaders;
		this.repHeaders = repHeaders;

		this.body = body;
/*
		System.out.println(method + " " + endpoint + " " + httpVersion);
		System.out.println(reqHeaders);
		System.out.println(repHeaders);
		System.out.println(body);
*/
	}
	/*
	 * Creates a new Request object
	 * and closes the InputStream
	*/
	public static Request parse(InputStream request, Socket connection) throws IOException{
		BufferedReader reader = new BufferedReader(new InputStreamReader(request));

		String startLine[] = reader.readLine().split(" ");
		
		Methods method;
		try{
			method = Methods.valueOf(startLine[0]);
		}
		catch(IllegalArgumentException e){
			System.out.println("Not a proper HTTP method: " + startLine[0]);
			System.out.println(reader.readAllAsString());
			return null;
			
		}

		String endpoint = startLine[1];

		HttpVersions httpVersion;
		try{
			httpVersion = HttpVersions.valueOf(startLine[2].replace("/","_").replace(".","_"));
		}
		catch(IllegalArgumentException e){
			System.out.println("Not a proper HTTP version:" + startLine[2]);
			System.out.println(reader.readAllAsString());
			return null;
		}

		String currentLine = reader.readLine();
		String rawHeaders = "";
		
		while(!currentLine.isEmpty()){
			rawHeaders += currentLine;
			currentLine = reader.readLine();
		}

		
		HashMap<String,String> reqHeaders = new HashMap<>();
		HashMap<String,String> repHeaders = new HashMap<>();

		for(String rawHeader: rawHeaders.split("\r\n")){
			String header[] = rawHeader.split(": ");
			String key = header[0];
			String value = header[1];
			if(key.contains("Content-") || key.contains("Last-Modified") || key.contains("ETag"))
			{repHeaders.put(key,value);}
			else{repHeaders.put(key,value);}
		}
		
		String oldKeepAliveVal = repHeaders.get("Keep-Alive");
		String newKeepAliveVal = repHeaders.get("Connection");
		Boolean isntHTTP2 = httpVersion != HttpVersions.HTTP_2_0; 
		Boolean isntHTTP3 = httpVersion != HttpVersions.HTTP_3_0; 
		if(oldKeepAliveVal != null && oldKeepAliveVal.equals("true") && (isntHTTP2 || isntHTTP3)){
			connection.setKeepAlive(true);
		}
		else if(newKeepAliveVal != null && newKeepAliveVal.equals("keep-alive") && !(isntHTTP2 || isntHTTP3)){
			connection.setKeepAlive(true);
		}

		if((oldKeepAliveVal != null && newKeepAliveVal != null) && (oldKeepAliveVal.equals("false") || newKeepAliveVal.equals("close"))){
			if(oldKeepAliveVal.equals("true") || newKeepAliveVal.equals("keep-alive")){
				System.out.println("Can't open and close the connection at the same time");
				System.out.println(reader.readAllAsString());
				return null;
			}

		}

		String contentLength = repHeaders.get("Content-Length"); 
		int bodyLength = 0;
		if(contentLength != null){bodyLength = Integer.parseInt(contentLength);}
		char bodyBuffer[] = new char[bodyLength];
		reader.read(bodyBuffer,0,bodyLength);
		String body = new String(bodyBuffer);

		return new Request(method, endpoint, httpVersion, rawHeaders, reqHeaders,repHeaders, body);
	}

	public Methods getMethod(){
		return this.method;
	}

}
