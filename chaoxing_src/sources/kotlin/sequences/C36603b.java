package kotlin.sequences;

import java.util.HashSet;
import java.util.Iterator;
import kotlin.collections.AbstractC35364c;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.sequences.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36603b<T, K> extends AbstractC35364c<T> {

    /* renamed from: c */
    @NotNull
    public final Iterator<T> f136331c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC39210l<T, K> f136332d;

    /* renamed from: e */
    @NotNull
    public final HashSet<K> f136333e;

    /* JADX WARN: Multi-variable type inference failed */
    public C36603b(@NotNull Iterator<? extends T> source, @NotNull InterfaceC39210l<? super T, ? extends K> keySelector) {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(keySelector, "keySelector");
        this.f136331c = source;
        this.f136332d = keySelector;
        this.f136333e = new HashSet<>();
    }

    @Override // kotlin.collections.AbstractC35364c
    /* renamed from: a */
    public void mo142463a() {
        while (this.f136331c.hasNext()) {
            T next = this.f136331c.next();
            if (this.f136333e.add(this.f136332d.invoke(next))) {
                m142465d(next);
                return;
            }
        }
        m142464c();
    }
}
