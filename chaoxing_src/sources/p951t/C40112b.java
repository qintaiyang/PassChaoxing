package p951t;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C40112b {

    /* renamed from: a */
    public static AtomicInteger f146209a = new AtomicInteger(0);

    /* renamed from: a */
    public static String m163068a(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(16);
        if (str != null) {
            sb2.append(str);
            sb2.append('.');
        }
        if (str2 != null) {
            sb2.append(str2);
            sb2.append(f146209a.incrementAndGet() & Integer.MAX_VALUE);
        }
        return sb2.toString();
    }
}
