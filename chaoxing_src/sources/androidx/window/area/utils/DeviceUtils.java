package androidx.window.area.utils;

import android.util.DisplayMetrics;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.C35487h2;
import kotlin.collections.C35378g0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDeviceUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceUtils.kt\nandroidx/window/area/utils/DeviceUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,50:1\n1747#2,3:51\n288#2,2:54\n*S KotlinDebug\n*F\n+ 1 DeviceUtils.kt\nandroidx/window/area/utils/DeviceUtils\n*L\n37#1:51,3\n44#1:54,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class DeviceUtils {

    @NotNull
    public static final DeviceUtils INSTANCE = new DeviceUtils();

    @NotNull
    private static final List<DeviceMetrics> deviceList;

    static {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayMetrics.widthPixels = 1080;
        displayMetrics.heightPixels = 2092;
        displayMetrics.density = 2.625f;
        displayMetrics.densityDpi = 420;
        C35487h2 c35487h2 = C35487h2.f133515a;
        deviceList = C35378g0.m142517l(new DeviceMetrics("google", "pixel fold", displayMetrics));
    }

    @Nullable
    public final DisplayMetrics getRearDisplayMetrics$window_release(@NotNull String manufacturer, @NotNull String model) {
        Object next;
        C35645f0.m144276p(manufacturer, "manufacturer");
        C35645f0.m144276p(model, "model");
        Iterator<T> it = deviceList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            DeviceMetrics deviceMetrics = (DeviceMetrics) next;
            String manufacturer2 = deviceMetrics.getManufacturer();
            Locale US = Locale.US;
            C35645f0.m144275o(US, "US");
            String lowerCase = manufacturer.toLowerCase(US);
            C35645f0.m144275o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (C35645f0.m144267g(manufacturer2, lowerCase)) {
                String model2 = deviceMetrics.getModel();
                C35645f0.m144275o(US, "US");
                String lowerCase2 = model.toLowerCase(US);
                C35645f0.m144275o(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                if (C35645f0.m144267g(model2, lowerCase2)) {
                    break;
                }
            }
        }
        DeviceMetrics deviceMetrics2 = (DeviceMetrics) next;
        if (deviceMetrics2 != null) {
            return deviceMetrics2.getRearDisplayMetrics();
        }
        return null;
    }

    public final boolean hasDeviceMetrics$window_release(@NotNull String manufacturer, @NotNull String model) {
        C35645f0.m144276p(manufacturer, "manufacturer");
        C35645f0.m144276p(model, "model");
        List<DeviceMetrics> list = deviceList;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (DeviceMetrics deviceMetrics : list) {
            String manufacturer2 = deviceMetrics.getManufacturer();
            Locale US = Locale.US;
            C35645f0.m144275o(US, "US");
            String lowerCase = manufacturer.toLowerCase(US);
            C35645f0.m144275o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (C35645f0.m144267g(manufacturer2, lowerCase)) {
                String model2 = deviceMetrics.getModel();
                C35645f0.m144275o(US, "US");
                String lowerCase2 = model.toLowerCase(US);
                C35645f0.m144275o(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                if (C35645f0.m144267g(model2, lowerCase2)) {
                    return true;
                }
            }
        }
        return false;
    }

    private DeviceUtils() {
    }
}
