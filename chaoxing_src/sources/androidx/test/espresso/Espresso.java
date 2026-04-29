package androidx.test.espresso;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.base.IdlingResourceRegistry;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.core.internal.deps.guava.util.concurrent.ListenableFutureTask;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.espresso.util.TracingUtil;
import androidx.test.espresso.util.TreeIterables;
import androidx.test.internal.util.Checks;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.platform.tracing.Tracer;
import androidx.test.platform.tracing.Tracing;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Espresso {
    private static final BaseLayerComponent BASE;
    private static final Matcher<View> OVERFLOW_BUTTON_MATCHER;
    private static final String TAG = "Espresso";
    private static final int TIMEOUT_SECONDS = 5;
    private static final IdlingResourceRegistry baseRegistry;
    private static final Tracing tracer;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TransitionBridgingViewAction implements ViewAction {
        @Override // androidx.test.espresso.ViewAction
        public void perform(UiController uiController, View view) {
            int i11 = 0;
            while (isTransitioningBetweenActionBars(view) && i11 < 100) {
                i11++;
                uiController.loopMainThreadForAtLeast(50L);
            }
        }

        private TransitionBridgingViewAction() {
        }

        @Override // androidx.test.espresso.ViewAction
        public String getDescription() {
            return "Handle transition between action bar and action bar context.";
        }

        private boolean isTransitioningBetweenActionBars(View view) {
            Iterator<View> it = TreeIterables.breadthFirstViewTraversal(view).iterator();
            int i11 = 0;
            while (it.hasNext()) {
                if (Espresso.OVERFLOW_BUTTON_MATCHER.matches(it.next())) {
                    i11++;
                }
            }
            if (i11 <= 1) {
                return false;
            }
            return true;
        }

        @Override // androidx.test.espresso.ViewAction
        public Matcher<View> getConstraints() {
            return ViewMatchers.isRoot();
        }
    }

    public static void onIdle() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        onIdle(new Callable<Void>() { // from class: androidx.test.espresso.Espresso.2
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                return null;
            }
        });
    }

    public static ViewInteraction onView(Matcher<View> matcher) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Tracer.Span spanBeginSpan = tracer.beginSpan(TracingUtil.getSpanName("Espresso", "onView", matcher));
        try {
            ViewInteraction viewInteraction = BASE.plus(new ViewInteractionModule(matcher)).viewInteraction();
            if (spanBeginSpan != null) {
                spanBeginSpan.close();
            }
            return viewInteraction;
        } catch (Throwable th2) {
            if (spanBeginSpan != null) {
                try {
                    spanBeginSpan.close();
                } catch (Throwable th3) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                }
            }
            throw th2;
        }
    }

    @Deprecated
    public static void registerLooperAsIdlingResource(Looper looper) {
        registerLooperAsIdlingResource(looper, false);
    }

    private static void waitUntilNextFrame(int i11) throws InterruptedException {
        for (int i12 = 0; i12 < i11; i12++) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            InstrumentationRegistry.getInstrumentation().runOnMainSync(new Runnable() { // from class: androidx.test.espresso.Espresso$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: androidx.test.espresso.Espresso$$ExternalSyntheticLambda2
                        @Override // android.view.Choreographer.FrameCallback
                        public final void doFrame(long j11) {
                            countDownLatch.countDown();
                        }
                    });
                }
            });
            BASE.controlledLooper().drainMainThreadUntilIdle();
            try {
                countDownLatch.await(5L, TimeUnit.SECONDS);
            } catch (InterruptedException unused) {
                Log.w(TAG, "Waited for the next frame to start but never happened.");
                return;
            }
        }
    }

    public static void closeSoftKeyboard() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Tracer.Span spanBeginSpan = tracer.beginSpan("Espresso.closeSoftKeyboard");
        try {
            onView(ViewMatchers.isRoot()).perform(ViewActions.closeSoftKeyboard());
            if (spanBeginSpan != null) {
                spanBeginSpan.close();
            }
        } catch (Throwable th2) {
            if (spanBeginSpan != null) {
                try {
                    spanBeginSpan.close();
                } catch (Throwable th3) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                }
            }
            throw th2;
        }
    }

    @Deprecated
    public static List<IdlingResource> getIdlingResources() {
        return baseRegistry.getResources();
    }

    public static DataInteraction onData(Matcher<? extends Object> matcher) {
        return new DataInteraction(matcher);
    }

    public static <T> T onIdle(Callable<T> callable) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Tracer.Span spanBeginSpan = tracer.beginSpan("Espresso.onIdle");
        try {
            Checks.checkNotMainThread();
            BaseLayerComponent baseLayerComponent = BASE;
            Executor executorMainThreadExecutor = baseLayerComponent.mainThreadExecutor();
            ListenableFutureTask listenableFutureTaskCreate = ListenableFutureTask.create(new Runnable() { // from class: androidx.test.espresso.Espresso.1
                @Override // java.lang.Runnable
                public void run() {
                    Espresso.BASE.uiController().loopMainThreadUntilIdle();
                }
            }, null);
            FutureTask futureTask = new FutureTask(callable);
            listenableFutureTaskCreate.addListener(futureTask, executorMainThreadExecutor);
            executorMainThreadExecutor.execute(listenableFutureTaskCreate);
            baseLayerComponent.controlledLooper().drainMainThreadUntilIdle();
            try {
                listenableFutureTaskCreate.get();
                T t11 = (T) futureTask.get();
                if (spanBeginSpan != null) {
                    spanBeginSpan.close();
                }
                return t11;
            } catch (InterruptedException e11) {
                throw new RuntimeException(e11);
            } catch (ExecutionException e12) {
                if (e12.getCause() instanceof AppNotIdleException) {
                    throw ((AppNotIdleException) e12.getCause());
                }
                throw new RuntimeException(e12);
            }
        } catch (Throwable th2) {
            if (spanBeginSpan != null) {
                try {
                    spanBeginSpan.close();
                } catch (Throwable th3) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                }
            }
            throw th2;
        }
    }

    public static void openActionBarOverflowOrOptionsMenu(Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Tracer.Span spanBeginSpan = tracer.beginSpan("Espresso.openActionBarOverflowOrOptionsMenu");
        try {
            waitUntilNextFrame(2);
            if (context.getApplicationInfo().targetSdkVersion < 11) {
                onView(ViewMatchers.isRoot()).perform(ViewActions.pressMenuKey());
            } else if (hasVirtualOverflowButton(context)) {
                onView(ViewMatchers.isRoot()).perform(new TransitionBridgingViewAction());
                onView(OVERFLOW_BUTTON_MATCHER).perform(ViewActions.click());
            } else {
                onView(ViewMatchers.isRoot()).perform(ViewActions.pressMenuKey());
            }
            waitUntilNextFrame(2);
            if (spanBeginSpan != null) {
                spanBeginSpan.close();
            }
        } catch (Throwable th2) {
            if (spanBeginSpan != null) {
                try {
                    spanBeginSpan.close();
                } catch (Throwable th3) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                }
            }
            throw th2;
        }
    }

    public static void openContextualActionModeOverflowMenu() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Tracer.Span spanBeginSpan = tracer.beginSpan("Espresso.openContextualActionModeOverflowMenu");
        try {
            onView(ViewMatchers.isRoot()).perform(new TransitionBridgingViewAction());
            onView(OVERFLOW_BUTTON_MATCHER).perform(ViewActions.click(ViewActions.pressBack()));
            if (spanBeginSpan != null) {
                spanBeginSpan.close();
            }
        } catch (Throwable th2) {
            if (spanBeginSpan != null) {
                try {
                    spanBeginSpan.close();
                } catch (Throwable th3) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                }
            }
            throw th2;
        }
    }

    public static void pressBack() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Tracer.Span spanBeginSpan = tracer.beginSpan("Espresso.pressBack");
        try {
            onView(ViewMatchers.isRoot()).perform(ViewActions.pressBack());
            if (spanBeginSpan != null) {
                spanBeginSpan.close();
            }
        } catch (Throwable th2) {
            if (spanBeginSpan != null) {
                try {
                    spanBeginSpan.close();
                } catch (Throwable th3) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                }
            }
            throw th2;
        }
    }

    public static void pressBackUnconditionally() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Tracer.Span spanBeginSpan = tracer.beginSpan("Espresso.pressBackUnconditionally");
        try {
            onView(ViewMatchers.isRoot()).perform(ViewActions.pressBackUnconditionally());
            if (spanBeginSpan != null) {
                spanBeginSpan.close();
            }
        } catch (Throwable th2) {
            if (spanBeginSpan != null) {
                try {
                    spanBeginSpan.close();
                } catch (Throwable th3) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                }
            }
            throw th2;
        }
    }

    @Deprecated
    public static void registerLooperAsIdlingResource(Looper looper, boolean z11) {
        IdlingRegistry.getInstance().registerLooperAsIdlingResource(looper);
        baseRegistry.sync(IdlingRegistry.getInstance().getResources(), IdlingRegistry.getInstance().getLoopers());
    }

    public static void setFailureHandler(FailureHandler failureHandler) {
        BASE.failureHolder().update((FailureHandler) Preconditions.checkNotNull(failureHandler));
    }

    static {
        BaseLayerComponent baseLayerComponentBaseLayer = GraphHolder.baseLayer();
        BASE = baseLayerComponentBaseLayer;
        baseRegistry = baseLayerComponentBaseLayer.idlingResourceRegistry();
        tracer = baseLayerComponentBaseLayer.tracer();
        OVERFLOW_BUTTON_MATCHER = Matchers.anyOf(Matchers.allOf(ViewMatchers.isDisplayed(), ViewMatchers.withContentDescription("More options")), Matchers.allOf(ViewMatchers.isDisplayed(), ViewMatchers.withClassName(Matchers.endsWith("OverflowMenuButton"))));
    }

    private Espresso() {
    }

    private static boolean hasVirtualOverflowButton(Context context) {
        return !ViewConfiguration.get(context).hasPermanentMenuKey();
    }

    @Deprecated
    public static boolean registerIdlingResources(IdlingResource... idlingResourceArr) {
        if (IdlingRegistry.getInstance().register(idlingResourceArr)) {
            baseRegistry.sync(IdlingRegistry.getInstance().getResources(), IdlingRegistry.getInstance().getLoopers());
            return true;
        }
        if (idlingResourceArr.length == 0) {
            return true;
        }
        return false;
    }

    @Deprecated
    public static boolean unregisterIdlingResources(IdlingResource... idlingResourceArr) {
        if (IdlingRegistry.getInstance().unregister(idlingResourceArr)) {
            baseRegistry.sync(IdlingRegistry.getInstance().getResources(), IdlingRegistry.getInstance().getLoopers());
            return true;
        }
        if (idlingResourceArr.length == 0) {
            return true;
        }
        return false;
    }
}
