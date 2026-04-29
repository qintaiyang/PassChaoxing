package com.alibaba.fastjson2.reader;

import com.alibaba.android.arouter.utils.C3734b;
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
public class C4165w2<T> extends AbstractC4030k<T> {

    /* renamed from: u */
    public InterfaceC4144u3 f8657u;

    /* renamed from: v */
    public BiConsumer f8658v;

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: A */
    public InterfaceC4144u3 mo10707A(JSONReader.C3837b c3837b) throws NoSuchMethodException, SecurityException {
        if (this.f8283o != null) {
            return this.f8283o;
        }
        InterfaceC4144u3 interfaceC4144u3M10882t = AbstractC4030k.m10882t(this.f8272d, this.f8271c, this.f8274f, null);
        if (interfaceC4144u3M10882t != null) {
            this.f8283o = interfaceC4144u3M10882t;
            return interfaceC4144u3M10882t;
        }
        if (Map.class.isAssignableFrom(this.f8271c)) {
            InterfaceC4144u3 interfaceC4144u3M10702o = C3935b9.m10702o(this.f8272d, this.f8271c, this.f8273e);
            this.f8283o = interfaceC4144u3M10702o;
            return interfaceC4144u3M10702o;
        }
        if (Collection.class.isAssignableFrom(this.f8271c)) {
            InterfaceC4144u3 interfaceC4144u3M10871G = C4028j8.m10871G(this.f8272d, this.f8271c, this.f8273e);
            this.f8283o = interfaceC4144u3M10871G;
            return interfaceC4144u3M10871G;
        }
        InterfaceC4144u3 interfaceC4144u3M10186l = c3837b.m10186l(this.f8272d);
        this.f8283o = interfaceC4144u3M10186l;
        return interfaceC4144u3M10186l;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: B */
    public InterfaceC4144u3 mo10708B(JSONReader jSONReader) throws NoSuchMethodException, SecurityException {
        if (this.f8283o != null) {
            return this.f8283o;
        }
        InterfaceC4144u3 interfaceC4144u3M10882t = AbstractC4030k.m10882t(this.f8272d, this.f8271c, this.f8274f, null);
        if (interfaceC4144u3M10882t != null) {
            this.f8283o = interfaceC4144u3M10882t;
            return interfaceC4144u3M10882t;
        }
        Class cls = this.f8271c;
        if (cls != null && Map.class.isAssignableFrom(cls)) {
            InterfaceC4144u3 interfaceC4144u3M10702o = C3935b9.m10702o(this.f8272d, this.f8271c, this.f8273e);
            this.f8283o = interfaceC4144u3M10702o;
            return interfaceC4144u3M10702o;
        }
        Class cls2 = this.f8271c;
        if (cls2 == null || !Collection.class.isAssignableFrom(cls2)) {
            InterfaceC4144u3 interfaceC4144u3M10028B0 = jSONReader.m10028B0(this.f8272d);
            this.f8283o = interfaceC4144u3M10028B0;
            return interfaceC4144u3M10028B0;
        }
        InterfaceC4144u3 interfaceC4144u3M10871G = C4028j8.m10871G(this.f8272d, this.f8271c, this.f8273e);
        this.f8283o = interfaceC4144u3M10871G;
        return interfaceC4144u3M10871G;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        if (this.f8657u == null) {
            this.f8657u = mo10708B(jSONReader);
        }
        Object objMo9751K = jSONReader.mo10062S0() ? this.f8657u.mo9751K(jSONReader, this.f8272d, this.f8270b, this.f8273e) : this.f8657u.mo9758e(jSONReader, this.f8272d, this.f8270b, this.f8273e);
        Function functionMo9761i = this.f8657u.mo9761i();
        return functionMo9761i != null ? functionMo9761i.apply(objMo9751K) : objMo9751K;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0103  */
    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo10688I(JSONReader jSONReader, T t11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Member member;
        Object objMo9758e;
        if (!this.f8280l) {
            long jM10184j = jSONReader.m10153t0().m10184j();
            if ((JSONReader.Feature.IgnoreNoneSerializable.mask & jM10184j) != 0) {
                jSONReader.mo10137o3();
                return;
            } else if ((jM10184j & JSONReader.Feature.ErrorOnNoneSerializable.mask) != 0) {
                throw new JSONException("not support none-Serializable");
            }
        }
        InterfaceC4144u3 interfaceC4144u3M10882t = this.f8657u;
        if (interfaceC4144u3M10882t == null) {
            interfaceC4144u3M10882t = AbstractC4030k.m10882t(this.f8272d, this.f8271c, this.f8274f, this.f8278j);
            if (interfaceC4144u3M10882t != null) {
                this.f8657u = interfaceC4144u3M10882t;
            } else {
                interfaceC4144u3M10882t = jSONReader.m10153t0().m10186l(this.f8272d);
                this.f8657u = interfaceC4144u3M10882t;
            }
        }
        if (jSONReader.mo10079Y0()) {
            String strMo10098d3 = jSONReader.mo10098d3();
            if ("..".equals(strMo10098d3)) {
                mo10691i(t11, t11);
                return;
            } else {
                m10888o(jSONReader, t11, strMo10098d3);
                return;
            }
        }
        try {
            if (jSONReader.mo10139p1()) {
                objMo9758e = this.f8271c == C4088p2.m10956a() ? OptionalInt.empty() : this.f8271c == C4110r2.m10967a() ? OptionalLong.empty() : this.f8271c == C4132t2.m10971a() ? OptionalDouble.empty() : this.f8271c == C4019j.m10860a() ? Optional.empty() : null;
            } else if (!jSONReader.mo10062S0()) {
                objMo9758e = interfaceC4144u3M10882t.mo9758e(jSONReader, this.f8272d, this.f8270b, this.f8273e);
            } else if (this.f8271c == Object.class) {
                InterfaceC4144u3 interfaceC4144u3Mo10122l0 = jSONReader.mo10122l0(Object.class, 0L, this.f8273e);
                objMo9758e = interfaceC4144u3Mo10122l0 != null ? interfaceC4144u3Mo10122l0.mo9751K(jSONReader, this.f8272d, this.f8270b, this.f8273e) : jSONReader.mo10083Z1();
            } else {
                objMo9758e = interfaceC4144u3M10882t.mo9751K(jSONReader, this.f8272d, this.f8270b, this.f8273e);
            }
            mo10691i(t11, objMo9758e);
            if (this.f8285q) {
                BeanUtils.m11066Y(objMo9758e, t11);
            }
        } catch (JSONSchemaValidException e11) {
            throw e11;
        } catch (Exception e12) {
            e = e12;
            member = this.f8276h;
            if (member == null) {
                member = this.f8275g;
            }
            throw new JSONException(jSONReader.mo10047K0("read field '" + member.getDeclaringClass().getName() + C3734b.f7400h + member.getName()), e);
        } catch (IllegalAccessError e13) {
            e = e13;
            member = this.f8276h;
            if (member == null) {
            }
            throw new JSONException(jSONReader.mo10047K0("read field '" + member.getDeclaringClass().getName() + C3734b.f7400h + member.getName()), e);
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: L */
    public void mo10714L(JSONReader jSONReader, T t11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!this.f8280l && jSONReader.mo10037F0() != -110) {
            long jM10184j = jSONReader.m10153t0().m10184j();
            if ((JSONReader.Feature.IgnoreNoneSerializable.mask & jM10184j) != 0) {
                jSONReader.mo10137o3();
                return;
            } else if ((jM10184j & JSONReader.Feature.ErrorOnNoneSerializable.mask) != 0) {
                throw new JSONException("not support none-Serializable");
            }
        }
        if (this.f8657u == null) {
            this.f8657u = jSONReader.m10153t0().m10186l(this.f8272d);
        }
        if (!jSONReader.mo10079Y0()) {
            mo10691i(t11, this.f8657u.mo9751K(jSONReader, this.f8272d, this.f8270b, this.f8273e));
            return;
        }
        String strMo10098d3 = jSONReader.mo10098d3();
        if ("..".equals(strMo10098d3)) {
            mo10691i(t11, t11);
        } else {
            m10888o(jSONReader, t11, strMo10098d3);
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        JSONSchema jSONSchema = this.f8279k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(obj);
        }
        if (obj != null || (this.f8273e & JSONReader.Feature.IgnoreSetNullValue.mask) == 0) {
            if (this.f8271c == Character.TYPE && (obj instanceof String)) {
                String str = (String) obj;
                obj = str.length() > 0 ? Character.valueOf(str.charAt(0)) : (char) 0;
            }
            BiConsumer biConsumer = this.f8658v;
            if (biConsumer != null) {
                biConsumer.accept(t11, obj);
                return;
            }
            try {
                Method method = this.f8275g;
                if (method != null) {
                    method.invoke(t11, obj);
                    return;
                }
                try {
                    this.f8276h.set(t11, obj);
                } catch (Exception e11) {
                    throw new JSONException("set " + this.f8270b + " error", e11);
                }
            } catch (Exception e12) {
                throw new JSONException("set " + this.f8270b + " error", e12);
            }
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: u */
    public InterfaceC4144u3 mo10892u() {
        return this.f8657u;
    }

    public C4165w2(String str, Type type, Class cls, int i11, long j11, String str2, Locale locale, Object obj, JSONSchema jSONSchema, Method method, Field field, BiConsumer biConsumer) {
        super(str, type, cls, i11, j11, str2, locale, obj, jSONSchema, method, field);
        this.f8658v = biConsumer;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: a */
    public void mo10831a(T t11, byte b11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo10691i(t11, Byte.valueOf(b11));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: b */
    public void mo10862b(T t11, char c11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo10691i(t11, Character.valueOf(c11));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: c */
    public void mo10711c(T t11, double d11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo10691i(t11, Double.valueOf(d11));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: d */
    public void mo10712d(T t11, float f11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo10691i(t11, Float.valueOf(f11));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: e */
    public void mo10689e(T t11, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo10691i(t11, Integer.valueOf(i11));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: h */
    public void mo10690h(T t11, long j11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo10691i(t11, Long.valueOf(j11));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: j */
    public void mo10713j(T t11, short s11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo10691i(t11, Short.valueOf(s11));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: k */
    public void mo10706k(T t11, boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo10691i(t11, Boolean.valueOf(z11));
    }
}
