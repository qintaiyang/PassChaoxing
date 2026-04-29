package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36109i<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36112l<T> f135017a;

    /* renamed from: b */
    public int f135018b;

    /* renamed from: c */
    @Nullable
    public T f135019c;

    /* renamed from: b */
    public void m146616b() {
        if (this.f135019c == null) {
            this.f135018b++;
        }
    }

    /* renamed from: c */
    public void m146617c(@NotNull T objectType) {
        C35645f0.m144276p(objectType, "objectType");
        m146618d(objectType);
    }

    /* renamed from: d */
    public final void m146618d(@NotNull T type) {
        C35645f0.m144276p(type, "type");
        if (this.f135019c == null) {
            if (this.f135018b > 0) {
                type = this.f135017a.mo146645a(C36670g0.m149940v2("[", this.f135018b) + this.f135017a.mo146649e(type));
            }
            this.f135019c = type;
        }
    }

    /* renamed from: e */
    public void m146619e(@NotNull C36206f name, @NotNull T type) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(type, "type");
        m146618d(type);
    }

    /* renamed from: a */
    public void m146615a() {
    }
}
