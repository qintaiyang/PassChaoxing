package androidx.test.espresso.base;

import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.test.espresso.InjectEventSecurityException;
import androidx.test.espresso.UiController;
import androidx.test.internal.platform.ServiceLoaderWrapper;
import androidx.test.platform.p026ui.UiController;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class UiControllerModule {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class EspressoUiControllerAdapter implements InterruptableUiController {
        private final UiController platformUiController;

        private EspressoUiControllerAdapter(UiController uiController) {
            this.platformUiController = uiController;
        }

        @Override // androidx.test.espresso.UiController
        public boolean injectKeyEvent(KeyEvent keyEvent) throws InjectEventSecurityException {
            try {
                return this.platformUiController.injectKeyEvent(keyEvent);
            } catch (androidx.test.platform.p026ui.InjectEventSecurityException e11) {
                throw new InjectEventSecurityException(e11);
            }
        }

        @Override // androidx.test.espresso.UiController
        public boolean injectMotionEvent(MotionEvent motionEvent) throws InjectEventSecurityException {
            try {
                return this.platformUiController.injectMotionEvent(motionEvent);
            } catch (androidx.test.platform.p026ui.InjectEventSecurityException e11) {
                throw new InjectEventSecurityException(e11);
            }
        }

        @Override // androidx.test.espresso.UiController
        public boolean injectString(String str) throws InjectEventSecurityException {
            try {
                return this.platformUiController.injectString(str);
            } catch (androidx.test.platform.p026ui.InjectEventSecurityException e11) {
                throw new InjectEventSecurityException(e11);
            }
        }

        @Override // androidx.test.espresso.UiController
        public void loopMainThreadForAtLeast(long j11) {
            this.platformUiController.loopMainThreadForAtLeast(j11);
        }

        @Override // androidx.test.espresso.UiController
        public void loopMainThreadUntilIdle() {
            this.platformUiController.loopMainThreadUntilIdle();
        }

        @Override // androidx.test.espresso.UiController
        public /* synthetic */ boolean injectMotionEventSequence(Iterable iterable) {
            return UiController.CC.$default$injectMotionEventSequence(this, iterable);
        }

        @Override // androidx.test.espresso.base.InterruptableUiController
        public void interruptEspressoTasks() {
        }
    }

    public androidx.test.espresso.UiController provideUiController(UiControllerImpl uiControllerImpl) {
        androidx.test.platform.p026ui.UiController uiController = (androidx.test.platform.p026ui.UiController) ServiceLoaderWrapper.loadSingleServiceOrNull(androidx.test.platform.p026ui.UiController.class);
        return uiController == null ? uiControllerImpl : new EspressoUiControllerAdapter(uiController);
    }
}
