package com.chaoxing.mobile.office.widget;

import android.app.Dialog;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.widget.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public abstract class AbstractDialogC20209m extends Dialog {

    /* renamed from: a */
    public float f74506a;

    /* renamed from: b */
    public boolean f74507b;

    /* renamed from: a */
    public abstract int mo80048a();

    /* renamed from: b */
    public final void m80049b(MotionEvent event) {
        this.f74507b = false;
        this.f74506a = event.getY();
    }

    public AbstractDialogC20209m(@NonNull Context context) {
        super(context, C8207R.style.abnormal_dialog_style);
    }

    /* renamed from: d */
    public final void m80051d(MotionEvent event) {
        if (this.f74507b) {
            if (event.getY() >= mo80048a() / 6) {
                dismiss();
            } else if (getWindow() != null) {
                getWindow().getDecorView().setY(0.0f);
            }
        }
    }

    /* renamed from: c */
    public final void m80050c(MotionEvent event) {
        float y11 = event.getY() - this.f74506a;
        if ((this.f74507b || y11 >= ViewConfiguration.get(getContext()).getScaledWindowTouchSlop() * 2) && getWindow() != null) {
            if (event.getY() <= 0.0f) {
                getWindow().getDecorView().setY(0.0f);
            } else {
                getWindow().getDecorView().setY(event.getY());
            }
            this.f74507b = true;
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(@NonNull MotionEvent event) {
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    m80050c(event);
                }
            } else {
                m80051d(event);
            }
        } else {
            m80049b(event);
        }
        if (this.f74507b || super.dispatchTouchEvent(event)) {
            return true;
        }
        return false;
    }
}
