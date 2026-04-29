package p1108y2;

import android.content.Context;
import p1006v2.C40616d;
import p1006v2.InterfaceC40613a;
import p1071x2.C41282b;
import p1071x2.C41283c;
import p1071x2.C41284d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41513b implements InterfaceC41512a {

    /* renamed from: a */
    public static InterfaceC41512a f150837a;

    /* renamed from: b */
    public static InterfaceC40613a f150838b;

    /* renamed from: b */
    public static InterfaceC41512a m167929b(Context context, String str) {
        if (context == null) {
            return null;
        }
        if (f150837a == null) {
            f150838b = C40616d.m165256b(context, str);
            f150837a = new C41513b();
        }
        return f150837a;
    }

    @Override // p1108y2.InterfaceC41512a
    public boolean logCollect(String str) {
        return f150838b.logCollect(str);
    }

    @Override // p1108y2.InterfaceC41512a
    /* renamed from: a */
    public C41283c mo167928a(C41284d c41284d) {
        return C41282b.m167078b(f150838b.mo165250a(C41282b.m167077a(c41284d)));
    }
}
