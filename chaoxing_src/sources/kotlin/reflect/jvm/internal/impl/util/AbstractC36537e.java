package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36537e<K, T> extends AbstractC36533a<K, T> {

    /* renamed from: a */
    @NotNull
    public AbstractC36535c<T> f136177a;

    public AbstractC36537e(@NotNull AbstractC36535c<T> arrayMap) {
        C35645f0.m144276p(arrayMap, "arrayMap");
        this.f136177a = arrayMap;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractC36533a
    @NotNull
    /* renamed from: a */
    public final AbstractC36535c<T> mo149084a() {
        return this.f136177a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractC36533a
    /* renamed from: d */
    public final void mo149085d(@NotNull InterfaceC35725d<? extends K> tClass, @NotNull T value) {
        C35645f0.m144276p(tClass, "tClass");
        C35645f0.m144276p(value, "value");
        int iM149082d = mo149053c().m149082d(tClass);
        int iMo149088a = this.f136177a.mo149088a();
        if (iMo149088a == 0) {
            this.f136177a = new C36546n(value, iM149082d);
            return;
        }
        if (iMo149088a == 1) {
            AbstractC36535c<T> abstractC36535c = this.f136177a;
            C35645f0.m144274n(abstractC36535c, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
            C36546n c36546n = (C36546n) abstractC36535c;
            if (c36546n.m149100d() == iM149082d) {
                this.f136177a = new C36546n(value, iM149082d);
                return;
            } else {
                C36536d c36536d = new C36536d();
                this.f136177a = c36536d;
                c36536d.mo149089c(c36546n.m149100d(), c36546n.m149101h());
            }
        }
        this.f136177a.mo149089c(iM149082d, value);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC36537e() {
        C36540h c36540h = C36540h.f136182a;
        C35645f0.m144274n(c36540h, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this(c36540h);
    }
}
