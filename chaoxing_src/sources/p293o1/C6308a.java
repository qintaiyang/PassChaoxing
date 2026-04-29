package p293o1;

import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.InterfaceC3470ga;
import com.alibaba.fastjson2.util.C3755z;
import com.aliyun.odps.io.NullWritable;
import com.aliyun.odps.io.Text;
import com.aliyun.odps.io.Writable;
import com.aliyun.odps.udf.UDF;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6308a extends UDF {

    /* renamed from: d */
    public static final byte[] f19457d = {34, 116, 114, 117, 101, 34};

    /* renamed from: e */
    public static final byte[] f19458e = {34, 102, 97, 108, 115, 101, 34};

    /* renamed from: f */
    public static C6313f[] f19459f = new C6313f[512];

    /* renamed from: a */
    public final JSONPath f19460a;

    /* renamed from: b */
    public C6313f f19461b = new C6313f();

    /* renamed from: c */
    public a f19462c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o1.a$a */
    public class a implements InterfaceC3470ga {
        @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
        public void accept(int i9) {
            if (i9 >= -1 && i9 < 511) {
                C6308a.this.f19461b = C6308a.f19459f[i9 + 1];
                return;
            }
            int iM7984l = i9 < 0 ? C3755z.m7984l(-i9) + 1 : C3755z.m7984l(i9);
            int i10 = iM7984l + 2;
            C6308a.this.f19461b.m21069e(i10, false);
            byte[] bArr = C6308a.this.f19461b.f19476a;
            bArr[0] = 34;
            int i11 = iM7984l + 1;
            bArr[i11] = 34;
            C3755z.m7978f(i9, i11, bArr);
            C6308a.this.f19461b.f19478c = i10;
        }

        public a() {
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
        /* renamed from: a */
        public void mo7542a(boolean z9) {
            C6308a.this.f19461b.m21067c(z9 ? C6308a.f19457d : C6308a.f19458e);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
        /* renamed from: b */
        public void mo7543b() {
            C6308a.this.f19461b = null;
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
            C6308a.this.f19461b.f19476a = bArr;
            C6308a.this.f19461b.f19477b = i9;
            C6308a.this.f19461b.f19478c = i10;
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
        /* renamed from: f */
        public void mo7547f(Number number) {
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
            bArr[0] = 34;
            bArr[length + 3] = 34;
            string.getBytes(0, length + 2, bArr, 1);
            C6308a.this.f19461b.m21067c(bArr);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
        public void accept(long j9) {
            int iM7985m = j9 < 0 ? C3755z.m7985m(-j9) + 1 : C3755z.m7985m(j9);
            byte[] bArr = new byte[iM7985m + 2];
            bArr[0] = 34;
            int i9 = iM7985m + 1;
            bArr[i9] = 34;
            C3755z.m7980h(j9, i9, bArr);
            C6308a.this.f19461b.m21067c(bArr);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
        public void accept(String str) {
            C6308a.this.f19461b.m21066b(str);
        }
    }

    static {
        int i9 = -1;
        while (i9 < 511) {
            int iM7984l = i9 < 0 ? C3755z.m7984l(-i9) + 1 : C3755z.m7984l(i9);
            byte[] bArr = new byte[iM7984l + 2];
            bArr[0] = 34;
            int i10 = iM7984l + 1;
            bArr[i10] = 34;
            C3755z.m7978f(i9, i10, bArr);
            i9++;
            f19459f[i9] = new C6313f(bArr);
        }
    }

    public C6308a(String str) {
        this.f19460a = JSONPath.m6641B(str);
    }

    /* renamed from: d */
    public Writable m21059d(Text text) {
        this.f19460a.mo6677o(JSONReader.m6715G1(text.getBytes(), 0, text.getLength(), StandardCharsets.UTF_8), this.f19462c);
        C6313f c6313f = this.f19461b;
        if (c6313f == null) {
            return NullWritable.get();
        }
        return c6313f;
    }
}
