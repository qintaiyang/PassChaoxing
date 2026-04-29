package com.chaoxing.imageeditlibrary.watermark.p214ui.sticker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.StickerConfig;
import p1046wc.AbstractC41184a;
import p984uc.C40494a;
import tc.C40275f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.sticker.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7592c extends AbstractC7591b {

    /* renamed from: n */
    public C40494a f24481n;

    /* renamed from: o */
    public Matrix f24482o;

    /* renamed from: p */
    public float f24483p;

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
        C7592c c7592c = new C7592c(this.f24470a, this.f24471b, this.f24481n);
        c7592c.f24482o = new Matrix(this.f24482o);
        c7592c.f24475f = new RectF(this.f24475f);
        c7592c.f24472c = new RectF(this.f24472c);
        c7592c.mo28558i(f11, f12);
        c7592c.f24476g = false;
        return c7592c;
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: e */
    public float mo28554e() {
        float fWidth = this.f24472c.width() / this.f24481n.m164876h();
        StickerConfig stickerConfig = this.f24471b;
        return Float.parseFloat(String.format("%.2f", Float.valueOf(fWidth * (stickerConfig != null ? stickerConfig.m28505h() : 1.0f))));
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: f */
    public int mo28555f() {
        return (int) this.f24472c.height();
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: g */
    public void mo28556g() {
        C40494a c40494a = this.f24481n;
        if (c40494a != null) {
            c40494a.m164871c();
        }
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: h */
    public void mo28557h(float f11, float f12) {
        RectF rectF = this.f24475f;
        float f13 = f11 - rectF.left;
        float f14 = f12 - rectF.top;
        this.f24482o.postTranslate(f13, f14);
        this.f24475f.offsetTo(f11, f12);
        this.f24472c.offset(f13, f14);
        m28563n();
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: i */
    public void mo28558i(float f11, float f12) {
        RectF rectF = this.f24472c;
        float f13 = f11 - rectF.left;
        float f14 = f12 - rectF.top;
        this.f24482o.postTranslate(f13, f14);
        this.f24472c.offsetTo(f11, f12);
        this.f24475f.offset(f13, f14);
        m28563n();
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
                fSqrt = Math.min(f19 / mo28551b(), c7593d.f24486c / mo28550a());
            }
        }
        this.f24482o.postScale(fSqrt, fSqrt, this.f24472c.centerX(), this.f24472c.centerY());
        C40275f.m163542d(this.f24472c, fSqrt);
        C40275f.m163542d(this.f24475f, fSqrt);
        m28563n();
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.AbstractC7591b
    /* renamed from: k */
    public void mo28560k(float f11, float f12) {
        this.f24482o.postTranslate(f11, f12);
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

    /* renamed from: m */
    public final Matrix m28562m() {
        Matrix matrix = new Matrix();
        float f11 = this.f24483p;
        matrix.setScale(f11, f11);
        matrix.postConcat(this.f24482o);
        return matrix;
    }

    /* renamed from: n */
    public final void m28563n() {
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

    public C7592c(Context context, StickerConfig stickerConfig, C40494a c40494a) {
        super(context, stickerConfig);
        this.f24482o = new Matrix();
        this.f24483p = 1.0f;
        this.f24481n = c40494a;
        int iM164877i = c40494a.m164877i();
        float fM28503f = stickerConfig.m28503f() * 1.0f;
        float f11 = iM164877i;
        float fM164870b = c40494a.m164870b();
        this.f24483p = Math.min(fM28503f / f11, fM28503f / fM164870b);
        float f12 = this.f24483p;
        RectF rectF = new RectF(0.0f, 0.0f, f11 * f12, fM164870b * f12);
        this.f24472c = rectF;
        this.f24473d = rectF.width();
        this.f24474e = this.f24472c.height();
        this.f24475f = new RectF(this.f24472c);
        float fM23592a = C6514d.m23592a(this.f24470a, 1.0f);
        RectF rectF2 = this.f24475f;
        rectF2.left -= fM23592a;
        rectF2.right += fM23592a;
        rectF2.top -= fM23592a;
        rectF2.bottom += fM23592a;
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
        canvas.drawBitmap(this.f24481n.m164869a(), m28562m(), abstractC41184a.m166569c());
        if (this.f24476g && z11) {
            canvas.drawBitmap(AbstractC7591b.f24468l, (Rect) null, this.f24477h, (Paint) null);
            canvas.drawBitmap(AbstractC7591b.f24469m, (Rect) null, this.f24479j, (Paint) null);
        }
        canvas.restore();
    }
}
