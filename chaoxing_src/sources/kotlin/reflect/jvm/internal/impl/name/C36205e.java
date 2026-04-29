package kotlin.reflect.jvm.internal.impl.name;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFqNamesUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FqNamesUtil.kt\norg/jetbrains/kotlin/name/FqNamesUtilKt\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,86:1\n515#2:87\n500#2,6:88\n1#3:94\n*S KotlinDebug\n*F\n+ 1 FqNamesUtil.kt\norg/jetbrains/kotlin/name/FqNamesUtilKt\n*L\n73#1:87\n73#1:88,6\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.name.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36205e {
    /* renamed from: c */
    public static final boolean m147328c(String str, String str2) {
        return C36670g0.m149884J2(str, str2, false, 2, null) && str.charAt(str2.length()) == '.';
    }

    /* renamed from: e */
    public static final boolean m147330e(@Nullable String str) {
        if (str == null) {
            return false;
        }
        State state = State.BEGINNING;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            int i12 = a.f135301a[state.ordinal()];
            if (i12 == 1 || i12 == 2) {
                if (!Character.isJavaIdentifierStart(cCharAt)) {
                    return false;
                }
                state = State.MIDDLE;
            } else if (i12 != 3) {
                continue;
            } else if (cCharAt == '.') {
                state = State.AFTER_DOT;
            } else if (!Character.isJavaIdentifierPart(cCharAt)) {
                return false;
            }
        }
        return state != State.AFTER_DOT;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.name.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f135301a;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.BEGINNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.AFTER_DOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.MIDDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f135301a = iArr;
        }
    }

    @Nullable
    /* renamed from: a */
    public static final <V> V m147326a(@NotNull C36203c c36203c, @NotNull Map<C36203c, ? extends V> values) {
        Object next;
        C35645f0.m144276p(c36203c, "<this>");
        C35645f0.m144276p(values, "values");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<C36203c, ? extends V> entry : values.entrySet()) {
            C36203c key = entry.getKey();
            if (C35645f0.m144267g(c36203c, key) || m147327b(c36203c, key)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            linkedHashMap = null;
        }
        if (linkedHashMap == null) {
            return null;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int length = m147332g((C36203c) ((Map.Entry) next).getKey(), c36203c).m147303b().length();
                do {
                    Object next2 = it.next();
                    int length2 = m147332g((C36203c) ((Map.Entry) next2).getKey(), c36203c).m147303b().length();
                    if (length > length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 != null) {
            return (V) entry2.getValue();
        }
        return null;
    }

    /* renamed from: b */
    public static final boolean m147327b(@NotNull C36203c c36203c, @NotNull C36203c packageName) {
        C35645f0.m144276p(c36203c, "<this>");
        C35645f0.m144276p(packageName, "packageName");
        return C35645f0.m144267g(m147331f(c36203c), packageName);
    }

    /* renamed from: d */
    public static final boolean m147329d(@NotNull C36203c c36203c, @NotNull C36203c packageName) {
        C35645f0.m144276p(c36203c, "<this>");
        C35645f0.m144276p(packageName, "packageName");
        if (C35645f0.m144267g(c36203c, packageName) || packageName.m147305d()) {
            return true;
        }
        String strM147303b = c36203c.m147303b();
        C35645f0.m144275o(strM147303b, "this.asString()");
        String strM147303b2 = packageName.m147303b();
        C35645f0.m144275o(strM147303b2, "packageName.asString()");
        return m147328c(strM147303b, strM147303b2);
    }

    @Nullable
    /* renamed from: f */
    public static final C36203c m147331f(@NotNull C36203c c36203c) {
        C35645f0.m144276p(c36203c, "<this>");
        if (c36203c.m147305d()) {
            return null;
        }
        return c36203c.m147306e();
    }

    @NotNull
    /* renamed from: g */
    public static final C36203c m147332g(@NotNull C36203c c36203c, @NotNull C36203c prefix) {
        C35645f0.m144276p(c36203c, "<this>");
        C35645f0.m144276p(prefix, "prefix");
        if (!m147329d(c36203c, prefix) || prefix.m147305d()) {
            return c36203c;
        }
        if (C35645f0.m144267g(c36203c, prefix)) {
            C36203c ROOT = C36203c.f135291c;
            C35645f0.m144275o(ROOT, "ROOT");
            return ROOT;
        }
        String strM147303b = c36203c.m147303b();
        C35645f0.m144275o(strM147303b, "asString()");
        String strSubstring = strM147303b.substring(prefix.m147303b().length() + 1);
        C35645f0.m144275o(strSubstring, "this as java.lang.String).substring(startIndex)");
        return new C36203c(strSubstring);
    }
}
