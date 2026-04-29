package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.f6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3980f6 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C3980f6 f8103c = new C3980f6();

    /* renamed from: d */
    public static final long f8104d = C4279x.m11246a("java.lang.Class");

    public C3980f6() {
        super(Class.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (!jSONReader.mo10116j1(InterfaceC3877j.a.f7823c) || jSONReader.mo10108g3() == f8104d) {
            return mo9758e(jSONReader, type, obj, j11);
        }
        throw new JSONException(jSONReader.mo10047K0("not support autoType : " + jSONReader.mo10033D0()));
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        long j12;
        long jMo10115i3 = jSONReader.mo10115i3();
        JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
        JSONReader.InterfaceC3836a interfaceC3836aM10180f = c3837bM10153t0.m10180f();
        if (interfaceC3836aM10180f != null) {
            j12 = j11;
            Class<?> clsMo122e = interfaceC3836aM10180f.mo122e(jMo10115i3, Class.class, j12);
            if (clsMo122e == null) {
                clsMo122e = interfaceC3836aM10180f.mo121c(jSONReader.mo10033D0(), Class.class, j12);
            }
            if (clsMo122e != null) {
                return clsMo122e;
            }
        } else {
            j12 = j11;
        }
        String strMo10033D0 = jSONReader.mo10033D0();
        if (((c3837bM10153t0.m10184j() | j12) & JSONReader.Feature.SupportClassForName.mask) != 0) {
            Class clsM11194j = C4271s0.m11194j(strMo10033D0);
            if (clsM11194j != null) {
                return clsM11194j;
            }
            Class<?> clsM10664e = c3837bM10153t0.m10191q().m10664e(strMo10033D0, null, JSONReader.Feature.SupportAutoType.mask);
            if (clsM10664e != null) {
                return clsM10664e;
            }
            throw new JSONException(jSONReader.mo10047K0("class not found " + strMo10033D0));
        }
        throw new JSONException(jSONReader.mo10047K0("not support ClassForName : " + strMo10033D0 + ", you can config 'JSONReader.Feature.SupportClassForName'"));
    }
}
