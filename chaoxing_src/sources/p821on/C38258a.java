package p821on;

import androidx.room.TypeConverter;
import com.chaoxing.mobile.resource.Resource;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: on.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38258a {
    @TypeConverter
    /* renamed from: a */
    public static String m157980a(Resource resource) {
        if (resource == null) {
            return null;
        }
        return C41243d.m166798a().m107913D(resource);
    }

    @TypeConverter
    /* renamed from: b */
    public static Resource m157981b(String value) {
        if (value == null) {
            return null;
        }
        return (Resource) C41243d.m166798a().m107935r(value, Resource.class);
    }
}
