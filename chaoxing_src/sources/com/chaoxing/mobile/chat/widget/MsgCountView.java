package com.chaoxing.mobile.chat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MsgCountView extends View {

    /* renamed from: A */
    public ConversationInfo f34205A;

    /* renamed from: B */
    public float f34206B;

    /* renamed from: C */
    public float f34207C;

    /* renamed from: D */
    public InterfaceC10166d f34208D;

    /* renamed from: a */
    public Context f34209a;

    /* renamed from: b */
    public Paint f34210b;

    /* renamed from: c */
    public TextPaint f34211c;

    /* renamed from: d */
    public Paint.FontMetrics f34212d;

    /* renamed from: e */
    public float f34213e;

    /* renamed from: f */
    public Path f34214f;

    /* renamed from: g */
    public int f34215g;

    /* renamed from: h */
    public boolean f34216h;

    /* renamed from: i */
    public boolean f34217i;

    /* renamed from: j */
    public PointF f34218j;

    /* renamed from: k */
    public float f34219k;

    /* renamed from: l */
    public PointF f34220l;

    /* renamed from: m */
    public float f34221m;

    /* renamed from: n */
    public PointF[] f34222n;

    /* renamed from: o */
    public PointF[] f34223o;

    /* renamed from: p */
    public PointF f34224p;

    /* renamed from: q */
    public float f34225q;

    /* renamed from: r */
    public float f34226r;

    /* renamed from: s */
    public String f34227s;

    /* renamed from: t */
    public int f34228t;

    /* renamed from: u */
    public Bitmap[] f34229u;

    /* renamed from: v */
    public int f34230v;

    /* renamed from: w */
    public int f34231w;

    /* renamed from: x */
    public int f34232x;

    /* renamed from: y */
    public int f34233y;

    /* renamed from: z */
    public int f34234z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.MsgCountView$a */
    public class C10163a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ PointF f34235a;

        public C10163a(final PointF val$oldPoint) {
            this.f34235a = val$oldPoint;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            float animatedFraction = animation.getAnimatedFraction();
            MsgCountView msgCountView = MsgCountView.this;
            PointF pointFM38818h = msgCountView.m38818h(this.f34235a, msgCountView.f34218j, animatedFraction);
            MsgCountView.this.f34220l.set(pointFM38818h.x, pointFM38818h.y);
            MsgCountView.this.invalidate();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.MsgCountView$b */
    public class C10164b extends AnimatorListenerAdapter {
        public C10164b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            super.onAnimationEnd(animation);
            if (MsgCountView.this.f34208D != null) {
                MsgCountView.this.f34208D.reset();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.MsgCountView$c */
    public class C10165c implements TimeInterpolator {

        /* renamed from: a */
        public int f34238a;

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float input) {
            double d11 = 1.0f - input;
            return (float) (1.0d - ((Math.cos(((input * 3.141592653589793d) * 2.0d) * this.f34238a) * d11) * d11));
        }

        public C10165c(int cycleTimes) {
            this.f34238a = cycleTimes;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.MsgCountView$d */
    public interface InterfaceC10166d {
        /* renamed from: a */
        void mo35764a(ConversationInfo conversationInfo);

        void reset();
    }

    public MsgCountView(Context context) {
        this(context, null);
    }

    public MsgCountView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: e */
    public final float m38815e(PointF pointF1, PointF pointF2) {
        return (float) Math.sqrt(Math.pow(pointF1.x - pointF2.x, 2.0d) + Math.pow(pointF1.y - pointF2.y, 2.0d));
    }

    /* renamed from: f */
    public final PointF[] m38816f(PointF center, float radius, float sina, float cosa) {
        float f11 = sina * radius;
        float f12 = radius * cosa;
        return new PointF[]{new PointF(center.x - f11, center.y + f12), new PointF(center.x + f11, center.y - f12)};
    }

    /* renamed from: g */
    public final PointF m38817g(PointF stickCenter, PointF dragCenter) {
        return new PointF((stickCenter.x + dragCenter.x) / 2.0f, (stickCenter.y + dragCenter.y) / 2.0f);
    }

    /* renamed from: h */
    public final PointF m38818h(PointF oldPoint, PointF stickCenter, float percent) {
        float f11 = oldPoint.x;
        float f12 = f11 + ((stickCenter.x - f11) * percent);
        float f13 = oldPoint.y;
        return new PointF(f12, f13 + ((stickCenter.y - f13) * percent));
    }

    /* renamed from: i */
    public final void m38819i() {
        Paint paint = new Paint(1);
        this.f34210b = paint;
        paint.setColor(SupportMenu.CATEGORY_MASK);
        TextPaint textPaint = new TextPaint(1);
        this.f34211c = textPaint;
        textPaint.setColor(-1);
        this.f34211c.setTextAlign(Paint.Align.CENTER);
        this.f34214f = new Path();
        this.f34219k = C6514d.m23592a(this.f34209a, 9.0f);
        this.f34221m = C6514d.m23592a(this.f34209a, 9.0f);
        this.f34225q = C6514d.m23592a(this.f34209a, 3.0f);
        this.f34226r = C6514d.m23592a(this.f34209a, 50.0f);
        int iM23595d = (int) C6514d.m23595d(this.f34209a, 10.0f);
        this.f34228t = iM23595d;
        this.f34211c.setTextSize(iM23595d);
        Paint.FontMetrics fontMetrics = this.f34211c.getFontMetrics();
        this.f34212d = fontMetrics;
        float f11 = fontMetrics.ascent;
        this.f34213e = (-f11) - (((-f11) + fontMetrics.descent) / 2.0f);
    }

    /* renamed from: j */
    public final void m38820j() {
        Bitmap[] bitmapArr = new Bitmap[this.f34232x];
        this.f34229u = bitmapArr;
        bitmapArr[0] = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.explosion_one);
        this.f34229u[1] = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.explosion_two);
        this.f34229u[2] = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.explosion_three);
        this.f34229u[3] = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.explosion_four);
        this.f34229u[4] = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.explosion_five);
        this.f34230v = this.f34229u[0].getWidth();
        this.f34231w = this.f34229u[0].getHeight();
    }

    /* renamed from: k */
    public void m38821k(float x11, float y11, String msgCountText, ConversationInfo conversationInfo, float width, float height) {
        this.f34218j.set(x11, y11);
        this.f34227s = msgCountText;
        this.f34205A = conversationInfo;
        this.f34206B = width;
        this.f34207C = height;
    }

    /* renamed from: l */
    public final void m38822l() {
        Bitmap[] bitmapArr = this.f34229u;
        if (bitmapArr == null || bitmapArr.length <= 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            Bitmap[] bitmapArr2 = this.f34229u;
            if (i11 >= bitmapArr2.length) {
                return;
            }
            Bitmap bitmap = bitmapArr2[i11];
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f34229u[i11].recycle();
                this.f34229u[i11] = null;
            }
            i11++;
        }
    }

    public void setOnCountViewChangeListener(InterfaceC10166d onCountViewChangeListener) {
        this.f34208D = onCountViewChangeListener;
    }

    public MsgCountView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f34216h = false;
        this.f34217i = false;
        this.f34218j = new PointF();
        this.f34220l = new PointF();
        this.f34222n = new PointF[2];
        this.f34223o = new PointF[2];
        this.f34224p = new PointF();
        this.f34232x = 5;
        this.f34234z = 80;
        this.f34209a = context;
        m38819i();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(0.0f, -this.f34215g);
        if (!this.f34217i) {
            if (!this.f34216h) {
                float fMin = Math.min(m38815e(this.f34220l, this.f34218j), this.f34226r);
                float f11 = fMin / this.f34226r;
                float f12 = this.f34219k;
                float f13 = f12 + ((this.f34225q - f12) * f11);
                PointF pointF = this.f34218j;
                float f14 = pointF.x;
                PointF pointF2 = this.f34220l;
                float f15 = f14 - pointF2.x;
                float f16 = (pointF.y - pointF2.y) / fMin;
                float f17 = f15 / fMin;
                this.f34222n = m38816f(pointF, f13, f16, f17);
                this.f34223o = m38816f(this.f34220l, this.f34221m, f16, f17);
                this.f34224p = m38817g(this.f34218j, this.f34220l);
                Path path = this.f34214f;
                PointF pointF3 = this.f34222n[0];
                path.moveTo(pointF3.x, pointF3.y);
                Path path2 = this.f34214f;
                PointF pointF4 = this.f34224p;
                float f18 = pointF4.x;
                float f19 = pointF4.y;
                PointF pointF5 = this.f34223o[0];
                path2.quadTo(f18, f19, pointF5.x, pointF5.y);
                Path path3 = this.f34214f;
                PointF pointF6 = this.f34223o[1];
                path3.lineTo(pointF6.x, pointF6.y);
                Path path4 = this.f34214f;
                PointF pointF7 = this.f34224p;
                float f21 = pointF7.x;
                float f22 = pointF7.y;
                PointF pointF8 = this.f34222n[1];
                path4.quadTo(f21, f22, pointF8.x, pointF8.y);
                canvas.drawPath(this.f34214f, this.f34210b);
                this.f34214f.reset();
                PointF pointF9 = this.f34218j;
                canvas.drawCircle(pointF9.x, pointF9.y, f13, this.f34210b);
            }
            float f23 = this.f34206B;
            float f24 = this.f34207C;
            if (f23 > f24) {
                float f25 = (f23 - f24) / 2.0f;
                PointF pointF10 = this.f34220l;
                canvas.drawCircle(pointF10.x - f25, pointF10.y, this.f34221m, this.f34210b);
                PointF pointF11 = this.f34220l;
                canvas.drawCircle(pointF11.x + f25, pointF11.y, this.f34221m, this.f34210b);
                PointF pointF12 = this.f34220l;
                float f26 = pointF12.x;
                float f27 = pointF12.y;
                float f28 = this.f34221m;
                canvas2 = canvas;
                canvas2.drawRect(f26 - f25, f27 - f28, f26 + f25, f27 + f28, this.f34210b);
            } else {
                canvas2 = canvas;
                PointF pointF13 = this.f34220l;
                canvas2.drawCircle(pointF13.x, pointF13.y, this.f34221m, this.f34210b);
            }
            String str = this.f34227s;
            PointF pointF14 = this.f34220l;
            canvas2.drawText(str, pointF14.x, pointF14.y + this.f34213e, this.f34211c);
        } else {
            canvas2 = canvas;
            int i11 = this.f34233y;
            if (i11 < this.f34232x) {
                Bitmap bitmap = this.f34229u[i11];
                PointF pointF15 = this.f34220l;
                canvas2.drawBitmap(bitmap, pointF15.x - (this.f34230v / 2), pointF15.y - (this.f34231w / 2), (Paint) null);
                int i12 = this.f34233y + 1;
                this.f34233y = i12;
                if (i12 == 1) {
                    postInvalidate();
                } else {
                    postInvalidateDelayed(this.f34234z);
                }
            } else {
                this.f34233y = 0;
                m38822l();
                InterfaceC10166d interfaceC10166d = this.f34208D;
                if (interfaceC10166d != null) {
                    interfaceC10166d.mo35764a(this.f34205A);
                }
            }
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        this.f34215g = C6515e.m23599d(this.f34209a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                    }
                } else {
                    this.f34220l.set(event.getRawX(), event.getRawY());
                    if (m38815e(this.f34220l, this.f34218j) > this.f34226r) {
                        this.f34216h = true;
                    }
                    invalidate();
                }
            } else {
                if (this.f34216h) {
                    if (m38815e(this.f34220l, this.f34218j) > this.f34226r) {
                        this.f34217i = true;
                        m38820j();
                    } else {
                        PointF pointF = this.f34220l;
                        PointF pointF2 = this.f34218j;
                        pointF.set(pointF2.x, pointF2.y);
                        InterfaceC10166d interfaceC10166d = this.f34208D;
                        if (interfaceC10166d != null) {
                            interfaceC10166d.reset();
                        }
                    }
                } else {
                    PointF pointF3 = this.f34220l;
                    PointF pointF4 = new PointF(pointF3.x, pointF3.y);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f34226r, 0.0f);
                    valueAnimatorOfFloat.addUpdateListener(new C10163a(pointF4));
                    valueAnimatorOfFloat.setInterpolator(new C10165c(2));
                    valueAnimatorOfFloat.setDuration(200L);
                    valueAnimatorOfFloat.start();
                    valueAnimatorOfFloat.addListener(new C10164b());
                }
                invalidate();
            }
        } else {
            this.f34220l.set(event.getRawX(), event.getRawY());
            this.f34216h = false;
            this.f34217i = false;
            invalidate();
        }
        return true;
    }
}
