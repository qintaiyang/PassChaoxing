package com.fanzhou.loader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LoadingException {
    private final Throwable exception;
    private final ExceptionType type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ExceptionType {
        IO_ERROR,
        DECODING_ERROR,
        NETWORK_DENIED,
        OUT_OF_MEMORY,
        UNKNOWN
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.loader.LoadingException$1 */
    public static /* synthetic */ class C258441 {
        static final /* synthetic */ int[] $SwitchMap$com$fanzhou$loader$LoadingException$ExceptionType;

        static {
            int[] iArr = new int[ExceptionType.values().length];
            $SwitchMap$com$fanzhou$loader$LoadingException$ExceptionType = iArr;
            try {
                iArr[ExceptionType.IO_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$fanzhou$loader$LoadingException$ExceptionType[ExceptionType.NETWORK_DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$fanzhou$loader$LoadingException$ExceptionType[ExceptionType.DECODING_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$fanzhou$loader$LoadingException$ExceptionType[ExceptionType.OUT_OF_MEMORY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$fanzhou$loader$LoadingException$ExceptionType[ExceptionType.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public Throwable getException() {
        return this.exception;
    }

    public ExceptionType getType() {
        return this.type;
    }

    public LoadingException(ExceptionType type, Throwable exception) {
        this.type = type;
        this.exception = exception;
    }

    public String getExceptionMessage() {
        int i11 = C258441.$SwitchMap$com$fanzhou$loader$LoadingException$ExceptionType[getType().ordinal()];
        if (i11 != 1 && i11 != 2) {
            return "加载失败";
        }
        return "网络连接失败";
    }
}
