package de.wallpanel.cam;

import android.content.Context;
import android.content.SharedPreferences;

/** MQTT broker, stream frame rate and resolution. The password is entered on the device and is not stored here. */
public final class Prefs {
    private static final String FILE = "cam";
    public static final String DEFAULT_HOST = "";
    public static final int DEFAULT_PORT = 1883;
    public static final String DEFAULT_USER = "";
    public static final String DEFAULT_PASS = "";
    public static final int DEFAULT_FPS = 20;
    public static final int DEFAULT_WIDTH = 528;
    public static final int DEFAULT_HEIGHT = 648;
    // Portrait A4 looked square, so the picture was too wide by √2. The sizes keep that 22:27 ratio.
    public static final int[][] RESOLUTIONS = {
            {1056, 1296},
            {792, 972},
            {704, 864},
            {DEFAULT_WIDTH, DEFAULT_HEIGHT},
            {352, 432}
    };

    private Prefs() {}

    public static int fps(int value) {
        return value == 5 || value == 10 || value == 15 || value == 20 ? value : DEFAULT_FPS;
    }

    public static int[] resolution(int width, int height) {
        for (int[] option : RESOLUTIONS) {
            if (option[0] == width && option[1] == height) {
                return option;
            }
        }
        return new int[] {DEFAULT_WIDTH, DEFAULT_HEIGHT};
    }

    public static final class Config {
        public final String host;
        public final int port;
        public final String user;
        public final String password;
        public final int fps;
        public final int width;
        public final int height;

        public Config(String host, int port, String user, String password, int fps, int width, int height) {
            this.host = host;
            this.port = port;
            this.user = user;
            this.password = password;
            this.fps = Prefs.fps(fps);
            int[] size = Prefs.resolution(width, height);
            this.width = size[0];
            this.height = size[1];
        }
    }

    private static SharedPreferences sp(Context context) {
        return context.getSharedPreferences(FILE, Context.MODE_PRIVATE);
    }

    public static Config load(Context context) {
        SharedPreferences p = sp(context);
        return new Config(
                p.getString("host", DEFAULT_HOST),
                p.getInt("port", DEFAULT_PORT),
                p.getString("user", DEFAULT_USER),
                p.getString("pass", DEFAULT_PASS),
                p.getInt("fps", DEFAULT_FPS),
                p.getInt("width", DEFAULT_WIDTH),
                p.getInt("height", DEFAULT_HEIGHT));
    }

    public static void save(Context context, Config config) {
        sp(context).edit()
                .putString("host", config.host.trim())
                .putInt("port", config.port)
                .putString("user", config.user.trim())
                .putString("pass", config.password)
                .putInt("fps", config.fps)
                .putInt("width", config.width)
                .putInt("height", config.height)
                .commit();
    }
}
