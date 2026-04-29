package anet.channel;

import android.text.TextUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2414c {

    /* renamed from: a */
    Map<String, Integer> f1306a = new HashMap();

    /* renamed from: b */
    Map<String, SessionInfo> f1307b = new ConcurrentHashMap();

    /* renamed from: a */
    public void m1454a(SessionInfo sessionInfo) {
        if (sessionInfo == null) {
            throw new NullPointerException("info is null");
        }
        if (TextUtils.isEmpty(sessionInfo.host)) {
            throw new IllegalArgumentException("host cannot be null or empty");
        }
        this.f1307b.put(sessionInfo.host, sessionInfo);
    }

    /* renamed from: b */
    public SessionInfo m1456b(String str) {
        return this.f1307b.get(str);
    }

    /* renamed from: c */
    public int m1457c(String str) {
        Integer num;
        synchronized (this.f1306a) {
            num = this.f1306a.get(str);
        }
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    /* renamed from: a */
    public SessionInfo m1452a(String str) {
        return this.f1307b.remove(str);
    }

    /* renamed from: a */
    public Collection<SessionInfo> m1453a() {
        return this.f1307b.values();
    }

    /* renamed from: a */
    public void m1455a(String str, int i2) {
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.f1306a) {
                this.f1306a.put(str, Integer.valueOf(i2));
            }
            return;
        }
        throw new IllegalArgumentException("host cannot be null or empty");
    }
}
