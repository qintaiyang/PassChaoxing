package com.chaoxing.mobile.rklive;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkDragContainer extends RelativeLayout {

    /* renamed from: a */
    public WindowManager f79869a;

    /* renamed from: b */
    public DisplayMetrics f79870b;

    /* renamed from: c */
    public FrameLayout f79871c;

    /* renamed from: d */
    public FrameLayout f79872d;

    /* renamed from: e */
    public int f79873e;

    /* renamed from: f */
    public int f79874f;

    /* renamed from: g */
    public int f79875g;

    /* renamed from: h */
    public int f79876h;

    /* renamed from: i */
    public int f79877i;

    /* renamed from: j */
    public InterfaceC21634a f79878j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkDragContainer$a */
    public interface InterfaceC21634a {
        /* renamed from: a */
        void mo85480a();
    }

    public RkDragContainer(Context context) {
        super(context);
        m85613a();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        return true;
    }

    public FrameLayout getBgContainer() {
        return this.f79871c;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        InterfaceC21634a interfaceC21634a;
        this.f79869a.getDefaultDisplay().getMetrics(this.f79870b);
        DisplayMetrics displayMetrics = this.f79870b;
        int i11 = displayMetrics.widthPixels;
        int i12 = displayMetrics.heightPixels;
        int action = event.getAction();
        if (action == 0) {
            this.f79874f = (int) event.getRawX();
            int rawY = (int) event.getRawY();
            this.f79875g = rawY;
            this.f79876h = this.f79874f;
            this.f79877i = rawY;
        } else if (action != 1) {
            if (action == 2) {
                int rawX = ((int) event.getRawX()) - this.f79876h;
                int rawY2 = ((int) event.getRawY()) - this.f79877i;
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
                int measuredWidth = layoutParams.leftMargin + rawX;
                int measuredHeight = layoutParams.topMargin + rawY2;
                int measuredWidth2 = (i11 - measuredWidth) - getMeasuredWidth();
                int measuredHeight2 = ((i12 - this.f79873e) - measuredHeight) - getMeasuredHeight();
                int i13 = 0;
                if (measuredWidth < 0) {
                    measuredWidth2 = i11 - getMeasuredWidth();
                    measuredWidth = 0;
                }
                if (measuredWidth2 < 0) {
                    measuredWidth = i11 - getMeasuredWidth();
                    measuredWidth2 = 0;
                }
                if (measuredHeight < 0) {
                    measuredHeight2 = (i12 - this.f79873e) - getMeasuredHeight();
                    measuredHeight = 0;
                }
                if (measuredHeight2 < 0) {
                    measuredHeight = (i12 - this.f79873e) - getMeasuredHeight();
                } else {
                    i13 = measuredHeight2;
                }
                layoutParams.leftMargin = measuredWidth;
                layoutParams.topMargin = measuredHeight;
                layoutParams.rightMargin = measuredWidth2;
                layoutParams.bottomMargin = i13;
                setLayoutParams(layoutParams);
                this.f79876h = (int) event.getRawX();
                this.f79877i = (int) event.getRawY();
            }
        } else if (this.f79872d.getVisibility() != 0 && Math.abs(this.f79876h - this.f79874f) < 4 && Math.abs(this.f79877i - this.f79875g) < 4 && (interfaceC21634a = this.f79878j) != null) {
            interfaceC21634a.mo85480a();
        }
        return true;
    }

    public void setOnDragClickListener(InterfaceC21634a onDragClickListener) {
        this.f79878j = onDragClickListener;
    }

    public void setShadeVisible(boolean isVisible) {
        this.f79872d.setVisibility(isVisible ? 0 : 8);
    }

    public RkDragContainer(Context context, AttributeSet attrs) {
        super(context, attrs);
        m85613a();
    }

    /* renamed from: a */
    public final void m85613a() {
        this.f79869a = (WindowManager) getContext().getSystemService("window");
        this.f79870b = new DisplayMetrics();
        this.f79873e = C6515e.m23599d(getContext());
        View.inflate(getContext(), C8207R.layout.view_rk_drag_layout, this);
        this.f79871c = (FrameLayout) findViewById(C8207R.id.bg_container);
        FrameLayout frameLayout = (FrameLayout) findViewById(C8207R.id.shade);
        this.f79872d = frameLayout;
        frameLayout.setVisibility(8);
    }

    /* renamed from: b */
    public void m85614b(int l11, int t11, int r11, int b11) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = l11;
        layoutParams.topMargin = t11;
        layoutParams.rightMargin = r11;
        layoutParams.bottomMargin = b11;
        setLayoutParams(layoutParams);
    }

    public RkDragContainer(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m85613a();
    }
}
