package com.chaoxing.library.app;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ie.C33965k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ProtectionModeWindow extends FrameLayout {

    /* renamed from: a */
    public WindowManager f26336a;

    public ProtectionModeWindow(@NonNull Context context) {
        super(context);
        m30964b();
    }

    /* renamed from: a */
    public void m30963a() {
        try {
            this.f26336a.removeView(this);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public ProtectionModeWindow(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m30964b();
    }

    /* renamed from: b */
    public final void m30964b() {
        int i11;
        try {
            this.f26336a = (WindowManager) getContext().getSystemService("window");
            setBackgroundColor(C8104e.m30969l().m30982p());
            if (Build.VERSION.SDK_INT < 26) {
                i11 = 2002;
            } else {
                i11 = 2038;
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, i11, 56, 1);
            layoutParams.gravity = 81;
            if (C33965k.m137173a(getContext())) {
                this.f26336a.addView(this, layoutParams);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public ProtectionModeWindow(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m30964b();
    }
}
