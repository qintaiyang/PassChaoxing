package be;

import com.chaoxing.library.lifecycle.EventLiveData;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: be.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2947a {

    /* renamed from: a */
    public Map<String, EventLiveData> f3020a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: be.a$b */
    public static class b {

        /* renamed from: a */
        public static final C2947a f3021a = new C2947a();
    }

    /* renamed from: e */
    public static <T> EventLiveData<T> m4221e() {
        return m4224h(null, Object.class);
    }

    /* renamed from: f */
    public static <T> EventLiveData<T> m4222f(Class<T> type) {
        return m4224h(null, type);
    }

    /* renamed from: b */
    public final synchronized <T> EventLiveData<T> m4225b(String key, Class<T> type) {
        EventLiveData<T> eventLiveData;
        if (key == null) {
            try {
                key = UUID.randomUUID().toString();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        eventLiveData = this.f3020a.get(key);
        if (eventLiveData == null) {
            eventLiveData = new EventLiveData<>(key);
            this.f3020a.put(key, eventLiveData);
        }
        return eventLiveData;
    }

    public C2947a() {
        this.f3020a = new HashMap();
    }

    /* renamed from: a */
    public static C2947a m4218a() {
        return b.f3021a;
    }

    /* renamed from: g */
    public static <T> EventLiveData<T> m4223g(String key) {
        return m4224h(key, Object.class);
    }

    /* renamed from: c */
    public static void m4219c(String key, Object value) {
        EventLiveData eventLiveData = m4218a().f3020a.get(key);
        if (eventLiveData != null) {
            eventLiveData.postValue(value);
        }
    }

    /* renamed from: d */
    public static void m4220d(String key) {
        m4218a().f3020a.remove(key);
    }

    /* renamed from: h */
    public static <T> EventLiveData<T> m4224h(String key, Class<T> type) {
        return m4218a().m4225b(key, type);
    }
}
