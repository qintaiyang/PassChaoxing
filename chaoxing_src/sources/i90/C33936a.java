package i90;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i90.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C33936a {

    /* renamed from: b */
    public static final String f129380b = "com.kbeanie.multipicker.preferences";

    /* renamed from: c */
    public static final String f129381c = "folder_name";

    /* renamed from: d */
    public static final String f129382d = "key_debug";

    /* renamed from: a */
    public SharedPreferences f129383a;

    /* renamed from: a */
    public String m137068a() {
        return this.f129383a.getString(f129381c, null);
    }

    /* renamed from: b */
    public boolean m137069b() {
        return this.f129383a.getBoolean(f129382d, false);
    }

    /* renamed from: c */
    public void m137070c(boolean z11) {
        this.f129383a.edit().putBoolean(f129382d, z11).apply();
    }

    /* renamed from: d */
    public void m137071d(String str) {
        this.f129383a.edit().putString(f129381c, str).apply();
    }

    public C33936a(Context context) {
        this.f129383a = context.getSharedPreferences(f129380b, 0);
    }
}
