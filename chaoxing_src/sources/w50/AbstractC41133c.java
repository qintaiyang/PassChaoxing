package w50;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC36574n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w50.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC41133c<V> implements InterfaceC41136f<Object, V> {

    /* renamed from: a */
    public V f149399a;

    @Override // w50.InterfaceC41136f, w50.InterfaceC41135e
    /* renamed from: a */
    public V mo149098a(@Nullable Object obj, @NotNull InterfaceC36574n<?> property) {
        C35645f0.m144276p(property, "property");
        return this.f149399a;
    }

    @Override // w50.InterfaceC41136f
    /* renamed from: b */
    public void mo166424b(@Nullable Object obj, @NotNull InterfaceC36574n<?> property, V v11) {
        C35645f0.m144276p(property, "property");
        V v12 = this.f149399a;
        if (mo147907d(property, v12, v11)) {
            this.f149399a = v11;
            mo166423c(property, v12, v11);
        }
    }

    /* renamed from: c */
    public void mo166423c(@NotNull InterfaceC36574n<?> property, V v11, V v12) {
        C35645f0.m144276p(property, "property");
    }

    /* renamed from: d */
    public boolean mo147907d(@NotNull InterfaceC36574n<?> property, V v11, V v12) {
        C35645f0.m144276p(property, "property");
        return true;
    }

    @NotNull
    public String toString() {
        return "ObservableProperty(value=" + this.f149399a + ')';
    }

    public AbstractC41133c(V v11) {
        this.f149399a = v11;
    }
}
