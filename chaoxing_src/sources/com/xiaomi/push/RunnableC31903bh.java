package com.xiaomi.push;

import android.app.NotificationChannel;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.C1083i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.push.service.C32145a;
import com.xiaomi.push.service.C32152af;
import com.xiaomi.push.service.C32172az;
import com.xiaomi.push.service.C32175ba;
import com.xiaomi.push.service.C32185f;
import com.xiaomi.push.service.C32203q;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;
import org.joda.time.DateTimeConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.xiaomi.push.bh */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC31903bh implements Runnable {
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: a */
    public static void m128786a(Context context) {
        if (context == null || !"com.xiaomi.xmsf".equals(context.getPackageName())) {
            return;
        }
        a aVar = new a(context);
        if (aVar.m128793a()) {
            new Thread(new RunnableC31903bh()).start();
            aVar.m128792a();
        }
    }

    private RunnableC31903bh() {
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x01a4  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        C31899bd c31899bd;
        C31899bd c31899bd2;
        String str;
        String str2;
        C31899bd c31899bd3;
        Iterator<Map.Entry<String, ?>> it;
        C31902bg c31902bg;
        C31901bf c31901bf;
        List<NotificationChannel> listM130772a;
        String str3;
        C31901bf c31901bf2;
        C31901bf c31901bf3;
        C31902bg c31902bg2;
        String str4 = "mipush_";
        String str5 = "com.xiaomi.xmsf";
        NBSRunnableInstrumentation.preRunMethod(this);
        final Context contextM130596a = C32106r.m130596a();
        if (contextM130596a != null) {
            C31899bd c31899bd4 = new C31899bd();
            C31898bc c31898bc = new C31898bc(50L, 1000L);
            try {
                Map<String, ?> all = C32106r.m130596a().getSharedPreferences("pref_registered_pkg_names", 0).getAll();
                if (all == null || all.isEmpty()) {
                    c31899bd = c31899bd4;
                } else {
                    c31899bd4.m128779a(all.keySet().contains("com.xiaomi.xmsf") ? r10.size() - 1 : r10.size());
                    C31902bg c31902bg3 = new C31902bg();
                    c31902bg3.put("c", c31899bd4.m128777a());
                    Set<Map.Entry<String, ?>> setEntrySet = all.entrySet();
                    C31901bf c31901bf4 = new C31901bf();
                    Iterator<Map.Entry<String, ?>> it2 = setEntrySet.iterator();
                    C31902bg c31902bg4 = c31902bg3;
                    C31901bf c31901bf5 = c31901bf4;
                    while (it2.hasNext()) {
                        Map.Entry<String, ?> next = it2.next();
                        final String key = next.getKey();
                        String str6 = (String) next.getValue();
                        if (!TextUtils.isEmpty(key)) {
                            try {
                                if (str5.equals(key) || TextUtils.isEmpty(str6)) {
                                    str = str4;
                                    str2 = str5;
                                    c31899bd3 = c31899bd4;
                                    it = it2;
                                    c31902bg2 = c31902bg4;
                                    c31901bf3 = c31901bf5;
                                } else {
                                    C31902bg c31902bg5 = new C31902bg();
                                    c31902bg5.put("a", str6);
                                    c31902bg5.put("s", (String) c31898bc.m128772a(new Callable<String>() { // from class: com.xiaomi.push.bh.1
                                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                        /* renamed from: a */
                                        public String m128789a() {
                                            return String.valueOf(C32145a.m130700a(contextM130596a, key));
                                        }

                                        @Override // java.util.concurrent.Callable
                                        public /* synthetic */ String call() {
                                            NBSRunnableInstrumentation.preRunMethod(this);
                                            String strM128789a = m128789a();
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                            return strM128789a;
                                        }
                                    }));
                                    if (Build.VERSION.SDK_INT < 26 || (listM130772a = C32152af.m130756a(contextM130596a, key).m130772a()) == null || listM130772a.isEmpty()) {
                                        str = str4;
                                        str2 = str5;
                                        c31899bd3 = c31899bd4;
                                        it = it2;
                                        c31902bg = c31902bg4;
                                        c31901bf = c31901bf5;
                                    } else {
                                        C31901bf c31901bf6 = new C31901bf();
                                        str2 = str5;
                                        it = it2;
                                        c31902bg = c31902bg4;
                                        c31899bd4.m128781b(listM130772a.size());
                                        Iterator<NotificationChannel> it3 = listM130772a.iterator();
                                        while (it3.hasNext()) {
                                            final NotificationChannel notificationChannelM1572a = C1083i.m1572a(it3.next());
                                            String id2 = notificationChannelM1572a.getId();
                                            C31902bg c31902bg6 = new C31902bg();
                                            Iterator<NotificationChannel> it4 = it3;
                                            c31899bd2 = c31899bd4;
                                            if (id2.startsWith(str4)) {
                                                c31901bf2 = c31901bf5;
                                                try {
                                                    StringBuilder sb2 = new StringBuilder();
                                                    sb2.append(str4);
                                                    sb2.append(key);
                                                    str3 = str4;
                                                    sb2.append("_");
                                                    String strReplace = id2.replace(sb2.toString(), "");
                                                    c31902bg6.put("t", 1);
                                                    c31902bg6.put("c", strReplace);
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    c31899bd = c31899bd2;
                                                    m128788a(c31899bd, c31898bc, e);
                                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                                }
                                            } else {
                                                str3 = str4;
                                                c31901bf2 = c31901bf5;
                                                if (id2.startsWith("mipush|")) {
                                                    String strReplace2 = id2.replace("mipush|" + key + "|", "");
                                                    c31902bg6.put("t", 2);
                                                    c31902bg6.put("c", strReplace2);
                                                }
                                            }
                                            c31902bg6.put("s", (String) c31898bc.m128772a(new Callable() { // from class: com.xiaomi.push.bh.2
                                                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                                /* renamed from: a */
                                                public String m128790a() {
                                                    return String.valueOf(C32185f.m130965a(contextM130596a, key, notificationChannelM1572a));
                                                }

                                                @Override // java.util.concurrent.Callable
                                                public /* synthetic */ Object call() {
                                                    NBSRunnableInstrumentation.preRunMethod(this);
                                                    String strM128790a = m128790a();
                                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                                    return strM128790a;
                                                }
                                            }));
                                            c31901bf6.put(c31902bg6);
                                            c31901bf5 = c31901bf2;
                                            it3 = it4;
                                            c31899bd4 = c31899bd2;
                                            str4 = str3;
                                        }
                                        str = str4;
                                        c31899bd3 = c31899bd4;
                                        c31902bg5.put("c", c31901bf6);
                                        c31901bf = c31901bf5;
                                    }
                                    c31901bf.put(c31902bg5);
                                    C31902bg c31902bg7 = c31902bg;
                                    c31902bg7.put("d", c31901bf);
                                    c31902bg2 = c31902bg7;
                                    c31901bf3 = c31901bf;
                                }
                            } catch (Exception e12) {
                                e = e12;
                                c31899bd2 = c31899bd4;
                            }
                        }
                        if (c31902bg2.mo128785a() > 30720) {
                            c31899bd3.m128778a();
                            c31899bd = c31899bd3;
                            try {
                                c31899bd.m128783c(c31902bg2.mo128785a());
                                m128787a(contextM130596a, c31902bg2, c31899bd);
                                C31902bg c31902bg8 = new C31902bg();
                                c31902bg8.put("c", c31899bd.m128777a());
                                c31902bg2 = c31902bg8;
                                c31901bf3 = new C31901bf();
                            } catch (Exception e13) {
                                e = e13;
                            }
                        } else {
                            c31899bd = c31899bd3;
                        }
                        c31899bd4 = c31899bd;
                        str5 = str2;
                        it2 = it;
                        str4 = str;
                        c31902bg4 = c31902bg2;
                        c31901bf5 = c31901bf3;
                    }
                    c31899bd = c31899bd4;
                    if (c31901bf5.length() > 0) {
                        c31899bd.m128778a();
                        c31899bd.m128783c(c31902bg4.mo128785a());
                        m128787a(contextM130596a, c31902bg4, c31899bd);
                    }
                }
                e = null;
            } catch (Exception e14) {
                e = e14;
                c31899bd = c31899bd4;
            }
            m128788a(c31899bd, c31898bc, e);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.bh$a */
    public static class a {

        /* renamed from: a */
        public SharedPreferences f122052a;

        /* renamed from: a */
        private final String f122053a = "dc_job_result_time_26";

        public a(Context context) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
            this.f122052a = sharedPreferences;
            long j11 = sharedPreferences.getLong("dc_job_result_time_26", 0L);
            if (j11 <= 0 || j11 - System.currentTimeMillis() > 259200000) {
                this.f122052a.edit().putLong("dc_job_result_time_26", m128791a()).apply();
            }
        }

        /* renamed from: a */
        private long m128791a() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Random random = new Random(jCurrentTimeMillis);
            return (((jCurrentTimeMillis / 86400000) + 1) * 86400000) + (random.nextInt(3) * DateTimeConstants.MILLIS_PER_DAY) + random.nextInt(46800000);
        }

        /* renamed from: a */
        public boolean m128793a() {
            return System.currentTimeMillis() - this.f122052a.getLong("dc_job_result_time_26", 0L) > 0;
        }

        private a() {
        }

        /* renamed from: a */
        public void m128792a() {
            long j11 = this.f122052a.getLong("dc_job_result_time_26", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis() - j11;
            if (jCurrentTimeMillis >= 0) {
                this.f122052a.edit().putLong("dc_job_result_time_26", j11 + (((jCurrentTimeMillis / 259200000) + 1) * 259200000)).apply();
            }
        }
    }

    /* renamed from: a */
    private void m128788a(C31899bd c31899bd, C31898bc c31898bc, Exception exc) {
        HashMap map = new HashMap();
        String strM131099a = C32203q.m131099a(C32106r.m130596a());
        if (!TextUtils.isEmpty(strM131099a)) {
            map.put("uuid", strM131099a);
        }
        map.put("appCount", Long.valueOf(c31899bd.m128777a()));
        map.put("channels", Long.valueOf(c31899bd.m128780b()));
        map.put("packCount", Long.valueOf(c31899bd.m128782c()));
        map.put("totalSize", Long.valueOf(c31899bd.m128784d()));
        map.put("isBatch", Integer.valueOf(c31899bd.m128776a()));
        map.put("maxCallTime", Long.valueOf(c31898bc.m128771a()));
        map.put("minCallTime", Long.valueOf(c31898bc.m128773b()));
        map.put("callAvg", Long.valueOf(c31898bc.m128774c()));
        map.put("duration", Long.valueOf(c31898bc.m128775d()));
        if (exc != null) {
            map.put("exception", exc.toString());
        }
        C31984eh.m129478a().mo129477a("app_switch_upload", map);
    }

    /* renamed from: a */
    private void m128787a(Context context, C31902bg c31902bg, C31899bd c31899bd) {
        C32040gj c32040gj = new C32040gj();
        c32040gj.m129881d("category_app_channel_info");
        c32040gj.m129877c("app_channel_info");
        c32040gj.m129873b(c31902bg.toString());
        c32040gj.m129864a(false);
        c32040gj.m129861a(1L);
        c32040gj.m129862a("xmsf_channel");
        c32040gj.m129872b(System.currentTimeMillis());
        c32040gj.m129889g("com.xiaomi.xmsf");
        c32040gj.m129884e("com.xiaomi.xmsf");
        c32040gj.m129887f(C32172az.m130922a());
        C32175ba.m130935a(context, c32040gj);
    }
}
