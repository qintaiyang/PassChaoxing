package p620ha.excited;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class BigNews {
    public static native synchronized boolean diff(String str, String str2, String str3);

    public static native synchronized boolean make(String str, String str2, String str3);

    static {
        System.loadLibrary("bigNews");
    }
}
