package p028c4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C2658a {

    /* renamed from: a */
    public static final int f2168a = 16384;

    /* renamed from: b */
    public static final AtomicReference<byte[]> f2169b = new AtomicReference<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c4.a$a */
    public static class a extends InputStream {

        /* renamed from: c */
        public static final int f2170c = -1;

        /* renamed from: a */
        @NonNull
        public final ByteBuffer f2171a;

        /* renamed from: b */
        public int f2172b = -1;

        @Override // java.io.InputStream
        public synchronized void mark(int i9) {
            this.f2172b = this.f2171a.position();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f2171a.hasRemaining()) {
                return this.f2171a.get() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public synchronized void reset() throws IOException {
            int i9 = this.f2172b;
            if (i9 == -1) {
                throw new IOException("Cannot reset to unset mark position");
            }
            this.f2171a.position(i9);
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f2171a.remaining();
        }

        @Override // java.io.InputStream
        public long skip(long j9) {
            if (!this.f2171a.hasRemaining()) {
                return -1L;
            }
            long jMin = Math.min(j9, available());
            this.f2171a.position((int) (r0.position() + jMin));
            return jMin;
        }

        public a(@NonNull ByteBuffer byteBuffer) {
            this.f2171a = byteBuffer;
        }

        @Override // java.io.InputStream
        public int read(@NonNull byte[] bArr, int i9, int i10) {
            if (!this.f2171a.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(i10, available());
            this.f2171a.get(bArr, i9, iMin);
            return iMin;
        }
    }

    @NonNull
    /* renamed from: a */
    public static ByteBuffer m2103a(@NonNull File file) throws Throwable {
        Throwable th;
        RandomAccessFile randomAccessFile;
        FileChannel fileChannel = null;
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new IOException("File too large to map into memory");
            }
            if (length == 0) {
                throw new IOException("File unsuitable for memory mapping");
            }
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                try {
                    MappedByteBuffer mappedByteBufferLoad = channel.map(FileChannel.MapMode.READ_ONLY, 0L, length).load();
                    try {
                        channel.close();
                    } catch (IOException unused) {
                    }
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused2) {
                    }
                    return mappedByteBufferLoad;
                } catch (Throwable th2) {
                    th = th2;
                    fileChannel = channel;
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException unused3) {
                        }
                    }
                    if (randomAccessFile == null) {
                        throw th;
                    }
                    try {
                        randomAccessFile.close();
                        throw th;
                    } catch (IOException unused4) {
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            randomAccessFile = null;
        }
    }

    /* renamed from: d */
    public static ByteBuffer m2106d(ByteBuffer byteBuffer) {
        return (ByteBuffer) byteBuffer.position(0);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c4.a$b */
    public static final class b {

        /* renamed from: a */
        public final int f2173a;

        /* renamed from: b */
        public final int f2174b;

        /* renamed from: c */
        public final byte[] f2175c;

        public b(@NonNull byte[] bArr, int i9, int i10) {
            this.f2175c = bArr;
            this.f2173a = i9;
            this.f2174b = i10;
        }
    }

    @NonNull
    /* renamed from: b */
    public static ByteBuffer m2104b(@NonNull InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        byte[] andSet = f2169b.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[16384];
        }
        while (true) {
            int i9 = inputStream.read(andSet);
            if (i9 < 0) {
                f2169b.set(andSet);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return m2106d(ByteBuffer.allocateDirect(byteArray.length).put(byteArray));
            }
            byteArrayOutputStream.write(andSet, 0, i9);
        }
    }

    @NonNull
    /* renamed from: g */
    public static InputStream m2109g(@NonNull ByteBuffer byteBuffer) {
        return new a(byteBuffer);
    }

    @Nullable
    /* renamed from: c */
    public static b m2105c(@NonNull ByteBuffer byteBuffer) {
        if (!byteBuffer.isReadOnly() && byteBuffer.hasArray()) {
            return new b(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        }
        return null;
    }

    @NonNull
    /* renamed from: e */
    public static byte[] m2107e(@NonNull ByteBuffer byteBuffer) {
        b bVarM2105c = m2105c(byteBuffer);
        if (bVarM2105c != null && bVarM2105c.f2173a == 0 && bVarM2105c.f2174b == bVarM2105c.f2175c.length) {
            return byteBuffer.array();
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byte[] bArr = new byte[byteBufferAsReadOnlyBuffer.limit()];
        m2106d(byteBufferAsReadOnlyBuffer);
        byteBufferAsReadOnlyBuffer.get(bArr);
        return bArr;
    }

    /* renamed from: f */
    public static void m2108f(@NonNull ByteBuffer byteBuffer, @NonNull File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        m2106d(byteBuffer);
        FileChannel channel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                channel = randomAccessFile.getChannel();
                channel.write(byteBuffer);
                channel.force(false);
                channel.close();
                randomAccessFile.close();
                try {
                    channel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
            } catch (Throwable th) {
                th = th;
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                        throw th;
                    } catch (IOException unused4) {
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }

    /* renamed from: h */
    public static void m2110h(@NonNull ByteBuffer byteBuffer, @NonNull OutputStream outputStream) throws IOException {
        b bVarM2105c = m2105c(byteBuffer);
        if (bVarM2105c != null) {
            byte[] bArr = bVarM2105c.f2175c;
            int i9 = bVarM2105c.f2173a;
            outputStream.write(bArr, i9, bVarM2105c.f2174b + i9);
            return;
        }
        byte[] andSet = f2169b.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[16384];
        }
        while (byteBuffer.remaining() > 0) {
            int iMin = Math.min(byteBuffer.remaining(), andSet.length);
            byteBuffer.get(andSet, 0, iMin);
            outputStream.write(andSet, 0, iMin);
        }
        f2169b.set(andSet);
    }
}
