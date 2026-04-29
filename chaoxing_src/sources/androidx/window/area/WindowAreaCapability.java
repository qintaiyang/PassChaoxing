package androidx.window.area;

import androidx.window.core.ExperimentalWindowApi;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.http.util.VersionInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@ExperimentalWindowApi
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class WindowAreaCapability {

    @NotNull
    private final Operation operation;

    @NotNull
    private final Status status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @ExperimentalWindowApi
    public static final class Operation {

        @NotNull
        private final String description;

        @NotNull
        public static final Companion Companion = new Companion(null);

        @InterfaceC38922g
        @NotNull
        public static final Operation OPERATION_TRANSFER_ACTIVITY_TO_AREA = new Operation("TRANSFER");

        @InterfaceC38922g
        @NotNull
        public static final Operation OPERATION_PRESENT_ON_AREA = new Operation("PRESENT");

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        @NotNull
        public String toString() {
            return this.description;
        }

        private Operation(String str) {
            this.description = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @ExperimentalWindowApi
    public static final class Status {

        @NotNull
        private final String description;

        @NotNull
        public static final Companion Companion = new Companion(null);

        @NotNull
        private static final Status WINDOW_AREA_STATUS_UNKNOWN = new Status("UNKNOWN");

        @InterfaceC38922g
        @NotNull
        public static final Status WINDOW_AREA_STATUS_UNSUPPORTED = new Status("UNSUPPORTED");

        @InterfaceC38922g
        @NotNull
        public static final Status WINDOW_AREA_STATUS_UNAVAILABLE = new Status(VersionInfo.UNAVAILABLE);

        @InterfaceC38922g
        @NotNull
        public static final Status WINDOW_AREA_STATUS_AVAILABLE = new Status("AVAILABLE");

        @InterfaceC38922g
        @NotNull
        public static final Status WINDOW_AREA_STATUS_ACTIVE = new Status("ACTIVE");

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @NotNull
            public final Status getWINDOW_AREA_STATUS_UNKNOWN$window_release() {
                return Status.WINDOW_AREA_STATUS_UNKNOWN;
            }
        }

        @NotNull
        public String toString() {
            return this.description;
        }

        private Status(String str) {
            this.description = str;
        }
    }

    public WindowAreaCapability(@NotNull Operation operation, @NotNull Status status) {
        C35645f0.m144276p(operation, "operation");
        C35645f0.m144276p(status, "status");
        this.operation = operation;
        this.status = status;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof WindowAreaCapability)) {
            return false;
        }
        WindowAreaCapability windowAreaCapability = (WindowAreaCapability) obj;
        return C35645f0.m144267g(this.operation, windowAreaCapability.operation) && C35645f0.m144267g(this.status, windowAreaCapability.status);
    }

    @NotNull
    public final Operation getOperation() {
        return this.operation;
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (this.operation.hashCode() * 31) + this.status.hashCode();
    }

    @NotNull
    public String toString() {
        return "Operation: " + this.operation + ": Status: " + this.status;
    }
}
