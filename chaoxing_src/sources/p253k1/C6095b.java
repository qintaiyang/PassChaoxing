package p253k1;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.InterfaceC3470ga;
import com.alibaba.fastjson2.util.C3755z;
import io.airlift.slice.Slice;
import io.airlift.slice.Slices;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k1.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6095b implements InterfaceC3470ga {

    /* renamed from: a */
    public Slice f18845a;

    @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
    public void accept(int i9) {
        int iM7984l = i9 < 0 ? C3755z.m7984l(-i9) + 1 : C3755z.m7984l(i9);
        byte[] bArr = new byte[iM7984l];
        C3755z.m7978f(i9, iM7984l, bArr);
        this.f18845a = Slices.wrappedBuffer(bArr);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
    /* renamed from: b */
    public void mo7543b() {
        this.f18845a = null;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
    /* renamed from: a */
    public void mo7542a(boolean z9) {
        this.f18845a = Slices.wrappedBuffer(z9 ? new byte[]{116, 114, 117, 101} : new byte[]{102, 97, 108, 115, 101});
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
    /* renamed from: f */
    public void mo7547f(Number number) {
        if (number == null) {
            this.f18845a = null;
            return;
        }
        if (number instanceof Long) {
            long jLongValue = number.longValue();
            int iM7985m = jLongValue < 0 ? C3755z.m7985m(-jLongValue) + 1 : C3755z.m7985m(jLongValue);
            byte[] bArr = new byte[iM7985m];
            C3755z.m7980h(jLongValue, iM7985m, bArr);
            this.f18845a = Slices.wrappedBuffer(bArr);
            return;
        }
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            this.f18845a = Slices.utf8Slice(number.toString());
            return;
        }
        int iIntValue = number.intValue();
        int iM7984l = iIntValue < 0 ? C3755z.m7984l(-iIntValue) + 1 : C3755z.m7984l(iIntValue);
        byte[] bArr2 = new byte[iM7984l];
        C3755z.m7978f(iIntValue, iM7984l, bArr2);
        this.f18845a = Slices.wrappedBuffer(bArr2);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
    /* renamed from: c */
    public void mo7544c(List list) {
        if (list.isEmpty()) {
            this.f18845a = Slices.wrappedBuffer(new byte[]{91, 93});
            return;
        }
        JSONWriter jSONWriterM6934U0 = JSONWriter.m6934U0();
        try {
            jSONWriterM6934U0.mo7001i1(list);
            this.f18845a = Slices.wrappedBuffer(jSONWriterM6934U0.mo7040v());
            jSONWriterM6934U0.close();
        } catch (Throwable th) {
            if (jSONWriterM6934U0 != null) {
                try {
                    jSONWriterM6934U0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
    /* renamed from: d */
    public void mo7545d(Map map) {
        if (map.isEmpty()) {
            this.f18845a = Slices.wrappedBuffer(new byte[]{InterfaceC3351j.a.f6143z0, InterfaceC3351j.a.f6065B0});
            return;
        }
        JSONWriter jSONWriterM6934U0 = JSONWriter.m6934U0();
        try {
            jSONWriterM6934U0.mo7004j1(map);
            this.f18845a = Slices.wrappedBuffer(jSONWriterM6934U0.mo7040v());
            jSONWriterM6934U0.close();
        } catch (Throwable th) {
            if (jSONWriterM6934U0 != null) {
                try {
                    jSONWriterM6934U0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
    /* renamed from: e */
    public void mo7546e(byte[] bArr, int i9, int i10) {
        this.f18845a = Slices.wrappedBuffer(bArr, i9, i10);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
    public void accept(long j9) {
        int iM7985m = j9 < 0 ? C3755z.m7985m(-j9) + 1 : C3755z.m7985m(j9);
        byte[] bArr = new byte[iM7985m];
        C3755z.m7980h(j9, iM7985m, bArr);
        this.f18845a = Slices.wrappedBuffer(bArr);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3470ga
    public void accept(String str) {
        this.f18845a = Slices.utf8Slice(str);
    }
}
