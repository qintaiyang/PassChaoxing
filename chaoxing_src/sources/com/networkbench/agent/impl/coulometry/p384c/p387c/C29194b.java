package com.networkbench.agent.impl.coulometry.p384c.p387c;

import android.app.usage.NetworkStats;
import android.app.usage.NetworkStatsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.annotation.RequiresApi;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29705p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.c.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29194b implements InterfaceC29193a {

    /* renamed from: a */
    int f110127a = -1;

    /* renamed from: b */
    NetworkStatsManager f110128b;

    /* renamed from: c */
    NetworkStats f110129c;

    /* renamed from: d */
    NetworkStats f110130d;

    /* renamed from: e */
    private long f110131e;

    /* renamed from: f */
    private long f110132f;

    @Override // com.networkbench.agent.impl.coulometry.p384c.p387c.InterfaceC29193a
    @RequiresApi(api = 23)
    /* renamed from: a */
    public void mo117220a() {
        this.f110131e = m117222a(0) + m117222a(1);
        C29245h.m117499z("TrafficHook  this.allData : " + this.f110131e);
    }

    @Override // com.networkbench.agent.impl.coulometry.p384c.p387c.InterfaceC29193a
    @RequiresApi(api = 23)
    /* renamed from: b */
    public long mo117221b() {
        long jM117222a = m117222a(0) + m117222a(1);
        long j11 = jM117222a - this.f110131e;
        this.f110131e = jM117222a;
        return j11;
    }

    @RequiresApi(api = 23)
    public C29194b() {
        m117223a(C29705p.m119822v().m119833K());
        this.f110131e = 0L;
    }

    @RequiresApi(api = 23)
    /* renamed from: a */
    private long m117222a(int i11) {
        long txBytes;
        NetworkStats networkStatsQuerySummary;
        long rxBytes = 0;
        try {
            NetworkStatsManager networkStatsManagerM117228a = C29198f.m117228a(C29705p.m119822v().m119833K().getSystemService("netstats"));
            C29207o.m117237a();
            NetworkStats.Bucket bucketM117236a = C29206n.m117236a();
            try {
                networkStatsQuerySummary = networkStatsManagerM117228a.querySummary(i11, null, 0L, 9223372036854775806L);
                txBytes = 0;
                while (networkStatsQuerySummary != null) {
                    try {
                        if (!networkStatsQuerySummary.hasNextBucket()) {
                            break;
                        }
                        networkStatsQuerySummary.getNextBucket(bucketM117236a);
                        if (this.f110127a == bucketM117236a.getUid()) {
                            rxBytes += bucketM117236a.getRxBytes();
                            txBytes += bucketM117236a.getTxBytes();
                        }
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable unused2) {
                networkStatsQuerySummary = null;
                txBytes = 0;
            }
            if (networkStatsQuerySummary != null) {
                networkStatsQuerySummary.close();
            }
        } catch (Throwable unused3) {
            txBytes = 0;
        }
        this.f110132f = System.currentTimeMillis();
        return (rxBytes + txBytes) / 1024;
    }

    /* renamed from: a */
    private void m117223a(Context context) {
        if (this.f110127a == -1) {
            try {
                PackageInfo packageInfo = context.getApplicationContext().getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 128);
                if (packageInfo != null) {
                    this.f110127a = packageInfo.applicationInfo.uid;
                }
            } catch (Throwable th2) {
                C29245h.m117499z("TrafficHighData getUuid has an error : " + th2.getMessage());
            }
        }
    }
}
