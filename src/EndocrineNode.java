public class EndocrineNode {
    private String name;
    private String category;
    private String function;

    public EndocrineNode(String name, String category, String function) {
        this.name = name;
        this.category = category;
        this.function = function;
    }

    // Inside EndocrineNode.java
    public String toSimpleString() {
        return name + " [" + category + "]";
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getFunction() {
        return function;
    }

    @Override
    public String toString() {
        // Width for the entire table to wrap within
        String wrapWidth = "150";

        return "<html>" +
                "<table width='" + wrapWidth + "' style='margin:0px; padding:0px;'>" +
                "  <tr>" +
                "    <td align='center' style='font-family:Arial; font-size:10pt;'>" +
                "      <b>" + name + "</b> <i style='font-size:8pt;'>(" + category + ")</i>" +
                "    </td>" +
                "  </tr>" +
                "  <tr>" +
                "    <td align='center' style='font-family:Arial; font-size:9pt; color:#444444; padding-top:4px;'>" +
                "      " + function +
                "    </td>" +
                "  </tr>" +
                "</table>" +
                "</html>";
    }
}




