package androidx.test.runner.screenshot;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import androidx.test.InstrumentationRegistry;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class UiAutomationWrapper {
    @VisibleForTesting
    public UiAutomationWrapper() {
    }

    public Bitmap takeScreenshot() {
        return InstrumentationRegistry.getInstrumentation().getUiAutomation().takeScreenshot();
    }
}
