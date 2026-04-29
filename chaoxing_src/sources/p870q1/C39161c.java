package p870q1;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import java.lang.reflect.Type;
import java.util.List;
import org.springframework.data.geo.Point;
import org.springframework.data.mongodb.core.geo.GeoJsonLineString;
import org.springframework.data.mongodb.core.geo.GeoJsonMultiPoint;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.geo.GeoJsonPolygon;
import p1106y0.InterfaceC41504c;
import p1106y0.InterfaceC41505d;
import p1106y0.InterfaceC41506e;
import p642i1.C33755d;
import p642i1.InterfaceC33754c;
import p642i1.InterfaceC33756e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q1.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39161c implements InterfaceC33756e {

    /* renamed from: a */
    public static final C39161c f142395a = new C39161c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC41506e(deserializeFeatures = {JSONReader.Feature.SupportArrayToBean}, typeKey = "type", typeName = "LineString")
    /* renamed from: q1.c$a */
    public static abstract class a {
        @InterfaceC41505d(deserialize = false)
        /* renamed from: a */
        public abstract List<Point> m159513a();

        @InterfaceC41504c(parameterNames = {"coordinates"})
        public a(List<Point> list) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC41506e(deserializeFeatures = {JSONReader.Feature.SupportArrayToBean}, typeKey = "type", typeName = "MultiPoint")
    /* renamed from: q1.c$b */
    public static abstract class b {
        @InterfaceC41505d(deserialize = false)
        /* renamed from: a */
        public abstract List<Point> m159514a();

        @InterfaceC41504c(parameterNames = {"coordinates"})
        public b(List<Point> list) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC41506e(deserializeFeatures = {JSONReader.Feature.SupportArrayToBean})
    /* renamed from: q1.c$c */
    public static class c {
        @InterfaceC41504c(parameterNames = {"x", "y"})
        public c(double d11, double d12) {
        }
    }

    @Override // p642i1.InterfaceC33756e
    /* renamed from: d */
    public void mo9747d(ObjectReaderProvider objectReaderProvider) {
        objectReaderProvider.m10680u(Point.class, c.class);
        objectReaderProvider.m10680u(GeoJsonLineString.class, a.class);
        objectReaderProvider.m10680u(GeoJsonMultiPoint.class, b.class);
        objectReaderProvider.m10681v(GeoJsonPoint.class, C39159a.f142387b);
        objectReaderProvider.m10681v(GeoJsonPolygon.class, C39160b.f142391b);
    }

    @Override // p642i1.InterfaceC33756e
    /* renamed from: a */
    public /* synthetic */ ObjectReaderProvider mo9744a() {
        return C33755d.m136703c(this);
    }

    @Override // p642i1.InterfaceC33756e
    /* renamed from: b */
    public /* synthetic */ InterfaceC33754c mo9745b() {
        return C33755d.m136701a(this);
    }

    @Override // p642i1.InterfaceC33756e
    /* renamed from: c */
    public /* synthetic */ InterfaceC4144u3 mo9746c(ObjectReaderProvider objectReaderProvider, Type type) {
        return C33755d.m136702b(this, objectReaderProvider, type);
    }
}
