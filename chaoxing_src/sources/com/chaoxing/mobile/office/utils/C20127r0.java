package com.chaoxing.mobile.office.utils;

import com.chaoxing.android.log.C6335d;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.r0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20127r0 {

    /* renamed from: b */
    public static final String f73902b = "r0";

    /* renamed from: c */
    public static final String f73903c = "update_punch_location_wifi";

    /* renamed from: d */
    public static final String f73904d = "set_manager";

    /* renamed from: a */
    public final Map<String, BusMutableLiveData<Object>> f73905a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.r0$b */
    public static class b {

        /* renamed from: a */
        public static final C20127r0 f73906a = new C20127r0();
    }

    /* renamed from: d */
    public synchronized <T> BusMutableLiveData<T> m79413d(String target, Class<T> type) {
        try {
            if (!this.f73905a.containsKey(target)) {
                this.f73905a.put(target, new BusMutableLiveData<>());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (BusMutableLiveData) this.f73905a.get(target);
    }

    public C20127r0() {
        this.f73905a = new HashMap();
    }

    /* renamed from: b */
    public static C20127r0 m79410b() {
        return b.f73906a;
    }

    /* renamed from: a */
    public void m79411a() {
        for (Map.Entry<String, BusMutableLiveData<Object>> entry : this.f73905a.entrySet()) {
            C6335d.m22919d().mo22909i(f73902b, "key= " + entry.getKey() + " value= " + entry.getValue());
        }
        this.f73905a.clear();
    }

    /* renamed from: c */
    public BusMutableLiveData<Object> m79412c(String target) {
        return m79413d(target, Object.class);
    }
}
