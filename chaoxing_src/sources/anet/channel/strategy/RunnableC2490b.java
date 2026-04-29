package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.entity.ConnType;
import anet.channel.strategy.utils.C2512c;
import anet.channel.util.ALog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.LinkedList;
import p180d2.C5694c;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.strategy.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class RunnableC2490b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f1609a;

    /* renamed from: b */
    final /* synthetic */ C2489a f1610b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2490b(C2489a c2489a, String str) {
        this.f1610b = c2489a;
        this.f1609a = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059 A[Catch: Exception -> 0x0028, TryCatch #2 {Exception -> 0x0028, blocks: (B:3:0x0012, B:4:0x001c, B:12:0x003e, B:14:0x0044, B:16:0x004d, B:21:0x0071, B:23:0x0077, B:25:0x0088, B:29:0x0099, B:31:0x00c5, B:33:0x00f6, B:30:0x00a8, B:34:0x0117, B:35:0x0121, B:20:0x0059, B:11:0x002f), top: B:43:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077 A[Catch: Exception -> 0x0028, TryCatch #2 {Exception -> 0x0028, blocks: (B:3:0x0012, B:4:0x001c, B:12:0x003e, B:14:0x0044, B:16:0x004d, B:21:0x0071, B:23:0x0077, B:25:0x0088, B:29:0x0099, B:31:0x00c5, B:33:0x00f6, B:30:0x00a8, B:34:0x0117, B:35:0x0121, B:20:0x0059, B:11:0x002f), top: B:43:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0117 A[Catch: Exception -> 0x0028, TryCatch #2 {Exception -> 0x0028, blocks: (B:3:0x0012, B:4:0x001c, B:12:0x003e, B:14:0x0044, B:16:0x004d, B:21:0x0071, B:23:0x0077, B:25:0x0088, B:29:0x0099, B:31:0x00c5, B:33:0x00f6, B:30:0x00a8, B:34:0x0117, B:35:0x0121, B:20:0x0059, B:11:0x002f), top: B:43:0x0012 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws UnknownHostException {
        String strM1707a;
        String str;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            try {
                strM1707a = InetAddress.getByName(this.f1609a).getHostAddress();
                try {
                    ALog.m1719i("awcn.LocalDnsStrategy", "localDns", null, this.f1609a, strM1707a);
                } catch (UnknownHostException e10) {
                    e = e10;
                    ALog.m1718e("awcn.LocalDnsStrategy", "localDns", null, this.f1609a, e.getMessage());
                    if (!TextUtils.isEmpty(strM1707a)) {
                        strM1707a = C2512c.m1707a("174658", this.f1609a);
                        ALog.m1719i("awcn.LocalDnsStrategy", "httpDns", null, this.f1609a, strM1707a);
                        str = strM1707a;
                        if (!TextUtils.isEmpty(str)) {
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } catch (UnknownHostException e11) {
                e = e11;
                strM1707a = null;
            }
            if (!TextUtils.isEmpty(strM1707a) || "0.0.0.0".equals(strM1707a) || "127.0.0.1".equals(strM1707a)) {
                strM1707a = C2512c.m1707a("174658", this.f1609a);
                ALog.m1719i("awcn.LocalDnsStrategy", "httpDns", null, this.f1609a, strM1707a);
            }
            str = strM1707a;
        } catch (Exception unused) {
            if (ALog.isPrintLog(1)) {
                ALog.m1716d("awcn.LocalDnsStrategy", "resolve ip by dns failed", null, C5694c.f17705f, this.f1609a);
            }
        }
        if (!TextUtils.isEmpty(str)) {
            UnknownHostException unknownHostException = new UnknownHostException(this.f1609a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw unknownHostException;
        }
        LinkedList linkedList = new LinkedList();
        ConnProtocol connProtocol = StrategyTemplate.getInstance().getConnProtocol(this.f1609a);
        if (connProtocol != null) {
            linkedList.add(IPConnStrategy.m1632a(str, !this.f1610b.m1668a(connProtocol) ? 80 : 443, connProtocol, 0, 0, 1, 45000));
        } else {
            linkedList.add(IPConnStrategy.m1632a(str, 443, ConnProtocol.valueOf(ConnType.HTTP2, ConnType.RTT_0, ConnType.PK_OPEN), 0, 0, 1, 45000));
        }
        linkedList.add(IPConnStrategy.m1632a(str, 443, ConnProtocol.HTTPS, 0, 0, 0, 0));
        linkedList.add(IPConnStrategy.m1632a(str, 80, ConnProtocol.HTTP, 0, 0, 0, 0));
        this.f1610b.f1608a.put(this.f1609a, linkedList);
        if (ALog.isPrintLog(1)) {
            ALog.m1716d("awcn.LocalDnsStrategy", "resolve ip by dns", null, C5694c.f17705f, this.f1609a, IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, str, "list", linkedList);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
