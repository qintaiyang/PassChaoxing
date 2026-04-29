package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;
import p50.InterfaceC38930o;
import uz.C40592d;
import w60.C41138a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36041s {

    /* renamed from: a */
    @NotNull
    public static final C36041s f134839a = new C36041s();

    /* renamed from: b */
    @InterfaceC38922g
    @NotNull
    public static final C36203c f134840b;

    /* renamed from: c */
    @InterfaceC38922g
    @NotNull
    public static final C36202b f134841c;

    /* renamed from: d */
    @NotNull
    public static final C36202b f134842d;

    /* renamed from: e */
    @NotNull
    public static final C36202b f134843e;

    static {
        C36203c c36203c = new C36203c("kotlin.jvm.JvmField");
        f134840b = c36203c;
        C36202b c36202bM147291m = C36202b.m147291m(c36203c);
        C35645f0.m144275o(c36202bM147291m, "topLevel(JVM_FIELD_ANNOTATION_FQ_NAME)");
        f134841c = c36202bM147291m;
        C36202b c36202bM147291m2 = C36202b.m147291m(new C36203c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        C35645f0.m144275o(c36202bM147291m2, "topLevel(FqName(\"kotlin.….ReflectionFactoryImpl\"))");
        f134842d = c36202bM147291m2;
        C36202b c36202bM147289e = C36202b.m147289e("kotlin/jvm/internal/RepeatableContainer");
        C35645f0.m144275o(c36202bM147289e, "fromString(\"kotlin/jvm/i…nal/RepeatableContainer\")");
        f134843e = c36202bM147289e;
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: b */
    public static final String m146327b(@NotNull String propertyName) {
        C35645f0.m144276p(propertyName, "propertyName");
        if (m146331f(propertyName)) {
            return propertyName;
        }
        return C40592d.f148095f + C41138a.m166426a(propertyName);
    }

    @InterfaceC38930o
    /* renamed from: c */
    public static final boolean m146328c(@NotNull String name) {
        C35645f0.m144276p(name, "name");
        return C36670g0.m149884J2(name, C40592d.f148095f, false, 2, null) || C36670g0.m149884J2(name, "is", false, 2, null);
    }

    @InterfaceC38930o
    /* renamed from: d */
    public static final boolean m146329d(@NotNull String name) {
        C35645f0.m144276p(name, "name");
        return C36670g0.m149884J2(name, C40592d.f148097h, false, 2, null);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: e */
    public static final String m146330e(@NotNull String propertyName) {
        String strM166426a;
        C35645f0.m144276p(propertyName, "propertyName");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C40592d.f148097h);
        if (m146331f(propertyName)) {
            strM166426a = propertyName.substring(2);
            C35645f0.m144275o(strM166426a, "this as java.lang.String).substring(startIndex)");
        } else {
            strM166426a = C41138a.m166426a(propertyName);
        }
        sb2.append(strM166426a);
        return sb2.toString();
    }

    @InterfaceC38930o
    /* renamed from: f */
    public static final boolean m146331f(@NotNull String name) {
        C35645f0.m144276p(name, "name");
        if (!C36670g0.m149884J2(name, "is", false, 2, null) || name.length() == 2) {
            return false;
        }
        char cCharAt = name.charAt(2);
        return C35645f0.m144280t(97, cCharAt) > 0 || C35645f0.m144280t(cCharAt, 122) > 0;
    }

    @NotNull
    /* renamed from: a */
    public final C36202b m146332a() {
        return f134843e;
    }
}
