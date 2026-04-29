package com.vivo.push.util;

import android.content.Context;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.af */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31781af implements InterfaceC31786e {

    /* renamed from: a */
    private static final HashMap<String, Integer> f121632a = new HashMap<>();

    /* renamed from: b */
    private static final HashMap<String, Long> f121633b = new HashMap<>();

    /* renamed from: c */
    private static final HashMap<String, String> f121634c = new HashMap<>();

    /* renamed from: d */
    private static C31781af f121635d;

    /* renamed from: e */
    private Context f121636e;

    /* renamed from: f */
    private InterfaceC31786e f121637f;

    /* renamed from: g */
    private boolean f121638g;

    /* renamed from: b */
    public static synchronized C31781af m128046b(Context context) {
        try {
            if (f121635d == null) {
                f121635d = new C31781af(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f121635d;
    }

    /* renamed from: a */
    public final void m128047a() {
        C31780ae c31780ae = new C31780ae();
        if (c31780ae.mo128038a(this.f121636e)) {
            c31780ae.m128045a();
            C31802u.m128151d("SystemCache", "sp cache is cleared");
        }
    }

    private C31781af(Context context) {
        this.f121638g = false;
        this.f121636e = context;
        this.f121638g = mo128038a(context);
        C31802u.m128151d("SystemCache", "init status is " + this.f121638g + ";  curCache is " + this.f121637f);
    }

    @Override // com.vivo.push.util.InterfaceC31786e
    /* renamed from: b */
    public final void mo128039b(String str, String str2) {
        InterfaceC31786e interfaceC31786e;
        f121634c.put(str, str2);
        if (!this.f121638g || (interfaceC31786e = this.f121637f) == null) {
            return;
        }
        interfaceC31786e.mo128039b(str, str2);
    }

    @Override // com.vivo.push.util.InterfaceC31786e
    /* renamed from: a */
    public final boolean mo128038a(Context context) {
        C31778ac c31778ac = new C31778ac();
        this.f121637f = c31778ac;
        boolean zMo128038a = c31778ac.mo128038a(context);
        if (!zMo128038a) {
            C31780ae c31780ae = new C31780ae();
            this.f121637f = c31780ae;
            zMo128038a = c31780ae.mo128038a(context);
        }
        if (!zMo128038a) {
            this.f121637f = null;
        }
        return zMo128038a;
    }

    @Override // com.vivo.push.util.InterfaceC31786e
    /* renamed from: a */
    public final String mo128037a(String str, String str2) {
        InterfaceC31786e interfaceC31786e;
        String str3 = f121634c.get(str);
        return (str3 != null || (interfaceC31786e = this.f121637f) == null) ? str3 : interfaceC31786e.mo128037a(str, str2);
    }
}
