package p703k1;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.InterfaceC3996ga;
import com.alibaba.fastjson2.util.C4281z;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import io.airlift.slice.Slice;
import io.airlift.slice.Slices;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k1.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35241b implements InterfaceC3996ga {

    /* renamed from: a */
    public Slice f133131a;

    @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
    public void accept(int i11) {
        int iM11266l = i11 < 0 ? C4281z.m11266l(-i11) + 1 : C4281z.m11266l(i11);
        byte[] bArr = new byte[iM11266l];
        C4281z.m11260f(i11, iM11266l, bArr);
        this.f133131a = Slices.wrappedBuffer(bArr);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
    /* renamed from: b */
    public void mo10825b() {
        this.f133131a = null;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
    /* renamed from: a */
    public void mo10824a(boolean z11) {
        this.f133131a = Slices.wrappedBuffer(z11 ? new byte[]{116, 114, 117, 101} : new byte[]{102, ASN1.TAG_ApplTemplate, 108, 115, 101});
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
    /* renamed from: f */
    public void mo10829f(Number number) {
        if (number == null) {
            this.f133131a = null;
            return;
        }
        if (number instanceof Long) {
            long jLongValue = number.longValue();
            int iM11267m = jLongValue < 0 ? C4281z.m11267m(-jLongValue) + 1 : C4281z.m11267m(jLongValue);
            byte[] bArr = new byte[iM11267m];
            C4281z.m11262h(jLongValue, iM11267m, bArr);
            this.f133131a = Slices.wrappedBuffer(bArr);
            return;
        }
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            this.f133131a = Slices.utf8Slice(number.toString());
            return;
        }
        int iIntValue = number.intValue();
        int iM11266l = iIntValue < 0 ? C4281z.m11266l(-iIntValue) + 1 : C4281z.m11266l(iIntValue);
        byte[] bArr2 = new byte[iM11266l];
        C4281z.m11260f(iIntValue, iM11266l, bArr2);
        this.f133131a = Slices.wrappedBuffer(bArr2);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
    /* renamed from: c */
    public void mo10826c(List list) {
        if (list.isEmpty()) {
            this.f133131a = Slices.wrappedBuffer(new byte[]{91, 93});
            return;
        }
        JSONWriter jSONWriterM10216U0 = JSONWriter.m10216U0();
        try {
            jSONWriterM10216U0.mo10283i1(list);
            this.f133131a = Slices.wrappedBuffer(jSONWriterM10216U0.mo10322v());
            jSONWriterM10216U0.close();
        } catch (Throwable th2) {
            if (jSONWriterM10216U0 != null) {
                try {
                    jSONWriterM10216U0.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
    /* renamed from: d */
    public void mo10827d(Map map) {
        if (map.isEmpty()) {
            this.f133131a = Slices.wrappedBuffer(new byte[]{InterfaceC3877j.a.f7870z0, InterfaceC3877j.a.f7792B0});
            return;
        }
        JSONWriter jSONWriterM10216U0 = JSONWriter.m10216U0();
        try {
            jSONWriterM10216U0.mo10286j1(map);
            this.f133131a = Slices.wrappedBuffer(jSONWriterM10216U0.mo10322v());
            jSONWriterM10216U0.close();
        } catch (Throwable th2) {
            if (jSONWriterM10216U0 != null) {
                try {
                    jSONWriterM10216U0.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
    /* renamed from: e */
    public void mo10828e(byte[] bArr, int i11, int i12) {
        this.f133131a = Slices.wrappedBuffer(bArr, i11, i12);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
    public void accept(long j11) {
        int iM11267m = j11 < 0 ? C4281z.m11267m(-j11) + 1 : C4281z.m11267m(j11);
        byte[] bArr = new byte[iM11267m];
        C4281z.m11262h(j11, iM11267m, bArr);
        this.f133131a = Slices.wrappedBuffer(bArr);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3996ga
    public void accept(String str) {
        this.f133131a = Slices.utf8Slice(str);
    }
}
