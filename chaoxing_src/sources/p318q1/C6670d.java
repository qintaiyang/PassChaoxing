package p318q1;

import a1.g0;
import a1.o;
import a1.v;
import a1.x;
import a1.y;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.springframework.data.geo.Point;
import org.springframework.data.mongodb.core.geo.GeoJsonLineString;
import org.springframework.data.mongodb.core.geo.GeoJsonMultiPoint;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.geo.GeoJsonPolygon;
import p233i1.C6015h;
import p233i1.InterfaceC6014g;
import p233i1.InterfaceC6016i;
import p379w1.AbstractC7494e;
import p379w1.C7470b2;
import p379w1.C7484c7;
import p379w1.C7610s3;
import p379w1.InterfaceC7577o2;
import p398y0.InterfaceC7799e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q1.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6670d implements InterfaceC6016i {

    /* renamed from: a */
    public static final C6670d f20124a = new C6670d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC7799e(orders = {"type", "coordinates"})
    /* renamed from: q1.d$a */
    public static class a {
        /* renamed from: a */
        public List<GeoJsonLineString> m22026a() {
            return null;
        }

        /* renamed from: b */
        public String m22027b() {
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC7799e(includes = {"type", "coordinates"}, orders = {"type", "coordinates"})
    /* renamed from: q1.d$b */
    public static class b {
        /* renamed from: a */
        public List<Point> m22028a() {
            return null;
        }

        /* renamed from: b */
        public String m22029b() {
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q1.d$c */
    public static class c implements InterfaceC7577o2 {

        /* renamed from: b */
        public static final c f20125b = new c();

        /* renamed from: c */
        public static final String f20126c = "{\"type\":\"Point\",\"coordinates\":";

        /* renamed from: d */
        public static final byte[] f20127d = f20126c.getBytes(StandardCharsets.US_ASCII);

        /* renamed from: e */
        public static final char[] f20128e = f20126c.toCharArray();

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: c */
        public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            if (obj == null) {
                jSONWriter.mo6995g2();
                return;
            }
            GeoJsonPoint geoJsonPoint = (GeoJsonPoint) obj;
            if (jSONWriter.mo6937A0()) {
                jSONWriter.mo7010l2(f20127d);
            } else if (jSONWriter.mo7053z0()) {
                jSONWriter.mo7013m2(f20128e);
            } else {
                jSONWriter.mo6994g1();
                jSONWriter.mo6976Z1("type");
                jSONWriter.mo7042v1();
                jSONWriter.mo7023p2("Point");
                jSONWriter.mo6976Z1("coordinates");
                jSONWriter.mo7042v1();
            }
            jSONWriter.mo6951G1(geoJsonPoint.getX(), geoJsonPoint.getY());
            jSONWriter.mo6999i();
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: C */
        public /* synthetic */ void mo6489C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24959r(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: E */
        public /* synthetic */ AbstractC7494e mo6490E(String str) {
            return C7470b2.m24944c(this, str);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: F */
        public /* synthetic */ boolean mo6491F(JSONWriter jSONWriter) {
            return C7470b2.m24946e(this, jSONWriter);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: G */
        public /* synthetic */ boolean mo6492G(JSONWriter jSONWriter) {
            return C7470b2.m24957p(this, jSONWriter);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: H */
        public /* synthetic */ void mo6493H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24953l(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: J */
        public /* synthetic */ List mo6494J() {
            return C7470b2.m24945d(this);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: M */
        public /* synthetic */ void mo6495M(v vVar) {
            C7470b2.m24948g(this, vVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: N */
        public /* synthetic */ AbstractC7494e mo6496N(long j9) {
            return C7470b2.m24943b(this, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: R */
        public /* synthetic */ void mo6497R(o oVar) {
            C7470b2.m24947f(this, oVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: b */
        public /* synthetic */ long mo6498b() {
            return C7470b2.m24942a(this);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: h */
        public /* synthetic */ void mo6500h(g0 g0Var) {
            C7470b2.m24951j(this, g0Var);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: j */
        public /* synthetic */ void mo6501j(y yVar) {
            C7470b2.m24950i(this, yVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: l */
        public /* synthetic */ void mo6502l(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24958q(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: m */
        public /* synthetic */ void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24956o(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: o */
        public /* synthetic */ void mo6504o(x xVar) {
            C7470b2.m24949h(this, xVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: t */
        public /* synthetic */ void mo6505t(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24954m(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: y */
        public /* synthetic */ void mo6506y(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24952k(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: z */
        public /* synthetic */ void mo6507z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24955n(this, jSONWriter, obj, obj2, type, j9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q1.d$d */
    public static class d implements InterfaceC7577o2 {

        /* renamed from: b */
        public static final d f20129b = new d();

        /* renamed from: c */
        public static final String f20130c = "{\"type\":\"Polygon\",\"coordinates\":";

        /* renamed from: d */
        public static final byte[] f20131d = f20130c.getBytes(StandardCharsets.US_ASCII);

        /* renamed from: e */
        public static final char[] f20132e = f20130c.toCharArray();

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: c */
        public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            if (obj == null) {
                jSONWriter.mo6995g2();
                return;
            }
            GeoJsonPolygon geoJsonPolygon = (GeoJsonPolygon) obj;
            if (jSONWriter.mo6937A0()) {
                jSONWriter.mo7010l2(f20131d);
            } else if (jSONWriter.mo7053z0()) {
                jSONWriter.mo7013m2(f20132e);
            } else {
                jSONWriter.mo6994g1();
                jSONWriter.mo6976Z1("type");
                jSONWriter.mo7042v1();
                jSONWriter.mo7023p2("Point");
                jSONWriter.mo6976Z1("coordinates");
                jSONWriter.mo7042v1();
            }
            List coordinates = geoJsonPolygon.getCoordinates();
            jSONWriter.mo6986d1();
            for (int i9 = 0; i9 < coordinates.size(); i9++) {
                if (i9 != 0) {
                    jSONWriter.mo7045w1();
                }
                GeoJsonLineString geoJsonLineString = (GeoJsonLineString) coordinates.get(i9);
                jSONWriter.mo6986d1();
                List coordinates2 = geoJsonLineString.getCoordinates();
                for (int i10 = 0; i10 < coordinates2.size(); i10++) {
                    if (i10 != 0) {
                        jSONWriter.mo7045w1();
                    }
                    Point point = (Point) coordinates2.get(i9);
                    jSONWriter.mo6951G1(point.getX(), point.getY());
                }
                jSONWriter.mo6996h();
            }
            jSONWriter.mo6996h();
            jSONWriter.mo6999i();
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: C */
        public /* synthetic */ void mo6489C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24959r(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: E */
        public /* synthetic */ AbstractC7494e mo6490E(String str) {
            return C7470b2.m24944c(this, str);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: F */
        public /* synthetic */ boolean mo6491F(JSONWriter jSONWriter) {
            return C7470b2.m24946e(this, jSONWriter);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: G */
        public /* synthetic */ boolean mo6492G(JSONWriter jSONWriter) {
            return C7470b2.m24957p(this, jSONWriter);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: H */
        public /* synthetic */ void mo6493H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24953l(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: J */
        public /* synthetic */ List mo6494J() {
            return C7470b2.m24945d(this);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: M */
        public /* synthetic */ void mo6495M(v vVar) {
            C7470b2.m24948g(this, vVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: N */
        public /* synthetic */ AbstractC7494e mo6496N(long j9) {
            return C7470b2.m24943b(this, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: R */
        public /* synthetic */ void mo6497R(o oVar) {
            C7470b2.m24947f(this, oVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: b */
        public /* synthetic */ long mo6498b() {
            return C7470b2.m24942a(this);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: h */
        public /* synthetic */ void mo6500h(g0 g0Var) {
            C7470b2.m24951j(this, g0Var);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: j */
        public /* synthetic */ void mo6501j(y yVar) {
            C7470b2.m24950i(this, yVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: l */
        public /* synthetic */ void mo6502l(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24958q(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: m */
        public /* synthetic */ void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24956o(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: o */
        public /* synthetic */ void mo6504o(x xVar) {
            C7470b2.m24949h(this, xVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: t */
        public /* synthetic */ void mo6505t(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24954m(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: y */
        public /* synthetic */ void mo6506y(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24952k(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: z */
        public /* synthetic */ void mo6507z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24955n(this, jSONWriter, obj, obj2, type, j9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q1.d$e */
    public static class e implements InterfaceC7577o2 {

        /* renamed from: b */
        public static final e f20133b = new e();

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: c */
        public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            if (obj == null) {
                jSONWriter.mo6995g2();
            } else {
                Point point = (Point) obj;
                jSONWriter.mo6951G1(point.getX(), point.getY());
            }
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: C */
        public /* synthetic */ void mo6489C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24959r(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: E */
        public /* synthetic */ AbstractC7494e mo6490E(String str) {
            return C7470b2.m24944c(this, str);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: F */
        public /* synthetic */ boolean mo6491F(JSONWriter jSONWriter) {
            return C7470b2.m24946e(this, jSONWriter);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: G */
        public /* synthetic */ boolean mo6492G(JSONWriter jSONWriter) {
            return C7470b2.m24957p(this, jSONWriter);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: H */
        public /* synthetic */ void mo6493H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24953l(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: J */
        public /* synthetic */ List mo6494J() {
            return C7470b2.m24945d(this);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: M */
        public /* synthetic */ void mo6495M(v vVar) {
            C7470b2.m24948g(this, vVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: N */
        public /* synthetic */ AbstractC7494e mo6496N(long j9) {
            return C7470b2.m24943b(this, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: R */
        public /* synthetic */ void mo6497R(o oVar) {
            C7470b2.m24947f(this, oVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: b */
        public /* synthetic */ long mo6498b() {
            return C7470b2.m24942a(this);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: h */
        public /* synthetic */ void mo6500h(g0 g0Var) {
            C7470b2.m24951j(this, g0Var);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: j */
        public /* synthetic */ void mo6501j(y yVar) {
            C7470b2.m24950i(this, yVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: l */
        public /* synthetic */ void mo6502l(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24958q(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: m */
        public /* synthetic */ void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24956o(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: o */
        public /* synthetic */ void mo6504o(x xVar) {
            C7470b2.m24949h(this, xVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: t */
        public /* synthetic */ void mo6505t(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24954m(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: y */
        public /* synthetic */ void mo6506y(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24952k(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: z */
        public /* synthetic */ void mo6507z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24955n(this, jSONWriter, obj, obj2, type, j9);
        }
    }

    @Override // p233i1.InterfaceC6016i
    /* renamed from: c */
    public void mo6486c(C7484c7 c7484c7) {
        c7484c7.m24976o(GeoJsonPoint.class, c.f20125b);
        c7484c7.m24976o(Point.class, e.f20133b);
        c7484c7.m24976o(GeoJsonPolygon.class, d.f20129b);
        c7484c7.m24975n(GeoJsonLineString.class, a.class);
        c7484c7.m24975n(GeoJsonMultiPoint.class, b.class);
    }

    @Override // p233i1.InterfaceC6016i
    /* renamed from: a */
    public /* synthetic */ C7484c7 mo6484a() {
        return C6015h.m20276d(this);
    }

    @Override // p233i1.InterfaceC6016i
    /* renamed from: b */
    public /* synthetic */ InterfaceC6014g mo6485b() {
        return C6015h.m20274b(this);
    }

    @Override // p233i1.InterfaceC6016i
    /* renamed from: d */
    public /* synthetic */ InterfaceC7577o2 mo6487d(Type type, Class cls) {
        return C6015h.m20275c(this, type, cls);
    }

    @Override // p233i1.InterfaceC6016i
    /* renamed from: e */
    public /* synthetic */ boolean mo6488e(C7610s3 c7610s3, Class cls, List list) {
        return C6015h.m20273a(this, c7610s3, cls, list);
    }
}
