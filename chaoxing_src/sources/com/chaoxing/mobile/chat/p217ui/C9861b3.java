package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.chat.ui.b3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9861b3 extends Drawable {

    /* renamed from: a */
    public Paint f32974a;

    /* renamed from: b */
    public Context f32975b;

    /* renamed from: c */
    public Bitmap f32976c;

    /* renamed from: d */
    public String f32977d;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    /* renamed from: a */
    public final void m37948a() {
        Paint paint = new Paint(1);
        this.f32974a = paint;
        paint.setColor(-1);
        this.f32974a.setStyle(Paint.Style.FILL);
        this.f32974a.setTypeface(Typeface.createFromAsset(this.f32975b.getAssets(), "font/FZZZHUNHJW.TTF"));
        this.f32976c = NBSBitmapFactoryInstrumentation.decodeResource(this.f32975b.getResources(), C8207R.drawable.ic_group_chat_bg);
    }

    /* renamed from: b */
    public final int m37949b(Context context, float sp2) {
        return context == null ? (int) sp2 : (int) ((sp2 * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        canvas.drawBitmap(this.f32976c, 0.0f, 0.0f, new Paint());
        int width = this.f32976c.getWidth();
        int height = this.f32976c.getHeight();
        canvas.translate(width / 2, height / 2);
        int length = this.f32977d.length();
        if (length == 1 || length == 2) {
            this.f32974a.setTextSize(m37949b(this.f32975b, 14.0f));
            canvas.drawText(this.f32977d, (-this.f32974a.measureText(this.f32977d)) / 2.0f, Math.abs(this.f32974a.ascent() + this.f32974a.descent()) / 2.0f, this.f32974a);
            return;
        }
        if (length == 3) {
            this.f32974a.setTextSize(m37949b(this.f32975b, 11.0f));
            canvas.drawText(this.f32977d, (-this.f32974a.measureText(this.f32977d)) / 2.0f, Math.abs(this.f32974a.ascent() + this.f32974a.descent()) / 2.0f, this.f32974a);
            return;
        }
        if (length != 4) {
            Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(this.f32975b.getResources(), C8207R.drawable.resource_course_logo);
            this.f32976c = bitmapDecodeResource;
            canvas.drawBitmap(bitmapDecodeResource, (-width) / 2, (-height) / 2, new Paint());
            return;
        }
        this.f32974a.setTextSize(m37949b(this.f32975b, 12.5f));
        String strSubstring = this.f32977d.substring(0, 2);
        String strSubstring2 = this.f32977d.substring(2);
        float fM37949b = (-this.f32974a.descent()) + m37949b(this.f32975b, 1.0f);
        canvas.drawText(this.f32977d.substring(0, 2), (-this.f32974a.measureText(strSubstring)) / 2.0f, fM37949b, this.f32974a);
        canvas.drawText(this.f32977d.substring(2), (-this.f32974a.measureText(strSubstring2)) / 2.0f, fM37949b + this.f32974a.getFontSpacing(), this.f32974a);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f32976c.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f32976c.getWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.f32974a.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f32974a.setColorFilter(colorFilter);
    }

    public C9861b3(Context context, String text) {
        this.f32975b = context;
        this.f32977d = text == null ? "" : text;
        m37948a();
    }
}
