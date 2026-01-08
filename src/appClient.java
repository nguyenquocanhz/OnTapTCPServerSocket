public class appClient {
    public static void main(String[] args) {
        System.out.println("App Client is running...");

        // Kết nối đến server

        try (java.net.Socket socket = new java.net.Socket("localhost", 8080)) {
            System.out.println("Connected to server at localhost:8080");

            // while chờ message là exit để thoát
            java.io.BufferedReader consoleReader = new java.io.BufferedReader(new java.io.InputStreamReader(System.in));
            java.io.PrintWriter out = new java.io.PrintWriter(socket.getOutputStream(), true);
            java.io.BufferedReader in = new java.io.BufferedReader(new java.io.InputStreamReader(socket.getInputStream()));
            String userInput;
            System.out.println("Enter messages to send to the server (type 'exit' to quit):");
            while (true) {
                System.out.print("> ");
                userInput = consoleReader.readLine();
                if ("exit".equalsIgnoreCase(userInput)) {
                    break;
                }
                // Gửi dữ liệu đến serverwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww
                out.println(userInput);
                // Đọc phản hồi từ server
                String response = in.readLine();
                System.out.println("Server response: " + response);
            }


        } catch (java.io.IOException e) {
            System.err.println("Error connecting to server: " + e.getMessage());
        }
    }
}
