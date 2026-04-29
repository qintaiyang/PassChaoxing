package p1035w1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4279x;
import com.alibaba.fastjson2.util.C4281z;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.zip.GZIPOutputStream;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.b5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40906b5 extends C40939f3.a {

    /* renamed from: b */
    public static final C40906b5 f148835b = new C40906b5();

    /* renamed from: c */
    public static final byte[] f148836c = C3873i.m10550H("[B");

    /* renamed from: d */
    public static final long f148837d = C4279x.m11246a("[B");

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) throws IOException {
        if (obj == null) {
            jSONWriter.mo10294m1();
            return;
        }
        byte[] byteArray = (byte[]) obj;
        String strM10356h = jSONWriter.m10265c0().m10356h();
        GZIPOutputStream gZIPOutputStream = null;
        if ("millis".equals(strM10356h)) {
            strM10356h = null;
        }
        if ("gzip".equals(strM10356h) || "gzip,base64".equals(strM10356h)) {
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    gZIPOutputStream = byteArray.length < 512 ? new GZIPOutputStream(byteArrayOutputStream, byteArray.length) : new GZIPOutputStream(byteArrayOutputStream);
                    gZIPOutputStream.write(byteArray);
                    gZIPOutputStream.finish();
                    byteArray = byteArrayOutputStream.toByteArray();
                    C4281z.m11255a(gZIPOutputStream);
                } catch (IOException e11) {
                    throw new JSONException("write gzipBytes error", e11);
                }
            } catch (Throwable th2) {
                C4281z.m11255a(gZIPOutputStream);
                throw th2;
            }
        }
        if ("base64".equals(strM10356h) || "gzip,base64".equals(strM10356h) || (strM10356h == null && (jSONWriter.m10282i0(j11) & JSONWriter.Feature.WriteByteArrayAsBase64.mask) != 0)) {
            jSONWriter.mo10297n1(byteArray);
            return;
        }
        jSONWriter.mo10268d1();
        for (int i11 = 0; i11 < byteArray.length; i11++) {
            if (i11 != 0) {
                jSONWriter.mo10327w1();
            }
            jSONWriter.mo10244O1(byteArray[i11]);
        }
        jSONWriter.mo10278h();
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (jSONWriter.m10234H0(obj, type)) {
            jSONWriter.mo10328w2(f148836c, f148837d);
        }
        jSONWriter.mo10308q1((byte[]) obj);
    }
}
