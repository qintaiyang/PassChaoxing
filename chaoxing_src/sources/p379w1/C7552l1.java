package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.l1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7552l1<T> extends AbstractC7494e<T> {

    /* renamed from: t */
    public final Function<T, List> f23364t;

    public C7552l1(String str, int i9, long j9, String str2, String str3, Method method, Function<T, List> function, Type type, Class cls) {
        super(str, i9, j9, str2, str3, type, cls, null, method);
        this.f23364t = function;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        int i9 = 0;
        try {
            List list = (List) this.f23364t.apply(t9);
            long jM6990f0 = this.f23246d | jSONWriter.m6990f0();
            if (list == null) {
                if ((jM6990f0 & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullListAsEmpty.mask)) == 0) {
                    return false;
                }
                m25005B(jSONWriter);
                jSONWriter.mo7012m1();
                return true;
            }
            if ((jM6990f0 & JSONWriter.Feature.NotWriteEmptyArray.mask) != 0 && list.isEmpty()) {
                return false;
            }
            m25005B(jSONWriter);
            if (jSONWriter.mo7044w0()) {
                int size = list.size();
                jSONWriter.mo6988e1(size);
                while (i9 < size) {
                    String str = (String) list.get(i9);
                    if (str == null) {
                        jSONWriter.mo6995g2();
                    } else {
                        jSONWriter.mo7023p2(str);
                    }
                    i9++;
                }
                return true;
            }
            jSONWriter.mo6986d1();
            while (i9 < list.size()) {
                if (i9 != 0) {
                    jSONWriter.mo7045w1();
                }
                String str2 = (String) list.get(i9);
                if (str2 == null) {
                    jSONWriter.mo6995g2();
                } else {
                    jSONWriter.mo7023p2(str2);
                }
                i9++;
            }
            jSONWriter.mo6996h();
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
        List list = (List) this.f23364t.apply(t9);
        if (list == null) {
            jSONWriter.mo6995g2();
            return;
        }
        int i9 = 0;
        if (jSONWriter.mo7044w0()) {
            int size = list.size();
            jSONWriter.mo6988e1(size);
            while (i9 < size) {
                String str = (String) list.get(i9);
                if (str == null) {
                    jSONWriter.mo6995g2();
                } else {
                    jSONWriter.mo7023p2(str);
                }
                i9++;
            }
            return;
        }
        jSONWriter.mo6986d1();
        while (i9 < list.size()) {
            if (i9 != 0) {
                jSONWriter.mo7045w1();
            }
            String str2 = (String) list.get(i9);
            if (str2 == null) {
                jSONWriter.mo6995g2();
            } else {
                jSONWriter.mo7023p2(str2);
            }
            i9++;
        }
        jSONWriter.mo6996h();
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(T t9) {
        return this.f23364t.apply(t9);
    }
}
