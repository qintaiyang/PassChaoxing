package androidx.constraintlayout.core.state;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface RegistryCallback {
    String currentLayoutInformation();

    String currentMotionScene();

    long getLastModified();

    void onDimensions(int i11, int i12);

    void onNewMotionScene(String str);

    void onProgress(float f11);

    void setDrawDebug(int i11);

    void setLayoutInformationMode(int i11);
}
