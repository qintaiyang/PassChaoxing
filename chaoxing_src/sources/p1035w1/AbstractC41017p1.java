package p1035w1;

import androidx.concurrent.futures.C0995a;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.umeng.analytics.pro.C30777bt;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Currency;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p1035w1.C40939f3;
import p1141z0.C41821c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.p1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC41017p1<T> extends AbstractC40927e<T> {

    /* renamed from: y */
    public static final AtomicReferenceFieldUpdater<AbstractC41017p1, Class> f149100y = AtomicReferenceFieldUpdater.newUpdater(AbstractC41017p1.class, Class.class, "t");

    /* renamed from: z */
    public static final AtomicReferenceFieldUpdater<AbstractC41017p1, InterfaceC41010o2> f149101z = AtomicReferenceFieldUpdater.newUpdater(AbstractC41017p1.class, InterfaceC41010o2.class, C30777bt.f117964aN);

    /* renamed from: t */
    public volatile Class f149102t;

    /* renamed from: u */
    public volatile InterfaceC41010o2 f149103u;

    /* renamed from: v */
    public final boolean f149104v;

    /* renamed from: w */
    public final boolean f149105w;

    /* renamed from: x */
    public final boolean f149106x;

    @Override // p1035w1.AbstractC40927e
    /* renamed from: b */
    public InterfaceC41010o2 mo166071b() {
        return this.f149103u;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: h */
    public InterfaceC41010o2 mo166075h(JSONWriter jSONWriter, Class cls) {
        InterfaceC41010o2 interfaceC41010o2M166060i;
        if (this.f149102t == null || this.f149103u == C40939f3.b.f148939b) {
            if (this.f148905f == null) {
                JSONWriter.C3839a c3839aM10265c0 = jSONWriter.m10265c0();
                interfaceC41010o2M166060i = c3839aM10265c0.m10365q().m166029j(cls, cls, ((this.f148903d | c3839aM10265c0.m10358j()) & JSONWriter.Feature.FieldBased.mask) != 0);
            } else {
                interfaceC41010o2M166060i = null;
            }
            if (interfaceC41010o2M166060i == null) {
                interfaceC41010o2M166060i = AbstractC40927e.m166060i(this.f148901b, this.f148902c, this.f148905f, null, cls);
            }
            if (interfaceC41010o2M166060i != null) {
                if (this.f149103u == null && C0995a.m1537a(f149100y, this, null, cls)) {
                    C0995a.m1537a(f149101z, this, null, interfaceC41010o2M166060i);
                }
                return interfaceC41010o2M166060i;
            }
            boolean zM1537a = C0995a.m1537a(f149100y, this, null, cls);
            InterfaceC41010o2 interfaceC41010o2M10290l0 = jSONWriter.m10290l0(cls);
            if (zM1537a) {
                C0995a.m1537a(f149101z, this, null, interfaceC41010o2M10290l0);
            }
            return interfaceC41010o2M10290l0;
        }
        boolean z11 = this.f149102t == cls;
        if (!z11 && this.f149102t.isPrimitive()) {
            if ((this.f149102t == Integer.TYPE && cls == Integer.class) || ((this.f149102t == Long.TYPE && cls == Long.class) || ((this.f149102t == Boolean.TYPE && cls == Boolean.class) || ((this.f149102t == Short.TYPE && cls == Short.class) || ((this.f149102t == Byte.TYPE && cls == Byte.class) || ((this.f149102t == Float.TYPE && cls == Float.class) || ((this.f149102t == Double.TYPE && cls == Double.class) || (this.f149102t == Character.TYPE && cls == Character.class)))))))) {
                z = true;
            }
            z11 = z;
        }
        if (!z11) {
            return Map.class.isAssignableFrom(cls) ? this.f148902c.isAssignableFrom(cls) ? C40989l5.m166122e(this.f148901b, cls) : C40989l5.m166120a(cls) : jSONWriter.m10290l0(cls);
        }
        if (this.f149103u != null) {
            return this.f149103u;
        }
        InterfaceC41010o2 interfaceC41010o2M166122e = Map.class.isAssignableFrom(cls) ? this.f148902c.isAssignableFrom(cls) ? C40989l5.m166122e(this.f148901b, cls) : C40989l5.m166120a(cls) : jSONWriter.m10290l0(cls);
        C0995a.m1537a(f149101z, this, null, interfaceC41010o2M166122e);
        return interfaceC41010o2M166122e;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: p */
    public boolean mo166081p() {
        return this.f149104v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) throws IOException {
        JSONWriter jSONWriter2;
        long jM10272f0 = this.f148903d | jSONWriter.m10272f0();
        if (!this.f148913n && (JSONWriter.Feature.IgnoreNoneSerializable.mask & jM10272f0) != 0) {
            return false;
        }
        try {
            Object objMo165991a = mo165991a(t11);
            if (objMo165991a == null) {
                if ((JSONWriter.Feature.WriteNulls.mask & jM10272f0) == 0 || (jM10272f0 & JSONWriter.Feature.NotWriteDefaultValue.mask) != 0) {
                    return false;
                }
                m166061B(jSONWriter);
                if (this.f149105w) {
                    jSONWriter.mo10294m1();
                } else if (this.f149106x) {
                    jSONWriter.m10280h2();
                } else {
                    Class cls = this.f148902c;
                    if (cls == Appendable.class || cls == StringBuffer.class || cls == StringBuilder.class) {
                        jSONWriter.mo10315s2();
                    } else {
                        jSONWriter.mo10277g2();
                    }
                }
                return true;
            }
            if ((JSONWriter.Feature.IgnoreNoneSerializable.mask & jM10272f0) != 0 && !(objMo165991a instanceof Serializable)) {
                return false;
            }
            boolean zM10332y0 = jSONWriter.m10332y0(objMo165991a);
            if (zM10332y0) {
                if (objMo165991a == t11) {
                    m166061B(jSONWriter);
                    jSONWriter.mo10298n2("..");
                    return true;
                }
                String strM10263b1 = jSONWriter.m10263b1(this, objMo165991a);
                if (strM10263b1 != null) {
                    m166061B(jSONWriter);
                    jSONWriter.mo10298n2(strM10263b1);
                    jSONWriter.m10253X0(objMo165991a);
                    return true;
                }
            }
            Class<?> cls2 = objMo165991a.getClass();
            if (cls2 == byte[].class) {
                m166082r(jSONWriter, (byte[]) objMo165991a);
                return true;
            }
            InterfaceC41010o2 interfaceC41010o2Mo166075h = mo166075h(jSONWriter, cls2);
            if (interfaceC41010o2Mo166075h == null) {
                throw new JSONException("get objectWriter error : " + cls2);
            }
            if (this.f149104v) {
                if (objMo165991a instanceof Map) {
                    for (Map.Entry entry : ((Map) objMo165991a).entrySet()) {
                        String string = entry.getKey().toString();
                        Object value = entry.getValue();
                        if (value != null || (JSONWriter.Feature.WriteNulls.mask & jM10272f0) != 0) {
                            jSONWriter.mo10258Z1(string);
                            jSONWriter.mo10324v1();
                            if (value == null) {
                                jSONWriter.mo10277g2();
                            } else {
                                jSONWriter.m10290l0(value.getClass()).mo9794y(jSONWriter, value);
                            }
                        }
                    }
                    if (zM10332y0) {
                        jSONWriter.m10253X0(objMo165991a);
                    }
                    return true;
                }
                if (interfaceC41010o2Mo166075h instanceof C41018p2) {
                    Iterator<AbstractC40927e> it = ((C41018p2) interfaceC41010o2Mo166075h).f149113g.iterator();
                    while (it.hasNext()) {
                        it.next().mo165992q(jSONWriter, objMo165991a);
                    }
                    return true;
                }
            }
            m166061B(jSONWriter);
            boolean zMo10326w0 = jSONWriter.mo10326w0();
            long j11 = this.f148903d;
            if ((JSONWriter.Feature.BeanToArray.mask & j11) == 0) {
                jSONWriter2 = jSONWriter;
                if (zMo10326w0) {
                    interfaceC41010o2Mo166075h.mo9791m(jSONWriter2, objMo165991a, this.f148900a, this.f148901b, j11);
                } else {
                    interfaceC41010o2Mo166075h.mo9787c(jSONWriter2, objMo165991a, this.f148900a, this.f148901b, j11);
                }
            } else if (zMo10326w0) {
                jSONWriter2 = jSONWriter;
                interfaceC41010o2Mo166075h.mo9795z(jSONWriter2, objMo165991a, this.f148900a, this.f148901b, j11);
            } else {
                jSONWriter2 = jSONWriter;
                interfaceC41010o2Mo166075h.mo9781H(jSONWriter2, objMo165991a, this.f148900a, this.f148901b, j11);
            }
            if (zM10332y0) {
                jSONWriter2.m10253X0(objMo165991a);
            }
            return true;
        } catch (RuntimeException e11) {
            if (jSONWriter.m10316t0()) {
                return false;
            }
            throw e11;
        }
    }

    public AbstractC41017p1(String str, int i11, long j11, String str2, String str3, Type type, Class cls, Field field, Method method) {
        boolean z11;
        super(str, i11, j11, str2, str3, type, cls, field, method);
        if ((j11 & C41821c.f151789p) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f149104v = z11;
        if (cls == Currency.class) {
            this.f149102t = cls;
            this.f149103u = C40972j4.f149001d;
        }
        this.f149105w = cls.isArray() || Collection.class.isAssignableFrom(cls) || cls == AtomicLongArray.class || cls == AtomicIntegerArray.class;
        this.f149106x = Number.class.isAssignableFrom(cls);
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        InterfaceC41010o2 interfaceC41010o2M10290l0;
        boolean z11;
        JSONWriter jSONWriter2;
        Object objMo165991a = mo165991a(t11);
        if (objMo165991a == null) {
            jSONWriter.mo10277g2();
            return;
        }
        Class<?> cls = objMo165991a.getClass();
        if (this.f149102t == null) {
            this.f149102t = cls;
            interfaceC41010o2M10290l0 = jSONWriter.m10290l0(cls);
            C0995a.m1537a(f149101z, this, null, interfaceC41010o2M10290l0);
        } else if (this.f149102t == cls) {
            interfaceC41010o2M10290l0 = this.f149103u;
        } else {
            interfaceC41010o2M10290l0 = jSONWriter.m10290l0(cls);
        }
        if (interfaceC41010o2M10290l0 != null) {
            if (jSONWriter.m10329x0() && !C40917c7.m166019l(cls)) {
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
            if (jSONWriter.mo10326w0()) {
                if (jSONWriter.m10307q0()) {
                    InterfaceC41010o2 interfaceC41010o2 = interfaceC41010o2M10290l0;
                    jSONWriter2 = jSONWriter;
                    interfaceC41010o2.mo9795z(jSONWriter2, objMo165991a, this.f148900a, this.f148902c, this.f148903d);
                } else {
                    InterfaceC41010o2 interfaceC41010o22 = interfaceC41010o2M10290l0;
                    jSONWriter2 = jSONWriter;
                    interfaceC41010o22.mo9791m(jSONWriter2, objMo165991a, this.f148900a, this.f148902c, this.f148903d);
                }
            } else {
                InterfaceC41010o2 interfaceC41010o23 = interfaceC41010o2M10290l0;
                jSONWriter2 = jSONWriter;
                interfaceC41010o23.mo9787c(jSONWriter2, objMo165991a, this.f148900a, this.f148902c, this.f148903d);
            }
            if (z11) {
                jSONWriter2.m10253X0(objMo165991a);
                return;
            }
            return;
        }
        throw new JSONException("get value writer error, valueType : " + cls);
    }
}
