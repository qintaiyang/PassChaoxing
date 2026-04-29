package androidx.window.core;

import android.content.ComponentName;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ActivityComponentInfo {

    @NotNull
    private final String className;

    @NotNull
    private final String packageName;

    public ActivityComponentInfo(@NotNull String packageName, @NotNull String className) {
        C35645f0.m144276p(packageName, "packageName");
        C35645f0.m144276p(className, "className");
        this.packageName = packageName;
        this.className = className;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C35645f0.m144267g(ActivityComponentInfo.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        C35645f0.m144274n(obj, "null cannot be cast to non-null type androidx.window.core.ActivityComponentInfo");
        ActivityComponentInfo activityComponentInfo = (ActivityComponentInfo) obj;
        return C35645f0.m144267g(this.packageName, activityComponentInfo.packageName) && C35645f0.m144267g(this.className, activityComponentInfo.className);
    }

    @NotNull
    public final String getClassName() {
        return this.className;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        return (this.packageName.hashCode() * 31) + this.className.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClassInfo { packageName: " + this.packageName + ", className: " + this.className + " }";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityComponentInfo(@NotNull ComponentName componentName) {
        C35645f0.m144276p(componentName, "componentName");
        String packageName = componentName.getPackageName();
        C35645f0.m144275o(packageName, "componentName.packageName");
        String className = componentName.getClassName();
        C35645f0.m144275o(className, "componentName.className");
        this(packageName, className);
    }
}
