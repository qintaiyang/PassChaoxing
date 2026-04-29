package c10;

import a10.C0052a;
import a10.C0053b;
import a10.C0054c;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import b10.C2850e;
import b10.C2851f;
import com.baidu.platform.comapi.UIMsg;
import com.chaoxing.mobile.chat.C8560b;
import com.rkcloud.data.RKCloudConfVideoStreamType;
import com.rkcloud.data.RKConferenceEngineAudioState;
import com.rkcloud.data.RKConferenceEngineVideoState;
import com.rkcloud.data.VideoDisplayConfig;
import com.rkcloud.data.VideoResolution;
import com.rkcloud.data.VideoType;
import com.rkcloud.data.config.Name;
import com.rkcloud.msclient.Consumer;
import com.rkcloud.msclient.Device;
import com.rkcloud.msclient.MSClient;
import com.rkcloud.msclient.MSException;
import com.rkcloud.msclient.PeerConnection;
import com.rkcloud.msclient.Producer;
import com.rkcloud.msclient.RecvTransport;
import com.rkcloud.msclient.SendTransport;
import com.rkcloud.msclient.Transport;
import com.rkcloud.rtcengine.device.media.video.C29954g0;
import com.rkcloud.rtcengine.device.media.video.InterfaceC29944b0;
import com.rkcloud.rtcengine.model.ConsumerState;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.xiaomi.mipush.sdk.Constants;
import d10.AbstractC32374a;
import e10.C32685a;
import e10.C32689e;
import e10.InterfaceC32686b;
import e10.InterfaceC32692h;
import f10.C32942b;
import f10.C32944d;
import h10.C33527y;
import j10.InterfaceC35026a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import k10.C35242a;
import l00.AbstractC37289a;
import l00.InterfaceC37290b;
import l10.C37295c;
import l10.C37297e;
import l10.C37298f;
import l10.C37299g;
import l10.C37300h;
import m10.C37605b;
import m10.InterfaceC37604a;
import m10.InterfaceC37606c;
import n10.AbstractC37844a;
import o10.C38052e;
import o10.C38053f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.EglRenderer;
import org.webrtc.MediaStreamTrack;
import org.webrtc.PeerConnection;
import org.webrtc.VideoTrack;
import p10.C38866j;
import q10.C39167e;
import q10.C39168f;
import q10.C39169g;
import q10.C39170h;
import s10.C39964a;
import s10.InterfaceC39965b;
import t10.C40123d;
import u10.AbstractC40412b;
import u10.C40411a;
import v10.InterfaceC40612a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c10.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C3084w implements InterfaceC37606c, InterfaceC32686b, InterfaceC40612a, InterfaceC29944b0 {

    /* renamed from: A */
    public final C39964a f3486A;

    /* renamed from: F */
    public PeerConnection.Options f3491F;

    /* renamed from: J */
    public final InterfaceC32692h f3495J;

    /* renamed from: K */
    public final C40123d f3496K;

    /* renamed from: b */
    public final Context f3500b;

    /* renamed from: c */
    public final InterfaceC37290b f3501c;

    /* renamed from: d */
    public Device f3502d;

    /* renamed from: e */
    public final InterfaceC37604a f3503e;

    /* renamed from: f */
    public SendTransport f3504f;

    /* renamed from: g */
    public RecvTransport f3505g;

    /* renamed from: h */
    public volatile Producer f3506h;

    /* renamed from: i */
    public Producer f3507i;

    /* renamed from: j */
    public Producer f3508j;

    /* renamed from: m */
    public C37295c f3511m;

    /* renamed from: p */
    public Handler f3514p;

    /* renamed from: q */
    public final InterfaceC3085x f3515q;

    /* renamed from: z */
    public final InterfaceC39965b f3524z;

    /* renamed from: a */
    public final String f3499a = "RKCloudRTCEngine";

    /* renamed from: k */
    public boolean f3509k = false;

    /* renamed from: l */
    public boolean f3510l = false;

    /* renamed from: n */
    public boolean f3512n = false;

    /* renamed from: o */
    public volatile boolean f3513o = false;

    /* renamed from: r */
    public volatile boolean f3516r = false;

    /* renamed from: s */
    public volatile boolean f3517s = false;

    /* renamed from: t */
    public final Map f3518t = new ConcurrentHashMap();

    /* renamed from: u */
    public final Map f3519u = new ConcurrentHashMap();

    /* renamed from: v */
    public final Map f3520v = new ConcurrentHashMap();

    /* renamed from: w */
    public Map f3521w = new ConcurrentHashMap();

    /* renamed from: x */
    public RKCloudConfVideoStreamType f3522x = RKCloudConfVideoStreamType.VIDEO_STREAM_HIGH;

    /* renamed from: y */
    public Map f3523y = new ConcurrentHashMap();

    /* renamed from: B */
    public boolean f3487B = false;

    /* renamed from: C */
    public int f3488C = 0;

    /* renamed from: D */
    public int f3489D = 0;

    /* renamed from: E */
    public int f3490E = 0;

    /* renamed from: G */
    public SendTransport.Listener f3492G = new a();

    /* renamed from: H */
    public RecvTransport.Listener f3493H = new b();

    /* renamed from: I */
    public final ConcurrentHashMap f3494I = new ConcurrentHashMap();

    /* renamed from: L */
    public boolean f3497L = false;

    /* renamed from: M */
    public String f3498M = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c10.w$a */
    public class a implements SendTransport.Listener {
        public a() {
        }

        @Override // com.rkcloud.msclient.Transport.Listener
        public void onConnect(Transport transport, String str) {
            C3084w.this.f3501c.mo153259d("RKCloudRTCEngine", String.format("sendTransportListener--onConnect--enter, parameters: transportId=%s, dtlsParameters=%s,type=%s", transport.getId(), str, "produce"));
            C3084w.this.f3503e.mo154551a(transport.getId(), str, "produce");
        }

        @Override // com.rkcloud.msclient.Transport.Listener
        public void onConnectionStateChange(Transport transport, String str) {
            C3084w.this.f3501c.mo153259d("RKCloudRTCEngine", String.format("sendTransportListener--onConnectionStateChange--enter: transportId=%s,  connectionState=%s", transport.getId(), str));
            if (TextUtils.equals(str, "connected")) {
                C3084w.this.f3489D = 0;
            }
            if (TextUtils.equals(str, "failed")) {
                C3084w.this.m4931k0(true, transport.getId());
            }
        }

        @Override // com.rkcloud.msclient.SendTransport.Listener
        public String onProduce(Transport transport, String str, String str2, String str3) {
            C3084w.this.f3501c.mo153259d("RKCloudRTCEngine", String.format("sendTransportListener--onProduce--enter, parameters: transportId=%s,kind=%s, rtpParameters=%s, appData=%s", transport.getId(), str, str2, str3));
            C3084w.this.f3503e.mo154561e(transport.getId(), str, str2, str3);
            return transport.getId();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c10.w$b */
    public class b implements RecvTransport.Listener {
        public b() {
        }

        @Override // com.rkcloud.msclient.Transport.Listener
        public void onConnect(Transport transport, String str) {
            C3084w.this.f3501c.mo153259d("RKCloudRTCEngine", String.format("receiveTransportListener--onConnect--enter, parameters:  transportId=%s, dtlsParameters=%s, type=%s", transport.getId(), str, "consume"));
            C3084w.this.f3503e.mo154551a(transport.getId(), str, "consume");
        }

        @Override // com.rkcloud.msclient.Transport.Listener
        public void onConnectionStateChange(Transport transport, String str) {
            C3084w.this.f3501c.mo153259d("RKCloudRTCEngine", String.format("receiveTransportListener--onConnectionStateChange--enter, parameters:  transportId =%s, connectionState=%s", transport.getId(), str));
            if (TextUtils.equals(str, "connected")) {
                C3084w.this.f3490E = 0;
            }
            if (TextUtils.equals(str, "failed")) {
                C3084w.this.m4931k0(false, transport.getId());
            }
        }
    }

    /* renamed from: A */
    public synchronized boolean m4874A(String str, boolean z11) {
        try {
            this.f3501c.mo153259d("RKCloudRTCEngine", "initialize--enter channelId:" + str + ",userMedia:" + z11);
            this.f3497L = z11;
            this.f3498M = str.trim().replace(" ", "_");
            if (z11) {
                C2850e.m3112g(true);
            }
            if (this.f3512n) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "initialize--has been inited, so return true.");
                return true;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "initialize-- please execute in rkSDKWork Thread return");
                return false;
            }
            this.f3514p = new Handler(looperMyLooper);
            if (z11) {
                MSClient.initialize(this.f3500b, "", C2850e.f2825f, C2850e.f2824e);
            }
            this.f3501c.mo153259d("RKCloudRTCEngine", "MSClient Version : " + MSClient.version());
            this.f3516r = false;
            this.f3517s = false;
            this.f3512n = true;
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: B */
    public synchronized boolean m4876B(C37295c c37295c) {
        this.f3501c.mo153259d("RKCloudRTCEngine", "joinRoom--enter");
        if (!this.f3512n) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "joinRoom--RTC SDK has not init, so return false.");
            return false;
        }
        if (this.f3513o) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "joinRoom--has join room, so return .");
            return true;
        }
        if (this.f3497L) {
            this.f3495J.mo132928a(this.f3500b);
            this.f3495J.mo132929a(this.f3487B);
            PeerConnection.Options options = new PeerConnection.Options();
            this.f3491F = options;
            options.setFactory(this.f3495J.mo132927a());
            PeerConnection.RTCConfiguration rTCConfiguration = new PeerConnection.RTCConfiguration(new ArrayList());
            rTCConfiguration.bundlePolicy = PeerConnection.BundlePolicy.MAXBUNDLE;
            this.f3491F.setRTCConfig(rTCConfiguration);
        }
        this.f3511m = c37295c;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c37295c.m153299e());
        sb2.append("/?roomId=");
        sb2.append(c37295c.m153296b());
        sb2.append("&peerId=");
        sb2.append(c37295c.m153297c());
        sb2.append("&token=");
        sb2.append(c37295c.m153300f());
        if (c37295c.m153301g()) {
            sb2.append("&reconnect=");
            sb2.append(true);
        }
        this.f3503e.mo154557c(sb2.toString(), c37295c.m153297c(), c37295c.m153296b(), this.f3511m.m153303i(), this.f3511m.m153302h());
        this.f3513o = true;
        this.f3501c.mo153259d("RKCloudRTCEngine", "joinRoom--end");
        return true;
    }

    /* renamed from: D0 */
    public synchronized boolean m4881D0() {
        this.f3501c.mo153258c("RKCloudRTCEngine", "leaveRoom--enter");
        if (!this.f3513o) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "leaveRoom--no joined room, so return false.");
            return false;
        }
        this.f3496K.m163112k();
        this.f3496K.m163113l();
        if (this.f3503e != null) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "leaveRoom--execute protocol.disconnectWebsocket()");
            this.f3503e.mo154547a();
        }
        this.f3515q.mo4962b("LeaveRoom");
        if (this.f3506h != null) {
            this.f3501c.mo153259d("RKCloudRTCEngine", "leaveRoom--execute audioProducer.close(), and set audioProducer's value is  null.");
            this.f3506h = null;
        }
        if (this.f3507i != null) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "leaveRoom--set camProducer's value is null.");
            this.f3507i = null;
        }
        if (this.f3508j != null) {
            this.f3495J.mo132938m();
            this.f3501c.mo153258c("RKCloudRTCEngine", "leaveRoom--set deskProducer's value is null.");
            this.f3508j = null;
        }
        this.f3496K.m163107e(new Runnable() { // from class: c10.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f3441a.m4888H();
            }
        });
        C38866j.m158675j(this.f3511m.m153300f(), true);
        this.f3520v.clear();
        this.f3519u.clear();
        this.f3518t.clear();
        Iterator it = this.f3494I.entrySet().iterator();
        while (it.hasNext()) {
            ((C29954g0) ((Map.Entry) it.next()).getValue()).m121381u();
        }
        this.f3501c.mo153259d("RKCloudRTCEngine", "leaveRoom--end");
        this.f3513o = false;
        return true;
    }

    /* renamed from: F0 */
    public synchronized void m4885F0() {
        this.f3501c.mo153259d("RKCloudRTCEngine", "unInitialize--enter");
        if (!this.f3512n) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "unInitialize--hasn't init, so return.");
            return;
        }
        this.f3512n = false;
        if (this.f3513o) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "unInitialize--execute leaveRoom()");
            m4881D0();
        }
        this.f3496K.m163105c();
        this.f3495J.dispose();
        this.f3494I.clear();
        this.f3501c.mo153259d("RKCloudRTCEngine", "unInitialize--execute end ");
    }

    /* renamed from: G */
    public synchronized int m4886G(boolean z11) {
        this.f3501c.mo153259d("RKCloudRTCEngine", "enableDualStreamMode--enter, enabled=" + z11);
        C32685a.m132894e().mo132910a(z11);
        this.f3495J.mo132929a(z11);
        this.f3487B = z11;
        if (this.f3513o) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "enableDualStreamMode-- set success , next camera will be worked ");
        }
        return 0;
    }

    /* renamed from: H */
    public synchronized void m4888H() {
        try {
            this.f3501c.mo153259d("RKCloudRTCEngine", "disposeTransportDevice--enter");
            this.f3509k = false;
            SendTransport sendTransport = this.f3504f;
            if (sendTransport != null) {
                if (!sendTransport.isClosed()) {
                    this.f3501c.mo153259d("RKCloudRTCEngine", "disposeTransportDevice--execute sendTransport.close()");
                    this.f3504f.close();
                }
                this.f3501c.mo153259d("RKCloudRTCEngine", "disposeTransportDevice--set sendTransport's value is null, and set  sendTransportCreateFlag's value is false.");
                this.f3504f = null;
            }
            this.f3510l = false;
            RecvTransport recvTransport = this.f3505g;
            if (recvTransport != null) {
                if (!recvTransport.isClosed()) {
                    this.f3501c.mo153259d("RKCloudRTCEngine", "disposeTransportDevice--execute receiveTransport.close()");
                    this.f3505g.close();
                }
                this.f3501c.mo153259d("RKCloudRTCEngine", "disposeTransportDevice--set receiveTransport's value is null, and set  receiveTransportCreateFlag's value is false.");
                this.f3505g = null;
            }
            if (this.f3502d != null) {
                this.f3501c.mo153259d("RKCloudRTCEngine", "disposeTransportDevice--execute mediasoupDevice.dispose()");
                this.f3502d.dispose();
                this.f3501c.mo153259d("RKCloudRTCEngine", "disposeTransportDevice--set mediasoupDevice's value is null.");
                this.f3502d = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: U */
    public synchronized boolean m4901U(String str, boolean z11) {
        this.f3501c.mo153259d("RKCloudRTCEngine", String.format("muteConsumerAudio--enter, parameters: userId=%s, isMute=%s", str, Boolean.valueOf(z11)));
        if (!this.f3512n) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "muteConsumerAudio--RTC SDK has not init, so return false.");
            return false;
        }
        if (str != null && !str.isEmpty()) {
            C37300h c37300h = (C37300h) this.f3518t.get(str);
            if (c37300h == null) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "muteConsumerAudio--can't find peer object, so return false, peerId: " + str);
                return false;
            }
            String strM153376e = c37300h.m153376e();
            if (strM153376e != null && !strM153376e.isEmpty()) {
                if (c37300h.m153381j() == z11) {
                    this.f3501c.mo153258c("RKCloudRTCEngine", "muteConsumerAudio-- peerInfo.isPauseAudio() == isMute ,so return");
                    return false;
                }
                c37300h.m153389r(z11);
                int iMo154549a = z11 ? this.f3503e.mo154549a(strM153376e) : this.f3503e.mo154558d(strM153376e);
                String str2 = z11 ? "sendPauseConsumer" : "sendResumeConsumer";
                this.f3501c.mo153258c("RKCloudRTCEngine", "muteConsumerAudio--execute " + str2 + "(),userId: " + str + ", consumerId: " + strM153376e + ", isMute: " + z11 + ", result:  " + iMo154549a);
                return iMo154549a == AbstractC37844a.f139739a;
            }
            this.f3501c.mo153258c("RKCloudRTCEngine", "muteConsumerAudio--peer object's audioConsumerId is null, so return false, peerId: " + str);
            return false;
        }
        this.f3501c.mo153258c("RKCloudRTCEngine", "muteConsumerAudio--params is empty, so return false.");
        return false;
    }

    @Override // m10.InterfaceC37606c
    /* renamed from: a */
    public void mo4907a(int i11) {
        this.f3501c.mo153259d("RKCloudRTCEngine", "onRoomDisconnected--enter code ==" + i11);
        if (!this.f3513o) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "onRoomDisconnected--hasn't join room, so return.");
            return;
        }
        this.f3501c.mo153259d("RKCloudRTCEngine", "onRoomDisconnected--execute leaveRoom(true).");
        this.f3514p.post(new RunnableC3077p(this));
        if (i11 != 4000) {
            this.f3501c.mo153259d("RKCloudRTCEngine", "onRoomDisconnected--report to RKCloudRTCEngineEvent.");
            this.f3515q.mo4961a(502, AbstractC32374a.m131938a(502));
        }
    }

    @Override // e10.InterfaceC32686b
    /* renamed from: c */
    public void mo4913c(String str) {
        this.f3515q.mo4961a(UIMsg.MsgDefine.MSG_COMMON_ENGINE, str);
    }

    /* renamed from: f0 */
    public synchronized boolean m4921f0(String str, boolean z11) {
        this.f3501c.mo153259d("RKCloudRTCEngine", String.format("muteConsumerVideo--enter, parameters: userId=%s, isMute=%s", str, Boolean.valueOf(z11)));
        if (!this.f3512n) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "muteConsumerVideo--RTC SDK has not init, so return false.");
            return false;
        }
        if (str != null && !str.isEmpty()) {
            C37300h c37300h = (C37300h) this.f3518t.get(str);
            if (c37300h == null) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "muteConsumerVideo--can't find peer object, so return false, peerId: " + str);
                return false;
            }
            String strM153378g = c37300h.m153378g();
            if (strM153378g != null && !strM153378g.isEmpty()) {
                if (c37300h.m153382k() == z11) {
                    this.f3501c.mo153258c("RKCloudRTCEngine", "muteConsumerVideo-- peerInfo.isPauseVideo() == isMute ,so return");
                    return false;
                }
                c37300h.m153390s(z11);
                int iMo154549a = z11 ? this.f3503e.mo154549a(strM153378g) : this.f3503e.mo154558d(strM153378g);
                String str2 = z11 ? "sendPauseConsumer" : "sendResumeConsumer";
                this.f3501c.mo153258c("RKCloudRTCEngine", "muteConsumerVideo--execute " + str2 + "(),userId: " + str + ", consumerId: " + strM153378g + ", isMute: " + z11 + ", result:  " + iMo154549a);
                return iMo154549a == AbstractC37844a.f139739a;
            }
            this.f3501c.mo153258c("RKCloudRTCEngine", "muteConsumerVideo--peer object's videoConsumerId is null, so return false, peerId: " + str);
            return false;
        }
        this.f3501c.mo153258c("RKCloudRTCEngine", "muteConsumerVideo--params is empty, so return false.");
        return false;
    }

    /* renamed from: i */
    public synchronized int m4926i(RKCloudConfVideoStreamType rKCloudConfVideoStreamType) {
        this.f3501c.mo153259d("RKCloudRTCEngine", "setRemoteDefaultVideoStreamType--enter, streamType=" + rKCloudConfVideoStreamType);
        if (this.f3513o) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "setRemoteDefaultVideoStreamType--execute fail, it  is useful only before joining room");
            return -1;
        }
        this.f3522x = rKCloudConfVideoStreamType;
        return 0;
    }

    /* renamed from: j */
    public synchronized int m4928j(final String str, final RKCloudConfVideoStreamType rKCloudConfVideoStreamType) {
        this.f3501c.mo153259d("RKCloudRTCEngine", "setRemoteVideoStreamType--enter, userId = " + str + " streamType=" + rKCloudConfVideoStreamType);
        if (TextUtils.isEmpty(str)) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "setRemoteVideoStreamType-- params is empty");
            m4893M(str, rKCloudConfVideoStreamType, "params is empty");
            return -1;
        }
        if (!this.f3513o) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "setRemoteVideoStreamType-- hasn't join room");
            m4893M(str, rKCloudConfVideoStreamType, "hasn't join room");
            return -2;
        }
        this.f3523y.put(str, rKCloudConfVideoStreamType);
        C37300h c37300h = (C37300h) this.f3518t.get(str);
        if (c37300h == null) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "setRemoteVideoStreamType-- can't find peer object");
            m4893M(str, rKCloudConfVideoStreamType, "can't find peer object");
            this.f3501c.mo153258c("RKCloudRTCEngine", "setRemoteVideoStreamType--, can't find peer object peerId: " + str);
            return -3;
        }
        final String strM153378g = c37300h.m153378g();
        if (strM153378g != null && !strM153378g.isEmpty()) {
            if (m4900T(str)) {
                this.f3514p.post(new Runnable() { // from class: c10.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f3458a.m4943r(strM153378g, rKCloudConfVideoStreamType, str);
                    }
                });
                return 0;
            }
            this.f3501c.mo153258c("RKCloudRTCEngine", "setRemoteVideoStreamType-- producer not enable  dualStream peerId: " + str);
            m4893M(str, rKCloudConfVideoStreamType, "producer not enable  dualStream");
            return -5;
        }
        this.f3501c.mo153258c("RKCloudRTCEngine", "setRemoteVideoStreamType-- peer object's videoConsumerId is null peerId: " + str);
        m4893M(str, rKCloudConfVideoStreamType, "peer object's videoConsumerId is null");
        return -4;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    /* renamed from: k0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m4931k0(boolean z11, String str) {
        try {
            InterfaceC37290b interfaceC37290b = this.f3501c;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("processSendOrReceivedPortMediaFail--enter : ");
            sb2.append(z11 ? "SendTransport" : "RecvTransport");
            sb2.append(" transportId : ");
            sb2.append(str);
            interfaceC37290b.mo153259d("RKCloudRTCEngine", sb2.toString());
            if (!this.f3513o) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "processSendOrReceivedPortMediaFail--hasn't join room, so return.");
                return;
            }
            if (this.f3511m.m153303i()) {
                if (z11) {
                    C38866j.m158671c(this.f3511m.m153296b(), this.f3511m.m153297c(), 0, 1, 0);
                } else {
                    C38866j.m158671c(this.f3511m.m153296b(), this.f3511m.m153297c(), 0, 0, 1);
                }
            }
            if (z11) {
                int i11 = this.f3489D + 1;
                this.f3489D = i11;
                if (i11 > 2) {
                    int i12 = !z11 ? 518 : 519;
                    this.f3501c.mo153258c("RKCloudRTCEngine", "processSendOrReceivedPortMediaFail-- Report ErrorCode = " + i12 + " sendFailedCount = " + this.f3489D + " recvFailedCount " + this.f3490E);
                    this.f3515q.mo4961a(i12, AbstractC32374a.m131938a(i12));
                }
                this.f3501c.mo153258c("RKCloudRTCEngine", "processSendOrReceivedPortMediaFail sendRestartIce transportId = " + str);
                this.f3503e.mo154554b(str);
            } else {
                int i13 = this.f3490E + 1;
                this.f3490E = i13;
                if (i13 > 2) {
                    if (!z11) {
                    }
                    this.f3501c.mo153258c("RKCloudRTCEngine", "processSendOrReceivedPortMediaFail-- Report ErrorCode = " + i12 + " sendFailedCount = " + this.f3489D + " recvFailedCount " + this.f3490E);
                    this.f3515q.mo4961a(i12, AbstractC32374a.m131938a(i12));
                } else {
                    this.f3501c.mo153258c("RKCloudRTCEngine", "processSendOrReceivedPortMediaFail sendRestartIce transportId = " + str);
                    this.f3503e.mo154554b(str);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: A0 */
    public LinkedList m4875A0() {
        C0054c c0054cM164282e;
        LinkedList linkedList = new LinkedList();
        try {
            if (this.f3506h != null) {
                double dM164278a = AbstractC40412b.m164278a(this.f3506h.getStats(), "media-source");
                this.f3495J.mo134904q(dM164278a);
                C0054c c0054cM164282e2 = AbstractC40412b.m164282e(dM164278a, this.f3511m.m153297c(), this.f3501c);
                if (c0054cM164282e2 != null) {
                    linkedList.add(c0054cM164282e2);
                }
            }
            for (C37299g c37299g : C40411a.m164276a(this.f3519u)) {
                double dM164278a2 = AbstractC40412b.m164278a(c37299g.m153367a().getStats(), "track");
                if (dM164278a2 > 0.0d && (c0054cM164282e = AbstractC40412b.m164282e(dM164278a2, c37299g.m153368b(), this.f3501c)) != null) {
                    linkedList.add(c0054cM164282e);
                }
            }
            return linkedList;
        } catch (MSException e11) {
            e = e11;
            this.f3501c.mo153258c("RKCloudRTCEngine", "getVolumeList--exception, info: " + e.getMessage());
            return linkedList;
        } catch (JSONException e12) {
            e = e12;
            this.f3501c.mo153258c("RKCloudRTCEngine", "getVolumeList--exception, info: " + e.getMessage());
            return linkedList;
        }
    }

    /* renamed from: C */
    public boolean m4878C(final boolean z11, final C0052a c0052a) {
        return this.f3496K.m163109g(new Callable() { // from class: c10.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f3453a.m4905Y(z11, c0052a);
            }
        });
    }

    /* renamed from: D */
    public boolean m4880D(final boolean z11, final String str) {
        return ((Boolean) AbstractC37289a.m153252a(this.f3514p, Boolean.FALSE, new Callable() { // from class: c10.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f3444a.m4906Z(z11, str);
            }
        })).booleanValue();
    }

    /* renamed from: E */
    public boolean m4882E(final boolean z11, final String str, final String str2) {
        return ((Boolean) AbstractC37289a.m153252a(this.f3514p, Boolean.FALSE, new Callable() { // from class: c10.h
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f3449a.m4910a0(z11, str, str2);
            }
        })).booleanValue();
    }

    /* renamed from: F */
    public int m4884F(String str, final String str2, final InterfaceC35026a interfaceC35026a) {
        this.f3501c.mo153259d("RKCloudRTCEngine", "userCameraPic--: userId : " + str);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C29954g0 c29954g0M4932l = m4932l(str, "video");
        if (c29954g0M4932l != null) {
            c29954g0M4932l.m121378q(new EglRenderer.FrameListener() { // from class: c10.o
                @Override // org.webrtc.EglRenderer.FrameListener
                public final void onFrame(Bitmap bitmap) {
                    this.f3469a.m4891J(jCurrentTimeMillis, interfaceC35026a, str2, bitmap);
                }
            }, 1.0f);
            return 0;
        }
        this.f3501c.mo153259d("RKCloudRTCEngine", "userCameraPic--: renderer is null");
        interfaceC35026a.mo139049a(0, 0, -3);
        return -1;
    }

    /* renamed from: G0 */
    public void m4887G0(boolean z11) {
        this.f3501c.mo153259d("RKCloudRTCEngine", "muteAllRemoteAudioStreams--execute  isMute = " + z11);
        this.f3516r = z11;
    }

    /* renamed from: H0 */
    public void m4889H0(boolean z11) {
        this.f3517s = z11;
    }

    /* renamed from: I */
    public void m4890I(int i11) {
        this.f3501c.mo153259d("RKCloudRTCEngine", "setMinimumVolumeBoundary threshold = " + i11);
        AbstractC40412b.f147351a = i11;
    }

    /* renamed from: L */
    public final /* synthetic */ void m4892L(Producer producer) {
        this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishScreenAudio--onTransportClose--enter, producerId: " + producer.getId());
    }

    /* renamed from: M */
    public final void m4893M(String str, RKCloudConfVideoStreamType rKCloudConfVideoStreamType, String str2) {
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("userId", str);
            jSONObject.put("streamType", rKCloudConfVideoStreamType.toString());
            jSONObject.put(C8560b.f28065B, str2);
            this.f3514p.post(new Runnable() { // from class: c10.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3462a.m4895O(jSONObject);
                }
            });
        } catch (JSONException e11) {
            this.f3501c.mo153256b("RKCloudRTCEngine", "switchVideoStreamError: " + e11.getMessage());
        }
    }

    /* renamed from: O */
    public final /* synthetic */ void m4895O(JSONObject jSONObject) {
        this.f3515q.mo4961a(520, jSONObject.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02c9 A[Catch: Exception -> 0x0058, TryCatch #0 {Exception -> 0x0058, blocks: (B:5:0x001f, B:7:0x0045, B:11:0x005b, B:14:0x0064, B:18:0x006d, B:26:0x008c, B:45:0x00bf, B:47:0x00c3, B:49:0x0109, B:51:0x012d, B:76:0x0175, B:73:0x016a, B:74:0x016e, B:75:0x0172, B:58:0x0149, B:61:0x0151, B:64:0x0159, B:78:0x0188, B:80:0x01a0, B:82:0x01aa, B:84:0x01b0, B:86:0x01b6, B:88:0x01c3, B:91:0x0206, B:93:0x020c, B:102:0x0261, B:132:0x02e1, B:124:0x02a0, B:126:0x02b3, B:127:0x02b7, B:128:0x02c9, B:130:0x02d5, B:131:0x02d8, B:109:0x027f, B:112:0x0287, B:115:0x028f, B:95:0x0212, B:97:0x021a, B:99:0x0241, B:100:0x0245, B:101:0x0259, B:42:0x00af, B:43:0x00b4, B:44:0x00ba, B:29:0x0094, B:32:0x009c), top: B:137:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ba A[Catch: Exception -> 0x0058, TryCatch #0 {Exception -> 0x0058, blocks: (B:5:0x001f, B:7:0x0045, B:11:0x005b, B:14:0x0064, B:18:0x006d, B:26:0x008c, B:45:0x00bf, B:47:0x00c3, B:49:0x0109, B:51:0x012d, B:76:0x0175, B:73:0x016a, B:74:0x016e, B:75:0x0172, B:58:0x0149, B:61:0x0151, B:64:0x0159, B:78:0x0188, B:80:0x01a0, B:82:0x01aa, B:84:0x01b0, B:86:0x01b6, B:88:0x01c3, B:91:0x0206, B:93:0x020c, B:102:0x0261, B:132:0x02e1, B:124:0x02a0, B:126:0x02b3, B:127:0x02b7, B:128:0x02c9, B:130:0x02d5, B:131:0x02d8, B:109:0x027f, B:112:0x0287, B:115:0x028f, B:95:0x0212, B:97:0x021a, B:99:0x0241, B:100:0x0245, B:101:0x0259, B:42:0x00af, B:43:0x00b4, B:44:0x00ba, B:29:0x0094, B:32:0x009c), top: B:137:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3 A[Catch: Exception -> 0x0058, TryCatch #0 {Exception -> 0x0058, blocks: (B:5:0x001f, B:7:0x0045, B:11:0x005b, B:14:0x0064, B:18:0x006d, B:26:0x008c, B:45:0x00bf, B:47:0x00c3, B:49:0x0109, B:51:0x012d, B:76:0x0175, B:73:0x016a, B:74:0x016e, B:75:0x0172, B:58:0x0149, B:61:0x0151, B:64:0x0159, B:78:0x0188, B:80:0x01a0, B:82:0x01aa, B:84:0x01b0, B:86:0x01b6, B:88:0x01c3, B:91:0x0206, B:93:0x020c, B:102:0x0261, B:132:0x02e1, B:124:0x02a0, B:126:0x02b3, B:127:0x02b7, B:128:0x02c9, B:130:0x02d5, B:131:0x02d8, B:109:0x027f, B:112:0x0287, B:115:0x028f, B:95:0x0212, B:97:0x021a, B:99:0x0241, B:100:0x0245, B:101:0x0259, B:42:0x00af, B:43:0x00b4, B:44:0x00ba, B:29:0x0094, B:32:0x009c), top: B:137:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0109 A[Catch: Exception -> 0x0058, TryCatch #0 {Exception -> 0x0058, blocks: (B:5:0x001f, B:7:0x0045, B:11:0x005b, B:14:0x0064, B:18:0x006d, B:26:0x008c, B:45:0x00bf, B:47:0x00c3, B:49:0x0109, B:51:0x012d, B:76:0x0175, B:73:0x016a, B:74:0x016e, B:75:0x0172, B:58:0x0149, B:61:0x0151, B:64:0x0159, B:78:0x0188, B:80:0x01a0, B:82:0x01aa, B:84:0x01b0, B:86:0x01b6, B:88:0x01c3, B:91:0x0206, B:93:0x020c, B:102:0x0261, B:132:0x02e1, B:124:0x02a0, B:126:0x02b3, B:127:0x02b7, B:128:0x02c9, B:130:0x02d5, B:131:0x02d8, B:109:0x027f, B:112:0x0287, B:115:0x028f, B:95:0x0212, B:97:0x021a, B:99:0x0241, B:100:0x0245, B:101:0x0259, B:42:0x00af, B:43:0x00b4, B:44:0x00ba, B:29:0x0094, B:32:0x009c), top: B:137:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0161  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void m4897Q(C39169g c39169g) {
        String strM159546e;
        String strM159543b;
        String strM159547f;
        String strM159544c;
        JSONObject jSONObjectM159550i;
        JSONObject jSONObjectM159542a;
        C37300h c37300h;
        char c11;
        ConsumerState consumerStateM153379h;
        String str;
        char c12;
        JSONArray jSONArrayOptJSONArray;
        char c13;
        String strM159545d = c39169g.m159545d();
        strM159545d.getClass();
        if (strM159545d.equals("newConsumer")) {
            try {
                strM159546e = c39169g.m159546e();
                strM159543b = c39169g.m159543b();
                strM159547f = c39169g.m159547f();
                strM159544c = c39169g.m159544c();
                jSONObjectM159550i = c39169g.m159550i();
                jSONObjectM159542a = c39169g.m159542a();
                c37300h = (C37300h) this.f3518t.get(strM159546e);
            } catch (Exception e11) {
                this.f3501c.mo153256b("RKCloudRTCEngine", "onRoomRequest--method[newConsumer], execute exception, info:" + e11.getMessage());
            }
            if (c37300h == null) {
                this.f3501c.mo153258c("RKCloudRTCEngine", String.format("onRoomRequest--method[%s], can't find peer[%s] object, so  return. ", "newConsumer", strM159546e));
                return;
            }
            String str2 = (TextUtils.equals(strM159544c, "video") && jSONObjectM159542a.has("share")) ? "share" : strM159544c;
            ConsumerState consumerState = ConsumerState.IDLE;
            int iHashCode = str2.hashCode();
            if (iHashCode == 93166550) {
                if (str2.equals("audio")) {
                    c11 = 0;
                }
                if (c11 != 0) {
                }
                if (consumerStateM153379h != ConsumerState.CONSUMING) {
                }
            } else if (iHashCode != 109400031) {
                c11 = (iHashCode == 112202875 && str2.equals("video")) ? (char) 1 : (char) 65535;
                consumerStateM153379h = c11 != 0 ? c11 != 1 ? c11 != 2 ? consumerState : c37300h.m153379h() : c37300h.m153380i() : c37300h.m153372a();
                if (consumerStateM153379h != ConsumerState.CONSUMING) {
                    String str3 = str2 + "Consumer is" + consumerStateM153379h.name();
                    this.f3501c.mo153258c("RKCloudRTCEngine", "newConsumer " + str3 + ",return");
                    this.f3503e.mo154548a(c39169g.m159549h().intValue(), AbstractC37844a.f139741c, str3);
                    return;
                }
                Consumer consumerConsume = this.f3505g.consume(new Consumer.Listener() { // from class: c10.a
                    @Override // com.rkcloud.msclient.Consumer.Listener
                    public final void onTransportClose(Consumer consumer) {
                        this.f3437a.m4937o(consumer);
                    }
                }, strM159543b, strM159547f, strM159544c, jSONObjectM159550i.toString(), jSONObjectM159542a.toString());
                if (consumerConsume == null) {
                    this.f3501c.mo153256b("RKCloudRTCEngine", "onRoomRequest--method[newConsumer], consume fail ");
                    int iHashCode2 = str2.hashCode();
                    if (iHashCode2 != 93166550) {
                        if (iHashCode2 != 109400031) {
                            c13 = (iHashCode2 == 112202875 && str2.equals("video")) ? (char) 1 : (char) 65535;
                        } else if (str2.equals("share")) {
                            c13 = 2;
                        }
                    } else if (str2.equals("audio")) {
                        c13 = 0;
                    }
                    if (c13 == 0) {
                        c37300h.m153386o(consumerState);
                    } else if (c13 == 1) {
                        c37300h.m153371B(consumerState);
                    } else if (c13 == 2) {
                        c37300h.m153370A(consumerState);
                    }
                    this.f3503e.mo154548a(c39169g.m159549h().intValue(), AbstractC37844a.f139741c, "Consumer is null");
                    return;
                }
                this.f3503e.mo154548a(c39169g.m159549h().intValue(), AbstractC37844a.f139739a, "");
                if (!TextUtils.equals(str2, "video") || !jSONObjectM159550i.has("encodings") || (jSONArrayOptJSONArray = jSONObjectM159550i.optJSONArray("encodings")) == null || jSONArrayOptJSONArray.length() <= 0) {
                    str = strM159546e;
                } else {
                    JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(0);
                    if (jSONObject.has("scalabilityMode")) {
                        JSONObject jSONObject2 = new JSONObject(MSClient.parseScalabilityMode(jSONObject.optString("scalabilityMode")));
                        C35242a c35242a = new C35242a(jSONObject2.optInt("spatialLayers"), jSONObject2.optInt("temporalLayers"));
                        this.f3501c.mo153259d("RKCloudRTCEngine", "onRoomRequest: scalableVideoCoding = " + c35242a);
                        str = strM159546e;
                        m4945s(str, c35242a);
                    } else {
                        str = strM159546e;
                    }
                }
                if (TextUtils.equals(str2, "video") || TextUtils.equals(str2, "share")) {
                    VideoTrack videoTrack = (VideoTrack) consumerConsume.getTrack();
                    if (videoTrack != null) {
                        this.f3501c.mo153259d("RKCloudRTCEngine", "onRoomRequest--method[newConsumer], VideoTrack != null");
                        String str4 = str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2;
                        C29954g0 c29954g0 = (C29954g0) this.f3494I.get(str4);
                        if (c29954g0 != null) {
                            c29954g0.m121379r(videoTrack);
                        } else {
                            C29954g0 c29954g02 = new C29954g0(str4, this, C32689e.m132907a(), this.f3501c);
                            this.f3494I.put(str4, c29954g02);
                            c29954g02.m121379r(videoTrack);
                        }
                    } else {
                        this.f3501c.mo153256b("RKCloudRTCEngine", "onRoomRequest--method[newConsumer], VideoTrack == null");
                    }
                }
                this.f3519u.put(strM159543b, new C37299g(str, str2, consumerConsume));
                int iHashCode3 = str2.hashCode();
                if (iHashCode3 == 93166550) {
                    if (str2.equals("audio")) {
                        c12 = 2;
                    }
                    if (c12 == 0) {
                    }
                    this.f3486A.m162487d(str, str2);
                    this.f3501c.mo153259d("RKCloudRTCEngine", "onRoomRequest--method[newConsumer], end mediaKind = " + str2);
                } else if (iHashCode3 != 109400031) {
                    c12 = (iHashCode3 == 112202875 && str2.equals("video")) ? (char) 0 : (char) 65535;
                    if (c12 == 0) {
                        c37300h.m153397z(strM159543b);
                        c37300h.m153371B(ConsumerState.CONSUMED);
                        if (this.f3517s) {
                            m4921f0(str, true);
                        }
                        this.f3524z.mo162502i(str, VideoType.VIDEO, RKConferenceEngineVideoState.STARTED);
                    } else if (c12 == 1) {
                        c37300h.m153395x(strM159543b);
                        c37300h.m153370A(ConsumerState.CONSUMED);
                        this.f3524z.mo162502i(str, VideoType.SHARE, RKConferenceEngineVideoState.STARTED);
                    } else if (c12 == 2) {
                        c37300h.m153392u(strM159543b);
                        c37300h.m153386o(ConsumerState.CONSUMED);
                        this.f3524z.mo162501e(str, RKConferenceEngineAudioState.STARTED);
                        if (this.f3516r) {
                            m4901U(str, true);
                        }
                    }
                    this.f3486A.m162487d(str, str2);
                    this.f3501c.mo153259d("RKCloudRTCEngine", "onRoomRequest--method[newConsumer], end mediaKind = " + str2);
                } else {
                    if (str2.equals("share")) {
                        c12 = 1;
                    }
                    if (c12 == 0) {
                    }
                    this.f3486A.m162487d(str, str2);
                    this.f3501c.mo153259d("RKCloudRTCEngine", "onRoomRequest--method[newConsumer], end mediaKind = " + str2);
                }
            } else {
                if (str2.equals("share")) {
                    c11 = 2;
                }
                if (c11 != 0) {
                }
                if (consumerStateM153379h != ConsumerState.CONSUMING) {
                }
            }
            this.f3501c.mo153259d("RKCloudRTCEngine", "onRoomRequest--method[newConsumer], success");
        }
    }

    /* renamed from: R */
    public final /* synthetic */ void m4898R(C39170h c39170h) {
        JSONObject jSONObjectM159564a;
        JSONObject jSONObjectM159565b;
        if (!this.f3513o) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "onRoomResponse--hasn't join room, so return.");
        }
        jSONObjectM159564a = c39170h.m159564a();
        jSONObjectM159565b = c39170h.m159565b();
        String strM159566c = c39170h.m159566c();
        strM159566c.getClass();
        switch (strM159566c) {
            case "restartIce":
                m4949u(jSONObjectM159564a, jSONObjectM159565b);
                break;
            case "getRouterRtpCapabilities":
                m4947t(jSONObjectM159564a);
                break;
            case "produce":
                m4899S(c39170h, jSONObjectM159565b);
                break;
            case "join":
                m4953w(c39170h, jSONObjectM159564a, jSONObjectM159565b);
                break;
            case "closeConsumer":
                m4941q(jSONObjectM159565b.optString("consumerId"));
                break;
            case "createWebRtcTransport":
                m4951v(c39170h, jSONObjectM159564a);
                break;
        }
    }

    /* renamed from: T */
    public final boolean m4900T(String str) {
        return this.f3521w.containsKey(str + "-camera");
    }

    /* renamed from: V */
    public boolean m4902V(boolean z11, C0052a c0052a) {
        this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishScreenVideo--enter, parameters: isEnable=" + z11);
        if (!this.f3513o) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishScreenVideo--don't join room , so return false.");
            return false;
        }
        if (!z11) {
            C37295c c37295c = this.f3511m;
            if (c37295c != null) {
                this.f3524z.mo162502i(c37295c.m153297c(), VideoType.SHARE, RKConferenceEngineVideoState.STOPED);
            }
            this.f3486A.m162493j();
            this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishScreenVideo--execute disposeShareTrack");
            this.f3495J.mo132938m();
            if (this.f3508j != null) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishScreenVideo--execute deskProducer.close() producerClosed-- start");
                this.f3508j.close();
                this.f3508j = null;
                this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishScreenVideo--execute deskProducer.close() producerClosed-- end");
            }
            String str = (String) this.f3520v.get("share");
            if (str != null) {
                this.f3503e.mo154556c(str);
                this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishScreenVideo--execute protocol.sendCloseProducer().");
            } else {
                this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishScreenVideo--CloseProducer  produceId is null ");
            }
        } else {
            if (this.f3508j != null) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishScreenVideo--producer has been started, so return false.");
                return false;
            }
            try {
                if (!this.f3502d.isLoaded()) {
                    this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishScreenVideo--mediasoupDevice is not loaded, so return false.");
                    return false;
                }
                if (!this.f3502d.canProduce("video")) {
                    this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishScreenVideo--cannot produce video, so return false.");
                    return false;
                }
                int i11 = c0052a.f120e;
                this.f3488C = i11;
                if (i11 < 3) {
                    this.f3496K.m163112k();
                }
                C0053b size = c0052a.f118c.getSize();
                MediaStreamTrack mediaStreamTrackMo132940n = this.f3495J.mo132940n(this.f3498M, size.m150f(), size.m149e(), 1);
                if (mediaStreamTrackMo132940n == null) {
                    return false;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("share", true);
                } catch (JSONException unused) {
                }
                this.f3508j = this.f3504f.produce(new Producer.Listener() { // from class: c10.q
                    @Override // com.rkcloud.msclient.Producer.Listener
                    public final void onTransportClose(Producer producer) {
                        this.f3474a.m4915c0(producer);
                    }
                }, mediaStreamTrackMo132940n, null, null, jSONObject.toString());
                this.f3524z.mo162502i(this.f3511m.m153297c(), VideoType.SHARE, RKConferenceEngineVideoState.STARTED);
                this.f3486A.m162496m();
            } catch (MSException e11) {
                this.f3486A.m162493j();
                this.f3501c.mo153256b("RKCloudRTCEngine", "enablePublishScreenVideo--exception, info: " + e11.getMessage());
                this.f3495J.mo132938m();
                return false;
            }
        }
        return true;
    }

    /* renamed from: W */
    public boolean m4903W(boolean z11, String str) {
        this.f3501c.mo153259d("RKCloudRTCEngine", String.format("enableSubscribeAudio--enter, parameters: isEnable=%s, userId=%s", Boolean.valueOf(z11), str));
        String str2 = "enableSubscribeAudio(" + z11 + "," + str + ")";
        if (!this.f3512n) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "enableSubscribeAudio--RTC SDK has not init, so return false.");
            return false;
        }
        if (str.isEmpty()) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "enableSubscribeAudio--params is error, so return false.");
            return false;
        }
        C37300h c37300h = (C37300h) this.f3518t.get(str);
        if (c37300h == null) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "enableSubscribeAudio--can't find peer object, so return false, peerId: " + str);
            return false;
        }
        if (!c37300h.m153383l()) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "enableSubscribeAudio--peerInfo.isPublishAudio()==false return, peerId: " + str);
            return false;
        }
        ConsumerState consumerStateM153372a = c37300h.m153372a();
        if (z11) {
            ConsumerState consumerState = ConsumerState.IDLE;
            if (consumerStateM153372a != consumerState) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "enableSubscribeAudio-- ConsumerState = " + consumerStateM153372a.name() + " so return true");
                return true;
            }
            c37300h.m153386o(ConsumerState.CONSUMING);
            C38053f c38053f = new C38053f(str, "audio", 0, 0);
            ArrayList arrayList = new ArrayList();
            arrayList.add(c38053f);
            C38052e c38052e = new C38052e(arrayList);
            this.f3501c.mo153259d("RKCloudRTCEngine", "enableSubscribeAudio--ConsumerArray " + c38052e.m156742a());
            int iMo154555b = this.f3503e.mo154555b(c38052e);
            if (iMo154555b != 0) {
                this.f3501c.mo153258c("RKCloudRTCEngine", str2 + " sendConsumer fail " + iMo154555b);
                c37300h.m153386o(consumerState);
                return false;
            }
        } else {
            String strM153376e = c37300h.m153376e();
            if (TextUtils.isEmpty(strM153376e)) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "enableSubscribeAudio--can't find consumerId, so return false.");
                return false;
            }
            this.f3501c.mo153259d("RKCloudRTCEngine", "enableSubscribeAudio--execute protocol.sendCloseConsumer().");
            int iMo154560e = this.f3503e.mo154560e(strM153376e);
            if (iMo154560e != 0) {
                this.f3501c.mo153258c("RKCloudRTCEngine", str2 + " sendCloseConsumer fail " + iMo154560e);
                return false;
            }
            c37300h.m153386o(ConsumerState.IDLE);
        }
        this.f3501c.mo153259d("RKCloudRTCEngine", str2 + " success ");
        return true;
    }

    /* renamed from: X */
    public boolean m4904X(boolean z11, String str, String str2) {
        int code;
        this.f3501c.mo153259d("RKCloudRTCEngine", String.format("enableSubscribeVideo--enter, parameters: isEnable=%s, userId=%s, type=%s", Boolean.valueOf(z11), str, str2));
        String str3 = "enableSubscribeVideo(" + z11 + "," + str + "," + str2 + ")";
        if (!this.f3512n) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "enableSubscribeVideo--RTC SDK has not init, so return false.");
            return false;
        }
        if (str.isEmpty() || !(TextUtils.equals(str2, "video") || TextUtils.equals(str2, "share"))) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "enableSubscribeVideo--params is error, so return false.");
            return false;
        }
        C37300h c37300h = (C37300h) this.f3518t.get(str);
        if (c37300h == null) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "enableSubscribeVideo--can't find peer object, so return false, peerId: " + str);
            return false;
        }
        if (!(TextUtils.equals(str2, "video") ? c37300h.m153385n() : c37300h.m153384m())) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "enableSubscribeVideo--peerInfo.isPublish==false return, peerId: " + str + ",type:" + str2);
            return false;
        }
        ConsumerState consumerStateM153380i = TextUtils.equals(str2, "video") ? c37300h.m153380i() : c37300h.m153379h();
        if (z11) {
            if (TextUtils.equals(str2, "video")) {
                if (consumerStateM153380i != ConsumerState.IDLE) {
                    this.f3501c.mo153258c("RKCloudRTCEngine", "enableSubscribeVideo-- ConsumerState = " + consumerStateM153380i.name() + " so return true");
                    return true;
                }
                c37300h.m153371B(ConsumerState.CONSUMING);
                RKCloudConfVideoStreamType rKCloudConfVideoStreamType = (RKCloudConfVideoStreamType) this.f3523y.get(str);
                if (rKCloudConfVideoStreamType == null) {
                    rKCloudConfVideoStreamType = this.f3522x;
                }
                code = rKCloudConfVideoStreamType.getCode();
            } else {
                if (consumerStateM153380i != ConsumerState.IDLE) {
                    this.f3501c.mo153258c("RKCloudRTCEngine", "enableSubscribeVideo-- ConsumerState = " + consumerStateM153380i.name() + " so return true");
                    return true;
                }
                c37300h.m153370A(ConsumerState.CONSUMING);
                code = 0;
            }
            C38053f c38053f = new C38053f(str, str2, code, 2);
            ArrayList arrayList = new ArrayList();
            arrayList.add(c38053f);
            C38052e c38052e = new C38052e(arrayList);
            this.f3501c.mo153259d("RKCloudRTCEngine", "enableSubscribeVideo--ConsumerArray " + c38052e.m156742a());
            int iMo154555b = this.f3503e.mo154555b(c38052e);
            if (iMo154555b != 0) {
                this.f3501c.mo153258c("RKCloudRTCEngine", str3 + " sendConsumer fail " + iMo154555b);
                if (TextUtils.equals(str2, "video")) {
                    c37300h.m153371B(ConsumerState.IDLE);
                } else {
                    c37300h.m153370A(ConsumerState.IDLE);
                }
                return false;
            }
        } else {
            String strM153378g = TextUtils.equals(str2, "video") ? c37300h.m153378g() : c37300h.m153377f();
            m4894N(str, str2);
            this.f3486A.m162491h(str, str2);
            if (TextUtils.isEmpty(strM153378g)) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "enableSubscribeVideo--can't find consumerId, so return false.");
                return false;
            }
            this.f3501c.mo153259d("RKCloudRTCEngine", "enableSubscribeVideo--execute protocol.sendCloseConsumer().");
            int iMo154560e = this.f3503e.mo154560e(strM153378g);
            if (iMo154560e != 0) {
                this.f3501c.mo153258c("RKCloudRTCEngine", str3 + " sendCloseConsumer fail " + iMo154560e);
                return false;
            }
            if (TextUtils.equals(str2, "video")) {
                c37300h.m153371B(ConsumerState.IDLE);
            } else {
                c37300h.m153370A(ConsumerState.IDLE);
            }
        }
        this.f3501c.mo153259d("RKCloudRTCEngine", str3 + " success ");
        return true;
    }

    @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29944b0
    /* renamed from: b */
    public void mo4911b(String str, String str2, int i11, int i12, int i13) {
        this.f3501c.mo153259d("RKCloudRTCEngine", "onVideoSizeChanged--enter, uid=" + str + ",width=" + i11 + ",height=" + i12 + ",rotation=" + i13);
        this.f3515q.mo4963b(str, str2, i11, i12, i13);
    }

    /* renamed from: b0 */
    public String m4912b0() {
        if (this.f3506h != null) {
            try {
                return this.f3506h.getStats();
            } catch (Exception e11) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "getAudioProducerStatus catch " + e11.getMessage());
            }
        }
        return "";
    }

    @Override // v10.InterfaceC40612a
    /* renamed from: c */
    public void mo4914c(List list) {
        this.f3515q.mo4964c(list);
    }

    /* renamed from: c0 */
    public final /* synthetic */ void m4915c0(Producer producer) {
        this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishScreenVideo--onTransportClose--enter, producerId: " + producer.getId());
    }

    @Override // e10.InterfaceC32686b
    /* renamed from: d */
    public void mo4916d(String str) {
        this.f3515q.mo4961a(524, str);
    }

    /* renamed from: d0 */
    public final void m4917d0(JSONObject jSONObject) {
        if (jSONObject.has("codecs")) {
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("codecs");
                int i11 = 0;
                while (true) {
                    if (i11 >= jSONArray.length()) {
                        i11 = -1;
                        break;
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                    if (jSONObject2.has("mimeType") && "video/VP8".equalsIgnoreCase(jSONObject2.optString("mimeType"))) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (-1 != i11) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(0);
                    jSONArray.put(0, jSONArray.getJSONObject(i11));
                    jSONArray.put(i11, jSONObject3);
                }
            } catch (JSONException e11) {
                this.f3501c.mo153256b("RKCloudRTCEngine", "getRouterRtpCapabilities  vp8First -- JSONException  " + e11.getMessage());
            }
        }
    }

    @Override // m10.InterfaceC37606c
    /* renamed from: e */
    public void mo4918e(final C39168f c39168f) {
        this.f3501c.mo153259d("RKCloudRTCEngine", "onRoomNotification-- " + c39168f);
        this.f3496K.m163107e(new Runnable() { // from class: c10.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f3482a.m4929j0(c39168f);
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0138  */
    @Override // m10.InterfaceC37606c
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo4920f(C39167e c39167e) {
        char c11 = 5;
        int i11 = 0;
        char c12 = 1;
        this.f3501c.mo153258c("RKCloudRTCEngine", String.format("onRoomError--enter, method[%s], responseId[%s], errorCode[%s],  errorReason[%s], extData[%s]", c39167e.m159538d(), c39167e.m159539e(), Integer.valueOf(c39167e.m159535a()), c39167e.m159536b(), c39167e.m159537c()));
        JSONObject jSONObjectM159537c = c39167e.m159537c();
        String strM159538d = c39167e.m159538d();
        strM159538d.getClass();
        switch (strM159538d.hashCode()) {
            case -1775201796:
                if (!strM159538d.equals("restartIce")) {
                    c11 = 65535;
                    break;
                } else {
                    c11 = 0;
                    break;
                }
            case -1725808379:
                if (strM159538d.equals("getRouterRtpCapabilities")) {
                    c11 = 1;
                    break;
                }
                break;
            case -403112053:
                if (strM159538d.equals("setConsumerPreferredLayers")) {
                    c11 = 2;
                    break;
                }
                break;
            case -309474080:
                if (strM159538d.equals("produce")) {
                    c11 = 3;
                    break;
                }
                break;
            case 3267882:
                if (strM159538d.equals("join")) {
                    c11 = 4;
                    break;
                }
                break;
            case 248158634:
                if (!strM159538d.equals("closeProducer")) {
                }
                break;
            case 1100659360:
                if (strM159538d.equals("createWebRtcTransport")) {
                    c11 = 6;
                    break;
                }
                break;
            case 1769949426:
                if (strM159538d.equals("connectWebRtcTransport")) {
                    c11 = 7;
                    break;
                }
                break;
        }
        switch (c11) {
            case 0:
                i11 = 517;
                break;
            case 1:
            case 4:
            case 6:
            case 7:
                this.f3501c.mo153258c("RKCloudRTCEngine", "onRoomError--execute leaveRoom(true)");
                this.f3514p.post(new RunnableC3077p(this));
                i11 = 503;
                break;
            case 2:
                i11 = 520;
                break;
            case 3:
                String strOptString = jSONObjectM159537c.optString("kind");
                if (TextUtils.equals(strOptString, "video")) {
                    JSONObject jSONObjectOptJSONObject = jSONObjectM159537c.optJSONObject("appData");
                    if (jSONObjectM159537c.has("appData") && jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("share")) {
                        strOptString = "share";
                    }
                }
                strOptString.getClass();
                switch (strOptString.hashCode()) {
                    case 93166550:
                        if (!strOptString.equals("audio")) {
                            c12 = 65535;
                            break;
                        } else {
                            c12 = 0;
                            break;
                        }
                    case 109400031:
                        if (!strOptString.equals("share")) {
                        }
                        break;
                    case 112202875:
                        if (strOptString.equals("video")) {
                            c12 = 2;
                            break;
                        }
                        break;
                }
                switch (c12) {
                    case 0:
                        i11 = 504;
                        break;
                    case 1:
                        i11 = 506;
                        break;
                    case 2:
                        i11 = 505;
                        break;
                }
            case 5:
                String strOptString2 = jSONObjectM159537c.optString("kind");
                if (TextUtils.equals(strOptString2, "video")) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectM159537c.optJSONObject("appData");
                    if (jSONObjectM159537c.has("appData") && jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has("share")) {
                        strOptString2 = "share";
                    }
                }
                strOptString2.getClass();
                switch (strOptString2.hashCode()) {
                    case 93166550:
                        if (!strOptString2.equals("audio")) {
                            c12 = 65535;
                            break;
                        } else {
                            c12 = 0;
                            break;
                        }
                    case 109400031:
                        if (!strOptString2.equals("share")) {
                        }
                        break;
                    case 112202875:
                        if (strOptString2.equals("video")) {
                            c12 = 2;
                            break;
                        }
                        break;
                }
                switch (c12) {
                    case 0:
                        i11 = 507;
                        break;
                    case 1:
                        i11 = 515;
                        break;
                    case 2:
                        i11 = 508;
                        break;
                }
        }
        if (i11 != 0) {
            this.f3515q.mo4961a(i11, AbstractC32374a.m131938a(i11));
        }
    }

    @Override // m10.InterfaceC37606c
    /* renamed from: g */
    public void mo4922g(final C39170h c39170h) {
        this.f3501c.mo153259d("RKCloudRTCEngine", "onRoomResponse--  " + c39170h);
        this.f3496K.m163107e(new Runnable() { // from class: c10.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f3484a.m4898R(c39170h);
            }
        });
    }

    /* renamed from: g0 */
    public boolean m4923g0(final boolean z11) {
        return this.f3496K.m163109g(new Callable() { // from class: c10.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f3439a.m4960z0(z11);
            }
        });
    }

    @Override // m10.InterfaceC37606c
    /* renamed from: h */
    public void mo4924h(final C39169g c39169g) {
        this.f3501c.mo153259d("RKCloudRTCEngine", "onRoomRequest--enter, method[" + c39169g.m159545d() + "]");
        this.f3496K.m163107e(new Runnable() { // from class: c10.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f3456a.m4897Q(c39169g);
            }
        });
    }

    /* renamed from: h0 */
    public List m4925h0() {
        ArrayList arrayList = new ArrayList();
        try {
            return C40411a.m164277b(this.f3519u);
        } catch (Exception e11) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "getConsumerStats catch " + e11.getMessage());
            return arrayList;
        }
    }

    /* renamed from: i0 */
    public final /* synthetic */ void m4927i0(Producer producer) {
        this.f3501c.mo153258c("RKCloudRTCEngine", String.format("enablePublishVideo--camProducer onTransportClose--enter,  parameters:  producerId=%s", producer.getId()));
    }

    /* renamed from: j0 */
    public final /* synthetic */ void m4929j0(C39168f c39168f) {
        if (!this.f3513o) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "onRoomNotification--hasn't join room, so return.");
        }
        String strM159541b = c39168f.m159541b();
        strM159541b.getClass();
        switch (strM159541b) {
            case "producerClosed":
                m4877B0(c39168f);
                break;
            case "consumerLayersChanged":
                m4919e0(c39168f);
                break;
            case "consumerClosed":
                m4896P(c39168f);
                break;
            case "consumerPaused":
            case "consumerScore":
            case "consumerResumed":
            case "activeSpeaker":
                break;
            case "newProducer":
                m4944r0(c39168f);
                break;
            case "peerClosed":
                m4950u0(c39168f);
                break;
            case "newPeer":
                m4938o0(c39168f);
                break;
            case "peerKicked":
                m4956x0(c39168f);
                break;
            default:
                this.f3501c.mo153259d("RKCloudRTCEngine", "onRoomNotification--enter default " + c39168f);
                break;
        }
    }

    /* renamed from: l */
    public final C29954g0 m4932l(String str, String str2) {
        return (C29954g0) this.f3494I.get(str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2);
    }

    /* renamed from: l0 */
    public boolean m4933l0(boolean z11) {
        this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishAudio--enter, isEnable=" + z11);
        if (!this.f3513o) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishAudio--don't join room , so return false.");
            return false;
        }
        if (this.f3504f == null) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishAudio--SendTransport hasn't ready, so return false.");
            return false;
        }
        if (z11) {
            try {
                if (!this.f3502d.isLoaded()) {
                    this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishAudio--mediasoupDevice has not loaded, so return false.");
                    return false;
                }
                if (!this.f3502d.canProduce("audio")) {
                    this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishAudio--cannot produce audio, so return false.");
                    return false;
                }
                if (!this.f3495J.mo132935k()) {
                    this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishAudio--startRecording fail , so return false.");
                    return false;
                }
                if (this.f3506h == null) {
                    this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishAudio--localAudioTrack is null, so execute createAudioTrace().");
                    try {
                        this.f3506h = this.f3504f.produce(new Producer.Listener() { // from class: c10.b
                            @Override // com.rkcloud.msclient.Producer.Listener
                            public final void onTransportClose(Producer producer) {
                                this.f3438a.m4939p(producer);
                            }
                        }, this.f3495J.mo132941s(this.f3498M, C32944d.f126941a), null, null, null);
                        this.f3524z.mo162501e(this.f3511m.m153297c(), RKConferenceEngineAudioState.STARTED);
                    } catch (MSException e11) {
                        this.f3501c.mo153256b("RKCloudRTCEngine", "enablePublishAudio--exception, info: " + e11.getMessage());
                        this.f3495J.mo132934k(this.f3498M, C32944d.f126941a);
                    }
                    this.f3486A.m162495l();
                }
                this.f3501c.mo153259d("RKCloudRTCEngine", String.format("enablePublishAudio--audioProducer id=%s", this.f3506h.getId()));
            } catch (MSException e12) {
                this.f3501c.mo153256b("RKCloudRTCEngine", "enablePublishAudio--exception, info: " + e12.getMessage());
                this.f3495J.mo132934k(this.f3498M, C32944d.f126941a);
                return false;
            }
        } else {
            this.f3495J.mo132937l();
            if (!this.f3495J.mo132930b() && !this.f3495J.mo132932h()) {
                if (this.f3506h != null) {
                    this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishAudio--execute audioProducer.close() producerClosed-- start");
                    this.f3486A.m162492i();
                    this.f3506h.close();
                    this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishAudio--execute audioProducer.close() producerClosed-- success");
                    this.f3506h = null;
                }
                this.f3495J.mo132934k(this.f3498M, C32944d.f126941a);
                this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishAudio--execute peerConnectionUtils.closeAudioCapture().");
                String str = (String) this.f3520v.get("audio");
                if (str != null) {
                    this.f3503e.mo154556c(str);
                    this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishAudio--execute protocol.sendCloseProducer().");
                } else {
                    this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishAudio--CloseProducer  produceId is null ");
                }
                this.f3524z.mo162501e(this.f3511m.m153297c(), RKConferenceEngineAudioState.STOPED);
            }
        }
        this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishAudio-- success.");
        return true;
    }

    /* renamed from: m0 */
    public String m4935m0() {
        RecvTransport recvTransport = this.f3505g;
        if (recvTransport != null) {
            try {
                return recvTransport.getStats();
            } catch (Exception e11) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "getRecvTransportStats catch " + e11.getMessage());
            }
        }
        return "";
    }

    /* renamed from: n0 */
    public final void m4936n0(String str) {
        this.f3521w.remove(str + "-camera");
    }

    /* renamed from: o */
    public final /* synthetic */ void m4937o(Consumer consumer) {
        this.f3501c.mo153258c("RKCloudRTCEngine", String.format("onRoomRequest--onTransportClose--enter, parameters:  id=%s, kind=%s, appData=%s", consumer.getId(), consumer.getKind(), consumer.getAppData()));
        C37299g c37299g = (C37299g) this.f3519u.get(consumer.getId());
        if (c37299g != null) {
            this.f3486A.m162491h(c37299g.m153368b(), c37299g.m153369c());
        }
        this.f3519u.remove(consumer.getId());
    }

    /* renamed from: p */
    public final /* synthetic */ void m4939p(Producer producer) {
        this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishAudio--onTransportClose--enter");
    }

    /* renamed from: p0 */
    public boolean m4940p0(final boolean z11) {
        return this.f3496K.m163109g(new Callable() { // from class: c10.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f3442a.m4879C0(z11);
            }
        });
    }

    /* renamed from: q */
    public final void m4941q(String str) {
        this.f3501c.mo153258c("RKCloudRTCEngine", "consumerClosed-- start " + str);
        C37299g c37299g = (C37299g) this.f3519u.get(str);
        if (c37299g != null) {
            Consumer consumerM153367a = c37299g.m153367a();
            if (consumerM153367a == null) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "consumerClosed--, can't find consumerId " + str + "object, so  return.");
                return;
            }
            this.f3486A.m162491h(c37299g.m153368b(), c37299g.m153369c());
            String strM153369c = c37299g.m153369c();
            strM153369c.getClass();
            switch (strM153369c) {
                case "audio":
                    this.f3524z.mo162501e(c37299g.m153368b(), RKConferenceEngineAudioState.STOPED);
                    break;
                case "share":
                    this.f3524z.mo162502i(c37299g.m153368b(), VideoType.SHARE, RKConferenceEngineVideoState.STOPED);
                    break;
                case "video":
                    this.f3524z.mo162502i(c37299g.m153368b(), VideoType.VIDEO, RKConferenceEngineVideoState.STOPED);
                    break;
            }
            consumerM153367a.close();
            this.f3501c.mo153258c("RKCloudRTCEngine", "consumerClosed-- end " + str + " success");
            this.f3519u.remove(str);
        }
    }

    /* renamed from: q0 */
    public String m4942q0() {
        SendTransport sendTransport = this.f3504f;
        if (sendTransport != null) {
            try {
                return sendTransport.getStats();
            } catch (Exception e11) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "getSendTransportStats catch " + e11.getMessage());
            }
        }
        return "";
    }

    /* renamed from: r */
    public final /* synthetic */ void m4943r(String str, RKCloudConfVideoStreamType rKCloudConfVideoStreamType, String str2) {
        this.f3501c.mo153259d("RKCloudRTCEngine", String.format("setRemoteVideoStreamType--execute  ,  userId: %s, consumerId: %s , result: %s", str2, str, Integer.valueOf(this.f3503e.mo154550a(str, rKCloudConfVideoStreamType.getCode(), 2))));
    }

    /* renamed from: s */
    public final void m4945s(String str, C35242a c35242a) {
        this.f3521w.put(str + "-camera", c35242a);
    }

    /* renamed from: s0 */
    public boolean m4946s0(boolean z11) {
        this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishScreenAudio--isEnable = " + z11);
        if (!this.f3513o) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishScreenAudio--don't join room , so return false.");
            return false;
        }
        if (this.f3504f == null) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishAudio--SendTransport hasn't ready, so return false.");
            return false;
        }
        if (z11) {
            try {
                if (!this.f3502d.isLoaded()) {
                    this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishScreenAudio--mediasoupDevice has not loaded, so return false.");
                    return false;
                }
                if (!this.f3502d.canProduce("audio")) {
                    this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishScreenAudio--cannot produce audio, so return false.");
                    return false;
                }
                if (!this.f3495J.mo132931e()) {
                    this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishScreenAudio--startScreenCaptureAudio fail, so return false.");
                    return false;
                }
                if (this.f3506h == null) {
                    this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishScreenAudio--localAudioTrack is null, so execute createAudioTrace().");
                    this.f3506h = this.f3504f.produce(new Producer.Listener() { // from class: c10.r
                        @Override // com.rkcloud.msclient.Producer.Listener
                        public final void onTransportClose(Producer producer) {
                            this.f3475a.m4892L(producer);
                        }
                    }, this.f3495J.mo132941s(this.f3498M, C32944d.f126941a), null, null, null);
                    this.f3486A.m162495l();
                    this.f3524z.mo162501e(this.f3511m.m153297c(), RKConferenceEngineAudioState.STARTED);
                }
                this.f3501c.mo153259d("RKCloudRTCEngine", String.format("enablePublishScreenAudio--audioProducer id=%s", this.f3506h.getId()));
            } catch (MSException e11) {
                this.f3501c.mo153256b("RKCloudRTCEngine", "enablePublishScreenAudio--exception, info: " + e11.getMessage());
                this.f3495J.mo132934k(this.f3498M, C32944d.f126941a);
                return false;
            }
        } else {
            this.f3495J.mo132933j();
            if (!this.f3495J.mo132930b() && !this.f3495J.mo132932h()) {
                if (this.f3506h != null) {
                    this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishScreenAudio--execute audioProducer.close() producerClosed-- start");
                    this.f3486A.m162492i();
                    this.f3506h.close();
                    this.f3506h = null;
                    this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishScreenAudio--execute audioProducer.close() producerClosed--success");
                }
                this.f3495J.mo132934k(this.f3498M, C32944d.f126941a);
                this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishScreenAudio--execute peerConnectionUtils.closeAudioCapture().");
                String str = (String) this.f3520v.get("audio");
                if (str != null) {
                    this.f3503e.mo154556c(str);
                    this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishScreenAudio--execute protocol.sendCloseProducer().");
                } else {
                    this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishScreenAudio--CloseProducer  produceId is null ");
                }
                this.f3524z.mo162501e(this.f3511m.m153297c(), RKConferenceEngineAudioState.STOPED);
            }
        }
        return true;
    }

    /* renamed from: t */
    public void m4947t(JSONObject jSONObject) {
        this.f3502d = new Device();
        if (!C2851f.f2827a.m3118a(Name.DUAL_STREAM_H_264)) {
            m4917d0(jSONObject);
        }
        this.f3501c.mo153259d("RKCloudRTCEngine", "getRouterRtpCapabilities-- mediasoupDevice final load " + jSONObject);
        try {
            this.f3502d.load(jSONObject.toString(), this.f3491F);
            if (this.f3511m == null) {
                this.f3501c.mo153259d("RKCloudRTCEngine", String.format("onRoomResponse--method[%s], current userInfo is null, so return .", "getRouterRtpCapabilities"));
            } else {
                this.f3503e.mo154552a(false, true);
                this.f3503e.mo154552a(false, false);
            }
        } catch (Exception e11) {
            this.f3501c.mo153256b("RKCloudRTCEngine", "getRouterRtpCapabilities Device.load error " + e11);
        }
    }

    /* renamed from: t0 */
    public String m4948t0() {
        Producer producer = this.f3508j;
        if (producer != null) {
            try {
                return producer.getStats();
            } catch (Exception e11) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "getShareProducerStatus catch " + e11.getMessage());
            }
        }
        return "";
    }

    /* renamed from: v */
    public void m4951v(C39170h c39170h, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("id");
        String strOptString2 = jSONObject.optString("iceParameters");
        String strOptString3 = jSONObject.optString("iceCandidates");
        String strOptString4 = jSONObject.optString("dtlsParameters");
        try {
            if (c39170h.m159565b().optBoolean("produce")) {
                this.f3509k = true;
                this.f3504f = this.f3502d.createSendTransport(this.f3492G, strOptString, strOptString2, strOptString3, strOptString4, this.f3491F, null);
            } else {
                this.f3510l = true;
                this.f3505g = this.f3502d.createRecvTransport(this.f3493H, strOptString, strOptString2, strOptString3, strOptString4, this.f3491F, c39170h.m159564a().toString());
            }
        } catch (Exception e11) {
            this.f3501c.mo153256b("RKCloudRTCEngine", "createWebRtcTransport  error " + e11);
        }
        boolean z11 = this.f3509k;
        boolean z12 = this.f3510l;
        if (z11 && z12) {
            try {
                this.f3503e.mo154559d(this.f3511m.m153298d(), "android", this.f3511m.m153295a(), this.f3502d.getRtpCapabilities());
            } catch (MSException e12) {
                this.f3501c.mo153256b("RKCloudRTCEngine", "createWebRtcTransport getRtpCapabilities  error " + e12.getMessage());
            }
        }
    }

    /* renamed from: v0 */
    public boolean m4952v0(final boolean z11) {
        return this.f3496K.m163109g(new Callable() { // from class: c10.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f3447a.m4883E0(z11);
            }
        });
    }

    /* renamed from: w0 */
    public String m4954w0() {
        Producer producer = this.f3507i;
        if (producer != null) {
            try {
                return producer.getStats();
            } catch (Exception e11) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "getVideoProducerStatus catch " + e11.getMessage());
            }
        }
        return "";
    }

    /* renamed from: x */
    public void m4955x(boolean z11, long j11) {
        this.f3501c.mo153258c("RKCloudRTCEngine", "enableAudioVolumeIndication--: isEnable = " + z11 + ",cycleTime = " + j11);
        if (!z11) {
            this.f3496K.m163113l();
            return;
        }
        if (j11 < 1000) {
            j11 = 1000;
        }
        this.f3496K.m163106d(j11, this);
    }

    /* renamed from: y */
    public boolean m4957y(VideoDisplayConfig videoDisplayConfig) {
        this.f3501c.mo153259d("RKCloudRTCEngine", "setVideoDisPlay--enter,   " + videoDisplayConfig);
        if (!this.f3512n) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "setVideoDisPlay--RTC SDK has not init, so return false.");
            return false;
        }
        if (videoDisplayConfig == null) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "setVideoDisPlay--null == config, so return false.");
            return false;
        }
        if (videoDisplayConfig.f113637a.isEmpty()) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "setVideoDisPlay--userId.isEmpty(), so return false.");
            return false;
        }
        VideoType videoType = videoDisplayConfig.f113639c;
        if (videoType == null) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "setVideoDisPlay--null == config.videoType, so return false.");
            return false;
        }
        if (videoDisplayConfig.f113638b == null) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "setVideoDisPlay--displayView is null, so return false.");
            return false;
        }
        if (videoDisplayConfig.f113640d == null) {
            videoDisplayConfig.f113640d = VideoDisplayConfig.ScalingType.SCALE_ASPECT_FIT;
        }
        C29954g0 c29954g0M4932l = m4932l(videoDisplayConfig.f113637a, videoType.name().toLowerCase());
        if (c29954g0M4932l != null) {
            return c29954g0M4932l.m121380s(this.f3500b, videoDisplayConfig);
        }
        this.f3501c.mo153258c("RKCloudRTCEngine", "setVideoDisPlay-- not create VideoRendererView .");
        return false;
    }

    /* renamed from: y0 */
    public boolean m4958y0(boolean z11) {
        this.f3501c.mo153259d("RKCloudRTCEngine", String.format("enablePublishVideo--enter, isEnable: %s", Boolean.valueOf(z11)));
        if (!this.f3513o) {
            this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishVideo--don't join room , so return false.");
            return false;
        }
        String str = this.f3511m.m153297c() + "-video";
        List listMo132920f = null;
        if (!z11) {
            this.f3524z.mo162502i(this.f3511m.m153297c(), VideoType.VIDEO, RKConferenceEngineVideoState.STOPED);
            this.f3486A.m162494k();
            if (this.f3507i != null) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishVideo--execute camProducer.close() producerClosed-- start");
                this.f3507i.close();
                this.f3507i = null;
                this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishVideo--execute camProducer.close() producerClosed-- success");
            }
            this.f3495J.mo132934k(this.f3498M, C32942b.f126936a);
            this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishVideo--execute localVideoTrack.dispose(), and set localVideoTrack's  value is null .");
            String str2 = (String) this.f3520v.get("video");
            if (str2 != null) {
                this.f3503e.mo154556c(str2);
                this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishVideo--execute protocol.sendCloseProducer().");
            } else {
                this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishVideo--CloseProducer  produceId is null ");
            }
            m4894N(this.f3511m.m153297c(), "video");
        } else {
            if (this.f3507i != null) {
                this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishVideo--producer has been started, so return false.");
                return false;
            }
            try {
                if (!this.f3502d.isLoaded()) {
                    this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishVideo--mediasoupDevice is not loaded");
                    return false;
                }
                if (!this.f3502d.canProduce("video")) {
                    this.f3501c.mo153258c("RKCloudRTCEngine", "enablePublishVideo--cannot produce video, so return false.");
                    return false;
                }
                VideoTrack videoTrackMo132936l = this.f3495J.mo132936l(this.f3498M, C32942b.f126936a);
                if (this.f3487B) {
                    listMo132920f = C32685a.m132894e().mo132920f();
                    this.f3501c.mo153259d("RKCloudRTCEngine", "enablePublishVideo: --  encodings.size() = " + listMo132920f.size());
                }
                this.f3507i = this.f3504f.produce(new Producer.Listener() { // from class: c10.n
                    @Override // com.rkcloud.msclient.Producer.Listener
                    public final void onTransportClose(Producer producer) {
                        this.f3468a.m4927i0(producer);
                    }
                }, videoTrackMo132936l, listMo132920f, null, null);
                C29954g0 c29954g0 = (C29954g0) this.f3494I.get(str);
                if (c29954g0 != null) {
                    c29954g0.m121379r(videoTrackMo132936l);
                } else {
                    C29954g0 c29954g02 = new C29954g0(str, this, C32689e.m132907a(), this.f3501c);
                    this.f3494I.put(str, c29954g02);
                    c29954g02.m121379r(videoTrackMo132936l);
                }
                this.f3524z.mo162502i(this.f3511m.m153297c(), VideoType.VIDEO, RKConferenceEngineVideoState.STARTED);
                this.f3486A.m162497n();
            } catch (Exception e11) {
                this.f3501c.mo153256b("RKCloudRTCEngine", "enablePublishVideo--exception, info: " + e11.getMessage());
                this.f3495J.mo132934k(this.f3498M, C32942b.f126936a);
                this.f3501c.mo153256b("RKCloudRTCEngine", "enablePublishVideo--exception, because localVideoTrack is not null, so  execute  localVideoTrack.dispose()");
                return false;
            }
        }
        return true;
    }

    /* renamed from: z */
    public boolean m4959z(VideoResolution videoResolution, int i11) {
        this.f3488C = i11;
        C0053b size = videoResolution.getSize();
        return this.f3495J.mo132939m(size.m150f(), size.m149e(), 1);
    }

    public C3084w(Context context, InterfaceC37290b interfaceC37290b, C39964a c39964a, InterfaceC39965b interfaceC39965b, InterfaceC3085x interfaceC3085x) {
        this.f3500b = context;
        this.f3501c = interfaceC37290b;
        this.f3486A = c39964a;
        this.f3524z = interfaceC39965b;
        this.f3515q = interfaceC3085x;
        c39964a.m162485b(this);
        this.f3495J = new C33527y(C32685a.m132894e(), interfaceC37290b, true, this);
        this.f3496K = new C40123d(this, interfaceC37290b);
        this.f3503e = new C37605b(interfaceC37290b, this);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: B0 */
    public void m4877B0(C39168f c39168f) {
        String strOptString = c39168f.m159540a().optString("peerId");
        String strOptString2 = c39168f.m159540a().optString("type");
        C37300h c37300h = (C37300h) this.f3518t.get(strOptString);
        if (c37300h == null) {
            this.f3501c.mo153258c("RKCloudRTCEngine", String.format("onRoomNotification--method[%s], can't find peerId[%s] object,  so  return.", "producerClosed", strOptString));
            return;
        }
        strOptString2.getClass();
        char c11 = 65535;
        switch (strOptString2.hashCode()) {
            case 93166550:
                if (strOptString2.equals("audio")) {
                    c11 = 0;
                    break;
                }
                break;
            case 109400031:
                if (strOptString2.equals("share")) {
                    c11 = 1;
                    break;
                }
                break;
            case 112202875:
                if (strOptString2.equals("video")) {
                    c11 = 2;
                    break;
                }
                break;
        }
        String str = "";
        switch (c11) {
            case 0:
                c37300h.m153392u("");
                c37300h.m153386o(ConsumerState.IDLE);
                c37300h.m153393v(false);
                c37300h.m153389r(false);
                str = C37298f.f137679m;
                break;
            case 1:
            case 2:
                if (TextUtils.equals(strOptString2, "video")) {
                    c37300h.m153397z("");
                    c37300h.m153371B(ConsumerState.IDLE);
                    c37300h.m153396y(false);
                    c37300h.m153390s(false);
                    m4936n0(strOptString);
                    str = C37298f.f137680n;
                } else {
                    c37300h.m153395x("");
                    c37300h.m153394w(false);
                    c37300h.m153370A(ConsumerState.IDLE);
                    str = C37298f.f137681o;
                }
                m4894N(strOptString, strOptString2);
                break;
        }
        this.f3501c.mo153259d("RKCloudRTCEngine", String.format("onRoomNotification--enter, method[%s], type[%s], state[%s],  peerId[%s]", "producerClosed", strOptString2, str, strOptString));
        this.f3515q.mo4965h(new C37298f(strOptString, c37300h.m153374c(), str));
    }

    /* renamed from: C0 */
    public final /* synthetic */ Boolean m4879C0(boolean z11) {
        return Boolean.valueOf(m4946s0(z11));
    }

    /* renamed from: E0 */
    public final /* synthetic */ Boolean m4883E0(boolean z11) {
        return Boolean.valueOf(m4958y0(z11));
    }

    /* renamed from: J */
    public final /* synthetic */ void m4891J(long j11, final InterfaceC35026a interfaceC35026a, final String str, final Bitmap bitmap) {
        if (System.currentTimeMillis() - j11 > 1500) {
            interfaceC35026a.mo139049a(0, 0, -3);
        } else {
            this.f3514p.post(new Runnable() { // from class: c10.t
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    AbstractC40412b.m164283f(bitmap, str, interfaceC35026a);
                }
            });
        }
    }

    /* renamed from: N */
    public final void m4894N(String str, String str2) {
        C29954g0 c29954g0M4932l = m4932l(str, str2);
        if (c29954g0M4932l != null) {
            c29954g0M4932l.m121381u();
        }
    }

    /* renamed from: P */
    public void m4896P(C39168f c39168f) {
        m4941q(c39168f.m159540a().optString("consumerId"));
    }

    /* renamed from: S */
    public void m4899S(C39170h c39170h, JSONObject jSONObject) {
        String strOptString = c39170h.m159564a().optString("id");
        String strOptString2 = jSONObject.optString("kind");
        if (TextUtils.equals(strOptString2, "video")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("appData");
            if (jSONObject.has("appData") && jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("share")) {
                strOptString2 = "share";
            }
        }
        this.f3501c.mo153259d("RKCloudRTCEngine", String.format("produce--enter, method[%s], publishId[%s], type[%s]", "produce", strOptString, strOptString2));
        this.f3520v.put(strOptString2, strOptString);
    }

    /* renamed from: Y */
    public final /* synthetic */ Boolean m4905Y(boolean z11, C0052a c0052a) {
        return Boolean.valueOf(m4902V(z11, c0052a));
    }

    /* renamed from: Z */
    public final /* synthetic */ Boolean m4906Z(boolean z11, String str) {
        return Boolean.valueOf(m4903W(z11, str));
    }

    /* renamed from: a0 */
    public final /* synthetic */ Boolean m4910a0(boolean z11, String str, String str2) {
        return Boolean.valueOf(m4904X(z11, str, str2));
    }

    /* renamed from: e0 */
    public void m4919e0(C39168f c39168f) {
        String strOptString = c39168f.m159540a().optString("consumerId");
        C37299g c37299g = (C37299g) this.f3519u.get(strOptString);
        if (c37299g != null) {
            if (c37299g.m153367a() == null) {
                this.f3501c.mo153258c("RKCloudRTCEngine", String.format("onRoomNotification--method[%s], can't find consumerId[%s]  object, so  return.", "consumerLayersChanged", strOptString));
            } else {
                this.f3501c.mo153259d("RKCloudRTCEngine", String.format("onRoomNotification--enter, method[%s], consumerId[%s]", "consumerLayersChanged", strOptString));
            }
        }
    }

    /* renamed from: k */
    public int m4930k(String str, final String str2, final InterfaceC35026a interfaceC35026a) {
        C37295c c37295c;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f3508j != null && (c37295c = this.f3511m) != null && TextUtils.equals(c37295c.m153297c(), str)) {
            return C32685a.m132894e().mo132919f(str2, interfaceC35026a, this.f3514p);
        }
        C29954g0 c29954g0M4932l = m4932l(str, "share");
        if (c29954g0M4932l == null) {
            this.f3501c.mo153259d("RKCloudRTCEngine", "screenShot--: renderer is null");
            interfaceC35026a.mo139049a(0, 0, -3);
            return -1;
        }
        c29954g0M4932l.m121378q(new EglRenderer.FrameListener() { // from class: c10.m
            @Override // org.webrtc.EglRenderer.FrameListener
            public final void onFrame(Bitmap bitmap) {
                this.f3464a.m4934m(jCurrentTimeMillis, interfaceC35026a, str2, bitmap);
            }
        }, 1.0f);
        return 0;
    }

    /* renamed from: m */
    public final /* synthetic */ void m4934m(long j11, final InterfaceC35026a interfaceC35026a, final String str, final Bitmap bitmap) {
        if (System.currentTimeMillis() - j11 > 1500) {
            interfaceC35026a.mo139049a(0, 0, -3);
        } else {
            this.f3514p.post(new Runnable() { // from class: c10.s
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    AbstractC40412b.m164283f(bitmap, str, interfaceC35026a);
                }
            });
        }
    }

    /* renamed from: o0 */
    public void m4938o0(C39168f c39168f) {
        String strOptString = c39168f.m159540a().optString("id");
        String strOptString2 = c39168f.m159540a().optString("displayName");
        String strOptString3 = c39168f.m159540a().optString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND);
        String strOptString4 = c39168f.m159540a().optString("device");
        this.f3501c.mo153259d("RKCloudRTCEngine", String.format("onRoomNotification--enter, method[%s], peerId[%s], displayName[%s] , ext[%s]", "newPeer", strOptString, strOptString2, strOptString3));
        if (this.f3518t.containsKey(strOptString)) {
            this.f3501c.mo153258c("RKCloudRTCEngine", String.format("onRoomNotification--method[%s], peers has contain peerId[%s],  so  return.", "newPeer", strOptString));
            return;
        }
        C37298f c37298f = new C37298f(strOptString, strOptString2, C37298f.f137674h);
        c37298f.m153362h(strOptString3);
        c37298f.m153361g(strOptString4);
        this.f3518t.put(strOptString, new C37300h(strOptString, strOptString2, strOptString4, false, false, false));
        this.f3515q.mo4965h(c37298f);
    }

    /* renamed from: r0 */
    public void m4944r0(C39168f c39168f) {
        String str;
        JSONObject jSONObjectM159540a = c39168f.m159540a();
        String strOptString = jSONObjectM159540a.optString("type");
        String strOptString2 = jSONObjectM159540a.optString("peerId");
        String strOptString3 = jSONObjectM159540a.optString("displayName");
        C37300h c37300h = (C37300h) this.f3518t.get(strOptString2);
        if (c37300h == null) {
            this.f3501c.mo153258c("RKCloudRTCEngine", String.format("onRoomNotification--method[%s], can't find peerId[%s] object,  so  return.", "newProducer", strOptString2));
            return;
        }
        strOptString.getClass();
        switch (strOptString) {
            case "audio":
                c37300h.m153386o(ConsumerState.IDLE);
                c37300h.m153393v(true);
                str = C37298f.f137676j;
                break;
            case "share":
                c37300h.m153370A(ConsumerState.IDLE);
                c37300h.m153394w(true);
                str = C37298f.f137678l;
                break;
            case "video":
                c37300h.m153371B(ConsumerState.IDLE);
                c37300h.m153396y(true);
                str = C37298f.f137677k;
                break;
            default:
                str = "";
                break;
        }
        this.f3501c.mo153259d("RKCloudRTCEngine", String.format("onRoomNotification--enter, method[%s], type[%s], state[%s],  peerId[%s], displayName[%s]", "newProducer", strOptString, str, strOptString2, strOptString3));
        this.f3515q.mo4965h(new C37298f(strOptString2, strOptString3, str));
    }

    /* renamed from: u */
    public void m4949u(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            String strOptString = jSONObject2.optString("transportId", "");
            if (strOptString.equals(this.f3504f.getId())) {
                this.f3504f.restartIce(jSONObject.toString());
            } else if (strOptString.equals(this.f3505g.getId())) {
                this.f3505g.restartIce(jSONObject.toString());
            }
        } catch (Exception e11) {
            this.f3501c.mo153256b("RKCloudRTCEngine", "restartIce  error " + e11);
        }
    }

    /* renamed from: u0 */
    public void m4950u0(C39168f c39168f) {
        String strOptString = c39168f.m159540a().optString("peerId");
        this.f3501c.mo153259d("RKCloudRTCEngine", String.format("onRoomNotification--enter, method[%s], peerId[%s]", "peerClosed", strOptString));
        C37300h c37300h = (C37300h) this.f3518t.get(strOptString);
        if (c37300h == null) {
            this.f3501c.mo153258c("RKCloudRTCEngine", String.format("onRoomNotification--method[%s], can't find peerId[%s] object,  so  return.", "peerClosed", strOptString));
            return;
        }
        C37298f c37298f = new C37298f(strOptString, c37300h.m153374c(), C37298f.f137675i);
        this.f3518t.remove(strOptString);
        m4936n0(c37300h.m153375d());
        this.f3515q.mo4965h(c37298f);
        m4894N(strOptString, "share");
        m4894N(strOptString, "video");
    }

    /* renamed from: w */
    public void m4953w(C39170h c39170h, JSONObject jSONObject, JSONObject jSONObject2) {
        boolean z11;
        boolean z12;
        boolean zOptBoolean;
        JSONArray jSONArrayOptJSONArray = c39170h.m159564a().optJSONArray("peers");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                String strOptString = jSONObjectOptJSONObject.optString("displayName");
                String strOptString2 = jSONObjectOptJSONObject.optString("device");
                String strOptString3 = jSONObjectOptJSONObject.optString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("stream");
                String strOptString4 = jSONObjectOptJSONObject.optString("id");
                if (jSONObjectOptJSONObject2 != null) {
                    boolean zOptBoolean2 = jSONObjectOptJSONObject2.optBoolean("audio");
                    boolean zOptBoolean3 = jSONObjectOptJSONObject2.optBoolean("video");
                    zOptBoolean = jSONObjectOptJSONObject2.optBoolean("share");
                    z12 = zOptBoolean3;
                    z11 = zOptBoolean2;
                } else {
                    z11 = false;
                    z12 = false;
                    zOptBoolean = false;
                }
                C37297e c37297e = new C37297e(strOptString4, strOptString, strOptString2, z11, z12, zOptBoolean);
                c37297e.m153349i(strOptString3);
                arrayList.add(c37297e);
                this.f3518t.put(strOptString4, new C37300h(strOptString4, strOptString, strOptString2, z11, z12, zOptBoolean));
            }
        }
        if (this.f3497L) {
            this.f3486A.m162486c(this.f3511m.m153297c());
            this.f3496K.m163108f(this.f3486A);
            m4955x(true, 1000L);
        }
        this.f3515q.mo4966m(arrayList);
    }

    /* renamed from: x0 */
    public void m4956x0(C39168f c39168f) {
        String str;
        String strOptString = c39168f.m159540a().optString("cause");
        String strOptString2 = c39168f.m159540a().optString("peerId");
        String strOptString3 = c39168f.m159540a().optString("optPeerId");
        this.f3501c.mo153259d("RKCloudRTCEngine", String.format("onRoomNotification--enter, method[%s], cause[%s]", "peerKicked", strOptString));
        if (TextUtils.equals("RepeatLogin", strOptString)) {
            str = C37298f.f137682p;
        } else if (TextUtils.equals("banned", strOptString)) {
            str = C37298f.f137683q;
        } else {
            str = null;
        }
        if (str != null) {
            C37298f c37298f = new C37298f(strOptString2, null, str);
            c37298f.m153365k(strOptString3);
            this.f3515q.mo4965h(c37298f);
        }
    }

    /* renamed from: z0 */
    public final /* synthetic */ Boolean m4960z0(boolean z11) {
        return Boolean.valueOf(m4933l0(z11));
    }

    @Override // m10.InterfaceC37606c
    /* renamed from: a */
    public void mo4909a(boolean z11) {
        if (this.f3497L) {
            this.f3501c.mo153259d("RKCloudRTCEngine", "onRoomConnected--enter, execute protocol.sendGetRouterRtpCapabilities()");
            this.f3503e.mo154553b();
        } else {
            this.f3501c.mo153259d("RKCloudRTCEngine", "onRoomConnected--enter, userMedia = false , so execute protocol.sendJoin()");
            this.f3503e.mo154559d(this.f3511m.m153298d(), "android", this.f3511m.m153295a(), "{}");
        }
    }

    @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29944b0
    /* renamed from: a */
    public void mo4908a(String str, int i11, int i12) {
        this.f3501c.mo153259d("RKCloudRTCEngine", "onViewAvailable--enter,uid=" + str + ",width=" + i11 + ",height=" + i12);
        if (str.equals(this.f3511m.m153297c())) {
            C32685a.m132894e().mo132916d(this.f3500b);
        }
    }
}
