package p379w1;

import anet.channel.util.HttpConstant;
import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3753x;
import com.alibaba.fastjson2.util.C3755z;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.zip.GZIPOutputStream;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.b5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7473b5 extends C7506f3.a {

    /* renamed from: b */
    public static final C7473b5 f23178b = new C7473b5();

    /* renamed from: c */
    public static final byte[] f23179c = C3347i.m7268H("[B");

    /* renamed from: d */
    public static final long f23180d = C3753x.m7964a("[B");

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) throws IOException {
        if (obj == null) {
            jSONWriter.mo7012m1();
            return;
        }
        byte[] byteArray = (byte[]) obj;
        String strM7074h = jSONWriter.m6983c0().m7074h();
        GZIPOutputStream gZIPOutputStream = null;
        if ("millis".equals(strM7074h)) {
            strM7074h = null;
        }
        if (HttpConstant.GZIP.equals(strM7074h) || "gzip,base64".equals(strM7074h)) {
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    gZIPOutputStream = byteArray.length < 512 ? new GZIPOutputStream(byteArrayOutputStream, byteArray.length) : new GZIPOutputStream(byteArrayOutputStream);
                    gZIPOutputStream.write(byteArray);
                    gZIPOutputStream.finish();
                    byteArray = byteArrayOutputStream.toByteArray();
                    C3755z.m7973a(gZIPOutputStream);
                } catch (IOException e10) {
                    throw new JSONException("write gzipBytes error", e10);
                }
            } catch (Throwable th) {
                C3755z.m7973a(gZIPOutputStream);
                throw th;
            }
        }
        if ("base64".equals(strM7074h) || "gzip,base64".equals(strM7074h) || (strM7074h == null && (jSONWriter.m7000i0(j9) & JSONWriter.Feature.WriteByteArrayAsBase64.mask) != 0)) {
            jSONWriter.mo7015n1(byteArray);
            return;
        }
        jSONWriter.mo6986d1();
        for (int i9 = 0; i9 < byteArray.length; i9++) {
            if (i9 != 0) {
                jSONWriter.mo7045w1();
            }
            jSONWriter.mo6962O1(byteArray[i9]);
        }
        jSONWriter.mo6996h();
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (jSONWriter.m6952H0(obj, type)) {
            jSONWriter.mo7046w2(f23179c, f23180d);
        }
        jSONWriter.mo7026q1((byte[]) obj);
    }
}
