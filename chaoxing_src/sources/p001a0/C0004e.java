package p001a0;

import java.util.List;
import p531e0.C32673d;
import p669j0.C34998a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0004e extends AbstractC0006g<C32673d> {

    /* renamed from: i */
    public final C32673d f42i;

    @Override // p001a0.AbstractC0000a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C32673d mo25i(C34998a<C32673d> c34998a, float f11) {
        this.f42i.m132846d(c34998a.f132434b, c34998a.f132435c, f11);
        return this.f42i;
    }

    public C0004e(List<C34998a<C32673d>> list) {
        super(list);
        C32673d c32673d = list.get(0).f132434b;
        int iM132845c = c32673d != null ? c32673d.m132845c() : 0;
        this.f42i = new C32673d(new float[iM132845c], new int[iM132845c]);
    }
}
