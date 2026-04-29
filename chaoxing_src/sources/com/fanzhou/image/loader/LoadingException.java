package com.fanzhou.image.loader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LoadingException {

    /* renamed from: a */
    public final ExceptionType f98875a;

    /* renamed from: b */
    public final Throwable f98876b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ExceptionType {
        IO_ERROR,
        DECODING_ERROR,
        NETWORK_DENIED,
        OUT_OF_MEMORY,
        UNKNOWN
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.image.loader.LoadingException$a */
    public static /* synthetic */ class C25835a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f98877a;

        static {
            int[] iArr = new int[ExceptionType.values().length];
            f98877a = iArr;
            try {
                iArr[ExceptionType.IO_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f98877a[ExceptionType.NETWORK_DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f98877a[ExceptionType.DECODING_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f98877a[ExceptionType.OUT_OF_MEMORY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f98877a[ExceptionType.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    public Throwable m105593a() {
        return this.f98876b;
    }

    /* renamed from: c */
    public ExceptionType m105595c() {
        return this.f98875a;
    }

    public LoadingException(ExceptionType type, Throwable exception) {
        this.f98875a = type;
        this.f98876b = exception;
    }

    /* renamed from: b */
    public String m105594b() {
        int i11 = C25835a.f98877a[m105595c().ordinal()];
        if (i11 != 1 && i11 != 2) {
            return "加载失败";
        }
        return "网络连接失败";
    }
}
