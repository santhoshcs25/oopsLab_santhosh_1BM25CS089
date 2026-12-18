import java.util.Scanner;
public class EmailOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter student's email address: ");
        String rawEmail = scanner.nextLine();
        String email = rawEmail.trim();
        System.out.println("Trimmed Email: '" + email + "'");
        int atIndex = email.indexOf('@');
        if (atIndex == -1 || atIndex == 0 || atIndex == email.length() - 1) {
            System.out.println("Error: Invalid email format. Missing or misplaced '@' symbol.");
            scanner.close();
            return;
        }
        int length = email.length();
        System.out.println("Length of email: " + length);
        String username = email.substring(0, atIndex);
        System.out.println("Username: " + username);
        String domain = email.substring(atIndex + 1);
        System.out.println("Domain: " + domain);
        if (domain.equalsIgnoreCase("bmsce.ac.in")) {
            System.out.println("Verification: Valid BMSCE email.");
        } else {
            System.out.println("Verification: External email (does not match bmsce.ac.in).");
        }
        String lowerEmail = email.toLowerCase();
        System.out.println("Lowercase email: " + lowerEmail);
        System.out.print("Enter a prefix to check (e.g., registration number): ");
        String prefix = scanner.nextLine();
        if (lowerEmail.startsWith(prefix.toLowerCase())) {
            System.out.println("Prefix Check: The email starts with '" + prefix + "'.");
        } else {
            System.out.println("Prefix Check: The email does NOT start with '" + prefix + "'.");
        }
        boolean endsWithDomain = lowerEmail.endsWith("bmsce.ac.in");
        System.out.println("Ends with 'bmsce.ac.in': " + endsWithDomain);
        String updatedEmail = lowerEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated email with CSE subdomain: " + updatedEmail);
        System.out.print("Enter a character or sequence to search (e.g., cse, 2025): ");
        String sequence = scanner.nextLine();
        boolean containsSeq = lowerEmail.contains(sequence.toLowerCase());
        System.out.println("Contains '" + sequence + "': " + containsSeq);
        System.out.print("Enter a second email address to compare: ");
        String secondEmail = scanner.nextLine().trim();
        if (email.equalsIgnoreCase(secondEmail)) {
            System.out.println("Comparison: Both email addresses are identical (ignoring case).");
        } else {
            System.out.println("Comparison: The email addresses are different.");
        }
        scanner.close();
    }
}