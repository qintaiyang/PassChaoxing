package p870q1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.AbstractC4030k;
import com.alibaba.fastjson2.reader.C4001h3;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;
import java.util.function.Function;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39159a implements InterfaceC4144u3<GeoJsonPoint> {

    /* renamed from: b */
    public static final C39159a f142387b = new C39159a();

    /* renamed from: c */
    public static final long f142388c = C4279x.m11246a("type");

    /* renamed from: d */
    public static final long f142389d = C4279x.m11246a("Point");

    /* renamed from: e */
    public static final long f142390e = C4279x.m11246a("coordinates");

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: A */
    public /* synthetic */ long mo9748A() {
        return C4001h3.m10847p(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, org.springframework.data.mongodb.core.geo.GeoJsonPoint] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: D */
    public /* synthetic */ GeoJsonPoint mo9749D(JSONReader jSONReader, Type type, Object obj, long j11) {
        return C4001h3.m10849r(this, jSONReader, type, obj, j11);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, org.springframework.data.mongodb.core.geo.GeoJsonPoint] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public /* synthetic */ GeoJsonPoint mo9750I(long j11) {
        return C4001h3.m10835d(this, j11);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, org.springframework.data.mongodb.core.geo.GeoJsonPoint] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public /* synthetic */ GeoJsonPoint mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        return C4001h3.m10850s(this, jSONReader, type, obj, j11);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, org.springframework.data.mongodb.core.geo.GeoJsonPoint] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: L */
    public /* synthetic */ GeoJsonPoint mo9752L() {
        return C4001h3.m10834c(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, org.springframework.data.mongodb.core.geo.GeoJsonPoint] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: O */
    public /* synthetic */ GeoJsonPoint mo9753O(JSONReader jSONReader) {
        return C4001h3.m10851t(this, jSONReader);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, org.springframework.data.mongodb.core.geo.GeoJsonPoint] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: P */
    public /* synthetic */ GeoJsonPoint mo9754P(JSONReader jSONReader, long j11) {
        return C4001h3.m10852u(this, jSONReader, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: Q */
    public /* synthetic */ String mo9755Q() {
        return C4001h3.m10846o(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, org.springframework.data.mongodb.core.geo.GeoJsonPoint] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: S */
    public /* synthetic */ GeoJsonPoint mo9756S(JSONReader jSONReader, Type type, Object obj, long j11) {
        return C4001h3.m10848q(this, jSONReader, type, obj, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: b */
    public /* synthetic */ long mo9757b() {
        return C4001h3.m10841j(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public GeoJsonPoint mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10139p1()) {
            return null;
        }
        jSONReader.mo10146r1();
        double d11 = 0.0d;
        double d12 = 0.0d;
        while (!jSONReader.mo10143q1()) {
            long jMo10136o2 = jSONReader.mo10136o2();
            if (jMo10136o2 == f142388c) {
                if (jSONReader.mo10115i3() != f142389d) {
                    throw new JSONException("not support input type : " + jSONReader.mo10033D0());
                }
            } else if (jMo10136o2 == f142390e) {
                if (jSONReader.mo10119k1('[')) {
                    double dMo10128m2 = jSONReader.mo10128m2();
                    double dMo10128m22 = jSONReader.mo10128m2();
                    if (jSONReader.mo10119k1(']')) {
                        jSONReader.mo10119k1(',');
                        d11 = dMo10128m2;
                        d12 = dMo10128m22;
                    } else {
                        throw new JSONException("coordinates not support input " + jSONReader.m10126m0());
                    }
                } else {
                    throw new JSONException("coordinates not support input " + jSONReader.m10126m0());
                }
            } else {
                jSONReader.mo10137o3();
            }
        }
        jSONReader.mo10119k1(',');
        return new GeoJsonPoint(d11, d12);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: f */
    public /* synthetic */ Class<GeoJsonPoint> mo9759f() {
        return C4001h3.m10845n(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, org.springframework.data.mongodb.core.geo.GeoJsonPoint] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: g */
    public /* synthetic */ GeoJsonPoint mo9760g(Map map, JSONReader.Feature... featureArr) {
        return C4001h3.m10838g(this, map, featureArr);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: i */
    public /* synthetic */ Function mo9761i() {
        return C4001h3.m10840i(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public /* synthetic */ AbstractC4030k mo9762k(long j11) {
        return C4001h3.m10842k(this, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: n */
    public /* synthetic */ AbstractC4030k mo9763n(long j11) {
        return C4001h3.m10844m(this, j11);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, org.springframework.data.mongodb.core.geo.GeoJsonPoint] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: p */
    public /* synthetic */ GeoJsonPoint mo9764p(Collection collection) {
        return C4001h3.m10836e(this, collection);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, org.springframework.data.mongodb.core.geo.GeoJsonPoint] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: q */
    public /* synthetic */ GeoJsonPoint mo9765q(Map map) {
        return C4001h3.m10839h(this, map);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: r */
    public /* synthetic */ InterfaceC4144u3 mo9766r(ObjectReaderProvider objectReaderProvider, long j11) {
        return C4001h3.m10833b(this, objectReaderProvider, j11);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, org.springframework.data.mongodb.core.geo.GeoJsonPoint] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: s */
    public /* synthetic */ GeoJsonPoint mo9767s(Map map, long j11) {
        return C4001h3.m10837f(this, map, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: u */
    public /* synthetic */ AbstractC4030k mo9768u(String str) {
        return C4001h3.m10843l(this, str);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: v */
    public /* synthetic */ boolean mo9769v(Object obj, String str, long j11, long j12) {
        return C4001h3.m10854w(this, obj, str, j11, j12);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: w */
    public /* synthetic */ InterfaceC4144u3 mo9770w(JSONReader.C3837b c3837b, long j11) {
        return C4001h3.m10832a(this, c3837b, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: x */
    public /* synthetic */ boolean mo9771x(Object obj, String str, long j11, int i11) {
        return C4001h3.m10853v(this, obj, str, j11, i11);
    }
}
