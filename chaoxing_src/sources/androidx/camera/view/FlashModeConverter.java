package androidx.camera.view;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class FlashModeConverter {
    @NonNull
    public static String nameOf(int i11) {
        if (i11 == 0) {
            return "AUTO";
        }
        if (i11 == 1) {
            return "ON";
        }
        if (i11 == 2) {
            return "OFF";
        }
        throw new IllegalArgumentException("Unknown flash mode " + i11);
    }

    public static int valueOf(@Nullable String str) {
        if (str == null) {
            throw new NullPointerException("name cannot be null");
        }
        switch (str) {
            case "ON":
                return 1;
            case "OFF":
                return 2;
            case "AUTO":
                return 0;
            default:
                throw new IllegalArgumentException("Unknown flash mode name " + str);
        }
    }

    private FlashModeConverter() {
    }
}
