package com.chaoxing.reader.epub.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TouchImageView extends AppCompatImageView {

    /* renamed from: A */
    public static final int f88337A = 2;

    /* renamed from: B */
    public static final int f88338B = 3;

    /* renamed from: q */
    public static final int f88339q = 0;

    /* renamed from: r */
    public static final int f88340r = 1;

    /* renamed from: s */
    public static final int f88341s = 2;

    /* renamed from: t */
    public static final int f88342t = 3;

    /* renamed from: u */
    public static final int f88343u = 4;

    /* renamed from: v */
    public static final int f88344v = 300;

    /* renamed from: w */
    public static final int f88345w = 10;

    /* renamed from: x */
    public static final float f88346x = 3.0f;

    /* renamed from: y */
    public static final int f88347y = 0;

    /* renamed from: z */
    public static final int f88348z = 1;

    /* renamed from: a */
    public final PointF f88349a;

    /* renamed from: b */
    public final PointF f88350b;

    /* renamed from: c */
    public float f88351c;

    /* renamed from: d */
    public final Matrix f88352d;

    /* renamed from: e */
    public final Matrix f88353e;

    /* renamed from: f */
    public final Matrix f88354f;

    /* renamed from: g */
    public int f88355g;

    /* renamed from: h */
    public boolean f88356h;

    /* renamed from: i */
    public int f88357i;

    /* renamed from: j */
    public int f88358j;

    /* renamed from: k */
    public int f88359k;

    /* renamed from: l */
    public int f88360l;

    /* renamed from: m */
    public float f88361m;

    /* renamed from: n */
    public long f88362n;

    /* renamed from: o */
    public boolean f88363o;

    /* renamed from: p */
    public Bitmap f88364p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.widget.TouchImageView$a */
    public class C23704a extends TimerTask {
        public C23704a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (TouchImageView.this.f88355g != 0 || TouchImageView.this.f88363o) {
                return;
            }
            Log.d("TouchImageView", "close-Activity");
            Context context = TouchImageView.this.getContext();
            if (context instanceof Activity) {
                ((Activity) context).finish();
            }
        }
    }

    public TouchImageView(Context context) {
        super(context);
        this.f88349a = new PointF();
        this.f88350b = new PointF();
        this.f88351c = 1.0f;
        this.f88352d = new Matrix();
        this.f88353e = new Matrix();
        this.f88354f = new Matrix();
        this.f88355g = 0;
        this.f88356h = false;
        this.f88362n = 0L;
        this.f88363o = false;
        this.f88364p = null;
    }

    /* renamed from: d */
    private boolean m95770d() {
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        m95776h(fArr, fArr2);
        float f11 = fArr[0];
        float f12 = fArr[1];
        float f13 = (f11 - f12) * (f11 - f12);
        float f14 = fArr2[0];
        float f15 = fArr2[1];
        double dSqrt = Math.sqrt(f13 + ((f14 - f15) * (f14 - f15)));
        float f16 = fArr[0];
        float f17 = fArr[2];
        float f18 = (f16 - f17) * (f16 - f17);
        float f19 = fArr2[0];
        float f21 = fArr2[2];
        double dSqrt2 = Math.sqrt(f18 + ((f19 - f21) * (f19 - f21)));
        int i11 = this.f88359k;
        if (dSqrt < (i11 * this.f88361m) - 1.0f || dSqrt > (i11 * 3.0f) + 1.0f) {
            return false;
        }
        return dSqrt >= ((double) this.f88357i) || dSqrt2 >= ((double) this.f88358j);
    }

    /* renamed from: j */
    public static void m95772j(PointF point, MotionEvent event) {
        point.set((event.getX(0) + event.getX(1)) / 2.0f, (event.getY(0) + event.getY(1)) / 2.0f);
    }

    /* renamed from: k */
    public static float m95773k(MotionEvent event) {
        float x11 = event.getX(0) - event.getX(1);
        if (x11 < 0.0f) {
            x11 = -x11;
        }
        float y11 = event.getY(0) - event.getY(1);
        if (y11 < 0.0f) {
            y11 = -y11;
        }
        return (float) Math.sqrt((x11 * x11) + (y11 * y11));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m95774c(final int direction) {
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        m95776h(fArr, fArr2);
        float f11 = fArr[0];
        if (f11 <= 0.0f && fArr[2] <= 0.0f) {
            float f12 = fArr[1];
            int i11 = this.f88357i;
            if (f12 < i11 || fArr[3] < i11) {
            }
        } else if (fArr2[0] <= 0.0f && fArr2[1] <= 0.0f) {
            float f13 = fArr2[2];
            int i12 = this.f88358j;
            if (f13 >= i12 && fArr2[3] >= i12) {
                if (direction == 0) {
                    float f14 = fArr[1];
                    int i13 = this.f88357i;
                    if (f14 < i13 || fArr[3] < i13) {
                        return false;
                    }
                } else if (1 == direction) {
                    if (f11 > 0.0f || fArr[2] > 0.0f) {
                        return false;
                    }
                } else if (2 == direction) {
                    float f15 = fArr2[2];
                    int i14 = this.f88358j;
                    if (f15 < i14 || fArr2[3] < i14) {
                        return false;
                    }
                } else if (3 != direction || fArr2[0] > 0.0f || fArr2[1] > 0.0f) {
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public static float m95771g(MotionEvent point2, PointF point1) {
        float x11 = point1.x - point2.getX();
        if (x11 < 0.0f) {
            x11 = -x11;
        }
        float y11 = point1.y - point2.getY();
        if (y11 < 0.0f) {
            y11 = -y11;
        }
        return (float) Math.sqrt((x11 * x11) + (y11 * y11));
    }

    /* renamed from: f */
    public final void m95775f(float x11, float y11) {
        if (!this.f88356h) {
            this.f88353e.reset();
            this.f88353e.postScale(3.0f, 3.0f);
            this.f88353e.postTranslate((this.f88357i - (this.f88359k * 3.0f)) / 2.0f, (this.f88358j - (this.f88360l * 3.0f)) / 2.0f);
            this.f88352d.set(this.f88353e);
            invalidate();
            this.f88356h = true;
            return;
        }
        float f11 = this.f88357i;
        float f12 = this.f88359k;
        float f13 = this.f88361m;
        float f14 = (f11 - (f12 * f13)) / 2.0f;
        float f15 = (this.f88358j - (this.f88360l * f13)) / 2.0f;
        this.f88353e.reset();
        Matrix matrix = this.f88353e;
        float f16 = this.f88361m;
        matrix.postScale(f16, f16);
        this.f88353e.postTranslate(f14, f15);
        this.f88352d.set(this.f88353e);
        invalidate();
        this.f88356h = false;
    }

    /* renamed from: h */
    public final void m95776h(float[] x11, float[] y11) {
        float[] fArr = new float[9];
        this.f88353e.getValues(fArr);
        x11[0] = (fArr[0] * 0.0f) + (fArr[1] * 0.0f) + fArr[2];
        y11[0] = (fArr[3] * 0.0f) + (fArr[4] * 0.0f) + fArr[5];
        x11[1] = (fArr[0] * this.f88364p.getWidth()) + (fArr[1] * 0.0f) + fArr[2];
        y11[1] = (fArr[3] * this.f88364p.getWidth()) + (fArr[4] * 0.0f) + fArr[5];
        x11[2] = (fArr[0] * 0.0f) + (fArr[1] * this.f88364p.getHeight()) + fArr[2];
        y11[2] = (fArr[3] * 0.0f) + (fArr[4] * this.f88364p.getHeight()) + fArr[5];
        x11[3] = (fArr[0] * this.f88364p.getWidth()) + (fArr[1] * this.f88364p.getHeight()) + fArr[2];
        y11[3] = (fArr[3] * this.f88364p.getWidth()) + (fArr[4] * this.f88364p.getHeight()) + fArr[5];
    }

    /* renamed from: i */
    public void m95777i(int screenWidth, int screenHeight) {
        this.f88357i = screenWidth;
        this.f88358j = screenHeight;
        Bitmap bitmap = ((BitmapDrawable) getDrawable()).getBitmap();
        this.f88364p = bitmap;
        this.f88359k = bitmap.getWidth();
        int height = this.f88364p.getHeight();
        this.f88360l = height;
        float fMin = Math.min(this.f88357i / this.f88359k, this.f88358j / height);
        this.f88361m = fMin;
        float f11 = (this.f88357i - (this.f88359k * fMin)) / 2.0f;
        float f12 = (this.f88358j - (this.f88360l * fMin)) / 2.0f;
        setScaleType(ImageView.ScaleType.MATRIX);
        this.f88353e.reset();
        Matrix matrix = this.f88353e;
        float f13 = this.f88361m;
        matrix.postScale(f13, f13);
        this.f88353e.postTranslate(f11, f12);
        this.f88352d.set(this.f88353e);
        invalidate();
    }

    /* renamed from: l */
    public final void m95778l() {
        this.f88353e.set(this.f88352d);
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        m95776h(fArr, fArr2);
        float f11 = fArr[1];
        float f12 = fArr[0];
        float f13 = f11 - f12;
        int i11 = this.f88357i;
        if (f13 > i11) {
            if (f12 > 0.0f) {
                this.f88353e.postTranslate(-f12, 0.0f);
                this.f88352d.set(this.f88353e);
                invalidate();
            } else if (f11 < i11) {
                this.f88353e.postTranslate(i11 - f11, 0.0f);
                this.f88352d.set(this.f88353e);
                invalidate();
            }
        } else if (f11 - f12 < i11 - 1.0f) {
            this.f88353e.postTranslate(((i11 - (f11 - f12)) / 2.0f) - f12, 0.0f);
            this.f88352d.set(this.f88353e);
            invalidate();
        }
        float f14 = fArr2[2];
        float f15 = fArr2[0];
        float f16 = f14 - f15;
        int i12 = this.f88358j;
        if (f16 <= i12) {
            if (f14 - f15 < i12 - 1.0f) {
                this.f88353e.postTranslate(0.0f, ((i12 - (f14 - f15)) / 2.0f) - f15);
                this.f88352d.set(this.f88353e);
                invalidate();
                return;
            }
            return;
        }
        if (f15 > 0.0f) {
            this.f88353e.postTranslate(0.0f, -f15);
            this.f88352d.set(this.f88353e);
            invalidate();
        } else if (f14 < i12) {
            this.f88353e.postTranslate(0.0f, i12 - f14);
            this.f88352d.set(this.f88353e);
            invalidate();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f88364p != null) {
            canvas.save();
            canvas.drawBitmap(this.f88364p, this.f88352d, null);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 5) {
                        if (action == 6) {
                            this.f88355g = 0;
                        }
                    } else {
                        float fM95773k = m95773k(event);
                        this.f88351c = fM95773k;
                        if (fM95773k > 10.0f) {
                            this.f88355g = 2;
                            this.f88354f.set(this.f88352d);
                            m95772j(this.f88350b, event);
                        }
                    }
                } else {
                    int i11 = this.f88355g;
                    if (i11 != 2 && i11 != 4) {
                        if ((i11 == 1 || i11 == 3) && 1.0f < m95771g(event, this.f88349a)) {
                            this.f88355g = 3;
                            this.f88353e.set(this.f88354f);
                            this.f88353e.postTranslate(event.getX() - this.f88349a.x, 0.0f);
                            if (event.getX() > this.f88349a.x) {
                                if (m95774c(1)) {
                                    this.f88354f.set(this.f88353e);
                                } else {
                                    this.f88353e.set(this.f88354f);
                                }
                            } else if (m95774c(0)) {
                                this.f88354f.set(this.f88353e);
                            } else {
                                this.f88353e.set(this.f88354f);
                            }
                            this.f88353e.postTranslate(0.0f, event.getY() - this.f88349a.y);
                            if (event.getY() > this.f88349a.y) {
                                if (m95774c(3)) {
                                    this.f88354f.set(this.f88353e);
                                } else {
                                    this.f88353e.set(this.f88354f);
                                }
                            } else if (m95774c(2)) {
                                this.f88354f.set(this.f88353e);
                            } else {
                                this.f88353e.set(this.f88354f);
                            }
                            this.f88352d.set(this.f88353e);
                            invalidate();
                            this.f88349a.x = event.getX();
                            this.f88349a.y = event.getY();
                            this.f88354f.set(this.f88352d);
                        }
                    } else {
                        float fM95773k2 = m95773k(event) / this.f88351c;
                        double d11 = fM95773k2;
                        if (d11 > 1.01d || d11 < 0.99d) {
                            this.f88355g = 4;
                            this.f88353e.set(this.f88354f);
                            Matrix matrix = this.f88353e;
                            PointF pointF = this.f88350b;
                            matrix.postScale(fM95773k2, fM95773k2, pointF.x, pointF.y);
                            if (m95770d()) {
                                this.f88352d.set(this.f88353e);
                                invalidate();
                            }
                        }
                    }
                }
            } else {
                int i12 = this.f88355g;
                if ((i12 == 2 || i12 == 1) && !this.f88363o) {
                    new Timer().schedule(new C23704a(), 350L);
                }
                this.f88355g = 0;
                m95778l();
            }
        } else {
            this.f88355g = 1;
            this.f88349a.x = event.getX();
            this.f88349a.y = event.getY();
            this.f88354f.set(this.f88352d);
            if (event.getEventTime() - this.f88362n < 300) {
                m95775f(event.getX(), event.getY());
                this.f88363o = true;
            } else {
                this.f88363o = false;
            }
            this.f88362n = event.getEventTime();
        }
        return true;
    }

    public TouchImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f88349a = new PointF();
        this.f88350b = new PointF();
        this.f88351c = 1.0f;
        this.f88352d = new Matrix();
        this.f88353e = new Matrix();
        this.f88354f = new Matrix();
        this.f88355g = 0;
        this.f88356h = false;
        this.f88362n = 0L;
        this.f88363o = false;
        this.f88364p = null;
    }

    public TouchImageView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f88349a = new PointF();
        this.f88350b = new PointF();
        this.f88351c = 1.0f;
        this.f88352d = new Matrix();
        this.f88353e = new Matrix();
        this.f88354f = new Matrix();
        this.f88355g = 0;
        this.f88356h = false;
        this.f88362n = 0L;
        this.f88363o = false;
        this.f88364p = null;
    }
}
