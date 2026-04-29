package p1072x3;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: x3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41290e {

    /* renamed from: b */
    public static final String f150020b = "ManifestParser";

    /* renamed from: c */
    public static final String f150021c = "GlideModule";

    /* renamed from: a */
    public final Context f150022a;

    /* renamed from: c */
    public static void m167088c(Class<?> cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }

    /* renamed from: a */
    public List<InterfaceC41288c> m167089a() {
        if (Log.isLoggable(f150020b, 3)) {
            Log.d(f150020b, "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = this.f150022a.getPackageManager().getApplicationInfo(this.f150022a.getPackageName(), 128);
            if (applicationInfo.metaData != null) {
                if (Log.isLoggable(f150020b, 2)) {
                    Log.v(f150020b, "Got app info metadata: " + applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if (f150021c.equals(applicationInfo.metaData.get(str))) {
                        arrayList.add(m167087b(str));
                        if (Log.isLoggable(f150020b, 3)) {
                            Log.d(f150020b, "Loaded Glide module: " + str);
                        }
                    }
                }
                if (Log.isLoggable(f150020b, 3)) {
                    Log.d(f150020b, "Finished loading Glide modules");
                }
            } else if (Log.isLoggable(f150020b, 3)) {
                Log.d(f150020b, "Got null app info metadata");
                return arrayList;
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e11) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e11);
        }
    }

    public C41290e(Context context) {
        this.f150022a = context;
    }

    /* renamed from: b */
    public static InterfaceC41288c m167087b(String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName(str);
            Object objNewInstance = null;
            try {
                objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            } catch (IllegalAccessException e11) {
                m167088c(cls, e11);
            } catch (InstantiationException e12) {
                m167088c(cls, e12);
            } catch (NoSuchMethodException e13) {
                m167088c(cls, e13);
            } catch (InvocationTargetException e14) {
                m167088c(cls, e14);
            }
            if (objNewInstance instanceof InterfaceC41288c) {
                return (InterfaceC41288c) objNewInstance;
            }
            throw new RuntimeException("Expected instanceof GlideModule, but found: " + objNewInstance);
        } catch (ClassNotFoundException e15) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e15);
        }
    }
}
