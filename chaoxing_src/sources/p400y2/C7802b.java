package p400y2;

import android.content.Context;
import p370v2.C7421d;
import p370v2.InterfaceC7418a;
import p390x2.C7742b;
import p390x2.C7743c;
import p390x2.C7744d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7802b implements InterfaceC7801a {

    /* renamed from: a */
    public static InterfaceC7801a f24214a;

    /* renamed from: b */
    public static InterfaceC7418a f24215b;

    /* renamed from: b */
    public static InterfaceC7801a m25745b(Context context, String str) {
        if (context == null) {
            return null;
        }
        if (f24214a == null) {
            f24215b = C7421d.m24860b(context, str);
            f24214a = new C7802b();
        }
        return f24214a;
    }

    @Override // p400y2.InterfaceC7801a
    public boolean logCollect(String str) {
        return f24215b.logCollect(str);
    }

    @Override // p400y2.InterfaceC7801a
    /* renamed from: a */
    public C7743c mo25744a(C7744d c7744d) {
        return C7742b.m25371b(f24215b.mo24854a(C7742b.m25370a(c7744d)));
    }
}
