package io.noties.markwon;

import androidx.annotation.NonNull;
import io.noties.markwon.InterfaceC34313m;
import org.commonmark.node.SoftLineBreak;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C34328z extends AbstractC34190a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.z$a */
    public class a implements InterfaceC34313m.c<SoftLineBreak> {
        public a() {
        }

        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull SoftLineBreak softLineBreak) {
            interfaceC34313m.mo137775h();
        }
    }

    @NonNull
    /* renamed from: l */
    public static C34328z m137823l() {
        return new C34328z();
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: d */
    public void mo288d(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(SoftLineBreak.class, new a());
    }
}
