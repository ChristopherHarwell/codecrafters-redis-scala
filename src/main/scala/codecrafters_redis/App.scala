package codecrafters_redis

import java.net.{InetSocketAddress, ServerSocket}

object Server {
  def main(args: Array[String]): Unit = {
    // You can use print statements as follows for debugging, they'll be visible when running tests.
    println("Logs from your program will appear here!")

    // Uncomment this to pass the first stage
    //
     val serverSocket = new ServerSocket()
     serverSocket.bind(new InetSocketAddress("localhost", 6379))
     val clientSocket = serverSocket.accept() // wait for client
     val input = clientSocket.getInputStream
     val output = clientSocket.getOutputStream

     // Block until some bytes are received, then respond with a simple inline string per RESP
     val buffer = new Array[Byte](1024)
     val _ = input.read(buffer)
     val response = "+PONG\r\n".getBytes("UTF-8")
     output.write(response)
     output.flush()
  }
}
