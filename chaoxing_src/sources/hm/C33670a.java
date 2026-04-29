package hm;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import p540e9.SharedPreferencesC32779b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hm.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C33670a {

    /* renamed from: b */
    public static final String f128750b = "studySettings";

    /* renamed from: a */
    public final Context f128751a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hm.a$a */
    public static class a {

        /* renamed from: c */
        public static volatile MutableLiveData<Boolean> f128752c;

        /* renamed from: a */
        public final String f128753a = "publicMode";

        /* renamed from: b */
        public final SharedPreferences f128754b;

        /* renamed from: a */
        public void m136193a(boolean mode) {
            this.f128754b.edit().putBoolean("publicMode", mode).apply();
            f128752c.postValue(Boolean.valueOf(m136194b()));
        }

        /* renamed from: b */
        public boolean m136194b() {
            return this.f128754b.getBoolean("publicMode", false);
        }

        /* renamed from: c */
        public LiveData<Boolean> m136195c() {
            return f128752c;
        }

        /* renamed from: d */
        public void m136196d() {
            this.f128754b.edit().remove("publicMode").apply();
            f128752c.postValue(Boolean.valueOf(m136194b()));
        }

        public a(Context context, String name) {
            this.f128754b = SharedPreferencesC32779b.m133260k(context, name);
            if (f128752c == null) {
                synchronized (a.class) {
                    try {
                        if (f128752c == null) {
                            f128752c = new MutableLiveData<>(Boolean.valueOf(m136194b()));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public static C33670a m136191b(@NonNull Context context) {
        return new C33670a(context);
    }

    /* renamed from: a */
    public a m136192a() {
        return new a(this.f128751a, f128750b);
    }

    public C33670a(Context context) {
        this.f128751a = context.getApplicationContext();
    }
}
