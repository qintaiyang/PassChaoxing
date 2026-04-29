package com.chaoxing.mobile.login.p231ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.yanzhenjie.recyclerview.SwipeMenuLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SwipeMenuLayoutFix extends SwipeMenuLayout {

    /* renamed from: w */
    public InterfaceC16846a f59928w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.SwipeMenuLayoutFix$a */
    public interface InterfaceC16846a {
        void onTouch(MotionEvent ev2);
    }

    public SwipeMenuLayoutFix(Context context) {
        super(context);
    }

    public SwipeMenuLayoutFix(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        InterfaceC16846a interfaceC16846a = this.f59928w;
        if (interfaceC16846a != null) {
            interfaceC16846a.onTouch(ev2);
        }
        return super.dispatchTouchEvent(ev2);
    }

    public void setListener(InterfaceC16846a listener) {
        this.f59928w = listener;
    }

    public SwipeMenuLayoutFix(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }
}
