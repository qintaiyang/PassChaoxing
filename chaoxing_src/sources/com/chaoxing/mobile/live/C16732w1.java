package com.chaoxing.mobile.live;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.w1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16732w1 {

    /* renamed from: a */
    public PopupWindow f59591a;

    /* renamed from: b */
    public View f59592b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.w1$a */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C16732w1.this.f59591a = null;
        }
    }

    /* renamed from: c */
    public final RelativeLayout m64909c(Context context, C16709v1 params, InterfaceC16676o3 listener) {
        ViewOnClickListenerC16747z1 viewOnClickListenerC16747z1 = new ViewOnClickListenerC16747z1(context);
        viewOnClickListenerC16747z1.m64930e(params.m64805g(), params.m64803e(), params.m64801c());
        viewOnClickListenerC16747z1.m64931f(params.m64799a()[0], params.m64799a()[1]);
        viewOnClickListenerC16747z1.setFocusable(true);
        viewOnClickListenerC16747z1.setFocusableInTouchMode(true);
        viewOnClickListenerC16747z1.m64932g(listener);
        return viewOnClickListenerC16747z1;
    }

    /* renamed from: d */
    public final RelativeLayout m64910d(Context context, C16709v1 params, InterfaceC16676o3 listener) {
        ViewOnClickListenerC16743y2 viewOnClickListenerC16743y2 = new ViewOnClickListenerC16743y2(context);
        viewOnClickListenerC16743y2.m64923f(params.m64805g(), params.m64803e(), params.m64804f(), params.m64801c(), listener);
        viewOnClickListenerC16743y2.m64924g(params.m64799a()[0], params.m64799a()[1]);
        viewOnClickListenerC16743y2.m64925h(String.valueOf(params.m64800b()));
        viewOnClickListenerC16743y2.setFocusable(true);
        viewOnClickListenerC16743y2.setFocusableInTouchMode(true);
        return viewOnClickListenerC16743y2;
    }

    /* renamed from: e */
    public void m64911e() {
        PopupWindow popupWindow = this.f59591a;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    /* renamed from: f */
    public void m64912f() {
        this.f59591a.setAnimationStyle(C25727R.style.popup_window);
        this.f59591a.showAtLocation(this.f59592b, 17, 0, 0);
    }

    public C16732w1(Context context, C16709v1 params, InterfaceC16676o3 listener) {
        this.f59592b = m64908b(context, params, listener);
        PopupWindow popupWindow = new PopupWindow(this.f59592b, -1, -1, true);
        this.f59591a = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.f59591a.setOnDismissListener(new a());
    }

    /* renamed from: b */
    public final RelativeLayout m64908b(Context context, C16709v1 params, InterfaceC16676o3 listener) {
        if (params.m64802d() == LiveType.PLAY) {
            return m64909c(context, params, listener);
        }
        if (params.m64802d() == LiveType.REPLAY) {
            return m64910d(context, params, listener);
        }
        return null;
    }
}
