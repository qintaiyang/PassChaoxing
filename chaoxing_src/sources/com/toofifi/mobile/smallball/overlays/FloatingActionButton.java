package com.toofifi.mobile.smallball.overlays;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.toofifi.mobile.C30454R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FloatingActionButton extends FrameLayout {

    /* renamed from: g */
    public static int f116871g = 40;

    /* renamed from: a */
    public View f116872a;

    /* renamed from: b */
    public boolean f116873b;

    /* renamed from: c */
    public int f116874c;

    /* renamed from: d */
    public int f116875d;

    /* renamed from: e */
    public int f116876e;

    /* renamed from: f */
    public int f116877f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.smallball.overlays.FloatingActionButton$a */
    public static class C30611a {

        /* renamed from: a */
        public Context f116878a;

        /* renamed from: b */
        public ViewGroup.LayoutParams f116879b;

        /* renamed from: c */
        public int f116880c;

        /* renamed from: d */
        public int f116881d;

        /* renamed from: e */
        public View f116882e;

        /* renamed from: f */
        public FrameLayout.LayoutParams f116883f;

        /* renamed from: g */
        public boolean f116884g;

        /* renamed from: b */
        public C30611a m124209b(int i11) {
            this.f116881d = i11;
            return this;
        }

        /* renamed from: c */
        public C30611a m124210c(View view, FrameLayout.LayoutParams layoutParams) {
            this.f116882e = view;
            this.f116883f = null;
            return this;
        }

        /* renamed from: d */
        public C30611a m124211d(ViewGroup.LayoutParams layoutParams) {
            this.f116879b = layoutParams;
            return this;
        }

        /* renamed from: e */
        public C30611a m124212e(boolean z11) {
            this.f116884g = z11;
            return this;
        }

        /* renamed from: f */
        public FloatingActionButton m124213f() {
            return new FloatingActionButton(this.f116878a, this.f116879b, null, this.f116881d, this.f116882e, this.f116883f, this.f116884g);
        }

        /* renamed from: g */
        public C30611a m124214g(int i11) {
            this.f116880c = i11;
            return this;
        }

        public C30611a(Context context) throws Resources.NotFoundException {
            this.f116878a = context;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(C30454R.dimen.floatview_default_size);
            int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(C30454R.dimen.floatview_default_margin);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize, 85);
            layoutParams.setMargins(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
            m124211d(layoutParams);
            m124214g(0);
            m124209b(4);
            m124212e(false);
        }

        /* renamed from: a */
        public static WindowManager.LayoutParams m124208a(Context context) throws Resources.NotFoundException {
            int i11;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(C30454R.dimen.floatview_default_size);
            if (Build.VERSION.SDK_INT < 26) {
                i11 = 2003;
            } else {
                i11 = 2038;
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(dimensionPixelSize, dimensionPixelSize, i11, FloatingActionButton.f116871g, -3);
            layoutParams.format = 1;
            layoutParams.gravity = 51;
            return layoutParams;
        }
    }

    public FloatingActionButton(@NonNull Context context) {
        super(context);
    }

    public FloatingActionButton(Context context, ViewGroup.LayoutParams layoutParams, Drawable drawable, int i11, View view, FrameLayout.LayoutParams layoutParams2, boolean z11) throws Resources.NotFoundException {
        super(context);
        this.f116873b = z11;
        if (!z11 && !(context instanceof Activity)) {
            throw new RuntimeException("Given context must be an instance of Activity, since this FAB is not a systemOverlay.");
        }
        m124204c(i11, layoutParams);
        setBackgroundResource((Drawable) null);
        if (view != null) {
            m124205d(view, layoutParams2);
        }
        setClickable(true);
        m124206e(layoutParams);
    }

    /* renamed from: a */
    public void m124202a() {
        if (this.f116873b) {
            getWindowManager().removeView(this);
        } else {
            ((ViewGroup) getActivityContentView()).removeView(this);
        }
    }

    /* renamed from: b */
    public void m124203b(int i11, int i12) {
        this.f116876e = i11;
        this.f116877f = i12;
    }

    /* renamed from: c */
    public void m124204c(int i11, ViewGroup.LayoutParams layoutParams) throws Resources.NotFoundException {
        int i12 = 17;
        boolean z11 = false;
        switch (i11) {
            case 1:
                i12 = 49;
                break;
            case 2:
                i12 = 53;
                break;
            case 3:
                i12 = 21;
                break;
            case 4:
                i12 = 85;
                break;
            case 5:
                i12 = 81;
                break;
            case 6:
                i12 = 83;
                break;
            case 7:
                i12 = 19;
                break;
            case 8:
                i12 = 51;
                break;
            case 9:
                break;
            default:
                z11 = true;
                break;
        }
        if (!this.f116873b) {
            try {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.gravity = i12;
                setLayoutParams(layoutParams2);
                return;
            } catch (ClassCastException unused) {
                throw new ClassCastException("layoutParams must be an instance of FrameLayout.LayoutParams, since this FAB is not a systemOverlay");
            }
        }
        try {
            WindowManager.LayoutParams layoutParams3 = (WindowManager.LayoutParams) layoutParams;
            layoutParams3.gravity = i12;
            if (z11) {
                int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(C30454R.dimen.floatview_default_x);
                int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(C30454R.dimen.floatview_default_y);
                this.f116874c = dimensionPixelSize;
                layoutParams3.x = dimensionPixelSize;
                this.f116875d = dimensionPixelSize2;
                layoutParams3.y = dimensionPixelSize2;
            }
            this.f116876e = layoutParams3.width;
            this.f116877f = layoutParams3.height;
            setLayoutParams(layoutParams3);
        } catch (ClassCastException unused2) {
            throw new ClassCastException("layoutParams must be an instance of WindowManager.LayoutParams, since this FAB is a systemOverlay");
        }
    }

    /* renamed from: d */
    public void m124205d(View view, FrameLayout.LayoutParams layoutParams) {
        this.f116872a = view;
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        }
        layoutParams.gravity = 17;
        view.setClickable(false);
        addView(view, layoutParams);
    }

    /* renamed from: e */
    public void m124206e(ViewGroup.LayoutParams layoutParams) {
        if (!this.f116873b) {
            ((ViewGroup) getActivityContentView()).addView(this, layoutParams);
        } else {
            try {
                getWindowManager().addView(this, layoutParams);
            } catch (SecurityException unused) {
                throw new SecurityException("Your application must have SYSTEM_ALERT_WINDOW permission to create a system window.");
            }
        }
    }

    /* renamed from: f */
    public void m124207f(int i11, int i12) {
        this.f116874c = i11;
        this.f116875d = i12;
    }

    public View getContentView() {
        return this.f116872a;
    }

    public int getParamH() {
        return this.f116877f;
    }

    public int getParamW() {
        return this.f116876e;
    }

    public int getParamX() {
        return this.f116874c;
    }

    public int getParamY() {
        return this.f116875d;
    }

    public void setParamH(int i11) {
        this.f116877f = i11;
    }

    public void setParamW(int i11) {
        this.f116876e = i11;
    }

    public void setParamX(int i11) {
        this.f116874c = i11;
    }

    public void setParamY(int i11) {
        this.f116875d = i11;
    }

    private void setBackgroundResource(Drawable drawable) {
        setBackground(drawable);
    }

    public View getActivityContentView() {
        try {
            return ((Activity) getContext()).getWindow().getDecorView().findViewById(R.id.content);
        } catch (ClassCastException unused) {
            throw new ClassCastException("Please provide an Activity context for this FloatingActionButton.");
        }
    }

    public WindowManager getWindowManager() {
        return (WindowManager) getContext().getSystemService("window");
    }
}
