package anet.channel.session;

import android.content.Context;
import anet.channel.AwcnConfig;
import anet.channel.RequestCb;
import anet.channel.Session;
import anet.channel.entity.C2443a;
import anet.channel.entity.C2444b;
import anet.channel.entity.ConnType;
import anet.channel.request.C2465b;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.IConnStrategy;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.C2524e;
import anet.channel.util.C2526g;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpConstant;
import anet.channel.util.Utils;
import javax.net.ssl.SSLSocketFactory;
import p180d2.C5694c;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.session.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2475d extends Session {

    /* renamed from: w */
    private SSLSocketFactory f1527w;

    @Override // anet.channel.Session
    public void close() {
        notifyStatus(6, null);
    }

    @Override // anet.channel.Session
    public Runnable getRecvTimeOutRunnable() {
        return null;
    }

    @Override // anet.channel.Session
    public void close(boolean z9) {
        this.f1242t = false;
        close();
    }

    @Override // anet.channel.Session
    public void connect() {
        try {
            IConnStrategy iConnStrategy = this.f1233k;
            if (iConnStrategy != null && iConnStrategy.getIpSource() == 1) {
                notifyStatus(4, new C2444b(1));
                return;
            }
            Request.Builder redirectEnable = new Request.Builder().setUrl(this.f1225c).setSeq(this.f1238p).setConnectTimeout((int) (this.f1240r * Utils.getNetworkTimeFactor())).setReadTimeout((int) (this.f1241s * Utils.getNetworkTimeFactor())).setRedirectEnable(false);
            SSLSocketFactory sSLSocketFactory = this.f1527w;
            if (sSLSocketFactory != null) {
                redirectEnable.setSslSocketFactory(sSLSocketFactory);
            }
            if (this.f1235m) {
                redirectEnable.addHeader(HttpConstant.HOST, this.f1227e);
            }
            ALog.m1719i("awcn.HttpSession", "HttpSession connect", null, C5694c.f17705f, this.f1225c, IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, this.f1228f, IjkMediaPlayer.OnNativeInvokeListener.ARG_PORT, Integer.valueOf(this.f1229g));
            Request requestBuild = redirectEnable.build();
            requestBuild.setDnsOptimize(this.f1228f, this.f1229g);
            ThreadPoolExecutorFactory.submitPriorityTask(new RunnableC2476e(this, requestBuild), ThreadPoolExecutorFactory.Priority.LOW);
        } catch (Throwable th) {
            ALog.m1717e("awcn.HttpSession", "HTTP connect fail.", null, th, new Object[0]);
        }
    }

    @Override // anet.channel.Session
    public boolean isAvailable() {
        return this.f1236n == 4;
    }

    @Override // anet.channel.Session
    public Cancelable request(Request request, RequestCb requestCb) {
        C2465b c2465b = C2465b.NULL;
        Request.Builder builderNewBuilder = null;
        RequestStatistic requestStatistic = request != null ? request.f1456a : new RequestStatistic(this.f1226d, null);
        requestStatistic.setConnType(this.f1232j);
        if (requestStatistic.start == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            requestStatistic.reqStart = jCurrentTimeMillis;
            requestStatistic.start = jCurrentTimeMillis;
        }
        if (request == null || requestCb == null) {
            if (requestCb != null) {
                requestCb.onFinish(-102, ErrorConstant.getErrMsg(-102), requestStatistic);
            }
            return c2465b;
        }
        try {
            if (request.getSslSocketFactory() == null && this.f1527w != null) {
                builderNewBuilder = request.newBuilder().setSslSocketFactory(this.f1527w);
            }
            if (this.f1235m) {
                if (builderNewBuilder == null) {
                    builderNewBuilder = request.newBuilder();
                }
                builderNewBuilder.addHeader(HttpConstant.HOST, this.f1227e);
            }
            if (builderNewBuilder != null) {
                request = builderNewBuilder.build();
            }
            if (this.f1228f == null) {
                request.getHttpUrl().host();
            }
            request.setDnsOptimize(this.f1228f, this.f1229g);
            request.setUrlScheme(this.f1232j.isSSL());
            IConnStrategy iConnStrategy = this.f1233k;
            if (iConnStrategy != null) {
                request.f1456a.setIpInfo(iConnStrategy.getIpSource(), this.f1233k.getIpType());
            } else {
                request.f1456a.setIpInfo(1, 1);
            }
            request.f1456a.unit = this.f1234l;
            return new C2465b(ThreadPoolExecutorFactory.submitPriorityTask(new RunnableC2477f(this, request, requestCb, requestStatistic), C2524e.m1729a(request)), request.getSeq());
        } catch (Throwable th) {
            requestCb.onFinish(-101, ErrorConstant.formatMsg(-101, th.toString()), requestStatistic);
            return c2465b;
        }
    }

    public C2475d(Context context, C2443a c2443a) {
        ConnType connType;
        super(context, c2443a);
        if (this.f1233k == null) {
            String str = this.f1225c;
            if (str != null && str.startsWith("https")) {
                connType = ConnType.HTTPS;
            } else {
                connType = ConnType.HTTP;
            }
            this.f1232j = connType;
            return;
        }
        if (AwcnConfig.isHttpsSniEnable() && this.f1232j.equals(ConnType.HTTPS)) {
            this.f1527w = new C2526g(this.f1226d);
        }
    }
}
