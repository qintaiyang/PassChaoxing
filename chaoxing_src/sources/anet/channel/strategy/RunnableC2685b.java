package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.entity.ConnType;
import anet.channel.strategy.utils.C2707c;
import anet.channel.util.ALog;
import com.danikula.videocache.C25467i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.LinkedList;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.strategy.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2685b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f2339a;

    /* renamed from: b */
    final /* synthetic */ C2684a f2340b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2685b(C2684a c2684a, String str) {
        this.f2340b = c2684a;
        this.f2339a = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059 A[Catch: Exception -> 0x0028, TryCatch #2 {Exception -> 0x0028, blocks: (B:3:0x0012, B:4:0x001c, B:12:0x003e, B:14:0x0044, B:16:0x004d, B:21:0x0071, B:23:0x0077, B:25:0x0088, B:29:0x0099, B:31:0x00c5, B:33:0x00f6, B:30:0x00a8, B:34:0x0117, B:35:0x0121, B:20:0x0059, B:11:0x002f), top: B:43:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077 A[Catch: Exception -> 0x0028, TryCatch #2 {Exception -> 0x0028, blocks: (B:3:0x0012, B:4:0x001c, B:12:0x003e, B:14:0x0044, B:16:0x004d, B:21:0x0071, B:23:0x0077, B:25:0x0088, B:29:0x0099, B:31:0x00c5, B:33:0x00f6, B:30:0x00a8, B:34:0x0117, B:35:0x0121, B:20:0x0059, B:11:0x002f), top: B:43:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0117 A[Catch: Exception -> 0x0028, TryCatch #2 {Exception -> 0x0028, blocks: (B:3:0x0012, B:4:0x001c, B:12:0x003e, B:14:0x0044, B:16:0x004d, B:21:0x0071, B:23:0x0077, B:25:0x0088, B:29:0x0099, B:31:0x00c5, B:33:0x00f6, B:30:0x00a8, B:34:0x0117, B:35:0x0121, B:20:0x0059, B:11:0x002f), top: B:43:0x0012 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws UnknownHostException {
        String strM2643a;
        String str;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            try {
                strM2643a = InetAddress.getByName(this.f2339a).getHostAddress();
                try {
                    ALog.m2655i("awcn.LocalDnsStrategy", "localDns", null, this.f2339a, strM2643a);
                } catch (UnknownHostException e11) {
                    e = e11;
                    ALog.m2654e("awcn.LocalDnsStrategy", "localDns", null, this.f2339a, e.getMessage());
                    if (!TextUtils.isEmpty(strM2643a)) {
                        strM2643a = C2707c.m2643a("174658", this.f2339a);
                        ALog.m2655i("awcn.LocalDnsStrategy", "httpDns", null, this.f2339a, strM2643a);
                        str = strM2643a;
                        if (!TextUtils.isEmpty(str)) {
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } catch (UnknownHostException e12) {
                e = e12;
                strM2643a = null;
            }
            if (!TextUtils.isEmpty(strM2643a) || "0.0.0.0".equals(strM2643a) || C25467i.f97028i.equals(strM2643a)) {
                strM2643a = C2707c.m2643a("174658", this.f2339a);
                ALog.m2655i("awcn.LocalDnsStrategy", "httpDns", null, this.f2339a, strM2643a);
            }
            str = strM2643a;
        } catch (Exception unused) {
            if (ALog.isPrintLog(1)) {
                ALog.m2652d("awcn.LocalDnsStrategy", "resolve ip by dns failed", null, "host", this.f2339a);
            }
        }
        if (!TextUtils.isEmpty(str)) {
            UnknownHostException unknownHostException = new UnknownHostException(this.f2339a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw unknownHostException;
        }
        LinkedList linkedList = new LinkedList();
        ConnProtocol connProtocol = StrategyTemplate.getInstance().getConnProtocol(this.f2339a);
        if (connProtocol != null) {
            linkedList.add(IPConnStrategy.m2568a(str, !this.f2340b.m2604a(connProtocol) ? 80 : 443, connProtocol, 0, 0, 1, 45000));
        } else {
            linkedList.add(IPConnStrategy.m2568a(str, 443, ConnProtocol.valueOf(ConnType.HTTP2, ConnType.RTT_0, "open"), 0, 0, 1, 45000));
        }
        linkedList.add(IPConnStrategy.m2568a(str, 443, ConnProtocol.HTTPS, 0, 0, 0, 0));
        linkedList.add(IPConnStrategy.m2568a(str, 80, ConnProtocol.HTTP, 0, 0, 0, 0));
        this.f2340b.f2338a.put(this.f2339a, linkedList);
        if (ALog.isPrintLog(1)) {
            ALog.m2652d("awcn.LocalDnsStrategy", "resolve ip by dns", null, "host", this.f2339a, IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, str, "list", linkedList);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
