package com.efs.sdk.base.core.p281b;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.efs.sdk.base.core.config.GlobalInfoManager;
import com.efs.sdk.base.core.config.remote.C25520b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p285d.C25530f;
import com.efs.sdk.base.core.util.C25535a;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.concurrent.C25542a;
import com.efs.sdk.base.newsharedpreferences.SharedPreferencesUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.efs.sdk.base.core.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HandlerC25494c extends Handler {

    /* renamed from: a */
    private static final Map<String, Long> f97107a = new HashMap<String, Long>() { // from class: com.efs.sdk.base.core.b.c.1
        {
            put("flow_5min", 300000L);
            put("flow_hour", 3600000L);
            put("flow_day", 86400000L);
        }
    };

    /* renamed from: b */
    private static final Map<String, Long> f97108b = new HashMap<String, Long>() { // from class: com.efs.sdk.base.core.b.c.2
        {
            put("flow_5min", 1048576L);
            put("flow_hour", 1048576L);
            put("flow_day", 2097152L);
        }
    };

    /* renamed from: c */
    private Map<String, AtomicInteger> f97109c;

    /* renamed from: d */
    private volatile SharedPreferences f97110d;

    /* renamed from: e */
    private volatile SharedPreferences.Editor f97111e;

    /* renamed from: f */
    private Context f97112f;

    /* renamed from: g */
    private String f97113g;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.base.core.b.c$a */
    public static class a {

        /* renamed from: a */
        private static final HandlerC25494c f97114a = new HandlerC25494c(0);
    }

    public /* synthetic */ HandlerC25494c(byte b11) {
        this();
    }

    /* renamed from: a */
    public static HandlerC25494c m104260a() {
        return a.f97114a;
    }

    private HandlerC25494c() {
        super(C25542a.f97280a.getLooper());
        this.f97109c = new ConcurrentHashMap(5);
        this.f97112f = ControllerCenter.getGlobalEnvStruct().mAppContext;
        this.f97113g = ControllerCenter.getGlobalEnvStruct().getAppid();
        m104264b();
        File fileM104374c = C25535a.m104374c(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (fileM104374c.exists()) {
            FileUtil.delete(fileM104374c);
        }
    }

    /* renamed from: c */
    private void m104265c() {
        if (this.f97110d == null) {
            synchronized (HandlerC25494c.class) {
                try {
                    if (this.f97110d == null) {
                        this.f97110d = SharedPreferencesUtils.getSharedPreferences(this.f97112f, this.f97113g.toLowerCase() + "_flow");
                    }
                } finally {
                }
            }
        }
        if (this.f97111e == null) {
            synchronized (HandlerC25494c.class) {
                try {
                    if (this.f97111e == null) {
                        this.f97111e = this.f97110d.edit();
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: a */
    public final boolean m104266a(@NonNull String str, long j11) {
        String netStatus = GlobalInfoManager.getInstance().getNetStatus();
        boolean z11 = true;
        for (Map.Entry<String, Long> entry : f97107a.entrySet()) {
            String str2 = str;
            long j12 = j11;
            boolean zM104263a = m104263a(entry.getKey(), entry.getValue().longValue(), str2, netStatus, j12);
            if (!zM104263a) {
                return zM104263a;
            }
            z11 = zM104263a;
            str = str2;
            j11 = j12;
        }
        return z11;
    }

    /* renamed from: b */
    private void m104264b() {
        try {
            m104265c();
        } catch (Throwable th2) {
            Log.m104356e("efs.flow", "init sharedpreferences error", th2);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(@NonNull Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        super.handleMessage(message);
        int i11 = message.what;
        if (i11 != 0) {
            if (i11 != 1) {
                Log.m104367w("efs.flow", "flow stat listener not support action '" + message.what + "'");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            String strValueOf = String.valueOf(message.obj);
            long j11 = message.arg1;
            m104264b();
            if (this.f97110d == null) {
                Log.m104367w("efs.flow", "sharedpreferences is null, cann't get last refresh timestamp");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (this.f97111e == null) {
                Log.m104367w("efs.flow", "sharedpreferences editor is null, cann't refresh timestamp");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            String strConcat = "curr_time_".concat(strValueOf);
            if (Math.abs(System.currentTimeMillis() - this.f97110d.getLong(strConcat, System.currentTimeMillis())) >= j11) {
                for (String str : this.f97110d.getAll().keySet()) {
                    if (str.startsWith(strValueOf)) {
                        this.f97111e.putLong(str, 0L);
                    }
                }
                this.f97111e.putLong(strConcat, System.currentTimeMillis());
                this.f97111e.apply();
                this.f97109c.clear();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        m104264b();
        if (this.f97110d == null) {
            Log.m104367w("efs.flow", "sharedpreferences is null, cann't get last flow stat");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        if (this.f97111e == null) {
            Log.m104367w("efs.flow", "sharedpreferences editor is null, cann't refresh flow stat");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        String strValueOf2 = String.valueOf(message.obj);
        long j12 = message.arg1;
        String netStatus = GlobalInfoManager.getInstance().getNetStatus();
        for (String str2 : f97107a.keySet()) {
            String strConcat2 = "curr_time_".concat(String.valueOf(str2));
            if (!this.f97110d.contains(strConcat2)) {
                this.f97111e.putLong(strConcat2, System.currentTimeMillis());
            }
            for (String str3 : m104261a(str2, strValueOf2, netStatus)) {
                this.f97111e.putLong(str3, this.f97110d.getLong(str3, 0L) + j12);
            }
        }
        this.f97111e.apply();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: a */
    private boolean m104263a(@NonNull String str, long j11, @NonNull String str2, @NonNull String str3, long j12) {
        m104264b();
        if (this.f97110d == null) {
            Log.m104367w("efs.flow", "sharedpreferences is null, cann't get last flow stat");
            return false;
        }
        List<String> listM104261a = m104261a(str, str2, str3);
        Map<String, String> mapM104325c = C25520b.m104308a().m104325c();
        for (String str4 : listM104261a) {
            if (Math.abs(System.currentTimeMillis() - this.f97110d.getLong("curr_time_".concat(String.valueOf(str)), System.currentTimeMillis())) > j11) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = str;
                messageObtain.arg1 = Long.valueOf(j11).intValue();
                sendMessage(messageObtain);
            }
            long jM104259a = m104259a(mapM104325c, str, str4);
            long j13 = this.f97110d.getLong(str4, 0L);
            if (j13 + j12 > jM104259a) {
                Log.m104359i("efs.flow", "flow limit, key: " + str4 + ", max: " + jM104259a + ", now: " + j13 + ", size: " + j12);
                m104262a(str4);
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private void m104262a(String str) {
        if (!this.f97109c.containsKey(str) || this.f97109c.get(str) == null || this.f97109c.get(str).get() <= 10) {
            C25530f.a.f97237a.m104345a(C25520b.m104308a().f97192d.mConfigVersion, str);
            if (str.equals("flow_day")) {
                C25530f.a.f97237a.m104344a(C25520b.m104308a().f97192d.mConfigVersion);
            }
            if (!this.f97109c.containsKey(str)) {
                this.f97109c.put(str, new AtomicInteger());
            }
            this.f97109c.get(str).incrementAndGet();
        }
    }

    /* renamed from: a */
    private static long m104259a(Map<String, String> map, @NonNull String str, @NonNull String str2) {
        long jLongValue = f97108b.get(str).longValue();
        if (map != null && map.containsKey(str2) && !TextUtils.isEmpty(map.get(str2))) {
            try {
                return Long.parseLong(map.get(str2));
            } catch (Throwable th2) {
                Log.m104368w("efs.flow", "get max flow error", th2);
            }
        }
        return jLongValue;
    }

    /* renamed from: a */
    private static List<String> m104261a(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str + "_" + str2);
        }
        if (!TextUtils.isEmpty(str3) && !"unknown".equalsIgnoreCase(str3)) {
            arrayList.add(str + "_" + str3);
        }
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            arrayList.add(str + "_" + str2 + "_" + str3);
        }
        return arrayList;
    }
}
