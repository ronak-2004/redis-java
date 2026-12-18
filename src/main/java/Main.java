import java.io.InputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
  private static final boolean USE_THREADS = true;

  public static void main(String[] args) {
    if (USE_THREADS) {
      ConcurrentClientsWithThreads server = new ConcurrentClientsWithThreads();
      server.start();
    }
    else {
      // Handle Event loop logic here
    }
  }
}
