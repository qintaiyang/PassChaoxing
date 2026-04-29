package p243j1;

import java.net.URI;
import java.net.URISyntaxException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j1.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6063m implements InterfaceC6059i {

    /* renamed from: a */
    public static final C6063m f18797a = new C6063m();

    @Override // p243j1.InterfaceC6059i
    /* renamed from: a */
    public boolean mo20374a(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                new URI(str);
                return true;
            } catch (URISyntaxException unused) {
            }
        }
        return false;
    }
}
