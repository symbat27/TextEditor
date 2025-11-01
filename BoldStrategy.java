public class BoldStrategy implements TextFormatStrategy {
    @Override
    public String applyFormat(String text) {
        return "<b>" + text + "</b>";
    }
}
