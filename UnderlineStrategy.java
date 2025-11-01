public class UnderlineStrategy implements TextFormatStrategy {
    @Override
    public String applyFormat(String text) {
        return "<u>" + text + "</u>";
    }
}
