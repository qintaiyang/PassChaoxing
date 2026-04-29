package p942s5;

import androidx.room.TypeConverter;
import com.chaoxing.aicore.find.bean.SourceConfig;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s5.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40014x {
    @TypeConverter
    /* renamed from: a */
    public static String m162680a(SourceConfig sourceConfig) {
        if (sourceConfig == null) {
            return null;
        }
        return C41869a.m169307g(sourceConfig);
    }

    @TypeConverter
    /* renamed from: b */
    public static SourceConfig m162681b(String value) {
        if (value == null) {
            return null;
        }
        return (SourceConfig) C41869a.m169301a(value, SourceConfig.class);
    }
}
