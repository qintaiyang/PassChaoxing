package p1035w1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.x4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41084x4 extends C40939f3.a {

    /* renamed from: b */
    public static final C41084x4 f149225b = new C41084x4();

    /* renamed from: c */
    public static final byte[] f149226c = C3873i.m10550H("[Long");

    /* renamed from: d */
    public static final long f149227d = C4279x.m11246a("[Long");

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            if (!jSONWriter.m10310r0(JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullListAsEmpty.mask)) {
                jSONWriter.mo10277g2();
                return;
            } else {
                jSONWriter.mo10268d1();
                jSONWriter.mo10278h();
                return;
            }
        }
        Long[] lArr = (Long[]) obj;
        jSONWriter.mo10268d1();
        for (int i11 = 0; i11 < lArr.length; i11++) {
            if (i11 != 0) {
                jSONWriter.mo10327w1();
            }
            Long l11 = lArr[i11];
            if (l11 == null) {
                jSONWriter.mo10277g2();
            } else {
                jSONWriter.mo10246Q1(l11.longValue());
            }
        }
        jSONWriter.mo10278h();
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        if (jSONWriter.m10234H0(obj, type)) {
            jSONWriter.mo10328w2(f149226c, f149227d);
        }
        Long[] lArr = (Long[]) obj;
        jSONWriter.mo10270e1(lArr.length);
        for (Long l11 : lArr) {
            if (l11 == null) {
                jSONWriter.mo10277g2();
            } else {
                jSONWriter.mo10246Q1(l11.longValue());
            }
        }
    }
}
