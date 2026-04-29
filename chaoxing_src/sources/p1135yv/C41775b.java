package p1135yv;

import android.view.View;
import com.nostra13.universalimageloader.core.display.FadeInBitmapDisplayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yv.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41775b implements InterfaceC41776c {

    /* renamed from: a */
    public int f151554a;

    /* renamed from: b */
    public int m169030b() {
        return this.f151554a;
    }

    /* renamed from: c */
    public void m169031c(int durationMillis) {
        this.f151554a = durationMillis;
    }

    public C41775b(int durationMillis) {
        this.f151554a = durationMillis;
    }

    /* renamed from: a */
    public static void m169029a(View imageView, int durationMillis) {
        FadeInBitmapDisplayer.animate(imageView, durationMillis);
    }
}
