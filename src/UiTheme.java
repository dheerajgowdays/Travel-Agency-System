import java.awt.Color;
import javax.swing.UIManager;

/**
 * Shared colors and Nimbus palette for a consistent travel-themed UI.
 * Call {@link #applyNimbusPalette()} before {@code UIManager.setLookAndFeel} when selecting Nimbus.
 */
public final class UiTheme {

    private UiTheme() {
    }

    /** Accent for borders, links, and highlights (teal). */
    public static final Color ACCENT = new Color(0, 128, 146);

    /** Dark text on light backgrounds. */
    public static final Color TITLE_TEXT = new Color(18, 58, 68);

    /**
     * Adjust Nimbus-derived colors (must run before Nimbus is installed).
     */
    public static void applyNimbusPalette() {
        Color base = new Color(42, 98, 112);
        Color blueGrey = new Color(128, 158, 170);
        Color control = new Color(230, 242, 245);

        UIManager.put("nimbusBase", base);
        UIManager.put("nimbusBlueGrey", blueGrey);
        UIManager.put("control", control);
        UIManager.put("nimbusFocus", ACCENT);
        UIManager.put("nimbusSelectionBackground", new Color(0, 108, 124));
        UIManager.put("nimbusSelectedText", Color.WHITE);
        UIManager.put("nimbusLightBackground", new Color(248, 252, 253));
    }
}
