package com.xiaomi.push;

import android.util.Pair;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.dy */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31974dy {

    /* renamed from: a */
    private static Vector<Pair<String, Long>> f122482a = new Vector<>();

    /* renamed from: a */
    private static ConcurrentHashMap<String, Long> f122483a = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static String m129458a() {
        StringBuilder sb2 = new StringBuilder();
        synchronized (f122482a) {
            for (int i11 = 0; i11 < f122482a.size(); i11++) {
                try {
                    Pair<String, Long> pairElementAt = f122482a.elementAt(i11);
                    sb2.append((String) pairElementAt.first);
                    sb2.append(Constants.COLON_SEPARATOR);
                    sb2.append(pairElementAt.second);
                    if (i11 < f122482a.size() - 1) {
                        sb2.append(";");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            f122482a.clear();
        }
        return sb2.toString();
    }
}
