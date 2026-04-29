package n60;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n60.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC37880b {

    /* renamed from: a */
    @NotNull
    public final String f139908a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC37882d f139909b;

    @NotNull
    /* renamed from: b */
    public InterfaceC37882d m155871b() {
        return this.f139909b;
    }

    @NotNull
    /* renamed from: a */
    public String m155870a() {
        return m155871b().getDescription();
    }

    @NotNull
    public String toString() {
        String strM155870a = m155870a();
        if (strM155870a.length() > 0) {
            return this.f139908a + " (" + strM155870a + ')';
        }
        return this.f139908a;
    }
}
