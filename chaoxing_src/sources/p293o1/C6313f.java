package p293o1;

import com.aliyun.odps.io.Writable;
import com.aliyun.odps.io.WritableUtils;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o1.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6313f implements Writable {

    /* renamed from: d */
    public static final byte[] f19475d = new byte[0];

    /* renamed from: a */
    public byte[] f19476a;

    /* renamed from: b */
    public int f19477b;

    /* renamed from: c */
    public int f19478c;

    public C6313f() {
        this.f19476a = f19475d;
    }

    /* renamed from: c */
    public void m21067c(byte[] bArr) {
        m21068d(bArr, 0, bArr.length);
    }

    /* renamed from: d */
    public void m21068d(byte[] bArr, int i9, int i10) {
        m21069e(i10, false);
        System.arraycopy(bArr, i9, this.f19476a, 0, i10);
        this.f19478c = i10;
    }

    /* renamed from: b */
    public void m21066b(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        this.f19476a = bytes;
        this.f19478c = bytes.length;
    }

    /* renamed from: e */
    public void m21069e(int i9, boolean z9) {
        byte[] bArr = this.f19476a;
        if (bArr == null || bArr.length < i9) {
            byte[] bArr2 = new byte[i9];
            if (bArr != null && z9) {
                System.arraycopy(bArr, 0, bArr2, 0, this.f19478c);
            }
            this.f19476a = bArr2;
        }
    }

    /* renamed from: f */
    public void m21070f(DataOutput dataOutput) throws IOException {
        WritableUtils.writeVInt(dataOutput, this.f19478c);
        dataOutput.write(this.f19476a, this.f19477b, this.f19478c);
    }

    public String toString() {
        return new String(this.f19476a, this.f19477b, this.f19478c, StandardCharsets.UTF_8);
    }

    public C6313f(byte[] bArr) {
        this.f19476a = bArr;
        this.f19477b = 0;
        this.f19478c = bArr.length;
    }

    /* renamed from: a */
    public void m21065a(DataInput dataInput) throws IOException {
        int vInt = WritableUtils.readVInt(dataInput);
        m21069e(vInt, false);
        dataInput.readFully(this.f19476a, 0, vInt);
        this.f19478c = vInt;
    }
}
