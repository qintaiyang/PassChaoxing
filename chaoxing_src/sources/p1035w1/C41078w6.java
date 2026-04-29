package p1035w1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.w6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41078w6 extends C40939f3.a {

    /* renamed from: b */
    public static final byte[] f149218b = C3873i.m10550H("[String");

    /* renamed from: c */
    public static final long f149219c = C4279x.m11246a("[String");

    /* renamed from: d */
    public static final C41078w6 f149220d = new C41078w6();

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10294m1();
            return;
        }
        String[] strArr = (String[]) obj;
        jSONWriter.mo10268d1();
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (i11 != 0) {
                jSONWriter.mo10327w1();
            }
            String str = strArr[i11];
            if (str != null) {
                jSONWriter.mo10305p2(str);
            } else if (jSONWriter.m10310r0(JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) {
                jSONWriter.mo10305p2("");
            } else {
                jSONWriter.mo10277g2();
            }
        }
        jSONWriter.mo10278h();
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10294m1();
            return;
        }
        if (jSONWriter.m10236I0(obj, type, j11)) {
            jSONWriter.mo10328w2(f149218b, f149219c);
        }
        String[] strArr = (String[]) obj;
        jSONWriter.mo10270e1(strArr.length);
        for (String str : strArr) {
            if (str != null) {
                jSONWriter.mo10305p2(str);
            } else if (jSONWriter.m10310r0(JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) {
                jSONWriter.mo10305p2("");
            } else {
                jSONWriter.mo10277g2();
            }
        }
    }
}
