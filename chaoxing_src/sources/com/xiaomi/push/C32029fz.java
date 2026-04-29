package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.analytics.pro.C30836f;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31874af;
import com.xiaomi.push.providers.C32104a;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.xiaomi.push.fz */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32029fz {

    /* renamed from: a */
    private static C31874af f122848a = new C31874af(true);

    /* renamed from: a */
    private static volatile int f122846a = -1;

    /* renamed from: a */
    private static long f122847a = System.currentTimeMillis();

    /* renamed from: a */
    private static final Object f122850a = new Object();

    /* renamed from: a */
    private static List<a> f122852a = Collections.synchronizedList(new ArrayList());

    /* renamed from: a */
    private static String f122851a = "";

    /* renamed from: a */
    private static C32104a f122849a = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.fz$a */
    public static class a {

        /* renamed from: a */
        public int f122854a;

        /* renamed from: a */
        public long f122855a;

        /* renamed from: a */
        public String f122856a;

        /* renamed from: b */
        public int f122857b;

        /* renamed from: b */
        public long f122858b;

        /* renamed from: b */
        public String f122859b;

        /* renamed from: a */
        public boolean m129804a(a aVar) {
            return TextUtils.equals(aVar.f122856a, this.f122856a) && TextUtils.equals(aVar.f122859b, this.f122859b) && aVar.f122854a == this.f122854a && aVar.f122857b == this.f122857b && Math.abs(aVar.f122855a - this.f122855a) <= 5000;
        }

        public a(String str, long j11, int i11, int i12, String str2, long j12) {
            this.f122856a = str;
            this.f122855a = j11;
            this.f122854a = i11;
            this.f122857b = i12;
            this.f122859b = str2;
            this.f122858b = j12;
        }
    }

    /* renamed from: b */
    private static int m129802b(Context context) {
        C31890av c31890avM128665a = C31889au.m128665a();
        if (c31890avM128665a == null) {
            return -1;
        }
        return c31890avM128665a.m128692a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m129803b(Context context, List<a> list) {
        try {
            synchronized (C32104a.f123816a) {
                try {
                    SQLiteDatabase writableDatabase = m129792a(context).getWritableDatabase();
                    writableDatabase.beginTransaction();
                    try {
                        for (a aVar : list) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("package_name", aVar.f122856a);
                            contentValues.put("message_ts", Long.valueOf(aVar.f122855a));
                            contentValues.put(C30777bt.f117943T, Integer.valueOf(aVar.f122854a));
                            contentValues.put("bytes", Long.valueOf(aVar.f122858b));
                            contentValues.put("rcv", Integer.valueOf(aVar.f122857b));
                            contentValues.put(Constants.KEY_IMSI, aVar.f122859b);
                            NBSSQLiteInstrumentation.insert(writableDatabase, C30836f.f118313F, null, contentValues);
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th2) {
                        writableDatabase.endTransaction();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            AbstractC31818b.m128231a(th4);
        }
    }

    /* renamed from: a */
    public static void m129796a(Context context) {
        f122846a = m129802b(context);
    }

    /* renamed from: a */
    public static int m129789a(Context context) {
        if (f122846a == -1) {
            f122846a = m129802b(context);
        }
        return f122846a;
    }

    /* renamed from: a */
    private static synchronized String m129794a(Context context) {
        if (!TextUtils.isEmpty(f122851a)) {
            return f122851a;
        }
        return "";
    }

    /* renamed from: a */
    public static synchronized void m129801a(String str) {
        if (!C32097j.m130572d() && !TextUtils.isEmpty(str)) {
            f122851a = str;
        }
    }

    /* renamed from: a */
    public static void m129798a(Context context, String str, long j11, boolean z11, boolean z12, long j12) {
        m129797a(context, str, m129791a(m129789a(context), j11, z11, j12, z12), z11, j12);
    }

    /* renamed from: a */
    private static void m129797a(final Context context, String str, long j11, boolean z11, long j12) {
        int iM129789a;
        boolean zIsEmpty;
        if (context == null || TextUtils.isEmpty(str) || !"com.xiaomi.xmsf".equals(context.getPackageName()) || "com.xiaomi.xmsf".equals(str) || -1 == (iM129789a = m129789a(context))) {
            return;
        }
        synchronized (f122850a) {
            try {
                zIsEmpty = f122852a.isEmpty();
                m129800a(new a(str, j12, iM129789a, z11 ? 1 : 0, iM129789a == 0 ? m129794a(context) : "", j11));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (zIsEmpty) {
            f122848a.m128601a(new C31874af.b() { // from class: com.xiaomi.push.fz.1
                @Override // com.xiaomi.push.C31874af.b
                /* renamed from: b */
                public void mo128605b() {
                    ArrayList arrayList;
                    synchronized (C32029fz.f122850a) {
                        arrayList = new ArrayList(C32029fz.f122852a);
                        C32029fz.f122852a.clear();
                    }
                    C32029fz.m129803b(context, arrayList);
                }
            }, 5000L);
        }
    }

    /* renamed from: a */
    private static long m129791a(int i11, long j11, boolean z11, long j12, boolean z12) {
        if (z11 && z12) {
            long j13 = f122847a;
            f122847a = j12;
            if (j12 - j13 > 30000 && j11 > 1024) {
                return j11 * 2;
            }
        }
        return (j11 * (i11 == 0 ? 13 : 11)) / 10;
    }

    /* renamed from: a */
    private static C32104a m129792a(Context context) {
        C32104a c32104a = f122849a;
        if (c32104a != null) {
            return c32104a;
        }
        C32104a c32104a2 = new C32104a(context);
        f122849a = c32104a2;
        return c32104a2;
    }

    /* renamed from: a */
    public static int m129790a(String str) {
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes().length;
        }
    }

    /* renamed from: a */
    private static void m129800a(a aVar) {
        for (a aVar2 : f122852a) {
            if (aVar2.m129804a(aVar)) {
                aVar2.f122858b += aVar.f122858b;
                return;
            }
        }
        f122852a.add(aVar);
    }
}
