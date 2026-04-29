package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;
import java.util.function.Function;
import p379w1.C7585p2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.u3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC3618u3<T> {

    /* renamed from: a */
    public static final long f6899a = C3753x.m7964a(C7585p2.f23450x);

    /* renamed from: A */
    long mo6460A();

    /* renamed from: D */
    T mo6461D(JSONReader jSONReader, Type type, Object obj, long j9);

    /* renamed from: I */
    T mo6462I(long j9);

    /* renamed from: K */
    T mo6463K(JSONReader jSONReader, Type type, Object obj, long j9);

    /* renamed from: L */
    T mo6464L();

    /* renamed from: O */
    T mo6465O(JSONReader jSONReader);

    /* renamed from: P */
    T mo6466P(JSONReader jSONReader, long j9);

    /* renamed from: Q */
    String mo6467Q();

    /* renamed from: S */
    T mo6468S(JSONReader jSONReader, Type type, Object obj, long j9);

    /* renamed from: b */
    long mo6469b();

    /* renamed from: e */
    T mo6470e(JSONReader jSONReader, Type type, Object obj, long j9);

    /* renamed from: f */
    Class<T> mo6471f();

    /* renamed from: g */
    T mo6472g(Map map, JSONReader.Feature... featureArr);

    /* renamed from: i */
    Function mo6473i();

    /* renamed from: k */
    AbstractC3504k mo6474k(long j9);

    /* renamed from: n */
    AbstractC3504k mo6475n(long j9);

    /* renamed from: p */
    T mo6476p(Collection collection);

    /* renamed from: q */
    T mo6477q(Map<Long, Object> map);

    /* renamed from: r */
    InterfaceC3618u3 mo6478r(ObjectReaderProvider objectReaderProvider, long j9);

    /* renamed from: s */
    T mo6479s(Map map, long j9);

    /* renamed from: u */
    AbstractC3504k mo6480u(String str);

    /* renamed from: v */
    boolean mo6481v(Object obj, String str, long j9, long j10);

    /* renamed from: w */
    InterfaceC3618u3 mo6482w(JSONReader.C3311b c3311b, long j9);

    /* renamed from: x */
    boolean mo6483x(Object obj, String str, long j9, int i9);
}
