package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7536j1<T> extends AbstractC7520h1<T> {

    /* renamed from: y */
    public final Function<T, List> f23335y;

    public C7536j1(String str, int i9, long j9, String str2, String str3, Type type, Method method, Function<T, List> function, Type type2, Class cls) {
        super(str, type, i9, j9, str2, str3, type2, cls, null, method);
        this.f23335y = function;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        JSONWriter jSONWriter2;
        int i9 = 0;
        try {
            List list = (List) this.f23335y.apply(t9);
            if (list == null) {
                if (((this.f23246d | jSONWriter.m6990f0()) & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullListAsEmpty.mask)) == 0) {
                    return false;
                }
                m25005B(jSONWriter);
                jSONWriter.mo7012m1();
                return true;
            }
            if ((this.f23246d & JSONWriter.Feature.NotWriteEmptyArray.mask) != 0 && list.isEmpty()) {
                return false;
            }
            m25005B(jSONWriter);
            Class<?> cls = null;
            if (!jSONWriter.mo7044w0()) {
                jSONWriter.mo6986d1();
                InterfaceC7577o2 interfaceC7577o2Mo25018e = null;
                while (i9 < list.size()) {
                    if (i9 != 0) {
                        jSONWriter.mo7045w1();
                    }
                    Object obj = list.get(i9);
                    if (obj == null) {
                        jSONWriter.mo6995g2();
                    } else {
                        Class<?> cls2 = obj.getClass();
                        if (cls2 != cls) {
                            interfaceC7577o2Mo25018e = mo25018e(jSONWriter, cls2);
                            cls = cls2;
                        }
                        interfaceC7577o2Mo25018e.mo6506y(jSONWriter, obj);
                    }
                    i9++;
                }
                jSONWriter.mo6996h();
                return true;
            }
            int size = list.size();
            jSONWriter.mo6988e1(size);
            InterfaceC7577o2 interfaceC7577o2Mo25018e2 = null;
            while (i9 < size) {
                Object obj2 = list.get(i9);
                if (obj2 == null) {
                    jSONWriter.mo6995g2();
                    jSONWriter2 = jSONWriter;
                } else {
                    Class<?> cls3 = obj2.getClass();
                    if (cls3 != cls) {
                        interfaceC7577o2Mo25018e2 = mo25018e(jSONWriter, cls3);
                        cls = cls3;
                    }
                    InterfaceC7577o2 interfaceC7577o2 = interfaceC7577o2Mo25018e2;
                    jSONWriter2 = jSONWriter;
                    interfaceC7577o2.mo6503m(jSONWriter2, obj2, null, this.f23299t, 0L);
                    interfaceC7577o2Mo25018e2 = interfaceC7577o2;
                }
                i9++;
                jSONWriter = jSONWriter2;
            }
            return true;
        } catch (RuntimeException e10) {
            if (jSONWriter.m7034t0()) {
                return false;
            }
            throw e10;
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        List list = (List) this.f23335y.apply(t9);
        if (list == null) {
            jSONWriter.mo6995g2();
            return;
        }
        int i9 = 0;
        Class<?> cls = null;
        if (jSONWriter.mo7044w0()) {
            int size = list.size();
            jSONWriter.mo6988e1(size);
            InterfaceC7577o2 interfaceC7577o2Mo25018e = null;
            while (i9 < size) {
                Object obj = list.get(i9);
                if (obj == null) {
                    jSONWriter.mo6995g2();
                } else {
                    Class<?> cls2 = obj.getClass();
                    if (cls2 != cls) {
                        interfaceC7577o2Mo25018e = mo25018e(jSONWriter, cls2);
                        cls = cls2;
                    }
                    interfaceC7577o2Mo25018e.mo6506y(jSONWriter, obj);
                }
                i9++;
            }
            return;
        }
        jSONWriter.mo6986d1();
        InterfaceC7577o2 interfaceC7577o2Mo25018e2 = null;
        while (i9 < list.size()) {
            if (i9 != 0) {
                jSONWriter.mo7045w1();
            }
            Object obj2 = list.get(i9);
            if (obj2 == null) {
                jSONWriter.mo6995g2();
            } else {
                Class<?> cls3 = obj2.getClass();
                if (cls3 != cls) {
                    interfaceC7577o2Mo25018e2 = mo25018e(jSONWriter, cls3);
                    cls = cls3;
                }
                interfaceC7577o2Mo25018e2.mo6506y(jSONWriter, obj2);
            }
            i9++;
        }
        jSONWriter.mo6996h();
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(T t9) {
        return this.f23335y.apply(t9);
    }
}
