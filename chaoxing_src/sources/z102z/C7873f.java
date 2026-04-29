package z102z;

import android.content.Context;
import android.content.SharedPreferences;
import com.iflytek.cloud.msc.util.FileUtil;
import com.iflytek.cloud.msc.util.log.DebugLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z102z.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7873f {

    /* renamed from: c */
    public static C7873f f24565c;

    /* renamed from: a */
    public SharedPreferences f24566a;

    /* renamed from: b */
    public Context f24567b;

    /* renamed from: d */
    public static C7873f m25989d(Context context) {
        if (f24565c == null && context != null) {
            m25990f(context);
        }
        return f24565c;
    }

    /* renamed from: f */
    public static synchronized C7873f m25990f(Context context) {
        try {
            if (f24565c == null) {
                f24565c = new C7873f(context);
            }
            FileUtil.getUserPath(context);
            C7876i.m26013d(context);
        } catch (Throwable th) {
            throw th;
        }
        return f24565c;
    }

    /* renamed from: a */
    public int m25991a(String str, int i9) {
        return this.f24566a.getInt(str, i9);
    }

    /* renamed from: b */
    public long m25992b(String str, long j9) {
        return this.f24566a.getLong(str, j9);
    }

    /* renamed from: c */
    public String m25993c(String str, String str2) {
        return this.f24566a.getString(str, str2);
    }

    /* renamed from: e */
    public void m25994e(String str) {
        try {
            this.f24566a.edit().remove(str).commit();
        } catch (Exception e10) {
            DebugLog.LogE("remove data from preference has exception:" + e10.getMessage());
        }
    }

    /* renamed from: g */
    public void m25995g(String str, int i9) {
        SharedPreferences.Editor editorEdit = this.f24566a.edit();
        editorEdit.putInt(str, i9);
        editorEdit.commit();
    }

    /* renamed from: h */
    public void m25996h(String str, long j9) {
        SharedPreferences.Editor editorEdit = this.f24566a.edit();
        editorEdit.putLong(str, j9);
        editorEdit.commit();
    }

    /* renamed from: i */
    public void m25997i(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f24566a.edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }

    public C7873f(Context context) {
        this.f24566a = null;
        this.f24567b = context;
        this.f24566a = context.getSharedPreferences("com.iflytek.msc", 0);
    }
}
