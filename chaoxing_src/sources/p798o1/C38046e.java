package p798o1;

import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.InterfaceC3996ga;
import com.alibaba.fastjson2.util.C4281z;
import com.aliyun.odps.io.Text;
import com.aliyun.odps.io.Writable;
import com.aliyun.odps.udf.UDF;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o1.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38046e extends UDF {

    /* renamed from: d */
    public static final byte[] f140534d;

    /* renamed from: e */
    public static final byte[] f140535e;

    /* renamed from: f */
    public static final byte[] f140536f;

    /* renamed from: a */
    public final JSONPath f140537a;

    /* renamed from: b */
    public C38047f f140538b = new C38047f();

    /* renamed from: c */
    public a f140539c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o1.e$a */
    public class a implements InterfaceC3996ga {
        @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
        public void accept(int i11) {
            int iM11266l = i11 < 0 ? C4281z.m11266l(-i11) + 1 : C4281z.m11266l(i11);
            C38046e.this.f140538b.m156738e(iM11266l, false);
            C4281z.m11260f(i11, iM11266l, C38046e.this.f140538b.f140542a);
            C38046e.this.f140538b.f140544c = iM11266l;
        }

        public a() {
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
        /* renamed from: a */
        public void mo10824a(boolean z11) {
            C38046e.this.f140538b.m156736c(z11 ? C38046e.f140534d : C38046e.f140535e);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
        /* renamed from: b */
        public void mo10825b() {
            C38046e.this.f140538b.m156736c(C38046e.f140536f);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
        /* renamed from: c */
        public void mo10826c(List list) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
        /* renamed from: d */
        public void mo10827d(Map map) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
        /* renamed from: e */
        public void mo10828e(byte[] bArr, int i11, int i12) {
            C38046e.this.f140538b.f140542a = bArr;
            C38046e.this.f140538b.f140543b = i11;
            C38046e.this.f140538b.f140544c = i12;
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
        /* renamed from: f */
        public void mo10829f(Number number) {
            if (number instanceof Integer) {
                accept(number.intValue());
            } else if (number instanceof Long) {
                accept(number.longValue());
            } else {
                C38046e.this.f140538b.m156735b(number.toString());
            }
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
        public void accept(long j11) {
            int iM11267m = j11 < 0 ? C4281z.m11267m(-j11) + 1 : C4281z.m11267m(j11);
            C38046e.this.f140538b.m156738e(iM11267m, false);
            C4281z.m11262h(j11, iM11267m, C38046e.this.f140538b.f140542a);
            C38046e.this.f140538b.f140544c = iM11267m;
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
        public void accept(String str) {
            C38046e.this.f140538b.m156735b(str);
        }
    }

    static {
        Charset charset = StandardCharsets.UTF_8;
        f140534d = C40111a.f146200j.getBytes(charset);
        f140535e = "false".getBytes(charset);
        f140536f = "null".getBytes(charset);
    }

    public C38046e(String str) {
        this.f140537a = JSONPath.m9923B(str);
    }

    /* renamed from: b */
    public Writable m156733b(Text text) {
        this.f140537a.mo9965u(JSONReader.m9997G1(text.getBytes(), 0, text.getLength(), StandardCharsets.UTF_8), this.f140539c);
        return this.f140538b;
    }
}
