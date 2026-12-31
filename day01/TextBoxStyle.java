package day01;

public final class TextBoxStyle {
    private String caption;
    private String fontFamily;
    private int fontSize;
    private String textColor;
    private String borderStyle;
    private String backgroundColor;

    public TextBoxStyle(String caption, String fontFamily, int fontSize,
                        String textColor, String borderStyle, String backgroundColor) {
        setCaption(caption);
        setFontFamily(fontFamily);
        setFontSize(fontSize);
        setTextColor(textColor);
        setBorderStyle(borderStyle);
        setBackgroundColor(backgroundColor);
    }

    public String getCaption() {
        return caption;
    }

    public void setCaption(String caption) {
        this.caption = caption;
    }

    public String getFontFamily() {
        return fontFamily;
    }

    public void setFontFamily(String fontFamily) {
        this.fontFamily = fontFamily;
    }

    public int getFontSize() {
        return fontSize;
    }

    public void setFontSize(int fontSize) {
        if (fontSize < 1) {
            throw new IllegalArgumentException("Invalid fontSize");
        }
        this.fontSize = fontSize;
    }

    public String getTextColor() {
        return textColor;
    }

    public void setTextColor(String textColor) {
        this.textColor = textColor;
    }

    public String getBorderStyle() {
        return borderStyle;
    }

    public void setBorderStyle(String borderStyle) {
        this.borderStyle = borderStyle;
    }

    public String getBackgroundColor() {
        return backgroundColor;
    }

    public void setBackgroundColor(String backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    public void printDetails() {
        System.out.println("Caption: " + caption);
        System.out.println("Font family: " + fontFamily);
        System.out.println("Font size: " + fontSize);
        System.out.println("Text color: " + textColor);
        System.out.println("Border style: " + borderStyle);
        System.out.println("Background color: " + backgroundColor);
    }

    public static void main(String[] args) {
        TextBoxStyle heading = new TextBoxStyle("Java practice", "Verdana", 18,
                "Navy", "Solid", "White");
        heading.setFontSize(20);
        heading.printDetails();
    }
}
