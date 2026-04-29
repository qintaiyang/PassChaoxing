package p1004v0;

import com.alibaba.fastjson2.C3853d;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import java.io.InputStream;
import org.springframework.web.socket.sockjs.frame.AbstractSockJsMessageCodec;
import p730l1.C37292a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40598d extends AbstractSockJsMessageCodec {

    /* renamed from: a */
    public C37292a f148110a = new C37292a();

    /* renamed from: c */
    public String[] m165212c(InputStream inputStream) {
        return (String[]) C3853d.m10464a0(inputStream, String[].class, new JSONReader.Feature[0]);
    }

    /* renamed from: b */
    public String[] m165211b(String str) {
        return (String[]) C3853d.m10482g0(str, String[].class);
    }

    /* renamed from: d */
    public String m165213d(String... strArr) {
        JSONWriter jSONWriterM10209N0 = JSONWriter.m10209N0(this.f148110a.m153275f());
        if (jSONWriterM10209N0.mo10219A0()) {
            jSONWriterM10209N0.mo10292l2(new byte[]{ASN1.TAG_ApplTemplate});
        } else {
            jSONWriterM10209N0.mo10295m2(new char[]{'a'});
        }
        jSONWriterM10209N0.mo10268d1();
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (i11 != 0) {
                jSONWriterM10209N0.mo10327w1();
            }
            jSONWriterM10209N0.mo10305p2(strArr[i11]);
        }
        jSONWriterM10209N0.mo10278h();
        return jSONWriterM10209N0.toString();
    }

    /* renamed from: e */
    public C37292a m165214e() {
        return this.f148110a;
    }

    /* renamed from: f */
    public void m165215f(C37292a c37292a) {
        this.f148110a = c37292a;
    }

    /* renamed from: a */
    public char[] m165210a(String str) {
        return str.toCharArray();
    }
}
