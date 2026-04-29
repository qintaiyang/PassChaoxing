package p379w1;

import androidx.concurrent.futures.C0800a;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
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
import p379w1.C7506f3;
import p408z0.C7865c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.p1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7584p1<T> extends AbstractC7494e<T> {

    /* renamed from: y */
    public static final AtomicReferenceFieldUpdater<AbstractC7584p1, Class> f23443y = AtomicReferenceFieldUpdater.newUpdater(AbstractC7584p1.class, Class.class, DispatchConstants.TIMESTAMP);

    /* renamed from: z */
    public static final AtomicReferenceFieldUpdater<AbstractC7584p1, InterfaceC7577o2> f23444z = AtomicReferenceFieldUpdater.newUpdater(AbstractC7584p1.class, InterfaceC7577o2.class, "u");

    /* renamed from: t */
    public volatile Class f23445t;

    /* renamed from: u */
    public volatile InterfaceC7577o2 f23446u;

    /* renamed from: v */
    public final boolean f23447v;

    /* renamed from: w */
    public final boolean f23448w;

    /* renamed from: x */
    public final boolean f23449x;

    @Override // p379w1.AbstractC7494e
    /* renamed from: b */
    public InterfaceC7577o2 mo25015b() {
        return this.f23446u;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: h */
    public InterfaceC7577o2 mo25019h(JSONWriter jSONWriter, Class cls) {
        InterfaceC7577o2 interfaceC7577o2M25004i;
        if (this.f23445t == null || this.f23446u == C7506f3.b.f23282b) {
            if (this.f23248f == null) {
                JSONWriter.C3313a c3313aM6983c0 = jSONWriter.m6983c0();
                interfaceC7577o2M25004i = c3313aM6983c0.m7083q().m24973j(cls, cls, ((this.f23246d | c3313aM6983c0.m7076j()) & JSONWriter.Feature.FieldBased.mask) != 0);
            } else {
                interfaceC7577o2M25004i = null;
            }
            if (interfaceC7577o2M25004i == null) {
                interfaceC7577o2M25004i = AbstractC7494e.m25004i(this.f23244b, this.f23245c, this.f23248f, null, cls);
            }
            if (interfaceC7577o2M25004i != null) {
                if (this.f23446u == null && C0800a.m601a(f23443y, this, null, cls)) {
                    C0800a.m601a(f23444z, this, null, interfaceC7577o2M25004i);
                }
                return interfaceC7577o2M25004i;
            }
            boolean zM601a = C0800a.m601a(f23443y, this, null, cls);
            InterfaceC7577o2 interfaceC7577o2M7008l0 = jSONWriter.m7008l0(cls);
            if (zM601a) {
                C0800a.m601a(f23444z, this, null, interfaceC7577o2M7008l0);
            }
            return interfaceC7577o2M7008l0;
        }
        boolean z9 = this.f23445t == cls;
        if (!z9 && this.f23445t.isPrimitive()) {
            if ((this.f23445t == Integer.TYPE && cls == Integer.class) || ((this.f23445t == Long.TYPE && cls == Long.class) || ((this.f23445t == Boolean.TYPE && cls == Boolean.class) || ((this.f23445t == Short.TYPE && cls == Short.class) || ((this.f23445t == Byte.TYPE && cls == Byte.class) || ((this.f23445t == Float.TYPE && cls == Float.class) || ((this.f23445t == Double.TYPE && cls == Double.class) || (this.f23445t == Character.TYPE && cls == Character.class)))))))) {
                z = true;
            }
            z9 = z;
        }
        if (!z9) {
            return Map.class.isAssignableFrom(cls) ? this.f23245c.isAssignableFrom(cls) ? C7556l5.m25066e(this.f23244b, cls) : C7556l5.m25064a(cls) : jSONWriter.m7008l0(cls);
        }
        if (this.f23446u != null) {
            return this.f23446u;
        }
        InterfaceC7577o2 interfaceC7577o2M25066e = Map.class.isAssignableFrom(cls) ? this.f23245c.isAssignableFrom(cls) ? C7556l5.m25066e(this.f23244b, cls) : C7556l5.m25064a(cls) : jSONWriter.m7008l0(cls);
        C0800a.m601a(f23444z, this, null, interfaceC7577o2M25066e);
        return interfaceC7577o2M25066e;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: p */
    public boolean mo25025p() {
        return this.f23447v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) throws IOException {
        JSONWriter jSONWriter2;
        long jM6990f0 = this.f23246d | jSONWriter.m6990f0();
        if (!this.f23256n && (JSONWriter.Feature.IgnoreNoneSerializable.mask & jM6990f0) != 0) {
            return false;
        }
        try {
            Object objMo24935a = mo24935a(t9);
            if (objMo24935a == null) {
                if ((JSONWriter.Feature.WriteNulls.mask & jM6990f0) == 0 || (jM6990f0 & JSONWriter.Feature.NotWriteDefaultValue.mask) != 0) {
                    return false;
                }
                m25005B(jSONWriter);
                if (this.f23448w) {
                    jSONWriter.mo7012m1();
                } else if (this.f23449x) {
                    jSONWriter.m6998h2();
                } else {
                    Class cls = this.f23245c;
                    if (cls == Appendable.class || cls == StringBuffer.class || cls == StringBuilder.class) {
                        jSONWriter.mo7033s2();
                    } else {
                        jSONWriter.mo6995g2();
                    }
                }
                return true;
            }
            if ((JSONWriter.Feature.IgnoreNoneSerializable.mask & jM6990f0) != 0 && !(objMo24935a instanceof Serializable)) {
                return false;
            }
            boolean zM7050y0 = jSONWriter.m7050y0(objMo24935a);
            if (zM7050y0) {
                if (objMo24935a == t9) {
                    m25005B(jSONWriter);
                    jSONWriter.mo7016n2("..");
                    return true;
                }
                String strM6981b1 = jSONWriter.m6981b1(this, objMo24935a);
                if (strM6981b1 != null) {
                    m25005B(jSONWriter);
                    jSONWriter.mo7016n2(strM6981b1);
                    jSONWriter.m6971X0(objMo24935a);
                    return true;
                }
            }
            Class<?> cls2 = objMo24935a.getClass();
            if (cls2 == byte[].class) {
                m25026r(jSONWriter, (byte[]) objMo24935a);
                return true;
            }
            InterfaceC7577o2 interfaceC7577o2Mo25019h = mo25019h(jSONWriter, cls2);
            if (interfaceC7577o2Mo25019h == null) {
                throw new JSONException("get objectWriter error : " + cls2);
            }
            if (this.f23447v) {
                if (objMo24935a instanceof Map) {
                    for (Map.Entry entry : ((Map) objMo24935a).entrySet()) {
                        String string = entry.getKey().toString();
                        Object value = entry.getValue();
                        if (value != null || (JSONWriter.Feature.WriteNulls.mask & jM6990f0) != 0) {
                            jSONWriter.mo6976Z1(string);
                            jSONWriter.mo7042v1();
                            if (value == null) {
                                jSONWriter.mo6995g2();
                            } else {
                                jSONWriter.m7008l0(value.getClass()).mo6506y(jSONWriter, value);
                            }
                        }
                    }
                    if (zM7050y0) {
                        jSONWriter.m6971X0(objMo24935a);
                    }
                    return true;
                }
                if (interfaceC7577o2Mo25019h instanceof C7585p2) {
                    Iterator<AbstractC7494e> it = ((C7585p2) interfaceC7577o2Mo25019h).f23456g.iterator();
                    while (it.hasNext()) {
                        it.next().mo24936q(jSONWriter, objMo24935a);
                    }
                    return true;
                }
            }
            m25005B(jSONWriter);
            boolean zMo7044w0 = jSONWriter.mo7044w0();
            long j9 = this.f23246d;
            if ((JSONWriter.Feature.BeanToArray.mask & j9) == 0) {
                jSONWriter2 = jSONWriter;
                if (zMo7044w0) {
                    interfaceC7577o2Mo25019h.mo6503m(jSONWriter2, objMo24935a, this.f23243a, this.f23244b, j9);
                } else {
                    interfaceC7577o2Mo25019h.mo6499c(jSONWriter2, objMo24935a, this.f23243a, this.f23244b, j9);
                }
            } else if (zMo7044w0) {
                jSONWriter2 = jSONWriter;
                interfaceC7577o2Mo25019h.mo6507z(jSONWriter2, objMo24935a, this.f23243a, this.f23244b, j9);
            } else {
                jSONWriter2 = jSONWriter;
                interfaceC7577o2Mo25019h.mo6493H(jSONWriter2, objMo24935a, this.f23243a, this.f23244b, j9);
            }
            if (zM7050y0) {
                jSONWriter2.m6971X0(objMo24935a);
            }
            return true;
        } catch (RuntimeException e10) {
            if (jSONWriter.m7034t0()) {
                return false;
            }
            throw e10;
        }
    }

    public AbstractC7584p1(String str, int i9, long j9, String str2, String str3, Type type, Class cls, Field field, Method method) {
        boolean z9;
        super(str, i9, j9, str2, str3, type, cls, field, method);
        if ((j9 & C7865c.f24529p) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f23447v = z9;
        if (cls == Currency.class) {
            this.f23445t = cls;
            this.f23446u = C7539j4.f23344d;
        }
        this.f23448w = cls.isArray() || Collection.class.isAssignableFrom(cls) || cls == AtomicLongArray.class || cls == AtomicIntegerArray.class;
        this.f23449x = Number.class.isAssignableFrom(cls);
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        InterfaceC7577o2 interfaceC7577o2M7008l0;
        boolean z9;
        JSONWriter jSONWriter2;
        Object objMo24935a = mo24935a(t9);
        if (objMo24935a == null) {
            jSONWriter.mo6995g2();
            return;
        }
        Class<?> cls = objMo24935a.getClass();
        if (this.f23445t == null) {
            this.f23445t = cls;
            interfaceC7577o2M7008l0 = jSONWriter.m7008l0(cls);
            C0800a.m601a(f23444z, this, null, interfaceC7577o2M7008l0);
        } else if (this.f23445t == cls) {
            interfaceC7577o2M7008l0 = this.f23446u;
        } else {
            interfaceC7577o2M7008l0 = jSONWriter.m7008l0(cls);
        }
        if (interfaceC7577o2M7008l0 != null) {
            if (jSONWriter.m7047x0() && !C7484c7.m24963l(cls)) {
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
            if (jSONWriter.mo7044w0()) {
                if (jSONWriter.m7025q0()) {
                    InterfaceC7577o2 interfaceC7577o2 = interfaceC7577o2M7008l0;
                    jSONWriter2 = jSONWriter;
                    interfaceC7577o2.mo6507z(jSONWriter2, objMo24935a, this.f23243a, this.f23245c, this.f23246d);
                } else {
                    InterfaceC7577o2 interfaceC7577o22 = interfaceC7577o2M7008l0;
                    jSONWriter2 = jSONWriter;
                    interfaceC7577o22.mo6503m(jSONWriter2, objMo24935a, this.f23243a, this.f23245c, this.f23246d);
                }
            } else {
                InterfaceC7577o2 interfaceC7577o23 = interfaceC7577o2M7008l0;
                jSONWriter2 = jSONWriter;
                interfaceC7577o23.mo6499c(jSONWriter2, objMo24935a, this.f23243a, this.f23245c, this.f23246d);
            }
            if (z9) {
                jSONWriter2.m6971X0(objMo24935a);
                return;
            }
            return;
        }
        throw new JSONException("get value writer error, valueType : " + cls);
    }
}
