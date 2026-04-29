package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.annotations.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35845f implements InterfaceC35844e {

    /* renamed from: a */
    @NotNull
    public final List<InterfaceC35842c> f134207a;

    /* JADX WARN: Multi-variable type inference failed */
    public C35845f(@NotNull List<? extends InterfaceC35842c> annotations) {
        C35645f0.m144276p(annotations, "annotations");
        this.f134207a = annotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    public boolean isEmpty() {
        return this.f134207a.isEmpty();
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<InterfaceC35842c> iterator() {
        return this.f134207a.iterator();
    }

    @NotNull
    public String toString() {
        return this.f134207a.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    @Nullable
    /* renamed from: b */
    public InterfaceC35842c mo145390b(@NotNull C36203c c36203c) {
        return InterfaceC35844e.b.m145398a(this, c36203c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    /* renamed from: f0 */
    public boolean mo145391f0(@NotNull C36203c c36203c) {
        return InterfaceC35844e.b.m145399b(this, c36203c);
    }
}
