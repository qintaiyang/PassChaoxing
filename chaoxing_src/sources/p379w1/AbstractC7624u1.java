package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.u1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7624u1<T> extends AbstractC7584p1<T> {

    /* renamed from: A */
    public final Type f23535A;

    /* renamed from: B */
    public final Class f23536B;

    /* renamed from: C */
    public volatile InterfaceC7577o2 f23537C;

    /* renamed from: D */
    public boolean f23538D;

    @Override // p379w1.AbstractC7584p1, p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        try {
            Object objMo24935a = mo24935a(t9);
            if (objMo24935a != null) {
                InterfaceC7577o2 interfaceC7577o2Mo25019h = mo25019h(jSONWriter, this.f23536B);
                m25005B(jSONWriter);
                if (jSONWriter.mo7044w0()) {
                    interfaceC7577o2Mo25019h.mo6503m(jSONWriter, objMo24935a, this.f23243a, this.f23535A, this.f23246d);
                } else {
                    interfaceC7577o2Mo25019h.mo6499c(jSONWriter, objMo24935a, this.f23243a, this.f23535A, this.f23246d);
                }
                return true;
            }
            if (((this.f23246d | jSONWriter.m6990f0()) & JSONWriter.Feature.WriteNulls.mask) == 0) {
                return false;
            }
            m25005B(jSONWriter);
            if (this.f23536B.isArray()) {
                jSONWriter.mo7012m1();
            } else {
                jSONWriter.mo6995g2();
            }
            return true;
        } catch (RuntimeException e10) {
            if (jSONWriter.m7034t0()) {
                return false;
            }
            throw e10;
        }
    }

    @Override // p379w1.AbstractC7584p1, p379w1.AbstractC7494e
    /* renamed from: h */
    public InterfaceC7577o2 mo25019h(JSONWriter jSONWriter, Class cls) {
        if (this.f23536B != cls) {
            return super.mo25019h(jSONWriter, cls);
        }
        if (this.f23537C != null) {
            return this.f23537C;
        }
        InterfaceC7577o2 interfaceC7577o2Mo25019h = super.mo25019h(jSONWriter, cls);
        this.f23537C = interfaceC7577o2Mo25019h;
        return interfaceC7577o2Mo25019h;
    }

    public AbstractC7624u1(String str, int i9, long j9, String str2, String str3, Type type, Class cls, Field field, Method method) {
        super(str, i9, j9, str2, str3, type, cls, field, method);
        this.f23535A = type;
        this.f23536B = cls;
        this.f23538D = !C7484c7.m24963l(cls);
    }

    @Override // p379w1.AbstractC7584p1, p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        boolean z9;
        JSONWriter jSONWriter2;
        Object objMo24935a = mo24935a(t9);
        if (objMo24935a == null) {
            jSONWriter.mo6995g2();
            return;
        }
        if (this.f23538D && jSONWriter.m7047x0()) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            if (objMo24935a == t9) {
                jSONWriter.mo7016n2("..");
                return;
            }
            String strM6978a1 = jSONWriter.m6978a1(this.f23243a, objMo24935a);
            if (strM6978a1 != null) {
                jSONWriter.mo7016n2(strM6978a1);
                jSONWriter.m6971X0(objMo24935a);
                return;
            }
        }
        InterfaceC7577o2 interfaceC7577o2Mo25019h = mo25019h(jSONWriter, this.f23536B);
        if (jSONWriter.mo7044w0()) {
            jSONWriter2 = jSONWriter;
            interfaceC7577o2Mo25019h.mo6503m(jSONWriter2, objMo24935a, this.f23243a, this.f23535A, this.f23246d);
        } else {
            jSONWriter2 = jSONWriter;
            interfaceC7577o2Mo25019h.mo6499c(jSONWriter2, objMo24935a, this.f23243a, this.f23535A, this.f23246d);
        }
        if (z9) {
            jSONWriter2.m6971X0(objMo24935a);
        }
    }
}
