package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Locale;
import java.util.Optional;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.k9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4040k9 extends AbstractC3924aa {

    /* renamed from: h */
    public static final C4040k9 f8352h = new C4040k9(null, null, null);

    /* renamed from: c */
    public final String f8353c;

    /* renamed from: d */
    public final Locale f8354d;

    /* renamed from: e */
    public final Type f8355e;

    /* renamed from: f */
    public final Class f8356f;

    /* renamed from: g */
    public InterfaceC4144u3 f8357g;

    /* renamed from: c */
    public static C4040k9 m10898c(Type type, String str, Locale locale) {
        return type == null ? f8352h : new C4040k9(type, str, locale);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        Object objMo9751K;
        Type type2 = this.f8355e;
        if (type2 == null) {
            objMo9751K = jSONReader.mo10083Z1();
        } else {
            if (this.f8357g == null) {
                String str = this.f8353c;
                InterfaceC4144u3 interfaceC4144u3M10882t = str != null ? AbstractC4030k.m10882t(type2, this.f8356f, str, this.f8354d) : null;
                if (interfaceC4144u3M10882t == null) {
                    this.f8357g = jSONReader.m10028B0(this.f8355e);
                } else {
                    this.f8357g = interfaceC4144u3M10882t;
                }
            }
            objMo9751K = this.f8357g.mo9751K(jSONReader, this.f8355e, obj, 0L);
        }
        return objMo9751K == null ? Optional.empty() : Optional.of(objMo9751K);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        Object objMo9758e;
        Type type2 = this.f8355e;
        if (type2 == null) {
            objMo9758e = jSONReader.mo10083Z1();
        } else {
            if (this.f8357g == null) {
                String str = this.f8353c;
                InterfaceC4144u3 interfaceC4144u3M10882t = str != null ? AbstractC4030k.m10882t(type2, this.f8356f, str, this.f8354d) : null;
                if (interfaceC4144u3M10882t == null) {
                    this.f8357g = jSONReader.m10028B0(this.f8355e);
                } else {
                    this.f8357g = interfaceC4144u3M10882t;
                }
            }
            objMo9758e = this.f8357g.mo9758e(jSONReader, this.f8355e, obj, 0L);
        }
        return objMo9758e == null ? Optional.empty() : Optional.of(objMo9758e);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4040k9(Type type, String str, Locale locale) {
        Type type2;
        super(C4019j.m10860a());
        if (type instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                type2 = actualTypeArguments[0];
            } else {
                type2 = null;
            }
        }
        this.f8355e = type2;
        this.f8356f = C4271s0.m11190f(type2);
        this.f8353c = str;
        this.f8354d = locale;
    }
}
