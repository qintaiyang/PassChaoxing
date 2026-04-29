package androidx.test.platform.p009ui;

import android.view.KeyEvent;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface UiController {
    boolean injectKeyEvent(KeyEvent event) throws InjectEventSecurityException;

    boolean injectMotionEvent(MotionEvent event) throws InjectEventSecurityException;

    boolean injectString(String str) throws InjectEventSecurityException;

    void loopMainThreadForAtLeast(long millisDelay);

    void loopMainThreadUntilIdle();
}
