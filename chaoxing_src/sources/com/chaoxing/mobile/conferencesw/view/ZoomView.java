package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ZoomView extends RelativeLayout {

    /* renamed from: v */
    public static final String f38876v = "ZoomView";

    /* renamed from: a */
    public float f38877a;

    /* renamed from: b */
    public float f38878b;

    /* renamed from: c */
    public float f38879c;

    /* renamed from: d */
    public float f38880d;

    /* renamed from: e */
    public float f38881e;

    /* renamed from: f */
    public float f38882f;

    /* renamed from: g */
    public float f38883g;

    /* renamed from: h */
    public float f38884h;

    /* renamed from: i */
    public int f38885i;

    /* renamed from: j */
    public int f38886j;

    /* renamed from: k */
    public int f38887k;

    /* renamed from: l */
    public int f38888l;

    /* renamed from: m */
    public int f38889m;

    /* renamed from: n */
    public float f38890n;

    /* renamed from: o */
    public float f38891o;

    /* renamed from: p */
    public Context f38892p;

    /* renamed from: q */
    public float f38893q;

    /* renamed from: r */
    public float f38894r;

    /* renamed from: s */
    public float f38895s;

    /* renamed from: t */
    public float f38896t;

    /* renamed from: u */
    public InterfaceC11412a f38897u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.ZoomView$a */
    public interface InterfaceC11412a {
        /* renamed from: a */
        void mo38745a();

        /* renamed from: b */
        void mo38746b(float scale);

        /* renamed from: c */
        void mo38747c();

        /* renamed from: d */
        void mo38748d(float actionX, float actionY);

        void onClick();
    }

    public ZoomView(Context context) {
        this(context, null);
        this.f38892p = context;
    }

    /* renamed from: c */
    public final float m43833c(MotionEvent event) {
        return (float) Math.toDegrees(Math.atan2(event.getY(0) - event.getY(1), event.getX(0) - event.getX(1)));
    }

    /* renamed from: d */
    public final float m43834d(MotionEvent event) {
        float x11 = event.getX(0) - event.getX(1);
        float y11 = event.getY(0) - event.getY(1);
        return (float) Math.sqrt((x11 * x11) + (y11 * y11));
    }

    /* renamed from: a */
    public void m43831a(boolean isLandscape) {
        int i11 = this.f38887k;
        int i12 = this.f38886j;
        if (isLandscape) {
            this.f38887k = Math.max(i11, i12);
            this.f38886j = Math.min(i11, i12);
        } else {
            this.f38887k = Math.min(i11, i12);
            this.f38886j = Math.max(i11, i12);
        }
        Log.i(f38876v, isLandscape + " ; originalWidth = " + this.f38887k + " originalHeight = " + this.f38886j);
    }

    /* renamed from: b */
    public final void m43832b(MotionEvent event) {
        this.f38879c = (this.f38879c * m43834d(event)) / this.f38884h;
        getMaxZoomViewHeight();
        if (this.f38879c < getMinimumScale()) {
            this.f38879c = getMinimumScale();
        }
        float f11 = this.f38879c;
        float f12 = this.f38891o;
        if (f11 > f12) {
            this.f38879c = f12;
        }
    }

    /* renamed from: f */
    public void m43836f(float x11, float y11) {
        this.f38877a = x11;
        this.f38878b = y11;
    }

    public float getMinimumScale() {
        return this.f38890n;
    }

    public int getOriginalHeight() {
        return this.f38886j;
    }

    public int getOriginalWidth() {
        return this.f38887k;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        InterfaceC11412a interfaceC11412a;
        Log.d(f38876v, " onInterceptTouchEvent  ");
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        this.f38893q = event.getRawX();
        this.f38894r = event.getRawY() - i11;
        getParent().requestDisallowInterceptTouchEvent(true);
        int action = event.getAction() & 255;
        if (action != 0) {
            if (action == 1) {
                InterfaceC11412a interfaceC11412a2 = this.f38897u;
                if (interfaceC11412a2 != null) {
                    interfaceC11412a2.mo38745a();
                }
                if (Math.abs(this.f38893q - this.f38895s) < 5.0f && Math.abs(this.f38894r - this.f38896t) < 5.0f && (interfaceC11412a = this.f38897u) != null) {
                    interfaceC11412a.onClick();
                }
            } else if (action == 2) {
                int i12 = this.f38885i;
                if (i12 == 1) {
                    this.f38877a = (this.f38877a + event.getRawX()) - this.f38882f;
                    float rawY = (this.f38878b + event.getRawY()) - this.f38883g;
                    this.f38878b = rawY;
                    InterfaceC11412a interfaceC11412a3 = this.f38897u;
                    if (interfaceC11412a3 != null) {
                        interfaceC11412a3.mo38748d(this.f38877a, rawY);
                    }
                    this.f38882f = event.getRawX();
                    this.f38883g = event.getRawY();
                } else if (i12 == 2) {
                    m43832b(event);
                    InterfaceC11412a interfaceC11412a4 = this.f38897u;
                    if (interfaceC11412a4 != null) {
                        interfaceC11412a4.mo38746b(this.f38879c);
                    }
                    setScaleX(this.f38879c);
                    setScaleY(this.f38879c);
                }
            } else if (action == 5) {
                this.f38885i = 2;
                this.f38884h = m43834d(event);
            } else if (action == 6) {
            }
            this.f38885i = 0;
            InterfaceC11412a interfaceC11412a5 = this.f38897u;
            if (interfaceC11412a5 != null) {
                interfaceC11412a5.mo38747c();
            }
        } else {
            this.f38885i = 1;
            this.f38882f = event.getRawX();
            this.f38883g = event.getRawY();
            this.f38895s = this.f38893q;
            this.f38896t = this.f38894r;
        }
        return super.onInterceptTouchEvent(event);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        InterfaceC11412a interfaceC11412a;
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        this.f38893q = event.getRawX();
        this.f38894r = event.getRawY() - i11;
        Log.d(f38876v, event.getAction() + " event.getAction() & MotionEvent.ACTION_MASK = " + (event.getAction() & 255));
        int action = event.getAction() & 255;
        if (action != 0) {
            if (action == 1) {
                InterfaceC11412a interfaceC11412a2 = this.f38897u;
                if (interfaceC11412a2 != null) {
                    interfaceC11412a2.mo38745a();
                }
                if (Math.abs(this.f38893q - this.f38895s) < 5.0f && Math.abs(this.f38894r - this.f38896t) < 5.0f && (interfaceC11412a = this.f38897u) != null) {
                    interfaceC11412a.onClick();
                }
            } else if (action == 2) {
                int i12 = this.f38885i;
                if (i12 == 1) {
                    this.f38877a = (this.f38877a + event.getRawX()) - this.f38882f;
                    float rawY = (this.f38878b + event.getRawY()) - this.f38883g;
                    this.f38878b = rawY;
                    InterfaceC11412a interfaceC11412a3 = this.f38897u;
                    if (interfaceC11412a3 != null) {
                        interfaceC11412a3.mo38748d(this.f38877a, rawY);
                    }
                    this.f38882f = event.getRawX();
                    this.f38883g = event.getRawY();
                } else if (i12 == 2) {
                    m43832b(event);
                    InterfaceC11412a interfaceC11412a4 = this.f38897u;
                    if (interfaceC11412a4 != null) {
                        interfaceC11412a4.mo38746b(this.f38879c);
                    }
                    setScaleX(this.f38879c);
                    setScaleY(this.f38879c);
                }
            } else if (action == 5) {
                this.f38885i = 2;
                this.f38884h = m43834d(event);
                this.f38881e = m43833c(event);
            } else if (action == 6) {
            }
            this.f38885i = 0;
            InterfaceC11412a interfaceC11412a5 = this.f38897u;
            if (interfaceC11412a5 != null) {
                interfaceC11412a5.mo38747c();
            }
        } else {
            this.f38885i = 1;
            this.f38882f = event.getRawX();
            this.f38883g = event.getRawY();
            this.f38895s = this.f38893q;
            this.f38896t = this.f38894r;
        }
        return super.onTouchEvent(event);
    }

    public void setScale(float scale) {
        this.f38879c = scale;
        setScaleX(scale);
        setScaleY(scale);
    }

    public void setTranslationListener(InterfaceC11412a translationListener) {
        this.f38897u = translationListener;
    }

    public ZoomView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
        this.f38892p = context;
    }

    private int getMaxZoomViewHeight() {
        int i11 = getResources().getConfiguration().orientation;
        getWidth();
        getHeight();
        int i12 = this.f38888l;
        int i13 = this.f38889m;
        if (i12 > i13) {
            i12 = i13;
        }
        return i12 - ((int) C6514d.m23592a(getContext(), 30.0f));
    }

    /* renamed from: e */
    public void m43835e(float minimumScale, float maxScale) {
        if (minimumScale < 0.1f) {
            minimumScale = 0.1f;
        }
        this.f38890n = minimumScale;
        this.f38891o = maxScale;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        super.onLayout(changed, l11, t11, r11, b11);
        if (this.f38886j == 0) {
            this.f38886j = getMeasuredHeight();
            this.f38887k = getMeasuredWidth();
            Context context = this.f38892p;
            if (context != null) {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                this.f38888l = displayMetrics.widthPixels;
                this.f38889m = displayMetrics.heightPixels;
            }
        }
    }

    public ZoomView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f38879c = 1.0f;
        this.f38886j = 0;
        this.f38887k = 0;
        this.f38888l = 0;
        this.f38889m = 0;
        this.f38890n = 0.4f;
        this.f38891o = 1.0f;
        this.f38892p = context;
        setClickable(true);
    }
}
