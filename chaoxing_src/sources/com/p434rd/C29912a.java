package com.p434rd;

import a00.C0018a;
import androidx.annotation.Nullable;
import b00.C2835b;
import c00.InterfaceC3049b;
import e00.C32683a;
import g00.C33204a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rd.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29912a implements C2835b.a {

    /* renamed from: a */
    public C32683a f113374a;

    /* renamed from: b */
    public C0018a f113375b;

    /* renamed from: c */
    public a f113376c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rd.a$a */
    public interface a {
        /* renamed from: a */
        void mo121014a();
    }

    @Override // b00.C2835b.a
    /* renamed from: a */
    public void mo3084a(@Nullable InterfaceC3049b interfaceC3049b) {
        this.f113374a.m132890g(interfaceC3049b);
        a aVar = this.f113376c;
        if (aVar != null) {
            aVar.mo121014a();
        }
    }

    /* renamed from: b */
    public C0018a m121034b() {
        return this.f113375b;
    }

    /* renamed from: c */
    public C32683a m121035c() {
        return this.f113374a;
    }

    /* renamed from: d */
    public C33204a m121036d() {
        return this.f113374a.m132885b();
    }

    public C29912a(@Nullable a aVar) {
        this.f113376c = aVar;
        C32683a c32683a = new C32683a();
        this.f113374a = c32683a;
        this.f113375b = new C0018a(c32683a.m132885b(), this);
    }
}
