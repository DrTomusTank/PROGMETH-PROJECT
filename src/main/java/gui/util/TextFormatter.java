/* Little Sprout Farm: turns names such as CORN into Corn for the screen. */
package gui.util;

/** Turns enum style names into text for the screen. */
public final class TextFormatter {

    private TextFormatter() {
    }

    /**
     * Formats a name, for example CORN becomes Corn.
     *
     * @param name words separated by spaces or underscores
     * @return the formatted name
     */
    public static String formatName(String name) {
        StringBuilder result = new StringBuilder();
        for (String word : name.split("[ _]")) {             // ตัดที่ช่องว่างหรือ _
            if (!result.isEmpty()) {
                result.append(' ');                          // คั่นคำ
            }
            result.append(word.charAt(0)).append(word.substring(1).toLowerCase());
        }
        return result.toString();
    }
}
