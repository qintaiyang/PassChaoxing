package androidx.core.os;

import android.os.Build;
import android.os.ext.SdkExtensions;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.exifinterface.media.ExifInterface;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.RequiresOptIn;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;
import p50.InterfaceC38930o;
import z40.InterfaceC41872c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class BuildCompat {

    @ChecksSdkIntAtLeast(extension = 1000000)
    @InterfaceC38922g
    public static final int AD_SERVICES_EXTENSION_INT;

    @NotNull
    public static final BuildCompat INSTANCE = new BuildCompat();

    @ChecksSdkIntAtLeast(extension = 30)
    @InterfaceC38922g
    public static final int R_EXTENSION_INT;

    @ChecksSdkIntAtLeast(extension = 31)
    @InterfaceC38922g
    public static final int S_EXTENSION_INT;

    @ChecksSdkIntAtLeast(extension = 33)
    @InterfaceC38922g
    public static final int T_EXTENSION_INT;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC41872c(AnnotationRetention.BINARY)
    @RequiresOptIn
    @Retention(RetentionPolicy.CLASS)
    public @interface PrereleaseSdkCheck {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(30)
    public static final class Api30Impl {

        @NotNull
        public static final Api30Impl INSTANCE = new Api30Impl();

        private Api30Impl() {
        }

        @DoNotInline
        public final int getExtensionVersion(int i11) {
            return SdkExtensions.getExtensionVersion(i11);
        }
    }

    static {
        int i11 = Build.VERSION.SDK_INT;
        R_EXTENSION_INT = i11 >= 30 ? Api30Impl.INSTANCE.getExtensionVersion(30) : 0;
        S_EXTENSION_INT = i11 >= 30 ? Api30Impl.INSTANCE.getExtensionVersion(31) : 0;
        T_EXTENSION_INT = i11 >= 30 ? Api30Impl.INSTANCE.getExtensionVersion(33) : 0;
        AD_SERVICES_EXTENSION_INT = i11 >= 30 ? Api30Impl.INSTANCE.getExtensionVersion(1000000) : 0;
    }

    @ChecksSdkIntAtLeast(api = 24)
    @InterfaceC35700o(message = "Android N is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 24`.", replaceWith = @InterfaceC36765z0(expression = "android.os.Build.VERSION.SDK_INT >= 24", imports = {}))
    @InterfaceC38930o
    public static final boolean isAtLeastN() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @ChecksSdkIntAtLeast(api = 25)
    @InterfaceC35700o(message = "Android N MR1 is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 25`.", replaceWith = @InterfaceC36765z0(expression = "android.os.Build.VERSION.SDK_INT >= 25", imports = {}))
    @InterfaceC38930o
    public static final boolean isAtLeastNMR1() {
        return Build.VERSION.SDK_INT >= 25;
    }

    @ChecksSdkIntAtLeast(api = 26)
    @InterfaceC35700o(message = "Android O is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead use `Build.VERSION.SDK_INT >= 26`.", replaceWith = @InterfaceC36765z0(expression = "android.os.Build.VERSION.SDK_INT >= 26", imports = {}))
    @InterfaceC38930o
    public static final boolean isAtLeastO() {
        return Build.VERSION.SDK_INT >= 26;
    }

    @ChecksSdkIntAtLeast(api = 27)
    @InterfaceC35700o(message = "Android O MR1 is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 27`.", replaceWith = @InterfaceC36765z0(expression = "android.os.Build.VERSION.SDK_INT >= 27", imports = {}))
    @InterfaceC38930o
    public static final boolean isAtLeastOMR1() {
        return Build.VERSION.SDK_INT >= 27;
    }

    @ChecksSdkIntAtLeast(api = 28)
    @InterfaceC35700o(message = "Android P is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 28`.", replaceWith = @InterfaceC36765z0(expression = "android.os.Build.VERSION.SDK_INT >= 28", imports = {}))
    @InterfaceC38930o
    public static final boolean isAtLeastP() {
        return Build.VERSION.SDK_INT >= 28;
    }

    @InterfaceC38930o
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    public static final boolean isAtLeastPreReleaseCodename(@NotNull String codename, @NotNull String buildCodename) {
        C35645f0.m144276p(codename, "codename");
        C35645f0.m144276p(buildCodename, "buildCodename");
        if (C35645f0.m144267g("REL", buildCodename)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = buildCodename.toUpperCase(locale);
        C35645f0.m144275o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String upperCase2 = codename.toUpperCase(locale);
        C35645f0.m144275o(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase.compareTo(upperCase2) >= 0;
    }

    @ChecksSdkIntAtLeast(api = 29)
    @InterfaceC35700o(message = "Android Q is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 29`.", replaceWith = @InterfaceC36765z0(expression = "android.os.Build.VERSION.SDK_INT >= 29", imports = {}))
    @InterfaceC38930o
    public static final boolean isAtLeastQ() {
        return Build.VERSION.SDK_INT >= 29;
    }

    @ChecksSdkIntAtLeast(api = 30)
    @InterfaceC35700o(message = "Android R is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 30`.", replaceWith = @InterfaceC36765z0(expression = "android.os.Build.VERSION.SDK_INT >= 30", imports = {}))
    @InterfaceC38930o
    public static final boolean isAtLeastR() {
        return Build.VERSION.SDK_INT >= 30;
    }

    @ChecksSdkIntAtLeast(api = 31, codename = ExifInterface.LATITUDE_SOUTH)
    @InterfaceC35700o(message = "Android S is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 31`.", replaceWith = @InterfaceC36765z0(expression = "android.os.Build.VERSION.SDK_INT >= 31", imports = {}))
    @InterfaceC38930o
    public static final boolean isAtLeastS() {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            return true;
        }
        if (i11 < 30) {
            return false;
        }
        String CODENAME = Build.VERSION.CODENAME;
        C35645f0.m144275o(CODENAME, "CODENAME");
        return isAtLeastPreReleaseCodename(ExifInterface.LATITUDE_SOUTH, CODENAME);
    }

    @ChecksSdkIntAtLeast(api = 32, codename = "Sv2")
    @InterfaceC35700o(message = "Android Sv2 is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 32`.", replaceWith = @InterfaceC36765z0(expression = "android.os.Build.VERSION.SDK_INT >= 32", imports = {}))
    @InterfaceC38930o
    public static final boolean isAtLeastSv2() {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 32) {
            return true;
        }
        if (i11 < 31) {
            return false;
        }
        String CODENAME = Build.VERSION.CODENAME;
        C35645f0.m144275o(CODENAME, "CODENAME");
        return isAtLeastPreReleaseCodename("Sv2", CODENAME);
    }

    @ChecksSdkIntAtLeast(api = 33, codename = "Tiramisu")
    @InterfaceC35700o(message = "Android Tiramisu is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 33`.", replaceWith = @InterfaceC36765z0(expression = "android.os.Build.VERSION.SDK_INT >= 33", imports = {}))
    @InterfaceC38930o
    public static final boolean isAtLeastT() {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            return true;
        }
        if (i11 < 32) {
            return false;
        }
        String CODENAME = Build.VERSION.CODENAME;
        C35645f0.m144275o(CODENAME, "CODENAME");
        return isAtLeastPreReleaseCodename("Tiramisu", CODENAME);
    }

    @ChecksSdkIntAtLeast(api = 34, codename = "UpsideDownCake")
    @InterfaceC35700o(message = "Android UpsideDownCase is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 34`.", replaceWith = @InterfaceC36765z0(expression = "android.os.Build.VERSION.SDK_INT >= 34", imports = {}))
    @InterfaceC38930o
    public static final boolean isAtLeastU() {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 34) {
            return true;
        }
        if (i11 < 33) {
            return false;
        }
        String CODENAME = Build.VERSION.CODENAME;
        C35645f0.m144275o(CODENAME, "CODENAME");
        return isAtLeastPreReleaseCodename("UpsideDownCake", CODENAME);
    }

    @ChecksSdkIntAtLeast(codename = "VanillaIceCream")
    @InterfaceC38930o
    @PrereleaseSdkCheck
    public static final boolean isAtLeastV() {
        if (Build.VERSION.SDK_INT < 34) {
            return false;
        }
        String CODENAME = Build.VERSION.CODENAME;
        C35645f0.m144275o(CODENAME, "CODENAME");
        return isAtLeastPreReleaseCodename("VanillaIceCream", CODENAME);
    }

    private BuildCompat() {
    }
}
