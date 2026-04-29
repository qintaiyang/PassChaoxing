package p002a1;

import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a1.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final /* synthetic */ class C0030f0 {
    /* renamed from: a */
    public static InterfaceC0032g0 m109a(final InterfaceC0032g0 interfaceC0032g0, final InterfaceC0032g0 interfaceC0032g02) {
        return new InterfaceC0032g0() { // from class: a1.b0
            @Override // p002a1.InterfaceC0032g0
            /* renamed from: a */
            public final Object mo102a(Object obj, String str, Object obj2) {
                return interfaceC0032g02.mo102a(obj, str, interfaceC0032g0.mo102a(obj, str, obj2));
            }
        };
    }

    /* renamed from: c */
    public static /* synthetic */ Object m111c(String str, Function function, Object obj, String str2, Object obj2) {
        return (str == null || str.equals(str2)) ? function.apply(obj2) : obj2;
    }

    /* renamed from: d */
    public static /* synthetic */ Object m112d(String str, Map map, Object obj, String str2, Object obj2) {
        Object obj3;
        return ((str == null || str.equals(str2)) && ((obj3 = map.get(obj2)) != null || map.containsKey(obj2))) ? obj3 : obj2;
    }

    /* renamed from: e */
    public static /* synthetic */ Object m113e(Predicate predicate, Function function, Object obj, String str, Object obj2) {
        return (predicate == null || predicate.test(str)) ? function.apply(obj2) : obj2;
    }

    /* renamed from: f */
    public static InterfaceC0032g0 m114f(final String str, final Map map) {
        return new InterfaceC0032g0() { // from class: a1.d0
            @Override // p002a1.InterfaceC0032g0
            /* renamed from: a */
            public final Object mo102a(Object obj, String str2, Object obj2) {
                return C0030f0.m112d(str, map, obj, str2, obj2);
            }
        };
    }

    /* renamed from: g */
    public static InterfaceC0032g0 m115g(final String str, final Function function) {
        return new InterfaceC0032g0() { // from class: a1.c0
            @Override // p002a1.InterfaceC0032g0
            /* renamed from: a */
            public final Object mo102a(Object obj, String str2, Object obj2) {
                return C0030f0.m111c(str, function, obj, str2, obj2);
            }
        };
    }

    /* renamed from: h */
    public static InterfaceC0032g0 m116h(final Predicate<String> predicate, final Function function) {
        return new InterfaceC0032g0() { // from class: a1.e0
            @Override // p002a1.InterfaceC0032g0
            /* renamed from: a */
            public final Object mo102a(Object obj, String str, Object obj2) {
                return C0030f0.m113e(predicate, function, obj, str, obj2);
            }
        };
    }
}
