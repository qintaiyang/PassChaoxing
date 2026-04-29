package androidx.test.espresso.base;

import android.util.Log;
import android.view.View;
import androidx.test.espresso.RootViewException;
import androidx.test.espresso.base.DefaultFailureHandler;
import androidx.test.espresso.core.internal.deps.guava.base.Throwables;
import androidx.test.espresso.util.HumanReadables;
import androidx.test.internal.util.Checks;
import androidx.test.platform.p025io.PlatformTestStorage;
import androidx.test.services.storage.TestStorageException;
import com.chaoxing.router.reader.bean.BookFormat;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.Throwable;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicInteger;
import org.hamcrest.Matcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class ViewHierarchyExceptionHandler<T extends Throwable & RootViewException> extends DefaultFailureHandler.TypedFailureHandler<T> {
    private static final int MAX_MSG_SIZE = 63488;
    private static final String TAG = "ViewHierarchyExceptionHandler";
    private static final String VIEW_HIERARCHY_CHAR_LIMIT = "view_hierarchy_char_limit";
    private final AtomicInteger failureCount;
    private final PlatformTestStorage testStorage;
    private final Truncater<T> truncater;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Truncater<T> {
        Throwable truncateExceptionMessage(T t11, int i11, String str);
    }

    public ViewHierarchyExceptionHandler(PlatformTestStorage platformTestStorage, AtomicInteger atomicInteger, Class<T> cls, Truncater<T> truncater) {
        super(cls);
        this.testStorage = (PlatformTestStorage) Checks.checkNotNull(platformTestStorage);
        this.failureCount = atomicInteger;
        this.truncater = truncater;
    }

    @Override // androidx.test.espresso.base.DefaultFailureHandler.TypedFailureHandler
    public /* bridge */ /* synthetic */ void handleSafely(Object obj, Matcher matcher) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        handleSafely((ViewHierarchyExceptionHandler<T>) obj, (Matcher<View>) matcher);
    }

    private void addOutputFile(String str, String str2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        OutputStream outputStreamOpenOutputFile = this.testStorage.openOutputFile(str);
        try {
            outputStreamOpenOutputFile.write(str2.getBytes());
            outputStreamOpenOutputFile.close();
        } catch (Throwable th2) {
            if (outputStreamOpenOutputFile != null) {
                try {
                    outputStreamOpenOutputFile.close();
                } catch (Throwable th3) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                }
            }
            throw th2;
        }
    }

    private String dumpFullViewHierarchyToFile(T t11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String viewHierarchyErrorMessage = HumanReadables.getViewHierarchyErrorMessage(t11.getRootView(), null, "", null);
        String str = "view-hierarchy-" + String.valueOf(this.failureCount) + BookFormat.FORMAT_TXT;
        try {
            addOutputFile(str, viewHierarchyErrorMessage);
            Log.w(TAG, "The complete view hierarchy is available in artifact file '" + str + "'.");
            return str;
        } catch (IOException e11) {
            Log.w(TAG, "Failed to save the view hierarchy to file " + str, e11);
            return null;
        }
    }

    private int getMsgLen() {
        String inputArg;
        try {
            return (!this.testStorage.getInputArgs().containsKey(VIEW_HIERARCHY_CHAR_LIMIT) || (inputArg = this.testStorage.getInputArg(VIEW_HIERARCHY_CHAR_LIMIT)) == null) ? MAX_MSG_SIZE : Integer.parseInt(inputArg);
        } catch (TestStorageException | NumberFormatException e11) {
            Log.e(TAG, "Failed to parse input argument view_hierarchy_char_limit", e11);
            return MAX_MSG_SIZE;
        }
    }

    public void handleSafely(T t11, Matcher<View> matcher) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String strDumpFullViewHierarchyToFile = dumpFullViewHierarchyToFile(t11);
        t11.setStackTrace(Thread.currentThread().getStackTrace());
        Throwable thTruncateExceptionMessage = this.truncater.truncateExceptionMessage(t11, getMsgLen(), strDumpFullViewHierarchyToFile);
        Throwables.throwIfUnchecked(thTruncateExceptionMessage);
        throw new RuntimeException(thTruncateExceptionMessage);
    }
}
