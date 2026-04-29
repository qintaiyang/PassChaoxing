package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.g3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3989g3 extends AbstractC3924aa {

    /* renamed from: c */
    public final Class f8112c;

    /* renamed from: d */
    public final Class f8113d;

    /* renamed from: e */
    public final long f8114e;

    /* renamed from: f */
    public final String f8115f;

    /* renamed from: g */
    public final long f8116g;

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: p */
    public Object mo9764p(Collection collection) {
        int i11;
        Class<?> cls;
        Function functionM10678s;
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.f8113d, collection.size());
        Iterator it = collection.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null && (cls = next.getClass()) != this.f8112c && (functionM10678s = C3885l.m10613q().m10678s(cls, this.f8112c)) != null) {
                next = functionM10678s.apply(next);
            }
            if (this.f8112c.isInstance(next)) {
                i11 = i12 + 1;
                objArr[i12] = next;
            } else {
                InterfaceC4144u3 interfaceC4144u3M10675p = C3885l.m10613q().m10675p(this.f8112c);
                if (next instanceof Map) {
                    next = interfaceC4144u3M10675p.mo9760g((Map) next, new JSONReader.Feature[0]);
                } else if (next instanceof Collection) {
                    next = interfaceC4144u3M10675p.mo9764p((Collection) next);
                } else if (next instanceof Object[]) {
                    next = interfaceC4144u3M10675p.mo9764p(JSONArray.m9909of((Object[]) next));
                } else if (next != null) {
                    Class<?> cls2 = next.getClass();
                    if (!cls2.isArray()) {
                        throw new JSONException("component type not match, expect " + this.f8112c.getName() + ", but " + cls2);
                    }
                    int length = Array.getLength(next);
                    JSONArray jSONArray = new JSONArray(length);
                    for (int i13 = 0; i13 < length; i13++) {
                        jSONArray.add(Array.get(next, i13));
                    }
                    next = interfaceC4144u3M10675p.mo9764p(jSONArray);
                }
                i11 = i12 + 1;
                objArr[i12] = next;
            }
            i12 = i11;
        }
        return objArr;
    }

    public C3989g3(Class cls) {
        super(cls);
        Class<?> componentType = cls.getComponentType();
        this.f8112c = componentType;
        String strM11196l = C4271s0.m11196l(componentType);
        this.f8114e = C4279x.m11246a(strM11196l);
        String str = '[' + strM11196l;
        this.f8115f = str;
        this.f8116g = C4279x.m11246a(str);
        this.f8113d = C4271s0.m11190f(componentType);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        Object objMo10065T1;
        if (jSONReader.mo10037F0() == -110) {
            jSONReader.mo10106g1();
            long jMo10108g3 = jSONReader.mo10108g3();
            if (jMo10108g3 != C3977f3.f8092d && jMo10108g3 != this.f8116g) {
                JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
                if (jSONReader.m10086a1(j11)) {
                    InterfaceC4144u3 interfaceC4144u3M10187m = c3837bM10153t0.m10187m(jMo10108g3);
                    if (interfaceC4144u3M10187m == null) {
                        interfaceC4144u3M10187m = c3837bM10153t0.m10189o(jSONReader.mo10033D0(), this.f7988b, j11);
                    }
                    InterfaceC4144u3 interfaceC4144u3 = interfaceC4144u3M10187m;
                    if (interfaceC4144u3 != null) {
                        return interfaceC4144u3.mo9758e(jSONReader, type, obj, j11);
                    }
                    throw new JSONException(jSONReader.mo10047K0("auotype not support : " + jSONReader.mo10033D0()));
                }
                throw new JSONException(jSONReader.mo10047K0("not support autotype : " + jSONReader.mo10033D0()));
            }
        }
        JSONReader jSONReader2 = jSONReader;
        int iMo10141p3 = jSONReader2.mo10141p3();
        if (iMo10141p3 == -1) {
            return null;
        }
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.f8113d, iMo10141p3);
        for (int i11 = 0; i11 < iMo10141p3; i11++) {
            if (jSONReader2.mo10079Y0()) {
                String strMo10098d3 = jSONReader2.mo10098d3();
                if ("..".equals(strMo10098d3)) {
                    objMo10065T1 = objArr;
                } else {
                    jSONReader2.m10109h(objArr, i11, JSONPath.m9923B(strMo10098d3));
                    objMo10065T1 = null;
                }
            } else {
                InterfaceC4144u3 interfaceC4144u3Mo10122l0 = jSONReader2.mo10122l0(this.f8113d, this.f8114e, j11);
                if (interfaceC4144u3Mo10122l0 != null) {
                    JSONReader jSONReader3 = jSONReader2;
                    objMo10065T1 = interfaceC4144u3Mo10122l0.mo9751K(jSONReader3, null, null, j11);
                    jSONReader2 = jSONReader3;
                } else {
                    objMo10065T1 = jSONReader2.mo10065T1(this.f8112c);
                }
            }
            objArr[i11] = objMo10065T1;
        }
        return objArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10062S0()) {
            return mo9751K(jSONReader, type, obj, 0L);
        }
        if (jSONReader.mo10157u2()) {
            return null;
        }
        if (jSONReader.mo10119k1('[')) {
            Object[] objArrCopyOf = (Object[]) Array.newInstance((Class<?>) this.f8112c, 16);
            int i11 = 0;
            while (!jSONReader.mo10119k1(']')) {
                int i12 = i11 + 1;
                if (i12 - objArrCopyOf.length > 0) {
                    int length = objArrCopyOf.length;
                    int i13 = length + (length >> 1);
                    if (i13 - i12 < 0) {
                        i13 = i12;
                    }
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i13);
                }
                objArrCopyOf[i11] = jSONReader.mo10065T1(this.f8112c);
                jSONReader.mo10119k1(',');
                i11 = i12;
            }
            jSONReader.mo10119k1(',');
            return Arrays.copyOf(objArrCopyOf, i11);
        }
        if (jSONReader.m10126m0() == '\"' && jSONReader.mo10101e3().isEmpty()) {
            return null;
        }
        throw new JSONException(jSONReader.mo10047K0("TODO"));
    }
}
