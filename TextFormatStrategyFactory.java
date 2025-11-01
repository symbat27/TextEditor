public class TextFormatStrategyFactory {
    public static TextFormatStrategy getStrategy(String formatType) {
        switch (formatType) {
            case "bold":
                return new BoldStrategy();
            case "italic":
                return new ItalicStrategy();
            case "underline":
                return new UnderlineStrategy();
            default:
                throw new IllegalArgumentException("Unknown format type");
        }
    }
}
