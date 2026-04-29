package p798o1;

import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.InterfaceC3996ga;
import com.alibaba.fastjson2.util.C4281z;
import com.aliyun.odps.io.NullWritable;
import com.aliyun.odps.io.Text;
import com.aliyun.odps.io.Writable;
import com.aliyun.odps.udf.UDF;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38042a extends UDF {

    /* renamed from: d */
    public static final byte[] f140523d = {ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 116, 114, 117, 101, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT};

    /* renamed from: e */
    public static final byte[] f140524e = {ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 102, ASN1.TAG_ApplTemplate, 108, 115, 101, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT};

    /* renamed from: f */
    public static C38047f[] f140525f = new C38047f[512];

    /* renamed from: a */
    public final JSONPath f140526a;

    /* renamed from: b */
    public C38047f f140527b = new C38047f();

    /* renamed from: c */
    public a f140528c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o1.a$a */
    public class a implements InterfaceC3996ga {
        @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
        public void accept(int i11) {
            if (i11 >= -1 && i11 < 511) {
                C38042a.this.f140527b = C38042a.f140525f[i11 + 1];
                return;
            }
            int iM11266l = i11 < 0 ? C4281z.m11266l(-i11) + 1 : C4281z.m11266l(i11);
            int i12 = iM11266l + 2;
            C38042a.this.f140527b.m156738e(i12, false);
            byte[] bArr = C38042a.this.f140527b.f140542a;
            bArr[0] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
            int i13 = iM11266l + 1;
            bArr[i13] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
            C4281z.m11260f(i11, i13, bArr);
            C38042a.this.f140527b.f140544c = i12;
        }

        public a() {
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
        /* renamed from: a */
        public void mo10824a(boolean z11) {
            C38042a.this.f140527b.m156736c(z11 ? C38042a.f140523d : C38042a.f140524e);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
        /* renamed from: b */
        public void mo10825b() {
            C38042a.this.f140527b = null;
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
            C38042a.this.f140527b.f140542a = bArr;
            C38042a.this.f140527b.f140543b = i11;
            C38042a.this.f140527b.f140544c = i12;
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
        /* renamed from: f */
        public void mo10829f(Number number) {
            if (number instanceof Integer) {
                accept(number.intValue());
                return;
            }
            if (number instanceof Long) {
                accept(number.longValue());
                return;
            }
            String string = number.toString();
            int length = string.length();
            byte[] bArr = new byte[length + 4];
            bArr[0] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
            bArr[length + 3] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
            string.getBytes(0, length + 2, bArr, 1);
            C38042a.this.f140527b.m156736c(bArr);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
        public void accept(long j11) {
            int iM11267m = j11 < 0 ? C4281z.m11267m(-j11) + 1 : C4281z.m11267m(j11);
            byte[] bArr = new byte[iM11267m + 2];
            bArr[0] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
            int i11 = iM11267m + 1;
            bArr[i11] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
            C4281z.m11262h(j11, i11, bArr);
            C38042a.this.f140527b.m156736c(bArr);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
        public void accept(String str) {
            C38042a.this.f140527b.m156735b(str);
        }
    }

    static {
        int i11 = -1;
        while (i11 < 511) {
            int iM11266l = i11 < 0 ? C4281z.m11266l(-i11) + 1 : C4281z.m11266l(i11);
            byte[] bArr = new byte[iM11266l + 2];
            bArr[0] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
            int i12 = iM11266l + 1;
            bArr[i12] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
            C4281z.m11260f(i11, i12, bArr);
            i11++;
            f140525f[i11] = new C38047f(bArr);
        }
    }

    public C38042a(String str) {
        this.f140526a = JSONPath.m9923B(str);
    }

    /* renamed from: d */
    public Writable m156728d(Text text) {
        this.f140526a.mo9959o(JSONReader.m9997G1(text.getBytes(), 0, text.getLength(), StandardCharsets.UTF_8), this.f140528c);
        C38047f c38047f = this.f140527b;
        if (c38047f == null) {
            return NullWritable.get();
        }
        return c38047f;
    }
}
