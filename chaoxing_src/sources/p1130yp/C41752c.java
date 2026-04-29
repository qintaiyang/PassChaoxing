package p1130yp;

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yp.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41752c extends AbstractC41753d {

    /* renamed from: a */
    public final Scroller f151383a;

    @Override // p1130yp.AbstractC41753d
    /* renamed from: b */
    public void mo168844b(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY, int overX, int overY) {
        this.f151383a.fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
    }

    @Override // p1130yp.AbstractC41753d
    /* renamed from: a */
    public boolean mo168843a() {
        return this.f151383a.computeScrollOffset();
    }

    @Override // p1130yp.AbstractC41753d
    /* renamed from: c */
    public void mo168845c(boolean finished) {
        this.f151383a.forceFinished(finished);
    }

    @Override // p1130yp.AbstractC41753d
    /* renamed from: d */
    public int mo168846d() {
        return this.f151383a.getCurrX();
    }

    @Override // p1130yp.AbstractC41753d
    /* renamed from: e */
    public int mo168847e() {
        return this.f151383a.getCurrY();
    }

    @Override // p1130yp.AbstractC41753d
    /* renamed from: g */
    public boolean mo168848g() {
        return this.f151383a.isFinished();
    }

    public C41752c(Context context) {
        this.f151383a = new Scroller(context);
    }
}
