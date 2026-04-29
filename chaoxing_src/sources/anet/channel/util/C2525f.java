package anet.channel.util;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.util.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2525f {

    /* renamed from: a */
    private static AtomicInteger f1717a = new AtomicInteger();

    /* renamed from: a */
    public static String m1730a(String str) {
        if (f1717a.get() == Integer.MAX_VALUE) {
            f1717a.set(0);
        }
        return !TextUtils.isEmpty(str) ? StringUtils.concatString(str, ".AWCN", String.valueOf(f1717a.incrementAndGet())) : StringUtils.concatString("AWCN", String.valueOf(f1717a.incrementAndGet()));
    }
}
