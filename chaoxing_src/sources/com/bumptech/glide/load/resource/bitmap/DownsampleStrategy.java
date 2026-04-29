package com.bumptech.glide.load.resource.bitmap;

import p758m3.C37614d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class DownsampleStrategy {

    /* renamed from: a */
    public static final DownsampleStrategy f16171a = new C5490a();

    /* renamed from: b */
    public static final DownsampleStrategy f16172b = new C5491b();

    /* renamed from: c */
    public static final DownsampleStrategy f16173c = new C5494e();

    /* renamed from: d */
    public static final DownsampleStrategy f16174d = new C5492c();

    /* renamed from: e */
    public static final DownsampleStrategy f16175e;

    /* renamed from: f */
    public static final DownsampleStrategy f16176f;

    /* renamed from: g */
    public static final DownsampleStrategy f16177g;

    /* renamed from: h */
    public static final C37614d<DownsampleStrategy> f16178h;

    /* renamed from: i */
    public static final boolean f16179i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SampleSizeRounding {
        MEMORY,
        QUALITY
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$a */
    public static class C5490a extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public float mo17939b(int i11, int i12, int i13, int i14) {
            if (Math.min(i12 / i14, i11 / i13) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r1);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public SampleSizeRounding mo17938a(int i11, int i12, int i13, int i14) {
            return SampleSizeRounding.QUALITY;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$b */
    public static class C5491b extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public float mo17939b(int i11, int i12, int i13, int i14) {
            int iCeil = (int) Math.ceil(Math.max(i12 / i14, i11 / i13));
            return 1.0f / (r2 << (Math.max(1, Integer.highestOneBit(iCeil)) >= iCeil ? 0 : 1));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public SampleSizeRounding mo17938a(int i11, int i12, int i13, int i14) {
            return SampleSizeRounding.MEMORY;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$c */
    public static class C5492c extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public float mo17939b(int i11, int i12, int i13, int i14) {
            return Math.min(1.0f, DownsampleStrategy.f16173c.mo17939b(i11, i12, i13, i14));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public SampleSizeRounding mo17938a(int i11, int i12, int i13, int i14) {
            if (mo17939b(i11, i12, i13, i14) == 1.0f) {
                return SampleSizeRounding.QUALITY;
            }
            return DownsampleStrategy.f16173c.mo17938a(i11, i12, i13, i14);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$d */
    public static class C5493d extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public float mo17939b(int i11, int i12, int i13, int i14) {
            return Math.max(i13 / i11, i14 / i12);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public SampleSizeRounding mo17938a(int i11, int i12, int i13, int i14) {
            return SampleSizeRounding.QUALITY;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$e */
    public static class C5494e extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public SampleSizeRounding mo17938a(int i11, int i12, int i13, int i14) {
            return DownsampleStrategy.f16179i ? SampleSizeRounding.QUALITY : SampleSizeRounding.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public float mo17939b(int i11, int i12, int i13, int i14) {
            if (DownsampleStrategy.f16179i) {
                return Math.min(i13 / i11, i14 / i12);
            }
            if (Math.max(i12 / i14, i11 / i13) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$f */
    public static class C5495f extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: a */
        public SampleSizeRounding mo17938a(int i11, int i12, int i13, int i14) {
            return SampleSizeRounding.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        /* renamed from: b */
        public float mo17939b(int i11, int i12, int i13, int i14) {
            return 1.0f;
        }
    }

    /* renamed from: a */
    public abstract SampleSizeRounding mo17938a(int i11, int i12, int i13, int i14);

    /* renamed from: b */
    public abstract float mo17939b(int i11, int i12, int i13, int i14);

    static {
        C5493d c5493d = new C5493d();
        f16175e = c5493d;
        f16176f = new C5495f();
        f16177g = c5493d;
        f16178h = C37614d.m154612g("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", c5493d);
        f16179i = true;
    }
}
