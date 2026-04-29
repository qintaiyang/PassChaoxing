package z102z;

import android.content.Context;
import android.content.SharedPreferences;
import com.iflytek.cloud.msc.util.FileUtil;
import com.iflytek.cloud.msc.util.log.DebugLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z102z.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41833f {

    /* renamed from: c */
    public static C41833f f151839c;

    /* renamed from: a */
    public SharedPreferences f151840a;

    /* renamed from: b */
    public Context f151841b;

    /* renamed from: d */
    public static C41833f m169177d(Context context) {
        if (f151839c == null && context != null) {
            m169178f(context);
        }
        return f151839c;
    }

    /* renamed from: f */
    public static synchronized C41833f m169178f(Context context) {
        try {
            if (f151839c == null) {
                f151839c = new C41833f(context);
            }
            FileUtil.getUserPath(context);
            C41836i.m169201d(context);
        } catch (Throwable th2) {
            throw th2;
        }
        return f151839c;
    }

    /* renamed from: a */
    public int m169179a(String str, int i11) {
        return this.f151840a.getInt(str, i11);
    }

    /* renamed from: b */
    public long m169180b(String str, long j11) {
        return this.f151840a.getLong(str, j11);
    }

    /* renamed from: c */
    public String m169181c(String str, String str2) {
        return this.f151840a.getString(str, str2);
    }

    /* renamed from: e */
    public void m169182e(String str) {
        try {
            this.f151840a.edit().remove(str).commit();
        } catch (Exception e11) {
            DebugLog.LogE("remove data from preference has exception:" + e11.getMessage());
        }
    }

    /* renamed from: g */
    public void m169183g(String str, int i11) {
        SharedPreferences.Editor editorEdit = this.f151840a.edit();
        editorEdit.putInt(str, i11);
        editorEdit.commit();
    }

    /* renamed from: h */
    public void m169184h(String str, long j11) {
        SharedPreferences.Editor editorEdit = this.f151840a.edit();
        editorEdit.putLong(str, j11);
        editorEdit.commit();
    }

    /* renamed from: i */
    public void m169185i(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f151840a.edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }

    public C41833f(Context context) {
        this.f151840a = null;
        this.f151841b = context;
        this.f151840a = context.getSharedPreferences("com.iflytek.msc", 0);
    }
}
