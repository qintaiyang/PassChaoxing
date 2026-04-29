package androidx.test.runner.permission;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.test.annotation.ExperimentalTestApi;
import androidx.test.internal.platform.content.PermissionGranter;
import androidx.test.internal.util.Checks;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.runner.permission.RequestPermissionCallable;
import androidx.test.runner.permission.UiAutomationShellCommand;
import java.util.HashSet;
import java.util.Iterator;
import junit.framework.C35211a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@ExperimentalTestApi
@TargetApi(23)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class PermissionRequester implements PermissionGranter {
    private static final String TAG = "PermissionRequester";
    private int androidRuntimeVersion;

    @VisibleForTesting
    final HashSet<RequestPermissionCallable> requestedPermissions;

    @NonNull
    private final Context targetContext;

    public PermissionRequester() {
        this(InstrumentationRegistry.getInstrumentation().getTargetContext());
    }

    @VisibleForTesting
    public PermissionRequester(@NonNull Context targetContext) {
        this.androidRuntimeVersion = Build.VERSION.SDK_INT;
        this.requestedPermissions = new HashSet<>();
        this.targetContext = (Context) Checks.checkNotNull(targetContext, "targetContext cannot be null!");
    }

    private int getAndroidRuntimeVersion() {
        return this.androidRuntimeVersion;
    }

    @Override // androidx.test.internal.platform.content.PermissionGranter
    public void addPermissions(@NonNull String... permissions) {
        Checks.checkNotNull(permissions, "permissions cannot be null!");
        if (deviceSupportsRuntimePermissions()) {
            for (String str : permissions) {
                C35211a.m140076u("Permission String is empty or null!", TextUtils.isEmpty(str));
                Checks.checkState(this.requestedPermissions.add(new GrantPermissionCallable(new UiAutomationShellCommand(this.targetContext.getPackageName(), str, UiAutomationShellCommand.PmCommand.GRANT_PERMISSION), this.targetContext, str)));
            }
        }
    }

    @Override // androidx.test.internal.platform.content.PermissionGranter
    public void requestPermissions() {
        if (deviceSupportsRuntimePermissions()) {
            Iterator<RequestPermissionCallable> it = this.requestedPermissions.iterator();
            while (it.hasNext()) {
                try {
                    if (RequestPermissionCallable.Result.FAILURE == it.next().call()) {
                        C35211a.m140051H("Failed to grant permissions, see logcat for details");
                        return;
                    }
                } catch (Exception e11) {
                    Log.e(TAG, "An Exception was thrown while granting permission", e11);
                    C35211a.m140051H("Failed to grant permissions, see logcat for details");
                    return;
                }
            }
        }
    }

    @VisibleForTesting
    public void setAndroidRuntimeVersion(int sdkInt) {
        this.androidRuntimeVersion = sdkInt;
    }

    private boolean deviceSupportsRuntimePermissions() {
        boolean z11;
        if (getAndroidRuntimeVersion() >= 23) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            Log.w(TAG, "Permissions can only be granted on devices running Android M (API 23) orhigher. This rule is ignored.");
        }
        return z11;
    }
}
