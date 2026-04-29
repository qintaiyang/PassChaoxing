package p1127ym;

import android.view.View;
import androidx.annotation.FloatRange;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ym.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41669b implements InterfaceC41668a {

    /* renamed from: a */
    public float f151251a = 0.8f;

    /* renamed from: b */
    public float f151252b = 0.2f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ym.b$a */
    public static class a {

        /* renamed from: a */
        public C41669b f151253a = new C41669b();

        /* renamed from: b */
        public float f151254b = 1.0f;

        /* renamed from: a */
        public C41669b m168827a() {
            C41669b c41669b = this.f151253a;
            c41669b.f151252b = this.f151254b - c41669b.f151251a;
            return this.f151253a;
        }

        /* renamed from: b */
        public a m168828b(@FloatRange(from = 0.01d) float scale) {
            this.f151254b = scale;
            return this;
        }

        /* renamed from: c */
        public a m168829c(@FloatRange(from = 0.01d) float scale) {
            this.f151253a.f151251a = scale;
            return this;
        }
    }

    @Override // p1127ym.InterfaceC41668a
    /* renamed from: a */
    public void mo168823a(View item, float position) {
        item.setPivotX(item.getWidth() * 0.5f);
        item.setPivotY(item.getHeight() * 0.5f);
        float fAbs = this.f151251a + (this.f151252b * (1.0f - Math.abs(position)));
        item.setScaleX(fAbs);
        item.setScaleY(fAbs);
    }
}
