package anet.channel;

import android.text.TextUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2610c {

    /* renamed from: a */
    Map<String, Integer> f2036a = new HashMap();

    /* renamed from: b */
    Map<String, SessionInfo> f2037b = new ConcurrentHashMap();

    /* renamed from: a */
    public void m2390a(SessionInfo sessionInfo) {
        if (sessionInfo == null) {
            throw new NullPointerException("info is null");
        }
        if (TextUtils.isEmpty(sessionInfo.host)) {
            throw new IllegalArgumentException("host cannot be null or empty");
        }
        this.f2037b.put(sessionInfo.host, sessionInfo);
    }

    /* renamed from: b */
    public SessionInfo m2392b(String str) {
        return this.f2037b.get(str);
    }

    /* renamed from: c */
    public int m2393c(String str) {
        Integer num;
        synchronized (this.f2036a) {
            num = this.f2036a.get(str);
        }
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    /* renamed from: a */
    public SessionInfo m2388a(String str) {
        return this.f2037b.remove(str);
    }

    /* renamed from: a */
    public Collection<SessionInfo> m2389a() {
        return this.f2037b.values();
    }

    /* renamed from: a */
    public void m2391a(String str, int i11) {
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.f2036a) {
                this.f2036a.put(str, Integer.valueOf(i11));
            }
            return;
        }
        throw new IllegalArgumentException("host cannot be null or empty");
    }
}
