package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.Quirk;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class PreviewDelayWhenVideoCaptureIsBoundQuirk implements Quirk {
    private static final Set<String> HUAWEI_DEVICE_LIST = new HashSet(Arrays.asList("HWELE", "HW-02L", "HWVOG", "HWYAL", "HWLYA", "HWCOL", "HWPAR"));
    private static final Set<String> HUAWEI_MODEL_LIST = new HashSet(Arrays.asList("ELS-AN00", "ELS-TN00", "ELS-NX9", "ELS-N04"));

    public static boolean load() {
        if (!"Huawei".equalsIgnoreCase(Build.MANUFACTURER)) {
            return false;
        }
        Set<String> set = HUAWEI_DEVICE_LIST;
        String str = Build.DEVICE;
        Locale locale = Locale.US;
        return set.contains(str.toUpperCase(locale)) || HUAWEI_MODEL_LIST.contains(Build.MODEL.toUpperCase(locale));
    }
}
