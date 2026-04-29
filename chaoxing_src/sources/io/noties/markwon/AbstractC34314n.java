package io.noties.markwon;

import androidx.annotation.NonNull;
import io.noties.markwon.InterfaceC34313m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public abstract class AbstractC34314n {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.n$a */
    public class a extends AbstractC34314n {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC34313m.b f129823a;

        /* renamed from: b */
        public final /* synthetic */ C34216g f129824b;

        public a(InterfaceC34313m.b bVar, C34216g c34216g) {
            this.f129823a = bVar;
            this.f129824b = c34216g;
        }

        @Override // io.noties.markwon.AbstractC34314n
        @NonNull
        /* renamed from: a */
        public InterfaceC34313m mo137784a() {
            return this.f129823a.mo137781b(this.f129824b, new C34327y());
        }
    }

    @NonNull
    /* renamed from: a */
    public abstract InterfaceC34313m mo137784a();

    @NonNull
    /* renamed from: b */
    public static AbstractC34314n m137783b(@NonNull InterfaceC34313m.b bVar, @NonNull C34216g c34216g) {
        return new a(bVar, c34216g);
    }
}
