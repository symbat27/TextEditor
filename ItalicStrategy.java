public class ItalicStrategy implements TextFormatStrategy {
    @Override
    public String applyFormat(String text) {
        return "<i>" + text + "</i>";
    }
}

