package p028c4;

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
public final class C2659b extends FilterInputStream {

    /* renamed from: c */
    public static final String f2176c = "ContentLengthStream";

    /* renamed from: d */
    public static final int f2177d = -1;

    /* renamed from: a */
    public final long f2178a;

    /* renamed from: b */
    public int f2179b;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.f2178a - this.f2179b, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int i9;
        i9 = super.read();
        m2114a(i9 >= 0 ? 1 : -1);
        return i9;
    }

    @NonNull
    /* renamed from: b */
    public static InputStream m2111b(@NonNull InputStream inputStream, long j9) {
        return new C2659b(inputStream, j9);
    }

    /* renamed from: a */
    public final int m2114a(int i9) throws IOException {
        if (i9 >= 0) {
            this.f2179b += i9;
            return i9;
        }
        if (this.f2178a - this.f2179b <= 0) {
            return i9;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.f2178a + ", but read: " + this.f2179b);
    }

    public C2659b(@NonNull InputStream inputStream, long j9) {
        super(inputStream);
        this.f2178a = j9;
    }

    @NonNull
    /* renamed from: g */
    public static InputStream m2112g(@NonNull InputStream inputStream, @Nullable String str) {
        return m2111b(inputStream, m2113h(str));
    }

    /* renamed from: h */
    public static int m2113h(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e10) {
                if (Log.isLoggable(f2176c, 3)) {
                    Log.d(f2176c, "failed to parse content length header: " + str, e10);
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
    public synchronized int read(byte[] bArr, int i9, int i10) throws IOException {
        return m2114a(super.read(bArr, i9, i10));
    }
}
