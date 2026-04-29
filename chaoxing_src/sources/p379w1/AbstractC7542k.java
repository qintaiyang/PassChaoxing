package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7542k extends AbstractC7566n {
    @Override // p379w1.AbstractC7566n, p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, Object obj) {
        try {
            boolean zBooleanValue = ((Boolean) mo24935a(obj)).booleanValue();
            if (!zBooleanValue && ((this.f23246d | jSONWriter.m6990f0()) & JSONWriter.Feature.NotWriteDefaultValue.mask) != 0) {
                return false;
            }
            mo25027s(jSONWriter, zBooleanValue);
            return true;
        } catch (RuntimeException e10) {
            if (jSONWriter.m7034t0()) {
                return false;
            }
            throw e10;
        }
    }

    public AbstractC7542k(String str, int i9, long j9, String str2, String str3, Type type, Class cls, Field field, Method method) {
        super(str, i9, j9, str2, str3, type, cls, field, method);
    }
}
