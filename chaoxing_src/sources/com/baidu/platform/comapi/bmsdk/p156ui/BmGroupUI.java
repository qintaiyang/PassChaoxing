package com.baidu.platform.comapi.bmsdk.p156ui;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BmGroupUI extends BmBaseUI {

    /* renamed from: g */
    private ArrayList<BmBaseUI> f12987g;

    private BmGroupUI() {
        super(32, 0L);
        this.f12987g = new ArrayList<>();
    }

    private static native boolean nativeAddView(long j9, long j10, int i9);

    private static native boolean nativeRemoveAllViews(long j9);

    @Override // com.baidu.platform.comapi.bmsdk.p156ui.BmBaseUI
    /* renamed from: a */
    public BmBaseUI mo12940a(long j9) {
        if (this.nativeInstance == j9) {
            return this;
        }
        Iterator<BmBaseUI> it = this.f12987g.iterator();
        while (it.hasNext()) {
            BmBaseUI bmBaseUIMo12940a = it.next().mo12940a(j9);
            if (bmBaseUIMo12940a != null) {
                return bmBaseUIMo12940a;
            }
        }
        return null;
    }

    public BmGroupUI(int i9, long j9) {
        super(i9, j9);
        this.f12987g = new ArrayList<>();
    }

    /* renamed from: a */
    public boolean m12949a(BmBaseUI bmBaseUI) {
        return m12950a(bmBaseUI, -1);
    }

    /* renamed from: a */
    public boolean m12950a(BmBaseUI bmBaseUI, int i9) {
        if (bmBaseUI == null) {
            return false;
        }
        if (i9 >= 0 && i9 < this.f12987g.size()) {
            this.f12987g.add(i9, bmBaseUI);
        } else {
            this.f12987g.add(bmBaseUI);
        }
        return nativeAddView(getNativeInstance(), bmBaseUI.getNativeInstance(), i9);
    }
}
