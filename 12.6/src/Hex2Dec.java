public class Hex2Dec {
    public static int hex2Dec(String hexString) {

        int decimalValue = 0;

        for (int i = 0; i < hexString.length(); i++) {

            char ch = hexString.charAt(i);

            if (!isHexChar(ch)) {
                throw new NumberFormatException(
                        "Hex harfi değil" + hexString);
            }
            decimalValue = decimalValue * 16 + hexCharToDecimal(ch);
        }
        return decimalValue;
    }
        public static boolean isHexChar(char ch) {
            return (ch >= '0' && ch <= '9') ||
                    (ch >= 'A' && ch <= 'F') ||
                    (ch >= 'a' && ch <= 'f');
        }

        public static int hexCharToDecimal(char ch) {
            if (ch >= '0' && ch <= '9')
                return ch - '0';
            else if (ch >= 'A' && ch <= 'F')
                return ch - 'A' + 10;
            else
                return ch - 'a' + 10;
        }
    }