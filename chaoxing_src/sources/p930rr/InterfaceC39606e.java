package p930rr;

import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rr.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC39606e {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rr.e$a */
    public interface a {
        /* renamed from: b */
        void mo40182b(File downFile);

        void onError(String msg);

        void onProgress(long currentOffset, long totalLength);

        void onStart();
    }

    /* renamed from: a */
    void mo153871a(String downloadUrl);

    /* renamed from: b */
    void mo153872b(String fileName);

    /* renamed from: c */
    void mo153873c(String parentPath);

    void cancel();

    /* renamed from: d */
    void mo153874d(a callback);
}
