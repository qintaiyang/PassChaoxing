package com.chaoxing.mobile.fanya;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12265d {

    /* renamed from: b */
    public static C12265d f42151b = null;

    /* renamed from: c */
    public static final String f42152c = "TopicImageViewerImageList";

    /* renamed from: a */
    public Map<String, Object> f42153a = new HashMap();

    /* renamed from: b */
    public static C12265d m47318b() {
        if (f42151b == null) {
            f42151b = new C12265d();
        }
        return f42151b;
    }

    /* renamed from: a */
    public void m47319a() {
        this.f42153a.clear();
        f42151b = null;
    }

    /* renamed from: c */
    public Object m47320c(String id2) {
        Map<String, Object> map = this.f42153a;
        if (map == null) {
            return null;
        }
        return map.remove(id2);
    }

    /* renamed from: d */
    public Object m47321d(String id2) {
        Map<String, Object> map = this.f42153a;
        if (map == null) {
            return null;
        }
        return map.get(id2);
    }

    /* renamed from: e */
    public void m47322e(String id2, Object object) {
        this.f42153a.put(id2, object);
    }
}
