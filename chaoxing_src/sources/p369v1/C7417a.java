package p369v1;

import com.alibaba.fastjson2.C3327d;
import com.alibaba.fastjson2.JSONWriter;
import java.io.InputStream;
import org.springframework.web.socket.sockjs.frame.AbstractSockJsMessageCodec;
import p263l1.C6119a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7417a extends AbstractSockJsMessageCodec {

    /* renamed from: a */
    public C6119a f23084a = new C6119a();

    /* renamed from: b */
    public String[] m24849b(String str) {
        return (String[]) C3327d.m7212k0(str, String[].class, this.f23084a.m20501c());
    }

    /* renamed from: c */
    public String[] m24850c(InputStream inputStream) {
        return (String[]) C3327d.m7182a0(inputStream, String[].class, this.f23084a.m20501c());
    }

    /* renamed from: d */
    public String m24851d(String... strArr) {
        JSONWriter jSONWriterM6927N0 = JSONWriter.m6927N0(this.f23084a.m20504f());
        if (jSONWriterM6927N0.mo6937A0()) {
            jSONWriterM6927N0.mo7010l2(new byte[]{97});
        } else {
            jSONWriterM6927N0.mo7013m2(new char[]{'a'});
        }
        jSONWriterM6927N0.mo6986d1();
        for (int i9 = 0; i9 < strArr.length; i9++) {
            if (i9 != 0) {
                jSONWriterM6927N0.mo7045w1();
            }
            jSONWriterM6927N0.mo7023p2(strArr[i9]);
        }
        jSONWriterM6927N0.mo6996h();
        return jSONWriterM6927N0.toString();
    }

    /* renamed from: e */
    public C6119a m24852e() {
        return this.f23084a;
    }

    /* renamed from: f */
    public void m24853f(C6119a c6119a) {
        this.f23084a = c6119a;
    }

    /* renamed from: a */
    public char[] m24848a(String str) {
        return str.toCharArray();
    }
}
