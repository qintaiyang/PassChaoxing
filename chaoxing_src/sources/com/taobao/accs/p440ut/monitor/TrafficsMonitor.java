package com.taobao.accs.p440ut.monitor;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.Dimension;
import anet.channel.statist.Measure;
import anet.channel.statist.Monitor;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.p439b.C30179a;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.UtilityImpl;
import com.tencent.connect.common.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.android.agoo.common.AgooConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TrafficsMonitor {

    /* renamed from: d */
    private Context f115106d;

    /* renamed from: a */
    private Map<String, List<C30245a>> f115103a = new HashMap();

    /* renamed from: b */
    private Map<String, String> f115104b = new HashMap<String, String>() { // from class: com.taobao.accs.ut.monitor.TrafficsMonitor.1
        {
            put("im", "512");
            put("motu", "513");
            put("acds", "514");
            put(GlobalClientInfo.AGOO_SERVICE_ID, "515");
            put(AgooConstants.AGOO_SERVICE_AGOOACK, "515");
            put("agooTokenReport", "515");
            put("accsSelf", Constants.DEFAULT_UIN);
        }
    };

    /* renamed from: c */
    private int f115105c = 0;

    /* renamed from: e */
    private String f115107e = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Monitor(module = "NetworkSDK", monitorPoint = "TrafficStats")
    public static class StatTrafficMonitor extends BaseMonitor {

        @Dimension
        public String bizId;

        @Dimension
        public String date;

        @Dimension
        public String host;

        @Dimension
        public boolean isBackground;

        @Dimension
        public String serviceId;

        @Measure
        public long size;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.taobao.accs.ut.monitor.TrafficsMonitor$a */
    public static class C30245a {

        /* renamed from: a */
        String f115109a;

        /* renamed from: b */
        String f115110b;

        /* renamed from: c */
        String f115111c;

        /* renamed from: d */
        boolean f115112d;

        /* renamed from: e */
        String f115113e;

        /* renamed from: f */
        long f115114f;

        public C30245a(String str, boolean z11, String str2, long j11) {
            this.f115111c = str;
            this.f115112d = z11;
            this.f115113e = str2;
            this.f115114f = j11;
        }

        public String toString() {
            return "date:" + this.f115109a + " bizId:" + this.f115110b + " serviceId:" + this.f115111c + " host:" + this.f115113e + " isBackground:" + this.f115112d + " size:" + this.f115114f;
        }

        public C30245a(String str, String str2, String str3, boolean z11, String str4, long j11) {
            this.f115109a = str;
            this.f115110b = str2;
            this.f115111c = str3;
            this.f115112d = z11;
            this.f115113e = str4;
            this.f115114f = j11;
        }
    }

    /* renamed from: a */
    public void m122464a(C30245a c30245a) {
        String str;
        if (c30245a == null || c30245a.f115113e == null || c30245a.f115114f <= 0) {
            return;
        }
        c30245a.f115111c = TextUtils.isEmpty(c30245a.f115111c) ? "accsSelf" : c30245a.f115111c;
        synchronized (this.f115103a) {
            try {
                String str2 = this.f115104b.get(c30245a.f115111c);
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                c30245a.f115110b = str2;
                ALog.isPrintLog(ALog.Level.D);
                List<C30245a> arrayList = this.f115103a.get(str2);
                if (arrayList != null) {
                    Iterator<C30245a> it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            arrayList.add(c30245a);
                            break;
                        }
                        C30245a next = it.next();
                        if (next.f115112d == c30245a.f115112d && (str = next.f115113e) != null && str.equals(c30245a.f115113e)) {
                            next.f115114f += c30245a.f115114f;
                            break;
                        }
                    }
                } else {
                    arrayList = new ArrayList<>();
                    arrayList.add(c30245a);
                }
                this.f115103a.put(str2, arrayList);
                int i11 = this.f115105c + 1;
                this.f115105c = i11;
                if (i11 >= 10) {
                    m122461b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    private void m122461b() {
        String str;
        boolean z11;
        synchronized (this.f115103a) {
            try {
                String strM122480a = UtilityImpl.m122480a(System.currentTimeMillis());
                if (TextUtils.isEmpty(this.f115107e) || this.f115107e.equals(strM122480a)) {
                    str = strM122480a;
                    z11 = false;
                } else {
                    str = this.f115107e;
                    z11 = true;
                }
                Iterator<String> it = this.f115103a.keySet().iterator();
                while (it.hasNext()) {
                    for (C30245a c30245a : this.f115103a.get(it.next())) {
                        if (c30245a != null) {
                            C30179a c30179aM122235a = C30179a.m122235a(this.f115106d);
                            String str2 = c30245a.f115113e;
                            String str3 = c30245a.f115111c;
                            c30179aM122235a.m122240a(str2, str3, this.f115104b.get(str3), c30245a.f115112d, c30245a.f115114f, str);
                        }
                    }
                }
                ALog.Level level = ALog.Level.D;
                if (ALog.isPrintLog(level)) {
                    ALog.m122465d("TrafficsMonitor", "savetoDay:" + str + " saveTraffics" + this.f115103a.toString(), new Object[0]);
                }
                if (z11) {
                    this.f115103a.clear();
                    m122462c();
                } else if (ALog.isPrintLog(level)) {
                    ALog.m122465d("TrafficsMonitor", "no need commit lastsaveDay:" + this.f115107e + " currday:" + strM122480a, new Object[0]);
                }
                this.f115107e = strM122480a;
                this.f115105c = 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    private void m122462c() {
        List<C30245a> listM122238a = C30179a.m122235a(this.f115106d).m122238a(false);
        if (listM122238a == null) {
            return;
        }
        try {
            for (C30245a c30245a : listM122238a) {
                if (c30245a != null) {
                    StatTrafficMonitor statTrafficMonitor = new StatTrafficMonitor();
                    statTrafficMonitor.bizId = c30245a.f115110b;
                    statTrafficMonitor.date = c30245a.f115109a;
                    statTrafficMonitor.host = c30245a.f115113e;
                    statTrafficMonitor.isBackground = c30245a.f115112d;
                    statTrafficMonitor.size = c30245a.f115114f;
                    AppMonitor.getInstance().commitStat(statTrafficMonitor);
                }
            }
            C30179a.m122235a(this.f115106d).m122239a();
        } catch (Throwable th2) {
            ALog.m122467e("", th2.toString(), new Object[0]);
            th2.printStackTrace();
        }
    }

    public TrafficsMonitor(Context context) {
        this.f115106d = context;
    }

    /* renamed from: a */
    public void m122463a() {
        try {
            synchronized (this.f115103a) {
                this.f115103a.clear();
            }
            List<C30245a> listM122238a = C30179a.m122235a(this.f115106d).m122238a(true);
            if (listM122238a == null) {
                return;
            }
            Iterator<C30245a> it = listM122238a.iterator();
            while (it.hasNext()) {
                m122464a(it.next());
            }
        } catch (Exception e11) {
            ALog.m122471w("TrafficsMonitor", e11.toString(), new Object[0]);
        }
    }
}
