package fengbujue.util;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.utils.GdxRuntimeException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.HashMap;

public class TextureLoader {
    private static final Logger logger = LogManager.getLogger(TextureLoader.class.getName());
    private static final HashMap<String, Texture> textures = new HashMap<>();

    public static Texture getTexture(final String path) {
        if (textures.get(path) == null) {
            try {
                loadTexture(path);
            } catch (GdxRuntimeException e) {
                logger.error("Failed to load texture: " + path);
                return getTexture("fengbujuemod/images/ui/missing.png");
            }
        }
        return textures.get(path);
    }

    private static void loadTexture(final String path) throws GdxRuntimeException {
        logger.info("Loading texture: " + path);
        Texture tex = new Texture(path);
        tex.setFilter(TextureFilter.Linear, TextureFilter.Linear);
        textures.put(path, tex);
    }
}
