package p391x3;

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
public final class C7749e {

    /* renamed from: b */
    public static final String f23798b = "ManifestParser";

    /* renamed from: c */
    public static final String f23799c = "GlideModule";

    /* renamed from: a */
    public final Context f23800a;

    /* renamed from: c */
    public static void m25376c(Class<?> cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }

    /* renamed from: a */
    public List<InterfaceC7747c> m25377a() {
        if (Log.isLoggable(f23798b, 3)) {
            Log.d(f23798b, "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = this.f23800a.getPackageManager().getApplicationInfo(this.f23800a.getPackageName(), 128);
            if (applicationInfo.metaData != null) {
                if (Log.isLoggable(f23798b, 2)) {
                    Log.v(f23798b, "Got app info metadata: " + applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if (f23799c.equals(applicationInfo.metaData.get(str))) {
                        arrayList.add(m25375b(str));
                        if (Log.isLoggable(f23798b, 3)) {
                            Log.d(f23798b, "Loaded Glide module: " + str);
                        }
                    }
                }
                if (Log.isLoggable(f23798b, 3)) {
                    Log.d(f23798b, "Finished loading Glide modules");
                }
            } else if (Log.isLoggable(f23798b, 3)) {
                Log.d(f23798b, "Got null app info metadata");
                return arrayList;
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e10) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e10);
        }
    }

    public C7749e(Context context) {
        this.f23800a = context;
    }

    /* renamed from: b */
    public static InterfaceC7747c m25375b(String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName(str);
            Object objNewInstance = null;
            try {
                objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            } catch (IllegalAccessException e10) {
                m25376c(cls, e10);
            } catch (InstantiationException e11) {
                m25376c(cls, e11);
            } catch (NoSuchMethodException e12) {
                m25376c(cls, e12);
            } catch (InvocationTargetException e13) {
                m25376c(cls, e13);
            }
            if (objNewInstance instanceof InterfaceC7747c) {
                return (InterfaceC7747c) objNewInstance;
            }
            throw new RuntimeException("Expected instanceof GlideModule, but found: " + objNewInstance);
        } catch (ClassNotFoundException e14) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e14);
        }
    }
}
