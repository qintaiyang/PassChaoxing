package androidx.core.app;

import android.app.Notification;
import android.app.Service;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ServiceCompat {
    private static final int FOREGROUND_SERVICE_TYPE_ALLOWED_SINCE_Q = 255;
    private static final int FOREGROUND_SERVICE_TYPE_ALLOWED_SINCE_U = 1073745919;
    public static final int START_STICKY = 1;
    public static final int STOP_FOREGROUND_DETACH = 2;
    public static final int STOP_FOREGROUND_REMOVE = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(29)
    public static class Api29Impl {
        @DoNotInline
        public static void startForeground(Service service, int i11, Notification notification, int i12) {
            if (i12 == 0 || i12 == -1) {
                service.startForeground(i11, notification, i12);
            } else {
                service.startForeground(i11, notification, i12 & 255);
            }
        }

        private Api29Impl() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(34)
    public static class Api34Impl {
        @DoNotInline
        public static void startForeground(Service service, int i11, Notification notification, int i12) {
            if (i12 == 0 || i12 == -1) {
                service.startForeground(i11, notification, i12);
            } else {
                service.startForeground(i11, notification, i12 & ServiceCompat.FOREGROUND_SERVICE_TYPE_ALLOWED_SINCE_U);
            }
        }

        private Api34Impl() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface StopForegroundFlags {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(24)
    public static class Api24Impl {
        private Api24Impl() {
        }

        @DoNotInline
        public static void stopForeground(Service service, int i11) {
            service.stopForeground(i11);
        }
    }

    public static void startForeground(@NonNull Service service, int i11, @NonNull Notification notification, int i12) {
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 34) {
            Api34Impl.startForeground(service, i11, notification, i12);
        } else if (i13 >= 29) {
            Api29Impl.startForeground(service, i11, notification, i12);
        } else {
            service.startForeground(i11, notification);
        }
    }

    public static void stopForeground(@NonNull Service service, int i11) {
        if (Build.VERSION.SDK_INT >= 24) {
            Api24Impl.stopForeground(service, i11);
        } else {
            service.stopForeground((i11 & 1) != 0);
        }
    }

    private ServiceCompat() {
    }
}
