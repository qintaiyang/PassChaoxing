package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.view.Surface;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.RequiresApi;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.text.C36700v0;
import okhttp3.internal.p819ws.WebSocketProtocol;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
final class GifInfoHandle {

    /* renamed from: a */
    public volatile long f142147a;

    public GifInfoHandle() {
    }

    private static native void bindSurface(long j11, Surface surface, long[] jArr);

    public static native int createTempNativeFileDescriptor() throws GifIOException;

    public static native int extractNativeFileDescriptor(FileDescriptor fileDescriptor, boolean z11) throws GifIOException;

    private static native void free(long j11);

    private static native long getAllocationByteCount(long j11);

    private static native String getComment(long j11);

    private static native int getCurrentFrameIndex(long j11);

    private static native int getCurrentLoop(long j11);

    private static native int getCurrentPosition(long j11);

    private static native int getDuration(long j11);

    private static native int getFrameDuration(long j11, int i11);

    private static native int getHeight(long j11);

    private static native int getLoopCount(long j11);

    private static native long getMetadataByteCount(long j11);

    private static native int getNativeErrorCode(long j11);

    private static native int getNumberOfFrames(long j11);

    private static native long[] getSavedState(long j11);

    private static native long getSourceLength(long j11);

    private static native int getWidth(long j11);

    private static native void glTexImage2D(long j11, int i11, int i12);

    private static native void glTexSubImage2D(long j11, int i11, int i12);

    private static native void initTexImageDescriptor(long j11);

    private static native boolean isAnimationCompleted(long j11);

    private static native boolean isOpaque(long j11);

    public static native long openByteArray(byte[] bArr) throws GifIOException;

    public static native long openDirectByteBuffer(ByteBuffer byteBuffer) throws GifIOException;

    public static native long openFile(String str) throws GifIOException;

    public static native long openNativeFileDescriptor(int i11, long j11) throws GifIOException;

    public static native long openStream(InputStream inputStream) throws GifIOException;

    private static native void postUnbindSurface(long j11);

    private static native long renderFrame(long j11, Bitmap bitmap);

    private static native boolean reset(long j11);

    private static native long restoreRemainder(long j11);

    private static native int restoreSavedState(long j11, long[] jArr, Bitmap bitmap);

    private static native void saveRemainder(long j11);

    private static native void seekToFrame(long j11, int i11, Bitmap bitmap);

    private static native void seekToFrameGL(long j11, int i11);

    private static native void seekToTime(long j11, int i11, Bitmap bitmap);

    private static native void setLoopCount(long j11, char c11);

    private static native void setOptions(long j11, char c11, boolean z11);

    private static native void setSpeedFactor(long j11, float f11);

    private static native void startDecoderThread(long j11);

    private static native void stopDecoderThread(long j11);

    /* renamed from: A */
    public synchronized void m159063A() {
        free(this.f142147a);
        this.f142147a = 0L;
    }

    /* renamed from: B */
    public synchronized long m159064B(Bitmap bitmap) {
        return renderFrame(this.f142147a, bitmap);
    }

    /* renamed from: C */
    public synchronized boolean m159065C() {
        return reset(this.f142147a);
    }

    /* renamed from: D */
    public synchronized long m159066D() {
        return restoreRemainder(this.f142147a);
    }

    /* renamed from: E */
    public synchronized int m159067E(long[] jArr, Bitmap bitmap) {
        return restoreSavedState(this.f142147a, jArr, bitmap);
    }

    /* renamed from: F */
    public synchronized void m159068F() {
        saveRemainder(this.f142147a);
    }

    /* renamed from: G */
    public synchronized void m159069G(@IntRange(from = 0, m970to = 2147483647L) int i11, Bitmap bitmap) {
        seekToFrame(this.f142147a, i11, bitmap);
    }

    /* renamed from: I */
    public synchronized void m159071I(@IntRange(from = 0, m970to = 2147483647L) int i11, Bitmap bitmap) {
        seekToTime(this.f142147a, i11, bitmap);
    }

    /* renamed from: L */
    public void m159074L(@FloatRange(from = 0.0d, fromInclusive = false) float f11) {
        if (f11 <= 0.0f || Float.isNaN(f11)) {
            throw new IllegalArgumentException("Speed factor is not positive");
        }
        if (f11 < 4.656613E-10f) {
            f11 = 4.656613E-10f;
        }
        synchronized (this) {
            setSpeedFactor(this.f142147a, f11);
        }
    }

    /* renamed from: b */
    public synchronized long m159079b() {
        return getAllocationByteCount(this.f142147a);
    }

    /* renamed from: c */
    public synchronized String m159080c() {
        return getComment(this.f142147a);
    }

    /* renamed from: d */
    public synchronized int m159081d() {
        return getCurrentFrameIndex(this.f142147a);
    }

    /* renamed from: e */
    public synchronized int m159082e() {
        return getCurrentLoop(this.f142147a);
    }

    /* renamed from: f */
    public synchronized int m159083f() {
        return getCurrentPosition(this.f142147a);
    }

    /* renamed from: g */
    public synchronized int m159084g() {
        return getDuration(this.f142147a);
    }

    /* renamed from: h */
    public synchronized int m159085h(@IntRange(from = 0) int i11) {
        m159077O(i11);
        return getFrameDuration(this.f142147a, i11);
    }

    /* renamed from: i */
    public synchronized int m159086i() {
        return getHeight(this.f142147a);
    }

    /* renamed from: j */
    public synchronized int m159087j() {
        return getLoopCount(this.f142147a);
    }

    /* renamed from: k */
    public synchronized long m159088k() {
        return getMetadataByteCount(this.f142147a);
    }

    /* renamed from: l */
    public synchronized int m159089l() {
        return getNativeErrorCode(this.f142147a);
    }

    /* renamed from: n */
    public synchronized int m159090n() {
        return getNumberOfFrames(this.f142147a);
    }

    /* renamed from: o */
    public synchronized long[] m159091o() {
        return getSavedState(this.f142147a);
    }

    /* renamed from: p */
    public synchronized long m159092p() {
        return getSourceLength(this.f142147a);
    }

    /* renamed from: q */
    public synchronized int m159093q() {
        return getWidth(this.f142147a);
    }

    /* renamed from: u */
    public synchronized boolean m159097u() {
        return isAnimationCompleted(this.f142147a);
    }

    /* renamed from: v */
    public synchronized boolean m159098v() {
        return isOpaque(this.f142147a);
    }

    /* renamed from: w */
    public synchronized boolean m159099w() {
        return this.f142147a == 0;
    }

    /* renamed from: z */
    public synchronized void m159100z() {
        postUnbindSurface(this.f142147a);
    }

    public GifInfoHandle(FileDescriptor fileDescriptor) throws GifIOException {
        this.f142147a = m159061x(fileDescriptor, 0L, true);
    }

    /* renamed from: x */
    public static long m159061x(FileDescriptor fileDescriptor, long j11, boolean z11) throws GifIOException {
        int iM159060m;
        if (Build.VERSION.SDK_INT > 27) {
            try {
                iM159060m = m159060m(fileDescriptor, z11);
            } catch (Exception e11) {
                throw new GifIOException(GifError.OPEN_FAILED.errorCode, e11.getMessage());
            }
        } else {
            iM159060m = extractNativeFileDescriptor(fileDescriptor, z11);
        }
        return openNativeFileDescriptor(iM159060m, j11);
    }

    /* renamed from: y */
    public static GifInfoHandle m159062y(ContentResolver contentResolver, Uri uri) throws IOException {
        if ("file".equals(uri.getScheme())) {
            return new GifInfoHandle(uri.getPath());
        }
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
            return new GifInfoHandle(assetFileDescriptorOpenAssetFileDescriptor);
        }
        throw new IOException("Could not open AssetFileDescriptor for " + uri);
    }

    /* renamed from: J */
    public void m159072J(@IntRange(from = 0, m970to = WebSocketProtocol.PAYLOAD_SHORT_MAX) int i11) {
        if (i11 < 0 || i11 > 65535) {
            throw new IllegalArgumentException("Loop count of range <0, 65535>");
        }
        synchronized (this) {
            setLoopCount(this.f142147a, (char) i11);
        }
    }

    /* renamed from: K */
    public void m159073K(char c11, boolean z11) {
        setOptions(this.f142147a, c11, z11);
    }

    /* renamed from: M */
    public void m159075M() {
        startDecoderThread(this.f142147a);
    }

    /* renamed from: N */
    public void m159076N() {
        stopDecoderThread(this.f142147a);
    }

    /* renamed from: O */
    public final void m159077O(@IntRange(from = 0) int i11) {
        int numberOfFrames = getNumberOfFrames(this.f142147a);
        if (i11 < 0 || i11 >= numberOfFrames) {
            throw new IndexOutOfBoundsException("Frame index is not in range <0;" + numberOfFrames + C36700v0.f136562f);
        }
    }

    /* renamed from: a */
    public void m159078a(Surface surface, long[] jArr) {
        bindSurface(this.f142147a, surface, jArr);
    }

    /* renamed from: r */
    public void m159094r(int i11, int i12) {
        glTexImage2D(this.f142147a, i11, i12);
    }

    /* renamed from: s */
    public void m159095s(int i11, int i12) {
        glTexSubImage2D(this.f142147a, i11, i12);
    }

    /* renamed from: t */
    public void m159096t() {
        initTexImageDescriptor(this.f142147a);
    }

    static {
        C39102n.m159229c();
    }

    @RequiresApi(21)
    /* renamed from: m */
    public static int m159060m(FileDescriptor fileDescriptor, boolean z11) throws GifIOException, ErrnoException {
        try {
            int iCreateTempNativeFileDescriptor = createTempNativeFileDescriptor();
            Os.dup2(fileDescriptor, iCreateTempNativeFileDescriptor);
            return iCreateTempNativeFileDescriptor;
        } finally {
            if (z11) {
                Os.close(fileDescriptor);
            }
        }
    }

    /* renamed from: H */
    public void m159070H(@IntRange(from = 0) int i11) {
        m159077O(i11);
        seekToFrameGL(this.f142147a, i11);
    }

    public void finalize() throws Throwable {
        try {
            m159063A();
        } finally {
            super.finalize();
        }
    }

    public GifInfoHandle(byte[] bArr) throws GifIOException {
        this.f142147a = openByteArray(bArr);
    }

    public GifInfoHandle(ByteBuffer byteBuffer) throws GifIOException {
        this.f142147a = openDirectByteBuffer(byteBuffer);
    }

    public GifInfoHandle(String str) throws GifIOException {
        this.f142147a = openFile(str);
    }

    public GifInfoHandle(InputStream inputStream) throws GifIOException {
        if (inputStream.markSupported()) {
            this.f142147a = openStream(inputStream);
            return;
        }
        throw new IllegalArgumentException("InputStream does not support marking");
    }

    public GifInfoHandle(AssetFileDescriptor assetFileDescriptor) throws IOException {
        try {
            this.f142147a = m159061x(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), false);
        } finally {
            try {
                assetFileDescriptor.close();
            } catch (IOException unused) {
            }
        }
    }
}
