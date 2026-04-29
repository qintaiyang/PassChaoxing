package pw;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import p793nw.C38022a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pw.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC39146g extends AbstractC39145f {

    /* renamed from: E */
    public AbstractC39145f[] f142338E = mo159427P();

    /* renamed from: F */
    public int f142339F;

    /* renamed from: P */
    public abstract AbstractC39145f[] mo159427P();

    @Override // pw.AbstractC39145f
    /* renamed from: s */
    public ValueAnimator mo159363s() {
        return null;
    }

    /* renamed from: K */
    public void mo93695K(Canvas canvas) {
        AbstractC39145f[] abstractC39145fArr = this.f142338E;
        if (abstractC39145fArr != null) {
            for (AbstractC39145f abstractC39145f : abstractC39145fArr) {
                int iSave = canvas.save();
                abstractC39145f.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* renamed from: L */
    public AbstractC39145f m159423L(int index) {
        AbstractC39145f[] abstractC39145fArr = this.f142338E;
        if (abstractC39145fArr == null) {
            return null;
        }
        return abstractC39145fArr[index];
    }

    /* renamed from: M */
    public int m159424M() {
        AbstractC39145f[] abstractC39145fArr = this.f142338E;
        if (abstractC39145fArr == null) {
            return 0;
        }
        return abstractC39145fArr.length;
    }

    /* renamed from: N */
    public final void m159425N() {
        AbstractC39145f[] abstractC39145fArr = this.f142338E;
        if (abstractC39145fArr != null) {
            for (AbstractC39145f abstractC39145f : abstractC39145fArr) {
                abstractC39145f.setCallback(this);
            }
        }
    }

    @Override // pw.AbstractC39145f
    /* renamed from: d */
    public int mo159367d() {
        return this.f142339F;
    }

    @Override // pw.AbstractC39145f, android.graphics.drawable.Animatable
    public boolean isRunning() {
        return C38022a.m156609b(this.f142338E) || super.isRunning();
    }

    @Override // pw.AbstractC39145f
    /* renamed from: v */
    public void mo159368v(int color) {
        this.f142339F = color;
        for (int i11 = 0; i11 < m159424M(); i11++) {
            m159423L(i11).mo159368v(color);
        }
    }

    public AbstractC39146g() {
        m159425N();
        mo159426O(this.f142338E);
    }

    @Override // pw.AbstractC39145f, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        mo93695K(canvas);
    }

    @Override // pw.AbstractC39145f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        super.onBoundsChange(bounds);
        for (AbstractC39145f abstractC39145f : this.f142338E) {
            abstractC39145f.setBounds(bounds);
        }
    }

    @Override // pw.AbstractC39145f, android.graphics.drawable.Animatable
    public void start() {
        super.start();
        C38022a.m156612e(this.f142338E);
    }

    @Override // pw.AbstractC39145f, android.graphics.drawable.Animatable
    public void stop() {
        super.stop();
        C38022a.m156614g(this.f142338E);
    }

    /* renamed from: O */
    public void mo159426O(AbstractC39145f... sprites) {
    }

    @Override // pw.AbstractC39145f
    /* renamed from: b */
    public void mo159366b(Canvas canvas) {
    }
}
