package com.chaoxing.imageeditlibrary.watermark.p214ui.sticker;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkFont;
import com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.StickerConfig;
import ie.C33960f;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import mc.InterfaceC37727b;
import p1046wc.AbstractC41184a;
import p1046wc.C41185b;
import p1046wc.C41186c;
import p984uc.C40494a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class WatermarkStickerView extends View implements InterfaceC37727b {

    /* renamed from: r */
    public static final int f24446r = 0;

    /* renamed from: s */
    public static final int f24447s = 1;

    /* renamed from: t */
    public static final int f24448t = 2;

    /* renamed from: u */
    public static final int f24449u = 3;

    /* renamed from: v */
    public static final int f24450v = 10;

    /* renamed from: a */
    public AbstractC7591b f24451a;

    /* renamed from: b */
    public int f24452b;

    /* renamed from: c */
    public Matrix f24453c;

    /* renamed from: d */
    public float[] f24454d;

    /* renamed from: e */
    public RectF f24455e;

    /* renamed from: f */
    public RectF f24456f;

    /* renamed from: g */
    public boolean f24457g;

    /* renamed from: h */
    public StickerConfig f24458h;

    /* renamed from: i */
    public int f24459i;

    /* renamed from: j */
    public LinkedHashMap<Integer, AbstractC7591b> f24460j;

    /* renamed from: k */
    public AbstractC41184a f24461k;

    /* renamed from: l */
    public InterfaceC7589a f24462l;

    /* renamed from: m */
    public float f24463m;

    /* renamed from: n */
    public float f24464n;

    /* renamed from: o */
    public float f24465o;

    /* renamed from: p */
    public float f24466p;

    /* renamed from: q */
    public C7593d f24467q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.sticker.WatermarkStickerView$a */
    public interface InterfaceC7589a {
        /* renamed from: P0 */
        void mo28455P0();

        void onEditClick(View view);

        /* renamed from: p0 */
        void mo28459p0(StickerConfig.Position position);
    }

    public WatermarkStickerView(Context context) {
        super(context);
        this.f24454d = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f24457g = false;
        this.f24460j = new LinkedHashMap<>();
        this.f24465o = 0.0f;
        this.f24466p = 0.0f;
        m28533j();
    }

    /* renamed from: j */
    public final void m28533j() {
        this.f24452b = 0;
    }

    /* renamed from: e */
    private boolean m28524e(float f11, float f12) {
        RectF rectF = this.f24456f;
        return rectF == null || rectF.contains(f11, f12);
    }

    /* renamed from: c */
    public final void m28527c() {
        int i11 = this.f24458h.m28507j().num;
        if (this.f24451a != null) {
            if (this.f24458h.m28502e() == StickerConfig.FormatMode.oblique) {
                Matrix matrix = new Matrix();
                matrix.setRotate(45.0f, this.f24451a.f24472c.centerX(), this.f24451a.f24472c.centerY());
                RectF rectFM28549i = C7590a.m28549i(new RectF(this.f24451a.f24472c), matrix);
                StickerConfig.Position positionM28544d = C7590a.m28544d(rectFM28549i, this.f24455e, i11);
                int iM23592a = (int) C6514d.m23592a(getContext(), 15.0f);
                Point pointM28542b = C7590a.m28542b(positionM28544d, this.f24455e, (int) rectFM28549i.width(), (int) rectFM28549i.height(), iM23592a, iM23592a);
                rectFM28549i.offsetTo(pointM28542b.x, pointM28542b.y);
                this.f24451a.mo28558i(rectFM28549i.centerX() - ((this.f24451a.mo28561l() * 1.0f) / 2.0f), rectFM28549i.centerY() - ((this.f24451a.mo28555f() * 1.0f) / 2.0f));
                this.f24458h.m28492B(positionM28544d);
                InterfaceC7589a interfaceC7589a = this.f24462l;
                if (interfaceC7589a != null) {
                    interfaceC7589a.mo28459p0(positionM28544d);
                }
            } else {
                StickerConfig.Position positionM28544d2 = C7590a.m28544d(this.f24451a.f24472c, this.f24455e, i11);
                int iM23592a2 = (int) C6514d.m23592a(getContext(), 15.0f);
                Point pointM28542b2 = C7590a.m28542b(positionM28544d2, this.f24455e, this.f24451a.mo28561l(), this.f24451a.mo28555f(), iM23592a2, iM23592a2);
                this.f24451a.mo28558i(pointM28542b2.x, pointM28542b2.y);
                this.f24458h.m28492B(positionM28544d2);
                InterfaceC7589a interfaceC7589a2 = this.f24462l;
                if (interfaceC7589a2 != null) {
                    interfaceC7589a2.mo28459p0(positionM28544d2);
                }
            }
            invalidate();
        }
    }

    /* renamed from: d */
    public final Matrix m28528d(AbstractC7591b abstractC7591b) {
        StickerConfig stickerConfig = this.f24458h;
        if (stickerConfig == null || stickerConfig.m28514q() || !this.f24458h.m28512o() || this.f24458h.m28502e() != StickerConfig.FormatMode.oblique) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(45.0f, abstractC7591b.f24475f.centerX(), abstractC7591b.f24475f.centerY());
        return matrix;
    }

    /* renamed from: f */
    public final void m28529f(Canvas canvas, RectF rectF) {
        StickerConfig stickerConfig;
        if (this.f24456f == null || (stickerConfig = this.f24458h) == null || !stickerConfig.m28513p() || !this.f24458h.m28514q()) {
            return;
        }
        if (!this.f24458h.m28512o() || this.f24458h.m28502e() != StickerConfig.FormatMode.oblique) {
            canvas.clipRect(rectF);
            return;
        }
        int iSqrt = (int) ((Math.sqrt(2.0d) * rectF.width()) / 2.0d);
        int iSqrt2 = (int) ((Math.sqrt(2.0d) * rectF.height()) / 2.0d);
        canvas.translate(0.0f, -iSqrt);
        float f11 = iSqrt;
        canvas.rotate(45.0f, rectF.left, rectF.top + f11);
        Path path = new Path();
        path.moveTo(rectF.left + f11, rectF.top);
        path.lineTo(rectF.left, rectF.top + f11);
        float f12 = iSqrt2;
        path.lineTo(rectF.left + f12, rectF.top + f11 + f12);
        path.lineTo(rectF.left + f11 + f12, rectF.top + f12);
        path.lineTo(rectF.left + f11, rectF.top);
        canvas.clipPath(path);
    }

    /* renamed from: g */
    public final C7593d m28530g() {
        C7593d c7593d = new C7593d();
        RectF rectF = this.f24455e;
        c7593d.f24484a = rectF != null ? rectF.width() - (C6514d.m23592a(getContext(), 15.0f) * 2.0f) : 1.0f;
        RectF rectF2 = this.f24455e;
        c7593d.f24485b = rectF2 != null ? rectF2.height() - (C6514d.m23592a(getContext(), 15.0f) * 2.0f) : 1.0f;
        c7593d.f24486c = getMeasuredWidth() - (C6514d.m23592a(getContext(), 15.0f) * 2.0f);
        c7593d.f24487d = getMeasuredHeight() - (C6514d.m23592a(getContext(), 15.0f) * 2.0f);
        return c7593d;
    }

    public float getCommitScale() {
        AbstractC7591b abstractC7591b = this.f24451a;
        if (abstractC7591b == null) {
            return 1.0f;
        }
        return abstractC7591b.mo28554e();
    }

    public AbstractC7591b getCurSticker() {
        return this.f24451a;
    }

    @Override // mc.InterfaceC37727b
    public Boolean getIsOperation() {
        return Boolean.valueOf(this.f24457g);
    }

    public Bitmap getPreviewShot() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) this.f24455e.width(), (int) this.f24455e.height(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.save();
        RectF rectF = this.f24455e;
        canvas.translate(-rectF.left, -rectF.top);
        m28529f(canvas, this.f24455e);
        Iterator<Integer> it = this.f24460j.keySet().iterator();
        while (it.hasNext()) {
            AbstractC7591b abstractC7591b = this.f24460j.get(it.next());
            if (abstractC7591b != null) {
                abstractC7591b.mo28553d(canvas, this.f24461k, false);
            }
        }
        canvas.restore();
        return bitmapCreateBitmap;
    }

    /* renamed from: h */
    public final Typeface m28531h() {
        StickerConfig stickerConfig = this.f24458h;
        return (stickerConfig == null || stickerConfig.m28499b() == null || !C33960f.m137137m(this.f24458h.m28499b().getFontPath()) || !new File(this.f24458h.m28499b().getFontPath()).exists()) ? Typeface.DEFAULT : Typeface.createFromFile(this.f24458h.m28499b().getFontPath());
    }

    /* renamed from: i */
    public void m28532i(String str) {
        if (this.f24451a instanceof C7597h) {
            m28538o();
            int iM23592a = (int) C6514d.m23592a(getContext(), 15.0f);
            C7597h c7597h = new C7597h(getContext(), this.f24458h, str);
            c7597h.m28571p((TextPaint) this.f24461k.m166569c());
            c7597h.f24476g = this.f24451a.f24476g;
            Point pointM28542b = C7590a.m28542b(this.f24458h.m28508k(), this.f24455e, c7597h.mo28561l(), c7597h.mo28555f(), iM23592a, iM23592a);
            c7597h.mo28558i(pointM28542b.x, pointM28542b.y);
            this.f24451a = c7597h;
            this.f24459i = 0;
            this.f24460j.clear();
            LinkedHashMap<Integer, AbstractC7591b> linkedHashMap = this.f24460j;
            int i11 = this.f24459i + 1;
            this.f24459i = i11;
            linkedHashMap.put(Integer.valueOf(i11), c7597h);
            invalidate();
        }
    }

    /* renamed from: k */
    public final void m28534k() {
        InterfaceC7589a interfaceC7589a = this.f24462l;
        if (interfaceC7589a != null) {
            interfaceC7589a.mo28455P0();
        }
    }

    /* renamed from: l */
    public final boolean m28535l(MotionEvent motionEvent, float f11, float f12) {
        for (AbstractC7591b abstractC7591b : this.f24460j.values()) {
            Matrix matrixM28528d = m28528d(abstractC7591b);
            if (C7590a.m28547g(abstractC7591b.f24478i, f11, f12, matrixM28528d)) {
                this.f24452b = 2;
                AbstractC7591b abstractC7591b2 = this.f24451a;
                if (abstractC7591b2 != null) {
                    abstractC7591b2.f24476g = false;
                }
                m28534k();
                return false;
            }
            if (C7590a.m28547g(abstractC7591b.f24480k, f11, f12, matrixM28528d)) {
                AbstractC7591b abstractC7591b3 = this.f24451a;
                if (abstractC7591b3 != null) {
                    abstractC7591b3.f24476g = false;
                }
                this.f24451a = abstractC7591b;
                abstractC7591b.f24476g = true;
                this.f24452b = 3;
                this.f24463m = f11;
                this.f24464n = f12;
                return true;
            }
            if (C7590a.m28547g(abstractC7591b.f24475f, f11, f12, matrixM28528d)) {
                this.f24465o = motionEvent.getX();
                this.f24466p = motionEvent.getY();
                AbstractC7591b abstractC7591b4 = this.f24451a;
                if (abstractC7591b4 != null) {
                    abstractC7591b4.f24476g = false;
                }
                this.f24451a = abstractC7591b;
                abstractC7591b.f24476g = true;
                this.f24452b = 1;
                this.f24463m = f11;
                this.f24464n = f12;
                invalidate();
                return true;
            }
        }
        AbstractC7591b abstractC7591b5 = this.f24451a;
        if (abstractC7591b5 != null && abstractC7591b5.f24476g && this.f24452b == 0) {
            abstractC7591b5.f24476g = false;
            invalidate();
        }
        return false;
    }

    /* renamed from: m */
    public final boolean m28536m(MotionEvent motionEvent, float f11, float f12) {
        int i11 = this.f24452b;
        if (i11 == 1) {
            StickerConfig stickerConfig = this.f24458h;
            if (stickerConfig != null && stickerConfig.m28507j() == StickerConfig.PosMode.P0) {
                return false;
            }
            float f13 = f11 - this.f24463m;
            float f14 = f12 - this.f24464n;
            AbstractC7591b abstractC7591b = this.f24451a;
            if (abstractC7591b != null) {
                abstractC7591b.mo28560k(f13, f14);
                invalidate();
            }
            this.f24463m = f11;
            this.f24464n = f12;
        } else if (i11 == 3) {
            float f15 = f11 - this.f24463m;
            float f16 = f12 - this.f24464n;
            if (this.f24451a != null) {
                if (this.f24467q == null) {
                    this.f24467q = m28530g();
                }
                StickerConfig stickerConfig2 = this.f24458h;
                if (stickerConfig2 != null && stickerConfig2.m28512o() && this.f24458h.m28502e() == StickerConfig.FormatMode.oblique) {
                    this.f24451a.mo28559j(f16, f15, this.f24467q);
                } else {
                    this.f24451a.mo28559j(f15, f16, this.f24467q);
                }
                invalidate();
            }
            this.f24463m = f11;
            this.f24464n = f12;
        }
        return true;
    }

    /* renamed from: n */
    public final boolean m28537n(MotionEvent motionEvent) {
        AbstractC7591b abstractC7591b = this.f24451a;
        if (abstractC7591b != null && abstractC7591b.f24476g) {
            if ((abstractC7591b instanceof C7597h) && motionEvent.getX() - this.f24465o < 10.0f && Math.abs(motionEvent.getY() - this.f24466p) < 10.0f) {
                this.f24462l.onEditClick(this);
            }
            StickerConfig stickerConfig = this.f24458h;
            if (stickerConfig != null && stickerConfig.m28507j() != StickerConfig.PosMode.P0) {
                m28527c();
            }
        }
        this.f24452b = 0;
        this.f24463m = 0.0f;
        this.f24464n = 0.0f;
        return false;
    }

    /* renamed from: o */
    public void m28538o() {
        AbstractC7591b abstractC7591b = this.f24451a;
        if (abstractC7591b != null) {
            abstractC7591b.mo28556g();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r2 != 3) goto L32;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f24457g) {
            return false;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        float fAbs = Math.abs(this.f24454d[2]) + x11;
        float[] fArr = this.f24454d;
        float f11 = (int) (fAbs / fArr[0]);
        float fAbs2 = (int) ((Math.abs(fArr[5]) + y11) / this.f24454d[4]);
        int i11 = action & 255;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    AbstractC7591b abstractC7591b = this.f24451a;
                    if (abstractC7591b != null && abstractC7591b.f24476g) {
                        return zOnTouchEvent || m28536m(motionEvent, f11, fAbs2);
                    }
                }
            }
            return m28537n(motionEvent);
        }
        if (this.f24451a != null) {
            return zOnTouchEvent || m28535l(motionEvent, f11, fAbs2);
        }
        return zOnTouchEvent;
    }

    /* renamed from: p */
    public void m28539p(Matrix matrix, RectF rectF) {
        this.f24453c = matrix;
        this.f24456f = rectF;
        matrix.getValues(this.f24454d);
        invalidate();
    }

    /* renamed from: q */
    public final void m28540q(AbstractC7591b abstractC7591b, RectF rectF) {
        if (this.f24458h == null) {
            return;
        }
        int iMo28561l = abstractC7591b.mo28561l();
        int iMo28555f = abstractC7591b.mo28555f();
        float fM23592a = C6514d.m23592a(getContext(), 40.0f) / this.f24458h.m28505h();
        float fM23592a2 = C6514d.m23592a(getContext(), 40.0f) / this.f24458h.m28505h();
        if (this.f24458h.m28512o() && this.f24458h.m28502e() == StickerConfig.FormatMode.oblique) {
            float fSqrt = (float) (((Math.sqrt(2.0d) * rectF.width()) / 2.0d) + ((Math.sqrt(2.0d) * rectF.height()) / 2.0d));
            float f11 = rectF.left;
            float f12 = rectF.top;
            RectF rectF2 = new RectF(f11, f12, f11 + fSqrt, fSqrt + f12);
            float f13 = rectF2.left;
            while (true) {
                float f14 = (int) f13;
                if (f14 >= rectF2.right) {
                    break;
                }
                float f15 = rectF2.top;
                while (true) {
                    float f16 = (int) f15;
                    if (f16 < rectF2.bottom) {
                        LinkedHashMap<Integer, AbstractC7591b> linkedHashMap = this.f24460j;
                        int i11 = this.f24459i;
                        this.f24459i = i11 + 1;
                        linkedHashMap.put(Integer.valueOf(i11), abstractC7591b.mo28552c(f14, f16));
                        f15 = f16 + iMo28555f + fM23592a2;
                    }
                }
                f13 = f14 + iMo28561l + fM23592a;
            }
        } else {
            float f17 = iMo28561l;
            float f18 = (f17 * 1.0f) / 2.0f;
            float f19 = iMo28555f;
            float f21 = (1.0f * f19) / 2.0f;
            RectF rectF3 = new RectF(rectF.centerX() - f18, rectF.centerY() - f21, rectF.centerX() + f18, rectF.centerY() + f21);
            for (float f22 = rectF3.left; f22 + f17 > rectF.left; f22 -= fM23592a + f17) {
                for (float f23 = (rectF3.top - fM23592a2) - f19; f23 + f19 > rectF.top; f23 -= fM23592a2 + f19) {
                    LinkedHashMap<Integer, AbstractC7591b> linkedHashMap2 = this.f24460j;
                    int i12 = this.f24459i;
                    this.f24459i = i12 + 1;
                    linkedHashMap2.put(Integer.valueOf(i12), abstractC7591b.mo28552c(f22, f23));
                }
                for (float f24 = rectF3.top; f24 < rectF.bottom; f24 += fM23592a2 + f19) {
                    LinkedHashMap<Integer, AbstractC7591b> linkedHashMap3 = this.f24460j;
                    int i13 = this.f24459i;
                    this.f24459i = i13 + 1;
                    linkedHashMap3.put(Integer.valueOf(i13), abstractC7591b.mo28552c(f22, f24));
                }
            }
            for (float f25 = rectF3.right + fM23592a; f25 < rectF.right; f25 += fM23592a + f17) {
                for (float f26 = (rectF3.top - fM23592a2) - f19; f26 + f19 > rectF.top; f26 -= fM23592a2 + f19) {
                    LinkedHashMap<Integer, AbstractC7591b> linkedHashMap4 = this.f24460j;
                    int i14 = this.f24459i;
                    this.f24459i = i14 + 1;
                    linkedHashMap4.put(Integer.valueOf(i14), abstractC7591b.mo28552c(f25, f26));
                }
                for (float f27 = rectF3.top; f27 < rectF.bottom; f27 += fM23592a2 + f19) {
                    LinkedHashMap<Integer, AbstractC7591b> linkedHashMap5 = this.f24460j;
                    int i15 = this.f24459i;
                    this.f24459i = i15 + 1;
                    linkedHashMap5.put(Integer.valueOf(i15), abstractC7591b.mo28552c(f25, f27));
                }
            }
        }
        invalidate();
    }

    public void setAlpha(int i11) {
        StickerConfig stickerConfig = this.f24458h;
        if (stickerConfig != null) {
            stickerConfig.m28515r(i11);
            AbstractC41184a abstractC41184a = this.f24461k;
            if (abstractC41184a instanceof C41185b) {
                ((C41185b) abstractC41184a).m166571e(i11);
            } else if (abstractC41184a instanceof C41186c) {
                ((C41186c) abstractC41184a).m166573f(this.f24458h.m28500c(), i11);
            }
            invalidate();
        }
    }

    public void setFontColor(String str) {
        StickerConfig stickerConfig = this.f24458h;
        if (stickerConfig != null) {
            stickerConfig.m28517t(str);
            AbstractC41184a abstractC41184a = this.f24461k;
            if (abstractC41184a instanceof C41186c) {
                ((C41186c) abstractC41184a).m166573f(str, this.f24458h.m28498a());
            }
            invalidate();
        }
    }

    public void setFontFamily(WatermarkFont watermarkFont) {
        StickerConfig stickerConfig = this.f24458h;
        if (stickerConfig != null) {
            stickerConfig.m28516s(watermarkFont);
            AbstractC41184a abstractC41184a = this.f24461k;
            if (abstractC41184a instanceof C41186c) {
                ((C41186c) abstractC41184a).m166572e(m28531h());
            }
            invalidate();
        }
    }

    public void setFormatMode(StickerConfig.FormatMode formatMode) {
        StickerConfig stickerConfig = this.f24458h;
        if (stickerConfig == null || formatMode == stickerConfig.m28502e()) {
            return;
        }
        this.f24458h.m28519v(formatMode);
        if (this.f24458h.m28513p() && this.f24458h.m28514q()) {
            setTiled(true);
        } else {
            m28527c();
        }
    }

    @Override // mc.InterfaceC37727b
    public void setIsOperation(boolean z11) {
        this.f24457g = z11;
    }

    public void setMainImageFitRectF(RectF rectF) {
        this.f24455e = rectF;
    }

    public void setStickerCallback(InterfaceC7589a interfaceC7589a) {
        this.f24462l = interfaceC7589a;
    }

    public void setStickerConfig(StickerConfig stickerConfig) {
        this.f24458h = stickerConfig;
        if (stickerConfig.m28511n()) {
            C41185b c41185b = new C41185b(getContext());
            c41185b.m166571e(stickerConfig.m28498a());
            this.f24461k = c41185b;
        } else {
            C41186c c41186c = new C41186c(getContext());
            c41186c.m166573f(stickerConfig.m28500c(), stickerConfig.m28498a());
            c41186c.m166574g(stickerConfig.m28501d());
            this.f24461k = c41186c;
        }
    }

    public void setTiled(boolean z11) {
        StickerConfig stickerConfig;
        if (this.f24460j.isEmpty() || (stickerConfig = this.f24458h) == null || this.f24451a == null) {
            return;
        }
        stickerConfig.m28497G(z11);
        setIsOperation(!z11);
        this.f24459i = 0;
        this.f24460j.clear();
        if (z11) {
            m28540q(this.f24451a, this.f24455e);
            return;
        }
        LinkedHashMap<Integer, AbstractC7591b> linkedHashMap = this.f24460j;
        int i11 = this.f24459i + 1;
        this.f24459i = i11;
        linkedHashMap.put(Integer.valueOf(i11), this.f24451a);
        m28527c();
    }

    /* renamed from: a */
    public void m28525a(C40494a c40494a, RectF rectF) {
        m28538o();
        int iM23592a = (int) C6514d.m23592a(getContext(), 15.0f);
        C7592c c7592c = new C7592c(getContext(), this.f24458h, c40494a);
        Point pointM28542b = C7590a.m28542b(this.f24458h.m28508k(), rectF, c7592c.mo28551b(), c7592c.mo28550a(), iM23592a, iM23592a);
        c7592c.mo28557h(pointM28542b.x, pointM28542b.y);
        this.f24451a = c7592c;
        this.f24459i = 0;
        this.f24460j.clear();
        LinkedHashMap<Integer, AbstractC7591b> linkedHashMap = this.f24460j;
        int i11 = this.f24459i + 1;
        this.f24459i = i11;
        linkedHashMap.put(Integer.valueOf(i11), c7592c);
        invalidate();
    }

    /* renamed from: b */
    public void m28526b(String str, RectF rectF) {
        m28538o();
        int iM23592a = (int) C6514d.m23592a(getContext(), 15.0f);
        C7597h c7597h = new C7597h(getContext(), this.f24458h, str);
        c7597h.m28571p((TextPaint) this.f24461k.m166569c());
        Point pointM28542b = C7590a.m28542b(this.f24458h.m28508k(), rectF, c7597h.mo28561l(), c7597h.mo28555f(), iM23592a, iM23592a);
        c7597h.mo28558i(pointM28542b.x, pointM28542b.y);
        this.f24451a = c7597h;
        this.f24459i = 0;
        this.f24460j.clear();
        LinkedHashMap<Integer, AbstractC7591b> linkedHashMap = this.f24460j;
        int i11 = this.f24459i + 1;
        this.f24459i = i11;
        linkedHashMap.put(Integer.valueOf(i11), c7597h);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        m28529f(canvas, this.f24456f);
        canvas.concat(this.f24453c);
        Iterator<Integer> it = this.f24460j.keySet().iterator();
        while (it.hasNext()) {
            AbstractC7591b abstractC7591b = this.f24460j.get(it.next());
            if (abstractC7591b != null) {
                abstractC7591b.mo28553d(canvas, this.f24461k, true);
            }
        }
        canvas.restore();
    }

    public WatermarkStickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24454d = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f24457g = false;
        this.f24460j = new LinkedHashMap<>();
        this.f24465o = 0.0f;
        this.f24466p = 0.0f;
        m28533j();
    }

    public WatermarkStickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24454d = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f24457g = false;
        this.f24460j = new LinkedHashMap<>();
        this.f24465o = 0.0f;
        this.f24466p = 0.0f;
        m28533j();
    }
}
