package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.sequences.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36605c<T, K> implements InterfaceC36625m<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36625m<T> f136335a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<T, K> f136336b;

    /* JADX WARN: Multi-variable type inference failed */
    public C36605c(@NotNull InterfaceC36625m<? extends T> source, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector) {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(keySelector, "keySelector");
        this.f136335a = source;
        this.f136336b = keySelector;
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<T> iterator() {
        return new C36603b(this.f136335a.iterator(), this.f136336b);
    }
}
