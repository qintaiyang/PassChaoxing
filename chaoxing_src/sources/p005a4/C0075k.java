package p005a4;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import p005a4.InterfaceC0070f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a4.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0075k<R> implements InterfaceC0070f<R> {

    /* renamed from: a */
    public final a f240a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a4.k$a */
    public interface a {
        /* renamed from: a */
        Animation mo267a(Context context);
    }

    public C0075k(a aVar) {
        this.f240a = aVar;
    }

    @Override // p005a4.InterfaceC0070f
    /* renamed from: a */
    public boolean mo257a(R r11, InterfaceC0070f.a aVar) {
        View view = aVar.getView();
        if (view != null) {
            view.clearAnimation();
            view.startAnimation(this.f240a.mo267a(view.getContext()));
            return false;
        }
        return false;
    }
}
