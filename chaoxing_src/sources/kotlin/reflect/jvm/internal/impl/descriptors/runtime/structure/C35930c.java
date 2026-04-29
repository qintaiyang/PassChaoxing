package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReflectJavaMember.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaMember.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/Java8ParameterNamesLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,105:1\n1#2:106\n11335#3:107\n11670#3,3:108\n*S KotlinDebug\n*F\n+ 1 ReflectJavaMember.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/Java8ParameterNamesLoader\n*L\n100#1:107\n100#1:108,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35930c {

    /* renamed from: a */
    @NotNull
    public static final C35930c f134510a = new C35930c();

    /* renamed from: b */
    @Nullable
    public static a f134511b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.c$a */
    public static final class a {

        /* renamed from: a */
        @Nullable
        public final Method f134512a;

        /* renamed from: b */
        @Nullable
        public final Method f134513b;

        @Nullable
        /* renamed from: a */
        public final Method m145830a() {
            return this.f134513b;
        }

        @Nullable
        /* renamed from: b */
        public final Method m145831b() {
            return this.f134512a;
        }

        public a(@Nullable Method method, @Nullable Method method2) {
            this.f134512a = method;
            this.f134513b = method2;
        }
    }

    @NotNull
    /* renamed from: a */
    public final a m145828a(@NotNull Member member) throws NoSuchMethodException, SecurityException {
        C35645f0.m144276p(member, "member");
        Class<?> cls = member.getClass();
        try {
            return new a(cls.getMethod("getParameters", null), ReflectClassUtilKt.m145797f(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null);
        }
    }

    @Nullable
    /* renamed from: b */
    public final List<String> m145829b(@NotNull Member member) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method methodM145830a;
        C35645f0.m144276p(member, "member");
        a aVarM145828a = f134511b;
        if (aVarM145828a == null) {
            synchronized (this) {
                aVarM145828a = f134511b;
                if (aVarM145828a == null) {
                    aVarM145828a = f134510a.m145828a(member);
                    f134511b = aVarM145828a;
                }
            }
        }
        Method methodM145831b = aVarM145828a.m145831b();
        if (methodM145831b == null || (methodM145830a = aVarM145828a.m145830a()) == null) {
            return null;
        }
        Object objInvoke = methodM145831b.invoke(member, null);
        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
        Object[] objArr = (Object[]) objInvoke;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Object objInvoke2 = methodM145830a.invoke(obj, null);
            C35645f0.m144274n(objInvoke2, "null cannot be cast to non-null type kotlin.String");
            arrayList.add((String) objInvoke2);
        }
        return arrayList;
    }
}
