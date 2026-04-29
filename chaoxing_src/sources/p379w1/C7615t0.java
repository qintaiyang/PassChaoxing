package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3749u0;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7615t0<T> extends C7591q0<T> {

    /* renamed from: w */
    public final long f23518w;

    @Override // p379w1.C7591q0, p379w1.AbstractC7559m0, p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, Object obj) {
        jSONWriter.mo6962O1(C3749u0.f7221a.getInt(obj, this.f23518w));
    }

    @Override // p379w1.C7591q0, p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(T t9) {
        return Integer.valueOf(C3749u0.f7221a.getInt(t9, this.f23518w));
    }

    @Override // p379w1.C7591q0, p379w1.AbstractC7559m0, p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        mo25009H(jSONWriter, C3749u0.f7221a.getInt(t9, this.f23518w));
        return true;
    }

    public C7615t0(String str, int i9, long j9, String str2, String str3, Field field) {
        super(str, i9, j9, str2, str3, field);
        this.f23518w = C3749u0.m7959a(field);
    }
}
