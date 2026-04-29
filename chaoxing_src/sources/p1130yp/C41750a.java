package p1130yp;

import android.annotation.TargetApi;
import android.content.Context;
import android.widget.OverScroller;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(9)
/* renamed from: yp.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41750a extends AbstractC41753d {

    /* renamed from: a */
    public final OverScroller f151381a;

    /* renamed from: b */
    public boolean f151382b = false;

    @Override // p1130yp.AbstractC41753d
    /* renamed from: a */
    public boolean mo168843a() {
        if (this.f151382b) {
            this.f151381a.computeScrollOffset();
            this.f151382b = false;
        }
        return this.f151381a.computeScrollOffset();
    }

    @Override // p1130yp.AbstractC41753d
    /* renamed from: b */
    public void mo168844b(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY, int overX, int overY) {
        this.f151381a.fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY, overX, overY);
    }

    @Override // p1130yp.AbstractC41753d
    /* renamed from: c */
    public void mo168845c(boolean finished) {
        this.f151381a.forceFinished(finished);
    }

    @Override // p1130yp.AbstractC41753d
    /* renamed from: d */
    public int mo168846d() {
        return this.f151381a.getCurrX();
    }

    @Override // p1130yp.AbstractC41753d
    /* renamed from: e */
    public int mo168847e() {
        return this.f151381a.getCurrY();
    }

    @Override // p1130yp.AbstractC41753d
    /* renamed from: g */
    public boolean mo168848g() {
        return this.f151381a.isFinished();
    }

    public C41750a(Context context) {
        this.f151381a = new OverScroller(context);
    }
}
