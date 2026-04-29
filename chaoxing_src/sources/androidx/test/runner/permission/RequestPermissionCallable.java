package androidx.test.runner.permission;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.test.annotation.ExperimentalTestApi;
import androidx.test.internal.util.Checks;
import java.util.Arrays;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@ExperimentalTestApi
@VisibleForTesting
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class RequestPermissionCallable implements Callable<Result> {
    private final String permission;
    private final ShellCommand shellCommand;
    private final Context targetContext;
    private final String targetPackage;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Result {
        SUCCESS,
        FAILURE
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            RequestPermissionCallable requestPermissionCallable = (RequestPermissionCallable) o11;
            if (RequestPermissionCallable$$ExternalSyntheticBackport0.m2198m(this.targetPackage, requestPermissionCallable.targetPackage) && RequestPermissionCallable$$ExternalSyntheticBackport0.m2198m(this.permission, requestPermissionCallable.permission)) {
                return true;
            }
        }
        return false;
    }

    public String getPermission() {
        return this.permission;
    }

    public ShellCommand getShellCommand() {
        return this.shellCommand;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.targetPackage, this.permission});
    }

    public boolean isPermissionGranted() {
        return this.targetContext.checkCallingOrSelfPermission(this.permission) == 0;
    }

    public RequestPermissionCallable(@NonNull ShellCommand shellCommand, @NonNull Context targetContext, String permission) {
        this.shellCommand = (ShellCommand) Checks.checkNotNull(shellCommand, "shellCommand cannot be null!");
        Context context = (Context) Checks.checkNotNull(targetContext, "targetContext cannot be null!");
        this.targetContext = context;
        String packageName = context.getPackageName();
        Checks.checkState(!TextUtils.isEmpty(packageName), "targetPackage cannot be empty or null!");
        this.targetPackage = packageName;
        this.permission = permission;
    }
}
