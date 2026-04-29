package com.yanzhenjie.recyclerview.touch;

import androidx.recyclerview.widget.ItemTouchHelper;
import n30.C37864a;
import n30.InterfaceC37865b;
import n30.InterfaceC37866c;
import n30.InterfaceC37867d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DefaultItemTouchHelper extends ItemTouchHelper {

    /* renamed from: a */
    public C37864a f124474a;

    public DefaultItemTouchHelper() {
        this(new C37864a());
    }

    public DefaultItemTouchHelper(C37864a c37864a) {
        super(c37864a);
        this.f124474a = c37864a;
    }

    /* renamed from: a */
    public InterfaceC37865b m131469a() {
        return this.f124474a.m155830a();
    }

    /* renamed from: b */
    public InterfaceC37866c m131470b() {
        return this.f124474a.m155831b();
    }

    /* renamed from: c */
    public InterfaceC37867d m131471c() {
        return this.f124474a.m155832c();
    }

    /* renamed from: d */
    public boolean m131472d() {
        return this.f124474a.isItemViewSwipeEnabled();
    }

    /* renamed from: e */
    public boolean m131473e() {
        return this.f124474a.isLongPressDragEnabled();
    }

    /* renamed from: f */
    public void m131474f(boolean z11) {
        this.f124474a.m155833d(z11);
    }

    /* renamed from: g */
    public void m131475g(boolean z11) {
        this.f124474a.m155834e(z11);
    }

    /* renamed from: h */
    public void m131476h(InterfaceC37865b interfaceC37865b) {
        this.f124474a.m155835f(interfaceC37865b);
    }

    /* renamed from: i */
    public void m131477i(InterfaceC37866c interfaceC37866c) {
        this.f124474a.m155836g(interfaceC37866c);
    }

    /* renamed from: j */
    public void m131478j(InterfaceC37867d interfaceC37867d) {
        this.f124474a.m155837h(interfaceC37867d);
    }
}
