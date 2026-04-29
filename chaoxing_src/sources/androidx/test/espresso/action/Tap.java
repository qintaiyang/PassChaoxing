package androidx.test.espresso.action;

import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.test.espresso.UiController;
import androidx.test.espresso.action.MotionEvents;
import androidx.test.espresso.action.Tapper;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import com.rongkecloud.chat.SingleChat;
import java.lang.reflect.InvocationTargetException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class Tap implements Tapper {
    private static final int DOUBLE_TAP_MIN_TIMEOUT;
    public static final Tap SINGLE;
    public static final Tap LONG = new C21752("LONG", 1);
    public static final Tap DOUBLE = new C21763("DOUBLE", 2);
    private static final /* synthetic */ Tap[] $VALUES = $values();
    private static final String TAG = Tap.class.getSimpleName();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.Tap$1 */
    public enum C21741 extends Tap {
        @Override // androidx.test.espresso.action.Tapper
        public Tapper.Status sendTap(UiController uiController, float[] fArr, float[] fArr2) {
            return sendTap(uiController, fArr, fArr2, 0, 0);
        }

        private C21741(String str, int i11) {
            super(str, i11);
        }

        @Override // androidx.test.espresso.action.Tapper
        public Tapper.Status sendTap(UiController uiController, float[] fArr, float[] fArr2, int i11, int i12) {
            Tapper.Status statusSendSingleTap = Tap.sendSingleTap(uiController, fArr, fArr2, i11, i12);
            if (Tapper.Status.SUCCESS == statusSendSingleTap) {
                uiController.loopMainThreadForAtLeast((long) (ViewConfiguration.getTapTimeout() * 1.5f));
            }
            return statusSendSingleTap;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.Tap$2 */
    public enum C21752 extends Tap {
        @Override // androidx.test.espresso.action.Tapper
        public Tapper.Status sendTap(UiController uiController, float[] fArr, float[] fArr2) {
            return sendTap(uiController, fArr, fArr2, 0, 0);
        }

        private C21752(String str, int i11) {
            super(str, i11);
        }

        @Override // androidx.test.espresso.action.Tapper
        public Tapper.Status sendTap(UiController uiController, float[] fArr, float[] fArr2, int i11, int i12) {
            Preconditions.checkNotNull(uiController);
            Preconditions.checkNotNull(fArr);
            Preconditions.checkNotNull(fArr2);
            MotionEvent motionEvent = MotionEvents.sendDown(uiController, fArr, fArr2, i11, i12).down;
            try {
                uiController.loopMainThreadForAtLeast((long) (ViewConfiguration.getLongPressTimeout() * 1.5f));
                if (MotionEvents.sendUp(uiController, motionEvent)) {
                    motionEvent.recycle();
                    return Tapper.Status.SUCCESS;
                }
                MotionEvents.sendCancel(uiController, motionEvent);
                return Tapper.Status.FAILURE;
            } finally {
                motionEvent.recycle();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.action.Tap$3 */
    public enum C21763 extends Tap {
        @Override // androidx.test.espresso.action.Tapper
        public Tapper.Status sendTap(UiController uiController, float[] fArr, float[] fArr2) {
            return sendTap(uiController, fArr, fArr2, 0, 0);
        }

        private C21763(String str, int i11) {
            super(str, i11);
        }

        @Override // androidx.test.espresso.action.Tapper
        public Tapper.Status sendTap(UiController uiController, float[] fArr, float[] fArr2, int i11, int i12) {
            Preconditions.checkNotNull(uiController);
            Preconditions.checkNotNull(fArr);
            Preconditions.checkNotNull(fArr2);
            Tapper.Status statusSendSingleTap = Tap.sendSingleTap(uiController, fArr, fArr2, i11, i12);
            Tapper.Status status = Tapper.Status.FAILURE;
            if (statusSendSingleTap != status) {
                if (Tap.DOUBLE_TAP_MIN_TIMEOUT > 0) {
                    uiController.loopMainThreadForAtLeast(Tap.DOUBLE_TAP_MIN_TIMEOUT);
                }
                Tapper.Status statusSendSingleTap2 = Tap.sendSingleTap(uiController, fArr, fArr2, i11, i12);
                if (statusSendSingleTap2 != status) {
                    Tapper.Status status2 = Tapper.Status.WARNING;
                    return (statusSendSingleTap2 == status2 || statusSendSingleTap == status2) ? status2 : Tapper.Status.SUCCESS;
                }
            }
            return status;
        }
    }

    private static /* synthetic */ Tap[] $values() {
        return new Tap[]{SINGLE, LONG, DOUBLE};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int iIntValue = 0;
        SINGLE = new C21741(SingleChat.CHAT_TYPE, iIntValue);
        try {
            iIntValue = ((Integer) ViewConfiguration.class.getDeclaredMethod("getDoubleTapMinTime", null).invoke(null, null)).intValue();
        } catch (IllegalAccessException e11) {
            Log.w(TAG, "Unable to query double tap min time!", e11);
        } catch (NoSuchMethodException e12) {
            Log.w(TAG, "Expected to find getDoubleTapMinTime", e12);
        } catch (InvocationTargetException e13) {
            Log.w(TAG, "Unable to query double tap min time!", e13);
        }
        DOUBLE_TAP_MIN_TIMEOUT = iIntValue;
    }

    private Tap(String str, int i11) {
    }

    public static Tap valueOf(String str) {
        return (Tap) Enum.valueOf(Tap.class, str);
    }

    public static Tap[] values() {
        return (Tap[]) $VALUES.clone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Tapper.Status sendSingleTap(UiController uiController, float[] fArr, float[] fArr2, int i11, int i12) {
        Preconditions.checkNotNull(uiController);
        Preconditions.checkNotNull(fArr);
        Preconditions.checkNotNull(fArr2);
        MotionEvents.DownResultHolder downResultHolderSendDown = MotionEvents.sendDown(uiController, fArr, fArr2, i11, i12);
        try {
            if (!MotionEvents.sendUp(uiController, downResultHolderSendDown.down)) {
                Log.d(TAG, "Injection of up event as part of the click failed. Send cancel event.");
                MotionEvents.sendCancel(uiController, downResultHolderSendDown.down);
                return Tapper.Status.FAILURE;
            }
            downResultHolderSendDown.down.recycle();
            if (downResultHolderSendDown.longPress) {
                return Tapper.Status.WARNING;
            }
            return Tapper.Status.SUCCESS;
        } finally {
            downResultHolderSendDown.down.recycle();
        }
    }
}
