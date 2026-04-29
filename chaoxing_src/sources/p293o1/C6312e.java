package p293o1;

import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.InterfaceC3470ga;
import com.alibaba.fastjson2.util.C3755z;
import com.aliyun.odps.io.Text;
import com.aliyun.odps.io.Writable;
import com.aliyun.odps.udf.UDF;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o1.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6312e extends UDF {

    /* renamed from: d */
    public static final byte[] f19468d;

    /* renamed from: e */
    public static final byte[] f19469e;

    /* renamed from: f */
    public static final byte[] f19470f;

    /* renamed from: a */
    public final JSONPath f19471a;

    /* renamed from: b */
    public C6313f f19472b = new C6313f();

    /* renamed from: c */
    public a f19473c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o1.e$a */
    public class a implements InterfaceC3470ga {
        @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
        public void accept(int i9) {
            int iM7984l = i9 < 0 ? C3755z.m7984l(-i9) + 1 : C3755z.m7984l(i9);
            C6312e.this.f19472b.m21069e(iM7984l, false);
            C3755z.m7978f(i9, iM7984l, C6312e.this.f19472b.f19476a);
            C6312e.this.f19472b.f19478c = iM7984l;
        }

        public a() {
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
        /* renamed from: a */
        public void mo7542a(boolean z9) {
            C6312e.this.f19472b.m21067c(z9 ? C6312e.f19468d : C6312e.f19469e);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
        /* renamed from: b */
        public void mo7543b() {
            C6312e.this.f19472b.m21067c(C6312e.f19470f);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
        /* renamed from: c */
        public void mo7544c(List list) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
        /* renamed from: d */
        public void mo7545d(Map map) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
        /* renamed from: e */
        public void mo7546e(byte[] bArr, int i9, int i10) {
            C6312e.this.f19472b.f19476a = bArr;
            C6312e.this.f19472b.f19477b = i9;
            C6312e.this.f19472b.f19478c = i10;
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
        /* renamed from: f */
        public void mo7547f(Number number) {
            if (number instanceof Integer) {
                accept(number.intValue());
            } else if (number instanceof Long) {
                accept(number.longValue());
            } else {
                C6312e.this.f19472b.m21066b(number.toString());
            }
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
        public void accept(long j9) {
            int iM7985m = j9 < 0 ? C3755z.m7985m(-j9) + 1 : C3755z.m7985m(j9);
            C6312e.this.f19472b.m21069e(iM7985m, false);
            C3755z.m7980h(j9, iM7985m, C6312e.this.f19472b.f19476a);
            C6312e.this.f19472b.f19478c = iM7985m;
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
        public void accept(String str) {
            C6312e.this.f19472b.m21066b(str);
        }
    }

    static {
        Charset charset = StandardCharsets.UTF_8;
        f19468d = C7227a.f22670j.getBytes(charset);
        f19469e = C7227a.f22671k.getBytes(charset);
        f19470f = "null".getBytes(charset);
    }

    public C6312e(String str) {
        this.f19471a = JSONPath.m6641B(str);
    }

    /* renamed from: b */
    public Writable m21064b(Text text) {
        this.f19471a.mo6683u(JSONReader.m6715G1(text.getBytes(), 0, text.getLength(), StandardCharsets.UTF_8), this.f19473c);
        return this.f19472b;
    }
}
