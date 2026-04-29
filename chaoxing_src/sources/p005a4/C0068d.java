package p005a4;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import p005a4.InterfaceC0070f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a4.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0068d implements InterfaceC0070f<Drawable> {

    /* renamed from: a */
    public final int f229a;

    /* renamed from: b */
    public final boolean f230b;

    public C0068d(int i11, boolean z11) {
        this.f229a = i11;
        this.f230b = z11;
    }

    @Override // p005a4.InterfaceC0070f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean mo257a(Drawable drawable, InterfaceC0070f.a aVar) {
        Drawable drawableMo265a = aVar.mo265a();
        if (drawableMo265a == null) {
            drawableMo265a = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawableMo265a, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f230b);
        transitionDrawable.startTransition(this.f229a);
        aVar.mo266c(transitionDrawable);
        return true;
    }
}
