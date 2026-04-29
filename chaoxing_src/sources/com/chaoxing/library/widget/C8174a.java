package com.chaoxing.library.widget;

import android.view.View;
import com.chaoxing.library.widget.CToolbar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.widget.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8174a implements CToolbar.InterfaceC8173c {
    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar toolbar, View actionView) {
        if (actionView == toolbar.getLeftAction()) {
            m31342b(toolbar, actionView);
            return;
        }
        if (actionView == toolbar.getLeftAction2()) {
            m31341a(toolbar, actionView);
        } else if (actionView == toolbar.getRightAction()) {
            m31344d(toolbar, actionView);
        } else if (actionView == toolbar.getRightAction2()) {
            m31343c(toolbar, actionView);
        }
    }

    /* renamed from: a */
    public void m31341a(CToolbar toolbar, View actionView) {
    }

    /* renamed from: b */
    public void m31342b(CToolbar toolbar, View actionView) {
    }

    /* renamed from: c */
    public void m31343c(CToolbar toolbar, View actionView) {
    }

    /* renamed from: d */
    public void m31344d(CToolbar toolbar, View actionView) {
    }
}
