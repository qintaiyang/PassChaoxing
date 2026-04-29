package com.umeng.message.proguard;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import bf.C2970w;
import com.umeng.message.UTrack;
import com.umeng.message.api.UPushInAppMessageCallback;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31241t extends FrameLayout {

    /* renamed from: a */
    public View.OnClickListener f120240a;

    /* renamed from: b */
    public final C31252u f120241b;

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Boolean bool;
        if (this.f120240a != null) {
            if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                View.OnClickListener onClickListener = this.f120240a;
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

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            UPLog.m126627i("Pop", C2970w.f3125f, this.f120241b.f120253a.getMsgId());
            UTrack.getInstance().trackInAppNotifyShow(this.f120241b.f120253a);
            UPushInAppMessageCallback uPushInAppMessageCallback = AbstractC31283w8.f120324a.f120334j;
            if (uPushInAppMessageCallback != null) {
                uPushInAppMessageCallback.onShow(AbstractC31313z5.m126914a(), this.f120241b.f120253a);
            }
        } catch (Throwable th2) {
            UPLog.m126626e("Pop", "onAttachedToWindow", th2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            UPLog.m126627i("Pop", "detach", this.f120241b.f120253a.getMsgId());
            UPushInAppMessageCallback uPushInAppMessageCallback = AbstractC31283w8.f120324a.f120334j;
            if (uPushInAppMessageCallback != null) {
                uPushInAppMessageCallback.onDismiss(AbstractC31313z5.m126914a(), this.f120241b.f120253a);
            }
        } catch (Throwable th2) {
            UPLog.m126626e("Pop", "onDetachedFromWindow", th2);
        }
    }

    public void setDismissListener(View.OnClickListener onClickListener) {
        this.f120240a = onClickListener;
    }

    public C31241t(Activity activity, C31252u c31252u) {
        super(activity);
        setLayerType(1, null);
        this.f120241b = c31252u;
    }
}
