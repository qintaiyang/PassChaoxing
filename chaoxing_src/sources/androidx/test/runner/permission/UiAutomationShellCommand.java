package androidx.test.runner.permission;

import android.annotation.TargetApi;
import android.app.UiAutomation;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.test.InstrumentationRegistry;
import androidx.test.annotation.ExperimentalTestApi;
import androidx.test.internal.util.Checks;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@ExperimentalTestApi
@TargetApi(23)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class UiAutomationShellCommand extends ShellCommand {
    private static final String TAG = "UiAutomationShellCmd";
    private final PmCommand command;
    private final String permission;
    private final String targetPackage;
    private final UiAutomation uiAutomation = (UiAutomation) Checks.checkNotNull(InstrumentationRegistry.getInstrumentation().getUiAutomation());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum PmCommand {
        GRANT_PERMISSION("grant");

        private final String pmCommand;

        public String get() {
            return this.pmCommand;
        }

        PmCommand(String command) {
            this.pmCommand = "pm " + command;
        }
    }

    private void executePermissionCommand(String cmd) throws Throwable {
        Log.i(TAG, "Requesting permission: " + cmd);
        try {
            awaitTermination(this.uiAutomation.executeShellCommand(cmd), 2L, TimeUnit.SECONDS);
        } catch (TimeoutException unused) {
            Log.e(TAG, "Timeout while executing cmd: " + cmd);
        }
    }

    @VisibleForTesting
    public String commandForPermission() {
        return this.command.get() + " " + this.targetPackage + " " + this.permission;
    }

    public UiAutomationShellCommand(String targetPackage, String permission, PmCommand pmCommand) {
        this.targetPackage = ShellCommand.shellEscape(targetPackage);
        this.permission = ShellCommand.shellEscape(permission);
        this.command = pmCommand;
    }

    private static void awaitTermination(ParcelFileDescriptor pfDescriptor, long timeout, TimeUnit unit) throws Throwable {
        long millis = unit.toMillis(timeout);
        long jCurrentTimeMillis = 0;
        if (millis > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() + millis;
        }
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new ParcelFileDescriptor.AutoCloseInputStream(pfDescriptor)));
            do {
                try {
                    String line = bufferedReader2.readLine();
                    if (line != null) {
                        Log.i(TAG, line);
                    } else {
                        bufferedReader2.close();
                        return;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
            } while (jCurrentTimeMillis <= System.currentTimeMillis());
            throw new TimeoutException();
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // androidx.test.runner.permission.ShellCommand
    public void execute() throws Exception {
        executePermissionCommand(commandForPermission());
    }
}
