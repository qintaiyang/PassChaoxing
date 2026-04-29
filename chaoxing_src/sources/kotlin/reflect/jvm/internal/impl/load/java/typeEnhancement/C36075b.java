package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Iterator;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36075b implements InterfaceC35844e {

    /* renamed from: a */
    @NotNull
    public final C36203c f134876a;

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    public boolean isEmpty() {
        return false;
    }

    public C36075b(@NotNull C36203c fqNameToMatch) {
        C35645f0.m144276p(fqNameToMatch, "fqNameToMatch");
        this.f134876a = fqNameToMatch;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    @Nullable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C36074a mo145390b(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        if (C35645f0.m144267g(fqName, this.f134876a)) {
            return C36074a.f134875a;
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    /* renamed from: f0 */
    public boolean mo145391f0(@NotNull C36203c c36203c) {
        return InterfaceC35844e.b.m145399b(this, c36203c);
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<InterfaceC35842c> iterator() {
        return C35381h0.m142535J().iterator();
    }
}
