package p057t;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2906b {

    /* renamed from: a */
    public static AtomicInteger f3890a = new AtomicInteger(0);

    /* renamed from: a */
    public static String m4233a(String str, String str2) {
        StringBuilder sb = new StringBuilder(16);
        if (str != null) {
            sb.append(str);
            sb.append('.');
        }
        if (str2 != null) {
            sb.append(str2);
            sb.append(f3890a.incrementAndGet() & Integer.MAX_VALUE);
        }
        return sb.toString();
    }
}
