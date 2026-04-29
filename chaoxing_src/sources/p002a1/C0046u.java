package p002a1;

import com.alibaba.fastjson2.PropertyNamingStrategy;
import com.alibaba.fastjson2.util.BeanUtils;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a1.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final /* synthetic */ class C0046u {
    /* renamed from: a */
    public static InterfaceC0047v m132a(final InterfaceC0047v interfaceC0047v, final InterfaceC0047v interfaceC0047v2) {
        return new InterfaceC0047v() { // from class: a1.r
            @Override // p002a1.InterfaceC0047v
            /* renamed from: f */
            public final String mo131f(Object obj, String str, Object obj2) {
                return interfaceC0047v2.mo131f(obj, interfaceC0047v.mo131f(obj, str, obj2), obj2);
            }
        };
    }

    /* renamed from: e */
    public static InterfaceC0047v m136e(final PropertyNamingStrategy propertyNamingStrategy) {
        return new InterfaceC0047v() { // from class: a1.s
            @Override // p002a1.InterfaceC0047v
            /* renamed from: f */
            public final String mo131f(Object obj, String str, Object obj2) {
                return BeanUtils.m11099v(str, propertyNamingStrategy.name());
            }
        };
    }

    /* renamed from: f */
    public static InterfaceC0047v m137f(final Function<String, String> function) {
        return new InterfaceC0047v() { // from class: a1.t
            @Override // p002a1.InterfaceC0047v
            /* renamed from: f */
            public final String mo131f(Object obj, String str, Object obj2) {
                return C0046u.m135d(function, obj, str, obj2);
            }
        };
    }

    /* renamed from: d */
    public static /* synthetic */ String m135d(Function function, Object obj, String str, Object obj2) {
        return (String) function.apply(str);
    }
}
