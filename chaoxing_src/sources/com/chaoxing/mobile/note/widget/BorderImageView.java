package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class BorderImageView extends AppCompatImageView {

    /* renamed from: d */
    public static Bitmap f68249d;

    /* renamed from: a */
    public Paint f68250a;

    /* renamed from: b */
    public int f68251b;

    /* renamed from: c */
    public boolean f68252c;

    public BorderImageView(Context context) {
        this(context, null);
    }

    public BorderImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m74031a();
    }

    /* renamed from: a */
    private void m74031a() {
        Paint paint = new Paint(1);
        this.f68250a = paint;
        paint.setColor(Color.parseColor("#d9d9d9"));
        this.f68250a.setStrokeWidth(1.0f);
        this.f68250a.setStyle(Paint.Style.STROKE);
        this.f68251b = 1;
    }

    public void setGif(boolean gif) {
        this.f68252c = gif;
    }

    static {
        Drawable drawable = ContextCompat.getDrawable(C6759c.m24570a(), C8207R.drawable.icon_gif_log);
        f68249d = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(f68249d);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmap;
        super.onDraw(canvas);
        int i11 = this.f68251b;
        canvas.drawRect(i11, i11, getWidth() - this.f68251b, getHeight() - this.f68251b, this.f68250a);
        if (this.f68252c && (bitmap = f68249d) != null) {
            canvas.drawBitmap(bitmap, (getWidth() - f68249d.getWidth()) - C6514d.m23592a(getContext(), 4.0f), (getHeight() - f68249d.getHeight()) - C6514d.m23592a(getContext(), 4.0f), this.f68250a);
        }
    }
}
