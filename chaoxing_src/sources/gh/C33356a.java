package gh;

import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;
import android.location.LocationProvider;
import android.os.Build;
import android.provider.Settings;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gh.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C33356a {
    /* renamed from: a */
    public static boolean m135188a(Context context) {
        String str;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 <= 22) {
            return Settings.Secure.getInt(context.getContentResolver(), "mock_location", 0) != 0;
        }
        try {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            LocationProvider provider = locationManager.getProvider("gps");
            if (provider == null) {
                if (i11 >= 31) {
                    str = "gps";
                    locationManager.addTestProvider(str, true, true, false, false, true, true, true, 3, 1);
                }
                locationManager.setTestProviderEnabled(str, true);
                locationManager.setTestProviderStatus(str, 2, null, System.currentTimeMillis());
                return true;
            }
            locationManager.addTestProvider(provider.getName(), provider.requiresNetwork(), provider.requiresSatellite(), provider.requiresCell(), provider.hasMonetaryCost(), provider.supportsAltitude(), provider.supportsSpeed(), provider.supportsBearing(), provider.getPowerRequirement(), provider.getAccuracy());
            str = "gps";
            locationManager.setTestProviderEnabled(str, true);
            locationManager.setTestProviderStatus(str, 2, null, System.currentTimeMillis());
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m135189b(Activity activity) {
        if (Settings.Secure.getInt(activity.getContentResolver(), "development_settings_enabled", 0) == 0) {
            return false;
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m135190c(Activity activity) {
        if (Settings.Secure.getInt(activity.getContentResolver(), "adb_enabled", 0) == 0) {
            return false;
        }
        return true;
    }
}
