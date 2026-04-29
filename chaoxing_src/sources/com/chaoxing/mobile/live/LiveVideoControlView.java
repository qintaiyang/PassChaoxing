package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveVideoControlView extends FrameLayout {

    /* renamed from: i */
    public static final float f59234i = 2.5f;

    /* renamed from: a */
    public boolean f59235a;

    /* renamed from: b */
    public boolean f59236b;

    /* renamed from: c */
    public boolean f59237c;

    /* renamed from: d */
    public float f59238d;

    /* renamed from: e */
    public float f59239e;

    /* renamed from: f */
    public final float f59240f;

    /* renamed from: g */
    public GestureDetector f59241g;

    /* renamed from: h */
    public InterfaceC16686q3 f59242h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveVideoControlView$a */
    public class C16588a extends GestureDetector.SimpleOnGestureListener {
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            return true;
        }

        public C16588a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e11) {
            if (LiveVideoControlView.this.f59242h != null) {
                LiveVideoControlView.this.f59242h.mo64188H();
            }
            return super.onDoubleTap(e11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e11) {
            if (LiveVideoControlView.this.f59242h != null) {
                LiveVideoControlView.this.f59242h.mo63940z();
            }
            return super.onSingleTapConfirmed(e11);
        }
    }

    public LiveVideoControlView(Context context) {
        super(context);
        this.f59241g = new GestureDetector(getContext(), new C16588a());
        this.f59240f = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* renamed from: b */
    public final void m64498b(float absDeltaX, float absDeltaY) {
        float f11 = this.f59240f;
        if (absDeltaX >= f11 || absDeltaY >= f11) {
            if (absDeltaX >= f11) {
                m64500d(false, false, true);
                return;
            }
            float f12 = this.f59238d;
            if (f12 <= 0.0f || f12 >= getWidth() * 0.5f) {
                m64500d(false, true, false);
            } else {
                m64500d(true, false, false);
            }
        }
    }

    /* renamed from: c */
    public final void m64499c(float deltaX, float deltaY, float x11, float y11) {
        if (this.f59237c) {
            if (Math.abs(deltaX) >= 2.5f) {
                float width = deltaX / getWidth();
                InterfaceC16686q3 interfaceC16686q3 = this.f59242h;
                if (interfaceC16686q3 != null) {
                    interfaceC16686q3.onProgress(width);
                }
                this.f59238d = x11;
                return;
            }
            return;
        }
        if (this.f59235a) {
            float height = (-deltaY) / getHeight();
            InterfaceC16686q3 interfaceC16686q32 = this.f59242h;
            if (interfaceC16686q32 != null) {
                interfaceC16686q32.mo63930B(height);
            }
            this.f59239e = y11;
            return;
        }
        if (this.f59236b) {
            float height2 = (-deltaY) / getHeight();
            InterfaceC16686q3 interfaceC16686q33 = this.f59242h;
            if (interfaceC16686q33 != null) {
                interfaceC16686q33.mo63929A(height2);
            }
            this.f59239e = y11;
        }
    }

    /* renamed from: d */
    public final void m64500d(boolean isBrightness, boolean isVolume, boolean isProgress) {
        this.f59235a = isBrightness;
        this.f59236b = isVolume;
        this.f59237c = isProgress;
    }

    public void setOnLiveOperationListener(InterfaceC16686q3 onLiveOperationListener) {
        this.f59242h = onLiveOperationListener;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        InterfaceC16686q3 interfaceC16686q3;
        float x11 = event.getX();
        float y11 = event.getY();
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3 && (interfaceC16686q3 = this.f59242h) != null) {
                        interfaceC16686q3.mo63939y();
                    }
                } else {
                    float f11 = x11 - this.f59238d;
                    float f12 = y11 - this.f59239e;
                    if (!this.f59235a && !this.f59236b && !this.f59237c) {
                        m64498b(Math.abs(f11), Math.abs(f12));
                    }
                    m64499c(f11, f12, x11, y11);
                }
            } else {
                m64500d(false, false, false);
                InterfaceC16686q3 interfaceC16686q32 = this.f59242h;
                if (interfaceC16686q32 != null) {
                    interfaceC16686q32.mo63939y();
                }
            }
        } else {
            this.f59238d = x11;
            this.f59239e = y11;
            InterfaceC16686q3 interfaceC16686q33 = this.f59242h;
            if (interfaceC16686q33 != null) {
                interfaceC16686q33.mo63933E();
            }
        }
        return this.f59241g.onTouchEvent(event);
    }

    public LiveVideoControlView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f59241g = new GestureDetector(getContext(), new C16588a());
        this.f59240f = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public LiveVideoControlView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f59241g = new GestureDetector(getContext(), new C16588a());
        this.f59240f = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
