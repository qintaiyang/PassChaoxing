package o10;

import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36707z;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o10.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC38062o implements InterfaceC38067t {

    /* renamed from: a */
    public final String f140575a;

    public AbstractC38062o(String producerId) {
        C35645f0.m144276p(producerId, "producerId");
        this.f140575a = producerId;
    }

    @Override // o10.InterfaceC38067t
    /* renamed from: b */
    public String mo156741b() {
        return C36707z.m150560v("{\"producerId\":\"" + this.f140575a + "\"}");
    }
}
