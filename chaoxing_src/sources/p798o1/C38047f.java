package p798o1;

import com.aliyun.odps.io.Writable;
import com.aliyun.odps.io.WritableUtils;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o1.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38047f implements Writable {

    /* renamed from: d */
    public static final byte[] f140541d = new byte[0];

    /* renamed from: a */
    public byte[] f140542a;

    /* renamed from: b */
    public int f140543b;

    /* renamed from: c */
    public int f140544c;

    public C38047f() {
        this.f140542a = f140541d;
    }

    /* renamed from: c */
    public void m156736c(byte[] bArr) {
        m156737d(bArr, 0, bArr.length);
    }

    /* renamed from: d */
    public void m156737d(byte[] bArr, int i11, int i12) {
        m156738e(i12, false);
        System.arraycopy(bArr, i11, this.f140542a, 0, i12);
        this.f140544c = i12;
    }

    /* renamed from: b */
    public void m156735b(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        this.f140542a = bytes;
        this.f140544c = bytes.length;
    }

    /* renamed from: e */
    public void m156738e(int i11, boolean z11) {
        byte[] bArr = this.f140542a;
        if (bArr == null || bArr.length < i11) {
            byte[] bArr2 = new byte[i11];
            if (bArr != null && z11) {
                System.arraycopy(bArr, 0, bArr2, 0, this.f140544c);
            }
            this.f140542a = bArr2;
        }
    }

    /* renamed from: f */
    public void m156739f(DataOutput dataOutput) throws IOException {
        WritableUtils.writeVInt(dataOutput, this.f140544c);
        dataOutput.write(this.f140542a, this.f140543b, this.f140544c);
    }

    public String toString() {
        return new String(this.f140542a, this.f140543b, this.f140544c, StandardCharsets.UTF_8);
    }

    public C38047f(byte[] bArr) {
        this.f140542a = bArr;
        this.f140543b = 0;
        this.f140544c = bArr.length;
    }

    /* renamed from: a */
    public void m156734a(DataInput dataInput) throws IOException {
        int vInt = WritableUtils.readVInt(dataInput);
        m156738e(vInt, false);
        dataInput.readFully(this.f140542a, 0, vInt);
        this.f140544c = vInt;
    }
}
