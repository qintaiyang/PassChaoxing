package m70;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.lang.reflect.Array;
import tv.cjump.jni.NativeBitmapFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m70.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37693e {

    /* renamed from: a */
    public Canvas f138832a;

    /* renamed from: b */
    public Bitmap f138833b;

    /* renamed from: c */
    public Bitmap[][] f138834c;

    /* renamed from: d */
    public Object f138835d;

    /* renamed from: e */
    public int f138836e;

    /* renamed from: f */
    public int f138837f;

    /* renamed from: g */
    public boolean f138838g;

    /* renamed from: h */
    public int f138839h;

    /* renamed from: b */
    public final synchronized boolean m154818b(Canvas canvas, float f11, float f12, Paint paint) {
        if (this.f138834c == null) {
            Bitmap bitmap = this.f138833b;
            if (bitmap == null) {
                return false;
            }
            canvas.drawBitmap(bitmap, f11, f12, paint);
            return true;
        }
        for (int i11 = 0; i11 < this.f138834c.length; i11++) {
            int i12 = 0;
            while (true) {
                Bitmap[] bitmapArr = this.f138834c[i11];
                if (i12 < bitmapArr.length) {
                    Bitmap bitmap2 = bitmapArr[i12];
                    if (bitmap2 != null) {
                        float width = (bitmap2.getWidth() * i12) + f11;
                        if (width <= canvas.getWidth() && bitmap2.getWidth() + width >= 0.0f) {
                            float height = (bitmap2.getHeight() * i11) + f12;
                            if (height <= canvas.getHeight() && bitmap2.getHeight() + height >= 0.0f) {
                                canvas.drawBitmap(bitmap2, width, height, paint);
                            }
                        }
                    }
                    i12++;
                }
            }
        }
        return true;
    }

    /* renamed from: f */
    public synchronized void m154822f() {
        try {
            Bitmap bitmap = this.f138833b;
            this.f138833b = null;
            this.f138837f = 0;
            this.f138836e = 0;
            if (bitmap != null) {
                bitmap.recycle();
            }
            m154823g();
            this.f138835d = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public void m154817a(int i11, int i12, int i13, boolean z11, int i14) {
        if (!z11 ? !(i11 > this.f138836e || i12 > this.f138837f) : !(i11 != this.f138836e || i12 != this.f138837f)) {
            Bitmap bitmap = this.f138833b;
            if (bitmap != null) {
                bitmap.eraseColor(0);
                this.f138832a.setBitmap(this.f138833b);
                m154823g();
                return;
            }
        }
        if (this.f138833b != null) {
            m154822f();
        }
        this.f138836e = i11;
        this.f138837f = i12;
        Bitmap.Config config = Bitmap.Config.ARGB_4444;
        if (i14 == 32) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = NativeBitmapFactory.createBitmap(i11, i12, config);
        this.f138833b = bitmapCreateBitmap;
        if (i13 > 0) {
            this.f138839h = i13;
            bitmapCreateBitmap.setDensity(i13);
        }
        Canvas canvas = this.f138832a;
        if (canvas != null) {
            canvas.setBitmap(this.f138833b);
            return;
        }
        Canvas canvas2 = new Canvas(this.f138833b);
        this.f138832a = canvas2;
        canvas2.setDensity(i13);
    }

    /* renamed from: c */
    public void m154819c() {
        m154820d(this.f138833b);
        m154821e();
    }

    /* renamed from: d */
    public final void m154820d(Bitmap bitmap) {
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
    }

    /* renamed from: e */
    public final void m154821e() {
        if (this.f138834c != null) {
            for (int i11 = 0; i11 < this.f138834c.length; i11++) {
                int i12 = 0;
                while (true) {
                    Bitmap[] bitmapArr = this.f138834c[i11];
                    if (i12 < bitmapArr.length) {
                        m154820d(bitmapArr[i12]);
                        i12++;
                    }
                }
            }
        }
    }

    /* renamed from: g */
    public final void m154823g() {
        Bitmap[][] bitmapArr = this.f138834c;
        this.f138834c = null;
        if (bitmapArr != null) {
            for (int i11 = 0; i11 < bitmapArr.length; i11++) {
                int i12 = 0;
                while (true) {
                    Bitmap[] bitmapArr2 = bitmapArr[i11];
                    if (i12 < bitmapArr2.length) {
                        Bitmap bitmap = bitmapArr2[i12];
                        if (bitmap != null) {
                            bitmap.recycle();
                            bitmapArr[i11][i12] = null;
                        }
                        i12++;
                    }
                }
            }
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: h */
    public void m154824h(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        m154823g();
        int i18 = this.f138836e;
        if (i18 > 0 && (i15 = this.f138837f) > 0 && this.f138833b != null) {
            if (i18 > i13 || i15 > i14) {
                int iMin = Math.min(i13, i11);
                int iMin2 = Math.min(i14, i12);
                int i19 = this.f138836e;
                int i21 = i19 / iMin;
                if (i19 % iMin == 0) {
                    i16 = 0;
                } else {
                    i16 = 1;
                }
                int i22 = i21 + i16;
                int i23 = this.f138837f;
                int i24 = i23 / iMin2;
                if (i23 % iMin2 == 0) {
                    i17 = 0;
                } else {
                    i17 = 1;
                }
                int i25 = i24 + i17;
                int i26 = i19 / i22;
                int i27 = i23 / i25;
                Bitmap[][] bitmapArr = (Bitmap[][]) Array.newInstance((Class<?>) Bitmap.class, i25, i22);
                if (this.f138832a == null) {
                    Canvas canvas = new Canvas();
                    this.f138832a = canvas;
                    int i28 = this.f138839h;
                    if (i28 > 0) {
                        canvas.setDensity(i28);
                    }
                }
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                for (int i29 = 0; i29 < i25; i29++) {
                    for (int i31 = 0; i31 < i22; i31++) {
                        Bitmap[] bitmapArr2 = bitmapArr[i29];
                        Bitmap bitmapCreateBitmap = NativeBitmapFactory.createBitmap(i26, i27, Bitmap.Config.ARGB_8888);
                        bitmapArr2[i31] = bitmapCreateBitmap;
                        int i32 = this.f138839h;
                        if (i32 > 0) {
                            bitmapCreateBitmap.setDensity(i32);
                        }
                        this.f138832a.setBitmap(bitmapCreateBitmap);
                        int i33 = i31 * i26;
                        int i34 = i29 * i27;
                        rect.set(i33, i34, i33 + i26, i34 + i27);
                        rect2.set(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
                        this.f138832a.drawBitmap(this.f138833b, rect, rect2, (Paint) null);
                    }
                }
                this.f138832a.setBitmap(this.f138833b);
                this.f138834c = bitmapArr;
            }
        }
    }
}
