public class appServer {
    public static void main(String[] args) {
        System.out.println("App Server is running...");

        // Khởi tạo try catch is close resource ServerSocket

        try (java.net.ServerSocket serverSocket = new java.net.ServerSocket(8080)) {
            System.out.println("Server is listening on port 8080");
            while (true) {
                java.net.Socket clientSocket = serverSocket.accept();
                System.out.println("New client connected: " + clientSocket.getInetAddress().getHostAddress());
                // Xử lý client trong một luồng riêng biệt
                new Thread(() -> handleClient(clientSocket)).start();
            }
        } catch (java.io.IOException e) {
            System.err.println("Error starting server: " + e.getMessage());
        }
    }

    private static void handleClient(java.net.Socket clientSocket) {
        try (java.io.BufferedReader in = new java.io.BufferedReader(new java.io.InputStreamReader(clientSocket.getInputStream()));
             java.io.PrintWriter out = new java.io.PrintWriter(clientSocket.getOutputStream(), true)) {

            // Đọc dữ liệu từ client
            String message = in.readLine();
            // nếu startWith "get: " thì xử lý command
            if (message != null && message.startsWith("get: ")) {
                String command = message.substring(5).trim();
                String result = processCommand(command);
                out.println(result);
                System.out.println("Processed command: " + command + ", result: " + result);
                return;
            }
            System.out.println("Received from client: " + message);


            // Gửi phản hồi lại cho clientQ
            String response = "Server received: " + message;
            StringUtils s = new StringUtils();
            response = s.toUpperCase(response);
            out.println(response);
            System.out.println("Sent to client: " + response);

        } catch (java.io.IOException e) {
            System.err.println("Error handling client: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (java.io.IOException e) {
                System.err.println("Error closing client socket: " + e.getMessage());
            }
        }
    }

    // Hàm xử lý command từ client

    private static String processCommand(String command) {
        // Xử lý các lệnh từ client
        switch (command.toLowerCase()) {
            case "time":
                return "Current server time: " + java.time.LocalTime.now().toString();
            case "date":
                return "Current server date: " + java.time.LocalDate.now().toString();
            case "datetime":
                return "Current server date and time: " + java.time.LocalDateTime.now().toString();
            default:
                return "Unknown command: " + command;
        }
    }

}
