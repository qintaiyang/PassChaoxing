package io.noties.markwon.image;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.style.ReplacementSpan;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import j40.AbstractC35048i;
import w30.C41116a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.image.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C34301e extends ReplacementSpan {

    /* renamed from: e */
    public static final int f129796e = 0;

    /* renamed from: f */
    public static final int f129797f = 1;

    /* renamed from: g */
    public static final int f129798g = 2;

    /* renamed from: a */
    public final C41116a f129799a;

    /* renamed from: b */
    public final C34297a f129800b;

    /* renamed from: c */
    public final int f129801c;

    /* renamed from: d */
    public final boolean f129802d;

    /* renamed from: b */
    public static float m137739b(int i11, int i12, @NonNull Paint paint) {
        return (int) ((i11 + ((i12 - i11) / 2)) - (((paint.descent() + paint.ascent()) / 2.0f) + 0.5f));
    }

    @NonNull
    /* renamed from: a */
    public C34297a m137740a() {
        return this.f129800b;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, @IntRange(from = 0) int i11, @IntRange(from = 0) int i12, float f11, int i13, int i14, int i15, @NonNull Paint paint) {
        int iHeight;
        this.f129800b.m137729k(AbstractC35048i.m139091a(canvas, charSequence), paint.getTextSize());
        C34297a c34297a = this.f129800b;
        if (!c34297a.m137727i()) {
            float fM137739b = m137739b(i13, i15, paint);
            if (this.f129802d) {
                this.f129799a.m166226f(paint);
            }
            canvas.drawText(charSequence, i11, i12, f11, fM137739b, paint);
            return;
        }
        int i16 = i15 - c34297a.getBounds().bottom;
        int iSave = canvas.save();
        try {
            int i17 = this.f129801c;
            if (2 != i17) {
                if (1 == i17) {
                    iHeight = paint.getFontMetricsInt().descent;
                }
                canvas.translate(f11, i16);
                c34297a.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            iHeight = ((i15 - i13) - c34297a.getBounds().height()) / 2;
            i16 -= iHeight;
            canvas.translate(f11, i16);
            c34297a.draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th2) {
            canvas.restoreToCount(iSave);
            throw th2;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, @IntRange(from = 0) int i11, @IntRange(from = 0) int i12, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        if (!this.f129800b.m137727i()) {
            if (this.f129802d) {
                this.f129799a.m166226f(paint);
            }
            return (int) (paint.measureText(charSequence, i11, i12) + 0.5f);
        }
        Rect bounds = this.f129800b.getBounds();
        if (fontMetricsInt != null) {
            int i13 = -bounds.bottom;
            fontMetricsInt.ascent = i13;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i13;
            fontMetricsInt.bottom = 0;
        }
        return bounds.right;
    }

    public C34301e(@NonNull C41116a c41116a, @NonNull C34297a c34297a, int i11, boolean z11) {
        this.f129799a = c41116a;
        this.f129800b = c34297a;
        this.f129801c = i11;
        this.f129802d = z11;
    }
}
