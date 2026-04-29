package k40;

import androidx.annotation.NonNull;
import java.util.List;
import k40.C35258i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k40.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC35250a implements C35258i.g {
    /* renamed from: b */
    public abstract void mo136898b(@NonNull C35258i.d dVar);

    /* renamed from: c */
    public abstract void mo136899c(@NonNull C35258i.e eVar);

    @Override // k40.C35258i.g
    /* renamed from: a */
    public void mo140266a(@NonNull List<? extends C35258i.b> list) {
        for (C35258i.b bVar : list) {
            if (bVar.mo140321e()) {
                mo136898b((C35258i.d) bVar);
            } else {
                mo136899c((C35258i.e) bVar);
            }
        }
    }
}
