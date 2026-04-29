package com.chaoxing.reader.pdz;

import android.app.Activity;
import android.provider.Settings;
import android.view.OrientationEventListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.pdz.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23826e extends OrientationEventListener {

    /* renamed from: a */
    public Activity f89261a;

    /* renamed from: b */
    public a f89262b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.e$a */
    public interface a {
        /* renamed from: n0 */
        void mo96396n0(int direction);
    }

    /* renamed from: a */
    public final boolean m96584a() {
        return Settings.System.getInt(this.f89261a.getContentResolver(), "accelerometer_rotation") == 1;
    }

    /* renamed from: b */
    public void m96585b(a onScreenRotateListener) {
        this.f89262b = onScreenRotateListener;
    }

    public C23826e(Activity activity) {
        super(activity);
        this.f89261a = activity;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int orientation) {
        if (m96584a()) {
            int i11 = this.f89261a.getResources().getConfiguration().orientation;
            if (orientation != -1) {
                if ((orientation >= 0 && orientation < 45) || orientation > 315) {
                    if (i11 != 1 && orientation != 9) {
                        this.f89261a.setRequestedOrientation(1);
                        this.f89262b.mo96396n0(1);
                        return;
                    }
                    return;
                }
                if (orientation > 225 && orientation < 315) {
                    if (i11 != 0) {
                        this.f89261a.setRequestedOrientation(0);
                        this.f89262b.mo96396n0(0);
                        return;
                    }
                    return;
                }
                if (orientation > 45 && orientation < 135 && i11 != 8) {
                    this.f89261a.setRequestedOrientation(8);
                    this.f89262b.mo96396n0(0);
                }
            }
        }
    }
}
