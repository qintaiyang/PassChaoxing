package anet.channel.session;

import android.content.Context;
import anet.channel.AwcnConfig;
import anet.channel.RequestCb;
import anet.channel.Session;
import anet.channel.entity.C2638a;
import anet.channel.entity.C2639b;
import anet.channel.entity.ConnType;
import anet.channel.request.C2660b;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.IConnStrategy;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.C2719e;
import anet.channel.util.C2721g;
import anet.channel.util.ErrorConstant;
import anet.channel.util.Utils;
import javax.net.ssl.SSLSocketFactory;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.session.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2670d extends Session {

    /* renamed from: w */
    private SSLSocketFactory f2257w;

    @Override // anet.channel.Session
    public void close() {
        notifyStatus(6, null);
    }

    @Override // anet.channel.Session
    public Runnable getRecvTimeOutRunnable() {
        return null;
    }

    @Override // anet.channel.Session
    public void close(boolean z11) {
        this.f1972t = false;
        close();
    }

    @Override // anet.channel.Session
    public void connect() {
        try {
            IConnStrategy iConnStrategy = this.f1963k;
            if (iConnStrategy != null && iConnStrategy.getIpSource() == 1) {
                notifyStatus(4, new C2639b(1));
                return;
            }
            Request.Builder redirectEnable = new Request.Builder().setUrl(this.f1955c).setSeq(this.f1968p).setConnectTimeout((int) (this.f1970r * Utils.getNetworkTimeFactor())).setReadTimeout((int) (this.f1971s * Utils.getNetworkTimeFactor())).setRedirectEnable(false);
            SSLSocketFactory sSLSocketFactory = this.f2257w;
            if (sSLSocketFactory != null) {
                redirectEnable.setSslSocketFactory(sSLSocketFactory);
            }
            if (this.f1965m) {
                redirectEnable.addHeader("Host", this.f1957e);
            }
            ALog.m2655i("awcn.HttpSession", "HttpSession connect", null, "host", this.f1955c, IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, this.f1958f, "port", Integer.valueOf(this.f1959g));
            Request requestBuild = redirectEnable.build();
            requestBuild.setDnsOptimize(this.f1958f, this.f1959g);
            ThreadPoolExecutorFactory.submitPriorityTask(new RunnableC2671e(this, requestBuild), ThreadPoolExecutorFactory.Priority.LOW);
        } catch (Throwable th2) {
            ALog.m2653e("awcn.HttpSession", "HTTP connect fail.", null, th2, new Object[0]);
        }
    }

    @Override // anet.channel.Session
    public boolean isAvailable() {
        return this.f1966n == 4;
    }

    @Override // anet.channel.Session
    public Cancelable request(Request request, RequestCb requestCb) {
        C2660b c2660b = C2660b.NULL;
        Request.Builder builderNewBuilder = null;
        RequestStatistic requestStatistic = request != null ? request.f2186a : new RequestStatistic(this.f1956d, null);
        requestStatistic.setConnType(this.f1962j);
        if (requestStatistic.start == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            requestStatistic.reqStart = jCurrentTimeMillis;
            requestStatistic.start = jCurrentTimeMillis;
        }
        if (request == null || requestCb == null) {
            if (requestCb != null) {
                requestCb.onFinish(-102, ErrorConstant.getErrMsg(-102), requestStatistic);
            }
            return c2660b;
        }
        try {
            if (request.getSslSocketFactory() == null && this.f2257w != null) {
                builderNewBuilder = request.newBuilder().setSslSocketFactory(this.f2257w);
            }
            if (this.f1965m) {
                if (builderNewBuilder == null) {
                    builderNewBuilder = request.newBuilder();
                }
                builderNewBuilder.addHeader("Host", this.f1957e);
            }
            if (builderNewBuilder != null) {
                request = builderNewBuilder.build();
            }
            if (this.f1958f == null) {
                request.getHttpUrl().host();
            }
            request.setDnsOptimize(this.f1958f, this.f1959g);
            request.setUrlScheme(this.f1962j.isSSL());
            IConnStrategy iConnStrategy = this.f1963k;
            if (iConnStrategy != null) {
                request.f2186a.setIpInfo(iConnStrategy.getIpSource(), this.f1963k.getIpType());
            } else {
                request.f2186a.setIpInfo(1, 1);
            }
            request.f2186a.unit = this.f1964l;
            return new C2660b(ThreadPoolExecutorFactory.submitPriorityTask(new RunnableC2672f(this, request, requestCb, requestStatistic), C2719e.m2665a(request)), request.getSeq());
        } catch (Throwable th2) {
            requestCb.onFinish(-101, ErrorConstant.formatMsg(-101, th2.toString()), requestStatistic);
            return c2660b;
        }
    }

    public C2670d(Context context, C2638a c2638a) {
        ConnType connType;
        super(context, c2638a);
        if (this.f1963k == null) {
            String str = this.f1955c;
            if (str != null && str.startsWith("https")) {
                connType = ConnType.HTTPS;
            } else {
                connType = ConnType.HTTP;
            }
            this.f1962j = connType;
            return;
        }
        if (AwcnConfig.isHttpsSniEnable() && this.f1962j.equals(ConnType.HTTPS)) {
            this.f2257w = new C2721g(this.f1956d);
        }
    }
}
