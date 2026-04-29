package com.huawei.hms.base.log;

import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.base.log.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27278b {

    /* renamed from: b */
    private String f102725b;

    /* renamed from: a */
    private int f102724a = 4;

    /* renamed from: c */
    private InterfaceC27280d f102726c = new C27279c();

    /* renamed from: a */
    public void m109635a(Context context, int i11, String str) {
        this.f102724a = i11;
        this.f102725b = str;
        this.f102726c.mo109628a(context, "HMSCore");
    }

    /* renamed from: b */
    public void m109639b(int i11, String str, String str2, Throwable th2) {
        try {
            if (m109638a(i11)) {
                C27281e c27281eM109631a = m109631a(i11, str, str2, th2);
                String str3 = c27281eM109631a.m109647c() + c27281eM109631a.m109646a();
                this.f102726c.mo109630a(str3, i11, str, str2 + '\n' + Log.getStackTraceString(th2));
            }
        } catch (OutOfMemoryError unused) {
            m109632b();
        }
    }

    /* renamed from: a */
    public InterfaceC27280d m109633a() {
        return this.f102726c;
    }

    /* renamed from: a */
    public void m109636a(InterfaceC27280d interfaceC27280d) {
        this.f102726c = interfaceC27280d;
    }

    /* renamed from: b */
    private void m109632b() {
        try {
            Log.e("HMSSDK_LogAdaptor", "log happened OOM error.");
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public boolean m109638a(int i11) {
        return i11 >= this.f102724a;
    }

    /* renamed from: a */
    public void m109634a(int i11, String str, String str2) {
        try {
            if (m109638a(i11)) {
                C27281e c27281eM109631a = m109631a(i11, str, str2, null);
                this.f102726c.mo109630a(c27281eM109631a.m109647c() + c27281eM109631a.m109646a(), i11, str, str2);
            }
        } catch (OutOfMemoryError unused) {
            m109632b();
        }
    }

    /* renamed from: a */
    public void m109637a(String str, String str2) {
        try {
            C27281e c27281eM109631a = m109631a(4, str, str2, null);
            this.f102726c.mo109630a(c27281eM109631a.m109647c() + '\n' + c27281eM109631a.m109646a(), 4, str, str2);
        } catch (OutOfMemoryError unused) {
            m109632b();
        }
    }

    /* renamed from: a */
    private C27281e m109631a(int i11, String str, String str2, Throwable th2) {
        C27281e c27281e = new C27281e(8, this.f102725b, i11, str);
        c27281e.m109644a((C27281e) str2);
        c27281e.m109645a(th2);
        return c27281e;
    }
}
