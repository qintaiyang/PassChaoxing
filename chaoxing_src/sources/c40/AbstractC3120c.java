package c40;

import androidx.annotation.NonNull;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Map;
import org.commonmark.internal.util.Html5Entities;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c40.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC3120c {

    /* renamed from: a */
    public static final Map<String, String> f3716a;

    static {
        Map<String, String> map;
        try {
            Field declaredField = Html5Entities.class.getDeclaredField("NAMED_CHARACTER_REFERENCES");
            declaredField.setAccessible(true);
            map = (Map) declaredField.get(null);
        } catch (Throwable th2) {
            Map<String, String> map2 = Collections.EMPTY_MAP;
            th2.printStackTrace();
            map = map2;
        }
        f3716a = map;
    }

    /* renamed from: a */
    public static int m5143a(@NonNull String str, @NonNull int[] iArr) {
        String str2 = f3716a.get(str);
        if (str2 == null) {
            return 0;
        }
        int length = str2.length();
        if (length == 1) {
            iArr[0] = str2.charAt(0);
            return length;
        }
        iArr[0] = str2.charAt(0);
        iArr[1] = str2.charAt(1);
        return length;
    }

    /* renamed from: b */
    public static boolean m5144b(@NonNull String str) {
        return f3716a.containsKey(str);
    }
}
