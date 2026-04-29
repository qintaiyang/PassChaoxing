package anet.channel.detect;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.MtuDetectStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.util.ALog;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.android.netutil.PingEntry;
import org.android.netutil.PingResponse;
import org.android.netutil.PingTask;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.detect.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2431k {

    /* renamed from: a */
    private static HashMap<String, Long> f1345a = new HashMap<>();

    /* renamed from: a */
    public void m1484a() {
        NetworkStatusHelper.addStatusChangeListener(new C2432l(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1483a(String str) throws ExecutionException, InterruptedException {
        PingResponse pingResponse;
        if (!AwcnConfig.isNetworkDetectEnable()) {
            ALog.m1719i("anet.MTUDetector", "network detect closed.", null, new Object[0]);
            return;
        }
        ALog.m1719i("anet.MTUDetector", "mtuDetectTask start", null, new Object[0]);
        SpdyAgent.getInstance(GlobalAppRuntimeInfo.getContext(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l9 = f1345a.get(str);
        if (l9 == null || jCurrentTimeMillis >= l9.longValue()) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext());
            long j9 = defaultSharedPreferences.getLong("sp_mtu_" + str, 0L);
            if (jCurrentTimeMillis < j9) {
                f1345a.put(str, Long.valueOf(j9));
                ALog.m1719i("anet.MTUDetector", "mtuDetectTask in period of validity", null, new Object[0]);
                return;
            }
            List<IConnStrategy> connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost("guide-acs.m.taobao.com");
            String ip = (connStrategyListByHost == null || connStrategyListByHost.isEmpty()) ? null : connStrategyListByHost.get(0).getIp();
            if (TextUtils.isEmpty(ip)) {
                return;
            }
            Future futureLaunch = new PingTask(ip, 1000, 3, 0, 0).launch();
            Future<PingResponse> futureLaunch2 = new PingTask(ip, 1000, 3, 1172, 0).launch();
            Future<PingResponse> futureLaunch3 = new PingTask(ip, 1000, 3, 1272, 0).launch();
            Future<PingResponse> futureLaunch4 = new PingTask(ip, 1000, 3, 1372, 0).launch();
            Future<PingResponse> futureLaunch5 = new PingTask(ip, 1000, 3, 1432, 0).launch();
            try {
                pingResponse = (PingResponse) futureLaunch.get();
            } catch (Exception unused) {
                pingResponse = null;
            }
            if (pingResponse == null) {
                return;
            }
            if (pingResponse.getSuccessCnt() < 2) {
                ALog.m1718e("anet.MTUDetector", "MTU detect preTask error", null, "errCode", Integer.valueOf(pingResponse.getErrcode()), "successCount", Integer.valueOf(pingResponse.getSuccessCnt()));
                return;
            }
            m1481a(1200, futureLaunch2);
            m1481a(1300, futureLaunch3);
            m1481a(1400, futureLaunch4);
            m1481a(1460, futureLaunch5);
            long j10 = jCurrentTimeMillis + 432000000;
            f1345a.put(str, Long.valueOf(j10));
            defaultSharedPreferences.edit().putLong("sp_mtu_" + str, j10).apply();
        }
    }

    /* renamed from: a */
    private void m1481a(int i9, Future<PingResponse> future) throws ExecutionException, InterruptedException {
        PingResponse pingResponse;
        try {
            pingResponse = future.get();
        } catch (Exception unused) {
            pingResponse = null;
        }
        if (pingResponse == null) {
            return;
        }
        int successCnt = pingResponse.getSuccessCnt();
        int i10 = 3 - successCnt;
        StringBuilder sb = new StringBuilder();
        PingEntry[] results = pingResponse.getResults();
        int length = results.length;
        for (int i11 = 0; i11 < length; i11++) {
            sb.append(results[i11].rtt);
            if (i11 != length - 1) {
                sb.append(",");
            }
        }
        ALog.m1719i("anet.MTUDetector", "MTU detect result", null, "mtu", Integer.valueOf(i9), "successCount", Integer.valueOf(successCnt), "timeoutCount", Integer.valueOf(i10));
        MtuDetectStat mtuDetectStat = new MtuDetectStat();
        mtuDetectStat.mtu = i9;
        mtuDetectStat.pingSuccessCount = successCnt;
        mtuDetectStat.pingTimeoutCount = i10;
        mtuDetectStat.rtt = sb.toString();
        mtuDetectStat.errCode = pingResponse.getErrcode();
        AppMonitor.getInstance().commitStat(mtuDetectStat);
    }
}
