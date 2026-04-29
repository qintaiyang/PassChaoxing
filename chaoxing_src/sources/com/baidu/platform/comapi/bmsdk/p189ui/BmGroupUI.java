package com.baidu.platform.comapi.bmsdk.p189ui;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BmGroupUI extends BmBaseUI {

    /* renamed from: g */
    private ArrayList<BmBaseUI> f14714g;

    private BmGroupUI() {
        super(32, 0L);
        this.f14714g = new ArrayList<>();
    }

    private static native boolean nativeAddView(long j11, long j12, int i11);

    private static native boolean nativeRemoveAllViews(long j11);

    @Override // com.baidu.platform.comapi.bmsdk.p189ui.BmBaseUI
    /* renamed from: a */
    public BmBaseUI mo16221a(long j11) {
        if (this.nativeInstance == j11) {
            return this;
        }
        Iterator<BmBaseUI> it = this.f14714g.iterator();
        while (it.hasNext()) {
            BmBaseUI bmBaseUIMo16221a = it.next().mo16221a(j11);
            if (bmBaseUIMo16221a != null) {
                return bmBaseUIMo16221a;
            }
        }
        return null;
    }

    public BmGroupUI(int i11, long j11) {
        super(i11, j11);
        this.f14714g = new ArrayList<>();
    }

    /* renamed from: a */
    public boolean m16230a(BmBaseUI bmBaseUI) {
        return m16231a(bmBaseUI, -1);
    }

    /* renamed from: a */
    public boolean m16231a(BmBaseUI bmBaseUI, int i11) {
        if (bmBaseUI == null) {
            return false;
        }
        if (i11 >= 0 && i11 < this.f14714g.size()) {
            this.f14714g.add(i11, bmBaseUI);
        } else {
            this.f14714g.add(bmBaseUI);
        }
        return nativeAddView(getNativeInstance(), bmBaseUI.getNativeInstance(), i11);
    }
}
