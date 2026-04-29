package com.chaoxing.fanya.aphone.p212ui.course;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.ui.course.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7322f extends PopupWindow {

    /* renamed from: a */
    public Context f23304a;

    /* renamed from: b */
    public WindowManager f23305b;

    /* renamed from: c */
    public View f23306c;

    @TargetApi(18)
    /* renamed from: a */
    public void m27218a(float dimAmount) {
        ViewGroup viewGroup = (ViewGroup) ((Activity) this.f23304a).getWindow().getDecorView().getRootView();
        ColorDrawable colorDrawable = new ColorDrawable(-16777216);
        colorDrawable.setBounds(0, 0, viewGroup.getWidth(), viewGroup.getHeight());
        colorDrawable.setAlpha((int) (dimAmount * 255.0f));
        viewGroup.getOverlay().add(colorDrawable);
    }

    @TargetApi(18)
    /* renamed from: b */
    public void m27219b() {
        ((ViewGroup) ((Activity) this.f23304a).getWindow().getDecorView().getRootView()).getOverlay().clear();
    }

    public C7322f(Context context, View contentView, int width, int height, boolean focusable) {
        super(contentView, width, height, focusable);
        this.f23304a = context;
        this.f23305b = (WindowManager) context.getSystemService("window");
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        m27219b();
        super.dismiss();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View anchor) {
        m27218a(0.15f);
        super.showAsDropDown(anchor);
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View parent, int gravity, int x11, int y11) {
        m27218a(0.15f);
        super.showAtLocation(parent, gravity, x11, y11);
    }
}
