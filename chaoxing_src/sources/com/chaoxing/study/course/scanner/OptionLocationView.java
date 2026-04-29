package com.chaoxing.study.course.scanner;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.cxscan.Code;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OptionLocationView extends View {

    /* renamed from: a */
    public final List<Option> f93479a;

    /* renamed from: b */
    public final OrientationEventListener f93480b;

    /* renamed from: c */
    public int f93481c;

    /* renamed from: d */
    public final Paint f93482d;

    /* renamed from: e */
    public final float f93483e;

    /* renamed from: f */
    public final float f93484f;

    /* renamed from: g */
    public final Paint f93485g;

    /* renamed from: h */
    public final float f93486h;

    /* renamed from: i */
    public final float f93487i;

    /* renamed from: j */
    public final TextPaint f93488j;

    /* renamed from: k */
    public final Rect f93489k;

    /* renamed from: l */
    public final Rect f93490l;

    /* renamed from: m */
    public int f93491m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.course.scanner.OptionLocationView$a */
    public class C24550a extends OrientationEventListener {
        public C24550a(Context context) {
            super(context);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i11) {
            int i12 = (i11 < 45 || i11 >= 135) ? (i11 < 135 || i11 >= 225) ? (i11 < 225 || i11 >= 315) ? 0 : 90 : 180 : 270;
            if (i12 != OptionLocationView.this.f93481c) {
                OptionLocationView.this.f93481c = i12;
            }
        }
    }

    public OptionLocationView(Context context) {
        this(context, null);
    }

    public OptionLocationView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int getScreenOrientation() {
        if (this.f93491m == -1) {
            int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
            this.f93491m = rotation == 1 ? 90 : rotation == 2 ? 180 : rotation == 3 ? 270 : 0;
        }
        return this.f93491m;
    }

    /* renamed from: c */
    public void m100428c() {
        this.f93479a.clear();
        invalidate();
    }

    /* renamed from: d */
    public final void m100429d(Canvas canvas, Option option, float f11, float f12) {
        this.f93485g.setColor(option.isCorrectOption ? -16730002 : -50384);
        String str = option.name;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        this.f93488j.getTextBounds(str2, 0, str2.length(), this.f93490l);
        int iWidth = this.f93490l.width();
        int iHeight = this.f93490l.height();
        float f13 = (this.f93483e * 2.0f) + (this.f93486h * 2.0f) + this.f93487i + iWidth;
        float f14 = iHeight;
        float f15 = ((this.f93484f * 2.0f) + f14) / 2.0f;
        float f16 = f13 / 2.0f;
        float f17 = f11 - f16;
        canvas.drawRoundRect(f17, f12 - f15, f11 + f16, f12 + f15, f15, f15, this.f93482d);
        float f18 = this.f93483e + f17;
        float f19 = this.f93486h;
        canvas.drawCircle(f18 + f19, f12, f19, this.f93485g);
        canvas.drawText(str2, f17 + this.f93483e + this.f93486h + this.f93487i, ((f14 / 2.0f) + f12) - (f14 / 8.0f), this.f93488j);
    }

    /* renamed from: e */
    public final boolean m100430e() {
        if (this.f93481c == 270 && getScreenOrientation() == 90) {
            return true;
        }
        return this.f93481c == 90 && getScreenOrientation() == 270;
    }

    public void setOptionList(List<Option> list) {
        this.f93479a.clear();
        if (list != null) {
            this.f93479a.addAll(list);
        }
        invalidate();
    }

    public OptionLocationView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f93480b.enable();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f93480b.disable();
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            for (Option option : this.f93479a) {
                Code code = option.code;
                float f11 = width;
                float f12 = f11 / code.imageWidth;
                Rect rect = this.f93489k;
                Rect rect2 = code.rect;
                rect.left = (int) (rect2.left * f12);
                rect.top = (int) (rect2.top * f12);
                rect.right = (int) (rect2.right * f12);
                rect.bottom = (int) (rect2.bottom * f12);
                float fCenterX = rect.centerX();
                float fCenterY = this.f93489k.centerY();
                int screenOrientation = ((this.f93481c - getScreenOrientation()) + 360) % 360;
                if (m100430e()) {
                    screenOrientation = (screenOrientation + 180) % 360;
                }
                if (screenOrientation == 90) {
                    canvas.save();
                    canvas.translate(f11, 0.0f);
                    canvas.rotate(screenOrientation, 0.0f, 0.0f);
                    m100429d(canvas, option, fCenterY, f11 - fCenterX);
                    canvas.restore();
                } else if (screenOrientation == 180) {
                    canvas.save();
                    float f13 = height;
                    canvas.translate(f11, f13);
                    canvas.rotate(screenOrientation, 0.0f, 0.0f);
                    m100429d(canvas, option, f11 - fCenterX, f13 - fCenterY);
                    canvas.restore();
                } else if (screenOrientation == 270) {
                    canvas.save();
                    float f14 = height;
                    canvas.translate(0.0f, f14);
                    canvas.rotate(screenOrientation, 0.0f, 0.0f);
                    m100429d(canvas, option, f14 - fCenterY, fCenterX);
                    canvas.restore();
                } else {
                    m100429d(canvas, option, fCenterX, fCenterY);
                }
            }
        }
    }

    public OptionLocationView(Context context, @Nullable AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f93479a = new ArrayList();
        Paint paint = new Paint();
        this.f93482d = paint;
        Paint paint2 = new Paint();
        this.f93485g = paint2;
        TextPaint textPaint = new TextPaint();
        this.f93488j = textPaint;
        this.f93489k = new Rect();
        this.f93490l = new Rect();
        this.f93491m = -1;
        this.f93481c = getScreenOrientation();
        this.f93480b = new C24550a(context);
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint.setStyle(style);
        paint.setColor(-872415232);
        this.f93483e = TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics());
        this.f93484f = TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics());
        paint2.setAntiAlias(true);
        paint2.setColor(-16730002);
        paint2.setStyle(style);
        this.f93486h = TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics());
        this.f93487i = TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics());
        textPaint.setAntiAlias(true);
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setColor(-1);
        textPaint.setTextSize(TypedValue.applyDimension(1, 13.0f, getResources().getDisplayMetrics()));
    }
}
