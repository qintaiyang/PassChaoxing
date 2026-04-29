package anet.channel.detect;

import android.content.Context;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.RequestCb;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.entity.C2638a;
import anet.channel.entity.ConnType;
import anet.channel.request.Request;
import anet.channel.session.C2668b;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.HorseRaceStat;
import anet.channel.strategy.C2701l;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.utils.C2708d;
import anet.channel.util.ALog;
import anet.channel.util.AppLifecycle;
import anet.channel.util.C2721g;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpUrl;
import com.chaoxing.mobile.resource.ResSubjectFragment;
import java.io.IOException;
import java.net.Socket;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.android.netutil.PingResponse;
import org.android.netutil.PingTask;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.detect.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2619d {

    /* renamed from: a */
    TreeMap<String, C2701l.c> f2061a = new TreeMap<>();

    /* renamed from: b */
    private AtomicInteger f2062b = new AtomicInteger(1);

    /* renamed from: a */
    public void m2415a() {
        ALog.m2654e("anet.HorseRaceDetector", "network detect thread start", null, new Object[0]);
        while (true) {
            synchronized (this.f2061a) {
                try {
                    if (!AwcnConfig.isHorseRaceEnable()) {
                        this.f2061a.clear();
                        return;
                    }
                    Map.Entry<String, C2701l.c> entryPollFirstEntry = this.f2061a.pollFirstEntry();
                    if (entryPollFirstEntry == null) {
                        return;
                    }
                    try {
                        m2410a(entryPollFirstEntry.getValue());
                    } catch (Exception e11) {
                        ALog.m2653e("anet.HorseRaceDetector", "start hr task failed", null, e11, new Object[0]);
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: b */
    public void m2416b() {
        StrategyCenter.getInstance().registerListener(new C2620e(this));
        AppLifecycle.registerLifecycleListener(new C2621f(this));
    }

    /* renamed from: c */
    private void m2414c(String str, C2701l.e eVar) throws IOException {
        String str2 = "HR" + this.f2062b.getAndIncrement();
        ALog.m2655i("anet.HorseRaceDetector", "startTcpTask", str2, IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, eVar.f2406a, "port", Integer.valueOf(eVar.f2407b.f2376a));
        HorseRaceStat horseRaceStat = new HorseRaceStat(str, eVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Socket socket = new Socket(eVar.f2406a, eVar.f2407b.f2376a);
            int i11 = eVar.f2407b.f2378c;
            if (i11 == 0) {
                i11 = 10000;
            }
            socket.setSoTimeout(i11);
            ALog.m2655i("anet.HorseRaceDetector", "socket connect success", str2, new Object[0]);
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
    private void m2413b(String str, C2701l.e eVar) {
        ConnProtocol connProtocolValueOf = ConnProtocol.valueOf(eVar.f2407b);
        ConnType connTypeValueOf = ConnType.valueOf(connProtocolValueOf);
        if (connTypeValueOf == null) {
            return;
        }
        ALog.m2655i("anet.HorseRaceDetector", "startLongLinkTask", null, "host", str, IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, eVar.f2406a, "port", Integer.valueOf(eVar.f2407b.f2376a), ResSubjectFragment.f76710J, connProtocolValueOf);
        String str2 = "HR" + this.f2062b.getAndIncrement();
        Context context = GlobalAppRuntimeInfo.getContext();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(connTypeValueOf.isSSL() ? "https://" : "http://");
        sb2.append(str);
        TnetSpdySession tnetSpdySession = new TnetSpdySession(context, new C2638a(sb2.toString(), str2, m2409a(connProtocolValueOf, eVar)));
        HorseRaceStat horseRaceStat = new HorseRaceStat(str, eVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        tnetSpdySession.registerEventcb(257, new C2623h(this, horseRaceStat, jCurrentTimeMillis, str2, eVar, tnetSpdySession));
        tnetSpdySession.connect();
        synchronized (horseRaceStat) {
            try {
                try {
                    int i11 = eVar.f2407b.f2378c;
                    if (i11 == 0) {
                        i11 = 10000;
                    }
                    horseRaceStat.wait(i11);
                    if (horseRaceStat.connTime == 0) {
                        horseRaceStat.connTime = System.currentTimeMillis() - jCurrentTimeMillis;
                    }
                    m2411a(eVar.f2406a, horseRaceStat);
                    AppMonitor.getInstance().commitStat(horseRaceStat);
                } catch (InterruptedException unused) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        tnetSpdySession.close(false);
    }

    /* renamed from: a */
    private void m2410a(C2701l.c cVar) throws IOException {
        C2701l.e[] eVarArr = cVar.f2397b;
        if (eVarArr == null || eVarArr.length == 0) {
            return;
        }
        String str = cVar.f2396a;
        int i11 = 0;
        while (true) {
            C2701l.e[] eVarArr2 = cVar.f2397b;
            if (i11 >= eVarArr2.length) {
                return;
            }
            C2701l.e eVar = eVarArr2[i11];
            String str2 = eVar.f2407b.f2377b;
            if (!str2.equalsIgnoreCase("http") && !str2.equalsIgnoreCase("https")) {
                if (!str2.equalsIgnoreCase(ConnType.HTTP2) && !str2.equalsIgnoreCase(ConnType.SPDY) && !str2.equalsIgnoreCase(ConnType.QUIC)) {
                    if (str2.equalsIgnoreCase("tcp")) {
                        m2414c(str, eVar);
                    }
                } else {
                    m2413b(str, eVar);
                }
            } else {
                m2412a(str, eVar);
            }
            i11++;
        }
    }

    /* renamed from: a */
    private void m2412a(String str, C2701l.e eVar) {
        HttpUrl httpUrl = HttpUrl.parse(eVar.f2407b.f2377b + HttpConstant.SCHEME_SPLIT + str + eVar.f2408c);
        if (httpUrl == null) {
            return;
        }
        ALog.m2655i("anet.HorseRaceDetector", "startShortLinkTask", null, "url", httpUrl);
        Request requestBuild = new Request.Builder().setUrl(httpUrl).addHeader("Connection", "close").setConnectTimeout(eVar.f2407b.f2378c).setReadTimeout(eVar.f2407b.f2379d).setRedirectEnable(false).setSslSocketFactory(new C2721g(str)).setSeq("HR" + this.f2062b.getAndIncrement()).build();
        requestBuild.setDnsOptimize(eVar.f2406a, eVar.f2407b.f2376a);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2668b.a aVarM2540a = C2668b.m2540a(requestBuild, (RequestCb) null);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        HorseRaceStat horseRaceStat = new HorseRaceStat(str, eVar);
        horseRaceStat.connTime = jCurrentTimeMillis2;
        int i11 = aVarM2540a.f2251a;
        if (i11 <= 0) {
            horseRaceStat.connErrorCode = i11;
        } else {
            horseRaceStat.connRet = 1;
            horseRaceStat.reqRet = aVarM2540a.f2251a == 200 ? 1 : 0;
            horseRaceStat.reqErrorCode = aVarM2540a.f2251a;
            horseRaceStat.reqTime = horseRaceStat.connTime;
        }
        m2411a(eVar.f2406a, horseRaceStat);
        AppMonitor.getInstance().commitStat(horseRaceStat);
    }

    /* renamed from: a */
    private static IConnStrategy m2409a(ConnProtocol connProtocol, C2701l.e eVar) {
        return new C2625j(eVar, connProtocol);
    }

    /* renamed from: a */
    private void m2411a(String str, HorseRaceStat horseRaceStat) {
        if (AwcnConfig.isPing6Enable() && C2708d.m2647b(str)) {
            try {
                PingResponse pingResponse = (PingResponse) new PingTask(str, 1000, 3, 0, 0).launch().get();
                if (pingResponse == null) {
                    return;
                }
                horseRaceStat.pingSuccessCount = pingResponse.getSuccessCnt();
                horseRaceStat.pingTimeoutCount = 3 - horseRaceStat.pingSuccessCount;
                horseRaceStat.localIP = pingResponse.getLocalIPStr();
            } catch (Throwable th2) {
                ALog.m2653e("anet.HorseRaceDetector", "ping6 task fail.", null, th2, new Object[0]);
            }
        }
    }
}
