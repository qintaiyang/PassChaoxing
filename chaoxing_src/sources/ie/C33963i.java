package ie;

import android.content.res.Resources;
import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ie.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33963i {
    /* renamed from: a */
    public static Locale m137163a() {
        Locale locale;
        try {
            locale = Build.VERSION.SDK_INT >= 24 ? Resources.getSystem().getConfiguration().getLocales().get(0) : Resources.getSystem().getConfiguration().locale;
        } catch (Exception e11) {
            e11.printStackTrace();
            locale = null;
        }
        return locale == null ? Locale.SIMPLIFIED_CHINESE : locale;
    }

    /* renamed from: b */
    public static boolean m137164b() {
        return Locale.SIMPLIFIED_CHINESE.equals(m137163a());
    }

    /* renamed from: c */
    public static boolean m137165c() {
        return Locale.TRADITIONAL_CHINESE.equals(m137163a());
    }

    /* renamed from: d */
    public static boolean m137166d() {
        return Locale.US.equals(m137163a());
    }
}
