package p392x4;

import com.chaoxing.aicommon.provider.columns.MediaColumns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7751a implements InterfaceC7754d {

    /* renamed from: a */
    public InterfaceC7754d[] f23801a;

    @Override // p392x4.InterfaceC7754d
    /* renamed from: a */
    public boolean mo25378a(MediaColumns columns) {
        InterfaceC7754d[] interfaceC7754dArr = this.f23801a;
        if (interfaceC7754dArr != null && interfaceC7754dArr.length != 0) {
            for (InterfaceC7754d interfaceC7754d : interfaceC7754dArr) {
                if (!interfaceC7754d.mo25378a(columns)) {
                    return false;
                }
            }
        }
        return true;
    }

    public C7751a(InterfaceC7754d... filters) {
        this.f23801a = filters;
    }
}
