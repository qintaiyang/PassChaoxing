package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.u1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC41057u1<T> extends AbstractC41017p1<T> {

    /* renamed from: A */
    public final Type f149192A;

    /* renamed from: B */
    public final Class f149193B;

    /* renamed from: C */
    public volatile InterfaceC41010o2 f149194C;

    /* renamed from: D */
    public boolean f149195D;

    @Override // p1035w1.AbstractC41017p1, p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        try {
            Object objMo165991a = mo165991a(t11);
            if (objMo165991a != null) {
                InterfaceC41010o2 interfaceC41010o2Mo166075h = mo166075h(jSONWriter, this.f149193B);
                m166061B(jSONWriter);
                if (jSONWriter.mo10326w0()) {
                    interfaceC41010o2Mo166075h.mo9791m(jSONWriter, objMo165991a, this.f148900a, this.f149192A, this.f148903d);
                } else {
                    interfaceC41010o2Mo166075h.mo9787c(jSONWriter, objMo165991a, this.f148900a, this.f149192A, this.f148903d);
                }
                return true;
            }
            if (((this.f148903d | jSONWriter.m10272f0()) & JSONWriter.Feature.WriteNulls.mask) == 0) {
                return false;
            }
            m166061B(jSONWriter);
            if (this.f149193B.isArray()) {
                jSONWriter.mo10294m1();
            } else {
                jSONWriter.mo10277g2();
            }
            return true;
        } catch (RuntimeException e11) {
            if (jSONWriter.m10316t0()) {
                return false;
            }
            throw e11;
        }
    }

    @Override // p1035w1.AbstractC41017p1, p1035w1.AbstractC40927e
    /* renamed from: h */
    public InterfaceC41010o2 mo166075h(JSONWriter jSONWriter, Class cls) {
        if (this.f149193B != cls) {
            return super.mo166075h(jSONWriter, cls);
        }
        if (this.f149194C != null) {
            return this.f149194C;
        }
        InterfaceC41010o2 interfaceC41010o2Mo166075h = super.mo166075h(jSONWriter, cls);
        this.f149194C = interfaceC41010o2Mo166075h;
        return interfaceC41010o2Mo166075h;
    }

    public AbstractC41057u1(String str, int i11, long j11, String str2, String str3, Type type, Class cls, Field field, Method method) {
        super(str, i11, j11, str2, str3, type, cls, field, method);
        this.f149192A = type;
        this.f149193B = cls;
        this.f149195D = !C40917c7.m166019l(cls);
    }

    @Override // p1035w1.AbstractC41017p1, p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        boolean z11;
        JSONWriter jSONWriter2;
        Object objMo165991a = mo165991a(t11);
        if (objMo165991a == null) {
            jSONWriter.mo10277g2();
            return;
        }
        if (this.f149195D && jSONWriter.m10329x0()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            if (objMo165991a == t11) {
                jSONWriter.mo10298n2("..");
                return;
            }
            String strM10260a1 = jSONWriter.m10260a1(this.f148900a, objMo165991a);
            if (strM10260a1 != null) {
                jSONWriter.mo10298n2(strM10260a1);
                jSONWriter.m10253X0(objMo165991a);
                return;
            }
        }
        InterfaceC41010o2 interfaceC41010o2Mo166075h = mo166075h(jSONWriter, this.f149193B);
        if (jSONWriter.mo10326w0()) {
            jSONWriter2 = jSONWriter;
            interfaceC41010o2Mo166075h.mo9791m(jSONWriter2, objMo165991a, this.f148900a, this.f149192A, this.f148903d);
        } else {
            jSONWriter2 = jSONWriter;
            interfaceC41010o2Mo166075h.mo9787c(jSONWriter2, objMo165991a, this.f148900a, this.f149192A, this.f148903d);
        }
        if (z11) {
            jSONWriter2.m10253X0(objMo165991a);
        }
    }
}
