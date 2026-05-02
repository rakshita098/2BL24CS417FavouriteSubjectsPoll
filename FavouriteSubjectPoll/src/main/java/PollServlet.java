import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/PollServlet")
public class PollServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String subject = request.getParameter("subject");

        out.println("<html><body>");

        if (subject == null) {
            out.println("<h3>Please select a subject!</h3>");
        } else {
            out.println("<h2>You selected: " + subject + "</h2>");
        }

        out.println("</body></html>");
    }
}

