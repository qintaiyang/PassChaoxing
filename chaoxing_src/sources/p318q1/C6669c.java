package p318q1;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.InterfaceC3618u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import java.lang.reflect.Type;
import java.util.List;
import org.springframework.data.geo.Point;
import org.springframework.data.mongodb.core.geo.GeoJsonLineString;
import org.springframework.data.mongodb.core.geo.GeoJsonMultiPoint;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.geo.GeoJsonPolygon;
import p233i1.C6011d;
import p233i1.InterfaceC6010c;
import p233i1.InterfaceC6012e;
import p398y0.InterfaceC7797c;
import p398y0.InterfaceC7798d;
import p398y0.InterfaceC7799e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q1.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6669c implements InterfaceC6012e {

    /* renamed from: a */
    public static final C6669c f20123a = new C6669c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC7799e(deserializeFeatures = {JSONReader.Feature.SupportArrayToBean}, typeKey = "type", typeName = "LineString")
    /* renamed from: q1.c$a */
    public static abstract class a {
        @InterfaceC7798d(deserialize = false)
        /* renamed from: a */
        public abstract List<Point> m22024a();

        @InterfaceC7797c(parameterNames = {"coordinates"})
        public a(List<Point> list) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC7799e(deserializeFeatures = {JSONReader.Feature.SupportArrayToBean}, typeKey = "type", typeName = "MultiPoint")
    /* renamed from: q1.c$b */
    public static abstract class b {
        @InterfaceC7798d(deserialize = false)
        /* renamed from: a */
        public abstract List<Point> m22025a();

        @InterfaceC7797c(parameterNames = {"coordinates"})
        public b(List<Point> list) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC7799e(deserializeFeatures = {JSONReader.Feature.SupportArrayToBean})
    /* renamed from: q1.c$c */
    public static class c {
        @InterfaceC7797c(parameterNames = {"x", "y"})
        public c(double d10, double d11) {
        }
    }

    @Override // p233i1.InterfaceC6012e
    /* renamed from: d */
    public void mo6459d(ObjectReaderProvider objectReaderProvider) {
        objectReaderProvider.m7398u(Point.class, c.class);
        objectReaderProvider.m7398u(GeoJsonLineString.class, a.class);
        objectReaderProvider.m7398u(GeoJsonMultiPoint.class, b.class);
        objectReaderProvider.m7399v(GeoJsonPoint.class, C6667a.f20115b);
        objectReaderProvider.m7399v(GeoJsonPolygon.class, C6668b.f20119b);
    }

    @Override // p233i1.InterfaceC6012e
    /* renamed from: a */
    public /* synthetic */ ObjectReaderProvider mo6456a() {
        return C6011d.m20265c(this);
    }

    @Override // p233i1.InterfaceC6012e
    /* renamed from: b */
    public /* synthetic */ InterfaceC6010c mo6457b() {
        return C6011d.m20263a(this);
    }

    @Override // p233i1.InterfaceC6012e
    /* renamed from: c */
    public /* synthetic */ InterfaceC3618u3 mo6458c(ObjectReaderProvider objectReaderProvider, Type type) {
        return C6011d.m20264b(this, objectReaderProvider, type);
    }
}
