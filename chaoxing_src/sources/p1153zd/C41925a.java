package p1153zd;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zd.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41925a {

    /* renamed from: f */
    public static volatile C41925a f152238f;

    /* renamed from: a */
    public boolean f152239a;

    /* renamed from: b */
    public float f152240b;

    /* renamed from: c */
    public int f152241c;

    /* renamed from: d */
    public List<Class<? extends Activity>> f152242d = new ArrayList();

    /* renamed from: e */
    public a f152243e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zd.a$a */
    public interface a {
        /* renamed from: a */
        float m169643a(Context context);

        /* renamed from: b */
        float m169644b(Context context);
    }

    /* renamed from: d */
    public static C41925a m169632d() {
        if (f152238f == null) {
            synchronized (C41925a.class) {
                try {
                    if (f152238f == null) {
                        f152238f = new C41925a();
                    }
                } finally {
                }
            }
        }
        return f152238f;
    }

    /* renamed from: a */
    public void m169633a(Class<? extends Activity> clazz) {
        this.f152242d.add(clazz);
    }

    /* renamed from: b */
    public Context m169634b(Context base) {
        if (this.f152239a && Build.VERSION.SDK_INT > 24) {
            try {
                float fM169637f = m169637f(base);
                if (fM169637f > 0.0f) {
                    Configuration configuration = base.getResources().getConfiguration();
                    configuration.fontScale = fM169637f;
                    return base.createConfigurationContext(configuration);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return base;
    }

    /* renamed from: c */
    public int m169635c(Context context, float dp2) {
        float f11 = this.f152240b;
        if (f11 == 0.0f) {
            f11 = context.getApplicationContext().getResources().getDisplayMetrics().density;
        }
        return (int) Math.ceil(dp2 * f11);
    }

    /* renamed from: e */
    public float m169636e(Context context) {
        a aVar = this.f152243e;
        if (aVar != null) {
            return aVar.m169644b(context);
        }
        return -1.0f;
    }

    /* renamed from: f */
    public float m169637f(Context context) {
        a aVar = this.f152243e;
        if (aVar != null) {
            return aVar.m169643a(context);
        }
        return -1.0f;
    }

    /* renamed from: g */
    public void m169638g(Context context, Resources res) {
        if (!this.f152239a || Build.VERSION.SDK_INT > 24) {
            return;
        }
        try {
            float fM169637f = m169637f(context);
            if (fM169637f > 0.0f) {
                Configuration configuration = res.getConfiguration();
                configuration.fontScale = fM169637f;
                res.updateConfiguration(configuration, res.getDisplayMetrics());
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: h */
    public void m169639h(Activity activity, Resources resources) {
        if (this.f152240b == 0.0f) {
            DisplayMetrics displayMetrics = activity.getApplicationContext().getResources().getDisplayMetrics();
            this.f152240b = displayMetrics.density;
            this.f152241c = displayMetrics.densityDpi;
        }
        if (this.f152239a) {
            float fM169636e = m169636e(activity);
            if (fM169636e > 0.0f) {
                if (this.f152242d.contains(activity.getClass())) {
                    DisplayMetrics displayMetrics2 = resources.getDisplayMetrics();
                    displayMetrics2.density = this.f152240b;
                    displayMetrics2.densityDpi = this.f152241c;
                } else {
                    DisplayMetrics displayMetrics3 = resources.getDisplayMetrics();
                    float f11 = this.f152240b * fM169636e;
                    displayMetrics3.density = f11;
                    displayMetrics3.densityDpi = (int) (160.0f * f11);
                }
            }
        }
    }

    /* renamed from: i */
    public int m169640i(Context context, int px2) {
        float f11 = this.f152240b;
        if (f11 == 0.0f) {
            f11 = context.getApplicationContext().getResources().getDisplayMetrics().density;
        }
        return (int) Math.ceil(px2 / f11);
    }

    /* renamed from: j */
    public void m169641j(a callback) {
        this.f152243e = callback;
    }

    /* renamed from: k */
    public void m169642k(boolean isSupport) {
        this.f152239a = isSupport;
    }
}
