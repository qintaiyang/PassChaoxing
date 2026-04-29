package com.chaoxing.mobile.push;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.push.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20723o {

    /* renamed from: b */
    public static C20723o f76127b = new C20723o();

    /* renamed from: a */
    public InterfaceC20718j f76128a;

    /* renamed from: b */
    public static C20723o m81969b() {
        return f76127b;
    }

    /* renamed from: c */
    public InterfaceC20718j m81971c() {
        return this.f76128a;
    }

    /* renamed from: d */
    public void m81972d(Context context, int errorCode) {
        InterfaceC20718j interfaceC20718j = this.f76128a;
        if (interfaceC20718j != null) {
            interfaceC20718j.mo81934d(context, errorCode);
        }
    }

    /* renamed from: e */
    public void m81973e(Context context, String token) {
        InterfaceC20718j interfaceC20718j = this.f76128a;
        if (interfaceC20718j != null) {
            interfaceC20718j.mo81932b(context, token);
        }
    }

    /* renamed from: f */
    public void m81974f(Context context, String message) {
        InterfaceC20718j interfaceC20718j = this.f76128a;
        if (interfaceC20718j != null) {
            interfaceC20718j.mo81931a(context, message);
        }
    }

    /* renamed from: g */
    public void m81975g(Context context, String title, String message, String customerMessage) {
        InterfaceC20718j interfaceC20718j = this.f76128a;
        if (interfaceC20718j != null) {
            interfaceC20718j.mo81933c(context, title, message, customerMessage);
        }
    }

    /* renamed from: h */
    public void m81976h(InterfaceC20718j listener) {
        this.f76128a = listener;
    }

    /* renamed from: a */
    public void m81970a(Context context) {
    }

    /* renamed from: i */
    public void m81977i(Context context) {
    }
}
