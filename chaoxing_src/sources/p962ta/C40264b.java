package p962ta;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import junit.framework.C35212b;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ta.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40264b extends Drawable {

    /* renamed from: a */
    public boolean f146582a;

    /* renamed from: b */
    public boolean f146583b;

    /* renamed from: c */
    public boolean f146584c;

    /* renamed from: e */
    public String f146586e;

    /* renamed from: f */
    public String f146587f;

    /* renamed from: g */
    public Bitmap f146588g;

    /* renamed from: j */
    public Context f146591j;

    /* renamed from: d */
    public Paint f146585d = new Paint(1);

    /* renamed from: h */
    public int f146589h = InterfaceC32369r.f125237r1;

    /* renamed from: i */
    public int f146590i = InterfaceC32369r.f125169S0;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    /* renamed from: a */
    public boolean m163467a() {
        return this.f146582a;
    }

    /* renamed from: b */
    public void m163468b(String title, String author, Bitmap bitmap) {
        this.f146586e = title;
        this.f146587f = author;
        this.f146588g = bitmap;
    }

    /* renamed from: c */
    public void m163469c(boolean isDownloading) {
        this.f146582a = isDownloading;
    }

    /* renamed from: d */
    public void m163470d(boolean b11) {
        this.f146583b = b11;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f146585d.setColor(-1);
        canvas.drawRect(24, 11, 135.0f, 160.0f, this.f146585d);
        canvas.drawBitmap(this.f146588g, 22, 0.0f, this.f146585d);
        this.f146585d.setColor(-16777216);
        this.f146585d.setTextSize(18.0f);
        int length = this.f146586e.length();
        if (length <= 5) {
            canvas.drawText(this.f146586e, ((5 - length) * 9) + 36, 38.0f, this.f146585d);
        } else if (length <= 5 || length > 10) {
            canvas.drawText(this.f146586e.substring(0, 5), 36, 30.0f, this.f146585d);
            canvas.drawText(this.f146586e.substring(5, 8) + C35212b.f133044f, 54, 48.0f, this.f146585d);
        } else {
            canvas.drawText(this.f146586e.substring(0, 5), 36, 30.0f, this.f146585d);
            canvas.drawText(this.f146586e.substring(5), ((10 - length) * 9) + 36, 48.0f, this.f146585d);
        }
        this.f146585d.setTextSize(12.0f);
        if (this.f146587f.length() <= 3) {
            canvas.drawText(this.f146587f, ((2 - r13) * 6) + 70, 64.0f, this.f146585d);
        } else {
            canvas.drawText(this.f146587f.substring(0, 2) + C35212b.f133044f, 66, 64.0f, this.f146585d);
        }
        if (this.f146584c) {
            this.f146585d.setColor(Color.rgb(28, 84, 133));
            this.f146585d.setAlpha(218);
            canvas.drawRect(new Rect(22, 114, 126, 140), this.f146585d);
            this.f146585d.setColor(Color.rgb(255, 255, 255));
            this.f146585d.setTextSize(16.0f);
            canvas.drawText("最近阅读", 46, 133.0f, this.f146585d);
        }
        if ((this.f146582a || this.f146583b) && !this.f146584c) {
            this.f146585d.setColor(Color.rgb(28, 84, 133));
            this.f146585d.setAlpha(218);
            canvas.drawRect(new Rect(22, 0, 138, 160), this.f146585d);
            this.f146585d.setColor(Color.rgb(255, 255, 255));
            this.f146585d.setTextSize(14.0f);
            if (this.f146582a) {
                canvas.drawText("正在载入....", 50, 105, this.f146585d);
            } else {
                canvas.drawText("暂停....", 50, 105, this.f146585d);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f146589h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f146590i;
    }

    public C40264b(Context context, boolean onLastReadedShelf) {
        this.f146591j = context;
        this.f146584c = onLastReadedShelf;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter cf2) {
    }
}
