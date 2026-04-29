package com.umeng.message.proguard;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31154l0 extends C31214q5 {

    /* renamed from: c */
    public View.OnClickListener f120050c;

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Boolean bool;
        if (this.f120050c != null) {
            if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                View.OnClickListener onClickListener = this.f120050c;
                if (onClickListener != null) {
                    onClickListener.onClick(this);
                    bool = Boolean.TRUE;
                } else {
                    bool = Boolean.FALSE;
                }
            } else {
                bool = null;
            }
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public void setDismissListener(View.OnClickListener onClickListener) {
        this.f120050c = onClickListener;
    }

    public C31154l0(Context context) {
        super(context);
        setLayerType(1, null);
    }

    @Override // com.umeng.message.proguard.C31214q5
    public AbstractC31213q4 getOnStatusListener() {
        return super.getOnStatusListener();
    }
}
