package p1035w1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.a5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40897a5 extends C40939f3.a {

    /* renamed from: b */
    public static final C40897a5 f148821b = new C40897a5();

    /* renamed from: c */
    public static final byte[] f148822c = C3873i.m10550H("[Byte");

    /* renamed from: d */
    public static final long f148823d = C4279x.m11246a("[Byte");

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        Byte[] bArr = (Byte[]) obj;
        jSONWriter.mo10268d1();
        for (int i11 = 0; i11 < bArr.length; i11++) {
            if (i11 != 0) {
                jSONWriter.mo10327w1();
            }
            Byte b11 = bArr[i11];
            if (b11 == null) {
                jSONWriter.mo10277g2();
            } else {
                jSONWriter.mo10244O1(b11.byteValue());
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
            jSONWriter.mo10328w2(f148822c, f148823d);
        }
        Byte[] bArr = (Byte[]) obj;
        jSONWriter.mo10270e1(bArr.length);
        for (Byte b11 : bArr) {
            if (b11 == null) {
                jSONWriter.mo10277g2();
            } else {
                jSONWriter.mo10244O1(b11.byteValue());
            }
        }
    }
}
