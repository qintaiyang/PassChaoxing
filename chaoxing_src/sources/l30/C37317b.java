package l30;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l30.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C37317b {

    /* renamed from: a */
    public static final String f137892a = "TimeUtils";

    /* renamed from: b */
    public static final String f137893b = "yyyy-MM-dd";

    /* renamed from: b */
    public static String m153567b(String str) {
        File file = new File(str);
        return file.exists() ? m153566a(file.lastModified()) : "1970-01-01";
    }

    /* renamed from: c */
    public static String m153568c(long j11, String str) {
        return new SimpleDateFormat(str, Locale.CHINA).format(new Date(j11));
    }

    /* renamed from: a */
    public static String m153566a(long j11) {
        return m153568c(j11, f137893b);
    }
}
