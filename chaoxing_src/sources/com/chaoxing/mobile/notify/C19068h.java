package com.chaoxing.mobile.notify;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.libhtmleditor.manager.C7685b;
import com.chaoxing.mobile.AppApplication;
import com.chaoxing.mobile.notify.widget.FloatScreenNoticeView;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19068h {

    /* renamed from: d */
    public static final String f69717d = "NoticeFloatScreenManage";

    /* renamed from: e */
    public static volatile C19068h f69718e;

    /* renamed from: a */
    public WindowManager f69719a = null;

    /* renamed from: b */
    public FloatScreenNoticeView f69720b = null;

    /* renamed from: c */
    public final Map<String, View> f69721c = new HashMap();

    /* renamed from: a */
    public static C19068h m75045a() {
        if (f69718e == null) {
            synchronized (C19068h.class) {
                try {
                    if (f69718e == null) {
                        f69718e = new C19068h();
                    }
                } finally {
                }
            }
        }
        return f69718e;
    }

    /* renamed from: b */
    public FloatScreenNoticeView m75046b(Context context, Activity activity, String fragmentKey) {
        this.f69719a = (WindowManager) context.getSystemService("window");
        WindowManager.LayoutParams layoutParamsM31470e = ((AppApplication) context.getApplicationContext()).m31470e();
        layoutParamsM31470e.type = 2038;
        if (Build.VERSION.SDK_INT < 26) {
            layoutParamsM31470e.type = 2002;
        }
        layoutParamsM31470e.format = 1;
        layoutParamsM31470e.flags = 40;
        layoutParamsM31470e.gravity = 51;
        layoutParamsM31470e.x = (int) (C6515e.m23596a(activity).getWidth() - C6514d.m23592a(context, 76.0f));
        layoutParamsM31470e.y = C7685b.m29114A(context, 100, true);
        layoutParamsM31470e.width = -2;
        layoutParamsM31470e.height = -2;
        FloatScreenNoticeView floatScreenNoticeView = this.f69720b;
        if (floatScreenNoticeView != null && floatScreenNoticeView.isAttachedToWindow()) {
            this.f69719a.removeView(this.f69720b);
        }
        FloatScreenNoticeView floatScreenNoticeView2 = new FloatScreenNoticeView(context);
        this.f69720b = floatScreenNoticeView2;
        try {
            this.f69719a.addView(floatScreenNoticeView2, layoutParamsM31470e);
            this.f69721c.put(fragmentKey, this.f69720b);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f69717d, " getFloatView addView failed... ", e11);
        }
        return this.f69720b;
    }

    /* renamed from: c */
    public void m75047c(String fragmentKey) {
        View view;
        WindowManager windowManager;
        if (this.f69721c.isEmpty() || !this.f69721c.containsKey(fragmentKey) || (view = this.f69721c.get(fragmentKey)) == null || !view.isAttachedToWindow() || (windowManager = this.f69719a) == null) {
            return;
        }
        try {
            windowManager.removeView(view);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f69717d, " removeView failed... ", e11);
        }
        this.f69721c.remove(fragmentKey);
    }
}
