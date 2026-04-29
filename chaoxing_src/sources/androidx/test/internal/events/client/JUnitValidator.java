package androidx.test.internal.events.client;

import androidx.annotation.NonNull;
import org.junit.runner.Description;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class JUnitValidator {
    private static final String INIT_ERROR_METHOD_NAME = "initializationError";

    public static boolean validateDescription(@NonNull Description description) {
        return !INIT_ERROR_METHOD_NAME.equals(description.getMethodName());
    }

    private JUnitValidator() {
    }
}
