package httpServer.Handler;

@FunctionalInterface
public interface HttpHandler{
	public void handler(Request req, Response res); 
}
