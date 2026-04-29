package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import f80.C32991b;
import i80.InterfaceC33879c;
import j80.C35089a;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class TestPagerIndicator extends View implements InterfaceC33879c {

    /* renamed from: a */
    public Paint f140139a;

    /* renamed from: b */
    public int f140140b;

    /* renamed from: c */
    public int f140141c;

    /* renamed from: d */
    public RectF f140142d;

    /* renamed from: e */
    public RectF f140143e;

    /* renamed from: f */
    public List<C35089a> f140144f;

    /* renamed from: b */
    private void m156265b(Context context) {
        Paint paint = new Paint(1);
        this.f140139a = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f140140b = SupportMenu.CATEGORY_MASK;
        this.f140141c = -16711936;
    }

    @Override // i80.InterfaceC33879c
    /* renamed from: a */
    public void mo61881a(List<C35089a> list) {
        this.f140144f = list;
    }

    public int getInnerRectColor() {
        return this.f140141c;
    }

    public int getOutRectColor() {
        return this.f140140b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f140139a.setColor(this.f140140b);
        canvas.drawRect(this.f140142d, this.f140139a);
        this.f140139a.setColor(this.f140141c);
        canvas.drawRect(this.f140143e, this.f140139a);
    }

    @Override // i80.InterfaceC33879c
    public void onPageScrolled(int i11, float f11, int i12) {
        List<C35089a> list = this.f140144f;
        if (list == null || list.isEmpty()) {
            return;
        }
        C35089a c35089aM134071h = C32991b.m134071h(this.f140144f, i11);
        C35089a c35089aM134071h2 = C32991b.m134071h(this.f140144f, i11 + 1);
        RectF rectF = this.f140142d;
        rectF.left = c35089aM134071h.f132583a + ((c35089aM134071h2.f132583a - r1) * f11);
        rectF.top = c35089aM134071h.f132584b + ((c35089aM134071h2.f132584b - r1) * f11);
        rectF.right = c35089aM134071h.f132585c + ((c35089aM134071h2.f132585c - r1) * f11);
        rectF.bottom = c35089aM134071h.f132586d + ((c35089aM134071h2.f132586d - r1) * f11);
        RectF rectF2 = this.f140143e;
        rectF2.left = c35089aM134071h.f132587e + ((c35089aM134071h2.f132587e - r1) * f11);
        rectF2.top = c35089aM134071h.f132588f + ((c35089aM134071h2.f132588f - r1) * f11);
        rectF2.right = c35089aM134071h.f132589g + ((c35089aM134071h2.f132589g - r1) * f11);
        rectF2.bottom = c35089aM134071h.f132590h + ((c35089aM134071h2.f132590h - r7) * f11);
        invalidate();
    }

    public void setInnerRectColor(int i11) {
        this.f140141c = i11;
    }

    public void setOutRectColor(int i11) {
        this.f140140b = i11;
    }

    public TestPagerIndicator(Context context) {
        super(context);
        this.f140142d = new RectF();
        this.f140143e = new RectF();
        m156265b(context);
    }

    @Override // i80.InterfaceC33879c
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // i80.InterfaceC33879c
    public void onPageSelected(int i11) {
    }
}
