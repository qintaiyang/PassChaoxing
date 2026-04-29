package p005a4;

import android.view.View;
import p005a4.InterfaceC0070f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a4.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0074j<R> implements InterfaceC0070f<R> {

    /* renamed from: a */
    public final a f239a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a4.j$a */
    public interface a {
        /* renamed from: a */
        void m268a(View view);
    }

    public C0074j(a aVar) {
        this.f239a = aVar;
    }

    @Override // p005a4.InterfaceC0070f
    /* renamed from: a */
    public boolean mo257a(R r11, InterfaceC0070f.a aVar) {
        if (aVar.getView() != null) {
            this.f239a.m268a(aVar.getView());
            return false;
        }
        return false;
    }
}
