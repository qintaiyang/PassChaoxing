package com.tencent.connect.avatar;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.connect.avatar.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30337c extends ImageView {

    /* renamed from: a */
    final String f115499a;

    /* renamed from: b */
    public boolean f115500b;

    /* renamed from: c */
    private Matrix f115501c;

    /* renamed from: d */
    private Matrix f115502d;

    /* renamed from: e */
    private int f115503e;

    /* renamed from: f */
    private float f115504f;

    /* renamed from: g */
    private float f115505g;

    /* renamed from: h */
    private Bitmap f115506h;

    /* renamed from: i */
    private boolean f115507i;

    /* renamed from: j */
    private float f115508j;

    /* renamed from: k */
    private float f115509k;

    /* renamed from: l */
    private PointF f115510l;

    /* renamed from: m */
    private PointF f115511m;

    /* renamed from: n */
    private float f115512n;

    /* renamed from: o */
    private float f115513o;

    /* renamed from: p */
    private Rect f115514p;

    /* renamed from: a */
    private void m122911a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m122915b() {
        Animation translateAnimation;
        if (this.f115506h == null) {
            return;
        }
        float fWidth = this.f115514p.width();
        float fHeight = this.f115514p.height();
        float[] fArr = new float[9];
        this.f115501c.getValues(fArr);
        float f11 = fArr[2];
        float f12 = fArr[5];
        boolean z11 = false;
        float f13 = fArr[0];
        float f14 = this.f115504f;
        if (f13 > f14) {
            float f15 = f14 / f13;
            this.f115513o = f15;
            Matrix matrix = this.f115501c;
            PointF pointF = this.f115511m;
            matrix.postScale(f15, f15, pointF.x, pointF.y);
            setImageMatrix(this.f115501c);
            float f16 = this.f115513o;
            float f17 = 1.0f / f16;
            float f18 = 1.0f / f16;
            PointF pointF2 = this.f115511m;
            translateAnimation = new ScaleAnimation(f17, 1.0f, f18, 1.0f, pointF2.x, pointF2.y);
        } else {
            float f19 = this.f115505g;
            if (f13 < f19) {
                float f21 = f19 / f13;
                this.f115513o = f21;
                Matrix matrix2 = this.f115501c;
                PointF pointF3 = this.f115511m;
                matrix2.postScale(f21, f21, pointF3.x, pointF3.y);
                float f22 = this.f115513o;
                PointF pointF4 = this.f115511m;
                translateAnimation = new ScaleAnimation(1.0f, f22, 1.0f, f22, pointF4.x, pointF4.y);
            } else {
                float width = this.f115506h.getWidth() * f13;
                float height = this.f115506h.getHeight() * f13;
                Rect rect = this.f115514p;
                int i11 = rect.left;
                float f23 = i11 - f11;
                int i12 = rect.top;
                float f24 = i12 - f12;
                if (f23 < 0.0f) {
                    f11 = i11;
                    z11 = true;
                }
                if (f24 < 0.0f) {
                    f12 = i12;
                    z11 = true;
                }
                float f25 = height - f24;
                if (width - f23 < fWidth) {
                    f11 = i11 - (width - fWidth);
                    z11 = true;
                }
                if (f25 < fHeight) {
                    f12 = i12 - (height - fHeight);
                    z11 = true;
                }
                if (z11) {
                    float f26 = fArr[2] - f11;
                    float f27 = fArr[5] - f12;
                    fArr[2] = f11;
                    fArr[5] = f12;
                    this.f115501c.setValues(fArr);
                    setImageMatrix(this.f115501c);
                    translateAnimation = new TranslateAnimation(f26, 0.0f, f27, 0.0f);
                } else {
                    setImageMatrix(this.f115501c);
                    translateAnimation = null;
                }
            }
        }
        if (translateAnimation != null) {
            this.f115507i = true;
            translateAnimation.setDuration(300L);
            startAnimation(translateAnimation);
            new Thread(new Runnable() { // from class: com.tencent.connect.avatar.c.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() throws InterruptedException {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        Thread.sleep(300L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                    C30337c.this.post(new Runnable() { // from class: com.tencent.connect.avatar.c.1.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            C30337c.this.clearAnimation();
                            C30337c.this.m122915b();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                    C30337c.this.f115507i = false;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }).start();
        }
    }

    /* renamed from: c */
    private void m122916c() {
        if (this.f115506h == null) {
            return;
        }
        float[] fArr = {fMax, 0.0f, this.f115508j, 0.0f, fMax, height, 0.0f, 0.0f, 0.0f};
        this.f115501c.getValues(fArr);
        float fMax = Math.max(this.f115514p.width() / this.f115506h.getWidth(), this.f115514p.height() / this.f115506h.getHeight());
        this.f115508j = this.f115514p.left - (((this.f115506h.getWidth() * fMax) - this.f115514p.width()) / 2.0f);
        float height = this.f115514p.top - (((this.f115506h.getHeight() * fMax) - this.f115514p.height()) / 2.0f);
        this.f115509k = height;
        this.f115501c.setValues(fArr);
        float fMin = Math.min(2048.0f / this.f115506h.getWidth(), 2048.0f / this.f115506h.getHeight());
        this.f115504f = fMin;
        this.f115505g = fMax;
        if (fMin < fMax) {
            this.f115504f = fMax;
        }
        setImageMatrix(this.f115501c);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f115507i) {
            return true;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f115501c.set(getImageMatrix());
            this.f115502d.set(this.f115501c);
            this.f115510l.set(motionEvent.getX(), motionEvent.getY());
            this.f115503e = 1;
        } else if (action == 1) {
            m122915b();
            this.f115503e = 0;
        } else if (action == 2) {
            int i11 = this.f115503e;
            if (i11 == 1) {
                this.f115501c.set(this.f115502d);
                this.f115501c.postTranslate(motionEvent.getX() - this.f115510l.x, motionEvent.getY() - this.f115510l.y);
                setImageMatrix(this.f115501c);
            } else if (i11 == 2) {
                Matrix matrix = this.f115501c;
                matrix.set(matrix);
                float fM122910a = m122910a(motionEvent);
                if (fM122910a > 10.0f) {
                    this.f115501c.set(this.f115502d);
                    float f11 = fM122910a / this.f115512n;
                    Matrix matrix2 = this.f115501c;
                    PointF pointF = this.f115511m;
                    matrix2.postScale(f11, f11, pointF.x, pointF.y);
                }
                setImageMatrix(this.f115501c);
            }
        } else if (action == 5) {
            float fM122910a2 = m122910a(motionEvent);
            this.f115512n = fM122910a2;
            if (fM122910a2 > 10.0f) {
                this.f115502d.set(this.f115501c);
                m122912a(this.f115511m);
                this.f115503e = 2;
            }
        } else if (action == 6) {
        }
        this.f115500b = true;
        return true;
    }

    public C30337c(Context context) {
        super(context);
        this.f115501c = new Matrix();
        this.f115502d = new Matrix();
        this.f115503e = 0;
        this.f115504f = 1.0f;
        this.f115505g = 1.0f;
        this.f115507i = false;
        this.f115499a = "TouchView";
        this.f115510l = new PointF();
        this.f115511m = new PointF();
        this.f115512n = 1.0f;
        this.f115513o = 0.0f;
        this.f115500b = false;
        Rect rect = new Rect();
        this.f115514p = rect;
        getDrawingRect(rect);
        m122911a();
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        this.f115506h = bitmap;
        if (bitmap != null) {
            this.f115506h = bitmap;
        }
    }

    /* renamed from: a */
    private float m122910a(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() < 2) {
            return 0.0f;
        }
        float x11 = motionEvent.getX(0) - motionEvent.getX(1);
        float y11 = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x11 * x11) + (y11 * y11));
    }

    /* renamed from: a */
    public void m122917a(Rect rect) {
        this.f115514p = rect;
        if (this.f115506h != null) {
            m122916c();
        }
    }

    /* renamed from: a */
    private void m122912a(PointF pointF) {
        if (this.f115506h == null) {
            return;
        }
        float[] fArr = new float[9];
        this.f115501c.getValues(fArr);
        float f11 = fArr[2];
        float f12 = fArr[5];
        float f13 = fArr[0];
        float width = this.f115506h.getWidth() * f13;
        float height = this.f115506h.getHeight() * f13;
        Rect rect = this.f115514p;
        float f14 = rect.left - f11;
        if (f14 <= 1.0f) {
            f14 = 1.0f;
        }
        float f15 = (f11 + width) - rect.right;
        if (f15 <= 1.0f) {
            f15 = 1.0f;
        }
        float fWidth = (rect.width() * f14) / (f15 + f14);
        Rect rect2 = this.f115514p;
        float f16 = fWidth + rect2.left;
        float f17 = rect2.top - f12;
        float f18 = (f12 + height) - rect2.bottom;
        if (f17 <= 1.0f) {
            f17 = 1.0f;
        }
        pointF.set(f16, ((rect2.height() * f17) / ((f18 > 1.0f ? f18 : 1.0f) + f17)) + this.f115514p.top);
    }
}
