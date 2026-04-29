package com.chaoxing.mobile.live;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class KeyboardLayout extends RelativeLayout {

    /* renamed from: a */
    public int f58509a;

    /* renamed from: b */
    public int f58510b;

    /* renamed from: c */
    public Rect f58511c;

    /* renamed from: d */
    public int f58512d;

    /* renamed from: e */
    public int f58513e;

    /* renamed from: f */
    public DisplayMetrics f58514f;

    /* renamed from: g */
    public WindowManager f58515g;

    public KeyboardLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m63354a() {
        this.f58509a = 0;
        this.f58510b = 0;
        this.f58511c = new Rect();
        this.f58515g = (WindowManager) getContext().getSystemService("window");
        this.f58514f = new DisplayMetrics();
    }

    public KeyboardLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        getWindowVisibleDisplayFrame(this.f58511c);
        this.f58515g.getDefaultDisplay().getMetrics(this.f58514f);
        DisplayMetrics displayMetrics = this.f58514f;
        this.f58510b = displayMetrics.widthPixels;
        int i11 = displayMetrics.heightPixels;
        this.f58509a = i11;
        Rect rect = this.f58511c;
        if (i11 - (rect.bottom - rect.top) > i11 / 4) {
            super.onMeasure(this.f58512d, this.f58513e);
            return;
        }
        this.f58512d = widthMeasureSpec;
        this.f58513e = heightMeasureSpec;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    public KeyboardLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public KeyboardLayout(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        m63354a();
    }
}
