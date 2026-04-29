package w50;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC36574n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w50.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41132b<T> implements InterfaceC41136f<Object, T> {

    /* renamed from: a */
    @Nullable
    public T f149398a;

    @Override // w50.InterfaceC41136f, w50.InterfaceC41135e
    @NotNull
    /* renamed from: a */
    public T mo149098a(@Nullable Object obj, @NotNull InterfaceC36574n<?> property) {
        C35645f0.m144276p(property, "property");
        T t11 = this.f149398a;
        if (t11 != null) {
            return t11;
        }
        throw new IllegalStateException("Property " + property.getName() + " should be initialized before get.");
    }

    @Override // w50.InterfaceC41136f
    /* renamed from: b */
    public void mo166424b(@Nullable Object obj, @NotNull InterfaceC36574n<?> property, @NotNull T value) {
        C35645f0.m144276p(property, "property");
        C35645f0.m144276p(value, "value");
        this.f149398a = value;
    }

    @NotNull
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("NotNullProperty(");
        if (this.f149398a != null) {
            str = "value=" + this.f149398a;
        } else {
            str = "value not initialized yet";
        }
        sb2.append(str);
        sb2.append(')');
        return sb2.toString();
    }
}
