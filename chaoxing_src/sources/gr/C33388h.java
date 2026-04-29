package gr;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.chaoxing.core.util.C6774c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gr.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33388h {

    /* renamed from: d */
    public static final int f127983d = -1;

    /* renamed from: e */
    public static final int f127984e = 1;

    /* renamed from: f */
    public static final int f127985f = 0;

    /* renamed from: g */
    public static final int f127986g = 75;

    /* renamed from: h */
    public static final int f127987h = 100;

    /* renamed from: i */
    public static final int f127988i = 0;

    /* renamed from: j */
    public static final int f127989j = 255;

    /* renamed from: k */
    public static final int f127990k = 10;

    /* renamed from: a */
    public boolean f127991a;

    /* renamed from: b */
    public int f127992b;

    /* renamed from: c */
    public Context f127993c;

    /* renamed from: j */
    public void m135306j(int mode) {
        if (mode == 1 || mode == 0) {
            this.f127991a = mode == 1;
            Settings.System.putInt(this.f127993c.getContentResolver(), "screen_brightness_mode", mode);
        }
    }

    /* renamed from: d */
    public static float m135300d(float percent, float min, float max, float systemBrightness) {
        return ((percent * min) + max) * systemBrightness;
    }

    /* renamed from: e */
    public static float m135301e() {
        try {
            if (Resources.getSystem().getIdentifier("config_screenBrightnessSettingMaximum", TypedValues.Custom.S_INT, "android") != 0) {
                return r1.getInteger(r2);
            }
            return 255.0f;
        } catch (Exception unused) {
            return 255.0f;
        }
    }

    /* renamed from: f */
    public boolean m135303f() {
        return this.f127991a;
    }

    /* renamed from: h */
    public int m135304h() {
        return this.f127992b;
    }

    /* renamed from: i */
    public void m135305i(int brightness) {
        Settings.System.putInt(this.f127993c.getContentResolver(), C6774c.f20997b, (int) (((245 * brightness) / 100.0f) + 10.0f));
    }

    public C33388h(Context context, int sysBrightness, boolean sysAutomaticMode) {
        this.f127993c = context;
        this.f127992b = sysBrightness;
        this.f127991a = sysAutomaticMode;
    }

    /* renamed from: a */
    public static C33388h m135297a(Context context) throws Settings.SettingNotFoundException {
        try {
            int i11 = Settings.System.getInt(context.getContentResolver(), C6774c.f20997b);
            boolean z11 = true;
            if (Settings.System.getInt(context.getContentResolver(), "screen_brightness_mode") != 1) {
                z11 = false;
            }
            return new C33388h(context, i11, z11);
        } catch (Settings.SettingNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static void m135298b(Activity activity, float brightness) {
        Window window = activity.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.screenBrightness = brightness;
        window.setAttributes(attributes);
    }

    /* renamed from: c */
    public static void m135299c(Activity activity, float percent) throws Settings.SettingNotFoundException {
        float fM135300d = m135300d(percent, 0.8f, 0.2f, m135302g(activity));
        if (Math.abs(r0 - fM135300d) < 1.0E-5d) {
            return;
        }
        m135298b(activity, Math.min(Math.max(fM135300d, 0.2f), 1.0f));
    }

    /* renamed from: g */
    public static float m135302g(Activity activity) throws Settings.SettingNotFoundException {
        int i11;
        try {
            i11 = Settings.System.getInt(activity.getContentResolver(), C6774c.f20997b);
        } catch (Exception unused) {
            i11 = 0;
        }
        return i11 / m135301e();
    }
}
