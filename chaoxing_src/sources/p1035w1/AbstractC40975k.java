package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC40975k extends AbstractC40999n {
    @Override // p1035w1.AbstractC40999n, p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, Object obj) {
        try {
            boolean zBooleanValue = ((Boolean) mo165991a(obj)).booleanValue();
            if (!zBooleanValue && ((this.f148903d | jSONWriter.m10272f0()) & JSONWriter.Feature.NotWriteDefaultValue.mask) != 0) {
                return false;
            }
            mo166083s(jSONWriter, zBooleanValue);
            return true;
        } catch (RuntimeException e11) {
            if (jSONWriter.m10316t0()) {
                return false;
            }
            throw e11;
        }
    }

    public AbstractC40975k(String str, int i11, long j11, String str2, String str3, Type type, Class cls, Field field, Method method) {
        super(str, i11, j11, str2, str3, type, cls, field, method);
    }
}
