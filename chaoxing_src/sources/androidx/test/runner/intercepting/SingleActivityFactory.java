package androidx.test.runner.intercepting;

import android.app.Activity;
import android.content.Intent;
import androidx.test.internal.util.Checks;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class SingleActivityFactory<T extends Activity> implements InterceptingActivityFactory {
    private final Class<T> activityClassToIntercept;

    public abstract T create(Intent intent);

    @Override // androidx.test.runner.intercepting.InterceptingActivityFactory
    public final Activity create(ClassLoader classLoader, String className, Intent intent) {
        if (shouldIntercept(classLoader, className, intent)) {
            return create(intent);
        }
        throw new UnsupportedOperationException(String.format("Can't create instance of %s", className));
    }

    public final Class<T> getActivityClassToIntercept() {
        return this.activityClassToIntercept;
    }

    @Override // androidx.test.runner.intercepting.InterceptingActivityFactory
    public final boolean shouldIntercept(ClassLoader classLoader, String className, Intent intent) {
        return this.activityClassToIntercept.getName().equals(className);
    }

    public SingleActivityFactory(Class<T> activityClassToIntercept) {
        Checks.checkNotNull(activityClassToIntercept);
        this.activityClassToIntercept = (Class) Checks.checkNotNull(activityClassToIntercept);
    }
}
