package d60;

import h60.InterfaceC33568g;
import java.io.InputStream;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36114n;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.C36336a;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.C36338c;
import m60.C37674e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReflectKotlinClassFinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectKotlinClassFinder.kt\norg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClassFinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1#2:63\n*E\n"})
/* renamed from: d60.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C32407g implements InterfaceC36114n {

    /* renamed from: a */
    @NotNull
    public final ClassLoader f125412a;

    /* renamed from: b */
    @NotNull
    public final C36338c f125413b;

    public C32407g(@NotNull ClassLoader classLoader) {
        C35645f0.m144276p(classLoader, "classLoader");
        this.f125412a = classLoader;
        this.f125413b = new C36338c();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36114n
    @Nullable
    /* renamed from: a */
    public InterfaceC36114n.a mo132038a(@NotNull InterfaceC33568g javaClass, @NotNull C37674e jvmMetadataVersion) {
        String strM147303b;
        C35645f0.m144276p(javaClass, "javaClass");
        C35645f0.m144276p(jvmMetadataVersion, "jvmMetadataVersion");
        C36203c c36203cMo135856d = javaClass.mo135856d();
        if (c36203cMo135856d == null || (strM147303b = c36203cMo135856d.m147303b()) == null) {
            return null;
        }
        return m132041d(strM147303b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36378p
    @Nullable
    /* renamed from: b */
    public InputStream mo132039b(@NotNull C36203c packageFqName) {
        C35645f0.m144276p(packageFqName, "packageFqName");
        if (packageFqName.m147310i(C35803h.f134010u)) {
            return this.f125413b.m148355a(C36336a.f135772r.m148352r(packageFqName));
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36114n
    @Nullable
    /* renamed from: c */
    public InterfaceC36114n.a mo132040c(@NotNull C36202b classId, @NotNull C37674e jvmMetadataVersion) {
        C35645f0.m144276p(classId, "classId");
        C35645f0.m144276p(jvmMetadataVersion, "jvmMetadataVersion");
        return m132041d(C32408h.m132043b(classId));
    }

    /* renamed from: d */
    public final InterfaceC36114n.a m132041d(String str) {
        C32406f c32406fM132037a;
        Class<?> clsM132031a = C32405e.m132031a(this.f125412a, str);
        if (clsM132031a == null || (c32406fM132037a = C32406f.f125409c.m132037a(clsM132031a)) == null) {
            return null;
        }
        return new InterfaceC36114n.a.b(c32406fM132037a, null, 2, null);
    }
}
