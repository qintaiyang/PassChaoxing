package androidx.test.espresso.action;

import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.test.espresso.InjectEventSecurityException;
import androidx.test.espresso.PerformException;
import androidx.test.espresso.UiController;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class MotionEvents {
    static final int MAX_CLICK_ATTEMPTS = 3;
    private static final String TAG = "MotionEvents";

    private static MotionEvent obtain(long j11, long j12, int i11, float[] fArr, float f11, float f12, int i12, int i13) {
        return obtain(j11, j12, i11, fArr, f11, f12, i12, mapInputDeviceToToolType(i12), i13);
    }

    public static MotionEvent obtainDownEvent(float[] fArr, float[] fArr2) {
        return obtainDownEvent(fArr, fArr2, 0, 1);
    }

    @Deprecated
    public static MotionEvent obtainMovement(long j11, long j12, float[] fArr) {
        float f11 = fArr[1];
        return MotionEvent.obtain(j11, j12, 2, f11, f11, 0);
    }

    public static MotionEvent obtainUpEvent(MotionEvent motionEvent, long j11, float[] fArr) {
        Preconditions.checkNotNull(motionEvent);
        Preconditions.checkNotNull(fArr);
        return obtain(motionEvent, j11, 1, fArr);
    }

    public static DownResultHolder sendDown(UiController uiController, float[] fArr, float[] fArr2) {
        return sendDown(uiController, fArr, fArr2, 0, 1);
    }

    public static boolean sendUp(UiController uiController, MotionEvent motionEvent) {
        return sendUp(uiController, motionEvent, new float[]{motionEvent.getX(), motionEvent.getY()});
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DownResultHolder {
        public final MotionEvent down;
        public final boolean longPress;

        public DownResultHolder(MotionEvent motionEvent, boolean z11) {
            this.down = motionEvent;
            this.longPress = z11;
        }
    }

    private static MotionEvent.PointerProperties[] getPointerProperties(int i11) {
        MotionEvent.PointerProperties[] pointerPropertiesArr = {new MotionEvent.PointerProperties()};
        pointerPropertiesArr[0].clear();
        MotionEvent.PointerProperties pointerProperties = pointerPropertiesArr[0];
        pointerProperties.id = 0;
        pointerProperties.toolType = i11;
        return pointerPropertiesArr;
    }

    private static int mapInputDeviceToToolType(int i11) {
        if (i11 == 4098) {
            return 1;
        }
        if (i11 != 8194) {
            return i11 != 16386 ? 0 : 2;
        }
        return 3;
    }

    public static MotionEvent obtainDownEvent(float[] fArr, float[] fArr2, int i11, int i12) {
        Preconditions.checkNotNull(fArr);
        Preconditions.checkNotNull(fArr2);
        long jUptimeMillis = SystemClock.uptimeMillis();
        return obtain(jUptimeMillis, jUptimeMillis, 0, fArr, fArr2[0], fArr2[1], i11, i12);
    }

    @Deprecated
    public static MotionEvent obtainMovement(long j11, float[] fArr) {
        return MotionEvent.obtain(j11, SystemClock.uptimeMillis(), 2, fArr[0], fArr[1], 0);
    }

    public static DownResultHolder sendDown(UiController uiController, float[] fArr, float[] fArr2, int i11, int i12) {
        Preconditions.checkNotNull(uiController);
        Preconditions.checkNotNull(fArr);
        Preconditions.checkNotNull(fArr2);
        int i13 = 0;
        while (true) {
            boolean z11 = true;
            if (i13 >= 3) {
                throw new PerformException.Builder().withActionDescription(String.format(Locale.ROOT, "click (after %s attempts)", 3)).withViewDescription("unknown").build();
            }
            try {
                MotionEvent motionEventObtainDownEvent = obtainDownEvent(fArr, fArr2, i11, i12);
                long downTime = motionEventObtainDownEvent.getDownTime();
                long tapTimeout = (ViewConfiguration.getTapTimeout() / 2) + downTime;
                boolean zInjectMotionEvent = uiController.injectMotionEvent(motionEventObtainDownEvent);
                while (true) {
                    long jUptimeMillis = tapTimeout - SystemClock.uptimeMillis();
                    if (jUptimeMillis <= 10) {
                        break;
                    }
                    uiController.loopMainThreadForAtLeast(jUptimeMillis / 4);
                }
                if (SystemClock.uptimeMillis() > downTime + ViewConfiguration.getLongPressTimeout()) {
                    Log.w(TAG, "Overslept and turned a tap into a long press");
                } else {
                    z11 = false;
                }
                if (zInjectMotionEvent) {
                    return new DownResultHolder(motionEventObtainDownEvent, z11);
                }
                motionEventObtainDownEvent.recycle();
                i13++;
            } catch (InjectEventSecurityException e11) {
                throw new PerformException.Builder().withActionDescription("Send down motion event").withViewDescription("unknown").withCause(e11).build();
            }
        }
    }

    public static boolean sendUp(UiController uiController, MotionEvent motionEvent, float[] fArr) {
        Preconditions.checkNotNull(uiController);
        Preconditions.checkNotNull(motionEvent);
        Preconditions.checkNotNull(fArr);
        MotionEvent motionEventObtainUpEvent = null;
        try {
            try {
                motionEventObtainUpEvent = obtainUpEvent(motionEvent, fArr);
                if (!uiController.injectMotionEvent(motionEventObtainUpEvent)) {
                    Log.e(TAG, String.format(Locale.ROOT, "Injection of up event failed (corresponding down event: %s)", motionEvent));
                    return false;
                }
                if (motionEventObtainUpEvent != null) {
                    motionEventObtainUpEvent.recycle();
                }
                return true;
            } catch (InjectEventSecurityException e11) {
                throw new PerformException.Builder().withActionDescription(String.format(Locale.ROOT, "inject up event (corresponding down event: %s)", motionEvent)).withViewDescription("unknown").withCause(e11).build();
            }
        } finally {
            if (motionEventObtainUpEvent != null) {
                motionEventObtainUpEvent.recycle();
            }
        }
    }

    private MotionEvents() {
    }

    private static MotionEvent obtain(long j11, long j12, int i11, float[] fArr, float f11, float f12, int i12, int i13, int i14) {
        MotionEvent.PointerCoords[] pointerCoordsArr = {new MotionEvent.PointerCoords()};
        MotionEvent.PointerProperties[] pointerProperties = getPointerProperties(i13);
        pointerCoordsArr[0].clear();
        MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[0];
        pointerCoords.x = fArr[0];
        pointerCoords.y = fArr[1];
        pointerCoords.pressure = 0.0f;
        pointerCoords.size = 1.0f;
        return MotionEvent.obtain(j11, j12, i11, 1, pointerProperties, pointerCoordsArr, 0, i14, f11, f12, 0, 0, i12, 0);
    }

    public static void sendCancel(UiController uiController, MotionEvent motionEvent) {
        Preconditions.checkNotNull(uiController);
        Preconditions.checkNotNull(motionEvent);
        MotionEvent motionEventObtain = null;
        try {
            try {
                motionEventObtain = obtain(motionEvent, SystemClock.uptimeMillis(), 3, new float[]{motionEvent.getX(), motionEvent.getY()});
                if (!uiController.injectMotionEvent(motionEventObtain)) {
                    Log.e(TAG, String.format(Locale.ROOT, "Injection of cancel event failed (corresponding down event: %s)", motionEvent));
                } else if (motionEventObtain != null) {
                    motionEventObtain.recycle();
                }
            } catch (InjectEventSecurityException e11) {
                throw new PerformException.Builder().withActionDescription(String.format(Locale.ROOT, "inject cancel event (corresponding down event: %s)", motionEvent)).withViewDescription("unknown").withCause(e11).build();
            }
        } finally {
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
        }
    }

    public static boolean sendMovement(UiController uiController, MotionEvent motionEvent, float[] fArr) {
        Preconditions.checkNotNull(uiController);
        Preconditions.checkNotNull(motionEvent);
        Preconditions.checkNotNull(fArr);
        MotionEvent motionEventObtainMovement = null;
        try {
            try {
                motionEventObtainMovement = obtainMovement(motionEvent, fArr);
                if (!uiController.injectMotionEvent(motionEventObtainMovement)) {
                    Log.e(TAG, String.format(Locale.ROOT, "Injection of motion event failed (corresponding down event: %s)", motionEvent));
                    return false;
                }
                if (motionEventObtainMovement != null) {
                    motionEventObtainMovement.recycle();
                }
                return true;
            } catch (InjectEventSecurityException e11) {
                throw new PerformException.Builder().withActionDescription(String.format(Locale.ROOT, "inject motion event (corresponding down event: %s)", motionEvent)).withViewDescription("unknown").withCause(e11).build();
            }
        } finally {
            if (motionEventObtainMovement != null) {
                motionEventObtainMovement.recycle();
            }
        }
    }

    public static MotionEvent obtainMovement(MotionEvent motionEvent, long j11, float[] fArr) {
        Preconditions.checkNotNull(motionEvent);
        Preconditions.checkNotNull(fArr);
        return obtain(motionEvent, j11, 2, fArr);
    }

    public static MotionEvent obtainUpEvent(MotionEvent motionEvent, float[] fArr) {
        return obtainUpEvent(motionEvent, SystemClock.uptimeMillis(), fArr);
    }

    public static MotionEvent obtainMovement(MotionEvent motionEvent, float[] fArr) {
        return obtainMovement(motionEvent, SystemClock.uptimeMillis(), fArr);
    }

    private static MotionEvent obtain(MotionEvent motionEvent, long j11, int i11, float[] fArr) {
        return obtain(motionEvent.getDownTime(), j11, i11, fArr, motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getSource(), motionEvent.getToolType(0), motionEvent.getButtonState());
    }
}
