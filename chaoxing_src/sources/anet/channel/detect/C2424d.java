package anet.channel.detect;

import android.content.Context;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.RequestCb;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.entity.C2443a;
import anet.channel.entity.ConnType;
import anet.channel.request.Request;
import anet.channel.session.C2473b;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.HorseRaceStat;
import anet.channel.strategy.C2506l;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.utils.C2513d;
import anet.channel.util.ALog;
import anet.channel.util.AppLifecycle;
import anet.channel.util.C2526g;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpUrl;
import java.io.IOException;
import java.net.Socket;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.android.netutil.PingResponse;
import org.android.netutil.PingTask;
import org.json.JSONException;
import p180d2.C5694c;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.detect.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2424d {

    /* renamed from: a */
    TreeMap<String, C2506l.c> f1331a = new TreeMap<>();

    /* renamed from: b */
    private AtomicInteger f1332b = new AtomicInteger(1);

    /* renamed from: a */
    public void m1479a() {
        ALog.m1718e("anet.HorseRaceDetector", "network detect thread start", null, new Object[0]);
        while (true) {
            synchronized (this.f1331a) {
                try {
                    if (!AwcnConfig.isHorseRaceEnable()) {
                        this.f1331a.clear();
                        return;
                    }
                    Map.Entry<String, C2506l.c> entryPollFirstEntry = this.f1331a.pollFirstEntry();
                    if (entryPollFirstEntry == null) {
                        return;
                    }
                    try {
                        m1474a(entryPollFirstEntry.getValue());
                    } catch (Exception e10) {
                        ALog.m1717e("anet.HorseRaceDetector", "start hr task failed", null, e10, new Object[0]);
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: b */
    public void m1480b() {
        StrategyCenter.getInstance().registerListener(new C2425e(this));
        AppLifecycle.registerLifecycleListener(new C2426f(this));
    }

    /* renamed from: c */
    private void m1478c(String str, C2506l.e eVar) throws IOException {
        String str2 = "HR" + this.f1332b.getAndIncrement();
        ALog.m1719i("anet.HorseRaceDetector", "startTcpTask", str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, eVar.f1676a, IjkMediaPlayer.OnNativeInvokeListener.ARG_PORT, Integer.valueOf(eVar.f1677b.f1646a));
        HorseRaceStat horseRaceStat = new HorseRaceStat(str, eVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Socket socket = new Socket(eVar.f1676a, eVar.f1677b.f1646a);
            int i9 = eVar.f1677b.f1648c;
            if (i9 == 0) {
                i9 = 10000;
            }
            socket.setSoTimeout(i9);
            ALog.m1719i("anet.HorseRaceDetector", "socket connect success", str2, new Object[0]);
            horseRaceStat.connRet = 1;
            horseRaceStat.connTime = System.currentTimeMillis() - jCurrentTimeMillis;
            socket.close();
        } catch (IOException unused) {
            horseRaceStat.connTime = System.currentTimeMillis() - jCurrentTimeMillis;
            horseRaceStat.connErrorCode = -404;
        }
        AppMonitor.getInstance().commitStat(horseRaceStat);
    }

    /* renamed from: b */
    private void m1477b(String str, C2506l.e eVar) {
        ConnProtocol connProtocolValueOf = ConnProtocol.valueOf(eVar.f1677b);
        ConnType connTypeValueOf = ConnType.valueOf(connProtocolValueOf);
        if (connTypeValueOf == null) {
            return;
        }
        ALog.m1719i("anet.HorseRaceDetector", "startLongLinkTask", null, C5694c.f17705f, str, IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, eVar.f1676a, IjkMediaPlayer.OnNativeInvokeListener.ARG_PORT, Integer.valueOf(eVar.f1677b.f1646a), "protocol", connProtocolValueOf);
        String str2 = "HR" + this.f1332b.getAndIncrement();
        Context context = GlobalAppRuntimeInfo.getContext();
        StringBuilder sb = new StringBuilder();
        sb.append(connTypeValueOf.isSSL() ? "https://" : "http://");
        sb.append(str);
        TnetSpdySession tnetSpdySession = new TnetSpdySession(context, new C2443a(sb.toString(), str2, m1473a(connProtocolValueOf, eVar)));
        HorseRaceStat horseRaceStat = new HorseRaceStat(str, eVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        tnetSpdySession.registerEventcb(257, new C2428h(this, horseRaceStat, jCurrentTimeMillis, str2, eVar, tnetSpdySession));
        tnetSpdySession.connect();
        synchronized (horseRaceStat) {
            try {
                try {
                    int i9 = eVar.f1677b.f1648c;
                    if (i9 == 0) {
                        i9 = 10000;
                    }
                    horseRaceStat.wait(i9);
                    if (horseRaceStat.connTime == 0) {
                        horseRaceStat.connTime = System.currentTimeMillis() - jCurrentTimeMillis;
                    }
                    m1475a(eVar.f1676a, horseRaceStat);
                    AppMonitor.getInstance().commitStat(horseRaceStat);
                } catch (InterruptedException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        tnetSpdySession.close(false);
    }

    /* renamed from: a */
    private void m1474a(C2506l.c cVar) throws JSONException, IOException {
        C2506l.e[] eVarArr = cVar.f1667b;
        if (eVarArr == null || eVarArr.length == 0) {
            return;
        }
        String str = cVar.f1666a;
        int i9 = 0;
        while (true) {
            C2506l.e[] eVarArr2 = cVar.f1667b;
            if (i9 >= eVarArr2.length) {
                return;
            }
            C2506l.e eVar = eVarArr2[i9];
            String str2 = eVar.f1677b.f1647b;
            if (!str2.equalsIgnoreCase("http") && !str2.equalsIgnoreCase("https")) {
                if (!str2.equalsIgnoreCase(ConnType.HTTP2) && !str2.equalsIgnoreCase(ConnType.SPDY) && !str2.equalsIgnoreCase(ConnType.QUIC)) {
                    if (str2.equalsIgnoreCase("tcp")) {
                        m1478c(str, eVar);
                    }
                } else {
                    m1477b(str, eVar);
                }
            } else {
                m1476a(str, eVar);
            }
            i9++;
        }
    }

    /* renamed from: a */
    private void m1476a(String str, C2506l.e eVar) throws JSONException {
        HttpUrl httpUrl = HttpUrl.parse(eVar.f1677b.f1647b + HttpConstant.SCHEME_SPLIT + str + eVar.f1678c);
        if (httpUrl == null) {
            return;
        }
        ALog.m1719i("anet.HorseRaceDetector", "startShortLinkTask", null, "url", httpUrl);
        Request requestBuild = new Request.Builder().setUrl(httpUrl).addHeader("Connection", "close").setConnectTimeout(eVar.f1677b.f1648c).setReadTimeout(eVar.f1677b.f1649d).setRedirectEnable(false).setSslSocketFactory(new C2526g(str)).setSeq("HR" + this.f1332b.getAndIncrement()).build();
        requestBuild.setDnsOptimize(eVar.f1676a, eVar.f1677b.f1646a);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2473b.a aVarM1604a = C2473b.m1604a(requestBuild, (RequestCb) null);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        HorseRaceStat horseRaceStat = new HorseRaceStat(str, eVar);
        horseRaceStat.connTime = jCurrentTimeMillis2;
        int i9 = aVarM1604a.f1521a;
        if (i9 <= 0) {
            horseRaceStat.connErrorCode = i9;
        } else {
            horseRaceStat.connRet = 1;
            horseRaceStat.reqRet = aVarM1604a.f1521a == 200 ? 1 : 0;
            horseRaceStat.reqErrorCode = aVarM1604a.f1521a;
            horseRaceStat.reqTime = horseRaceStat.connTime;
        }
        m1475a(eVar.f1676a, horseRaceStat);
        AppMonitor.getInstance().commitStat(horseRaceStat);
    }

    /* renamed from: a */
    private static IConnStrategy m1473a(ConnProtocol connProtocol, C2506l.e eVar) {
        return new C2430j(eVar, connProtocol);
    }

    /* renamed from: a */
    private void m1475a(String str, HorseRaceStat horseRaceStat) {
        if (AwcnConfig.isPing6Enable() && C2513d.m1711b(str)) {
            try {
                PingResponse pingResponse = (PingResponse) new PingTask(str, 1000, 3, 0, 0).launch().get();
                if (pingResponse == null) {
                    return;
                }
                horseRaceStat.pingSuccessCount = pingResponse.getSuccessCnt();
                horseRaceStat.pingTimeoutCount = 3 - horseRaceStat.pingSuccessCount;
                horseRaceStat.localIP = pingResponse.getLocalIPStr();
            } catch (Throwable th) {
                ALog.m1717e("anet.HorseRaceDetector", "ping6 task fail.", null, th, new Object[0]);
            }
        }
    }
}
