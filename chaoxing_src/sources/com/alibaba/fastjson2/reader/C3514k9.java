package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Locale;
import java.util.Optional;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.k9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3514k9 extends AbstractC3398aa {

    /* renamed from: h */
    public static final C3514k9 f6625h = new C3514k9(null, null, null);

    /* renamed from: c */
    public final String f6626c;

    /* renamed from: d */
    public final Locale f6627d;

    /* renamed from: e */
    public final Type f6628e;

    /* renamed from: f */
    public final Class f6629f;

    /* renamed from: g */
    public InterfaceC3618u3 f6630g;

    /* renamed from: c */
    public static C3514k9 m7616c(Type type, String str, Locale locale) {
        return type == null ? f6625h : new C3514k9(type, str, locale);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        Object objMo6463K;
        Type type2 = this.f6628e;
        if (type2 == null) {
            objMo6463K = jSONReader.mo6801Z1();
        } else {
            if (this.f6630g == null) {
                String str = this.f6626c;
                InterfaceC3618u3 interfaceC3618u3M7600t = str != null ? AbstractC3504k.m7600t(type2, this.f6629f, str, this.f6627d) : null;
                if (interfaceC3618u3M7600t == null) {
                    this.f6630g = jSONReader.m6746B0(this.f6628e);
                } else {
                    this.f6630g = interfaceC3618u3M7600t;
                }
            }
            objMo6463K = this.f6630g.mo6463K(jSONReader, this.f6628e, obj, 0L);
        }
        return objMo6463K == null ? Optional.empty() : Optional.of(objMo6463K);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        Object objMo6470e;
        Type type2 = this.f6628e;
        if (type2 == null) {
            objMo6470e = jSONReader.mo6801Z1();
        } else {
            if (this.f6630g == null) {
                String str = this.f6626c;
                InterfaceC3618u3 interfaceC3618u3M7600t = str != null ? AbstractC3504k.m7600t(type2, this.f6629f, str, this.f6627d) : null;
                if (interfaceC3618u3M7600t == null) {
                    this.f6630g = jSONReader.m6746B0(this.f6628e);
                } else {
                    this.f6630g = interfaceC3618u3M7600t;
                }
            }
            objMo6470e = this.f6630g.mo6470e(jSONReader, this.f6628e, obj, 0L);
        }
        return objMo6470e == null ? Optional.empty() : Optional.of(objMo6470e);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3514k9(Type type, String str, Locale locale) {
        Type type2;
        super(C3493j.m7578a());
        if (type instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                type2 = actualTypeArguments[0];
            } else {
                type2 = null;
            }
        }
        this.f6628e = type2;
        this.f6629f = C3745s0.m7908f(type2);
        this.f6626c = str;
        this.f6627d = locale;
    }
}
