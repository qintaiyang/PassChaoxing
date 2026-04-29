package p379w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7598r<T> extends AbstractC7494e<T> {
    public C7598r(String str, int i9, long j9, String str2, String str3, Method method, Class cls) {
        super(str, i9, j9, str2, str3, cls, cls, null, method);
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(T t9) {
        try {
            return this.f23251i.invoke(t9, null);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e10) {
            throw new JSONException("invoke getter method error, " + this.f23243a, e10);
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        Character ch = (Character) mo24935a(t9);
        if (ch == null) {
            jSONWriter.mo6995g2();
        } else {
            jSONWriter.mo7038u1(ch.charValue());
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        Character ch = (Character) mo24935a(t9);
        if (ch == null) {
            return false;
        }
        m25005B(jSONWriter);
        jSONWriter.mo7038u1(ch.charValue());
        return true;
    }
}
