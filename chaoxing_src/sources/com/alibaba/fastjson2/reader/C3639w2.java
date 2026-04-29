package com.alibaba.fastjson2.reader;

import com.alibaba.android.arouter.utils.C3209b;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONSchemaValidException;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.BeanUtils;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.function.BiConsumer;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.w2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3639w2<T> extends AbstractC3504k<T> {

    /* renamed from: u */
    public InterfaceC3618u3 f6930u;

    /* renamed from: v */
    public BiConsumer f6931v;

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: A */
    public InterfaceC3618u3 mo7425A(JSONReader.C3311b c3311b) throws NoSuchMethodException, SecurityException {
        if (this.f6556o != null) {
            return this.f6556o;
        }
        InterfaceC3618u3 interfaceC3618u3M7600t = AbstractC3504k.m7600t(this.f6545d, this.f6544c, this.f6547f, null);
        if (interfaceC3618u3M7600t != null) {
            this.f6556o = interfaceC3618u3M7600t;
            return interfaceC3618u3M7600t;
        }
        if (Map.class.isAssignableFrom(this.f6544c)) {
            InterfaceC3618u3 interfaceC3618u3M7420o = C3409b9.m7420o(this.f6545d, this.f6544c, this.f6546e);
            this.f6556o = interfaceC3618u3M7420o;
            return interfaceC3618u3M7420o;
        }
        if (Collection.class.isAssignableFrom(this.f6544c)) {
            InterfaceC3618u3 interfaceC3618u3M7589G = C3502j8.m7589G(this.f6545d, this.f6544c, this.f6546e);
            this.f6556o = interfaceC3618u3M7589G;
            return interfaceC3618u3M7589G;
        }
        InterfaceC3618u3 interfaceC3618u3M6904l = c3311b.m6904l(this.f6545d);
        this.f6556o = interfaceC3618u3M6904l;
        return interfaceC3618u3M6904l;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: B */
    public InterfaceC3618u3 mo7426B(JSONReader jSONReader) throws NoSuchMethodException, SecurityException {
        if (this.f6556o != null) {
            return this.f6556o;
        }
        InterfaceC3618u3 interfaceC3618u3M7600t = AbstractC3504k.m7600t(this.f6545d, this.f6544c, this.f6547f, null);
        if (interfaceC3618u3M7600t != null) {
            this.f6556o = interfaceC3618u3M7600t;
            return interfaceC3618u3M7600t;
        }
        Class cls = this.f6544c;
        if (cls != null && Map.class.isAssignableFrom(cls)) {
            InterfaceC3618u3 interfaceC3618u3M7420o = C3409b9.m7420o(this.f6545d, this.f6544c, this.f6546e);
            this.f6556o = interfaceC3618u3M7420o;
            return interfaceC3618u3M7420o;
        }
        Class cls2 = this.f6544c;
        if (cls2 == null || !Collection.class.isAssignableFrom(cls2)) {
            InterfaceC3618u3 interfaceC3618u3M6746B0 = jSONReader.m6746B0(this.f6545d);
            this.f6556o = interfaceC3618u3M6746B0;
            return interfaceC3618u3M6746B0;
        }
        InterfaceC3618u3 interfaceC3618u3M7589G = C3502j8.m7589G(this.f6545d, this.f6544c, this.f6546e);
        this.f6556o = interfaceC3618u3M7589G;
        return interfaceC3618u3M7589G;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        if (this.f6930u == null) {
            this.f6930u = mo7426B(jSONReader);
        }
        Object objMo6463K = jSONReader.mo6780S0() ? this.f6930u.mo6463K(jSONReader, this.f6545d, this.f6543b, this.f6546e) : this.f6930u.mo6470e(jSONReader, this.f6545d, this.f6543b, this.f6546e);
        Function functionMo6473i = this.f6930u.mo6473i();
        return functionMo6473i != null ? functionMo6473i.apply(objMo6463K) : objMo6463K;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0103  */
    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo7406I(JSONReader jSONReader, T t9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Member member;
        Object objMo6470e;
        if (!this.f6553l) {
            long jM6902j = jSONReader.m6871t0().m6902j();
            if ((JSONReader.Feature.IgnoreNoneSerializable.mask & jM6902j) != 0) {
                jSONReader.mo6855o3();
                return;
            } else if ((jM6902j & JSONReader.Feature.ErrorOnNoneSerializable.mask) != 0) {
                throw new JSONException("not support none-Serializable");
            }
        }
        InterfaceC3618u3 interfaceC3618u3M7600t = this.f6930u;
        if (interfaceC3618u3M7600t == null) {
            interfaceC3618u3M7600t = AbstractC3504k.m7600t(this.f6545d, this.f6544c, this.f6547f, this.f6551j);
            if (interfaceC3618u3M7600t != null) {
                this.f6930u = interfaceC3618u3M7600t;
            } else {
                interfaceC3618u3M7600t = jSONReader.m6871t0().m6904l(this.f6545d);
                this.f6930u = interfaceC3618u3M7600t;
            }
        }
        if (jSONReader.mo6797Y0()) {
            String strMo6816d3 = jSONReader.mo6816d3();
            if ("..".equals(strMo6816d3)) {
                mo7409i(t9, t9);
                return;
            } else {
                m7606o(jSONReader, t9, strMo6816d3);
                return;
            }
        }
        try {
            if (jSONReader.mo6857p1()) {
                objMo6470e = this.f6544c == C3562p2.m7674a() ? OptionalInt.empty() : this.f6544c == C3584r2.m7685a() ? OptionalLong.empty() : this.f6544c == C3606t2.m7689a() ? OptionalDouble.empty() : this.f6544c == C3493j.m7578a() ? Optional.empty() : null;
            } else if (!jSONReader.mo6780S0()) {
                objMo6470e = interfaceC3618u3M7600t.mo6470e(jSONReader, this.f6545d, this.f6543b, this.f6546e);
            } else if (this.f6544c == Object.class) {
                InterfaceC3618u3 interfaceC3618u3Mo6840l0 = jSONReader.mo6840l0(Object.class, 0L, this.f6546e);
                objMo6470e = interfaceC3618u3Mo6840l0 != null ? interfaceC3618u3Mo6840l0.mo6463K(jSONReader, this.f6545d, this.f6543b, this.f6546e) : jSONReader.mo6801Z1();
            } else {
                objMo6470e = interfaceC3618u3M7600t.mo6463K(jSONReader, this.f6545d, this.f6543b, this.f6546e);
            }
            mo7409i(t9, objMo6470e);
            if (this.f6558q) {
                BeanUtils.m7784Y(objMo6470e, t9);
            }
        } catch (JSONSchemaValidException e10) {
            throw e10;
        } catch (Exception e11) {
            e = e11;
            member = this.f6549h;
            if (member == null) {
                member = this.f6548g;
            }
            throw new JSONException(jSONReader.mo6765K0("read field '" + member.getDeclaringClass().getName() + C3209b.f5673h + member.getName()), e);
        } catch (IllegalAccessError e12) {
            e = e12;
            member = this.f6549h;
            if (member == null) {
            }
            throw new JSONException(jSONReader.mo6765K0("read field '" + member.getDeclaringClass().getName() + C3209b.f5673h + member.getName()), e);
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: L */
    public void mo7432L(JSONReader jSONReader, T t9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!this.f6553l && jSONReader.mo6755F0() != -110) {
            long jM6902j = jSONReader.m6871t0().m6902j();
            if ((JSONReader.Feature.IgnoreNoneSerializable.mask & jM6902j) != 0) {
                jSONReader.mo6855o3();
                return;
            } else if ((jM6902j & JSONReader.Feature.ErrorOnNoneSerializable.mask) != 0) {
                throw new JSONException("not support none-Serializable");
            }
        }
        if (this.f6930u == null) {
            this.f6930u = jSONReader.m6871t0().m6904l(this.f6545d);
        }
        if (!jSONReader.mo6797Y0()) {
            mo7409i(t9, this.f6930u.mo6463K(jSONReader, this.f6545d, this.f6543b, this.f6546e));
            return;
        }
        String strMo6816d3 = jSONReader.mo6816d3();
        if ("..".equals(strMo6816d3)) {
            mo7409i(t9, t9);
        } else {
            m7606o(jSONReader, t9, strMo6816d3);
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        JSONSchema jSONSchema = this.f6552k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(obj);
        }
        if (obj != null || (this.f6546e & JSONReader.Feature.IgnoreSetNullValue.mask) == 0) {
            if (this.f6544c == Character.TYPE && (obj instanceof String)) {
                String str = (String) obj;
                obj = str.length() > 0 ? Character.valueOf(str.charAt(0)) : (char) 0;
            }
            BiConsumer biConsumer = this.f6931v;
            if (biConsumer != null) {
                biConsumer.accept(t9, obj);
                return;
            }
            try {
                Method method = this.f6548g;
                if (method != null) {
                    method.invoke(t9, obj);
                    return;
                }
                try {
                    this.f6549h.set(t9, obj);
                } catch (Exception e10) {
                    throw new JSONException("set " + this.f6543b + " error", e10);
                }
            } catch (Exception e11) {
                throw new JSONException("set " + this.f6543b + " error", e11);
            }
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: u */
    public InterfaceC3618u3 mo7610u() {
        return this.f6930u;
    }

    public C3639w2(String str, Type type, Class cls, int i9, long j9, String str2, Locale locale, Object obj, JSONSchema jSONSchema, Method method, Field field, BiConsumer biConsumer) {
        super(str, type, cls, i9, j9, str2, locale, obj, jSONSchema, method, field);
        this.f6931v = biConsumer;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: a */
    public void mo7549a(T t9, byte b2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo7409i(t9, Byte.valueOf(b2));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: b */
    public void mo7580b(T t9, char c10) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo7409i(t9, Character.valueOf(c10));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: c */
    public void mo7429c(T t9, double d10) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo7409i(t9, Double.valueOf(d10));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: d */
    public void mo7430d(T t9, float f10) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo7409i(t9, Float.valueOf(f10));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: e */
    public void mo7407e(T t9, int i9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo7409i(t9, Integer.valueOf(i9));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: h */
    public void mo7408h(T t9, long j9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo7409i(t9, Long.valueOf(j9));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: j */
    public void mo7431j(T t9, short s9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo7409i(t9, Short.valueOf(s9));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: k */
    public void mo7424k(T t9, boolean z9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo7409i(t9, Boolean.valueOf(z9));
    }
}
