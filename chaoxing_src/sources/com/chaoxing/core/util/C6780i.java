package com.chaoxing.core.util;

import android.app.Activity;
import android.content.Context;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.util.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6780i {

    /* renamed from: d */
    public static final int f21016d = -1;

    /* renamed from: e */
    public static final int f21017e = 1;

    /* renamed from: f */
    public static final int f21018f = 0;

    /* renamed from: g */
    public static final int f21019g = 75;

    /* renamed from: h */
    public static final int f21020h = 100;

    /* renamed from: i */
    public static final int f21021i = 0;

    /* renamed from: j */
    public static final int f21022j = 255;

    /* renamed from: k */
    public static final int f21023k = 10;

    /* renamed from: a */
    public boolean f21024a;

    /* renamed from: b */
    public int f21025b;

    /* renamed from: c */
    public Context f21026c;

    /* renamed from: g */
    public void m24702g(int mode) {
        if (mode == 1 || mode == 0) {
            this.f21024a = mode == 1;
            try {
                Settings.System.putInt(this.f21026c.getContentResolver(), "screen_brightness_mode", mode);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public static void m24698c(Activity activity, float percent) {
        m24697b(activity, percent + ((1.0f - percent) * 0.039215688f));
    }

    /* renamed from: d */
    public boolean m24699d() {
        return this.f21024a;
    }

    /* renamed from: e */
    public int m24700e() {
        return this.f21025b;
    }

    /* renamed from: f */
    public void m24701f(int brightness) {
        try {
            Settings.System.putInt(this.f21026c.getContentResolver(), C6774c.f20997b, (int) (((245 * brightness) / 100.0f) + 10.0f));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C6780i(Context context, int sysBrightness, boolean sysAutomaticMode) {
        this.f21026c = context;
        this.f21025b = sysBrightness;
        this.f21024a = sysAutomaticMode;
    }

    /* renamed from: a */
    public static C6780i m24696a(Context context) throws Settings.SettingNotFoundException {
        try {
            int i11 = Settings.System.getInt(context.getContentResolver(), C6774c.f20997b);
            boolean z11 = true;
            if (Settings.System.getInt(context.getContentResolver(), "screen_brightness_mode") != 1) {
                z11 = false;
            }
            return new C6780i(context, i11, z11);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static void m24697b(Activity activity, float brightness) {
        Window window = activity.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.screenBrightness = brightness;
        window.setAttributes(attributes);
    }
}
