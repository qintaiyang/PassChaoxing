package p048bl;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.C8104e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bl.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2992a {

    /* renamed from: e */
    public static C2992a f3194e;

    /* renamed from: a */
    public String f3195a = "";

    /* renamed from: b */
    public int f3196b = 335544320;

    /* renamed from: c */
    public float f3197c = 15.0f;

    /* renamed from: d */
    public float f3198d = -45.0f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bl.a$b */
    public class b extends Drawable {

        /* renamed from: a */
        public Paint f3199a;

        /* renamed from: b */
        public String f3200b;

        /* renamed from: c */
        public int f3201c;

        /* renamed from: d */
        public float f3202d;

        /* renamed from: e */
        public float f3203e;

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        public b() {
            this.f3199a = new TextPaint();
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            int i11 = getBounds().right;
            int i12 = getBounds().bottom;
            int iSqrt = (int) Math.sqrt((i11 * i11) + (i12 * i12));
            this.f3199a.setColor(this.f3201c);
            this.f3199a.setTextSize(C6514d.m23595d(C8104e.m30969l().m30979m(), this.f3202d));
            this.f3199a.setAntiAlias(true);
            this.f3199a.setStyle(Paint.Style.STROKE);
            this.f3199a.setStrokeWidth(2.0f);
            float fMeasureText = this.f3199a.measureText(this.f3200b);
            int i13 = 0;
            canvas.drawColor(0);
            canvas.rotate(this.f3203e);
            int i14 = iSqrt / 6;
            int i15 = i14;
            while (i15 <= iSqrt) {
                float f11 = -i11;
                int i16 = i13 + 1;
                float f12 = (i13 % 2) * fMeasureText;
                while (true) {
                    f11 += f12;
                    if (f11 < i11) {
                        canvas.drawText(this.f3200b, f11, i15, this.f3199a);
                        f12 = fMeasureText * 2.0f;
                    }
                }
                i15 += i14;
                i13 = i16;
            }
            canvas.save();
            canvas.restore();
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(@IntRange(from = 0, m970to = 255) int alpha) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }
    }

    /* renamed from: a */
    public static C2992a m4509a() {
        if (f3194e == null) {
            synchronized (C2992a.class) {
                f3194e = new C2992a();
            }
        }
        return f3194e;
    }

    /* renamed from: b */
    public C2992a m4510b(float degrees) {
        this.f3198d = degrees;
        return f3194e;
    }

    /* renamed from: c */
    public C2992a m4511c(String text) {
        this.f3195a = text;
        return f3194e;
    }

    /* renamed from: d */
    public C2992a m4512d(int color) {
        this.f3196b = color;
        return f3194e;
    }

    /* renamed from: e */
    public C2992a m4513e(float size) {
        this.f3197c = size;
        return f3194e;
    }

    /* renamed from: f */
    public void m4514f(ViewGroup viewGroup) {
        m4515g(viewGroup, this.f3195a);
    }

    /* renamed from: g */
    public void m4515g(ViewGroup viewGroup, String text) {
        b bVar = new b();
        bVar.f3200b = text;
        bVar.f3201c = this.f3196b;
        bVar.f3202d = this.f3197c;
        bVar.f3203e = this.f3198d;
        View frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setBackground(bVar);
        viewGroup.addView(frameLayout);
    }
}
