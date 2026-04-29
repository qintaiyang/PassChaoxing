package p962ta;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ta.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40265c extends Drawable {

    /* renamed from: b */
    public boolean f146593b;

    /* renamed from: d */
    public String f146595d;

    /* renamed from: e */
    public String f146596e;

    /* renamed from: f */
    public Bitmap f146597f;

    /* renamed from: i */
    public Context f146600i;

    /* renamed from: j */
    public boolean f146601j;

    /* renamed from: a */
    public boolean f146592a = false;

    /* renamed from: c */
    public Paint f146594c = new Paint(1);

    /* renamed from: g */
    public int f146598g = InterfaceC32369r.f125237r1;

    /* renamed from: h */
    public int f146599h = 200;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    /* renamed from: a */
    public boolean m163471a() {
        return this.f146592a;
    }

    /* renamed from: b */
    public void m163472b(String title, String author, Bitmap bitmap) {
        this.f146595d = title;
        this.f146596e = author;
        this.f146597f = bitmap;
    }

    /* renamed from: c */
    public void m163473c(boolean isDownloading) {
        this.f146592a = isDownloading;
    }

    /* renamed from: d */
    public void m163474d(boolean isPaused) {
        this.f146601j = isPaused;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.drawBitmap(this.f146597f, 5.0f, 35.0f, this.f146594c);
        this.f146594c.setColor(Color.rgb(28, 84, 133));
        this.f146594c.setAlpha(218);
        if (this.f146593b) {
            canvas.drawRect(new Rect(5, 110, 185, 150), this.f146594c);
            this.f146594c.setColor(Color.rgb(255, 255, 255));
            this.f146594c.setTextSize(20.0f);
            canvas.drawText("最近观看", 60.0f, 138.0f, this.f146594c);
            return;
        }
        if (this.f146592a || this.f146601j) {
            canvas.drawRect(new Rect(5, 35, 185, 150), this.f146594c);
            this.f146594c.setColor(Color.rgb(255, 255, 255));
            this.f146594c.setTextSize(20.0f);
            if (this.f146592a) {
                canvas.drawText("正在载入....", 50.0f, 100.0f, this.f146594c);
            } else {
                canvas.drawText("暂停....", 50.0f, 100.0f, this.f146594c);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f146598g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f146599h;
    }

    public C40265c(Context context, boolean onLastReadedShelf) {
        this.f146593b = false;
        this.f146600i = context;
        this.f146593b = onLastReadedShelf;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter cf2) {
    }
}
