package com.chaoxing.imageeditlibrary.watermark.p214ui.sticker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.StickerConfig;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import p1046wc.AbstractC41184a;
import tc.C40275f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.sticker.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7597h extends AbstractC7591b {

    /* renamed from: u */
    public static final String f24488u = "点击输入文字";

    /* renamed from: n */
    public String f24489n;

    /* renamed from: o */
    public String f24490o;

    /* renamed from: p */
    public List<a> f24491p;

    /* renamed from: q */
    public int f24492q;

    /* renamed from: r */
    public int f24493r;

    /* renamed from: s */
    public int f24494s;

    /* renamed from: t */
    public float f24495t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.sticker.h$a */
    public static class a {

        /* renamed from: a */
        public String f24496a;

        /* renamed from: b */
        public float f24497b;
    }

    /* renamed from: m */
    public static StaticLayout m28567m(int i11, String str, TextPaint textPaint) {
        if (Build.VERSION.SDK_INT < 23) {
            return new StaticLayout(str, textPaint, i11, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, i11);
        builderObtain.setAlignment(Layout.Alignment.ALIGN_NORMAL);
        builderObtain.setIncludePad(true);
        builderObtain.setLineSpacing(0.0f, 1.0f);
        return builderObtain.build();
    }

    /* renamed from: q */
    private void m28568q() {
        int width = AbstractC7591b.f24468l.getWidth() >> 1;
        int height = AbstractC7591b.f24468l.getHeight() >> 1;
        RectF rectF = this.f24477h;
        RectF rectF2 = this.f24475f;
        float f11 = width;
        float f12 = height;
        rectF.offsetTo(rectF2.left - f11, rectF2.top - f12);
        RectF rectF3 = this.f24478i;
        RectF rectF4 = this.f24475f;
        rectF3.offsetTo(rectF4.left - f11, rectF4.top - f12);
        int width2 = AbstractC7591b.f24469m.getWidth() >> 1;
        int height2 = AbstractC7591b.f24469m.getHeight() >> 1;
        RectF rectF5 = this.f24479j;
        RectF rectF6 = this.f24475f;
        float f13 = width2;
        float f14 = height2;
        rectF5.offsetTo(rectF6.right - f13, rectF6.bottom - f14);
        RectF rectF7 = this.f24480k;
        RectF rectF8 = this.f24475f;
        rectF7.offsetTo(rectF8.right - f13, rectF8.bottom - f14);
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: a */
    public int mo28550a() {
        return (int) this.f24475f.height();
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: b */
    public int mo28551b() {
        return (int) this.f24475f.width();
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: c */
    public AbstractC7591b mo28552c(float f11, float f12) {
        C7597h c7597h = new C7597h(this.f24470a, this.f24471b, this.f24489n);
        c7597h.f24490o = this.f24490o;
        c7597h.f24491p = this.f24491p;
        c7597h.f24492q = this.f24492q;
        c7597h.f24475f = new RectF(this.f24475f);
        c7597h.f24472c = new RectF(this.f24472c);
        c7597h.f24495t = this.f24495t;
        c7597h.f24473d = this.f24473d;
        c7597h.f24474e = this.f24474e;
        c7597h.f24476g = false;
        c7597h.mo28558i(f11, f12);
        return c7597h;
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: e */
    public float mo28554e() {
        StickerConfig stickerConfig = this.f24471b;
        return Float.parseFloat(String.format("%.2f", Float.valueOf((stickerConfig != null ? stickerConfig.m28505h() : 1.0f) * this.f24495t)));
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: f */
    public int mo28555f() {
        return (int) this.f24472c.height();
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: h */
    public void mo28557h(float f11, float f12) {
        RectF rectF = this.f24475f;
        float f13 = f11 - rectF.left;
        float f14 = f12 - rectF.top;
        rectF.offsetTo(f11, f12);
        this.f24472c.offset(f13, f14);
        m28568q();
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: i */
    public void mo28558i(float f11, float f12) {
        RectF rectF = this.f24472c;
        float f13 = f11 - rectF.left;
        float f14 = f12 - rectF.top;
        rectF.offsetTo(f11, f12);
        this.f24475f.offset(f13, f14);
        m28568q();
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: j */
    public void mo28559j(float f11, float f12, C7593d c7593d) {
        float fCenterX = this.f24472c.centerX();
        float fCenterY = this.f24472c.centerY();
        float fCenterX2 = this.f24480k.centerX();
        float fCenterY2 = this.f24480k.centerY();
        float f13 = f11 + fCenterX2;
        float f14 = f12 + fCenterY2;
        float f15 = fCenterX2 - fCenterX;
        float f16 = fCenterY2 - fCenterY;
        float f17 = f13 - fCenterX;
        float f18 = f14 - fCenterY;
        float fSqrt = ((float) Math.sqrt((f17 * f17) + (f18 * f18))) / ((float) Math.sqrt((f15 * f15) + (f16 * f16)));
        if ((this.f24472c.width() * fSqrt) / this.f24473d < 0.15f) {
            return;
        }
        if ((mo28561l() >= c7593d.f24484a || mo28555f() >= c7593d.f24485b) && fSqrt > 1.0f) {
            return;
        }
        if (fSqrt > 1.0f) {
            float fMo28551b = mo28551b() * fSqrt;
            float fMo28550a = mo28550a() * fSqrt;
            float f19 = c7593d.f24486c;
            if (fMo28551b >= f19 || fMo28550a >= c7593d.f24487d) {
                fSqrt = Math.min(f19 / mo28551b(), c7593d.f24487d / mo28550a());
            }
        }
        this.f24495t *= fSqrt;
        C40275f.m163542d(this.f24472c, fSqrt);
        C40275f.m163542d(this.f24475f, fSqrt);
        m28568q();
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: k */
    public void mo28560k(float f11, float f12) {
        this.f24472c.offset(f11, f12);
        this.f24475f.offset(f11, f12);
        this.f24477h.offset(f11, f12);
        this.f24479j.offset(f11, f12);
        this.f24480k.offset(f11, f12);
        this.f24478i.offset(f11, f12);
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: l */
    public int mo28561l() {
        return (int) this.f24472c.width();
    }

    /* renamed from: n */
    public String m28569n() {
        return C33960f.m137127c(this.f24489n) ? "" : this.f24490o;
    }

    @Deprecated
    /* renamed from: o */
    public void m28570o(TextPaint textPaint) {
        String str = C33960f.m137137m(this.f24489n) ? this.f24489n : f24488u;
        StaticLayout staticLayoutM28567m = m28567m(this.f24493r, str, textPaint);
        int lineCount = staticLayoutM28567m.getLineCount();
        this.f24491p = new ArrayList();
        int iMax = 0;
        int lineBottom = 0;
        for (int i11 = 0; i11 < lineCount && staticLayoutM28567m.getLineBottom(i11) <= this.f24494s; i11++) {
            int lineStart = staticLayoutM28567m.getLineStart(i11);
            int lineEnd = staticLayoutM28567m.getLineEnd(i11);
            a aVar = new a();
            aVar.f24496a = str.substring(lineStart, lineEnd);
            aVar.f24497b = staticLayoutM28567m.getLineBaseline(i11);
            this.f24491p.add(aVar);
            iMax = (int) Math.max(textPaint.measureText(aVar.f24496a), iMax);
            lineBottom = staticLayoutM28567m.getLineBottom(i11);
        }
        this.f24492q = this.f24491p.size();
        float f11 = iMax;
        RectF rectF = new RectF(0.0f, 0.0f, f11, lineBottom);
        this.f24472c = rectF;
        this.f24473d = rectF.width();
        this.f24474e = this.f24472c.height();
        this.f24475f = new RectF(this.f24472c);
        float fM23592a = C6514d.m23592a(this.f24470a, 15.0f);
        float fM23592a2 = C6514d.m23592a(this.f24470a, 10.0f);
        float f12 = ((this.f24493r + (fM23592a * 2.0f)) - f11) / 2.0f;
        RectF rectF2 = this.f24475f;
        rectF2.left -= f12;
        rectF2.right += f12;
        rectF2.top -= fM23592a2;
        rectF2.bottom += fM23592a2;
    }

    /* renamed from: p */
    public void m28571p(TextPaint textPaint) {
        String strReplaceAll = (C33960f.m137137m(this.f24489n) ? this.f24489n : f24488u).replaceAll("\\n", "");
        int length = strReplaceAll.length();
        int i11 = 1;
        while (i11 <= length && textPaint.measureText(strReplaceAll, 0, i11) <= this.f24493r) {
            i11++;
        }
        String strSubstring = strReplaceAll.substring(0, Math.min(i11, length));
        textPaint.getTextBounds(strSubstring, 0, strSubstring.length(), new Rect());
        this.f24472c = new RectF(0.0f, 0.0f, textPaint.measureText(strSubstring), r1.height());
        a aVar = new a();
        aVar.f24496a = strSubstring;
        RectF rectF = this.f24472c;
        aVar.f24497b = rectF.top + (rectF.height() / 2.0f) + ((Math.abs(textPaint.ascent()) - textPaint.descent()) / 2.0f);
        this.f24490o = strSubstring;
        ArrayList arrayList = new ArrayList();
        this.f24491p = arrayList;
        arrayList.add(aVar);
        this.f24492q = this.f24491p.size();
        this.f24473d = this.f24472c.width();
        this.f24474e = this.f24472c.height();
        this.f24475f = new RectF(this.f24472c);
        float fM23592a = C6514d.m23592a(this.f24470a, 15.0f);
        float fM23592a2 = C6514d.m23592a(this.f24470a, 10.0f);
        RectF rectF2 = this.f24475f;
        rectF2.left -= fM23592a;
        rectF2.right += fM23592a;
        rectF2.top -= fM23592a2;
        rectF2.bottom += fM23592a2;
    }

    public C7597h(Context context, StickerConfig stickerConfig, String str) {
        super(context, stickerConfig);
        this.f24490o = "";
        this.f24492q = 1;
        this.f24495t = 1.0f;
        this.f24489n = str;
        this.f24493r = Math.max(stickerConfig.m28510m(), 0);
        this.f24494s = Math.max(stickerConfig.m28509l(), 0);
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: d */
    public void mo28553d(Canvas canvas, AbstractC41184a abstractC41184a, boolean z11) {
        canvas.save();
        StickerConfig stickerConfig = this.f24471b;
        if (stickerConfig != null && stickerConfig.m28512o() && this.f24471b.m28502e() == StickerConfig.FormatMode.oblique && (!this.f24471b.m28513p() || !this.f24471b.m28514q())) {
            canvas.rotate(45.0f, this.f24475f.centerX(), this.f24475f.centerY());
        }
        if (this.f24476g && z11) {
            canvas.drawRect(this.f24475f, abstractC41184a.m166568b());
        }
        canvas.save();
        float f11 = this.f24495t;
        canvas.scale(f11, f11);
        List<a> list = this.f24491p;
        if (list != null) {
            for (a aVar : list) {
                String str = aVar.f24496a;
                RectF rectF = this.f24472c;
                float f12 = rectF.left;
                float f13 = this.f24495t;
                canvas.drawText(str, f12 / f13, (rectF.top + (aVar.f24497b * f13)) / f13, abstractC41184a.m166569c());
            }
        }
        canvas.restore();
        if (this.f24476g && z11) {
            canvas.drawBitmap(AbstractC7591b.f24469m, (Rect) null, this.f24479j, (Paint) null);
        }
        canvas.restore();
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: g */
    public void mo28556g() {
    }
}
