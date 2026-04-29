package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface ImageHeaderParser {

    /* renamed from: a */
    public static final int f15789a = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        ANIMATED_WEBP(true),
        AVIF(true),
        UNKNOWN(false);

        private final boolean hasAlpha;

        public boolean hasAlpha() {
            return this.hasAlpha;
        }

        public boolean isWebp() {
            int i11 = C5417a.f15790a[ordinal()];
            return i11 == 1 || i11 == 2 || i11 == 3;
        }

        ImageType(boolean z11) {
            this.hasAlpha = z11;
        }
    }

    /* renamed from: a */
    int mo17607a(@NonNull ByteBuffer byteBuffer, @NonNull InterfaceC5444b interfaceC5444b) throws IOException;

    @NonNull
    /* renamed from: b */
    ImageType mo17608b(@NonNull InputStream inputStream) throws IOException;

    /* renamed from: c */
    int mo17609c(@NonNull InputStream inputStream, @NonNull InterfaceC5444b interfaceC5444b) throws IOException;

    @NonNull
    /* renamed from: d */
    ImageType mo17610d(@NonNull ByteBuffer byteBuffer) throws IOException;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.ImageHeaderParser$a */
    public static /* synthetic */ class C5417a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f15790a;

        static {
            int[] iArr = new int[ImageType.values().length];
            f15790a = iArr;
            try {
                iArr[ImageType.WEBP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15790a[ImageType.WEBP_A.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15790a[ImageType.ANIMATED_WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}
