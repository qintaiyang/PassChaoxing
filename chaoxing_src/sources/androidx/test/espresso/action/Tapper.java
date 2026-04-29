package androidx.test.espresso.action;

import androidx.test.espresso.UiController;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface Tapper {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Status {
        SUCCESS,
        WARNING,
        FAILURE
    }

    @Deprecated
    Status sendTap(UiController uiController, float[] fArr, float[] fArr2);

    Status sendTap(UiController uiController, float[] fArr, float[] fArr2, int i11, int i12);
}
