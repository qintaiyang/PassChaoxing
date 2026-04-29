package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40969j1<T> extends AbstractC40953h1<T> {

    /* renamed from: y */
    public final Function<T, List> f148992y;

    public C40969j1(String str, int i11, long j11, String str2, String str3, Type type, Method method, Function<T, List> function, Type type2, Class cls) {
        super(str, type, i11, j11, str2, str3, type2, cls, null, method);
        this.f148992y = function;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        JSONWriter jSONWriter2;
        int i11 = 0;
        try {
            List list = (List) this.f148992y.apply(t11);
            if (list == null) {
                if (((this.f148903d | jSONWriter.m10272f0()) & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullListAsEmpty.mask)) == 0) {
                    return false;
                }
                m166061B(jSONWriter);
                jSONWriter.mo10294m1();
                return true;
            }
            if ((this.f148903d & JSONWriter.Feature.NotWriteEmptyArray.mask) != 0 && list.isEmpty()) {
                return false;
            }
            m166061B(jSONWriter);
            Class<?> cls = null;
            if (!jSONWriter.mo10326w0()) {
                jSONWriter.mo10268d1();
                InterfaceC41010o2 interfaceC41010o2Mo166074e = null;
                while (i11 < list.size()) {
                    if (i11 != 0) {
                        jSONWriter.mo10327w1();
                    }
                    Object obj = list.get(i11);
                    if (obj == null) {
                        jSONWriter.mo10277g2();
                    } else {
                        Class<?> cls2 = obj.getClass();
                        if (cls2 != cls) {
                            interfaceC41010o2Mo166074e = mo166074e(jSONWriter, cls2);
                            cls = cls2;
                        }
                        interfaceC41010o2Mo166074e.mo9794y(jSONWriter, obj);
                    }
                    i11++;
                }
                jSONWriter.mo10278h();
                return true;
            }
            int size = list.size();
            jSONWriter.mo10270e1(size);
            InterfaceC41010o2 interfaceC41010o2Mo166074e2 = null;
            while (i11 < size) {
                Object obj2 = list.get(i11);
                if (obj2 == null) {
                    jSONWriter.mo10277g2();
                    jSONWriter2 = jSONWriter;
                } else {
                    Class<?> cls3 = obj2.getClass();
                    if (cls3 != cls) {
                        interfaceC41010o2Mo166074e2 = mo166074e(jSONWriter, cls3);
                        cls = cls3;
                    }
                    InterfaceC41010o2 interfaceC41010o2 = interfaceC41010o2Mo166074e2;
                    jSONWriter2 = jSONWriter;
                    interfaceC41010o2.mo9791m(jSONWriter2, obj2, null, this.f148956t, 0L);
                    interfaceC41010o2Mo166074e2 = interfaceC41010o2;
                }
                i11++;
                jSONWriter = jSONWriter2;
            }
            return true;
        } catch (RuntimeException e11) {
            if (jSONWriter.m10316t0()) {
                return false;
            }
            throw e11;
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        List list = (List) this.f148992y.apply(t11);
        if (list == null) {
            jSONWriter.mo10277g2();
            return;
        }
        int i11 = 0;
        Class<?> cls = null;
        if (jSONWriter.mo10326w0()) {
            int size = list.size();
            jSONWriter.mo10270e1(size);
            InterfaceC41010o2 interfaceC41010o2Mo166074e = null;
            while (i11 < size) {
                Object obj = list.get(i11);
                if (obj == null) {
                    jSONWriter.mo10277g2();
                } else {
                    Class<?> cls2 = obj.getClass();
                    if (cls2 != cls) {
                        interfaceC41010o2Mo166074e = mo166074e(jSONWriter, cls2);
                        cls = cls2;
                    }
                    interfaceC41010o2Mo166074e.mo9794y(jSONWriter, obj);
                }
                i11++;
            }
            return;
        }
        jSONWriter.mo10268d1();
        InterfaceC41010o2 interfaceC41010o2Mo166074e2 = null;
        while (i11 < list.size()) {
            if (i11 != 0) {
                jSONWriter.mo10327w1();
            }
            Object obj2 = list.get(i11);
            if (obj2 == null) {
                jSONWriter.mo10277g2();
            } else {
                Class<?> cls3 = obj2.getClass();
                if (cls3 != cls) {
                    interfaceC41010o2Mo166074e2 = mo166074e(jSONWriter, cls3);
                    cls = cls3;
                }
                interfaceC41010o2Mo166074e2.mo9794y(jSONWriter, obj2);
            }
            i11++;
        }
        jSONWriter.mo10278h();
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(T t11) {
        return this.f148992y.apply(t11);
    }
}
