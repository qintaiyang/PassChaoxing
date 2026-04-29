package p058c4;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3104b extends FilterInputStream {

    /* renamed from: c */
    public static final String f3667c = "ContentLengthStream";

    /* renamed from: d */
    public static final int f3668d = -1;

    /* renamed from: a */
    public final long f3669a;

    /* renamed from: b */
    public int f3670b;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.f3669a - this.f3670b, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int i11;
        i11 = super.read();
        m5045a(i11 >= 0 ? 1 : -1);
        return i11;
    }

    @NonNull
    /* renamed from: b */
    public static InputStream m5042b(@NonNull InputStream inputStream, long j11) {
        return new C3104b(inputStream, j11);
    }

    /* renamed from: a */
    public final int m5045a(int i11) throws IOException {
        if (i11 >= 0) {
            this.f3670b += i11;
            return i11;
        }
        if (this.f3669a - this.f3670b <= 0) {
            return i11;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.f3669a + ", but read: " + this.f3670b);
    }

    public C3104b(@NonNull InputStream inputStream, long j11) {
        super(inputStream);
        this.f3669a = j11;
    }

    @NonNull
    /* renamed from: g */
    public static InputStream m5043g(@NonNull InputStream inputStream, @Nullable String str) {
        return m5042b(inputStream, m5044h(str));
    }

    /* renamed from: h */
    public static int m5044h(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e11) {
                if (Log.isLoggable(f3667c, 3)) {
                    Log.d(f3667c, "failed to parse content length header: " + str, e11);
                    return -1;
                }
                return -1;
            }
        }
        return -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i11, int i12) throws IOException {
        return m5045a(super.read(bArr, i11, i12));
    }
}
