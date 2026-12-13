/* Little Sprout Farm: loads the pictures in resources/images and keeps them. */
package gui.util;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/** Loads the pictures in resources and keeps them. */
public final class ImageLoader {
    private static final int PLACEHOLDER_SIZE = 16;
    private static final Map<String, Image> CACHE = new HashMap<>();   // ชื่อ → รูป

    private ImageLoader() {
    }

    /**
     * Returns a picture, loading it the first time.
     *
     * @param key file name without .png
     * @return the picture, or a placeholder if the file is missing
     */
    public static Image get(String key) {
        return CACHE.computeIfAbsent(key, ImageLoader::load);   // ไม่มีค่อยโหลด
    }

    /**
     * Creates a square view of a picture.
     *
     * @param key file name without .png
     * @param size width and height in pixels
     * @return the view
     */
    public static ImageView createView(String key, double size) {
        ImageView view = new ImageView(get(key));
        view.setFitWidth(size);                                 // กว้าง
        view.setFitHeight(size);                                // สูง
        view.setSmooth(false);                                  // ภาพพิกเซลคม ไม่เบลอ
        return view;
    }

    private static Image load(String key) {
        InputStream stream = ImageLoader.class.getResourceAsStream("/images/" + key + ".png");
        if (stream != null) {
            return new Image(stream);
        }
        return createPlaceholder();                  // หาไม่เจอ ไม่ให้เกมล่ม
    }

    private static Image createPlaceholder() {
        WritableImage placeholder = new WritableImage(PLACEHOLDER_SIZE, PLACEHOLDER_SIZE);
        for (int x = 0; x < PLACEHOLDER_SIZE; x++) {
            for (int y = 0; y < PLACEHOLDER_SIZE; y++) {
                placeholder.getPixelWriter().setColor(x, y, Color.MAGENTA);
            }
        }
        return placeholder;
    }
}
