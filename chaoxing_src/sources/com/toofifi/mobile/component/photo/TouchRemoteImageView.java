package com.toofifi.mobile.component.photo;

import a30.ApplicationC0064a;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import android.widget.Scroller;
import com.hyphenate.util.ImageUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.utils.C30685a;
import java.io.IOException;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TouchRemoteImageView extends ImageView {

    /* renamed from: A */
    public View.OnTouchListener f116411A;

    /* renamed from: B */
    public InterfaceC30559f f116412B;

    /* renamed from: C */
    public ViewOnTouchListenerC30560g f116413C;

    /* renamed from: D */
    public int f116414D;

    /* renamed from: E */
    public int f116415E;

    /* renamed from: F */
    public int f116416F;

    /* renamed from: G */
    public int f116417G;

    /* renamed from: H */
    public long f116418H;

    /* renamed from: I */
    public float f116419I;

    /* renamed from: J */
    public float f116420J;

    /* renamed from: K */
    public boolean f116421K;

    /* renamed from: L */
    public boolean f116422L;

    /* renamed from: a */
    public float f116423a;

    /* renamed from: b */
    public Matrix f116424b;

    /* renamed from: c */
    public Matrix f116425c;

    /* renamed from: d */
    public State f116426d;

    /* renamed from: e */
    public float f116427e;

    /* renamed from: f */
    public float f116428f;

    /* renamed from: g */
    public float f116429g;

    /* renamed from: h */
    public float f116430h;

    /* renamed from: i */
    public float[] f116431i;

    /* renamed from: j */
    public Context f116432j;

    /* renamed from: k */
    public RunnableC30557d f116433k;

    /* renamed from: l */
    public ImageView.ScaleType f116434l;

    /* renamed from: m */
    public boolean f116435m;

    /* renamed from: n */
    public boolean f116436n;

    /* renamed from: o */
    public C30562i f116437o;

    /* renamed from: p */
    public int f116438p;

    /* renamed from: q */
    public int f116439q;

    /* renamed from: r */
    public int f116440r;

    /* renamed from: s */
    public int f116441s;

    /* renamed from: t */
    public float f116442t;

    /* renamed from: u */
    public float f116443u;

    /* renamed from: v */
    public float f116444v;

    /* renamed from: w */
    public float f116445w;

    /* renamed from: x */
    public ScaleGestureDetector f116446x;

    /* renamed from: y */
    public GestureDetector f116447y;

    /* renamed from: z */
    public GestureDetector.OnDoubleTapListener f116448z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum State {
        NONE,
        DRAG,
        ZOOM,
        FLING,
        ANIMATE_ZOOM
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(9)
    /* renamed from: com.toofifi.mobile.component.photo.TouchRemoteImageView$b */
    public class C30555b {

        /* renamed from: a */
        public Scroller f116451a;

        /* renamed from: b */
        public OverScroller f116452b;

        /* renamed from: c */
        public boolean f116453c = false;

        /* renamed from: a */
        public void m123969a(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            if (this.f116453c) {
                this.f116451a.fling(i11, i12, i13, i14, i15, i16, i17, i18);
            } else {
                this.f116452b.fling(i11, i12, i13, i14, i15, i16, i17, i18);
            }
        }

        public C30555b(TouchRemoteImageView touchRemoteImageView, Context context) {
            this.f116452b = new OverScroller(context);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.photo.TouchRemoteImageView$c */
    public class RunnableC30556c implements Runnable {

        /* renamed from: a */
        private float f116454a;

        /* renamed from: a */
        private long f116455a;

        /* renamed from: a */
        private PointF f116456a;

        /* renamed from: a */
        private boolean f116459a;

        /* renamed from: b */
        private float f116460b;

        /* renamed from: b */
        private PointF f116461b;

        /* renamed from: c */
        private float f116462c;

        /* renamed from: d */
        private float f116463d;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: a */
        private AccelerateDecelerateInterpolator f116457a = new AccelerateDecelerateInterpolator();

        public RunnableC30556c(float f11, float f12, float f13, boolean z11) {
            TouchRemoteImageView.this.setState(State.ANIMATE_ZOOM);
            this.f116455a = System.currentTimeMillis();
            this.f116454a = TouchRemoteImageView.this.f116423a;
            this.f116460b = f11;
            this.f116459a = z11;
            PointF pointFM123962i = TouchRemoteImageView.this.m123962i(f12, f13, false);
            float f14 = pointFM123962i.x;
            this.f116462c = f14;
            float f15 = pointFM123962i.y;
            this.f116463d = f15;
            this.f116456a = TouchRemoteImageView.m123944j(TouchRemoteImageView.this, f14, f15);
            this.f116461b = new PointF(TouchRemoteImageView.this.f116438p / 2, TouchRemoteImageView.this.f116439q / 2);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            float interpolation = this.f116457a.getInterpolation(Math.min(1.0f, (System.currentTimeMillis() - this.f116455a) / 500.0f));
            float f11 = this.f116454a;
            TouchRemoteImageView.this.m123964u((f11 + ((this.f116460b - f11) * interpolation)) / TouchRemoteImageView.this.f116423a, this.f116462c, this.f116463d, this.f116459a);
            PointF pointF = this.f116456a;
            float f12 = pointF.x;
            PointF pointF2 = this.f116461b;
            float f13 = f12 + ((pointF2.x - f12) * interpolation);
            float f14 = pointF.y;
            float f15 = f14 + ((pointF2.y - f14) * interpolation);
            PointF pointFM123944j = TouchRemoteImageView.m123944j(TouchRemoteImageView.this, this.f116462c, this.f116463d);
            TouchRemoteImageView.this.f116424b.postTranslate(f13 - pointFM123944j.x, f15 - pointFM123944j.y);
            TouchRemoteImageView.this.m123955I();
            TouchRemoteImageView touchRemoteImageView = TouchRemoteImageView.this;
            touchRemoteImageView.setImageMatrix(touchRemoteImageView.f116424b);
            if (TouchRemoteImageView.this.f116412B != null) {
                TouchRemoteImageView.this.f116412B.m123971a();
            }
            if (interpolation >= 1.0f) {
                TouchRemoteImageView.this.setState(State.NONE);
            } else {
                TouchRemoteImageView.m123926D(TouchRemoteImageView.this, this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.photo.TouchRemoteImageView$d */
    public class RunnableC30557d implements Runnable {

        /* renamed from: a */
        int f116464a;

        /* renamed from: a */
        C30555b f116465a;

        /* renamed from: b */
        int f116467b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30557d(int i11, int i12) {
            int imageWidth;
            int i13;
            int imageHeight;
            int i14;
            TouchRemoteImageView.this.setState(State.FLING);
            this.f116465a = new C30555b(TouchRemoteImageView.this, TouchRemoteImageView.this.f116432j);
            TouchRemoteImageView.this.f116424b.getValues(TouchRemoteImageView.this.f116431i);
            int i15 = (int) TouchRemoteImageView.this.f116431i[2];
            int i16 = (int) TouchRemoteImageView.this.f116431i[5];
            if (TouchRemoteImageView.this.getImageWidth() > TouchRemoteImageView.this.f116438p) {
                imageWidth = TouchRemoteImageView.this.f116438p - ((int) TouchRemoteImageView.this.getImageWidth());
                i13 = 0;
            } else {
                imageWidth = i15;
                i13 = imageWidth;
            }
            if (TouchRemoteImageView.this.getImageHeight() > TouchRemoteImageView.this.f116439q) {
                imageHeight = TouchRemoteImageView.this.f116439q - ((int) TouchRemoteImageView.this.getImageHeight());
                i14 = 0;
            } else {
                imageHeight = i16;
                i14 = imageHeight;
            }
            this.f116465a.m123969a(i15, i16, i11, i12, imageWidth, i13, imageHeight, i14);
            this.f116464a = i15;
            this.f116467b = i16;
        }

        /* renamed from: a */
        public void m123970a() {
            if (this.f116465a != null) {
                TouchRemoteImageView.this.setState(State.NONE);
                C30555b c30555b = this.f116465a;
                if (c30555b.f116453c) {
                    c30555b.f116451a.forceFinished(true);
                } else {
                    c30555b.f116452b.forceFinished(true);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zIsFinished;
            boolean zComputeScrollOffset;
            int currX;
            int currY;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TouchRemoteImageView.this.f116412B != null) {
                TouchRemoteImageView.this.f116412B.m123971a();
            }
            C30555b c30555b = this.f116465a;
            if (c30555b.f116453c) {
                zIsFinished = c30555b.f116451a.isFinished();
            } else {
                zIsFinished = c30555b.f116452b.isFinished();
            }
            if (zIsFinished) {
                this.f116465a = null;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C30555b c30555b2 = this.f116465a;
            if (c30555b2.f116453c) {
                zComputeScrollOffset = c30555b2.f116451a.computeScrollOffset();
            } else {
                zComputeScrollOffset = c30555b2.f116452b.computeScrollOffset();
            }
            if (zComputeScrollOffset) {
                C30555b c30555b3 = this.f116465a;
                if (c30555b3.f116453c) {
                    currX = c30555b3.f116451a.getCurrX();
                } else {
                    currX = c30555b3.f116452b.getCurrX();
                }
                C30555b c30555b4 = this.f116465a;
                if (c30555b4.f116453c) {
                    currY = c30555b4.f116451a.getCurrY();
                } else {
                    currY = c30555b4.f116452b.getCurrY();
                }
                int i11 = currX - this.f116464a;
                int i12 = currY - this.f116467b;
                this.f116464a = currX;
                this.f116467b = currY;
                TouchRemoteImageView.this.f116424b.postTranslate(i11, i12);
                TouchRemoteImageView.this.m123957M();
                TouchRemoteImageView touchRemoteImageView = TouchRemoteImageView.this;
                touchRemoteImageView.setImageMatrix(touchRemoteImageView.f116424b);
                TouchRemoteImageView.m123926D(TouchRemoteImageView.this, this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.photo.TouchRemoteImageView$e */
    public class C30558e extends GestureDetector.SimpleOnGestureListener {
        public C30558e() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            return false;
        }

        public /* synthetic */ C30558e(TouchRemoteImageView touchRemoteImageView, C30554a c30554a) {
            this();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            if (TouchRemoteImageView.this.f116448z != null) {
                return TouchRemoteImageView.this.f116448z.onDoubleTapEvent(motionEvent);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            if (TouchRemoteImageView.this.f116433k != null) {
                TouchRemoteImageView.this.f116433k.m123970a();
            }
            TouchRemoteImageView touchRemoteImageView = TouchRemoteImageView.this;
            touchRemoteImageView.f116433k = touchRemoteImageView.new RunnableC30557d((int) f11, (int) f12);
            TouchRemoteImageView touchRemoteImageView2 = TouchRemoteImageView.this;
            TouchRemoteImageView.m123926D(touchRemoteImageView2, touchRemoteImageView2.f116433k);
            return super.onFling(motionEvent, motionEvent2, f11, f12);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            TouchRemoteImageView.this.performLongClick();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return TouchRemoteImageView.this.f116448z != null ? TouchRemoteImageView.this.f116448z.onSingleTapConfirmed(motionEvent) : TouchRemoteImageView.this.performClick();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.photo.TouchRemoteImageView$f */
    public interface InterfaceC30559f {
        /* renamed from: a */
        void m123971a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.photo.TouchRemoteImageView$g */
    public class ViewOnTouchListenerC30560g implements View.OnTouchListener {

        /* renamed from: a */
        public PointF f116469a;

        public ViewOnTouchListenerC30560g() {
            this.f116469a = new PointF();
        }

        public /* synthetic */ ViewOnTouchListenerC30560g(TouchRemoteImageView touchRemoteImageView, C30554a c30554a) {
            this();
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) throws IOException {
            TouchRemoteImageView.this.f116446x.onTouchEvent(motionEvent);
            TouchRemoteImageView.this.f116447y.onTouchEvent(motionEvent);
            PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
            State state = TouchRemoteImageView.this.f116426d;
            State state2 = State.NONE;
            if (state == state2 || TouchRemoteImageView.this.f116426d == State.DRAG || TouchRemoteImageView.this.f116426d == State.FLING) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    TouchRemoteImageView.this.f116418H = SystemClock.uptimeMillis();
                    TouchRemoteImageView.this.f116419I = motionEvent.getX();
                    TouchRemoteImageView.this.f116420J = motionEvent.getY();
                    this.f116469a.set(pointF);
                    if (TouchRemoteImageView.this.f116433k != null) {
                        TouchRemoteImageView.this.f116433k.m123970a();
                    }
                    TouchRemoteImageView.this.setState(State.DRAG);
                } else if (action == 1) {
                    TouchRemoteImageView.this.setState(state2);
                    if (SystemClock.uptimeMillis() - TouchRemoteImageView.this.f116418H < 400 && Math.abs(motionEvent.getX() - TouchRemoteImageView.this.f116419I) < 12.0f && Math.abs(motionEvent.getY() - TouchRemoteImageView.this.f116420J) < 12.0f) {
                        TouchRemoteImageView touchRemoteImageView = TouchRemoteImageView.this;
                        TouchRemoteImageView.m123924B(touchRemoteImageView, touchRemoteImageView.f116419I, TouchRemoteImageView.this.f116420J);
                    }
                } else if (action != 2) {
                    if (action == 6) {
                        TouchRemoteImageView.this.setState(state2);
                    }
                } else if (TouchRemoteImageView.this.f116426d == State.DRAG) {
                    float f11 = pointF.x;
                    PointF pointF2 = this.f116469a;
                    float f12 = f11 - pointF2.x;
                    float f13 = pointF.y - pointF2.y;
                    TouchRemoteImageView touchRemoteImageView2 = TouchRemoteImageView.this;
                    float f14 = touchRemoteImageView2.f116438p;
                    float imageWidth = TouchRemoteImageView.this.getImageWidth();
                    touchRemoteImageView2.getClass();
                    if (imageWidth <= f14) {
                        f12 = 0.0f;
                    }
                    TouchRemoteImageView touchRemoteImageView3 = TouchRemoteImageView.this;
                    float f15 = touchRemoteImageView3.f116439q;
                    float imageHeight = TouchRemoteImageView.this.getImageHeight();
                    touchRemoteImageView3.getClass();
                    if (imageHeight <= f15) {
                        f13 = 0.0f;
                    }
                    TouchRemoteImageView.this.f116424b.postTranslate(f12, f13);
                    TouchRemoteImageView.this.m123957M();
                    this.f116469a.set(pointF.x, pointF.y);
                }
            }
            TouchRemoteImageView touchRemoteImageView4 = TouchRemoteImageView.this;
            touchRemoteImageView4.setImageMatrix(touchRemoteImageView4.f116424b);
            if (TouchRemoteImageView.this.f116411A != null) {
                TouchRemoteImageView.this.f116411A.onTouch(view, motionEvent);
            }
            if (TouchRemoteImageView.this.f116412B != null) {
                TouchRemoteImageView.this.f116412B.m123971a();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.photo.TouchRemoteImageView$h */
    public class C30561h extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public C30561h() {
        }

        public /* synthetic */ C30561h(TouchRemoteImageView touchRemoteImageView, C30554a c30554a) {
            this();
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            TouchRemoteImageView.this.m123964u(scaleGestureDetector.getScaleFactor(), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY(), true);
            if (TouchRemoteImageView.this.f116412B == null) {
                return true;
            }
            TouchRemoteImageView.this.f116412B.m123971a();
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            TouchRemoteImageView.this.setState(State.DRAG);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            super.onScaleEnd(scaleGestureDetector);
            TouchRemoteImageView.this.setState(State.NONE);
            float f11 = TouchRemoteImageView.this.f116423a;
            boolean z11 = true;
            if (TouchRemoteImageView.this.f116423a > TouchRemoteImageView.this.f116428f) {
                f11 = TouchRemoteImageView.this.f116428f;
            } else if (TouchRemoteImageView.this.f116423a < TouchRemoteImageView.this.f116427e) {
                f11 = TouchRemoteImageView.this.f116427e;
            } else {
                z11 = false;
            }
            float f12 = f11;
            if (z11) {
                TouchRemoteImageView.m123926D(TouchRemoteImageView.this, TouchRemoteImageView.this.new RunnableC30556c(f12, r4.f116438p / 2, TouchRemoteImageView.this.f116439q / 2, true));
            }
        }
    }

    public TouchRemoteImageView(Context context) {
        super(context);
        this.f116448z = null;
        this.f116411A = null;
        this.f116412B = null;
        this.f116414D = ImageUtils.SCALE_IMAGE_HEIGHT;
        this.f116415E = 540;
        this.f116416F = 1920;
        this.f116417G = 1080;
        this.f116418H = 0L;
        m123968y(context);
    }

    /* renamed from: a */
    public final float m123961a(float f11, float f12, float f13) {
        float f14;
        float f15 = f12 - f13;
        if (f13 <= f12) {
            f14 = f15;
            f15 = 0.0f;
        } else {
            f14 = 0.0f;
        }
        if (f11 < f15) {
            return (-f11) + f15;
        }
        if (f11 > f14) {
            return (-f11) + f14;
        }
        return 0.0f;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        this.f116436n = true;
        this.f116435m = true;
        C30562i c30562i = this.f116437o;
        if (c30562i != null) {
            m123965v(c30562i.f116472a, c30562i.f116473b, c30562i.f116474c, c30562i.f116475d);
            this.f116437o = null;
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f116435m = false;
        super.setImageBitmap(bitmap);
        m123959Q();
        m123963t();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f116435m = false;
        super.setImageDrawable(drawable);
        m123959Q();
        m123963t();
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i11) {
        this.f116435m = false;
        super.setImageResource(i11);
        m123959Q();
        m123963t();
    }

    public void setZoom(TouchRemoteImageView touchRemoteImageView) {
        PointF scrollPosition = touchRemoteImageView.getScrollPosition();
        m123965v(touchRemoteImageView.getCurrentZoom(), scrollPosition.x, scrollPosition.y, touchRemoteImageView.getScaleType());
    }

    /* renamed from: w */
    public final void m123966w(int i11, float f11, float f12, float f13, int i12, int i13, int i14) {
        float f14 = i13;
        if (f13 < f14) {
            float[] fArr = this.f116431i;
            fArr[i11] = (f14 - (i14 * fArr[0])) * 0.5f;
        } else if (f11 > 0.0f) {
            this.f116431i[i11] = -((f13 - f14) * 0.5f);
        } else {
            this.f116431i[i11] = -((((Math.abs(f11) + (i12 * 0.5f)) / f12) * f13) - (f14 * 0.5f));
        }
    }

    /* renamed from: y */
    public final void m123968y(Context context) {
        super.setClickable(true);
        this.f116432j = context;
        C30554a c30554a = null;
        this.f116446x = new ScaleGestureDetector(context, new C30561h(this, c30554a));
        this.f116447y = new GestureDetector(context, new C30558e(this, c30554a));
        this.f116424b = new Matrix();
        this.f116425c = new Matrix();
        this.f116431i = new float[9];
        this.f116423a = 1.0f;
        if (this.f116434l == null) {
            this.f116434l = ImageView.ScaleType.FIT_CENTER;
        }
        this.f116427e = 1.0f;
        this.f116428f = 3.0f;
        this.f116429g = 0.75f;
        this.f116430h = 3.75f;
        setImageMatrix(this.f116424b);
        setScaleType(ImageView.ScaleType.MATRIX);
        setState(State.NONE);
        this.f116436n = false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.photo.TouchRemoteImageView$a */
    public static /* synthetic */ class C30554a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f116450a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f116450a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f116450a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f116450a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f116450a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f116450a[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.photo.TouchRemoteImageView$i */
    public class C30562i {

        /* renamed from: a */
        public float f116472a;

        /* renamed from: b */
        public float f116473b;

        /* renamed from: c */
        public float f116474c;

        /* renamed from: d */
        public ImageView.ScaleType f116475d;

        public C30562i(TouchRemoteImageView touchRemoteImageView, float f11, float f12, float f13, ImageView.ScaleType scaleType) {
            this.f116472a = f11;
            this.f116473b = f12;
            this.f116474c = f13;
            this.f116475d = scaleType;
        }
    }

    public TouchRemoteImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f116448z = null;
        this.f116411A = null;
        this.f116412B = null;
        this.f116414D = ImageUtils.SCALE_IMAGE_HEIGHT;
        this.f116415E = 540;
        this.f116416F = 1920;
        this.f116417G = 1080;
        this.f116418H = 0L;
        m123968y(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageHeight() {
        return this.f116443u * this.f116423a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageWidth() {
        return this.f116442t * this.f116423a;
    }

    /* renamed from: j */
    public static PointF m123944j(TouchRemoteImageView touchRemoteImageView, float f11, float f12) {
        touchRemoteImageView.f116424b.getValues(touchRemoteImageView.f116431i);
        return new PointF(touchRemoteImageView.f116431i[2] + (touchRemoteImageView.getImageWidth() * (f11 / touchRemoteImageView.getDrawable().getIntrinsicWidth())), touchRemoteImageView.f116431i[5] + (touchRemoteImageView.getImageHeight() * (f12 / touchRemoteImageView.getDrawable().getIntrinsicHeight())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(State state) {
        this.f116426d = state;
    }

    /* renamed from: J */
    public void m123956J(int i11, int i12) {
        this.f116416F = i11;
        this.f116417G = i12;
    }

    /* renamed from: M */
    public final void m123957M() {
        this.f116424b.getValues(this.f116431i);
        float[] fArr = this.f116431i;
        float f11 = fArr[2];
        float f12 = fArr[5];
        float fM123961a = m123961a(f11, this.f116438p, getImageWidth());
        float fM123961a2 = m123961a(f12, this.f116439q, getImageHeight());
        if (fM123961a == 0.0f && fM123961a2 == 0.0f) {
            return;
        }
        this.f116424b.postTranslate(fM123961a, fM123961a2);
    }

    /* renamed from: O */
    public void m123958O() {
        this.f116423a = 1.0f;
        m123963t();
    }

    /* renamed from: Q */
    public final void m123959Q() {
        Matrix matrix = this.f116424b;
        if (matrix == null || this.f116439q == 0 || this.f116438p == 0) {
            return;
        }
        matrix.getValues(this.f116431i);
        this.f116425c.setValues(this.f116431i);
        this.f116445w = this.f116443u;
        this.f116444v = this.f116442t;
        this.f116441s = this.f116439q;
        this.f116440r = this.f116438p;
    }

    /* renamed from: S */
    public void m123960S() {
        if (this.f116413C == null) {
            this.f116413C = new ViewOnTouchListenerC30560g(this, null);
        }
        setOnTouchListener(this.f116413C);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i11) {
        this.f116424b.getValues(this.f116431i);
        float f11 = this.f116431i[2];
        if (getImageWidth() < this.f116438p) {
            return false;
        }
        if (f11 < -1.0f || i11 >= 0) {
            return (Math.abs(f11) + ((float) this.f116438p)) + 1.0f < getImageWidth() || i11 <= 0;
        }
        return false;
    }

    public float getCurrentZoom() {
        return this.f116423a;
    }

    @Override // android.view.View
    public Matrix getMatrix() {
        return this.f116424b;
    }

    public float getMaxZoom() {
        return this.f116428f;
    }

    public float getMinZoom() {
        return this.f116427e;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f116434l;
    }

    public int getScreenOrientation() {
        return this.f116438p - this.f116439q;
    }

    public RectF getZoomedRect() {
        if (this.f116434l == ImageView.ScaleType.FIT_XY) {
            throw new UnsupportedOperationException("getZoomedRect() not supported with FIT_XY");
        }
        PointF pointFM123962i = m123962i(0.0f, 0.0f, true);
        PointF pointFM123962i2 = m123962i(this.f116438p, this.f116439q, true);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        return new RectF(pointFM123962i.x / intrinsicWidth, pointFM123962i.y / intrinsicHeight, pointFM123962i2.x / intrinsicWidth, pointFM123962i2.y / intrinsicHeight);
    }

    /* renamed from: i */
    public final PointF m123962i(float f11, float f12, boolean z11) {
        this.f116424b.getValues(this.f116431i);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float[] fArr = this.f116431i;
        float f13 = fArr[2];
        float f14 = fArr[5];
        float imageWidth = ((f11 - f13) * intrinsicWidth) / getImageWidth();
        float imageHeight = ((f12 - f14) * intrinsicHeight) / getImageHeight();
        if (z11) {
            imageWidth = Math.min(Math.max(imageWidth, 0.0f), intrinsicWidth);
            imageHeight = Math.min(Math.max(imageHeight, 0.0f), intrinsicHeight);
        }
        return new PointF(imageWidth, imageHeight);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f116423a = bundle.getFloat("saveScale");
        float[] floatArray = bundle.getFloatArray("matrix");
        this.f116431i = floatArray;
        this.f116425c.setValues(floatArray);
        this.f116445w = bundle.getFloat("matchViewHeight");
        this.f116444v = bundle.getFloat("matchViewWidth");
        this.f116441s = bundle.getInt("viewHeight");
        this.f116440r = bundle.getInt("viewWidth");
        this.f116435m = bundle.getBoolean("imageRendered");
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putFloat("saveScale", this.f116423a);
        bundle.putFloat("matchViewHeight", this.f116443u);
        bundle.putFloat("matchViewWidth", this.f116442t);
        bundle.putInt("viewWidth", this.f116438p);
        bundle.putInt("viewHeight", this.f116439q);
        this.f116424b.getValues(this.f116431i);
        bundle.putFloatArray("matrix", this.f116431i);
        bundle.putBoolean("imageRendered", this.f116435m);
        return bundle;
    }

    public void setEnableSuperMax(boolean z11) {
        this.f116422L = z11;
    }

    public void setEnableSuperMin(boolean z11) {
        this.f116421K = z11;
    }

    public void setMaxZoom(float f11) {
        this.f116428f = f11;
        this.f116430h = f11 * 1.25f;
    }

    public void setMinZoom(float f11) {
        this.f116427e = f11;
        this.f116429g = f11 * 0.75f;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f116448z = onDoubleTapListener;
    }

    public void setOnTouchImageViewListener(InterfaceC30559f interfaceC30559f) {
        this.f116412B = interfaceC30559f;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.FIT_START || scaleType == ImageView.ScaleType.FIT_END) {
            throw new UnsupportedOperationException("TouchImageView does not support FIT_START or FIT_END");
        }
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.MATRIX;
        if (scaleType == scaleType2) {
            super.setScaleType(scaleType2);
            return;
        }
        this.f116434l = scaleType;
        if (this.f116436n) {
            setZoom(this);
        }
    }

    public void setZoom(float f11) {
        m123965v(f11, 0.5f, 0.5f, this.f116434l);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m123964u(double d11, float f11, float f12, boolean z11) {
        float f13;
        float f14;
        float f15;
        if (z11) {
            f13 = this.f116421K ? this.f116429g : this.f116427e;
            if (this.f116422L) {
                f14 = this.f116430h;
            }
            float f16 = this.f116423a;
            f15 = (float) (f16 * d11);
            this.f116423a = f15;
            if (f15 <= f14) {
                this.f116423a = f14;
                d11 = f14 / f16;
            } else if (f15 < f13) {
                this.f116423a = f13;
                d11 = f13 / f16;
            }
            float f17 = (float) d11;
            this.f116424b.postScale(f17, f17, f11, f12);
            m123955I();
        }
        f13 = this.f116427e;
        f14 = this.f116428f;
        float f162 = this.f116423a;
        f15 = (float) (f162 * d11);
        this.f116423a = f15;
        if (f15 <= f14) {
        }
        float f172 = (float) d11;
        this.f116424b.postScale(f172, f172, f11, f12);
        m123955I();
    }

    /* renamed from: v */
    public void m123965v(float f11, float f12, float f13, ImageView.ScaleType scaleType) {
        if (!this.f116436n) {
            this.f116437o = new C30562i(this, f11, f12, f13, scaleType);
            return;
        }
        if (scaleType != this.f116434l) {
            setScaleType(scaleType);
        }
        m123958O();
        m123964u(f11, this.f116438p / 2, this.f116439q / 2, true);
        this.f116424b.getValues(this.f116431i);
        this.f116431i[2] = -((f12 * getImageWidth()) - (this.f116438p * 0.5f));
        this.f116431i[5] = -((getImageHeight() * f13) - (this.f116439q * 0.5f));
        this.f116424b.setValues(this.f116431i);
        m123957M();
        setImageMatrix(this.f116424b);
    }

    /* renamed from: x */
    public void m123967x(int i11, int i12) {
        this.f116414D = i11;
        this.f116415E = i12;
    }

    public TouchRemoteImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f116448z = null;
        this.f116411A = null;
        this.f116412B = null;
        this.f116414D = ImageUtils.SCALE_IMAGE_HEIGHT;
        this.f116415E = 540;
        this.f116416F = 1920;
        this.f116417G = 1080;
        this.f116418H = 0L;
        m123968y(context);
    }

    /* renamed from: B */
    public static void m123924B(TouchRemoteImageView touchRemoteImageView, float f11, float f12) throws IOException {
        touchRemoteImageView.getClass();
        Matrix matrix = new Matrix();
        if (!touchRemoteImageView.f116424b.invert(matrix)) {
            C30685a.m124438h("procClickEvent", "获取matrix失败！！！放弃点击");
            return;
        }
        float[] fArr = {f11, f12};
        matrix.mapPoints(fArr);
        ApplicationC0064a.m247b().f216a.m123750H(C40428h.f147602n, 7, (int) ((touchRemoteImageView.f116416F * fArr[0]) / touchRemoteImageView.f116414D), (int) ((touchRemoteImageView.f116417G * fArr[1]) / touchRemoteImageView.f116415E));
    }

    /* renamed from: D */
    public static void m123926D(TouchRemoteImageView touchRemoteImageView, Runnable runnable) {
        touchRemoteImageView.getClass();
        touchRemoteImageView.postOnAnimation(runnable);
    }

    /* renamed from: I */
    public final void m123955I() {
        m123957M();
        this.f116424b.getValues(this.f116431i);
        float imageWidth = getImageWidth();
        float f11 = this.f116438p;
        if (imageWidth < f11) {
            this.f116431i[2] = (f11 - getImageWidth()) / 2.0f;
        }
        float imageHeight = getImageHeight();
        float f12 = this.f116439q;
        if (imageHeight < f12) {
            this.f116431i[5] = (f12 - getImageHeight()) / 2.0f;
        }
        this.f116424b.setValues(this.f116431i);
    }

    public PointF getScrollPosition() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        PointF pointFM123962i = m123962i(this.f116438p / 2, this.f116439q / 2, true);
        pointFM123962i.x /= intrinsicWidth;
        pointFM123962i.y /= intrinsicHeight;
        return pointFM123962i;
    }

    public PointF getScrollPositionCrossed() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.f116424b.getValues(this.f116431i);
        float intrinsicWidth2 = getDrawable().getIntrinsicWidth();
        float intrinsicHeight2 = getDrawable().getIntrinsicHeight();
        float[] fArr = this.f116431i;
        PointF pointF = new PointF(Math.min(Math.max((((this.f116439q / 2) - fArr[5]) * intrinsicWidth2) / getImageHeight(), 0.0f), intrinsicWidth2), Math.min(Math.max((((this.f116438p / 2) - fArr[2]) * intrinsicHeight2) / getImageWidth(), 0.0f), intrinsicHeight2));
        pointF.x /= intrinsicWidth;
        pointF.y /= intrinsicHeight;
        return pointF;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m123959Q();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i11, int i12) {
        Drawable drawable = getDrawable();
        if (drawable != null && drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int size = View.MeasureSpec.getSize(i11);
            int mode = View.MeasureSpec.getMode(i11);
            int size2 = View.MeasureSpec.getSize(i12);
            int mode2 = View.MeasureSpec.getMode(i12);
            if (mode != Integer.MIN_VALUE) {
                if (mode != 0) {
                    intrinsicWidth = size;
                }
            } else {
                intrinsicWidth = Math.min(intrinsicWidth, size);
            }
            this.f116438p = intrinsicWidth;
            if (mode2 != Integer.MIN_VALUE) {
                if (mode2 != 0) {
                    intrinsicHeight = size2;
                }
            } else {
                intrinsicHeight = Math.min(intrinsicHeight, size2);
            }
            this.f116439q = intrinsicHeight;
            setMeasuredDimension(this.f116438p, intrinsicHeight);
            m123963t();
            return;
        }
        setMeasuredDimension(0, 0);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        m123959Q();
        m123963t();
    }

    public void setRemoteTouchListener(View.OnTouchListener onTouchListener) {
        setOnTouchListener(onTouchListener);
    }

    /* renamed from: t */
    public final void m123963t() {
        TouchRemoteImageView touchRemoteImageView;
        Drawable drawable = getDrawable();
        if (drawable != null && drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0 && this.f116424b != null && this.f116425c != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            float f11 = intrinsicWidth;
            float fMax = this.f116438p / f11;
            float f12 = intrinsicHeight;
            float f13 = this.f116439q / f12;
            int i11 = C30554a.f116450a[this.f116434l.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 != 5) {
                                throw new UnsupportedOperationException("TouchImageView does not support FIT_START or FIT_END");
                            }
                        }
                    } else {
                        fMax = Math.min(1.0f, Math.min(fMax, f13));
                        f13 = fMax;
                    }
                    fMax = Math.min(fMax, f13);
                } else {
                    fMax = Math.max(fMax, f13);
                }
                f13 = fMax;
            } else {
                fMax = 1.0f;
                f13 = 1.0f;
            }
            float f14 = this.f116438p;
            float f15 = f14 - (fMax * f11);
            float f16 = this.f116439q;
            float f17 = f16 - (f13 * f12);
            this.f116442t = f14 - f15;
            this.f116443u = f16 - f17;
            if (this.f116423a == 1.0f && !this.f116435m) {
                this.f116424b.setScale(fMax, f13);
                this.f116424b.postTranslate(f15 / 2.0f, f17 / 2.0f);
                this.f116423a = 1.0f;
                touchRemoteImageView = this;
            } else {
                if (this.f116444v == 0.0f || this.f116445w == 0.0f) {
                    m123959Q();
                }
                this.f116425c.getValues(this.f116431i);
                float[] fArr = this.f116431i;
                float f18 = this.f116442t / f11;
                float f19 = this.f116423a;
                fArr[0] = f18 * f19;
                fArr[4] = (this.f116443u / f12) * f19;
                float f21 = fArr[2];
                float f22 = fArr[5];
                m123966w(2, f21, this.f116444v * f19, getImageWidth(), this.f116440r, this.f116438p, intrinsicWidth);
                m123966w(5, f22, this.f116423a * this.f116445w, getImageHeight(), this.f116441s, this.f116439q, intrinsicHeight);
                touchRemoteImageView = this;
                touchRemoteImageView.f116424b.setValues(touchRemoteImageView.f116431i);
            }
            m123957M();
            setImageMatrix(touchRemoteImageView.f116424b);
        }
    }
}
