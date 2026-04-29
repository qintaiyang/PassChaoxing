package p651ia;

import com.chaoxing.android.provider.columns.MediaColumns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ia.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33937a implements InterfaceC33940d {

    /* renamed from: a */
    public InterfaceC33940d[] f129384a;

    @Override // p651ia.InterfaceC33940d
    /* renamed from: a */
    public boolean mo41023a(MediaColumns columns) {
        InterfaceC33940d[] interfaceC33940dArr = this.f129384a;
        if (interfaceC33940dArr != null && interfaceC33940dArr.length != 0) {
            for (InterfaceC33940d interfaceC33940d : interfaceC33940dArr) {
                if (!interfaceC33940d.mo41023a(columns)) {
                    return false;
                }
            }
        }
        return true;
    }

    public C33937a(InterfaceC33940d... filters) {
        this.f129384a = filters;
    }
}
