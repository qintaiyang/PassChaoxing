package androidx.test.espresso.base;

import android.os.Binder;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.util.Log;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.core.internal.deps.guava.base.Throwables;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class Interrogator {
    private static final int LOOKAHEAD_MILLIS = 15;
    private static final String TAG = "Interrogator";
    private static final ThreadLocal<Boolean> interrogating = new ThreadLocal<Boolean>() { // from class: androidx.test.espresso.base.Interrogator.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public Boolean initialValue() {
            return Boolean.FALSE;
        }
    };
    private static final Field messageQueueHeadField;
    private static final Method messageQueueNextMethod;
    private static final Method recycleUncheckedMethod;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface InterrogationHandler<R> extends QueueInterrogationHandler<R> {
        boolean beforeTaskDispatch();

        String getMessage();

        void quitting();

        void setMessage(Message message);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface QueueInterrogationHandler<R> {
        boolean barrierUp();

        R get();

        boolean queueEmpty();

        boolean taskDueLong();

        boolean taskDueSoon();
    }

    private static boolean interrogateQueueState(MessageQueue messageQueue, QueueInterrogationHandler<?> queueInterrogationHandler) {
        synchronized (messageQueue) {
            try {
                try {
                    Message message = (Message) messageQueueHeadField.get(messageQueue);
                    if (message == null) {
                        return queueInterrogationHandler.queueEmpty();
                    }
                    if (message.getTarget() == null) {
                        if (Log.isLoggable(TAG, 3)) {
                            Log.d(TAG, "barrier is up");
                        }
                        return queueInterrogationHandler.barrierUp();
                    }
                    long when = message.getWhen();
                    long jUptimeMillis = SystemClock.uptimeMillis() + 15;
                    if (Log.isLoggable(TAG, 3)) {
                        Log.d(TAG, "headWhen: " + when + " nowFuz: " + jUptimeMillis + " due long: " + (jUptimeMillis < when));
                    }
                    if (jUptimeMillis > when) {
                        return queueInterrogationHandler.taskDueSoon();
                    }
                    return queueInterrogationHandler.taskDueLong();
                } catch (IllegalAccessException e11) {
                    throw new RuntimeException(e11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    static {
        try {
            Method declaredMethod = null;
            Method declaredMethod2 = MessageQueue.class.getDeclaredMethod("next", null);
            messageQueueNextMethod = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Field declaredField = MessageQueue.class.getDeclaredField("mMessages");
            messageQueueHeadField = declaredField;
            declaredField.setAccessible(true);
            try {
                declaredMethod = Message.class.getDeclaredMethod("recycleUnchecked", null);
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            recycleUncheckedMethod = declaredMethod;
        } catch (IllegalArgumentException | NoSuchFieldException | NoSuchMethodException | SecurityException e11) {
            Log.e(TAG, "Could not initialize interrogator!", e11);
            throw new RuntimeException("Could not initialize interrogator!", e11);
        }
    }

    private static Message getNextMessage() {
        try {
            return (Message) messageQueueNextMethod.invoke(Looper.myQueue(), null);
        } catch (IllegalAccessException | IllegalArgumentException | SecurityException | InvocationTargetException e11) {
            Throwables.throwIfUnchecked(e11);
            throw new RuntimeException(e11);
        }
    }

    private static void recycle(Message message) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = recycleUncheckedMethod;
        if (method == null) {
            message.recycle();
            return;
        }
        try {
            method.invoke(message, null);
        } catch (IllegalAccessException | IllegalArgumentException | SecurityException e11) {
            Throwables.throwIfUnchecked(e11);
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            if (e12.getCause() == null) {
                throw new RuntimeException(e12);
            }
            Throwables.throwIfUnchecked(e12.getCause());
            throw new RuntimeException(e12.getCause());
        }
    }

    private static void checkSanity() {
        boolean z11;
        if (Looper.myLooper() != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkState(z11, "Calling non-looper thread!");
        Preconditions.checkState(Boolean.FALSE.equals(interrogating.get()), "Already interrogating!");
    }

    public static <R> R loopAndInterrogate(InterrogationHandler<R> interrogationHandler) {
        checkSanity();
        interrogating.set(Boolean.TRUE);
        MessageQueue messageQueueMyQueue = Looper.myQueue();
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            long jClearCallingIdentity2 = Binder.clearCallingIdentity();
            boolean zInterrogateQueueState = true;
            while (zInterrogateQueueState) {
                zInterrogateQueueState = interrogateQueueState(messageQueueMyQueue, interrogationHandler);
                if (zInterrogateQueueState) {
                    Message nextMessage = getNextMessage();
                    if (nextMessage == null) {
                        interrogationHandler.quitting();
                        return interrogationHandler.get();
                    }
                    boolean zBeforeTaskDispatch = interrogationHandler.beforeTaskDispatch();
                    interrogationHandler.setMessage(nextMessage);
                    nextMessage.getTarget().dispatchMessage(nextMessage);
                    long jClearCallingIdentity3 = Binder.clearCallingIdentity();
                    if (jClearCallingIdentity3 != jClearCallingIdentity2) {
                        Log.wtf(TAG, "Thread identity changed from 0x" + Long.toHexString(jClearCallingIdentity2) + " to 0x" + Long.toHexString(jClearCallingIdentity3) + " while dispatching to " + nextMessage.getTarget().getClass().getName() + " " + String.valueOf(nextMessage.getCallback()) + " what=" + nextMessage.what);
                    }
                    recycle(nextMessage);
                    zInterrogateQueueState = zBeforeTaskDispatch;
                }
            }
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            interrogating.set(Boolean.FALSE);
            return interrogationHandler.get();
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            interrogating.set(Boolean.FALSE);
        }
    }

    public static <R> R peekAtQueueState(MessageQueue messageQueue, QueueInterrogationHandler<R> queueInterrogationHandler) {
        Preconditions.checkNotNull(messageQueue);
        Preconditions.checkNotNull(queueInterrogationHandler);
        Preconditions.checkState(!interrogateQueueState(messageQueue, queueInterrogationHandler), "It is expected that %s would stop interrogation after a single peak at the queue.", queueInterrogationHandler);
        return queueInterrogationHandler.get();
    }
}
