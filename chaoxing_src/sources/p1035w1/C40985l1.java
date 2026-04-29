package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.l1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40985l1<T> extends AbstractC40927e<T> {

    /* renamed from: t */
    public final Function<T, List> f149021t;

    public C40985l1(String str, int i11, long j11, String str2, String str3, Method method, Function<T, List> function, Type type, Class cls) {
        super(str, i11, j11, str2, str3, type, cls, null, method);
        this.f149021t = function;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        int i11 = 0;
        try {
            List list = (List) this.f149021t.apply(t11);
            long jM10272f0 = this.f148903d | jSONWriter.m10272f0();
            if (list == null) {
                if ((jM10272f0 & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullListAsEmpty.mask)) == 0) {
                    return false;
                }
                m166061B(jSONWriter);
                jSONWriter.mo10294m1();
                return true;
            }
            if ((jM10272f0 & JSONWriter.Feature.NotWriteEmptyArray.mask) != 0 && list.isEmpty()) {
                return false;
            }
            m166061B(jSONWriter);
            if (jSONWriter.mo10326w0()) {
                int size = list.size();
                jSONWriter.mo10270e1(size);
                while (i11 < size) {
                    String str = (String) list.get(i11);
                    if (str == null) {
                        jSONWriter.mo10277g2();
                    } else {
                        jSONWriter.mo10305p2(str);
                    }
                    i11++;
                }
                return true;
            }
            jSONWriter.mo10268d1();
            while (i11 < list.size()) {
                if (i11 != 0) {
                    jSONWriter.mo10327w1();
                }
                String str2 = (String) list.get(i11);
                if (str2 == null) {
                    jSONWriter.mo10277g2();
                } else {
                    jSONWriter.mo10305p2(str2);
                }
                i11++;
            }
            jSONWriter.mo10278h();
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
        List list = (List) this.f149021t.apply(t11);
        if (list == null) {
            jSONWriter.mo10277g2();
            return;
        }
        int i11 = 0;
        if (jSONWriter.mo10326w0()) {
            int size = list.size();
            jSONWriter.mo10270e1(size);
            while (i11 < size) {
                String str = (String) list.get(i11);
                if (str == null) {
                    jSONWriter.mo10277g2();
                } else {
                    jSONWriter.mo10305p2(str);
                }
                i11++;
            }
            return;
        }
        jSONWriter.mo10268d1();
        while (i11 < list.size()) {
            if (i11 != 0) {
                jSONWriter.mo10327w1();
            }
            String str2 = (String) list.get(i11);
            if (str2 == null) {
                jSONWriter.mo10277g2();
            } else {
                jSONWriter.mo10305p2(str2);
            }
            i11++;
        }
        jSONWriter.mo10278h();
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(T t11) {
        return this.f149021t.apply(t11);
    }
}
