package d60;

import h60.InterfaceC33568g;
import h60.InterfaceC33582u;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C35948u;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.InterfaceC36004j;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d60.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C32404d implements InterfaceC36004j {

    /* renamed from: a */
    @NotNull
    public final ClassLoader f125408a;

    public C32404d(@NotNull ClassLoader classLoader) {
        C35645f0.m144276p(classLoader, "classLoader");
        this.f125408a = classLoader;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.InterfaceC36004j
    @Nullable
    /* renamed from: a */
    public Set<String> mo132028a(@NotNull C36203c packageFqName) {
        C35645f0.m144276p(packageFqName, "packageFqName");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.InterfaceC36004j
    @Nullable
    /* renamed from: b */
    public InterfaceC33568g mo132029b(@NotNull InterfaceC36004j.a request) {
        C35645f0.m144276p(request, "request");
        C36202b c36202bM146021a = request.m146021a();
        C36203c c36203cM147296h = c36202bM146021a.m147296h();
        C35645f0.m144275o(c36203cM147296h, "classId.packageFqName");
        String strM147303b = c36202bM146021a.m147297i().m147303b();
        C35645f0.m144275o(strM147303b, "classId.relativeClassName.asString()");
        String strM149946y2 = C36670g0.m149946y2(strM147303b, '.', '$', false, 4, null);
        if (!c36203cM147296h.m147305d()) {
            strM149946y2 = c36203cM147296h.m147303b() + '.' + strM149946y2;
        }
        Class<?> clsM132031a = C32405e.m132031a(this.f125408a, strM149946y2);
        if (clsM132031a != null) {
            return new ReflectJavaClass(clsM132031a);
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.InterfaceC36004j
    @Nullable
    /* renamed from: c */
    public InterfaceC33582u mo132030c(@NotNull C36203c fqName, boolean z11) {
        C35645f0.m144276p(fqName, "fqName");
        return new C35948u(fqName);
    }
}
