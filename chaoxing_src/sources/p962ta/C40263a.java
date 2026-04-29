package p962ta;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ta.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40263a extends Drawable {

    /* renamed from: i */
    public static final String f146572i = "tag_new_book";

    /* renamed from: j */
    public static final String f146573j = "a";

    /* renamed from: c */
    public Bitmap f146576c;

    /* renamed from: d */
    public boolean f146577d;

    /* renamed from: e */
    public boolean f146578e;

    /* renamed from: f */
    public boolean f146579f;

    /* renamed from: h */
    public Context f146581h;

    /* renamed from: a */
    public int f146574a = 140;

    /* renamed from: b */
    public int f146575b = 100;

    /* renamed from: g */
    public boolean f146580g = false;

    public C40263a(boolean isOnLastReadedShelf, Bitmap cover) {
        this.f146577d = isOnLastReadedShelf;
        this.f146576c = cover;
    }

    /* renamed from: c */
    public final void m163457c(Canvas canvas, int startX, int startY, int width, int height, Paint mPaint) {
        mPaint.setColor(Color.rgb(0, 0, 0));
        mPaint.setAlpha(128);
        canvas.drawRect(new Rect(startX, startY, width, height), mPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    /* renamed from: b */
    public final void m163456b(Canvas canvas) {
        Bitmap bitmap = this.f146576c;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.drawBitmap(this.f146576c, (Rect) null, getBounds(), (Paint) null);
    }

    /* renamed from: d */
    public final void m163458d(Canvas canvas, int startX, int startY, int width, int height, Paint mPaint) {
        if (this.f146580g) {
            mPaint.setColor(1207959552);
            canvas.drawRect(new Rect(startX, startY, width, height), mPaint);
        }
    }

    /* renamed from: e */
    public final void m163459e(Canvas canvas, int startX, int startY, int width, int height, Paint mPaint) {
        mPaint.setColor(-6316129);
        float f11 = startX - 5;
        float f12 = startY - 6;
        float f13 = width - 1;
        canvas.drawLine(f11, f12, f13, f12, mPaint);
        mPaint.setColor(-1579033);
        float f14 = startX - 4;
        float f15 = startY - 5;
        float f16 = width - 2;
        canvas.drawLine(f14, f15, f16, f15, mPaint);
        mPaint.setColor(-4079167);
        float f17 = startX - 3;
        float f18 = startY - 4;
        canvas.drawLine(f17, f18, f16, f18, mPaint);
        mPaint.setColor(-1579033);
        float f19 = startX - 2;
        float f21 = startY - 3;
        canvas.drawLine(f19, f21, f16, f21, mPaint);
        mPaint.setColor(-4079167);
        float f22 = startX - 1;
        float f23 = startY - 2;
        canvas.drawLine(f22, f23, f13, f23, mPaint);
        mPaint.setColor(-1579033);
        float f24 = startY - 1;
        canvas.drawLine(startX, f24, width, f24, mPaint);
        mPaint.setColor(-14606047);
        canvas.drawLine(f11, f12, f11, height - 12, mPaint);
        canvas.drawLine(f14, f15, f14, height - 11, mPaint);
        canvas.drawLine(f17, f18, f17, height - 10, mPaint);
        canvas.drawLine(f19, f21, f19, height - 9, mPaint);
        canvas.drawLine(f22, f23, f22, height - 8, mPaint);
    }

    /* renamed from: f */
    public boolean m163460f() {
        return this.f146578e;
    }

    /* renamed from: g */
    public boolean m163461g() {
        return this.f146579f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f146574a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f146575b;
    }

    /* renamed from: h */
    public void m163462h(Bitmap cover) {
        this.f146576c = cover;
    }

    /* renamed from: i */
    public void m163463i(boolean isForeground) {
        this.f146580g = isForeground;
        invalidateSelf();
    }

    /* renamed from: j */
    public void m163464j(boolean isDownloading) {
        this.f146578e = isDownloading;
        invalidateSelf();
    }

    /* renamed from: k */
    public void m163465k(boolean isReaded) {
        this.f146577d = isReaded;
    }

    /* renamed from: l */
    public void m163466l(boolean b11) {
        this.f146579f = b11;
        invalidateSelf();
    }

    /* renamed from: a */
    public final void m163455a(Canvas canvas, int startX, int width, int height, Paint mPaint) {
        mPaint.setColor(-578781056);
        canvas.drawOval(new RectF(startX, height - 8, width, height), mPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        m163456b(canvas);
        m163458d(canvas, 0, 0, iWidth, iHeight, new Paint(1));
    }

    public C40263a(Context mContext) {
        this.f146581h = mContext;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter cf2) {
    }
}
