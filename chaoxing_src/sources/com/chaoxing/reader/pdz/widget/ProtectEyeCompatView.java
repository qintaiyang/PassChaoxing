package com.chaoxing.reader.pdz.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.util.C23881f;
import ie.C33965k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ProtectEyeCompatView extends FrameLayout {

    /* renamed from: a */
    public View f89463a;

    /* renamed from: b */
    public int f89464b;

    public ProtectEyeCompatView(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: d */
    public void m96752d(int direction) {
        m96753e(direction, false);
    }

    public ProtectEyeCompatView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m96749a() {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f89463a.setVisibility(8);
        }
    }

    /* renamed from: b */
    public final void m96750b() {
        View view = new View(getContext());
        this.f89463a = view;
        view.setBackgroundColor(getResources().getColor(C23502R.color.lib_reader_color_eyes_protect_color));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 48;
        layoutParams.height = C23881f.m97052k(getContext());
        this.f89463a.setLayoutParams(layoutParams);
        this.f89463a.setVisibility(8);
        addView(this.f89463a);
    }

    /* renamed from: c */
    public void m96751c() {
        m96753e(this.f89464b, true);
    }

    /* renamed from: e */
    public final void m96753e(int direction, boolean force) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (C8104e.m30969l().m30986t() && C33965k.m137173a(getContext())) {
                if (!force && this.f89464b == direction) {
                    return;
                }
                this.f89464b = direction;
                if (direction == 1) {
                    this.f89463a.setVisibility(0);
                    return;
                }
            }
            m96749a();
        }
    }

    public ProtectEyeCompatView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f89464b = 1;
        if (Build.VERSION.SDK_INT >= 23) {
            m96750b();
        }
    }
}
