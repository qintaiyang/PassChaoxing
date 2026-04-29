package ie;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ie.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33957c {

    /* renamed from: a */
    public static Map<String, Long> f129427a = new HashMap();

    /* renamed from: a */
    public static synchronized boolean m137119a(String tag, long time) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!f129427a.containsKey(tag)) {
            f129427a.put(tag, Long.valueOf(jElapsedRealtime));
            return false;
        }
        if (jElapsedRealtime - f129427a.get(tag).longValue() < time) {
            return true;
        }
        f129427a.put(tag, Long.valueOf(jElapsedRealtime));
        return false;
    }
}
