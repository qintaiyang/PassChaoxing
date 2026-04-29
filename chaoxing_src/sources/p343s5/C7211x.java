package p343s5;

import androidx.room.TypeConverter;
import com.chaoxing.aicore.find.bean.SourceConfig;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s5.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7211x {
    @TypeConverter
    /* renamed from: a */
    public static String m24165a(SourceConfig sourceConfig) {
        if (sourceConfig == null) {
            return null;
        }
        return C7905a.m26119g(sourceConfig);
    }

    @TypeConverter
    /* renamed from: b */
    public static SourceConfig m24166b(String value) {
        if (value == null) {
            return null;
        }
        return (SourceConfig) C7905a.m26113a(value, SourceConfig.class);
    }
}
