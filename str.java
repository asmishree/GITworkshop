
class str
{
public static void main(String [] args)
{
	 if (args.length > 0) {
            System.out.println("The following arguments were received:");

            // Iterate through all the provided arguments
            for (int i = 0; i < args.length; i++) {
                System.out.println("Argument " + i + ": " + args[i]);
            }
        } else {
            System.out.println("No command line arguments provided.");
        }
}
}
	