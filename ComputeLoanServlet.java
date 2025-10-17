import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ComputeLoanServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        try {
            // Get parameters from the form
            double loanAmount = Double.parseDouble(request.getParameter("loanAmount"));
            double annualInterestRate = Double.parseDouble(request.getParameter("interestRate"));
            int numberOfYears = Integer.parseInt(request.getParameter("years"));
            
            // Create a Loan object
            Loan loan = new Loan(annualInterestRate, numberOfYears, loanAmount);
            
            // Calculate monthly and total payments
            double monthlyPayment = loan.getMonthlyPayment();
            double totalPayment = loan.getTotalPayment();
            
            // Generate HTML response
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Loan Payment Result</title>");
            out.println("<style>");
            out.println("body { font-family: Arial, sans-serif; margin: 50px; }");
            out.println(".result-container { border: 1px solid #ccc; padding: 20px; width: 350px; background-color: #f9f9f9; }");
            out.println(".result-item { margin-bottom: 10px; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='result-container'>");
            out.println("<div class='result-item'><strong>Loan Amount:</strong> " + loanAmount + "</div>");
            out.println("<div class='result-item'><strong>Annual Interest Rate:</strong> " + annualInterestRate + "</div>");
            out.println("<div class='result-item'><strong>Number of Years:</strong> " + numberOfYears + "</div>");
            out.println("<div class='result-item'><strong>Monthly Payment:</strong> " + monthlyPayment + "</div>");
            out.println("<div class='result-item'><strong>Total Payment:</strong> " + totalPayment + "</div>");
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
            
        } catch (NumberFormatException e) {
            out.println("<html><body>");
            out.println("<h3>Error: Please enter valid numeric values</h3>");
            out.println("<a href='javascript:history.back()'>Go Back</a>");
            out.println("</body></html>");
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}