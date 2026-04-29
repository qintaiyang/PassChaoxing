package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.taobao.accs.common.Constants;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31874af;
import com.xiaomi.push.service.C32170ax;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;
import p056c2.C3087b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.db */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31951db {

    /* renamed from: a */
    private static volatile C31951db f122270a;

    /* renamed from: a */
    private Context f122271a;

    /* renamed from: a */
    private final ConcurrentLinkedQueue<b> f122272a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.db$a */
    public class a extends b {
        public a() {
            super();
        }

        @Override // com.xiaomi.push.C31951db.b, com.xiaomi.push.C31874af.b
        /* renamed from: b */
        public void mo128605b() {
            C31951db.this.m129147b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.db$b */
    public class b extends C31874af.b {

        /* renamed from: a */
        long f122284a = System.currentTimeMillis();

        /* renamed from: a */
        public boolean mo129152a() {
            return true;
        }

        @Override // com.xiaomi.push.C31874af.b
        /* renamed from: b */
        public void mo128605b() {
        }

        public b() {
        }

        /* renamed from: b */
        public final boolean m129153b() {
            return System.currentTimeMillis() - this.f122284a > 172800000;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.db$c */
    public class c extends b {

        /* renamed from: a */
        int f122286a;

        /* renamed from: a */
        File f122288a;

        /* renamed from: a */
        String f122289a;

        /* renamed from: a */
        boolean f122290a;

        /* renamed from: b */
        String f122291b;

        /* renamed from: b */
        boolean f122292b;

        /* renamed from: c */
        private boolean m129154c() {
            int i11;
            int i12 = 0;
            SharedPreferences sharedPreferences = C31951db.this.f122271a.getSharedPreferences("log.timestamp", 0);
            String string = sharedPreferences.getString("log.requst", "");
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                JSONObject jSONObject = new JSONObject(string);
                jCurrentTimeMillis = jSONObject.getLong("time");
                i11 = jSONObject.getInt(Constants.KEY_TIMES);
            } catch (JSONException unused) {
                i11 = 0;
            }
            if (System.currentTimeMillis() - jCurrentTimeMillis >= 86400000) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                if (i11 > 10) {
                    return false;
                }
                i12 = i11;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("time", jCurrentTimeMillis);
                jSONObject2.put(Constants.KEY_TIMES, i12 + 1);
                sharedPreferences.edit().putString("log.requst", jSONObject2.toString()).commit();
            } catch (JSONException e11) {
                AbstractC31818b.m128239c("JSONException on put " + e11.getMessage());
            }
            return true;
        }

        public c(String str, String str2, File file, boolean z11) {
            super();
            this.f122289a = str;
            this.f122291b = str2;
            this.f122288a = file;
            this.f122292b = z11;
        }

        @Override // com.xiaomi.push.C31951db.b
        /* renamed from: a */
        public boolean mo129152a() {
            if (C31889au.m128684d(C31951db.this.f122271a)) {
                return true;
            }
            return this.f122292b && C31889au.m128680a(C31951db.this.f122271a);
        }

        @Override // com.xiaomi.push.C31951db.b, com.xiaomi.push.C31874af.b
        /* renamed from: b */
        public void mo128605b() {
            try {
                if (m129154c()) {
                    HashMap map = new HashMap();
                    map.put("uid", C32170ax.m130900a());
                    map.put("token", this.f122291b);
                    map.put(C3087b.f3580k, C31889au.m128670a(C31951db.this.f122271a));
                    C31889au.m128674a(this.f122289a, map, this.f122288a, "file");
                }
                this.f122290a = true;
            } catch (IOException unused) {
            }
        }

        @Override // com.xiaomi.push.C31874af.b
        /* renamed from: c */
        public void mo128606c() {
            if (!this.f122290a) {
                int i11 = this.f122286a + 1;
                this.f122286a = i11;
                if (i11 < 3) {
                    C31951db.this.f122272a.add(this);
                }
            }
            if (this.f122290a || this.f122286a >= 3) {
                this.f122288a.delete();
            }
            C31951db.this.m129144a((1 << this.f122286a) * 1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m129147b() {
        try {
            File file = new File(this.f122271a.getFilesDir() + "/.logcache");
            if (file.exists() && file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    file2.delete();
                }
            }
        } catch (NullPointerException unused) {
        }
    }

    /* renamed from: c */
    private void m129149c() {
        while (!this.f122272a.isEmpty()) {
            b bVarPeek = this.f122272a.peek();
            if (bVarPeek != null) {
                if (!bVarPeek.m129153b() && this.f122272a.size() <= 6) {
                    return;
                }
                AbstractC31818b.m128239c("remove Expired task");
                this.f122272a.remove(bVarPeek);
            }
        }
    }

    private C31951db(Context context) {
        ConcurrentLinkedQueue<b> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        this.f122272a = concurrentLinkedQueue;
        this.f122271a = context;
        concurrentLinkedQueue.add(new a());
        m129148b(0L);
    }

    /* renamed from: a */
    public static C31951db m129142a(Context context) {
        if (f122270a == null) {
            synchronized (C31951db.class) {
                try {
                    if (f122270a == null) {
                        f122270a = new C31951db(context);
                    }
                } finally {
                }
            }
        }
        f122270a.f122271a = context;
        return f122270a;
    }

    /* renamed from: b */
    private void m129148b(long j11) {
        if (this.f122272a.isEmpty()) {
            return;
        }
        C32028fy.m129787a(new C31874af.b() { // from class: com.xiaomi.push.db.2

            /* renamed from: a */
            C31874af.b f122281a;

            @Override // com.xiaomi.push.C31874af.b
            /* renamed from: b */
            public void mo128605b() {
                b bVar = (b) C31951db.this.f122272a.peek();
                if (bVar == null || !bVar.mo129152a()) {
                    return;
                }
                if (C31951db.this.f122272a.remove(bVar)) {
                    this.f122281a = bVar;
                }
                C31874af.b bVar2 = this.f122281a;
                if (bVar2 != null) {
                    bVar2.mo128605b();
                }
            }

            @Override // com.xiaomi.push.C31874af.b
            /* renamed from: c */
            public void mo128606c() {
                C31874af.b bVar = this.f122281a;
                if (bVar != null) {
                    bVar.mo128606c();
                }
            }
        }, j11);
    }

    /* renamed from: a */
    public void m129151a(final String str, final String str2, final Date date, final Date date2, final int i11, final boolean z11) {
        this.f122272a.add(new b() { // from class: com.xiaomi.push.db.1

            /* renamed from: a */
            File f122275a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.xiaomi.push.C31951db.b, com.xiaomi.push.C31874af.b
            /* renamed from: b */
            public void mo128605b() {
                try {
                    File file = new File(C31951db.this.f122271a.getFilesDir() + "/.logcache");
                    if (C32216v.m131247a(file)) {
                        file.mkdirs();
                        if (file.isDirectory()) {
                            C31950da c31950da = new C31950da();
                            c31950da.m129140a(i11);
                            this.f122275a = c31950da.m129139a(C31951db.this.f122271a, date, date2, file);
                        }
                    }
                } catch (NullPointerException unused) {
                }
            }

            @Override // com.xiaomi.push.C31874af.b
            /* renamed from: c */
            public void mo128606c() {
                File file = this.f122275a;
                if (file != null && file.exists()) {
                    C31951db.this.f122272a.add(C31951db.this.new c(str, str2, this.f122275a, z11));
                }
                C31951db.this.m129144a(0L);
            }
        });
        m129148b(0L);
    }

    /* renamed from: a */
    public void m129150a() {
        m129149c();
        m129144a(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m129144a(long j11) {
        b bVarPeek = this.f122272a.peek();
        if (bVarPeek == null || !bVarPeek.mo129152a()) {
            return;
        }
        m129148b(j11);
    }
}
