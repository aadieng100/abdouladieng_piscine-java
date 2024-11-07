public class DoOp {
    public static String operate(String[] args) {
        
        String res = "";

        if (args.length != 3) {
            return "Error";
        }

        try {
            int n1 = Integer.parseInt(args[0]);
            int n2 = Integer.parseInt(args[2]);

            String sign = args[1];

            int result = 0;

            switch (sign) {
                case "+":
                    result = n1 + n2;
                    break;
                case "-":
                    result = n1 - n2;
                    break;
                case "*":
                    result = n1 * n2;
                    break;
                case "/":
                    if (n2 == 0) {return "Error";}
                    result = n1 / n2;
                    break;
                case "%":
                    if (n2 == 0) {return "Error";}
                    result = n1 % n2;
                    break;
                default:
                    return "Error";
            }
            res = String.valueOf(result);
        }catch (NumberFormatException e){
            return "Bad urguments";
        }
        return res;
    }
}
