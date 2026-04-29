package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class LensFacingConverter {
    @NonNull
    public static Integer[] values() {
        return new Integer[]{0, 1};
    }

    @NonNull
    public static String nameOf(int i11) {
        if (i11 == 0) {
            return "FRONT";
        }
        if (i11 == 1) {
            return "BACK";
        }
        throw new IllegalArgumentException("Unknown lens facing " + i11);
    }

    public static int valueOf(@Nullable String str) {
        if (str == null) {
            throw new NullPointerException("name cannot be null");
        }
        if (str.equals("BACK")) {
            return 1;
        }
        if (str.equals("FRONT")) {
            return 0;
        }
        throw new IllegalArgumentException("Unknown len facing name " + str);
    }

    private LensFacingConverter() {
    }
}
