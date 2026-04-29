package androidx.test.espresso.base;

import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.test.core.app.DeviceCapture;
import androidx.test.core.graphics.BitmapStorage;
import androidx.test.espresso.AmbiguousViewMatcherException;
import androidx.test.espresso.EspressoException;
import androidx.test.espresso.FailureHandler;
import androidx.test.espresso.NoMatchingViewException;
import androidx.test.espresso.PerformException;
import androidx.test.espresso.base.ViewHierarchyExceptionHandler;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.internal.inject.TargetContext;
import androidx.test.internal.platform.util.TestOutputEmitter;
import androidx.test.platform.p025io.PlatformTestStorage;
import androidx.test.platform.p025io.PlatformTestStorageRegistry;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import junit.framework.AssertionFailedError;
import org.hamcrest.Matcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class DefaultFailureHandler implements FailureHandler {
    private static final AtomicInteger failureCount = new AtomicInteger(0);
    private final List<FailureHandler> handlers;
    private final PlatformTestStorage testStorage;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class TypedFailureHandler<T> implements FailureHandler {
        private final List<Class<?>> acceptedTypes;

        public abstract void handleSafely(T t11, Matcher<View> matcher);

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.test.espresso.FailureHandler
        public void handle(Throwable th2, Matcher<View> matcher) {
            if (th2 != 0) {
                Iterator<Class<?>> it = this.acceptedTypes.iterator();
                while (it.hasNext()) {
                    if (it.next().isInstance(th2)) {
                        handleSafely(th2, matcher);
                        return;
                    }
                }
            }
        }

        public TypedFailureHandler(Class<?>... clsArr) {
            this.acceptedTypes = (List) Preconditions.checkNotNull(Arrays.asList(clsArr));
        }
    }

    public DefaultFailureHandler(@TargetContext Context context) {
        this(context, PlatformTestStorageRegistry.getInstance());
    }

    public DefaultFailureHandler(@TargetContext Context context, PlatformTestStorage platformTestStorage) {
        ArrayList arrayList = new ArrayList();
        this.handlers = arrayList;
        this.testStorage = platformTestStorage;
        AtomicInteger atomicInteger = failureCount;
        arrayList.add(new ViewHierarchyExceptionHandler(platformTestStorage, atomicInteger, NoMatchingViewException.class, getNoMatchingViewExceptionTruncater()));
        arrayList.add(new ViewHierarchyExceptionHandler(platformTestStorage, atomicInteger, AmbiguousViewMatcherException.class, getAmbiguousViewMatcherExceptionTruncater()));
        arrayList.add(new PerformExceptionHandler((Context) Preconditions.checkNotNull(context), PerformException.class));
        arrayList.add(new AssertionErrorHandler(AssertionFailedError.class, AssertionError.class));
        arrayList.add(new EspressoExceptionHandler(EspressoException.class));
        arrayList.add(new ThrowableHandler());
    }

    public static ViewHierarchyExceptionHandler.Truncater<AmbiguousViewMatcherException> getAmbiguousViewMatcherExceptionTruncater() {
        return new ViewHierarchyExceptionHandler.Truncater() { // from class: androidx.test.espresso.base.DefaultFailureHandler$$ExternalSyntheticLambda0
            @Override // androidx.test.espresso.base.ViewHierarchyExceptionHandler.Truncater
            public final Throwable truncateExceptionMessage(Object obj, int i11, String str) {
                return new AmbiguousViewMatcherException.Builder().from((AmbiguousViewMatcherException) obj).withMaxMsgLen(i11).withViewHierarchyFile(str).build();
            }
        };
    }

    public static ViewHierarchyExceptionHandler.Truncater<NoMatchingViewException> getNoMatchingViewExceptionTruncater() {
        return new ViewHierarchyExceptionHandler.Truncater() { // from class: androidx.test.espresso.base.DefaultFailureHandler$$ExternalSyntheticLambda1
            @Override // androidx.test.espresso.base.ViewHierarchyExceptionHandler.Truncater
            public final Throwable truncateExceptionMessage(Object obj, int i11, String str) {
                return new NoMatchingViewException.Builder().from((NoMatchingViewException) obj).withMaxMsgLen(i11).withViewHierarchyFile(str).build();
            }
        };
    }

    @Override // androidx.test.espresso.FailureHandler
    public void handle(Throwable th2, Matcher<View> matcher) {
        int iIncrementAndGet = failureCount.incrementAndGet();
        TestOutputEmitter.captureWindowHierarchy("explore-window-hierarchy-" + iIncrementAndGet + ".xml");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("view-op-error-");
        sb2.append(iIncrementAndGet);
        takeScreenshot(sb2.toString());
        Iterator<FailureHandler> it = this.handlers.iterator();
        while (it.hasNext()) {
            it.next().handle(th2, matcher);
        }
    }

    private void takeScreenshot(String str) {
        try {
            if (DeviceCapture.canTakeScreenshot()) {
                BitmapStorage.writeToTestStorage(DeviceCapture.takeScreenshotNoSync(), this.testStorage, str);
                return;
            }
            TestOutputEmitter.takeScreenshot(str + ".png");
        } catch (IOException e11) {
            e = e11;
            Log.w("DefaultFailureHandler", "Failed to take screenshot", e);
        } catch (Error e12) {
            e = e12;
            Log.w("DefaultFailureHandler", "Failed to take screenshot", e);
        } catch (RuntimeException e13) {
            e = e13;
            Log.w("DefaultFailureHandler", "Failed to take screenshot", e);
        }
    }
}
