package master.flame.danmaku.danmaku.model.android;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.HashMap;
import java.util.Map;
import l70.AbstractC37394d;
import master.flame.danmaku.danmaku.model.android.C37714a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: master.flame.danmaku.danmaku.model.android.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37716c extends AbstractC37715b {

    /* renamed from: b */
    public static final Map<Float, Float> f139058b = new HashMap();

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC37715b
    /* renamed from: e */
    public void mo102398e(AbstractC37394d abstractC37394d, TextPaint textPaint, boolean z11) {
        float fMax = 0.0f;
        Float fValueOf = Float.valueOf(0.0f);
        if (abstractC37394d.f137999d == null) {
            CharSequence charSequence = abstractC37394d.f137998c;
            if (charSequence != null) {
                fMax = textPaint.measureText(charSequence.toString());
                fValueOf = m155125l(abstractC37394d, textPaint);
            }
            abstractC37394d.f138011p = fMax;
            abstractC37394d.f138012q = fValueOf.floatValue();
            return;
        }
        Float fM155125l = m155125l(abstractC37394d, textPaint);
        for (String str : abstractC37394d.f137999d) {
            if (str.length() > 0) {
                fMax = Math.max(textPaint.measureText(str), fMax);
            }
        }
        abstractC37394d.f138011p = fMax;
        abstractC37394d.f138012q = abstractC37394d.f137999d.length * fM155125l.floatValue();
    }

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC37715b
    /* renamed from: b */
    public void mo154832b() {
        f139058b.clear();
    }

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC37715b
    /* renamed from: d */
    public void mo155120d(AbstractC37394d abstractC37394d, Canvas canvas, float f11, float f12, boolean z11, C37714a.a aVar) {
        float f13;
        float f14;
        float f15;
        int i11 = abstractC37394d.f138009n;
        float f16 = f11 + i11;
        float f17 = f12 + i11;
        if (abstractC37394d.f138008m != 0) {
            f16 += 4.0f;
            f17 += 4.0f;
        }
        float f18 = f17;
        float f19 = f16;
        aVar.m155106j(z11);
        TextPaint textPaintM155108l = aVar.m155108l(abstractC37394d, z11);
        mo102400i(abstractC37394d, canvas, f11, f12);
        String[] strArr = abstractC37394d.f137999d;
        if (strArr == null) {
            if (aVar.m155111o(abstractC37394d)) {
                aVar.m155103g(abstractC37394d, textPaintM155108l, true);
                float fAscent = f18 - textPaintM155108l.ascent();
                if (aVar.f139049s) {
                    float f21 = aVar.f139041k + f19;
                    fAscent += aVar.f139042l;
                    f13 = f21;
                } else {
                    f13 = f19;
                }
                mo102401j(abstractC37394d, null, canvas, f13, fAscent, textPaintM155108l);
            }
            aVar.m155103g(abstractC37394d, textPaintM155108l, false);
            mo154833k(abstractC37394d, null, canvas, f19, f18 - textPaintM155108l.ascent(), textPaintM155108l, z11);
        } else if (strArr.length == 1) {
            if (aVar.m155111o(abstractC37394d)) {
                aVar.m155103g(abstractC37394d, textPaintM155108l, true);
                float fAscent2 = f18 - textPaintM155108l.ascent();
                if (aVar.f139049s) {
                    float f22 = aVar.f139041k + f19;
                    fAscent2 += aVar.f139042l;
                    f15 = f22;
                } else {
                    f15 = f19;
                }
                mo102401j(abstractC37394d, strArr[0], canvas, f15, fAscent2, textPaintM155108l);
            }
            aVar.m155103g(abstractC37394d, textPaintM155108l, false);
            mo154833k(abstractC37394d, strArr[0], canvas, f19, f18 - textPaintM155108l.ascent(), textPaintM155108l, z11);
        } else {
            float length = (abstractC37394d.f138012q - (abstractC37394d.f138009n * 2)) / strArr.length;
            for (int i12 = 0; i12 < strArr.length; i12++) {
                String str = strArr[i12];
                if (str != null && str.length() != 0) {
                    if (aVar.m155111o(abstractC37394d)) {
                        aVar.m155103g(abstractC37394d, textPaintM155108l, true);
                        float fAscent3 = ((i12 * length) + f18) - textPaintM155108l.ascent();
                        if (aVar.f139049s) {
                            float f23 = aVar.f139041k + f19;
                            fAscent3 += aVar.f139042l;
                            f14 = f23;
                        } else {
                            f14 = f19;
                        }
                        mo102401j(abstractC37394d, strArr[i12], canvas, f14, fAscent3, textPaintM155108l);
                    }
                    aVar.m155103g(abstractC37394d, textPaintM155108l, false);
                    mo154833k(abstractC37394d, strArr[i12], canvas, f19, ((i12 * length) + f18) - textPaintM155108l.ascent(), textPaintM155108l, z11);
                }
            }
        }
        if (abstractC37394d.f138006k != 0) {
            Paint paintM155110n = aVar.m155110n(abstractC37394d);
            float f24 = (f12 + abstractC37394d.f138012q) - aVar.f139038h;
            canvas.drawLine(f11, f24, f11 + abstractC37394d.f138011p, f24, paintM155110n);
        }
        if (abstractC37394d.f138008m != 0) {
            canvas.drawRect(f11, f12, f11 + abstractC37394d.f138011p, f12 + abstractC37394d.f138012q, aVar.m155107k(abstractC37394d));
        }
    }

    /* renamed from: j */
    public void mo102401j(AbstractC37394d abstractC37394d, String str, Canvas canvas, float f11, float f12, Paint paint) {
        if (str != null) {
            canvas.drawText(str, f11, f12, paint);
        } else {
            canvas.drawText(abstractC37394d.f137998c.toString(), f11, f12, paint);
        }
    }

    /* renamed from: k */
    public void mo154833k(AbstractC37394d abstractC37394d, String str, Canvas canvas, float f11, float f12, TextPaint textPaint, boolean z11) {
        if (str != null) {
            canvas.drawText(str, f11, f12, textPaint);
        } else {
            canvas.drawText(abstractC37394d.f137998c.toString(), f11, f12, textPaint);
        }
    }

    /* renamed from: l */
    public Float m155125l(AbstractC37394d abstractC37394d, Paint paint) {
        Float fValueOf = Float.valueOf(paint.getTextSize());
        Map<Float, Float> map = f139058b;
        Float f11 = map.get(fValueOf);
        if (f11 == null) {
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            Float fValueOf2 = Float.valueOf((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading);
            map.put(fValueOf, fValueOf2);
            return fValueOf2;
        }
        return f11;
    }

    /* renamed from: i */
    public void mo102400i(AbstractC37394d abstractC37394d, Canvas canvas, float f11, float f12) {
    }
}
