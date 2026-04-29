package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.provider.C1286c;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p758m3.C37614d;
import p758m3.C37615e;
import p758m3.InterfaceC37616f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class VideoDecoder<T> implements InterfaceC37616f<T, Bitmap> {

    /* renamed from: d */
    public static final String f16186d = "VideoDecoder";

    /* renamed from: e */
    public static final long f16187e = -1;

    /* renamed from: f */
    @VisibleForTesting
    public static final int f16188f = 2;

    /* renamed from: g */
    public static final C37614d<Long> f16189g = C37614d.m154608a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new C5496a());

    /* renamed from: h */
    public static final C37614d<Integer> f16190h = C37614d.m154608a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new C5497b());

    /* renamed from: i */
    public static final C5500e f16191i = new C5500e();

    /* renamed from: j */
    public static final List<String> f16192j = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));

    /* renamed from: a */
    public final InterfaceC5501f<T> f16193a;

    /* renamed from: b */
    public final InterfaceC5447e f16194b;

    /* renamed from: c */
    public final C5500e f16195c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class VideoDecoderException extends RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;

        public VideoDecoderException() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$b */
    public class C5497b implements C37614d.b<Integer> {

        /* renamed from: a */
        public final ByteBuffer f16197a = ByteBuffer.allocate(4);

        @Override // p758m3.C37614d.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo17956a(@NonNull byte[] bArr, @NonNull Integer num, @NonNull MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f16197a) {
                this.f16197a.position(0);
                messageDigest.update(this.f16197a.putInt(num.intValue()).array());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$c */
    public static final class C5498c implements InterfaceC5501f<AssetFileDescriptor> {
        public C5498c() {
        }

        public /* synthetic */ C5498c(C5496a c5496a) {
            this();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.InterfaceC5501f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo17959a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) throws IllegalArgumentException {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(23)
    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$d */
    public static final class C5499d implements InterfaceC5501f<ByteBuffer> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$d$a */
        public class a extends MediaDataSource {

            /* renamed from: a */
            public final /* synthetic */ ByteBuffer f16198a;

            public a(ByteBuffer byteBuffer) {
                this.f16198a = byteBuffer;
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.f16198a.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j11, byte[] bArr, int i11, int i12) {
                if (j11 >= this.f16198a.limit()) {
                    return -1;
                }
                this.f16198a.position((int) j11);
                int iMin = Math.min(i12, this.f16198a.remaining());
                this.f16198a.get(bArr, i11, iMin);
                return iMin;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.InterfaceC5501f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo17959a(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) throws IllegalArgumentException {
            mediaMetadataRetriever.setDataSource(new a(byteBuffer));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$e */
    public static class C5500e {
        /* renamed from: a */
        public MediaMetadataRetriever m17962a() {
            return new MediaMetadataRetriever();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$f */
    public interface InterfaceC5501f<T> {
        /* renamed from: a */
        void mo17959a(MediaMetadataRetriever mediaMetadataRetriever, T t11);
    }

    public VideoDecoder(InterfaceC5447e interfaceC5447e, InterfaceC5501f<T> interfaceC5501f) {
        this(interfaceC5447e, interfaceC5501f, f16191i);
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: a */
    public boolean mo17954a(@NonNull T t11, @NonNull C37615e c37615e) {
        return true;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$a */
    public class C5496a implements C37614d.b<Long> {

        /* renamed from: a */
        public final ByteBuffer f16196a = ByteBuffer.allocate(8);

        @Override // p758m3.C37614d.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo17956a(@NonNull byte[] bArr, @NonNull Long l11, @NonNull MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f16196a) {
                this.f16196a.position(0);
                messageDigest.update(this.f16196a.putLong(l11.longValue()).array());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.VideoDecoder$g */
    public static final class C5502g implements InterfaceC5501f<ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.InterfaceC5501f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo17959a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) throws IllegalArgumentException {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    @VisibleForTesting
    public VideoDecoder(InterfaceC5447e interfaceC5447e, InterfaceC5501f<T> interfaceC5501f, C5500e c5500e) {
        this.f16194b = interfaceC5447e;
        this.f16193a = interfaceC5501f;
        this.f16195c = c5500e;
    }

    /* renamed from: c */
    public static InterfaceC37616f<AssetFileDescriptor, Bitmap> m17944c(InterfaceC5447e interfaceC5447e) {
        return new VideoDecoder(interfaceC5447e, new C5498c(null));
    }

    @RequiresApi(api = 23)
    /* renamed from: d */
    public static InterfaceC37616f<ByteBuffer, Bitmap> m17945d(InterfaceC5447e interfaceC5447e) {
        return new VideoDecoder(interfaceC5447e, new C5499d());
    }

    /* renamed from: e */
    public static Bitmap m17946e(MediaMetadataRetriever mediaMetadataRetriever, Bitmap bitmap) {
        if (m17951j()) {
            try {
                if (m17950i(mediaMetadataRetriever)) {
                    if (Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) != 180) {
                        return bitmap;
                    }
                    if (Log.isLoggable(f16186d, 3)) {
                        Log.d(f16186d, "Applying HDR 180 deg thumbnail correction");
                    }
                    Matrix matrix = new Matrix();
                    matrix.postRotate(180.0f, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
                    return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                }
            } catch (NumberFormatException unused) {
                if (!Log.isLoggable(f16186d, 3)) {
                    return bitmap;
                }
                Log.d(f16186d, "Exception trying to extract HDR transfer function or rotation");
                return bitmap;
            }
        }
        return bitmap;
    }

    @Nullable
    /* renamed from: f */
    public static Bitmap m17947f(MediaMetadataRetriever mediaMetadataRetriever, long j11, int i11, int i12, int i13, DownsampleStrategy downsampleStrategy) {
        Bitmap bitmapM17949h = (Build.VERSION.SDK_INT < 27 || i12 == Integer.MIN_VALUE || i13 == Integer.MIN_VALUE || downsampleStrategy == DownsampleStrategy.f16176f) ? null : m17949h(mediaMetadataRetriever, j11, i11, i12, i13, downsampleStrategy);
        if (bitmapM17949h == null) {
            bitmapM17949h = m17948g(mediaMetadataRetriever, j11, i11);
        }
        Bitmap bitmapM17946e = m17946e(mediaMetadataRetriever, bitmapM17949h);
        if (bitmapM17946e != null) {
            return bitmapM17946e;
        }
        throw new VideoDecoderException();
    }

    @Nullable
    @TargetApi(27)
    /* renamed from: h */
    public static Bitmap m17949h(MediaMetadataRetriever mediaMetadataRetriever, long j11, int i11, int i12, int i13, DownsampleStrategy downsampleStrategy) {
        try {
            int i14 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i15 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i16 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i16 == 90 || i16 == 270) {
                i15 = i14;
                i14 = i15;
            }
            float fMo17939b = downsampleStrategy.mo17939b(i14, i15, i12, i13);
            return mediaMetadataRetriever.getScaledFrameAtTime(j11, i11, Math.round(i14 * fMo17939b), Math.round(fMo17939b * i15));
        } catch (Throwable th2) {
            if (!Log.isLoggable(f16186d, 3)) {
                return null;
            }
            Log.d(f16186d, "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th2);
            return null;
        }
    }

    @RequiresApi(30)
    /* renamed from: i */
    public static boolean m17950i(MediaMetadataRetriever mediaMetadataRetriever) throws NumberFormatException {
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(36);
        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
        int i11 = Integer.parseInt(strExtractMetadata);
        return (i11 == 7 || i11 == 6) && Integer.parseInt(strExtractMetadata2) == 6;
    }

    @VisibleForTesting
    /* renamed from: j */
    public static boolean m17951j() {
        if (Build.MODEL.startsWith("Pixel") && Build.VERSION.SDK_INT == 33) {
            return m17952k();
        }
        int i11 = Build.VERSION.SDK_INT;
        return i11 >= 30 && i11 < 33;
    }

    /* renamed from: k */
    public static boolean m17952k() {
        Iterator<String> it = f16192j.iterator();
        while (it.hasNext()) {
            if (Build.ID.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public static InterfaceC37616f<ParcelFileDescriptor, Bitmap> m17953l(InterfaceC5447e interfaceC5447e) {
        return new VideoDecoder(interfaceC5447e, new C5502g());
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: b */
    public InterfaceC5482s<Bitmap> mo17955b(@NonNull T t11, int i11, int i12, @NonNull C37615e c37615e) throws Exception {
        long jLongValue = ((Long) c37615e.m154617c(f16189g)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) c37615e.m154617c(f16190h);
        if (num == null) {
            num = 2;
        }
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) c37615e.m154617c(DownsampleStrategy.f16178h);
        if (downsampleStrategy == null) {
            downsampleStrategy = DownsampleStrategy.f16177g;
        }
        DownsampleStrategy downsampleStrategy2 = downsampleStrategy;
        MediaMetadataRetriever mediaMetadataRetrieverM17962a = this.f16195c.m17962a();
        try {
            this.f16193a.mo17959a(mediaMetadataRetrieverM17962a, t11);
            Bitmap bitmapM17947f = m17947f(mediaMetadataRetrieverM17962a, jLongValue, num.intValue(), i11, i12, downsampleStrategy2);
            if (Build.VERSION.SDK_INT >= 29) {
                C1286c.m1759a(mediaMetadataRetrieverM17962a);
            } else {
                mediaMetadataRetrieverM17962a.release();
            }
            return C5517h.m18004c(bitmapM17947f, this.f16194b);
        } catch (Throwable th2) {
            if (Build.VERSION.SDK_INT >= 29) {
                C1286c.m1759a(mediaMetadataRetrieverM17962a);
                throw th2;
            }
            mediaMetadataRetrieverM17962a.release();
            throw th2;
        }
    }

    /* renamed from: g */
    public static Bitmap m17948g(MediaMetadataRetriever mediaMetadataRetriever, long j11, int i11) {
        return mediaMetadataRetriever.getFrameAtTime(j11, i11);
    }
}
