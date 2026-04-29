package com.toofifi.mobile.p456ui.activity;

import android.view.WindowManager;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.ui.activity.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30660n implements PopupWindow.OnDismissListener {

    /* renamed from: a */
    public final /* synthetic */ PhotosListActivity f117276a;

    public C30660n(PhotosListActivity photosListActivity) {
        this.f117276a = photosListActivity;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        WindowManager.LayoutParams attributes = this.f117276a.getWindow().getAttributes();
        attributes.alpha = 1.0f;
        this.f117276a.getWindow().setAttributes(attributes);
    }
}
