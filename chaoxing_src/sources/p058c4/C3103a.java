package p058c4;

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
public final class C3103a {

    /* renamed from: a */
    public static final int f3659a = 16384;

    /* renamed from: b */
    public static final AtomicReference<byte[]> f3660b = new AtomicReference<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c4.a$a */
    public static class a extends InputStream {

        /* renamed from: c */
        public static final int f3661c = -1;

        /* renamed from: a */
        @NonNull
        public final ByteBuffer f3662a;

        /* renamed from: b */
        public int f3663b = -1;

        @Override // java.io.InputStream
        public synchronized void mark(int i11) {
            this.f3663b = this.f3662a.position();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f3662a.hasRemaining()) {
                return this.f3662a.get() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public synchronized void reset() throws IOException {
            int i11 = this.f3663b;
            if (i11 == -1) {
                throw new IOException("Cannot reset to unset mark position");
            }
            this.f3662a.position(i11);
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f3662a.remaining();
        }

        @Override // java.io.InputStream
        public long skip(long j11) {
            if (!this.f3662a.hasRemaining()) {
                return -1L;
            }
            long jMin = Math.min(j11, available());
            this.f3662a.position((int) (r0.position() + jMin));
            return jMin;
        }

        public a(@NonNull ByteBuffer byteBuffer) {
            this.f3662a = byteBuffer;
        }

        @Override // java.io.InputStream
        public int read(@NonNull byte[] bArr, int i11, int i12) {
            if (!this.f3662a.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(i12, available());
            this.f3662a.get(bArr, i11, iMin);
            return iMin;
        }
    }

    @NonNull
    /* renamed from: a */
    public static ByteBuffer m5034a(@NonNull File file) throws Throwable {
        Throwable th2;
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
                } catch (Throwable th3) {
                    th2 = th3;
                    fileChannel = channel;
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException unused3) {
                        }
                    }
                    if (randomAccessFile == null) {
                        throw th2;
                    }
                    try {
                        randomAccessFile.close();
                        throw th2;
                    } catch (IOException unused4) {
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Throwable th5) {
            th2 = th5;
            randomAccessFile = null;
        }
    }

    /* renamed from: d */
    public static ByteBuffer m5037d(ByteBuffer byteBuffer) {
        return (ByteBuffer) byteBuffer.position(0);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c4.a$b */
    public static final class b {

        /* renamed from: a */
        public final int f3664a;

        /* renamed from: b */
        public final int f3665b;

        /* renamed from: c */
        public final byte[] f3666c;

        public b(@NonNull byte[] bArr, int i11, int i12) {
            this.f3666c = bArr;
            this.f3664a = i11;
            this.f3665b = i12;
        }
    }

    @NonNull
    /* renamed from: b */
    public static ByteBuffer m5035b(@NonNull InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        byte[] andSet = f3660b.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[16384];
        }
        while (true) {
            int i11 = inputStream.read(andSet);
            if (i11 < 0) {
                f3660b.set(andSet);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return m5037d(ByteBuffer.allocateDirect(byteArray.length).put(byteArray));
            }
            byteArrayOutputStream.write(andSet, 0, i11);
        }
    }

    @NonNull
    /* renamed from: g */
    public static InputStream m5040g(@NonNull ByteBuffer byteBuffer) {
        return new a(byteBuffer);
    }

    @Nullable
    /* renamed from: c */
    public static b m5036c(@NonNull ByteBuffer byteBuffer) {
        if (!byteBuffer.isReadOnly() && byteBuffer.hasArray()) {
            return new b(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        }
        return null;
    }

    @NonNull
    /* renamed from: e */
    public static byte[] m5038e(@NonNull ByteBuffer byteBuffer) {
        b bVarM5036c = m5036c(byteBuffer);
        if (bVarM5036c != null && bVarM5036c.f3664a == 0 && bVarM5036c.f3665b == bVarM5036c.f3666c.length) {
            return byteBuffer.array();
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byte[] bArr = new byte[byteBufferAsReadOnlyBuffer.limit()];
        m5037d(byteBufferAsReadOnlyBuffer);
        byteBufferAsReadOnlyBuffer.get(bArr);
        return bArr;
    }

    /* renamed from: f */
    public static void m5039f(@NonNull ByteBuffer byteBuffer, @NonNull File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        m5037d(byteBuffer);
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
            } catch (Throwable th2) {
                th = th2;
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
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
    }

    /* renamed from: h */
    public static void m5041h(@NonNull ByteBuffer byteBuffer, @NonNull OutputStream outputStream) throws IOException {
        b bVarM5036c = m5036c(byteBuffer);
        if (bVarM5036c != null) {
            byte[] bArr = bVarM5036c.f3666c;
            int i11 = bVarM5036c.f3664a;
            outputStream.write(bArr, i11, bVarM5036c.f3665b + i11);
            return;
        }
        byte[] andSet = f3660b.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[16384];
        }
        while (byteBuffer.remaining() > 0) {
            int iMin = Math.min(byteBuffer.remaining(), andSet.length);
            byteBuffer.get(andSet, 0, iMin);
            outputStream.write(andSet, 0, iMin);
        }
        f3660b.set(andSet);
    }
}
