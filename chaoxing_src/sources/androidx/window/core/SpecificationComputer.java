package androidx.window.core;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class SpecificationComputer<T> {

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ SpecificationComputer startSpecification$default(Companion companion, Object obj, String str, VerificationMode verificationMode, Logger logger, int i11, Object obj2) {
            if ((i11 & 2) != 0) {
                verificationMode = BuildConfig.INSTANCE.getVerificationMode();
            }
            if ((i11 & 4) != 0) {
                logger = AndroidLogger.INSTANCE;
            }
            return companion.startSpecification(obj, str, verificationMode, logger);
        }

        @NotNull
        public final <T> SpecificationComputer<T> startSpecification(@NotNull T t11, @NotNull String tag, @NotNull VerificationMode verificationMode, @NotNull Logger logger) {
            C35645f0.m144276p(t11, "<this>");
            C35645f0.m144276p(tag, "tag");
            C35645f0.m144276p(verificationMode, "verificationMode");
            C35645f0.m144276p(logger, "logger");
            return new ValidSpecification(t11, tag, verificationMode, logger);
        }
    }

    @Nullable
    public abstract T compute();

    @NotNull
    public abstract SpecificationComputer<T> require(@NotNull String str, @NotNull InterfaceC39210l<? super T, Boolean> interfaceC39210l);

    @NotNull
    public final String createMessage(@NotNull Object value, @NotNull String message) {
        C35645f0.m144276p(value, "value");
        C35645f0.m144276p(message, "message");
        return message + " value: " + value;
    }
}
