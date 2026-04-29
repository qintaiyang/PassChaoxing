package com.chaoxing.mobile.office.utils;

import android.content.Context;
import android.database.ContentObserver;
import android.location.LocationManager;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20124q0 {

    /* renamed from: a */
    public LocationManager f73892a;

    /* renamed from: b */
    public Set<Map<String, c>> f73893b;

    /* renamed from: c */
    public final ContentObserver f73894c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.q0$a */
    public class a extends ContentObserver {
        public a(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            super.onChange(selfChange);
            if (C20124q0.this.f73892a != null) {
                C20124q0.this.m79406e(C20124q0.this.f73892a.isProviderEnabled("gps"));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.q0$b */
    public static class b {

        /* renamed from: a */
        public static final C20124q0 f73896a = new C20124q0(null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.q0$c */
    public interface c {
        /* renamed from: a */
        void mo79079a(boolean enabled);
    }

    public /* synthetic */ C20124q0(a aVar) {
        this();
    }

    public C20124q0() {
        this.f73893b = new HashSet();
        this.f73894c = new a(null);
    }

    /* renamed from: d */
    public static C20124q0 m79404d() {
        return b.f73896a;
    }

    /* renamed from: c */
    public C20124q0 m79405c(String className, c listener) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(className) && listener != null) {
            map.put(className, listener);
            this.f73893b.add(map);
        }
        return this;
    }

    /* renamed from: e */
    public final void m79406e(boolean enabled) {
        Iterator<Map<String, c>> it = this.f73893b.iterator();
        while (it.hasNext()) {
            for (Map.Entry<String, c> entry : it.next().entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().mo79079a(enabled);
                }
            }
        }
    }

    /* renamed from: f */
    public void m79407f(Context context) {
        if (this.f73892a == null) {
            this.f73892a = (LocationManager) context.getApplicationContext().getSystemService("location");
        }
        try {
            context.getApplicationContext().getContentResolver().registerContentObserver(Settings.Secure.getUriFor("location_providers_allowed"), false, this.f73894c);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g */
    public void m79408g(String className) {
        Iterator<Map<String, c>> it = this.f73893b.iterator();
        while (it.hasNext()) {
            Iterator<String> it2 = it.next().keySet().iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                if (!TextUtils.isEmpty(next) && next.equalsIgnoreCase(className)) {
                    it2.remove();
                }
            }
        }
    }

    @Deprecated
    /* renamed from: h */
    public void m79409h(Context context) {
        context.getApplicationContext().getContentResolver().unregisterContentObserver(this.f73894c);
    }
}
