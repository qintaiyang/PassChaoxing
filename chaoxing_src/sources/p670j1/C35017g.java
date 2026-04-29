package p670j1;

import java.time.Duration;
import java.time.format.DateTimeParseException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j1.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C35017g implements InterfaceC35019i {

    /* renamed from: a */
    public static final C35017g f132478a = new C35017g();

    @Override // p670j1.InterfaceC35019i
    /* renamed from: a */
    public boolean mo139025a(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                Duration.parse(str);
                return true;
            } catch (DateTimeParseException unused) {
            }
        }
        return false;
    }
}
