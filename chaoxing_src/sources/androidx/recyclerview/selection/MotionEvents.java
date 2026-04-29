package androidx.recyclerview.selection;

import android.graphics.Point;
import android.view.MotionEvent;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class MotionEvents {
    public static MotionEvent createCancelEvent() {
        return MotionEvent.obtain(0L, 1L, 3, 0.0f, 0.0f, 0);
    }

    private static boolean hasBit(int i11, int i12) {
        return (i11 & i12) != 0;
    }

    private static boolean isButtonPressed(MotionEvent motionEvent, int i11) {
        return i11 != 0 && (motionEvent.getButtonState() & i11) == i11;
    }

    public static boolean isFingerEvent(@NonNull MotionEvent motionEvent) {
        return motionEvent.getToolType(0) == 1;
    }

    public static boolean isMouseEvent(@NonNull MotionEvent motionEvent) {
        return motionEvent.getToolType(0) == 3;
    }

    public static boolean isPrimaryMouseButtonPressed(@NonNull MotionEvent motionEvent) {
        return isButtonPressed(motionEvent, 1);
    }

    public static boolean isSecondaryMouseButtonPressed(@NonNull MotionEvent motionEvent) {
        return isButtonPressed(motionEvent, 2);
    }

    public static boolean isTertiaryMouseButtonPressed(@NonNull MotionEvent motionEvent) {
        return isButtonPressed(motionEvent, 4);
    }

    public static Point getOrigin(@NonNull MotionEvent motionEvent) {
        return new Point((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    private MotionEvents() {
    }

    public static boolean isActionCancel(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 3) {
            return true;
        }
        return false;
    }

    public static boolean isActionDown(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            return true;
        }
        return false;
    }

    public static boolean isActionMove(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 2) {
            return true;
        }
        return false;
    }

    public static boolean isActionPointerDown(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 5) {
            return true;
        }
        return false;
    }

    public static boolean isActionPointerUp(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 6) {
            return true;
        }
        return false;
    }

    public static boolean isActionUp(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 1) {
            return true;
        }
        return false;
    }

    public static boolean isAltKeyPressed(@NonNull MotionEvent motionEvent) {
        return hasBit(motionEvent.getMetaState(), 2);
    }

    public static boolean isCtrlKeyPressed(@NonNull MotionEvent motionEvent) {
        return hasBit(motionEvent.getMetaState(), 4096);
    }

    public static boolean isPointerDragEvent(MotionEvent motionEvent) {
        if (isPrimaryMouseButtonPressed(motionEvent) && isActionMove(motionEvent)) {
            return true;
        }
        return false;
    }

    public static boolean isShiftKeyPressed(@NonNull MotionEvent motionEvent) {
        return hasBit(motionEvent.getMetaState(), 1);
    }

    public static boolean isTouchpadScroll(@NonNull MotionEvent motionEvent) {
        if (isMouseEvent(motionEvent) && isActionMove(motionEvent) && motionEvent.getButtonState() == 0) {
            return true;
        }
        return false;
    }
}
