package p243j1;

import java.time.Duration;
import java.time.format.DateTimeParseException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j1.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6057g implements InterfaceC6059i {

    /* renamed from: a */
    public static final C6057g f18788a = new C6057g();

    @Override // p243j1.InterfaceC6059i
    /* renamed from: a */
    public boolean mo20374a(String str) {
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
