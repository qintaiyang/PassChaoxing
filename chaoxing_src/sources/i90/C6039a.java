package i90;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i90.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6039a {

    /* renamed from: b */
    public static final String f18764b = "com.kbeanie.multipicker.preferences";

    /* renamed from: c */
    public static final String f18765c = "folder_name";

    /* renamed from: d */
    public static final String f18766d = "key_debug";

    /* renamed from: a */
    public SharedPreferences f18767a;

    /* renamed from: a */
    public String m20341a() {
        return this.f18767a.getString(f18765c, null);
    }

    /* renamed from: b */
    public boolean m20342b() {
        return this.f18767a.getBoolean(f18766d, false);
    }

    /* renamed from: c */
    public void m20343c(boolean z9) {
        this.f18767a.edit().putBoolean(f18766d, z9).apply();
    }

    /* renamed from: d */
    public void m20344d(String str) {
        this.f18767a.edit().putString(f18765c, str).apply();
    }

    public C6039a(Context context) {
        this.f18767a = context.getSharedPreferences(f18764b, 0);
    }
}
