package p1096xr;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xr.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41468i {

    /* renamed from: a */
    public static final String f150785a = "oaid";

    /* renamed from: b */
    public static final String f150786b = "cert_online_info";

    /* renamed from: c */
    public static b f150787c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xr.i$a */
    public static class a implements b {
        @Override // p1096xr.C41468i.b
        /* renamed from: b */
        public int mo167856b(Context context, String str) {
            try {
                return context.getSharedPreferences(b.f150788a, 0).getInt(str, 0);
            } catch (Throwable th2) {
                th2.printStackTrace();
                return 0;
            }
        }

        @Override // p1096xr.C41468i.b
        /* renamed from: a */
        public String mo167855a(Context context, String str) {
            try {
                return context.getSharedPreferences(b.f150788a, 0).getString(str, "");
            } catch (Throwable th2) {
                th2.printStackTrace();
                return "";
            }
        }

        @Override // p1096xr.C41468i.b
        /* renamed from: c */
        public void mo167857c(Context context, String str, Object obj) {
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(b.f150788a, 0).edit();
                if (obj instanceof String) {
                    editorEdit.putString(str, (String) obj).apply();
                } else if (obj instanceof Long) {
                    editorEdit.putLong(str, ((Long) obj).longValue()).apply();
                } else if (obj instanceof Integer) {
                    editorEdit.putInt(str, ((Integer) obj).intValue()).apply();
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }

        @Override // p1096xr.C41468i.b
        /* renamed from: d */
        public long mo167858d(Context context, String str) {
            try {
                return context.getSharedPreferences(b.f150788a, 0).getLong(str, 0L);
            } catch (Throwable th2) {
                th2.printStackTrace();
                return 0L;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xr.i$b */
    public interface b {

        /* renamed from: a */
        public static final String f150788a = "cx_sp_oaid";

        /* renamed from: a */
        String mo167855a(Context context, String str);

        /* renamed from: b */
        int mo167856b(Context context, String str);

        /* renamed from: c */
        void mo167857c(Context context, String str, Object obj);

        /* renamed from: d */
        long mo167858d(Context context, String str);
    }

    /* renamed from: a */
    public static String m167850a(Context context) {
        return f150787c.mo167855a(context, f150786b);
    }

    /* renamed from: b */
    public static String m167851b(Context context) {
        return f150787c.mo167855a(context, f150785a);
    }

    /* renamed from: c */
    public static void m167852c(b bVar) {
        f150787c = bVar;
    }

    /* renamed from: d */
    public static void m167853d(Context context, String str) {
        f150787c.mo167857c(context, f150786b, str);
    }

    /* renamed from: e */
    public static void m167854e(Context context, String str) {
        f150787c.mo167857c(context, f150785a, str);
    }
}
