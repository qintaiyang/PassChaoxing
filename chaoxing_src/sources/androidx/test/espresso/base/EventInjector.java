package androidx.test.espresso.base;

import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.test.espresso.InjectEventSecurityException;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class EventInjector {
    private static final String TAG = "EventInjector";
    private final EventInjectionStrategy injectionStrategy;

    public boolean injectMotionEvent(MotionEvent motionEvent) throws InjectEventSecurityException {
        return this.injectionStrategy.injectMotionEvent(motionEvent, true);
    }

    public boolean injectMotionEventAsync(MotionEvent motionEvent) throws InjectEventSecurityException {
        return this.injectionStrategy.injectMotionEvent(motionEvent, false);
    }

    public EventInjector(EventInjectionStrategy eventInjectionStrategy) {
        this.injectionStrategy = (EventInjectionStrategy) Preconditions.checkNotNull(eventInjectionStrategy);
    }

    public boolean injectKeyEvent(KeyEvent keyEvent) throws InjectEventSecurityException {
        long j11;
        long downTime = keyEvent.getDownTime();
        long eventTime = keyEvent.getEventTime();
        int action = keyEvent.getAction();
        int keyCode = keyEvent.getKeyCode();
        int repeatCount = keyEvent.getRepeatCount();
        int metaState = keyEvent.getMetaState();
        int deviceId = keyEvent.getDeviceId();
        int scanCode = keyEvent.getScanCode();
        int flags = keyEvent.getFlags();
        if (eventTime == 0) {
            eventTime = SystemClock.uptimeMillis();
        }
        long j12 = eventTime;
        if (downTime == 0) {
            j11 = j12;
        } else {
            j11 = downTime;
        }
        return this.injectionStrategy.injectKeyEvent(new KeyEvent(j11, j12, action, keyCode, repeatCount, metaState, deviceId, scanCode, flags | 8, keyEvent.getSource()));
    }
}
