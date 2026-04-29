package androidx.test.espresso.base;

import android.annotation.SuppressLint;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.test.espresso.IdlingPolicies;
import androidx.test.espresso.IdlingPolicy;
import androidx.test.espresso.InjectEventSecurityException;
import androidx.test.espresso.base.IdlingResourceRegistry;
import androidx.test.espresso.base.Interrogator;
import androidx.test.espresso.core.internal.deps.guava.base.Joiner;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.core.internal.deps.guava.base.Throwables;
import androidx.test.espresso.core.internal.deps.guava.collect.Iterables;
import androidx.test.espresso.core.internal.deps.guava.collect.Lists;
import androidx.test.espresso.core.internal.deps.guava.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import javax.inject.Provider;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class UiControllerImpl implements InterruptableUiController, Handler.Callback, IdlingUiController {
    private static final Callable<Void> NO_OP = new Callable<Void>() { // from class: androidx.test.espresso.base.UiControllerImpl.1
        @Override // java.util.concurrent.Callable
        public Void call() {
            return null;
        }
    };
    private static final String TAG = "UiControllerImpl";
    private IdleNotifier<Runnable> asyncIdle;
    private IdleNotifier<Runnable> compatIdle;
    private final Handler controllerHandler;
    private Provider<IdleNotifier<IdlingResourceRegistry.IdleNotificationCallback>> dynamicIdleProvider;
    private final EventInjector eventInjector;
    private final IdlingResourceRegistry idlingResourceRegistry;
    private MainThreadInterrogation interrogation;
    private final Looper mainLooper;
    private final ExecutorService keyEventExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Espresso Key Event #%d").build());
    private int generation = 0;
    private final BitSet conditionSet = IdleCondition.createConditionSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum IdleCondition {
        DELAY_HAS_PAST,
        ASYNC_TASKS_HAVE_IDLED,
        COMPAT_TASKS_HAVE_IDLED,
        KEY_INJECT_HAS_COMPLETED,
        MOTION_INJECTION_HAS_COMPLETED,
        DYNAMIC_TASKS_HAVE_IDLED;

        public static BitSet createConditionSet() {
            return new BitSet(values().length);
        }

        public static boolean handleMessage(Message message, BitSet bitSet, int i11) {
            IdleCondition[] idleConditionArrValues = values();
            int i12 = message.what;
            if (i12 >= 0 && i12 < idleConditionArrValues.length) {
                IdleCondition idleCondition = idleConditionArrValues[i12];
                if (message.arg1 != i11) {
                    Log.w(UiControllerImpl.TAG, "ignoring signal of: " + String.valueOf(idleCondition) + " from previous generation: " + message.arg1 + " current generation: " + i11);
                    return true;
                }
                idleCondition.signal(bitSet);
                return true;
            }
            return false;
        }

        public Message createSignal(Handler handler, int i11) {
            return Message.obtain(handler, ordinal(), i11, 0, null);
        }

        public boolean isSignaled(BitSet bitSet) {
            return bitSet.get(ordinal());
        }

        public void reset(BitSet bitSet) {
            bitSet.set(ordinal(), false);
        }

        public void signal(BitSet bitSet) {
            bitSet.set(ordinal());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum InterrogationStatus {
        TIMED_OUT,
        COMPLETED,
        INTERRUPTED
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MainThreadInterrogation implements Interrogator.InterrogationHandler<InterrogationStatus> {
        private final BitSet conditionSet;
        private final EnumSet<IdleCondition> conditions;
        private final long giveUpAtMs;
        private String lastMessage;
        private InterrogationStatus status = InterrogationStatus.COMPLETED;
        private int execCount = 0;

        @Override // androidx.test.espresso.base.Interrogator.QueueInterrogationHandler
        public InterrogationStatus get() {
            return this.status;
        }

        private boolean conditionsMet() {
            boolean z11 = true;
            if (InterrogationStatus.INTERRUPTED == this.status) {
                return true;
            }
            int i11 = this.execCount;
            boolean z12 = i11 > 0 && i11 % 100 == 0;
            Iterator<IdleCondition> it = this.conditions.iterator();
            while (it.hasNext()) {
                IdleCondition next = it.next();
                if (!next.isSignaled(this.conditionSet)) {
                    if (!z12) {
                        return false;
                    }
                    Log.w(UiControllerImpl.TAG, "Waiting for: " + next.name() + " for " + this.execCount + " iterations.");
                    z11 = false;
                }
            }
            return z11;
        }

        private boolean continueOrTimeout() {
            if (InterrogationStatus.INTERRUPTED == this.status) {
                return false;
            }
            if (SystemClock.uptimeMillis() < this.giveUpAtMs) {
                return true;
            }
            this.status = InterrogationStatus.TIMED_OUT;
            return false;
        }

        @Override // androidx.test.espresso.base.Interrogator.InterrogationHandler
        public boolean beforeTaskDispatch() {
            this.execCount++;
            return continueOrTimeout();
        }

        @Override // androidx.test.espresso.base.Interrogator.InterrogationHandler
        public String getMessage() {
            return this.lastMessage;
        }

        public void interruptInterrogation() {
            this.status = InterrogationStatus.INTERRUPTED;
        }

        public MainThreadInterrogation(EnumSet<IdleCondition> enumSet, BitSet bitSet, long j11) {
            this.conditions = enumSet;
            this.conditionSet = bitSet;
            this.giveUpAtMs = j11;
        }

        @Override // androidx.test.espresso.base.Interrogator.QueueInterrogationHandler
        public boolean barrierUp() {
            return continueOrTimeout();
        }

        @Override // androidx.test.espresso.base.Interrogator.QueueInterrogationHandler
        public boolean queueEmpty() {
            if (conditionsMet()) {
                return false;
            }
            return true;
        }

        @Override // androidx.test.espresso.base.Interrogator.InterrogationHandler
        public void setMessage(Message message) {
            try {
                this.lastMessage = message.toString();
            } catch (NullPointerException e11) {
                this.lastMessage = "NPE calling message toString(): " + String.valueOf(e11);
            }
        }

        @Override // androidx.test.espresso.base.Interrogator.QueueInterrogationHandler
        public boolean taskDueLong() {
            if (conditionsMet()) {
                return false;
            }
            return true;
        }

        @Override // androidx.test.espresso.base.Interrogator.QueueInterrogationHandler
        public boolean taskDueSoon() {
            return continueOrTimeout();
        }

        @Override // androidx.test.espresso.base.Interrogator.InterrogationHandler
        public void quitting() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class SignalingTask<T> extends FutureTask<T> {
        private final IdleCondition condition;
        private final int myGeneration;

        public SignalingTask(Callable<T> callable, IdleCondition idleCondition, int i11) {
            super(callable);
            this.condition = (IdleCondition) Preconditions.checkNotNull(idleCondition);
            this.myGeneration = i11;
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            UiControllerImpl.this.controllerHandler.sendMessage(this.condition.createSignal(UiControllerImpl.this.controllerHandler, this.myGeneration));
        }
    }

    @SuppressLint({"InlinedApi"})
    public static KeyCharacterMap getKeyCharacterMap() {
        return KeyCharacterMap.load(-1);
    }

    private void loopUntil(IdleCondition idleCondition, IdleNotifier<IdlingResourceRegistry.IdleNotificationCallback> idleNotifier) {
        loopUntil(EnumSet.of(idleCondition), idleNotifier);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.base.UiControllerImpl$7 */
    public static /* synthetic */ class C22107 {

        /* renamed from: $SwitchMap$androidx$test$espresso$base$UiControllerImpl$IdleCondition */
        static final /* synthetic */ int[] f1838x22726293;

        static {
            int[] iArr = new int[IdleCondition.values().length];
            f1838x22726293 = iArr;
            try {
                iArr[IdleCondition.ASYNC_TASKS_HAVE_IDLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1838x22726293[IdleCondition.COMPAT_TASKS_HAVE_IDLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1838x22726293[IdleCondition.DYNAMIC_TASKS_HAVE_IDLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private IdleNotifier<IdlingResourceRegistry.IdleNotificationCallback> loopUntil(EnumSet<IdleCondition> enumSet, IdleNotifier<IdlingResourceRegistry.IdleNotificationCallback> idleNotifier) {
        IdlingPolicy masterIdlingPolicy = IdlingPolicies.getMasterIdlingPolicy();
        IdlingPolicy dynamicIdlingResourceErrorPolicy = IdlingPolicies.getDynamicIdlingResourceErrorPolicy();
        try {
            MainThreadInterrogation mainThreadInterrogation = new MainThreadInterrogation(enumSet, this.conditionSet, SystemClock.uptimeMillis() + masterIdlingPolicy.getIdleTimeoutUnit().toMillis(masterIdlingPolicy.getIdleTimeout()));
            this.interrogation = mainThreadInterrogation;
            InterrogationStatus interrogationStatus = (InterrogationStatus) Interrogator.loopAndInterrogate(mainThreadInterrogation);
            if (InterrogationStatus.COMPLETED == interrogationStatus) {
                this.generation++;
                Iterator<IdleCondition> it = enumSet.iterator();
                while (it.hasNext()) {
                    it.next().reset(this.conditionSet);
                }
                this.interrogation = null;
                return idleNotifier;
            }
            if (InterrogationStatus.INTERRUPTED == interrogationStatus) {
                Log.w(TAG, "Espresso interrogation of the main thread is interrupted");
                throw new RuntimeException("Espresso interrogation of the main thread is interrupted");
            }
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            Iterator<IdleCondition> it2 = enumSet.iterator();
            while (it2.hasNext()) {
                IdleCondition next = it2.next();
                if (!next.isSignaled(this.conditionSet)) {
                    String strName = next.name();
                    int i11 = C22107.f1838x22726293[next.ordinal()];
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 == 3) {
                                if (dynamicIdlingResourceErrorPolicy.getDisableOnTimeout() || (!masterIdlingPolicy.getTimeoutIfDebuggerAttached() && Debug.isDebuggerConnected())) {
                                    idleNotifier.cancelCallback();
                                    NoopIdleNotificationCallbackIdleNotifierProvider noopIdleNotificationCallbackIdleNotifierProvider = new NoopIdleNotificationCallbackIdleNotifierProvider();
                                    this.dynamicIdleProvider = noopIdleNotificationCallbackIdleNotifierProvider;
                                    idleNotifier = noopIdleNotificationCallbackIdleNotifierProvider.get2();
                                }
                                strName = String.format(Locale.ROOT, "%s(busy resources=%s)", strName, Joiner.m2172on(",").join(this.idlingResourceRegistry.getBusyResources()));
                            }
                        } else if (masterIdlingPolicy.getDisableOnTimeout() || (!masterIdlingPolicy.getTimeoutIfDebuggerAttached() && Debug.isDebuggerConnected())) {
                            this.compatIdle.cancelCallback();
                            this.compatIdle = new NoopRunnableIdleNotifier();
                        }
                    } else if (masterIdlingPolicy.getDisableOnTimeout() || (!masterIdlingPolicy.getTimeoutIfDebuggerAttached() && Debug.isDebuggerConnected())) {
                        this.asyncIdle.cancelCallback();
                        this.asyncIdle = new NoopRunnableIdleNotifier();
                    }
                    arrayListNewArrayList.add(strName);
                }
            }
            if (arrayListNewArrayList.isEmpty()) {
                arrayListNewArrayList.add("MAIN_LOOPER_HAS_IDLED(last message: " + this.interrogation.getMessage() + ")");
            }
            masterIdlingPolicy.handleTimeout(arrayListNewArrayList, String.format(Locale.ROOT, "Looped for %s iterations over %s %s.", Integer.valueOf(this.interrogation.execCount), Long.valueOf(masterIdlingPolicy.getIdleTimeout()), masterIdlingPolicy.getIdleTimeoutUnit().name()));
            this.generation++;
            Iterator<IdleCondition> it3 = enumSet.iterator();
            while (it3.hasNext()) {
                it3.next().reset(this.conditionSet);
            }
            this.interrogation = null;
            return idleNotifier;
        } catch (Throwable th2) {
            this.generation++;
            Iterator<IdleCondition> it4 = enumSet.iterator();
            while (it4.hasNext()) {
                it4.next().reset(this.conditionSet);
            }
            this.interrogation = null;
            throw th2;
        }
    }

    @Override // androidx.test.espresso.base.IdlingUiController
    public IdlingResourceRegistry getIdlingResourceRegistry() {
        return this.idlingResourceRegistry;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (IdleCondition.handleMessage(message, this.conditionSet, this.generation)) {
            return true;
        }
        Log.i(TAG, "Unknown message type: " + String.valueOf(message));
        return false;
    }

    @Override // androidx.test.espresso.base.InterruptableUiController
    public void interruptEspressoTasks() {
        this.controllerHandler.post(new Runnable() { // from class: androidx.test.espresso.base.UiControllerImpl.6
            @Override // java.lang.Runnable
            public void run() {
                if (UiControllerImpl.this.interrogation != null) {
                    UiControllerImpl.this.interrogation.interruptInterrogation();
                    UiControllerImpl.this.controllerHandler.removeCallbacksAndMessages(Integer.valueOf(UiControllerImpl.this.generation));
                }
            }
        });
    }

    public UiControllerImpl(EventInjector eventInjector, @SdkAsyncTask IdleNotifier<Runnable> idleNotifier, @CompatAsyncTask IdleNotifier<Runnable> idleNotifier2, Provider<IdleNotifier<IdlingResourceRegistry.IdleNotificationCallback>> provider, Looper looper, IdlingResourceRegistry idlingResourceRegistry) {
        this.eventInjector = (EventInjector) Preconditions.checkNotNull(eventInjector);
        this.asyncIdle = (IdleNotifier) Preconditions.checkNotNull(idleNotifier);
        this.compatIdle = (IdleNotifier) Preconditions.checkNotNull(idleNotifier2);
        this.dynamicIdleProvider = (Provider) Preconditions.checkNotNull(provider);
        this.mainLooper = (Looper) Preconditions.checkNotNull(looper);
        this.idlingResourceRegistry = (IdlingResourceRegistry) Preconditions.checkNotNull(idlingResourceRegistry);
        this.controllerHandler = new Handler(looper, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.test.espresso.UiController
    public boolean injectKeyEvent(final KeyEvent keyEvent) throws InjectEventSecurityException {
        boolean z11;
        Preconditions.checkNotNull(keyEvent);
        if (Looper.myLooper() == this.mainLooper) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkState(z11, "Expecting to be on main thread!");
        loopMainThreadUntilIdle();
        Callable<Boolean> callable = new Callable<Boolean>() { // from class: androidx.test.espresso.base.UiControllerImpl.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Boolean call() throws Exception {
                return Boolean.valueOf(UiControllerImpl.this.eventInjector.injectKeyEvent(keyEvent));
            }
        };
        IdleCondition idleCondition = IdleCondition.KEY_INJECT_HAS_COMPLETED;
        SignalingTask signalingTask = new SignalingTask(callable, idleCondition, this.generation);
        this.keyEventExecutor.submit(signalingTask);
        loopUntil(idleCondition, this.dynamicIdleProvider.get2());
        try {
            Preconditions.checkState(signalingTask.isDone(), "Key injection was signaled - but it wasnt done.");
            return ((Boolean) signalingTask.get()).booleanValue();
        } catch (InterruptedException e11) {
            throw new RuntimeException("impossible.", e11);
        } catch (ExecutionException e12) {
            if (e12.getCause() instanceof InjectEventSecurityException) {
                throw ((InjectEventSecurityException) e12.getCause());
            }
            throw new RuntimeException(e12.getCause());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.test.espresso.UiController
    public boolean injectMotionEvent(final MotionEvent motionEvent) throws InjectEventSecurityException {
        boolean z11;
        Throwable cause;
        Preconditions.checkNotNull(motionEvent);
        if (Looper.myLooper() == this.mainLooper) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkState(z11, "Expecting to be on main thread!");
        Callable<Boolean> callable = new Callable<Boolean>() { // from class: androidx.test.espresso.base.UiControllerImpl.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Boolean call() throws Exception {
                return Boolean.valueOf(UiControllerImpl.this.eventInjector.injectMotionEvent(motionEvent));
            }
        };
        IdleCondition idleCondition = IdleCondition.MOTION_INJECTION_HAS_COMPLETED;
        SignalingTask signalingTask = new SignalingTask(callable, idleCondition, this.generation);
        this.keyEventExecutor.submit(signalingTask);
        loopUntil(idleCondition, this.dynamicIdleProvider.get2());
        try {
            try {
                Preconditions.checkState(signalingTask.isDone(), "Motion event injection was signaled - but it wasnt done.");
                return ((Boolean) signalingTask.get()).booleanValue();
            } catch (InterruptedException e11) {
                throw new RuntimeException(e11);
            } catch (ExecutionException e12) {
                e = e12;
                if (!(e.getCause() instanceof InjectEventSecurityException)) {
                    if (e.getCause() != null) {
                        cause = e.getCause();
                    } else {
                        cause = e;
                    }
                    Throwables.throwIfUnchecked(cause);
                    if (e.getCause() != null) {
                        e = e.getCause();
                    }
                    throw new RuntimeException(e);
                }
                throw ((InjectEventSecurityException) e.getCause());
            }
        } finally {
            loopMainThreadUntilIdle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.test.espresso.UiController
    public boolean injectMotionEventSequence(Iterable<MotionEvent> iterable) throws InjectEventSecurityException {
        Throwable cause;
        Preconditions.checkNotNull(iterable);
        boolean z11 = true;
        Preconditions.checkState(!Iterables.isEmpty(iterable), "Expecting non-empty events to inject");
        if (Looper.myLooper() != this.mainLooper) {
            z11 = false;
        }
        Preconditions.checkState(z11, "Expecting to be on main thread!");
        final Iterator<MotionEvent> it = iterable.iterator();
        final long jUptimeMillis = SystemClock.uptimeMillis() - ((MotionEvent) Iterables.getFirst(iterable, null)).getEventTime();
        Callable<Boolean> callable = new Callable<Boolean>() { // from class: androidx.test.espresso.base.UiControllerImpl.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Boolean call() throws Exception {
                boolean zInjectMotionEventAsync = true;
                while (it.hasNext()) {
                    MotionEvent motionEvent = (MotionEvent) it.next();
                    long eventTime = (motionEvent.getEventTime() + jUptimeMillis) - SystemClock.uptimeMillis();
                    if (eventTime > 10) {
                        SystemClock.sleep(eventTime);
                    }
                    zInjectMotionEventAsync &= it.hasNext() ? UiControllerImpl.this.eventInjector.injectMotionEventAsync(motionEvent) : UiControllerImpl.this.eventInjector.injectMotionEvent(motionEvent);
                }
                return Boolean.valueOf(zInjectMotionEventAsync);
            }
        };
        IdleCondition idleCondition = IdleCondition.MOTION_INJECTION_HAS_COMPLETED;
        SignalingTask signalingTask = new SignalingTask(callable, idleCondition, this.generation);
        this.keyEventExecutor.submit(signalingTask);
        loopUntil(idleCondition, this.dynamicIdleProvider.get2());
        try {
            try {
                Preconditions.checkState(signalingTask.isDone(), "MotionEvents injection was signaled - but it wasnt done.");
                return ((Boolean) signalingTask.get()).booleanValue();
            } catch (InterruptedException e11) {
                throw new RuntimeException(e11);
            } catch (ExecutionException e12) {
                e = e12;
                if (!(e.getCause() instanceof InjectEventSecurityException)) {
                    if (e.getCause() != null) {
                        cause = e.getCause();
                    } else {
                        cause = e;
                    }
                    Throwables.throwIfUnchecked(cause);
                    if (e.getCause() != null) {
                        e = e.getCause();
                    }
                    throw new RuntimeException(e);
                }
                throw ((InjectEventSecurityException) e.getCause());
            }
        } finally {
            loopMainThreadUntilIdle();
        }
    }

    @Override // androidx.test.espresso.UiController
    public boolean injectString(String str) throws InjectEventSecurityException {
        boolean z11;
        Preconditions.checkNotNull(str);
        if (Looper.myLooper() == this.mainLooper) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkState(z11, "Expecting to be on main thread!");
        if (str.isEmpty()) {
            Log.w(TAG, "Supplied string is empty resulting in no-op (nothing is typed).");
            return true;
        }
        KeyEvent[] events = getKeyCharacterMap().getEvents(str.toCharArray());
        if (events != null) {
            Log.d(TAG, String.format(Locale.ROOT, "Injecting string: \"%s\"", str));
            boolean zInjectKeyEvent = false;
            for (KeyEvent keyEvent : events) {
                Preconditions.checkNotNull(keyEvent, String.format(Locale.ROOT, "Failed to get event for character (%c) with key code (%s)", Integer.valueOf(keyEvent.getKeyCode()), Integer.valueOf(keyEvent.getUnicodeChar())));
                KeyEvent keyEventChangeTimeRepeat = keyEvent;
                zInjectKeyEvent = false;
                for (int i11 = 0; !zInjectKeyEvent && i11 < 4; i11++) {
                    keyEventChangeTimeRepeat = KeyEvent.changeTimeRepeat(keyEventChangeTimeRepeat, SystemClock.uptimeMillis(), 0);
                    zInjectKeyEvent = injectKeyEvent(keyEventChangeTimeRepeat);
                }
                if (!zInjectKeyEvent) {
                    Log.e(TAG, String.format(Locale.ROOT, "Failed to inject event for character (%c) with key code (%s)", Integer.valueOf(keyEventChangeTimeRepeat.getUnicodeChar()), Integer.valueOf(keyEventChangeTimeRepeat.getKeyCode())));
                    return zInjectKeyEvent;
                }
            }
            return zInjectKeyEvent;
        }
        throw new RuntimeException(String.format(Locale.ROOT, "Failed to get key events for string %s (i.e. current IME does not understand how to translate the string into key events). As a workaround, you can use replaceText action to set the text directly in the EditText field.", str));
    }

    @Override // androidx.test.espresso.UiController
    public void loopMainThreadForAtLeast(long j11) {
        boolean z11;
        boolean z12 = false;
        if (Looper.myLooper() == this.mainLooper) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkState(z11, "Expecting to be on main thread!");
        IdleCondition idleCondition = IdleCondition.DELAY_HAS_PAST;
        Preconditions.checkState(!idleCondition.isSignaled(this.conditionSet), "recursion detected!");
        if (j11 > 0) {
            z12 = true;
        }
        Preconditions.checkArgument(z12);
        this.controllerHandler.postAtTime(new SignalingTask(NO_OP, idleCondition, this.generation), Integer.valueOf(this.generation), SystemClock.uptimeMillis() + j11);
        loopUntil(idleCondition, this.dynamicIdleProvider.get2());
        loopMainThreadUntilIdle();
    }

    @Override // androidx.test.espresso.UiController
    public void loopMainThreadUntilIdle() {
        boolean z11;
        if (Looper.myLooper() == this.mainLooper) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkState(z11, "Expecting to be on main thread!");
        IdleNotifier<IdlingResourceRegistry.IdleNotificationCallback> idleNotifierLoopUntil = this.dynamicIdleProvider.get2();
        while (true) {
            EnumSet<IdleCondition> enumSetNoneOf = EnumSet.noneOf(IdleCondition.class);
            if (!this.asyncIdle.isIdleNow()) {
                IdleNotifier<Runnable> idleNotifier = this.asyncIdle;
                Callable<Void> callable = NO_OP;
                IdleCondition idleCondition = IdleCondition.ASYNC_TASKS_HAVE_IDLED;
                idleNotifier.registerNotificationCallback(new SignalingTask(callable, idleCondition, this.generation));
                enumSetNoneOf.add(idleCondition);
            }
            if (!this.compatIdle.isIdleNow()) {
                IdleNotifier<Runnable> idleNotifier2 = this.compatIdle;
                Callable<Void> callable2 = NO_OP;
                IdleCondition idleCondition2 = IdleCondition.COMPAT_TASKS_HAVE_IDLED;
                idleNotifier2.registerNotificationCallback(new SignalingTask(callable2, idleCondition2, this.generation));
                enumSetNoneOf.add(idleCondition2);
            }
            if (!idleNotifierLoopUntil.isIdleNow()) {
                final IdlingPolicy dynamicIdlingResourceWarningPolicy = IdlingPolicies.getDynamicIdlingResourceWarningPolicy();
                final IdlingPolicy dynamicIdlingResourceErrorPolicy = IdlingPolicies.getDynamicIdlingResourceErrorPolicy();
                Callable<Void> callable3 = NO_OP;
                IdleCondition idleCondition3 = IdleCondition.DYNAMIC_TASKS_HAVE_IDLED;
                final SignalingTask signalingTask = new SignalingTask(callable3, idleCondition3, this.generation);
                idleNotifierLoopUntil.registerNotificationCallback(new IdlingResourceRegistry.IdleNotificationCallback() { // from class: androidx.test.espresso.base.UiControllerImpl.5
                    @Override // androidx.test.espresso.base.IdlingResourceRegistry.IdleNotificationCallback
                    public void allResourcesIdle() {
                        UiControllerImpl.this.controllerHandler.post(signalingTask);
                    }

                    @Override // androidx.test.espresso.base.IdlingResourceRegistry.IdleNotificationCallback
                    public void resourcesHaveTimedOut(List<String> list) {
                        dynamicIdlingResourceErrorPolicy.handleTimeout(list, "IdlingResources have timed out!");
                        UiControllerImpl.this.controllerHandler.post(signalingTask);
                    }

                    @Override // androidx.test.espresso.base.IdlingResourceRegistry.IdleNotificationCallback
                    public void resourcesStillBusyWarning(List<String> list) {
                        dynamicIdlingResourceWarningPolicy.handleTimeout(list, "IdlingResources are still busy!");
                    }
                });
                enumSetNoneOf.add(idleCondition3);
            }
            try {
                idleNotifierLoopUntil = loopUntil(enumSetNoneOf, idleNotifierLoopUntil);
                this.asyncIdle.cancelCallback();
                this.compatIdle.cancelCallback();
                idleNotifierLoopUntil.cancelCallback();
                if (this.asyncIdle.isIdleNow() && this.compatIdle.isIdleNow() && idleNotifierLoopUntil.isIdleNow()) {
                    return;
                }
            } catch (Throwable th2) {
                this.asyncIdle.cancelCallback();
                this.compatIdle.cancelCallback();
                idleNotifierLoopUntil.cancelCallback();
                throw th2;
            }
        }
    }
}
