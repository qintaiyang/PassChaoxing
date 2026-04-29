package com.chaoxing.reader.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chaoxing.android.log.C6335d;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TouchImageView extends AppCompatImageView {

    /* renamed from: A */
    public static final int f89808A = 2;

    /* renamed from: B */
    public static final int f89809B = 3;

    /* renamed from: q */
    public static final int f89810q = 0;

    /* renamed from: r */
    public static final int f89811r = 1;

    /* renamed from: s */
    public static final int f89812s = 2;

    /* renamed from: t */
    public static final int f89813t = 3;

    /* renamed from: u */
    public static final int f89814u = 4;

    /* renamed from: v */
    public static final int f89815v = 300;

    /* renamed from: w */
    public static final int f89816w = 10;

    /* renamed from: x */
    public static float f89817x = 3.0f;

    /* renamed from: y */
    public static final int f89818y = 0;

    /* renamed from: z */
    public static final int f89819z = 1;

    /* renamed from: a */
    public PointF f89820a;

    /* renamed from: b */
    public PointF f89821b;

    /* renamed from: c */
    public float f89822c;

    /* renamed from: d */
    public Matrix f89823d;

    /* renamed from: e */
    public Matrix f89824e;

    /* renamed from: f */
    public Matrix f89825f;

    /* renamed from: g */
    public int f89826g;

    /* renamed from: h */
    public boolean f89827h;

    /* renamed from: i */
    public int f89828i;

    /* renamed from: j */
    public int f89829j;

    /* renamed from: k */
    public int f89830k;

    /* renamed from: l */
    public int f89831l;

    /* renamed from: m */
    public float f89832m;

    /* renamed from: n */
    public long f89833n;

    /* renamed from: o */
    public boolean f89834o;

    /* renamed from: p */
    public Bitmap f89835p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.view.TouchImageView$a */
    public class C23905a extends TimerTask {
        public C23905a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (TouchImageView.this.f89826g != 0 || TouchImageView.this.f89834o) {
                return;
            }
            C6335d.m22919d().mo22905d("TouchImageView", "close-Activity");
            Context context = TouchImageView.this.getContext();
            if (context instanceof Activity) {
                ((Activity) context).finish();
            }
        }
    }

    public TouchImageView(Context context) {
        super(context);
        this.f89820a = new PointF();
        this.f89821b = new PointF();
        this.f89822c = 1.0f;
        this.f89823d = new Matrix();
        this.f89824e = new Matrix();
        this.f89825f = new Matrix();
        this.f89826g = 0;
        this.f89827h = false;
        this.f89833n = 0L;
        this.f89834o = false;
        this.f89835p = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m97361c(final int direction) {
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        m97365h(fArr, fArr2);
        float f11 = fArr[0];
        if (f11 <= 0.0f && fArr[2] <= 0.0f) {
            float f12 = fArr[1];
            int i11 = this.f89828i;
            if (f12 < i11 || fArr[3] < i11) {
            }
        } else if (fArr2[0] <= 0.0f && fArr2[1] <= 0.0f) {
            float f13 = fArr2[2];
            int i12 = this.f89829j;
            if (f13 >= i12 && fArr2[3] >= i12) {
                if (direction == 0) {
                    float f14 = fArr[1];
                    int i13 = this.f89828i;
                    if (f14 < i13 || fArr[3] < i13) {
                        return false;
                    }
                } else if (1 == direction) {
                    if (f11 > 0.0f || fArr[2] > 0.0f) {
                        return false;
                    }
                } else if (2 == direction) {
                    float f15 = fArr2[2];
                    int i14 = this.f89829j;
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

    /* renamed from: d */
    private boolean m97362d() {
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        m97365h(fArr, fArr2);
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
        int i11 = this.f89830k;
        if (dSqrt < (i11 * this.f89832m) - 1.0f || dSqrt > (i11 * f89817x) + 1.0f) {
            return false;
        }
        return dSqrt >= ((double) this.f89828i) || dSqrt2 >= ((double) this.f89829j);
    }

    /* renamed from: j */
    private static void m97366j(PointF point, MotionEvent event) {
        point.set((event.getX(0) + event.getX(1)) / 2.0f, (event.getY(0) + event.getY(1)) / 2.0f);
    }

    /* renamed from: k */
    private static float m97367k(MotionEvent event) {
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

    /* renamed from: f */
    private void m97363f(float x11, float y11) {
        if (this.f89827h) {
            float f11 = this.f89828i;
            float f12 = this.f89830k;
            float f13 = this.f89832m;
            float f14 = (f11 - (f12 * f13)) / 2.0f;
            float f15 = (this.f89829j - (this.f89831l * f13)) / 2.0f;
            this.f89824e.reset();
            Matrix matrix = this.f89824e;
            float f16 = this.f89832m;
            matrix.postScale(f16, f16);
            this.f89824e.postTranslate(f14, f15);
            this.f89823d.set(this.f89824e);
            invalidate();
            this.f89827h = false;
            return;
        }
        float f17 = this.f89828i;
        float f18 = this.f89830k;
        float f19 = f89817x;
        float f21 = (f17 - (f18 * f19)) / 2.0f;
        float f22 = (this.f89829j - (this.f89831l * f19)) / 2.0f;
        this.f89824e.reset();
        Matrix matrix2 = this.f89824e;
        float f23 = f89817x;
        matrix2.postScale(f23, f23);
        this.f89824e.postTranslate(f21, f22);
        this.f89823d.set(this.f89824e);
        invalidate();
        this.f89827h = true;
    }

    /* renamed from: g */
    private static float m97364g(MotionEvent point2, PointF point1) {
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

    /* renamed from: h */
    private void m97365h(float[] x11, float[] y11) {
        float[] fArr = new float[9];
        this.f89824e.getValues(fArr);
        x11[0] = (fArr[0] * 0.0f) + (fArr[1] * 0.0f) + fArr[2];
        y11[0] = (fArr[3] * 0.0f) + (fArr[4] * 0.0f) + fArr[5];
        x11[1] = (fArr[0] * this.f89835p.getWidth()) + (fArr[1] * 0.0f) + fArr[2];
        y11[1] = (fArr[3] * this.f89835p.getWidth()) + (fArr[4] * 0.0f) + fArr[5];
        x11[2] = (fArr[0] * 0.0f) + (fArr[1] * this.f89835p.getHeight()) + fArr[2];
        y11[2] = (fArr[3] * 0.0f) + (fArr[4] * this.f89835p.getHeight()) + fArr[5];
        x11[3] = (fArr[0] * this.f89835p.getWidth()) + (fArr[1] * this.f89835p.getHeight()) + fArr[2];
        y11[3] = (fArr[3] * this.f89835p.getWidth()) + (fArr[4] * this.f89835p.getHeight()) + fArr[5];
    }

    /* renamed from: l */
    private void m97368l() {
        this.f89824e.set(this.f89823d);
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        m97365h(fArr, fArr2);
        float f11 = fArr[1];
        float f12 = fArr[0];
        float f13 = f11 - f12;
        int i11 = this.f89828i;
        if (f13 > i11) {
            if (f12 > 0.0f) {
                this.f89824e.postTranslate(-f12, 0.0f);
                this.f89823d.set(this.f89824e);
                invalidate();
            } else if (f11 < i11) {
                this.f89824e.postTranslate(i11 - f11, 0.0f);
                this.f89823d.set(this.f89824e);
                invalidate();
            }
        } else if (f11 - f12 < i11 - 1.0f) {
            this.f89824e.postTranslate(((i11 - (f11 - f12)) / 2.0f) - f12, 0.0f);
            this.f89823d.set(this.f89824e);
            invalidate();
        }
        float f14 = fArr2[2];
        float f15 = fArr2[0];
        float f16 = f14 - f15;
        int i12 = this.f89829j;
        if (f16 <= i12) {
            if (f14 - f15 < i12 - 1.0f) {
                this.f89824e.postTranslate(0.0f, ((i12 - (f14 - f15)) / 2.0f) - f15);
                this.f89823d.set(this.f89824e);
                invalidate();
                return;
            }
            return;
        }
        if (f15 > 0.0f) {
            this.f89824e.postTranslate(0.0f, -f15);
            this.f89823d.set(this.f89824e);
            invalidate();
        } else if (f14 < i12) {
            this.f89824e.postTranslate(0.0f, i12 - f14);
            this.f89823d.set(this.f89824e);
            invalidate();
        }
    }

    /* renamed from: i */
    public void m97369i(int screenWidth, int screenHeight) {
        this.f89828i = screenWidth;
        this.f89829j = screenHeight;
        Bitmap bitmap = ((BitmapDrawable) getDrawable()).getBitmap();
        this.f89835p = bitmap;
        this.f89830k = bitmap.getWidth();
        int height = this.f89835p.getHeight();
        this.f89831l = height;
        int i11 = this.f89828i;
        int i12 = this.f89830k;
        float f11 = i11 / i12;
        int i13 = this.f89829j;
        float f12 = i13 / height;
        if (f11 >= f12) {
            f11 = f12;
        }
        this.f89832m = f11;
        float f13 = (i11 - (i12 * f11)) / 2.0f;
        float f14 = (i13 - (height * f11)) / 2.0f;
        setScaleType(ImageView.ScaleType.MATRIX);
        this.f89824e.reset();
        Matrix matrix = this.f89824e;
        float f15 = this.f89832m;
        matrix.postScale(f15, f15);
        this.f89824e.postTranslate(f13, f14);
        this.f89823d.set(this.f89824e);
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f89835p != null) {
            canvas.save();
            canvas.drawBitmap(this.f89835p, this.f89823d, null);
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
                            this.f89826g = 0;
                        }
                    } else {
                        float fM97367k = m97367k(event);
                        this.f89822c = fM97367k;
                        if (fM97367k > 10.0f) {
                            this.f89826g = 2;
                            this.f89825f.set(this.f89823d);
                            m97366j(this.f89821b, event);
                        }
                    }
                } else {
                    int i11 = this.f89826g;
                    if (i11 != 2 && i11 != 4) {
                        if ((i11 == 1 || i11 == 3) && 1.0f < m97364g(event, this.f89820a)) {
                            this.f89826g = 3;
                            this.f89824e.set(this.f89825f);
                            this.f89824e.postTranslate(event.getX() - this.f89820a.x, 0.0f);
                            if (event.getX() > this.f89820a.x) {
                                if (m97361c(1)) {
                                    this.f89825f.set(this.f89824e);
                                } else {
                                    this.f89824e.set(this.f89825f);
                                }
                            } else if (m97361c(0)) {
                                this.f89825f.set(this.f89824e);
                            } else {
                                this.f89824e.set(this.f89825f);
                            }
                            this.f89824e.postTranslate(0.0f, event.getY() - this.f89820a.y);
                            if (event.getY() > this.f89820a.y) {
                                if (m97361c(3)) {
                                    this.f89825f.set(this.f89824e);
                                } else {
                                    this.f89824e.set(this.f89825f);
                                }
                            } else if (m97361c(2)) {
                                this.f89825f.set(this.f89824e);
                            } else {
                                this.f89824e.set(this.f89825f);
                            }
                            this.f89823d.set(this.f89824e);
                            invalidate();
                            this.f89820a.x = event.getX();
                            this.f89820a.y = event.getY();
                            this.f89825f.set(this.f89823d);
                        }
                    } else {
                        float fM97367k2 = m97367k(event) / this.f89822c;
                        double d11 = fM97367k2;
                        if (d11 > 1.01d || d11 < 0.99d) {
                            this.f89826g = 4;
                            this.f89824e.set(this.f89825f);
                            Matrix matrix = this.f89824e;
                            PointF pointF = this.f89821b;
                            matrix.postScale(fM97367k2, fM97367k2, pointF.x, pointF.y);
                            if (m97362d()) {
                                this.f89823d.set(this.f89824e);
                                invalidate();
                            }
                        }
                    }
                }
            } else {
                int i12 = this.f89826g;
                if ((i12 == 2 || i12 == 1) && !this.f89834o) {
                    new Timer().schedule(new C23905a(), 350L);
                }
                this.f89826g = 0;
                m97368l();
            }
        } else {
            this.f89826g = 1;
            this.f89820a.x = event.getX();
            this.f89820a.y = event.getY();
            this.f89825f.set(this.f89823d);
            if (event.getEventTime() - this.f89833n < 300) {
                m97363f(event.getX(), event.getY());
                this.f89834o = true;
            } else {
                this.f89834o = false;
            }
            this.f89833n = event.getEventTime();
        }
        return true;
    }

    public TouchImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f89820a = new PointF();
        this.f89821b = new PointF();
        this.f89822c = 1.0f;
        this.f89823d = new Matrix();
        this.f89824e = new Matrix();
        this.f89825f = new Matrix();
        this.f89826g = 0;
        this.f89827h = false;
        this.f89833n = 0L;
        this.f89834o = false;
        this.f89835p = null;
    }

    public TouchImageView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f89820a = new PointF();
        this.f89821b = new PointF();
        this.f89822c = 1.0f;
        this.f89823d = new Matrix();
        this.f89824e = new Matrix();
        this.f89825f = new Matrix();
        this.f89826g = 0;
        this.f89827h = false;
        this.f89833n = 0L;
        this.f89834o = false;
        this.f89835p = null;
    }
}
