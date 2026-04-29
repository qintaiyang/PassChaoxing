package com.vivo.push.util;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.vivo.push.p480a.C31616a;
import com.vivo.push.p481b.C31633n;
import com.vivo.push.p487g.C31709a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31800s implements InterfaceC31801t {

    /* renamed from: a */
    private static final String f121687a = "(" + Process.myPid() + ")";

    @Override // com.vivo.push.util.InterfaceC31801t
    /* renamed from: a */
    public final int mo128122a(String str, String str2) {
        return Log.e("VivoPush.Client.".concat(String.valueOf(str)), f121687a + str2);
    }

    @Override // com.vivo.push.util.InterfaceC31801t
    /* renamed from: b */
    public final int mo128127b(String str, String str2) {
        return Log.w("VivoPush.Client.".concat(String.valueOf(str)), f121687a + str2);
    }

    @Override // com.vivo.push.util.InterfaceC31801t
    /* renamed from: c */
    public final int mo128130c(String str, String str2) {
        return Log.d("VivoPush.Client.".concat(String.valueOf(str)), f121687a + str2);
    }

    @Override // com.vivo.push.util.InterfaceC31801t
    /* renamed from: a */
    public final int mo128124a(String str, Throwable th2) {
        return Log.e("VivoPush.Client.".concat(String.valueOf(str)), Log.getStackTraceString(th2));
    }

    @Override // com.vivo.push.util.InterfaceC31801t
    /* renamed from: b */
    public final int mo128128b(String str, String str2, Throwable th2) {
        if (!C31802u.m128142a()) {
            return -1;
        }
        return Log.i("VivoPush.Client.".concat(String.valueOf(str)), f121687a + str2, th2);
    }

    @Override // com.vivo.push.util.InterfaceC31801t
    /* renamed from: c */
    public final void mo128131c(Context context, String str) {
        if (m128121a()) {
            m128120a(context, str, 2);
        }
    }

    @Override // com.vivo.push.util.InterfaceC31801t
    /* renamed from: d */
    public final int mo128132d(String str, String str2) {
        if (C31802u.m128142a()) {
            return Log.i("VivoPush.Client.".concat(String.valueOf(str)), f121687a + str2);
        }
        return -1;
    }

    @Override // com.vivo.push.util.InterfaceC31801t
    /* renamed from: e */
    public final int mo128133e(String str, String str2) {
        if (C31802u.m128142a()) {
            return Log.v("VivoPush.Client.".concat(String.valueOf(str)), f121687a + str2);
        }
        return -1;
    }

    @Override // com.vivo.push.util.InterfaceC31801t
    /* renamed from: b */
    public final void mo128129b(Context context, String str) {
        if (m128121a()) {
            m128120a(context, str, 1);
        }
    }

    @Override // com.vivo.push.util.InterfaceC31801t
    /* renamed from: a */
    public final int mo128123a(String str, String str2, Throwable th2) {
        return Log.e("VivoPush.Client.".concat(String.valueOf(str)), f121687a + str2, th2);
    }

    @Override // com.vivo.push.util.InterfaceC31801t
    /* renamed from: a */
    public final String mo128125a(Throwable th2) {
        return Log.getStackTraceString(th2);
    }

    @Override // com.vivo.push.util.InterfaceC31801t
    /* renamed from: a */
    public final void mo128126a(Context context, String str) {
        if (m128121a()) {
            m128120a(context, str, 0);
        }
    }

    /* renamed from: a */
    private void m128120a(Context context, String str, int i11) {
        C31633n c31633n = new C31633n();
        c31633n.m127695b(str);
        c31633n.m127694a(i11);
        if (i11 > 0) {
            mo128132d("LogController", str);
        }
        c31633n.m127699g();
        C31616a.m127668a(context, c31633n, context.getPackageName());
    }

    /* renamed from: a */
    private static boolean m128121a() {
        C31802u.m128142a();
        return C31709a.m127832a().m127833b();
    }
}
