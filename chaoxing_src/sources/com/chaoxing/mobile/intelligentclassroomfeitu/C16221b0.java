package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.content.Context;
import android.content.Intent;
import android.view.WindowManager;
import com.chaoxing.mobile.intelligentclassroomfeitu.FeituMirrShowFloatView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16221b0 implements FeituMirrShowFloatView.InterfaceC16189c {

    /* renamed from: c */
    public static volatile C16221b0 f58063c;

    /* renamed from: a */
    public final WindowManager f58064a;

    /* renamed from: b */
    public FeituMirrShowFloatView f58065b;

    /* renamed from: b */
    public static C16221b0 m62769b(Context context) {
        if (f58063c == null) {
            synchronized (C16221b0.class) {
                try {
                    if (f58063c == null) {
                        f58063c = new C16221b0(context);
                    }
                } finally {
                }
            }
        }
        return f58063c;
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.FeituMirrShowFloatView.InterfaceC16189c
    /* renamed from: a */
    public void mo62586a() {
        Intent intent = new Intent(this.f58065b.getContext(), (Class<?>) FeituMirrFinishDialogActivity.class);
        intent.addFlags(131072);
        this.f58065b.getContext().startActivity(intent);
    }

    /* renamed from: c */
    public void m62770c(Context context) {
        if (this.f58065b == null) {
            FeituMirrShowFloatView feituMirrShowFloatView = new FeituMirrShowFloatView(context);
            this.f58065b = feituMirrShowFloatView;
            feituMirrShowFloatView.setOnFeituMirrFloatViewListener(this);
            this.f58065b.m62584a();
        }
    }

    /* renamed from: d */
    public void m62771d() {
        FeituMirrShowFloatView feituMirrShowFloatView = this.f58065b;
        if (feituMirrShowFloatView != null) {
            WindowManager windowManager = this.f58064a;
            if (windowManager != null && feituMirrShowFloatView != null) {
                windowManager.removeView(feituMirrShowFloatView);
            }
            this.f58065b = null;
        }
    }

    public C16221b0(Context context) {
        this.f58064a = (WindowManager) context.getApplicationContext().getSystemService("window");
    }
}
