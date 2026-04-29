package androidx.test.runner.permission;

import androidx.annotation.VisibleForTesting;
import androidx.test.annotation.ExperimentalTestApi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@ExperimentalTestApi
@VisibleForTesting
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class ShellCommand {
    private static final String SAFE_PUNCTUATION = "@%-_+:,./";

    public abstract void execute() throws Exception;

    public static String shellEscape(String word) {
        int length = word.length();
        if (length == 0) {
            return "''";
        }
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = word.charAt(i11);
            if (!Character.isLetterOrDigit(cCharAt) && SAFE_PUNCTUATION.indexOf(cCharAt) == -1) {
                return "'" + word.replace("'", "'\\''") + "'";
            }
        }
        return word;
    }
}
