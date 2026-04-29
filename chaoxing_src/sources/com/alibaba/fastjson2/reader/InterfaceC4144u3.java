package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;
import java.util.function.Function;
import p1035w1.C41018p2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.u3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC4144u3<T> {

    /* renamed from: a */
    public static final long f8626a = C4279x.m11246a(C41018p2.f149107x);

    /* renamed from: A */
    long mo9748A();

    /* renamed from: D */
    T mo9749D(JSONReader jSONReader, Type type, Object obj, long j11);

    /* renamed from: I */
    T mo9750I(long j11);

    /* renamed from: K */
    T mo9751K(JSONReader jSONReader, Type type, Object obj, long j11);

    /* renamed from: L */
    T mo9752L();

    /* renamed from: O */
    T mo9753O(JSONReader jSONReader);

    /* renamed from: P */
    T mo9754P(JSONReader jSONReader, long j11);

    /* renamed from: Q */
    String mo9755Q();

    /* renamed from: S */
    T mo9756S(JSONReader jSONReader, Type type, Object obj, long j11);

    /* renamed from: b */
    long mo9757b();

    /* renamed from: e */
    T mo9758e(JSONReader jSONReader, Type type, Object obj, long j11);

    /* renamed from: f */
    Class<T> mo9759f();

    /* renamed from: g */
    T mo9760g(Map map, JSONReader.Feature... featureArr);

    /* renamed from: i */
    Function mo9761i();

    /* renamed from: k */
    AbstractC4030k mo9762k(long j11);

    /* renamed from: n */
    AbstractC4030k mo9763n(long j11);

    /* renamed from: p */
    T mo9764p(Collection collection);

    /* renamed from: q */
    T mo9765q(Map<Long, Object> map);

    /* renamed from: r */
    InterfaceC4144u3 mo9766r(ObjectReaderProvider objectReaderProvider, long j11);

    /* renamed from: s */
    T mo9767s(Map map, long j11);

    /* renamed from: u */
    AbstractC4030k mo9768u(String str);

    /* renamed from: v */
    boolean mo9769v(Object obj, String str, long j11, long j12);

    /* renamed from: w */
    InterfaceC4144u3 mo9770w(JSONReader.C3837b c3837b, long j11);

    /* renamed from: x */
    boolean mo9771x(Object obj, String str, long j11, int i11);
}
