package p1046wc;

import android.content.Context;
import android.graphics.Paint;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC41184a {

    /* renamed from: a */
    public Paint f149505a;

    /* renamed from: b */
    public Paint f149506b;

    /* renamed from: d */
    public abstract void mo166570d(Context context);

    /* renamed from: a */
    public int m166567a(int i11) {
        return (int) Math.floor(((i11 * 255) * 1.0f) / 100.0f);
    }

    /* renamed from: b */
    public Paint m166568b() {
        return this.f149506b;
    }

    /* renamed from: c */
    public Paint m166569c() {
        return this.f149505a;
    }

    public AbstractC41184a(Context context) {
        mo166570d(context);
    }
}
