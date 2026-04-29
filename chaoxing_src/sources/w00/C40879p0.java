package w00;

import a10.C0052a;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import b10.C2846a;
import b10.C2850e;
import b10.C2851f;
import c10.C3084w;
import c10.InterfaceC3085x;
import com.baidu.platform.comapi.UIMsg;
import com.chaoxing.mobile.resource.ResourceAdapter;
import com.rkcloud.conferenceengine.RKCloudConferenceEngine;
import com.rkcloud.conferenceengine.common.LogType;
import com.rkcloud.conferenceengine.common.lps.constants.ConnectState;
import com.rkcloud.conferenceengine.common.lps.entity.RKLPSNotification;
import com.rkcloud.conferenceengine.constants.RKConfConstants;
import com.rkcloud.conferenceengine.constants.RKConfErrorCode;
import com.rkcloud.conferenceengine.entity.ConfUserEntity;
import com.rkcloud.conferenceengine.entity.LocalConfig;
import com.rkcloud.conferenceengine.entity.RKCloudConferenceEngineRTCStats;
import com.rkcloud.conferenceengine.entity.RKConfVideoSourceType;
import com.rkcloud.conferenceengine.entity.RKConferenceEngineQualityType;
import com.rkcloud.conferenceengine.entity.RKEngineConfig;
import com.rkcloud.conferenceengine.entity.RoomInfoEntity;
import com.rkcloud.conferenceengine.entity.RtcConnection;
import com.rkcloud.conferenceengine.http.CloseRoom;
import com.rkcloud.conferenceengine.http.GetRoomRequest;
import com.rkcloud.conferenceengine.http.GetRoomResponse;
import com.rkcloud.conferenceengine.http.Info;
import com.rkcloud.conferenceengine.http.KickOut;
import com.rkcloud.conferenceengine.http.Mute;
import com.rkcloud.conferenceengine.http.ProFileRequest;
import com.rkcloud.conferenceengine.http.ProFileResponse;
import com.rkcloud.conferenceengine.http.RoomServer;
import com.rkcloud.conferenceengine.http.SdkConfig;
import com.rkcloud.conferenceengine.http.SendMessage;
import com.rkcloud.conferenceengine.http.TransHostRequest;
import com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack;
import com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack;
import com.rkcloud.conferenceengine.translate.DataChannelState;
import com.rkcloud.data.AudioSpeakModel;
import com.rkcloud.data.CameraCaptureConfig;
import com.rkcloud.data.RKCloudConfVideoStreamType;
import com.rkcloud.data.RKConferenceEngineAudioState;
import com.rkcloud.data.RKConferenceEngineVideoState;
import com.rkcloud.data.StateReason;
import com.rkcloud.data.VideoDisplayConfig;
import com.rkcloud.data.VideoResolution;
import com.rkcloud.data.VideoType;
import com.rkcloud.rtcengine.device.media.video.C29953g;
import com.xiaomi.mipush.sdk.Constants;
import e10.C32685a;
import e10.InterfaceC32688d;
import e10.InterfaceC32690f;
import e10.InterfaceC32693i;
import j10.InterfaceC35026a;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import l00.AbstractC37289a;
import l00.C37291c;
import l10.C37295c;
import l10.C37297e;
import l10.C37298f;
import l10.C37301i;
import m00.C37590a;
import n00.C37841f;
import o00.C38039a;
import p00.C38853a;
import p00.C38854b;
import p00.C38855c;
import p10.C38866j;
import q00.InterfaceC39158a;
import r00.AbstractC39372b;
import r00.AbstractC39373c;
import r00.AbstractC39374d;
import s00.AbstractC39962a;
import s10.C39964a;
import s10.InterfaceC39965b;
import s10.InterfaceC39966c;
import u00.C40409a;
import v00.AbstractC40604d;
import v00.AbstractC40607g;
import v00.C40609i;
import w00.C40879p0;
import z00.C41823b;
import z00.InterfaceC41824c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w00.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C40879p0 implements RKCloudConferenceEngine, InterfaceC32688d, InterfaceC39965b, InterfaceC39966c, InterfaceC3085x, InterfaceC39158a, InterfaceC41824c, InterfaceC32693i {

    /* renamed from: I */
    public static final a f148725I = new a(null);

    /* renamed from: A */
    public C0052a f148726A;

    /* renamed from: B */
    public CameraCaptureConfig f148727B;

    /* renamed from: C */
    public volatile boolean f148728C;

    /* renamed from: D */
    public volatile boolean f148729D;

    /* renamed from: E */
    public volatile boolean f148730E;

    /* renamed from: F */
    public C41823b f148731F;

    /* renamed from: G */
    public final HashSet f148732G;

    /* renamed from: H */
    public RtcConnection f148733H;

    /* renamed from: a */
    public final String f148734a;

    /* renamed from: b */
    public final RKConfEventCallBack f148735b;

    /* renamed from: c */
    public final RKEngineConfig f148736c;

    /* renamed from: d */
    public final C37841f f148737d;

    /* renamed from: e */
    public Handler f148738e;

    /* renamed from: f */
    public final Handler f148739f;

    /* renamed from: g */
    public Context f148740g;

    /* renamed from: h */
    public final LocalConfig f148741h;

    /* renamed from: i */
    public final RoomInfoEntity f148742i;

    /* renamed from: j */
    public C38039a f148743j;

    /* renamed from: k */
    public C3084w f148744k;

    /* renamed from: l */
    public C39964a f148745l;

    /* renamed from: m */
    public volatile boolean f148746m;

    /* renamed from: n */
    public boolean f148747n;

    /* renamed from: o */
    public volatile boolean f148748o;

    /* renamed from: p */
    public volatile boolean f148749p;

    /* renamed from: q */
    public boolean f148750q;

    /* renamed from: r */
    public int f148751r;

    /* renamed from: s */
    public final RoomInfoEntity f148752s;

    /* renamed from: t */
    public String f148753t;

    /* renamed from: u */
    public volatile boolean f148754u;

    /* renamed from: v */
    public AudioSpeakModel f148755v;

    /* renamed from: w */
    public volatile boolean f148756w;

    /* renamed from: x */
    public volatile boolean f148757x;

    /* renamed from: y */
    public volatile boolean f148758y;

    /* renamed from: z */
    public volatile boolean f148759z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w00.p0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w00.p0$c */
    public static final class c extends AbstractC40607g {

        /* renamed from: c */
        public final /* synthetic */ RKConfRequestCallBack f148765c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(RKConfRequestCallBack rKConfRequestCallBack, Handler handler) {
            super(handler);
            this.f148765c = rKConfRequestCallBack;
        }

        @Override // v00.AbstractC40601a
        /* renamed from: b */
        public void mo164263b(RKConfErrorCode code) {
            C35645f0.m144276p(code, "code");
            C40879p0.this.f148737d.mo153258c("RKCloudConferenceEngine", "closeRoom--onFailed--failed, errorCode info: " + code);
            this.f148765c.onFailed(code);
        }

        @Override // v00.AbstractC40607g
        /* renamed from: c */
        public void mo165232c() {
            if (!TextUtils.isEmpty(C40879p0.this.f148736c.getUserId$RKCloudConferenceEngine_release()) && C40879p0.this.f148741h.getClientAction$RKCloudConferenceEngine_release()) {
                C40409a.m164254h();
            }
            this.f148765c.onSuccess(null);
            C40879p0.this.unInit();
            C40879p0.this.f148737d.mo153259d("RKCloudConferenceEngine", "closeRoom--onSuccess--execute success.");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w00.p0$d */
    public static final class d extends AbstractC40604d {

        /* renamed from: d */
        public final /* synthetic */ RKConfRequestCallBack f148767d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(RKConfRequestCallBack rKConfRequestCallBack, Class cls, Handler handler) {
            super(cls, handler);
            this.f148767d = rKConfRequestCallBack;
        }

        @Override // v00.AbstractC40601a
        /* renamed from: b */
        public void mo164263b(RKConfErrorCode code) {
            C35645f0.m144276p(code, "code");
            C40879p0.this.m165975q(code, this.f148767d);
        }

        @Override // v00.AbstractC40604d
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo165229c(ProFileResponse data) {
            C35645f0.m144276p(data, "data");
            C40879p0.this.m165982v(data, this.f148767d);
            C40879p0.this.m165970c0(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w00.p0$e */
    public static final class e extends AbstractC40604d {

        /* renamed from: d */
        public final /* synthetic */ RKConfRequestCallBack f148769d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(RKConfRequestCallBack rKConfRequestCallBack, Class cls, Handler handler) {
            super(cls, handler);
            this.f148769d = rKConfRequestCallBack;
        }

        @Override // v00.AbstractC40601a
        /* renamed from: b */
        public void mo164263b(RKConfErrorCode code) {
            C35645f0.m144276p(code, "code");
            C40879p0.this.f148737d.mo153258c("RKCloudConferenceEngine", "joinRoom--onFailed--failed, errorCode info: " + code);
            C40879p0.this.m165974p(RKConfConstants.RoomState.INIT, false);
            C40879p0.this.f148742i.clear$RKCloudConferenceEngine_release();
            this.f148769d.onFailed(code);
        }

        @Override // v00.AbstractC40604d
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo165229c(GetRoomResponse data) {
            C35645f0.m144276p(data, "data");
            C40879p0.this.m165980u(data, this.f148769d, false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w00.p0$f */
    public static final class f extends AbstractC40607g {

        /* renamed from: c */
        public final /* synthetic */ ConfUserEntity f148771c;

        /* renamed from: d */
        public final /* synthetic */ RKConfRequestCallBack f148772d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ConfUserEntity confUserEntity, RKConfRequestCallBack rKConfRequestCallBack, Handler handler) {
            super(handler);
            this.f148771c = confUserEntity;
            this.f148772d = rKConfRequestCallBack;
        }

        @Override // v00.AbstractC40601a
        /* renamed from: b */
        public void mo164263b(RKConfErrorCode code) {
            C35645f0.m144276p(code, "code");
            C40879p0.this.f148737d.mo153258c("RKCloudConferenceEngine", "kickOut--onFailed--failed, errorCode info: " + code);
            if (code.getCode() != RKConfErrorCode.UN_MEETING_USER.getCode()) {
                this.f148772d.onFailed(code);
            } else {
                C40879p0.this.f148742i.removeMember$RKCloudConferenceEngine_release(this.f148771c.getUserId());
                this.f148772d.onSuccess(null);
            }
        }

        @Override // v00.AbstractC40607g
        /* renamed from: c */
        public void mo165232c() {
            C40879p0.this.f148737d.mo153259d("RKCloudConferenceEngine", "kickOut--onSuccess--execute success.");
            C40879p0.this.f148742i.removeMember$RKCloudConferenceEngine_release(this.f148771c.getUserId());
            this.f148772d.onSuccess(null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w00.p0$g */
    public static final class g extends AbstractC40607g {

        /* renamed from: c */
        public final /* synthetic */ RKConfRequestCallBack f148774c;

        /* renamed from: d */
        public final /* synthetic */ ConfUserEntity f148775d;

        /* renamed from: e */
        public final /* synthetic */ boolean f148776e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(RKConfRequestCallBack rKConfRequestCallBack, ConfUserEntity confUserEntity, boolean z11, Handler handler) {
            super(handler);
            this.f148774c = rKConfRequestCallBack;
            this.f148775d = confUserEntity;
            this.f148776e = z11;
        }

        @Override // v00.AbstractC40601a
        /* renamed from: b */
        public void mo164263b(RKConfErrorCode code) {
            C35645f0.m144276p(code, "code");
            C40879p0.this.f148737d.mo153258c("RKCloudConferenceEngine", "muteAudio--onFailed--failed, errorCode info: " + code);
            this.f148774c.onFailed(code);
        }

        @Override // v00.AbstractC40607g
        /* renamed from: c */
        public void mo165232c() {
            C40879p0.this.f148737d.mo153259d("RKCloudConferenceEngine", "muteAudio--onSuccess--execute success.");
            this.f148774c.onSuccess(null);
            C40879p0.this.m165963S(this.f148775d.getUserId(), this.f148776e ? RKConfConstants.UserState.AUDIO_BEMUTE : RKConfConstants.UserState.AUDIO_BEUNMUTE, false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w00.p0$h */
    public static final class h extends AbstractC40607g {

        /* renamed from: c */
        public final /* synthetic */ RKConfRequestCallBack f148778c;

        /* renamed from: d */
        public final /* synthetic */ boolean f148779d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(RKConfRequestCallBack rKConfRequestCallBack, boolean z11, Handler handler) {
            super(handler);
            this.f148778c = rKConfRequestCallBack;
            this.f148779d = z11;
        }

        @Override // v00.AbstractC40601a
        /* renamed from: b */
        public void mo164263b(RKConfErrorCode code) {
            C35645f0.m144276p(code, "code");
            C40879p0.this.f148737d.mo153258c("RKCloudConferenceEngine", "muteRoom--onFailed--failed, errorCode info: " + code);
            this.f148778c.onFailed(code);
        }

        @Override // v00.AbstractC40607g
        /* renamed from: c */
        public void mo165232c() {
            C40879p0.this.f148737d.mo153259d("RKCloudConferenceEngine", "muteRoom--onSuccess--execute success.");
            this.f148778c.onSuccess(null);
            C40879p0.this.m165974p(this.f148779d ? RKConfConstants.RoomState.AUDIO_MUTE : RKConfConstants.RoomState.AUDIO_UNMUTE, false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w00.p0$i */
    public static final class i extends AbstractC40607g {

        /* renamed from: c */
        public final /* synthetic */ RKConfRequestCallBack f148781c;

        /* renamed from: d */
        public final /* synthetic */ ConfUserEntity f148782d;

        /* renamed from: e */
        public final /* synthetic */ boolean f148783e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(RKConfRequestCallBack rKConfRequestCallBack, ConfUserEntity confUserEntity, boolean z11, Handler handler) {
            super(handler);
            this.f148781c = rKConfRequestCallBack;
            this.f148782d = confUserEntity;
            this.f148783e = z11;
        }

        @Override // v00.AbstractC40601a
        /* renamed from: b */
        public void mo164263b(RKConfErrorCode code) {
            C35645f0.m144276p(code, "code");
            C40879p0.this.f148737d.mo153258c("RKCloudConferenceEngine", "muteVideo--onFailed--failed, errorCode info: " + code);
        }

        @Override // v00.AbstractC40607g
        /* renamed from: c */
        public void mo165232c() {
            C40879p0.this.f148737d.mo153259d("RKCloudConferenceEngine", "muteVideo--onSuccess--execute success.");
            this.f148781c.onSuccess(null);
            C40879p0.this.m165963S(this.f148782d.getUserId(), this.f148783e ? RKConfConstants.UserState.VIDEO_BEMUTE : RKConfConstants.UserState.VIDEO_BEUNMUTE, false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w00.p0$j */
    public static final class j extends AbstractC40604d {
        public j(Class cls, Handler handler) {
            super(cls, handler);
        }

        @Override // v00.AbstractC40601a
        /* renamed from: b */
        public void mo164263b(RKConfErrorCode code) {
            C35645f0.m144276p(code, "code");
            C40879p0.this.f148737d.mo153258c("RKCloudConferenceEngine", "reJoinRoom--onFailed--failed, errorCode info: " + code);
            if (code.getCode() != RKConfErrorCode.SESSION_UNVALID.getCode() && code.getCode() != RKConfErrorCode.ROOM_NOT_EXIST.getCode()) {
                C40879p0.this.m165973o0();
                return;
            }
            C40879p0.this.f148737d.mo153258c("RKCloudConferenceEngine", "reJoinRoom--http response failed(session un valid or meeting  finish), so need call innerLeaveRoom function.");
            C40879p0.this.m165984x0();
            C40879p0.this.m165974p(RKConfConstants.RoomState.CLOSE, true);
        }

        @Override // v00.AbstractC40604d
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo165229c(GetRoomResponse data) {
            C35645f0.m144276p(data, "data");
            if (C40879p0.this.f148746m) {
                C40879p0.this.m165980u(data, null, true);
            } else {
                C40879p0.this.f148737d.mo153259d("RKCloudConferenceEngine", "reJoinRoom--onSuccess-- user exit already");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w00.p0$k */
    public static final class k extends AbstractC40607g {

        /* renamed from: c */
        public final /* synthetic */ RKConfRequestCallBack f148786c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(RKConfRequestCallBack rKConfRequestCallBack, Handler handler) {
            super(handler);
            this.f148786c = rKConfRequestCallBack;
        }

        @Override // v00.AbstractC40601a
        /* renamed from: b */
        public void mo164263b(RKConfErrorCode code) {
            C35645f0.m144276p(code, "code");
            C40879p0.this.f148737d.mo153258c("RKCloudConferenceEngine", "sendCustomMessage--onFailed--failed, errorCode info: " + code);
            this.f148786c.onFailed(code);
        }

        @Override // v00.AbstractC40607g
        /* renamed from: c */
        public void mo165232c() {
            C40879p0.this.f148737d.mo153259d("RKCloudConferenceEngine", "sendCustomMessage--onSuccess--execute success.");
            this.f148786c.onSuccess(null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w00.p0$l */
    public static final class l implements InterfaceC35026a {

        /* renamed from: b */
        public final /* synthetic */ String f148788b;

        /* renamed from: c */
        public final /* synthetic */ RKConfVideoSourceType f148789c;

        /* renamed from: d */
        public final /* synthetic */ String f148790d;

        public l(String str, RKConfVideoSourceType rKConfVideoSourceType, String str2) {
            this.f148788b = str;
            this.f148789c = rKConfVideoSourceType;
            this.f148790d = str2;
        }

        @Override // j10.InterfaceC35026a
        /* renamed from: a */
        public void mo139049a(final int i11, final int i12, final int i13) {
            Handler handler = C40879p0.this.f148739f;
            final C40879p0 c40879p0 = C40879p0.this;
            final String str = this.f148788b;
            final RKConfVideoSourceType rKConfVideoSourceType = this.f148789c;
            final String str2 = this.f148790d;
            AbstractC37289a.m153253b(handler, new Runnable() { // from class: w00.q0
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.l.m165989b(c40879p0, str, rKConfVideoSourceType, str2, i11, i12, i13);
                }
            });
        }

        /* renamed from: b */
        public static final void m165989b(C40879p0 c40879p0, String str, RKConfVideoSourceType rKConfVideoSourceType, String str2, int i11, int i12, int i13) {
            c40879p0.f148735b.onSnapshotTaken(c40879p0.f148733H, str, rKConfVideoSourceType, str2, i11, i12, i13);
        }
    }

    /* renamed from: k0 */
    public static final void m165937k0(RKConfRequestCallBack rKConfRequestCallBack) {
        rKConfRequestCallBack.onSuccess(null);
    }

    /* renamed from: D0 */
    public final synchronized void m165954D0() {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "reJoinRoom--enter, reJoinRoomCnt: " + this.f148751r);
        if (TextUtils.isEmpty(this.f148742i.getRoomId$RKCloudConferenceEngine_release())) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "reJoinRoom--failed,current meeting is null");
            return;
        }
        if (RKConfConstants.RoomState.INTERRUPTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "reJoinRoom--failed,meeting status is not INTERRUPTED");
            return;
        }
        if (!this.f148750q) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "reJoinRoom--failed,isReJoinRoom is false");
            return;
        }
        this.f148751r++;
        if (AbstractC39372b.m160141a(this.f148740g)) {
            C40609i.m165234d(this.f148736c.getHost$RKCloudConferenceEngine_release(), new GetRoomRequest(this.f148741h.getMeetingId$RKCloudConferenceEngine_release(), m165953B0(), this.f148742i.getRoomId$RKCloudConferenceEngine_release(), this.f148741h.getSs$RKCloudConferenceEngine_release()), new j(GetRoomResponse.class, this.f148738e));
        } else {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "reJoinRoom--failed,NO network.");
            m165973o0();
        }
    }

    /* renamed from: S */
    public final synchronized boolean m165963S(final String str, final RKConfConstants.UserState userState, boolean z11) {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "updateUserState--enter: userId =" + str + ",state=" + userState + ",isPushEvent=" + z11);
        if (TextUtils.isEmpty(this.f148741h.getMeetingId$RKCloudConferenceEngine_release())) {
            return false;
        }
        ConfUserEntity userById = this.f148742i.getUserById(str);
        if (userById == null) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "updateUserState,failed: received user hasn't been exist in conf");
            return false;
        }
        switch (b.f148762c[userState.ordinal()]) {
            case 1:
                break;
            case 2:
                m165964T(str, this.f148742i);
                return true;
            case 3:
                if (!TextUtils.equals(str, this.f148736c.getUserId$RKCloudConferenceEngine_release())) {
                    return false;
                }
                this.f148737d.mo153259d("RKCloudConferenceEngine", "updateUserState- be kicked, innerLeaveRoom.");
                m165984x0();
                break;
            case 4:
                userById.setAudioState$RKCloudConferenceEngine_release(RKConfConstants.AudioState.OPEN);
                userById.setPublishAudio$RKCloudConferenceEngine_release(true);
                if (!this.f148741h.getEnableSubscriberAudio$RKCloudConferenceEngine_release()) {
                    this.f148737d.mo153258c("RKCloudConferenceEngine", "updateUserState failed: local user didn't subscriber audio");
                    return true;
                }
                break;
            case 5:
                this.f148742i.getOpenAudioUsers$RKCloudConferenceEngine_release().remove(str);
                userById.setAudioState$RKCloudConferenceEngine_release(RKConfConstants.AudioState.MUTE);
                userById.setPublishAudio$RKCloudConferenceEngine_release(false);
                if (!this.f148741h.getEnableSubscriberAudio$RKCloudConferenceEngine_release()) {
                    this.f148737d.mo153258c("RKCloudConferenceEngine", "updateUserState failed: local user didn't subscriber audio.");
                    return true;
                }
                break;
            case 6:
                userById.setAudioState$RKCloudConferenceEngine_release(RKConfConstants.AudioState.MUTE);
                break;
            case 7:
                userById.setAudioState$RKCloudConferenceEngine_release(RKConfConstants.AudioState.OPEN);
                break;
            case 8:
                userById.setAudioState$RKCloudConferenceEngine_release(RKConfConstants.AudioState.BE_MUTED);
                break;
            case 9:
                userById.setAudioState$RKCloudConferenceEngine_release(RKConfConstants.AudioState.OPEN);
                break;
            case 10:
                userById.setVideoState$RKCloudConferenceEngine_release(RKConfConstants.VideoState.OPEN);
                userById.setPublishVideo$RKCloudConferenceEngine_release(true);
                if (!this.f148741h.getEnableSubscriberVideo$RKCloudConferenceEngine_release()) {
                    this.f148737d.mo153258c("RKCloudConferenceEngine", "updateUserState failed: local user didn't subscriber video");
                    return true;
                }
                break;
            case 11:
                this.f148742i.getOpenVideoUsers$RKCloudConferenceEngine_release().remove(str);
                userById.setVideoState$RKCloudConferenceEngine_release(RKConfConstants.VideoState.CLOSE);
                userById.setPublishVideo$RKCloudConferenceEngine_release(false);
                if (!this.f148741h.getEnableSubscriberVideo$RKCloudConferenceEngine_release()) {
                    this.f148737d.mo153258c("RKCloudConferenceEngine", "updateUserState failed: local user didn't subscriber video");
                    return true;
                }
                break;
            case 12:
                userById.setVideoState$RKCloudConferenceEngine_release(RKConfConstants.VideoState.CLOSE);
                break;
            case 13:
                userById.setVideoState$RKCloudConferenceEngine_release(RKConfConstants.VideoState.OPEN);
                break;
            case 14:
                userById.setVideoState$RKCloudConferenceEngine_release(RKConfConstants.VideoState.BE_CLOSED);
                break;
            case 15:
                userById.setVideoState$RKCloudConferenceEngine_release(RKConfConstants.VideoState.OPEN);
                break;
            case 16:
                userById.setShareState$RKCloudConferenceEngine_release(RKConfConstants.ShareState.OPEN);
                userById.setPublishShare$RKCloudConferenceEngine_release(true);
                if (!this.f148741h.getEnableSubscriberVideo$RKCloudConferenceEngine_release()) {
                    this.f148737d.mo153258c("RKCloudConferenceEngine", "updateUserState failed: local user didn't subscriber share video");
                    return true;
                }
                break;
            case 17:
                this.f148742i.getOpenShareUsers$RKCloudConferenceEngine_release().remove(str);
                userById.setShareState$RKCloudConferenceEngine_release(RKConfConstants.ShareState.CLOSE);
                userById.setPublishShare$RKCloudConferenceEngine_release(false);
                if (!this.f148741h.getEnableSubscriberVideo$RKCloudConferenceEngine_release()) {
                    this.f148737d.mo153258c("RKCloudConferenceEngine", "updateUserState failed: local user didn't subscriber share video");
                    return true;
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.f148737d.mo153259d("RKCloudConferenceEngine", "updateUserState userId =" + str + ",state=" + userState + " success ");
        if (z11) {
            AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.a
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.m165908I(this.f148667a, str, userState);
                }
            });
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v11, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v16, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v18, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v19, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v20, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v21, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v22, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v23, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v24, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v25, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v26, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v27, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v28, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v29, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v30, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v33, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v34, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v35, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v36, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v37, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    /* JADX WARN: Type inference failed for: r6v38, types: [T, com.rkcloud.conferenceengine.constants.RKConfErrorCode] */
    @Override // c10.InterfaceC3085x
    /* renamed from: a */
    public void mo4961a(int i11, final String str) {
        this.f148737d.mo153258c("RKCloudConferenceEngine", "onEngineError--enter, parameters: reason=" + str + " errorCode =" + i11);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = RKConfErrorCode.FAILURE_NO_REASON;
        switch (i11) {
            case 501:
                m165974p(RKConfConstants.RoomState.INTERRUPTED, true);
                this.f148737d.mo153258c("RKCloudConferenceEngine", "onEngineError, because conf is interrupted");
                return;
            case 502:
                if (this.f148750q) {
                    this.f148737d.mo153258c("RKCloudConferenceEngine", "OnEngineError,current conf is reconnecting, rejoin room.");
                    m165974p(RKConfConstants.RoomState.INTERRUPTED, true);
                    break;
                } else if (!this.f148747n) {
                    this.f148737d.mo153258c("RKCloudConferenceEngine", "onEngineError, not in the meeting yet. join room fail");
                    m165979s0();
                    this.f148742i.clear$RKCloudConferenceEngine_release();
                    objectRef.element = RKConfErrorCode.JOIN_ROOM_FAILED;
                    break;
                } else {
                    this.f148737d.mo153258c("RKCloudConferenceEngine", "onEngineError, conf can show interrupted.");
                    m165974p(RKConfConstants.RoomState.INTERRUPTED, true);
                    return;
                }
            case 503:
                m165979s0();
                if (!this.f148750q) {
                    this.f148742i.clear$RKCloudConferenceEngine_release();
                    objectRef.element = RKConfErrorCode.JOIN_ROOM_FAILED;
                    break;
                } else {
                    Handler handler = this.f148738e;
                    if (handler != null) {
                        AbstractC37289a.m153253b(handler, new Runnable() { // from class: w00.k0
                            @Override // java.lang.Runnable
                            public final void run() {
                                C40879p0.m165918O0(this.f148704a);
                            }
                        });
                        return;
                    }
                    return;
                }
            case 504:
                objectRef.element = RKConfErrorCode.AUDIO_UNMUTE_FAILED;
                break;
            case 505:
                objectRef.element = RKConfErrorCode.CAMERA_OPEN_FAILED;
                break;
            case 506:
                objectRef.element = RKConfErrorCode.SHARE_START_FAILED;
                break;
            case 507:
                objectRef.element = RKConfErrorCode.AUDIO_MUTE_FAILED;
                break;
            case 508:
                objectRef.element = RKConfErrorCode.CAMERA_CLOSE_FAILED;
                break;
            case 509:
                objectRef.element = RKConfErrorCode.SHARE_CLOSE_FAILED;
                break;
            case 510:
                objectRef.element = RKConfErrorCode.AUDIO_SUBSCRIBE_OPEN_FAILED;
                break;
            case 511:
                objectRef.element = RKConfErrorCode.CAMERA_SUBSCRIBE_OPEN_FAILED;
                break;
            case 512:
                objectRef.element = RKConfErrorCode.SHARE_SUBSCRIBE_OPEN_FAILED;
                break;
            case 513:
                objectRef.element = RKConfErrorCode.AUDIO_SUBSCRIBE_CANCEL_FAILED;
                break;
            case 514:
                objectRef.element = RKConfErrorCode.CAMERA_SUBSCRIBE_CANCEL_FAILED;
                break;
            case 515:
                objectRef.element = RKConfErrorCode.SHARE_SUBSCRIBE_CANCEL_FAILED;
                break;
            case 516:
                objectRef.element = RKConfErrorCode.CAMERA_CHANGE_FAILED;
                break;
            case 518:
            case 519:
                this.f148742i.setMediaChannelState$RKCloudConferenceEngine_release(RKConfConstants.MediaChannelState.DISCONNECTED);
                if (!this.f148754u) {
                    this.f148754u = true;
                    objectRef.element = RKConfErrorCode.MEDIA_TRANSPORT_CONNECT_FAILED;
                    break;
                } else {
                    return;
                }
            case 520:
                objectRef.element = RKConfErrorCode.SWITCH_VIDEO_STREAM_TYPE;
                break;
            case 521:
                objectRef.element = RKConfErrorCode.CAMERA_IN_USE;
                break;
            case 522:
                objectRef.element = RKConfErrorCode.SHARE_IN_USE;
                break;
            case UIMsg.MsgDefine.MSG_COMMON_ENGINE /* 523 */:
                objectRef.element = RKConfErrorCode.AUDIO_RECORD_EXCEPTION;
                break;
            case 524:
                objectRef.element = RKConfErrorCode.AUDIO_TRACK_EXCEPTION;
                break;
        }
        this.f148737d.mo153258c("RKCloudConferenceEngine", "onEngineError realErrorCode = " + objectRef.element);
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.l0
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165919P(this.f148706a, objectRef, str);
            }
        });
    }

    @Override // c10.InterfaceC3085x
    /* renamed from: b */
    public void mo4962b(String reason) {
        C35645f0.m144276p(reason, "reason");
        this.f148737d.mo153258c("RKCloudConferenceEngine", "onEngineLeave, reason " + reason);
        C32685a.m132901l(this);
    }

    @Override // c10.InterfaceC3085x
    /* renamed from: c */
    public void mo4964c(final List volumes) {
        C35645f0.m144276p(volumes, "volumes");
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.n0
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165917O(this.f148718a, volumes);
            }
        });
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public synchronized RKConfErrorCode createDataChannel() {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "createDataChannel--enter ");
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "createDataChannel--failed,Current conference not started.");
            RKConfErrorCode MEETING_UNSTARTED = RKConfErrorCode.MEETING_UNSTARTED;
            C35645f0.m144275o(MEETING_UNSTARTED, "MEETING_UNSTARTED");
            return MEETING_UNSTARTED;
        }
        if (this.f148731F != null) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "createDataChannel--execute success,DataChannel is created");
            RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
            C35645f0.m144275o(SUCCESS, "SUCCESS");
            return SUCCESS;
        }
        String strM165242b = C40609i.f148123a.m165242b(this.f148736c.getHost$RKCloudConferenceEngine_release(), new TransHostRequest(this.f148741h.getSs$RKCloudConferenceEngine_release()), this.f148737d);
        if (!TextUtils.isEmpty(strM165242b)) {
            C41823b c41823b = new C41823b(this.f148737d, this);
            this.f148731F = c41823b;
            if (c41823b.m169121c(this.f148753t, strM165242b, this.f148741h.getSs$RKCloudConferenceEngine_release()) == 0) {
                this.f148737d.mo153259d("RKCloudConferenceEngine", "createDataChannel--execute success");
                RKConfErrorCode SUCCESS2 = RKConfErrorCode.SUCCESS;
                C35645f0.m144275o(SUCCESS2, "SUCCESS");
                return SUCCESS2;
            }
        }
        this.f148737d.mo153259d("RKCloudConferenceEngine", "createDataChannel--execute fail");
        RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
        C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
        return FAILURE_NO_REASON;
    }

    @Override // e10.InterfaceC32686b
    /* renamed from: d */
    public void mo4916d(final String message) {
        C35645f0.m144276p(message, "message");
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.g0
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165930Z(this.f148692a, message);
            }
        });
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public synchronized RKConfErrorCode deleteDataChannel() {
        RKConfErrorCode SUCCESS;
        try {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "deleteDataChannel--enter ");
            C41823b c41823b = this.f148731F;
            if (c41823b != null) {
                c41823b.m169119a();
            }
            this.f148731F = null;
            this.f148732G.clear();
            SUCCESS = RKConfErrorCode.SUCCESS;
            C35645f0.m144275o(SUCCESS, "SUCCESS");
        } catch (Throwable th2) {
            throw th2;
        }
        return SUCCESS;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public synchronized void init(RKEngineConfig config, RKConfRequestCallBack callBack) {
        C35645f0.m144276p(config, "config");
        C35645f0.m144276p(callBack, "callBack");
        if (this.f148746m) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "init--failed,SDK has been initialized.");
            callBack.onFailed(RKConfErrorCode.SDK_HAS_INIT);
            return;
        }
        if (config.getContext$RKCloudConferenceEngine_release() == null) {
            this.f148737d.mo153256b("RKCloudConferenceEngine", "init--failed,context is null.");
            callBack.onFailed(RKConfErrorCode.PARAMS_ERROR);
            return;
        }
        this.f148736c.copyFrom$RKCloudConferenceEngine_release(config);
        Context context$RKCloudConferenceEngine_release = this.f148736c.getContext$RKCloudConferenceEngine_release();
        C35645f0.m144273m(context$RKCloudConferenceEngine_release);
        this.f148740g = context$RKCloudConferenceEngine_release.getApplicationContext();
        C37590a c37590aM154509b = C37590a.m154509b();
        Context context = this.f148740g;
        c37590aM154509b.m154513e(context, AbstractC39374d.m160147a(context, this.f148736c.getLogPath$RKCloudConferenceEngine_release()));
        m165983w0();
        m165961R(this.f148736c.getLogDebug$RKCloudConferenceEngine_release(), this.f148736c.getLogLevel$RKCloudConferenceEngine_release());
        this.f148737d.mo153259d("RKCloudConferenceEngine", "init--enter, channelId = " + this.f148734a + " , config =" + this.f148736c);
        if (AbstractC39373c.m160145d(this.f148736c.getUserId$RKCloudConferenceEngine_release()) && AbstractC39373c.m160143b(this.f148736c.getPassword$RKCloudConferenceEngine_release())) {
            if (!AbstractC39373c.m160142a(this.f148736c.getExt$RKCloudConferenceEngine_release())) {
                this.f148737d.mo153256b("RKCloudConferenceEngine", "init--execute setUserExt failed,  info: ext > 500.");
                callBack.onFailed(RKConfErrorCode.PARAMS_ERROR);
                return;
            }
            if (!m165976q0(this.f148736c.getHost$RKCloudConferenceEngine_release())) {
                this.f148737d.mo153256b("RKCloudConferenceEngine", "setRootHost--failed, parameter error. like https://domain:port/ ");
                callBack.onFailed(RKConfErrorCode.PARAMS_ERROR);
                return;
            }
            if (TextUtils.isEmpty(this.f148736c.getClientKey$RKCloudConferenceEngine_release())) {
                this.f148736c.setClientKey$RKCloudConferenceEngine_release("5f0317aa26b95b31b00798d6043b0736");
            }
            if (!AbstractC39372b.m160141a(this.f148740g)) {
                this.f148737d.mo153258c("RKCloudConferenceEngine", "init--failed,NO network.");
                callBack.onFailed(RKConfErrorCode.NO_NETWORK);
                return;
            }
            if (this.f148738e == null) {
                HandlerThread handlerThread = new HandlerThread("rkSDKWork");
                handlerThread.start();
                this.f148738e = new Handler(handlerThread.getLooper());
                C37590a.m154509b().m154510a(handlerThread);
            }
            C39964a c39964a = new C39964a(this.f148737d);
            this.f148745l = c39964a;
            c39964a.m162488e(this);
            C39964a c39964a2 = this.f148745l;
            if (c39964a2 != null) {
                c39964a2.m162489f(this);
            }
            this.f148743j = new C38039a(this.f148740g, this.f148737d, this);
            String strM160149c = AbstractC39374d.m160149c(this.f148740g);
            C35645f0.m144275o(strM160149c, "deviceId(...)");
            String MODEL = Build.MODEL;
            C35645f0.m144275o(MODEL, "MODEL");
            String value = RKConfConstants.OsType.android.getValue();
            C35645f0.m144275o(value, "getValue(...)");
            String RELEASE = Build.VERSION.RELEASE;
            C35645f0.m144275o(RELEASE, "RELEASE");
            C40609i.m165237g(this.f148736c.getHost$RKCloudConferenceEngine_release(), new ProFileRequest(this.f148736c.getClientKey$RKCloudConferenceEngine_release(), new Info(strM160149c, MODEL, value, RELEASE, RKCloudConferenceEngine.Companion.m121117f()), this.f148736c.getPassword$RKCloudConferenceEngine_release(), this.f148736c.getUserId$RKCloudConferenceEngine_release(), this.f148736c.getUserName$RKCloudConferenceEngine_release()), new d(callBack, ProFileResponse.class, this.f148738e));
            C40409a.m164256k(false);
            return;
        }
        this.f148737d.mo153256b("RKCloudConferenceEngine", "init--failed,check parameters' format failed.");
        callBack.onFailed(RKConfErrorCode.PARAMS_ERROR);
    }

    /* renamed from: p */
    public final synchronized void m165974p(final RKConfConstants.RoomState roomState, boolean z11) {
        try {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "updateRoomState--enter: roomState=" + roomState);
            if (TextUtils.isEmpty(this.f148741h.getMeetingId$RKCloudConferenceEngine_release())) {
                return;
            }
            switch (b.f148761b[roomState.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    this.f148742i.setMeetingStatus$RKCloudConferenceEngine_release(roomState);
                    break;
                case 4:
                    this.f148737d.mo153259d("RKCloudConferenceEngine", "updateRoomState--room state is INTERRUPTED, so start reJoinRoom.");
                    m165979s0();
                    this.f148742i.setMeetingStatus$RKCloudConferenceEngine_release(roomState);
                    this.f148750q = true;
                    this.f148751r = 0;
                    this.f148752s.clear$RKCloudConferenceEngine_release();
                    this.f148752s.copyData$RKCloudConferenceEngine_release(this.f148742i);
                    m165954D0();
                    break;
                case 5:
                    this.f148742i.setMeetingStatus$RKCloudConferenceEngine_release(roomState);
                    this.f148737d.mo153259d("RKCloudConferenceEngine", "updateRoomState--room state is closed, so need call innerLeaveRoom function.");
                    m165984x0();
                    break;
                case 6:
                    this.f148742i.setAudioState$RKCloudConferenceEngine_release(RKConfConstants.AudioState.MUTE);
                    break;
                case 7:
                    this.f148742i.setAudioState$RKCloudConferenceEngine_release(RKConfConstants.AudioState.OPEN);
                    break;
                case 8:
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            if (z11) {
                this.f148737d.mo153259d("RKCloudConferenceEngine", "updateRoomState--room state is closed, so need call innerLeaveRoom function.");
                AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        C40879p0.m165952z(this.f148682a, roomState);
                    }
                });
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public synchronized RKConfErrorCode startScreenCapture(C0052a config) {
        C35645f0.m144276p(config, "config");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "startScreenCapture--enter, enabled config=" + config);
        if (!this.f148736c.getUseMedia$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "startScreenCapture-- , useMedia == false ");
            RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON;
        }
        if (config.f119d != null && (config.f116a || config.f117b)) {
            int i11 = config.f120e;
            if (1 > i11 || i11 >= 31) {
                this.f148737d.mo153258c("RKCloudConferenceEngine", "enablePublishShareStream--failed,fps no in [1,30]");
                RKConfErrorCode PARAMS_ERROR = RKConfErrorCode.PARAMS_ERROR;
                C35645f0.m144275o(PARAMS_ERROR, "PARAMS_ERROR");
                return PARAMS_ERROR;
            }
            if (this.f148730E) {
                this.f148737d.mo153258c("RKCloudConferenceEngine", "startScreenCapture-- , started ");
                RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
                C35645f0.m144275o(SUCCESS, "SUCCESS");
                return SUCCESS;
            }
            this.f148726A = config;
            InterfaceC32690f interfaceC32690fM132894e = C32685a.m132894e();
            Context context = this.f148740g;
            C35645f0.m144273m(context);
            boolean zMo132917d = interfaceC32690fM132894e.mo132917d(context, config, this);
            this.f148730E = zMo132917d;
            if (zMo132917d) {
                RKConfErrorCode SUCCESS2 = RKConfErrorCode.SUCCESS;
                C35645f0.m144275o(SUCCESS2, "SUCCESS");
                return SUCCESS2;
            }
            RKConfErrorCode SHARE_START_FAILED = RKConfErrorCode.SHARE_START_FAILED;
            C35645f0.m144275o(SHARE_START_FAILED, "SHARE_START_FAILED");
            return SHARE_START_FAILED;
        }
        this.f148737d.mo153258c("RKCloudConferenceEngine", "startScreenCapture--failed, PARAMS_ERROR ");
        RKConfErrorCode PARAMS_ERROR2 = RKConfErrorCode.PARAMS_ERROR;
        C35645f0.m144275o(PARAMS_ERROR2, "PARAMS_ERROR");
        return PARAMS_ERROR2;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public synchronized RKConfErrorCode stopScreenCapture() {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "stopScreenCapture--enter ");
        if (!this.f148730E) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "stopScreenCapture-- , stopped ");
            RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
            C35645f0.m144275o(SUCCESS, "SUCCESS");
            return SUCCESS;
        }
        if (!this.f148736c.getUseMedia$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "stopScreenCapture-- , useMedia == false ");
            RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON;
        }
        Handler handler = this.f148738e;
        if (handler != null) {
            AbstractC37289a.m153253b(handler, new Runnable() { // from class: w00.o
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.m165927V0(this.f148720a);
                }
            });
        }
        this.f148737d.mo153259d("RKCloudConferenceEngine", "stopScreenCapture-- shareCapture = false ");
        this.f148730E = false;
        RKConfErrorCode SUCCESS2 = RKConfErrorCode.SUCCESS;
        C35645f0.m144275o(SUCCESS2, "SUCCESS");
        return SUCCESS2;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public synchronized RKConfErrorCode subscribeData(String topic) {
        C35645f0.m144276p(topic, "topic");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "subscribeData--enter topic: " + topic);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "subscribeData--failed,Current conference not started.");
            RKConfErrorCode MEETING_UNSTARTED = RKConfErrorCode.MEETING_UNSTARTED;
            C35645f0.m144275o(MEETING_UNSTARTED, "MEETING_UNSTARTED");
            return MEETING_UNSTARTED;
        }
        if (TextUtils.isEmpty(topic)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "subscribeData--failed,topic is empty.");
            RKConfErrorCode PARAMS_ERROR = RKConfErrorCode.PARAMS_ERROR;
            C35645f0.m144275o(PARAMS_ERROR, "PARAMS_ERROR");
            return PARAMS_ERROR;
        }
        if (this.f148731F == null) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "subscribeData--execute fail ,DataChannel is not create");
            RKConfErrorCode DATA_CHANNEL_NOT_CREATED = RKConfErrorCode.DATA_CHANNEL_NOT_CREATED;
            C35645f0.m144275o(DATA_CHANNEL_NOT_CREATED, "DATA_CHANNEL_NOT_CREATED");
            return DATA_CHANNEL_NOT_CREATED;
        }
        if (this.f148732G.contains(topic)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "subscribeData--  topic: " + topic + " is  subscribed ,return");
            RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
            C35645f0.m144275o(SUCCESS, "SUCCESS");
            return SUCCESS;
        }
        String str = this.f148741h.getMeetingId$RKCloudConferenceEngine_release() + topic;
        this.f148737d.mo153254a("RKCloudConferenceEngine", "subscribeData inner finalTopic = " + str);
        C41823b c41823b = this.f148731F;
        Integer numValueOf = c41823b != null ? Integer.valueOf(c41823b.m169120b(str)) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f148732G.add(topic);
            this.f148737d.mo153259d("RKCloudConferenceEngine", "subscribeData--execute success");
            RKConfErrorCode SUCCESS2 = RKConfErrorCode.SUCCESS;
            C35645f0.m144275o(SUCCESS2, "SUCCESS");
            return SUCCESS2;
        }
        this.f148737d.mo153258c("RKCloudConferenceEngine", "subscribeData--execute fail");
        RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
        C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
        return FAILURE_NO_REASON;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public synchronized RKConfErrorCode unsubscribeData(String topic) {
        C35645f0.m144276p(topic, "topic");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "unsubscribeData--enter topic: " + topic);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "unsubscribeData--failed: Current conference not started.");
            RKConfErrorCode MEETING_UNSTARTED = RKConfErrorCode.MEETING_UNSTARTED;
            C35645f0.m144275o(MEETING_UNSTARTED, "MEETING_UNSTARTED");
            return MEETING_UNSTARTED;
        }
        if (this.f148731F == null) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "unsubscribeData--execute fail ,DataChannel is not create");
            RKConfErrorCode DATA_CHANNEL_NOT_CREATED = RKConfErrorCode.DATA_CHANNEL_NOT_CREATED;
            C35645f0.m144275o(DATA_CHANNEL_NOT_CREATED, "DATA_CHANNEL_NOT_CREATED");
            return DATA_CHANNEL_NOT_CREATED;
        }
        if (!this.f148732G.contains(topic)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "unsubscribeData--  topic: " + topic + " is not subscribe ,return");
            RKConfErrorCode TOPIC_NOT_EXIST = RKConfErrorCode.TOPIC_NOT_EXIST;
            C35645f0.m144275o(TOPIC_NOT_EXIST, "TOPIC_NOT_EXIST");
            return TOPIC_NOT_EXIST;
        }
        String str = this.f148741h.getMeetingId$RKCloudConferenceEngine_release() + topic;
        this.f148737d.mo153254a("RKCloudConferenceEngine", "unsubscribeData inner finalTopic = " + str);
        C41823b c41823b = this.f148731F;
        Integer numValueOf = c41823b != null ? Integer.valueOf(c41823b.m169122f(str)) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f148732G.remove(topic);
            this.f148737d.mo153259d("RKCloudConferenceEngine", "unsubscribeData--execute success");
            RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
            C35645f0.m144275o(SUCCESS, "SUCCESS");
            return SUCCESS;
        }
        this.f148737d.mo153258c("RKCloudConferenceEngine", "unsubscribeData--execute fail");
        RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
        C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
        return FAILURE_NO_REASON;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w00.p0$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f148760a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f148761b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f148762c;

        /* renamed from: d */
        public static final /* synthetic */ int[] f148763d;

        static {
            int[] iArr = new int[RKConfVideoSourceType.values().length];
            try {
                iArr[RKConfVideoSourceType.VIDEO_SOURCE_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RKConfVideoSourceType.VIDEO_SOURCE_SCREEN_SHARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f148760a = iArr;
            int[] iArr2 = new int[RKConfConstants.RoomState.values().length];
            try {
                iArr2[RKConfConstants.RoomState.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[RKConfConstants.RoomState.STARTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[RKConfConstants.RoomState.STARTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[RKConfConstants.RoomState.INTERRUPTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[RKConfConstants.RoomState.CLOSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[RKConfConstants.RoomState.AUDIO_MUTE.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[RKConfConstants.RoomState.AUDIO_UNMUTE.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[RKConfConstants.RoomState.RESUME.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            f148761b = iArr2;
            int[] iArr3 = new int[RKConfConstants.UserState.values().length];
            try {
                iArr3[RKConfConstants.UserState.JOIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[RKConfConstants.UserState.LEAVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[RKConfConstants.UserState.BEKICKOUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[RKConfConstants.UserState.PUBLISH_AUDIO.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[RKConfConstants.UserState.UNPUBLISH_AUDIO.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[RKConfConstants.UserState.AUDIO_MUTE.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[RKConfConstants.UserState.AUDIO_UNMUTE.ordinal()] = 7;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[RKConfConstants.UserState.AUDIO_BEMUTE.ordinal()] = 8;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[RKConfConstants.UserState.AUDIO_BEUNMUTE.ordinal()] = 9;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[RKConfConstants.UserState.PUBLISH_VIDEO_CAMERA.ordinal()] = 10;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[RKConfConstants.UserState.UNPUBLISH_VIDEO_CAMERA.ordinal()] = 11;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[RKConfConstants.UserState.VIDEO_MUTE.ordinal()] = 12;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[RKConfConstants.UserState.VIDEO_UNMUTE.ordinal()] = 13;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr3[RKConfConstants.UserState.VIDEO_BEMUTE.ordinal()] = 14;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr3[RKConfConstants.UserState.VIDEO_BEUNMUTE.ordinal()] = 15;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr3[RKConfConstants.UserState.PUBLISH_VIDEO_SHARE.ordinal()] = 16;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr3[RKConfConstants.UserState.UNPUBLISH_VIDEO_SHARE.ordinal()] = 17;
            } catch (NoSuchFieldError unused27) {
            }
            f148762c = iArr3;
            int[] iArr4 = new int[RKLPSNotification.NotificationType.values().length];
            try {
                iArr4[RKLPSNotification.NotificationType.MUTE_AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr4[RKLPSNotification.NotificationType.UNMUTE_AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr4[RKLPSNotification.NotificationType.BEMUTE_AUDIO.ordinal()] = 3;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr4[RKLPSNotification.NotificationType.BEUNMUTE_AUDIO.ordinal()] = 4;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr4[RKLPSNotification.NotificationType.MUTE_VIDEO.ordinal()] = 5;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr4[RKLPSNotification.NotificationType.UNMUTE_VIDEO.ordinal()] = 6;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr4[RKLPSNotification.NotificationType.BEMUTE_VIDEO.ordinal()] = 7;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr4[RKLPSNotification.NotificationType.BEUNMUTE_VIDEO.ordinal()] = 8;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr4[RKLPSNotification.NotificationType.BEKICKOUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused36) {
            }
            f148763d = iArr4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C40879p0(String channelId, RKConfEventCallBack event) {
        C35645f0.m144276p(channelId, "channelId");
        C35645f0.m144276p(event, "event");
        this.f148734a = channelId;
        this.f148735b = event;
        this.f148736c = new RKEngineConfig();
        this.f148739f = new Handler(Looper.getMainLooper());
        CopyOnWriteArraySet copyOnWriteArraySet = null;
        this.f148741h = new LocalConfig(null, false, false, false, null, null, false, false, false, false, null, 2047, null);
        CopyOnWriteArraySet copyOnWriteArraySet2 = null;
        this.f148742i = new RoomInfoEntity(null, null, null, null, null, null, null, null, copyOnWriteArraySet2, copyOnWriteArraySet, 1023, null);
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        this.f148752s = new RoomInfoEntity(0 == true ? 1 : 0, 0 == true ? 1 : 0, objArr, objArr2, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, copyOnWriteArraySet2, copyOnWriteArraySet, null, 1023, null);
        this.f148753t = "";
        AudioSpeakModel DEFAULT_SPEAKMODEL = AbstractC39962a.f145750a;
        C35645f0.m144275o(DEFAULT_SPEAKMODEL, "DEFAULT_SPEAKMODEL");
        this.f148755v = DEFAULT_SPEAKMODEL;
        this.f148726A = new C0052a();
        this.f148727B = new CameraCaptureConfig();
        this.f148732G = new HashSet();
        this.f148733H = new RtcConnection("", "");
        C37291c.m153262d("RKCloudConferenceEngine", "RKCloudConferenceEngine " + channelId);
        this.f148737d = new C37841f(LogType.Engine);
    }

    /* renamed from: C0 */
    public static final void m165900C0(C40879p0 c40879p0) {
        c40879p0.f148735b.onRoomStateChange(c40879p0.f148733H, RKConfConstants.RoomState.RESUME);
        if (c40879p0.f148742i.getAudioState$RKCloudConferenceEngine_release() != c40879p0.f148752s.getAudioState$RKCloudConferenceEngine_release()) {
            if (c40879p0.f148742i.getAudioState$RKCloudConferenceEngine_release() == RKConfConstants.AudioState.MUTE) {
                c40879p0.f148735b.onRoomStateChange(c40879p0.f148733H, RKConfConstants.RoomState.AUDIO_MUTE);
            } else if (c40879p0.f148742i.getAudioState$RKCloudConferenceEngine_release() == RKConfConstants.AudioState.OPEN) {
                c40879p0.f148735b.onRoomStateChange(c40879p0.f148733H, RKConfConstants.RoomState.AUDIO_UNMUTE);
            }
        }
    }

    /* renamed from: E0 */
    public static final void m165903E0(C40879p0 c40879p0) {
        C37841f c37841f = c40879p0.f148737d;
        C38039a c38039a = c40879p0.f148743j;
        c37841f.mo153259d("RKCloudConferenceEngine", "connectLPS--create lps hashCode--" + (c38039a != null ? c38039a.hashCode() : 0));
        C38039a c38039a2 = c40879p0.f148743j;
        if (c38039a2 != null) {
            c38039a2.m156705a();
        }
        C38039a c38039a3 = c40879p0.f148743j;
        Boolean boolValueOf = c38039a3 != null ? Boolean.valueOf(c38039a3.m156706b(c40879p0.f148753t, c40879p0.f148741h.getLpsUrl$RKCloudConferenceEngine_release(), c40879p0.f148741h.getSs$RKCloudConferenceEngine_release(), c40879p0.f148741h.getMeetingId$RKCloudConferenceEngine_release())) : null;
        c40879p0.f148737d.mo153259d("RKCloudConferenceEngine", "connectLPS--finish, result=" + boolValueOf);
    }

    /* renamed from: F */
    public static final void m165904F(C40879p0 c40879p0, DataChannelState dataChannelState, String str) {
        c40879p0.f148735b.onDataChannelStateChanged(c40879p0.f148733H, dataChannelState, str);
    }

    /* renamed from: G */
    public static final void m165905G(C40879p0 c40879p0, AudioSpeakModel audioSpeakModel) {
        c40879p0.f148735b.onAudioRouteChanged(c40879p0.f148733H, audioSpeakModel);
    }

    /* renamed from: H */
    public static final void m165907H(C40879p0 c40879p0, String str) {
        RKConfEventCallBack rKConfEventCallBack = c40879p0.f148735b;
        RtcConnection rtcConnection = c40879p0.f148733H;
        RKConfErrorCode AUDIO_RECORD_EXCEPTION = RKConfErrorCode.AUDIO_RECORD_EXCEPTION;
        C35645f0.m144275o(AUDIO_RECORD_EXCEPTION, "AUDIO_RECORD_EXCEPTION");
        rKConfEventCallBack.onRoomError(rtcConnection, AUDIO_RECORD_EXCEPTION, str);
    }

    /* renamed from: I */
    public static final void m165908I(C40879p0 c40879p0, String str, RKConfConstants.UserState userState) {
        c40879p0.f148735b.onRoomMemberStateChange(c40879p0.f148733H, str, userState);
    }

    /* renamed from: I0 */
    public static final void m165909I0(C40879p0 c40879p0) {
        c40879p0.f148737d.mo153258c("RKCloudConferenceEngine", "disConnectLPS--enter");
        C38039a c38039a = c40879p0.f148743j;
        if (c38039a != null) {
            c38039a.m156708d();
        }
        c40879p0.f148737d.mo153259d("RKCloudConferenceEngine", "disConnectLPS--finish.");
    }

    /* renamed from: J */
    public static final void m165910J(C40879p0 c40879p0, String str, final RKConfRequestCallBack rKConfRequestCallBack) {
        c40879p0.f148736c.setRoomId$RKCloudConferenceEngine_release(str);
        c40879p0.f148733H = new RtcConnection(c40879p0.f148736c.getRoomId$RKCloudConferenceEngine_release(), c40879p0.f148736c.getUserId$RKCloudConferenceEngine_release());
        c40879p0.f148737d.mo153259d("RKCloudConferenceEngine", "joinRoom--start roomId=" + c40879p0.f148736c.getRoomId$RKCloudConferenceEngine_release());
        if (!c40879p0.f148746m) {
            c40879p0.f148737d.mo153258c("RKCloudConferenceEngine", "joinRoom--failed,SDK hasn't been initialized.");
            c40879p0.f148739f.post(new Runnable() { // from class: w00.r
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.m165948w(rKConfRequestCallBack);
                }
            });
            return;
        }
        if (RKConfConstants.RoomState.INIT != c40879p0.f148742i.getMeetingStatus$RKCloudConferenceEngine_release() && RKConfConstants.RoomState.CLOSE != c40879p0.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            c40879p0.f148737d.mo153258c("RKCloudConferenceEngine", "joinRoom--failed,There is an ongoing meeting here.");
            c40879p0.f148739f.post(new Runnable() { // from class: w00.s
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.m165929Y(rKConfRequestCallBack);
                }
            });
        } else if (!AbstractC39372b.m160141a(c40879p0.f148740g)) {
            c40879p0.f148737d.mo153258c("RKCloudConferenceEngine", "joinRoom--failed,NO network.");
            c40879p0.f148739f.post(new Runnable() { // from class: w00.t
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.m165933f0(rKConfRequestCallBack);
                }
            });
        } else {
            c40879p0.f148742i.setRoomId$RKCloudConferenceEngine_release(c40879p0.f148736c.getRoomId$RKCloudConferenceEngine_release());
            c40879p0.m165974p(RKConfConstants.RoomState.STARTING, true);
            C40609i.m165234d(c40879p0.f148736c.getHost$RKCloudConferenceEngine_release(), new GetRoomRequest("", c40879p0.m165953B0(), c40879p0.f148736c.getRoomId$RKCloudConferenceEngine_release(), c40879p0.f148741h.getSs$RKCloudConferenceEngine_release()), c40879p0.new e(rKConfRequestCallBack, GetRoomResponse.class, c40879p0.f148738e));
        }
    }

    /* renamed from: K */
    public static final void m165911K(C40879p0 c40879p0, String str, RKConferenceEngineAudioState rKConferenceEngineAudioState) {
        c40879p0.f148735b.onAudioStateChanged(c40879p0.f148733H, str, rKConferenceEngineAudioState);
    }

    /* renamed from: K0 */
    public static final void m165912K0(C40879p0 c40879p0) {
        c40879p0.f148737d.mo153258c("RKCloudConferenceEngine", "leaveRoom--start");
        if (!TextUtils.isEmpty(c40879p0.f148736c.getUserId$RKCloudConferenceEngine_release()) && c40879p0.f148741h.getClientAction$RKCloudConferenceEngine_release()) {
            C40409a.m164254h();
        }
        c40879p0.m165985z0();
        c40879p0.f148737d.mo153259d("RKCloudConferenceEngine", "leaveRoom--finish.");
    }

    /* renamed from: L */
    public static final void m165913L(C40879p0 c40879p0, String str, VideoType videoType, RKConferenceEngineVideoState rKConferenceEngineVideoState) {
        c40879p0.f148735b.onVideoStateChanged(c40879p0.f148733H, str, videoType, rKConferenceEngineVideoState, StateReason.NONE);
    }

    /* renamed from: M */
    public static final void m165914M(C40879p0 c40879p0, String str, String str2, C38854b c38854b) {
        RKConfEventCallBack rKConfEventCallBack = c40879p0.f148735b;
        RtcConnection rtcConnection = c40879p0.f148733H;
        C35645f0.m144273m(str);
        String strM158649a = c38854b.m158649a();
        C35645f0.m144275o(strM158649a, "getMsgBody(...)");
        rKConfEventCallBack.onCustomMessage(rtcConnection, str, str2, strM158649a);
    }

    /* renamed from: M0 */
    public static final void m165915M0(C40879p0 c40879p0) {
        RKConfEventCallBack rKConfEventCallBack = c40879p0.f148735b;
        RtcConnection rtcConnection = c40879p0.f148733H;
        RKConfErrorCode AUDIO_DEVICE_SWITCH_EXCEPTION = RKConfErrorCode.AUDIO_DEVICE_SWITCH_EXCEPTION;
        C35645f0.m144275o(AUDIO_DEVICE_SWITCH_EXCEPTION, "AUDIO_DEVICE_SWITCH_EXCEPTION");
        rKConfEventCallBack.onRoomError(rtcConnection, AUDIO_DEVICE_SWITCH_EXCEPTION, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: N */
    public static final void m165916N(C40879p0 c40879p0, String str, Ref.ObjectRef objectRef, int i11, int i12, int i13) {
        c40879p0.f148735b.onVideoSizeChanged(c40879p0.f148733H, str, (RKConfVideoSourceType) objectRef.element, i11, i12, i13);
    }

    /* renamed from: O */
    public static final void m165917O(C40879p0 c40879p0, List list) {
        c40879p0.f148735b.onReportAudioVolumeIndicationOfSpeakers(c40879p0.f148733H, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: P */
    public static final void m165919P(C40879p0 c40879p0, Ref.ObjectRef objectRef, String str) {
        RKConfEventCallBack rKConfEventCallBack = c40879p0.f148735b;
        RtcConnection rtcConnection = c40879p0.f148733H;
        T element = objectRef.element;
        C35645f0.m144275o(element, "element");
        rKConfEventCallBack.onRoomError(rtcConnection, (RKConfErrorCode) element, str);
    }

    /* renamed from: Q */
    public static final void m165920Q(C40879p0 c40879p0, C37301i c37301i) {
        c40879p0.f148735b.onRtcStats(c40879p0.f148733H, new RKCloudConferenceEngineRTCStats(c37301i.getnTxBitrate(), c37301i.getnRxBitrate(), c37301i.getnTxPacketLossRate(), c37301i.getnRxPacketLossRate(), c37301i.getnNetDelay()));
    }

    /* renamed from: S0 */
    public static final void m165922S0(C40879p0 c40879p0) {
        c40879p0.f148735b.onRepeatLogin(c40879p0.f148733H);
    }

    /* renamed from: T0 */
    public static final void m165923T0(C40879p0 c40879p0) {
        c40879p0.f148735b.onVideoStateChanged(c40879p0.f148733H, c40879p0.f148736c.getUserId$RKCloudConferenceEngine_release(), VideoType.SHARE, RKConferenceEngineVideoState.FAILED, StateReason.STOP);
    }

    /* renamed from: U0 */
    public static final void m165925U0(C40879p0 c40879p0) {
        RKConfEventCallBack rKConfEventCallBack = c40879p0.f148735b;
        RtcConnection rtcConnection = c40879p0.f148733H;
        RKConfErrorCode JOIN_ROOM_FAILED = RKConfErrorCode.JOIN_ROOM_FAILED;
        C35645f0.m144275o(JOIN_ROOM_FAILED, "JOIN_ROOM_FAILED");
        rKConfEventCallBack.onRoomError(rtcConnection, JOIN_ROOM_FAILED, "joinRoom fail");
    }

    /* renamed from: W0 */
    public static final void m165928W0(C40879p0 c40879p0) {
        Looper looper;
        c40879p0.f148737d.mo153259d("RKCloudConferenceEngine", "unInit--start");
        c40879p0.stopScreenCapture();
        c40879p0.m165962R0();
        c40879p0.m165970c0(false);
        c40879p0.m165985z0();
        c40879p0.f148742i.clear$RKCloudConferenceEngine_release();
        c40879p0.f148736c.setRoomId$RKCloudConferenceEngine_release("");
        C3084w c3084w = c40879p0.f148744k;
        if (c3084w != null) {
            c3084w.m4885F0();
        }
        c40879p0.removeEngine(c40879p0.f148734a);
        c40879p0.f148746m = false;
        Handler handler = c40879p0.f148738e;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = c40879p0.f148738e;
        if (handler2 != null && (looper = handler2.getLooper()) != null) {
            looper.quitSafely();
        }
        c40879p0.f148738e = null;
        c40879p0.f148737d.mo153259d("RKCloudConferenceEngine", "unInit--finish");
    }

    /* renamed from: Y */
    public static final void m165929Y(RKConfRequestCallBack rKConfRequestCallBack) {
        rKConfRequestCallBack.onFailed(RKConfErrorCode.MEETING_ONGOING_HASEXIST);
    }

    /* renamed from: Z */
    public static final void m165930Z(C40879p0 c40879p0, String str) {
        RKConfEventCallBack rKConfEventCallBack = c40879p0.f148735b;
        RtcConnection rtcConnection = c40879p0.f148733H;
        RKConfErrorCode AUDIO_TRACK_EXCEPTION = RKConfErrorCode.AUDIO_TRACK_EXCEPTION;
        C35645f0.m144275o(AUDIO_TRACK_EXCEPTION, "AUDIO_TRACK_EXCEPTION");
        rKConfEventCallBack.onRoomError(rtcConnection, AUDIO_TRACK_EXCEPTION, str);
    }

    /* renamed from: a0 */
    public static final void m165931a0(C40879p0 c40879p0, boolean z11) {
        for (String str : c40879p0.f148742i.getOpenAudioUsers$RKCloudConferenceEngine_release()) {
            C3084w c3084w = c40879p0.f148744k;
            Boolean boolValueOf = c3084w != null ? Boolean.valueOf(c3084w.m4901U(str, z11)) : null;
            c40879p0.f148737d.mo153259d("RKCloudConferenceEngine", "muteAllRemoteAudioStreams, userid=" + str + ",mute=" + z11 + ",result=" + boolValueOf);
        }
    }

    /* renamed from: f0 */
    public static final void m165933f0(RKConfRequestCallBack rKConfRequestCallBack) {
        rKConfRequestCallBack.onFailed(RKConfErrorCode.NO_NETWORK);
    }

    /* renamed from: g0 */
    public static final void m165934g0(C40879p0 c40879p0, String str) {
        RKConfEventCallBack rKConfEventCallBack = c40879p0.f148735b;
        RtcConnection rtcConnection = c40879p0.f148733H;
        RKConfErrorCode CAMERA_CHANGE_FAILED = RKConfErrorCode.CAMERA_CHANGE_FAILED;
        C35645f0.m144275o(CAMERA_CHANGE_FAILED, "CAMERA_CHANGE_FAILED");
        rKConfEventCallBack.onRoomError(rtcConnection, CAMERA_CHANGE_FAILED, str);
    }

    /* renamed from: h0 */
    public static final void m165935h0(C40879p0 c40879p0, boolean z11) {
        for (String str : c40879p0.f148742i.getOpenVideoUsers$RKCloudConferenceEngine_release()) {
            C3084w c3084w = c40879p0.f148744k;
            Boolean boolValueOf = c3084w != null ? Boolean.valueOf(c3084w.m4921f0(str, z11)) : null;
            c40879p0.f148737d.mo153259d("RKCloudConferenceEngine", "muteAllRemoteVideoStreams,userid= " + str + ", mute=" + z11 + ", result=" + boolValueOf);
        }
    }

    /* renamed from: l0 */
    public static final void m165938l0(C40879p0 c40879p0, String str) {
        c40879p0.f148735b.onDataMessageReceived(c40879p0.f148733H, str);
    }

    /* renamed from: m0 */
    public static final void m165939m0(C40879p0 c40879p0, boolean z11) {
        c40879p0.f148735b.onVideoStateChanged(c40879p0.f148733H, c40879p0.f148736c.getUserId$RKCloudConferenceEngine_release(), VideoType.SHARE, RKConferenceEngineVideoState.CAPTURING, z11 ? StateReason.VISIBLE : StateReason.INVISIBLE);
    }

    /* renamed from: p0 */
    public static final void m165943p0(RKConfRequestCallBack rKConfRequestCallBack) {
        if (rKConfRequestCallBack != null) {
            rKConfRequestCallBack.onSuccess(null);
        }
    }

    /* renamed from: w */
    public static final void m165948w(RKConfRequestCallBack rKConfRequestCallBack) {
        rKConfRequestCallBack.onFailed(RKConfErrorCode.SDK_NOT_INIT);
    }

    /* renamed from: z */
    public static final void m165952z(C40879p0 c40879p0, RKConfConstants.RoomState roomState) {
        c40879p0.f148735b.onRoomStateChange(c40879p0.f148733H, roomState);
    }

    /* renamed from: B0 */
    public final String m165953B0() {
        return this.f148750q ? "1" : "0";
    }

    /* renamed from: F0 */
    public final void m165955F0() {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeLocalAudio ");
        C3084w c3084w = this.f148744k;
        if (C35645f0.m144267g(c3084w != null ? Boolean.valueOf(c3084w.m4923g0(true)) : null, Boolean.TRUE)) {
            m165963S(this.f148736c.getUserId$RKCloudConferenceEngine_release(), RKConfConstants.UserState.PUBLISH_AUDIO, false);
        } else {
            this.f148737d.mo153256b("RKCloudConferenceEngine", "resumeLocalAudio-- --failed:");
        }
    }

    /* renamed from: H0 */
    public final void m165956H0() {
        boolean zM4878C;
        this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeLocalShare ");
        if (!this.f148759z || Build.VERSION.SDK_INT < 29) {
            zM4878C = false;
        } else {
            C3084w c3084w = this.f148744k;
            C35645f0.m144273m(c3084w);
            zM4878C = c3084w.m4940p0(true);
            this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeLocalShare PublishScreenAudio  result = " + zM4878C);
        }
        if (this.f148758y) {
            C3084w c3084w2 = this.f148744k;
            C35645f0.m144273m(c3084w2);
            zM4878C = c3084w2.m4878C(true, this.f148726A);
            this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeLocalShare PublishScreenVideo  result = " + zM4878C);
        }
        if (zM4878C) {
            m165963S(this.f148736c.getUserId$RKCloudConferenceEngine_release(), RKConfConstants.UserState.PUBLISH_VIDEO_SHARE, false);
        }
        this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeLocalShare end");
    }

    /* renamed from: J0 */
    public final void m165957J0() {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeLocalVideo ");
        C3084w c3084w = this.f148744k;
        if (C35645f0.m144267g(c3084w != null ? Boolean.valueOf(c3084w.m4952v0(true)) : null, Boolean.TRUE)) {
            m165963S(this.f148736c.getUserId$RKCloudConferenceEngine_release(), RKConfConstants.UserState.PUBLISH_VIDEO_CAMERA, false);
        } else {
            this.f148737d.mo153256b("RKCloudConferenceEngine", "resumeLocalVideo --failed: ");
        }
    }

    /* renamed from: N0 */
    public final RKConfErrorCode m165959N0() {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "startCameraCapture--enter " + this.f148727B);
        if (this.f148729D) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "startCameraCapture-- , started ");
            RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
            C35645f0.m144275o(SUCCESS, "SUCCESS");
            return SUCCESS;
        }
        if (!this.f148736c.getUseMedia$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "startCameraCapture-- , useMedia == false ");
            RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON;
        }
        InterfaceC32690f interfaceC32690fM132894e = C32685a.m132894e();
        Context context = this.f148740g;
        C35645f0.m144273m(context);
        boolean zMo132918e = interfaceC32690fM132894e.mo132918e(context, this.f148727B);
        this.f148729D = true;
        if (zMo132918e) {
            RKConfErrorCode SUCCESS2 = RKConfErrorCode.SUCCESS;
            C35645f0.m144275o(SUCCESS2, "SUCCESS");
            return SUCCESS2;
        }
        RKConfErrorCode CAMERA_OPEN_FAILED = RKConfErrorCode.CAMERA_OPEN_FAILED;
        C35645f0.m144275o(CAMERA_OPEN_FAILED, "CAMERA_OPEN_FAILED");
        return CAMERA_OPEN_FAILED;
    }

    /* renamed from: P0 */
    public final void m165960P0() {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "startRtcEngine--enter.");
        C37295c c37295cM165981u0 = m165981u0();
        this.f148737d.mo153259d("RKCloudConferenceEngine", "startRtcEngine: " + c37295cM165981u0);
        boolean z11 = false;
        this.f148754u = false;
        try {
            C3084w c3084w = this.f148744k;
            if (c3084w != null) {
                if (c3084w.m4876B(c37295cM165981u0)) {
                    z11 = true;
                }
            }
        } catch (Exception e11) {
            this.f148737d.mo153257b("RKCloudConferenceEngine", "startRtcEngine-- exception, " + e11.getMessage(), e11);
        }
        if (this.f148747n) {
            if (this.f148750q && !z11) {
                this.f148737d.mo153258c("RKCloudConferenceEngine", "startRtcEngine--repeat join room failed,  start RtcEngine false");
                m165979s0();
                m165954D0();
            }
        } else if (!z11) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "startRtcEngine--first join room failed, start RtcEngine false");
            this.f148742i.clear$RKCloudConferenceEngine_release();
            m165979s0();
            AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.v
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.m165925U0(this.f148807a);
                }
            });
        }
        this.f148737d.mo153259d("RKCloudConferenceEngine", "startRtcEngine--finish, result=" + z11);
    }

    /* renamed from: R */
    public final void m165961R(boolean z11, int i11) {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "setDebug--enter, debug=" + z11 + " , minLogLevel = " + i11);
        this.f148737d.m155662i(z11);
        if (2 > i11 || i11 >= 8) {
            i11 = 3;
        }
        this.f148737d.m155657d(i11);
    }

    /* renamed from: R0 */
    public final RKConfErrorCode m165962R0() {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "stopCameraCapture--enter ");
        if (!this.f148729D) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "stopCameraCapture-- , stopped ");
            RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
            C35645f0.m144275o(SUCCESS, "SUCCESS");
            return SUCCESS;
        }
        if (!this.f148736c.getUseMedia$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "stopCameraCapture-- , useMedia == false ");
            RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON;
        }
        C32685a.m132894e().mo132915c();
        this.f148729D = false;
        this.f148737d.mo153259d("RKCloudConferenceEngine", "stopCameraCapture-- videoCapture = false ");
        RKConfErrorCode SUCCESS2 = RKConfErrorCode.SUCCESS;
        C35645f0.m144275o(SUCCESS2, "SUCCESS");
        return SUCCESS2;
    }

    /* renamed from: T */
    public final boolean m165964T(final String str, RoomInfoEntity roomInfoEntity) {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "processUserLeave--enter: userId =" + str);
        final ConfUserEntity userById = roomInfoEntity.getUserById(str);
        roomInfoEntity.removeMember$RKCloudConferenceEngine_release(str);
        if (userById == null) {
            return true;
        }
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.x
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165945t(userById, this, str);
            }
        });
        return true;
    }

    /* renamed from: W */
    public final void m165965W(final ConfUserEntity confUserEntity) {
        Log.d("RKCloudConferenceEngine", "resumeAllShare: " + (confUserEntity != null ? confUserEntity.getUserId() : null));
        if (this.f148758y) {
            if (confUserEntity == null) {
                m165956H0();
                return;
            }
            this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeAllShare-- local change remote " + confUserEntity.getUserId());
            enablePublishShareStream(false, false);
            stopScreenCapture();
            m165963S(this.f148736c.getUserId$RKCloudConferenceEngine_release(), RKConfConstants.UserState.UNPUBLISH_VIDEO_SHARE, true);
            m165963S(confUserEntity.getUserId(), RKConfConstants.UserState.PUBLISH_VIDEO_SHARE, true);
            return;
        }
        if (this.f148752s.getOpenShareUsers$RKCloudConferenceEngine_release().isEmpty()) {
            if (confUserEntity != null) {
                this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeAllShare-- newShare " + confUserEntity.getUserId());
                m165963S(confUserEntity.getUserId(), RKConfConstants.UserState.PUBLISH_VIDEO_SHARE, true);
                return;
            }
            return;
        }
        str = "";
        for (String str : this.f148752s.getOpenShareUsers$RKCloudConferenceEngine_release()) {
        }
        if (confUserEntity == null) {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeAllShare-- cancel remote " + ((Object) str));
            m165963S(str, RKConfConstants.UserState.UNPUBLISH_VIDEO_SHARE, true);
            return;
        }
        if (!C35645f0.m144267g(confUserEntity.getUserId(), str)) {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeAllShare-- remote change " + confUserEntity.getUserId());
            m165963S(str, RKConfConstants.UserState.UNPUBLISH_VIDEO_SHARE, true);
            this.f148739f.postDelayed(new Runnable() { // from class: w00.p
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.m165899C(this.f148723a, confUserEntity);
                }
            }, 100L);
            return;
        }
        this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeAllShare-- resume remote " + confUserEntity.getUserId());
        C3084w c3084w = this.f148744k;
        if (c3084w != null) {
            c3084w.m4882E(true, str, "share");
        }
    }

    @Override // e10.InterfaceC32686b
    /* renamed from: c */
    public void mo4913c(final String message) {
        C35645f0.m144276p(message, "message");
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.y
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165907H(this.f148814a, message);
            }
        });
    }

    /* renamed from: c0 */
    public final RKConfErrorCode m165970c0(boolean z11) {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "enableLocalAudio--enter, enabled " + z11);
        if (!this.f148736c.getUseMedia$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enableLocalAudio-- , useMedia == false ");
            RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON;
        }
        if (z11) {
            if (this.f148728C) {
                this.f148737d.mo153258c("RKCloudConferenceEngine", "enableLocalAudio-- , started ");
                RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
                C35645f0.m144275o(SUCCESS, "SUCCESS");
                return SUCCESS;
            }
            InterfaceC32690f interfaceC32690fM132894e = C32685a.m132894e();
            Context context = this.f148740g;
            C35645f0.m144273m(context);
            interfaceC32690fM132894e.mo132913c(context);
            this.f148728C = true;
        } else {
            if (!this.f148728C) {
                this.f148737d.mo153258c("RKCloudConferenceEngine", "enableLocalAudio-- , stopped ");
                RKConfErrorCode SUCCESS2 = RKConfErrorCode.SUCCESS;
                C35645f0.m144275o(SUCCESS2, "SUCCESS");
                return SUCCESS2;
            }
            C32685a.m132894e().mo132921i();
            this.f148737d.mo153259d("RKCloudConferenceEngine", "enableLocalAudio-- audioCapture = false ");
            this.f148728C = false;
        }
        RKConfErrorCode SUCCESS3 = RKConfErrorCode.SUCCESS;
        C35645f0.m144275o(SUCCESS3, "SUCCESS");
        return SUCCESS3;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public void closeRoom(RKConfRequestCallBack callBack) {
        C35645f0.m144276p(callBack, "callBack");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "closeRoom--enter");
        if (TextUtils.isEmpty(this.f148741h.getSs$RKCloudConferenceEngine_release())) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "closeRoom--failed,SDK hasn't been initialized.");
            callBack.onFailed(RKConfErrorCode.SDK_NOT_INIT);
        } else if (TextUtils.isEmpty(this.f148741h.getMeetingId$RKCloudConferenceEngine_release())) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "closeRoom--failed,Current conference not started.");
            callBack.onFailed(RKConfErrorCode.MEETING_UNSTARTED);
        } else {
            if (TextUtils.isEmpty(this.f148741h.getMeetingId$RKCloudConferenceEngine_release())) {
                return;
            }
            C40609i.m165233c(this.f148736c.getHost$RKCloudConferenceEngine_release(), new CloseRoom(this.f148741h.getMeetingId$RKCloudConferenceEngine_release(), this.f148741h.getSs$RKCloudConferenceEngine_release()), new c(callBack, this.f148739f));
        }
    }

    @Override // e10.InterfaceC32688d
    /* renamed from: d */
    public void mo132906d(final AudioSpeakModel audioModel) {
        C35645f0.m144276p(audioModel, "audioModel");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "onAudioRouteChanged: " + audioModel);
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.z
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165905G(this.f148816a, audioModel);
            }
        });
    }

    @Override // s10.InterfaceC39965b
    /* renamed from: e */
    public void mo162501e(final String peerId, final RKConferenceEngineAudioState state) {
        C35645f0.m144276p(peerId, "peerId");
        C35645f0.m144276p(state, "state");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "onAudioStateChanged:  peerId = " + peerId + " ,state = " + state);
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.w
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165911K(this.f148808a, peerId, state);
            }
        });
    }

    /* renamed from: e0 */
    public final void m165971e0() {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "compareAndSyncUserAfterConnect enter " + this.f148734a);
        if (!this.f148746m) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "compareAndSyncUserAfterConnect--  failed, SDK hasn't been initialized.");
            return;
        }
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.j0
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165900C0(this.f148702a);
            }
        });
        Map mapM142617J0 = C35391k1.m142617J0(this.f148742i.getMembers$RKCloudConferenceEngine_release());
        mapM142617J0.remove(this.f148736c.getUserId$RKCloudConferenceEngine_release());
        this.f148752s.removeMember$RKCloudConferenceEngine_release(this.f148736c.getUserId$RKCloudConferenceEngine_release());
        ConfUserEntity confUserEntity = null;
        for (Map.Entry entry : mapM142617J0.entrySet()) {
            ConfUserEntity confUserEntity2 = (ConfUserEntity) entry.getValue();
            if (confUserEntity2.getPublishShare$RKCloudConferenceEngine_release()) {
                confUserEntity = confUserEntity2;
            }
            ConfUserEntity confUserEntityRemove = this.f148752s.getMembers$RKCloudConferenceEngine_release().remove(entry.getKey());
            if (confUserEntityRemove == null) {
                m165977r(confUserEntity2);
            } else {
                m165978s(confUserEntity2, confUserEntityRemove);
                m165966X(confUserEntity2, confUserEntityRemove);
            }
        }
        Iterator<Map.Entry<String, ConfUserEntity>> it = this.f148752s.getMembers$RKCloudConferenceEngine_release().entrySet().iterator();
        while (it.hasNext()) {
            m165964T(it.next().getKey(), this.f148752s);
        }
        if (this.f148756w) {
            m165955F0();
        }
        if (this.f148757x) {
            m165957J0();
        }
        m165965W(confUserEntity);
        this.f148750q = false;
        this.f148751r = 0;
        this.f148752s.clear$RKCloudConferenceEngine_release();
        this.f148737d.mo153259d("RKCloudConferenceEngine", "reJoinRoom--compareAndSyncUserAfterConnect finish.");
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public RKConfErrorCode enableAudioVolumeIndication(boolean z11, long j11) {
        if (!this.f148746m) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enableAudioVolumeIndication--failed,SDK hasn't been initialized.");
            RKConfErrorCode SDK_NOT_INIT = RKConfErrorCode.SDK_NOT_INIT;
            C35645f0.m144275o(SDK_NOT_INIT, "SDK_NOT_INIT");
            return SDK_NOT_INIT;
        }
        C3084w c3084w = this.f148744k;
        if (c3084w != null) {
            c3084w.m4955x(z11, 1000 * j11);
        }
        this.f148737d.mo153259d("RKCloudConferenceEngine", "enableAudioVolumeIndication--finish, report=" + z11 + ",cycleTime=" + j11);
        RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
        C35645f0.m144275o(SUCCESS, "SUCCESS");
        return SUCCESS;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public int enableDualStreamMode(boolean z11) {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "enableDualStreamMode--enter, enabled=" + z11);
        if (!this.f148746m) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enableDualStreamMode--failed,SDK hasn't been initialized .");
            return -1;
        }
        C3084w c3084w = this.f148744k;
        C35645f0.m144273m(c3084w);
        return c3084w.m4886G(z11);
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public boolean enablePublish(boolean z11, boolean z12) {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "enablePublish--enter, enableAudio=" + z11 + ", enableVideo=" + z12);
        if (RKConfConstants.RoomState.INIT != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release() && RKConfConstants.RoomState.CLOSE != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enablePublish--failed,There is an ongoing meeting here.");
            return false;
        }
        this.f148741h.setAutoPublishAudio$RKCloudConferenceEngine_release(z11);
        this.f148741h.setAutoPublishVideo$RKCloudConferenceEngine_release(z12);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0097 A[Catch: Exception -> 0x008a, TryCatch #0 {Exception -> 0x008a, blocks: (B:23:0x007d, B:28:0x008c, B:30:0x0097, B:32:0x009f, B:33:0x00b5, B:35:0x00bd), top: B:48:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5 A[Catch: Exception -> 0x008a, TryCatch #0 {Exception -> 0x008a, blocks: (B:23:0x007d, B:28:0x008c, B:30:0x0097, B:32:0x009f, B:33:0x00b5, B:35:0x00bd), top: B:48:0x007d }] */
    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RKConfErrorCode enablePublishAudioStream(boolean z11) {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "enablePublishAudioStream--enter, enable: " + z11);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enablePublishAudioStream--failed,Current conference not started.");
            RKConfErrorCode MEETING_UNSTARTED = RKConfErrorCode.MEETING_UNSTARTED;
            C35645f0.m144275o(MEETING_UNSTARTED, "MEETING_UNSTARTED");
            return MEETING_UNSTARTED;
        }
        if (!this.f148736c.getUseMedia$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enablePublishAudioStream-- , useMedia == false ");
            RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON;
        }
        if (z11 && this.f148756w) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enablePublishAudioStream--execute stop, info: execute publish already");
            RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
            C35645f0.m144275o(SUCCESS, "SUCCESS");
            return SUCCESS;
        }
        if (!z11 && !this.f148756w) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enablePublishAudioStream--execute stop, info: execute cancel publish already");
            RKConfErrorCode SUCCESS2 = RKConfErrorCode.SUCCESS;
            C35645f0.m144275o(SUCCESS2, "SUCCESS");
            return SUCCESS2;
        }
        boolean zM4923g0 = false;
        if (z11) {
            try {
                RKConfErrorCode rKConfErrorCodeM165970c0 = m165970c0(true);
                if (!C35645f0.m144267g(rKConfErrorCodeM165970c0, RKConfErrorCode.SUCCESS)) {
                    return rKConfErrorCodeM165970c0;
                }
                C3084w c3084w = this.f148744k;
                C35645f0.m144273m(c3084w);
                zM4923g0 = c3084w.m4923g0(z11);
                if (z11) {
                    if (this.f148741h.getClientAction$RKCloudConferenceEngine_release()) {
                        C40409a.m164254h();
                    }
                } else if (this.f148741h.getClientAction$RKCloudConferenceEngine_release()) {
                    C40409a.m164251e(this.f148736c.getUserId$RKCloudConferenceEngine_release(), this.f148736c.getRoomId$RKCloudConferenceEngine_release(), this.f148741h.getMeetingId$RKCloudConferenceEngine_release());
                }
            } catch (Exception e11) {
                this.f148737d.mo153257b("RKCloudConferenceEngine", "enablePublishAudioStream--execute exception, info: " + e11.getMessage(), e11);
            }
        } else {
            C3084w c3084w2 = this.f148744k;
            C35645f0.m144273m(c3084w2);
            zM4923g0 = c3084w2.m4923g0(z11);
            if (z11) {
            }
        }
        this.f148737d.mo153259d("RKCloudConferenceEngine", "enablePublishAudioStream--finish, enable: " + z11 + ",result:" + zM4923g0);
        if (!zM4923g0) {
            RKConfErrorCode FAILURE_NO_REASON2 = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON2, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON2;
        }
        this.f148756w = z11;
        m165963S(this.f148736c.getUserId$RKCloudConferenceEngine_release(), this.f148756w ? RKConfConstants.UserState.PUBLISH_AUDIO : RKConfConstants.UserState.UNPUBLISH_AUDIO, true);
        RKConfErrorCode SUCCESS3 = RKConfErrorCode.SUCCESS;
        C35645f0.m144275o(SUCCESS3, "SUCCESS");
        return SUCCESS3;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public RKConfErrorCode enablePublishShareStream(boolean z11, boolean z12) {
        boolean zM4940p0;
        this.f148737d.mo153259d("RKCloudConferenceEngine", "enablePublishShareStream--enter, video:" + z11 + " audio:" + z12);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enablePublishShareStream--failed,Current conference not started.");
            RKConfErrorCode MEETING_UNSTARTED = RKConfErrorCode.MEETING_UNSTARTED;
            C35645f0.m144275o(MEETING_UNSTARTED, "MEETING_UNSTARTED");
            return MEETING_UNSTARTED;
        }
        if (!this.f148736c.getUseMedia$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enablePublishShareStream-- , useMedia == false ");
            RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON;
        }
        if (this.f148758y != z11) {
            C3084w c3084w = this.f148744k;
            C35645f0.m144273m(c3084w);
            zM4940p0 = c3084w.m4878C(z11, this.f148726A);
            this.f148737d.mo153259d("RKCloudConferenceEngine", "enablePublishShareStream--video = " + z11);
        } else {
            zM4940p0 = false;
        }
        if (zM4940p0) {
            this.f148758y = z11;
            m165963S(this.f148736c.getUserId$RKCloudConferenceEngine_release(), z11 ? RKConfConstants.UserState.PUBLISH_VIDEO_SHARE : RKConfConstants.UserState.UNPUBLISH_VIDEO_SHARE, true);
        }
        if (this.f148759z != z12) {
            if (Build.VERSION.SDK_INT >= 29) {
                C3084w c3084w2 = this.f148744k;
                C35645f0.m144273m(c3084w2);
                zM4940p0 = c3084w2.m4940p0(z12);
                this.f148737d.mo153259d("RKCloudConferenceEngine", "enablePublishScreenAudio--audio = " + z12);
            } else {
                this.f148737d.mo153258c("RKCloudConferenceEngine", "enablePublishScreenAudio sdk  < 29  not support  audioCapture");
            }
        }
        this.f148737d.mo153259d("RKCloudConferenceEngine", "enablePublishShareStream--finish,  result = " + zM4940p0);
        if (!zM4940p0) {
            RKConfErrorCode FAILURE_NO_REASON2 = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON2, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON2;
        }
        this.f148759z = z12;
        RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
        C35645f0.m144275o(SUCCESS, "SUCCESS");
        return SUCCESS;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public RKConfErrorCode enablePublishVideoStream(boolean z11) {
        boolean zM4952v0;
        this.f148737d.mo153259d("RKCloudConferenceEngine", "enablePublishVideoStream--enter, isPublish= " + z11);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enablePublishVideoStream--failed,Current conference not started.");
            RKConfErrorCode MEETING_UNSTARTED = RKConfErrorCode.MEETING_UNSTARTED;
            C35645f0.m144275o(MEETING_UNSTARTED, "MEETING_UNSTARTED");
            return MEETING_UNSTARTED;
        }
        if (!this.f148736c.getUseMedia$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enablePublishVideoStream-- , useMedia == false ");
            RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON;
        }
        if (z11) {
            RKConfErrorCode rKConfErrorCodeM165959N0 = m165959N0();
            RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
            if (!C35645f0.m144267g(rKConfErrorCodeM165959N0, SUCCESS)) {
                this.f148737d.mo153258c("RKCloudConferenceEngine", "enablePublishVideoStream-- --failed, startCameraCapture " + rKConfErrorCodeM165959N0);
                return rKConfErrorCodeM165959N0;
            }
            if (this.f148757x) {
                this.f148737d.mo153258c("RKCloudConferenceEngine", "enablePublishVideoStream--execute stop, double publish.");
                C35645f0.m144275o(SUCCESS, "SUCCESS");
                return SUCCESS;
            }
        } else {
            m165962R0();
            if (!this.f148757x) {
                this.f148737d.mo153258c("RKCloudConferenceEngine", "enablePublishVideoStream--execute stop, hasn't publish ");
                RKConfErrorCode SUCCESS2 = RKConfErrorCode.SUCCESS;
                C35645f0.m144275o(SUCCESS2, "SUCCESS");
                return SUCCESS2;
            }
        }
        try {
            C3084w c3084w = this.f148744k;
            C35645f0.m144273m(c3084w);
            zM4952v0 = c3084w.m4952v0(z11);
        } catch (Exception e11) {
            this.f148737d.mo153257b("RKCloudConferenceEngine", "enablePublishVideoStream--execute exception, info: " + e11.getMessage(), e11);
            zM4952v0 = false;
        }
        this.f148737d.mo153259d("RKCloudConferenceEngine", "enablePublishVideoStream--finish, enable: " + z11 + ",result:" + zM4952v0);
        if (!zM4952v0) {
            RKConfErrorCode FAILURE_NO_REASON2 = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON2, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON2;
        }
        this.f148757x = z11;
        m165963S(this.f148736c.getUserId$RKCloudConferenceEngine_release(), z11 ? RKConfConstants.UserState.PUBLISH_VIDEO_CAMERA : RKConfConstants.UserState.UNPUBLISH_VIDEO_CAMERA, true);
        RKConfErrorCode SUCCESS3 = RKConfErrorCode.SUCCESS;
        C35645f0.m144275o(SUCCESS3, "SUCCESS");
        return SUCCESS3;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public boolean enableSubscribe(boolean z11, boolean z12) {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "enableSubscribe--enter, enableAudio=" + z11 + ", enableVideo=" + z12);
        if (RKConfConstants.RoomState.INIT != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release() && RKConfConstants.RoomState.CLOSE != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enableSubscribe--failed,There is an ongoing meeting here.");
            return false;
        }
        this.f148741h.setEnableSubscriberAudio$RKCloudConferenceEngine_release(z11);
        this.f148741h.setEnableSubscriberVideo$RKCloudConferenceEngine_release(z12);
        return true;
    }

    @Override // q00.InterfaceC39158a
    /* renamed from: f */
    public void mo159507f(C38855c c38855c) {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "onEventLPSMessage--enter, received parameter: message=" + c38855c);
    }

    @Override // q00.InterfaceC39158a
    /* renamed from: g */
    public void mo159508g(final C38854b message) {
        C35645f0.m144276p(message, "message");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "onEventLPSCustomMessage--enter, received parameter: message=" + message);
        if (!this.f148747n) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "onEventLPSCustomMessage--isRtcJoinRoom=false");
            return;
        }
        if (TextUtils.isEmpty(message.m158649a())) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "onEventLPSCustomMessage--  message is empty ");
            return;
        }
        final String strM158652e = message.m158652e();
        final String strM158650c = message.m158650c();
        if (TextUtils.equals(this.f148736c.getUserId$RKCloudConferenceEngine_release(), strM158652e)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "onEventLPSCustomMessage--sender is current user , so return .");
            return;
        }
        if (!TextUtils.equals(this.f148741h.getMeetingId$RKCloudConferenceEngine_release(), message.m158651d())) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "onEventLPSCustomMessage-- meetingId is current meeting , so return .");
        } else if (TextUtils.equals(this.f148753t, message.m158653f()) || TextUtils.equals(this.f148741h.getMeetingId$RKCloudConferenceEngine_release(), message.m158653f())) {
            AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.n
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.m165914M(this.f148714a, strM158652e, strM158650c, message);
                }
            });
        }
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public List getAudioRoutes() {
        List<AudioSpeakModel> listM132903d = C32685a.f126205a.m132903d();
        this.f148737d.mo153259d("RKCloudConferenceEngine", "getAudioRoutes result = " + listM132903d);
        return listM132903d;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public List getRoomAttendees() {
        return this.f148742i.getMemberList();
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public RoomInfoEntity getRoomInfo() {
        return this.f148742i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0146  */
    @Override // c10.InterfaceC3085x
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo4965h(C37298f state) {
        Object obj;
        RKConfConstants.UserState userState;
        C35645f0.m144276p(state, "state");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "onEngineMemberState--enter, parameters: memberState=" + state);
        if (TextUtils.isEmpty(this.f148741h.getMeetingId$RKCloudConferenceEngine_release())) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "onEngineMemberState failed: current meeting is null, so  return.");
            return;
        }
        String strM153357c = state.m153357c();
        String strM153358d = state.m153358d();
        RoomInfoEntity roomInfoEntity = this.f148742i;
        C35645f0.m144273m(strM153357c);
        ConfUserEntity userById = roomInfoEntity.getUserById(strM153357c);
        if (!TextUtils.equals(state.m153360f(), C37298f.f137674h)) {
            obj = C37298f.f137674h;
            if (userById == null) {
                this.f148737d.mo153258c("RKCloudConferenceEngine", "onEngineMemberState failed: received user is not in conf");
                return;
            }
        } else {
            if (userById != null) {
                this.f148737d.mo153258c("RKCloudConferenceEngine", "onEngineMemberState failed: received user has been exist in conf");
                return;
            }
            C35645f0.m144273m(strM153358d);
            String strM153356b = state.m153356b();
            RKConfConstants.OsType osType = RKConfConstants.OsType.parse(state.m153355a());
            obj = C37298f.f137674h;
            this.f148742i.addMember$RKCloudConferenceEngine_release(new ConfUserEntity(strM153357c, strM153358d, strM153356b, false, false, false, null, null, null, osType, 504, null));
        }
        if (TextUtils.equals(state.m153360f(), C37298f.f137682p) && TextUtils.equals(strM153357c, this.f148736c.getUserId$RKCloudConferenceEngine_release())) {
            AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.j
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.m165922S0(this.f148701a);
                }
            });
            this.f148737d.mo153258c("RKCloudConferenceEngine", "onEngineMemberState, repeat login, so need call innerLeaveRoom function .");
            m165984x0();
            return;
        }
        String strM153360f = state.m153360f();
        if (strM153360f != null) {
            switch (strM153360f.hashCode()) {
                case -1749454630:
                    if (!strM153360f.equals(C37298f.f137681o)) {
                        userState = null;
                        break;
                    } else {
                        userState = RKConfConstants.UserState.UNPUBLISH_VIDEO_SHARE;
                        break;
                    }
                case -1726991321:
                    if (strM153360f.equals(C37298f.f137676j)) {
                        userState = RKConfConstants.UserState.PUBLISH_AUDIO;
                        break;
                    }
                    break;
                case -1656003930:
                    if (strM153360f.equals(C37298f.f137683q)) {
                        userState = RKConfConstants.UserState.BEKICKOUT;
                        break;
                    }
                    break;
                case -680013197:
                    if (strM153360f.equals(C37298f.f137678l)) {
                        userState = RKConfConstants.UserState.PUBLISH_VIDEO_SHARE;
                        break;
                    }
                    break;
                case -69758191:
                    if (strM153360f.equals(C37298f.f137677k)) {
                        userState = RKConfConstants.UserState.PUBLISH_VIDEO_CAMERA;
                        break;
                    }
                    break;
                case 2314570:
                    if (strM153360f.equals(obj)) {
                        userState = RKConfConstants.UserState.JOIN;
                        break;
                    }
                    break;
                case 73293463:
                    if (strM153360f.equals(C37298f.f137675i)) {
                        userState = RKConfConstants.UserState.LEAVE;
                        break;
                    }
                    break;
                case 335606112:
                    if (strM153360f.equals(C37298f.f137679m)) {
                        userState = RKConfConstants.UserState.UNPUBLISH_AUDIO;
                        break;
                    }
                    break;
                case 1137295754:
                    if (strM153360f.equals(C37298f.f137680n)) {
                        userState = RKConfConstants.UserState.UNPUBLISH_VIDEO_CAMERA;
                        break;
                    }
                    break;
            }
        }
        if (userState != null) {
            m165963S(strM153357c, userState, true);
        }
    }

    @Override // s10.InterfaceC39965b
    /* renamed from: i */
    public void mo162502i(final String peerId, final VideoType type, final RKConferenceEngineVideoState state) {
        C35645f0.m144276p(peerId, "peerId");
        C35645f0.m144276p(type, "type");
        C35645f0.m144276p(state, "state");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "OnVideoStateChanged:  peerId = " + peerId + " ,mediaType = " + type + " ,state = " + state);
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.u
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165913L(this.f148803a, peerId, type, state);
            }
        });
    }

    /* renamed from: j0 */
    public final void m165972j0() {
        Handler handler = this.f148738e;
        if (handler != null) {
            AbstractC37289a.m153253b(handler, new Runnable() { // from class: w00.b
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.m165903E0(this.f148672a);
                }
            });
        }
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public void joinRoom(final String roomId, final RKConfRequestCallBack callback) {
        C35645f0.m144276p(roomId, "roomId");
        C35645f0.m144276p(callback, "callback");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "joinRoom--enter");
        if (this.f148738e == null) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "joinRoom workHandler == null");
            callback.onFailed(RKConfErrorCode.JOIN_ROOM_FAILED);
        } else if (!AbstractC39373c.m160144c(roomId)) {
            this.f148737d.mo153256b("RKCloudConferenceEngine", "init--failed,check parameters' format failed.");
            callback.onFailed(RKConfErrorCode.PARAMS_ERROR);
        } else {
            Handler handler = this.f148738e;
            if (handler != null) {
                AbstractC37289a.m153253b(handler, new Runnable() { // from class: w00.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        C40879p0.m165910J(this.f148709a, roomId, callback);
                    }
                });
            }
        }
    }

    @Override // q00.InterfaceC39158a
    /* renamed from: k */
    public void mo159509k(final RKLPSNotification notification) {
        C35645f0.m144276p(notification, "notification");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "onEventLPSNotification--enter,   notification=" + notification);
        if (!this.f148747n) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "onEventLPSNotification--isRtcJoinRoom=false");
            return;
        }
        if (TextUtils.equals(this.f148736c.getUserId$RKCloudConferenceEngine_release(), notification.m121125g())) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "onEventLPSNotification-- the messages form myself, so return");
            return;
        }
        if (!TextUtils.isEmpty(notification.m121126h()) && !TextUtils.equals(this.f148736c.getUserId$RKCloudConferenceEngine_release(), notification.m121126h())) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "onEventLPSNotification--receiver is not null, and not me");
            return;
        }
        if (TextUtils.isEmpty(this.f148741h.getMeetingId$RKCloudConferenceEngine_release())) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "onEventLPSNotification--meetingInfo is null, so return");
            return;
        }
        RKConfConstants.UserState userState = null;
        RKConfConstants.RoomState roomState = null;
        if (notification.m121128j()) {
            if (!TextUtils.equals(this.f148741h.getMeetingId$RKCloudConferenceEngine_release(), notification.m121127i())) {
                this.f148737d.mo153258c("RKCloudConferenceEngine", "onEventLPSNotification-- meetingId is not same  notification's roomId, so return");
                return;
            }
            if (RKLPSNotification.NotificationType.MUTE_ROOM == notification.m121124f()) {
                if (RKConfConstants.AudioState.MUTE == this.f148742i.getAudioState$RKCloudConferenceEngine_release()) {
                    this.f148737d.mo153258c("RKCloudConferenceEngine", "onEventLPSNotification--current meeting's audio status has been mute, so mute meeting does not work, so return");
                    return;
                }
                roomState = RKConfConstants.RoomState.AUDIO_MUTE;
            } else if (RKLPSNotification.NotificationType.UNMUTE_ROOM == notification.m121124f()) {
                if (RKConfConstants.AudioState.OPEN == this.f148742i.getAudioState$RKCloudConferenceEngine_release()) {
                    this.f148737d.mo153258c("RKCloudConferenceEngine", "onEventLPSNotification--current meeting's audio status has been mute, so mute meeting does not work, so return");
                    return;
                }
                roomState = RKConfConstants.RoomState.AUDIO_UNMUTE;
            } else if (RKLPSNotification.NotificationType.CLOSE_ROOM == notification.m121124f()) {
                roomState = RKConfConstants.RoomState.CLOSE;
            }
            if (roomState != null) {
                m165974p(roomState, true);
                return;
            }
            return;
        }
        if (!TextUtils.equals(this.f148741h.getMeetingId$RKCloudConferenceEngine_release(), notification.m121127i())) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "onEventLPSNotification--meetingInfo's meetingId is  " + this.f148741h.getMeetingId$RKCloudConferenceEngine_release() + ", is not same with notification's roomId, so return");
            return;
        }
        if (RKLPSNotification.NotificationType.NETWORK_QUALITY == notification.m121124f()) {
            AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.i0
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.m165942o(notification, this);
                }
            });
        }
        RKLPSNotification.NotificationType notificationTypeM121124f = notification.m121124f();
        switch (notificationTypeM121124f == null ? -1 : b.f148763d[notificationTypeM121124f.ordinal()]) {
            case 1:
                userState = RKConfConstants.UserState.AUDIO_MUTE;
                break;
            case 2:
                userState = RKConfConstants.UserState.AUDIO_UNMUTE;
                break;
            case 3:
                userState = RKConfConstants.UserState.AUDIO_BEMUTE;
                break;
            case 4:
                userState = RKConfConstants.UserState.AUDIO_BEUNMUTE;
                break;
            case 5:
                userState = RKConfConstants.UserState.VIDEO_MUTE;
                break;
            case 6:
                userState = RKConfConstants.UserState.VIDEO_UNMUTE;
                break;
            case 7:
                userState = RKConfConstants.UserState.VIDEO_BEMUTE;
                break;
            case 8:
                userState = RKConfConstants.UserState.VIDEO_BEUNMUTE;
                break;
            case 9:
                userState = RKConfConstants.UserState.BEKICKOUT;
                break;
        }
        if (userState != null) {
            String strM121120b = notification.m121120b();
            C35645f0.m144275o(strM121120b, "getBeOptUid(...)");
            m165963S(strM121120b, userState, true);
        }
    }

    @Override // q00.InterfaceC39158a
    /* renamed from: l */
    public void mo159510l(ConnectState connectState) {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "onConnectionChange : " + connectState);
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public void leaveRoom() {
        this.f148737d.mo153258c("RKCloudConferenceEngine", "leaveRoom--enter");
        Handler handler = this.f148738e;
        if (handler == null) {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "leaveRoom workHandler == null");
        } else {
            AbstractC37289a.m153253b(handler, new Runnable() { // from class: w00.h
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.m165912K0(this.f148694a);
                }
            });
        }
    }

    @Override // c10.InterfaceC3085x
    /* renamed from: m */
    public void mo4966m(List list) {
        C35645f0.m144276p(list, "list");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "OnEngineJoined--enter joinMemberSize=" + list.size());
        C32685a.m132900k(this);
        AudioSpeakModel audioSpeakModelM132896g = C32685a.m132896g();
        AudioSpeakModel audioSpeakModel = AudioSpeakModel.BLUETOOTH;
        boolean z11 = audioSpeakModelM132896g == audioSpeakModel;
        boolean zM160158l = AbstractC39374d.m160158l(this.f148740g);
        if (z11) {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "OnEngineJoined , set speaker model: bluetooth");
            m165969b0(audioSpeakModel);
        } else if (zM160158l) {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "OnEngineJoined , set speaker model: headset");
            m165969b0(AudioSpeakModel.HEADSET);
        } else {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "OnEngineJoined , set speaker model  with user set: " + this.f148755v);
            m165969b0(this.f148755v);
        }
        this.f148742i.getMembers$RKCloudConferenceEngine_release().clear();
        this.f148742i.addMember$RKCloudConferenceEngine_release(new ConfUserEntity(this.f148736c.getUserId$RKCloudConferenceEngine_release(), this.f148736c.getUserName$RKCloudConferenceEngine_release(), this.f148736c.getExt$RKCloudConferenceEngine_release(), this.f148756w, this.f148757x, this.f148758y, null, null, null, RKConfConstants.OsType.android, ResourceAdapter.f76802y, null));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C37297e c37297e = (C37297e) it.next();
            String strM153343c = c37297e.m153343c();
            C35645f0.m144275o(strM153343c, "getMemberId(...)");
            String strM153344d = c37297e.m153344d();
            C35645f0.m144275o(strM153344d, "getMemberName(...)");
            this.f148742i.addMember$RKCloudConferenceEngine_release(new ConfUserEntity(strM153343c, strM153344d, c37297e.m153342b(), c37297e.m153345e(), c37297e.m153346f(), c37297e.m153347g(), null, null, null, RKConfConstants.OsType.parse(c37297e.m153341a()), ResourceAdapter.f76802y, null));
        }
        this.f148742i.setMediaChannelState$RKCloudConferenceEngine_release(RKConfConstants.MediaChannelState.CONNECTED);
        m165974p(RKConfConstants.RoomState.STARTED, true);
        this.f148747n = true;
        if (this.f148750q) {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "OnEngineJoined--enter. reJoin");
            Handler handler = this.f148738e;
            if (handler == null) {
                this.f148737d.mo153259d("RKCloudConferenceEngine", "OnEngineJoined workHandler == null");
                return;
            } else {
                handler.post(new Runnable() { // from class: w00.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C40879p0.m165921Q0(this.f148698a);
                    }
                });
                return;
            }
        }
        this.f148737d.mo153259d("RKCloudConferenceEngine", "OnEngineJoined--enter. first join ");
        if (this.f148741h.getAutoPublishAudio$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "OnEngineJoined--. AutoPublishAudio");
            enablePublishAudioStream(true);
        }
        if (this.f148741h.getAutoPublishVideo$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "OnEngineJoined--. AutoPublishVideo");
            enablePublishVideoStream(true);
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C37297e c37297e2 = (C37297e) it2.next();
            if (c37297e2.m153345e()) {
                String strM153343c2 = c37297e2.m153343c();
                C35645f0.m144275o(strM153343c2, "getMemberId(...)");
                m165963S(strM153343c2, RKConfConstants.UserState.PUBLISH_AUDIO, true);
            }
            if (c37297e2.m153346f()) {
                String strM153343c3 = c37297e2.m153343c();
                C35645f0.m144275o(strM153343c3, "getMemberId(...)");
                m165963S(strM153343c3, RKConfConstants.UserState.PUBLISH_VIDEO_CAMERA, true);
            }
            if (c37297e2.m153347g()) {
                String strM153343c4 = c37297e2.m153343c();
                C35645f0.m144275o(strM153343c4, "getMemberId(...)");
                m165963S(strM153343c4, RKConfConstants.UserState.PUBLISH_VIDEO_SHARE, true);
            }
        }
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public RKConfErrorCode muteAllRemoteAudioStreams(final boolean z11) {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "muteAllRemoteAudioStreams--enter, mute: " + z11);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteAllRemoteAudioStreams--failed,NO ongoing meeting here.");
            RKConfErrorCode MEETING_UNSTARTED = RKConfErrorCode.MEETING_UNSTARTED;
            C35645f0.m144275o(MEETING_UNSTARTED, "MEETING_UNSTARTED");
            return MEETING_UNSTARTED;
        }
        this.f148748o = z11;
        C3084w c3084w = this.f148744k;
        if (c3084w != null) {
            c3084w.m4887G0(z11);
        }
        Handler handler = this.f148738e;
        if (handler != null) {
            handler.post(new Runnable() { // from class: w00.a0
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.m165931a0(this.f148670a, z11);
                }
            });
        }
        RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
        C35645f0.m144275o(SUCCESS, "SUCCESS");
        return SUCCESS;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public RKConfErrorCode muteAllRemoteVideoStreams(final boolean z11) {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "muteAllRemoteVideoStreams--enter, mute: " + z11);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteAllRemoteVideoStreams--failed,NO ongoing meeting here.");
            RKConfErrorCode MEETING_UNSTARTED = RKConfErrorCode.MEETING_UNSTARTED;
            C35645f0.m144275o(MEETING_UNSTARTED, "MEETING_UNSTARTED");
            return MEETING_UNSTARTED;
        }
        this.f148749p = z11;
        C3084w c3084w = this.f148744k;
        if (c3084w != null) {
            c3084w.m4889H0(z11);
        }
        Handler handler = this.f148738e;
        if (handler != null) {
            AbstractC37289a.m153253b(handler, new Runnable() { // from class: w00.o0
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.m165935h0(this.f148721a, z11);
                }
            });
        }
        RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
        C35645f0.m144275o(SUCCESS, "SUCCESS");
        return SUCCESS;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public RKConfErrorCode muteRemoteAudioStreams(String userId, boolean z11) {
        RKConfErrorCode rKConfErrorCode;
        String str;
        C35645f0.m144276p(userId, "userId");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "muteRemoteAudioStreams--enter, userId: " + userId + ", mute: " + z11);
        if (TextUtils.isEmpty(userId)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteRemoteAudioStreams--failed,parameter is null.");
            RKConfErrorCode PARAMS_ERROR = RKConfErrorCode.PARAMS_ERROR;
            C35645f0.m144275o(PARAMS_ERROR, "PARAMS_ERROR");
            return PARAMS_ERROR;
        }
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteRemoteAudioStreams--failed, NO ongoing meeting here.");
            RKConfErrorCode MEETING_UNSTARTED = RKConfErrorCode.MEETING_UNSTARTED;
            C35645f0.m144275o(MEETING_UNSTARTED, "MEETING_UNSTARTED");
            return MEETING_UNSTARTED;
        }
        if (TextUtils.equals(userId, this.f148736c.getUserId$RKCloudConferenceEngine_release())) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteRemoteAudioStreams--failed,forbid operation yourself.");
            RKConfErrorCode FORBID_OPERATION_YOURSELF = RKConfErrorCode.FORBID_OPERATION_YOURSELF;
            C35645f0.m144275o(FORBID_OPERATION_YOURSELF, "FORBID_OPERATION_YOURSELF");
            return FORBID_OPERATION_YOURSELF;
        }
        ConfUserEntity userById = this.f148742i.getUserById(userId);
        if (userById == null) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteRemoteAudioStreams--failed,  " + userId + " is not exist ");
            RKConfErrorCode USER_NOT_EXIST = RKConfErrorCode.USER_NOT_EXIST;
            C35645f0.m144275o(USER_NOT_EXIST, "USER_NOT_EXIST");
            return USER_NOT_EXIST;
        }
        if (!userById.getPublishAudio$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteRemoteAudioStreams--failed," + userId + " hasn't publish audio.");
            RKConfErrorCode AUDIO_UNPUBLISH_FORBID_OPERATION = RKConfErrorCode.AUDIO_UNPUBLISH_FORBID_OPERATION;
            C35645f0.m144275o(AUDIO_UNPUBLISH_FORBID_OPERATION, "AUDIO_UNPUBLISH_FORBID_OPERATION");
            return AUDIO_UNPUBLISH_FORBID_OPERATION;
        }
        try {
            C3084w c3084w = this.f148744k;
            Boolean boolValueOf = c3084w != null ? Boolean.valueOf(c3084w.m4901U(userById.getUserId(), z11)) : null;
            this.f148737d.mo153259d("RKCloudConferenceEngine", "muteRemoteAudioStreams--end,userId=" + userId + ", mute=" + z11 + ", result=" + boolValueOf);
            if (C35645f0.m144267g(boolValueOf, Boolean.TRUE)) {
                rKConfErrorCode = RKConfErrorCode.SUCCESS;
                str = "SUCCESS";
            } else {
                rKConfErrorCode = RKConfErrorCode.FAILURE_NO_REASON;
                str = "FAILURE_NO_REASON";
            }
            C35645f0.m144275o(rKConfErrorCode, str);
            return rKConfErrorCode;
        } catch (Exception e11) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteRemoteAudioStreams--execute exception, exception info: " + e11.getMessage());
            RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON;
        }
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public RKConfErrorCode muteRemoteVideoStreams(String userId, boolean z11) {
        RKConfErrorCode rKConfErrorCode;
        String str;
        C35645f0.m144276p(userId, "userId");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "muteRemoteVideoStreams--enter, userId: " + userId + ", mute: " + z11);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteRemoteVideoStreams--failed,NO ongoing  meeting here.");
            RKConfErrorCode MEETING_UNSTARTED = RKConfErrorCode.MEETING_UNSTARTED;
            C35645f0.m144275o(MEETING_UNSTARTED, "MEETING_UNSTARTED");
            return MEETING_UNSTARTED;
        }
        if (TextUtils.isEmpty(userId)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteRemoteVideoStreams--failed,parameter is null.");
            RKConfErrorCode PARAMS_ERROR = RKConfErrorCode.PARAMS_ERROR;
            C35645f0.m144275o(PARAMS_ERROR, "PARAMS_ERROR");
            return PARAMS_ERROR;
        }
        if (TextUtils.equals(userId, this.f148736c.getUserId$RKCloudConferenceEngine_release())) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteRemoteVideoStreams--failed,forbid operation yourself.");
            RKConfErrorCode FORBID_OPERATION_YOURSELF = RKConfErrorCode.FORBID_OPERATION_YOURSELF;
            C35645f0.m144275o(FORBID_OPERATION_YOURSELF, "FORBID_OPERATION_YOURSELF");
            return FORBID_OPERATION_YOURSELF;
        }
        ConfUserEntity userById = this.f148742i.getUserById(userId);
        if (userById == null) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteRemoteVideoStreams--failed,user: " + userId + " is not exist ");
            RKConfErrorCode USER_NOT_EXIST = RKConfErrorCode.USER_NOT_EXIST;
            C35645f0.m144275o(USER_NOT_EXIST, "USER_NOT_EXIST");
            return USER_NOT_EXIST;
        }
        if (!userById.getPublishVideo$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteRemoteVideoStreams--failed,user hasn't publish  video.");
            RKConfErrorCode AUDIO_UNPUBLISH_FORBID_OPERATION = RKConfErrorCode.AUDIO_UNPUBLISH_FORBID_OPERATION;
            C35645f0.m144275o(AUDIO_UNPUBLISH_FORBID_OPERATION, "AUDIO_UNPUBLISH_FORBID_OPERATION");
            return AUDIO_UNPUBLISH_FORBID_OPERATION;
        }
        try {
            C3084w c3084w = this.f148744k;
            Boolean boolValueOf = c3084w != null ? Boolean.valueOf(c3084w.m4921f0(userById.getUserId(), z11)) : null;
            this.f148737d.mo153259d("RKCloudConferenceEngine", "muteRemoteVideoStreams--finish, userId: " + userId + ", mute: " + z11 + " " + userId);
            if (C35645f0.m144267g(boolValueOf, Boolean.TRUE)) {
                rKConfErrorCode = RKConfErrorCode.SUCCESS;
                str = "SUCCESS";
            } else {
                rKConfErrorCode = RKConfErrorCode.FAILURE_NO_REASON;
                str = "FAILURE_NO_REASON";
            }
            C35645f0.m144275o(rKConfErrorCode, str);
            return rKConfErrorCode;
        } catch (Exception e11) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteRemoteVideoStreams--execute exception, exception info: " + e11.getMessage());
            RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON;
        }
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public void muteRoom(boolean z11, RKConfRequestCallBack callBack) {
        C35645f0.m144276p(callBack, "callBack");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "muteRoom--enter, mute: " + z11);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteRoom--failed,NO ongoing meeting here.");
            callBack.onFailed(RKConfErrorCode.MEETING_UNSTARTED);
        } else if (AbstractC39372b.m160141a(this.f148740g)) {
            C40609i.m165239i(this.f148736c.getHost$RKCloudConferenceEngine_release(), new Mute(this.f148741h.getMeetingId$RKCloudConferenceEngine_release(), this.f148741h.getSs$RKCloudConferenceEngine_release(), "", z11 ? "1" : "0"), new h(callBack, z11, this.f148739f));
        } else {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteRoom--failed,NO network.");
            callBack.onFailed(RKConfErrorCode.NO_NETWORK);
        }
    }

    /* renamed from: o0 */
    public final void m165973o0() {
        Handler handler = this.f148738e;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: w00.l
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.m165906G0(this.f148705a);
                }
            }, 3000L);
        }
    }

    /* renamed from: q */
    public final void m165975q(final RKConfErrorCode rKConfErrorCode, final RKConfRequestCallBack rKConfRequestCallBack) {
        this.f148737d.mo153258c("RKCloudConferenceEngine", "init--onFailed--failed, errorCode info: " + rKConfErrorCode);
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.c0
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165949x(rKConfRequestCallBack, rKConfErrorCode);
            }
        });
    }

    /* renamed from: q0 */
    public final boolean m165976q0(String str) {
        this.f148736c.setHost$RKCloudConferenceEngine_release(String.valueOf(str != null ? C36680l0.m150164b6(str).toString() : null));
        this.f148737d.mo153259d("RKCloudConferenceEngine", "setRootHost--enter, rootHost=" + str);
        if (TextUtils.isEmpty(str)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "setRootHost--failed,  use default url");
            this.f148736c.setHost$RKCloudConferenceEngine_release("https://meeting.chaoxing.com/");
            return true;
        }
        if (!C36670g0.m149880H2(this.f148736c.getHost$RKCloudConferenceEngine_release(), "https://", true)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "setRootHost--failed,parameter error.");
            return false;
        }
        if (!C36670g0.m149919b2(this.f148736c.getHost$RKCloudConferenceEngine_release(), "/", false, 2, null)) {
            RKEngineConfig rKEngineConfig = this.f148736c;
            rKEngineConfig.setHost$RKCloudConferenceEngine_release(rKEngineConfig.getHost$RKCloudConferenceEngine_release() + "/");
        }
        this.f148737d.mo153259d("RKCloudConferenceEngine", "setRootHost--finish.");
        return true;
    }

    /* renamed from: r */
    public final void m165977r(ConfUserEntity confUserEntity) {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "reJoinNewUser: " + confUserEntity.getUserId());
        m165963S(confUserEntity.getUserId(), RKConfConstants.UserState.JOIN, true);
        if (confUserEntity.getPublishAudio$RKCloudConferenceEngine_release()) {
            m165963S(confUserEntity.getUserId(), RKConfConstants.UserState.PUBLISH_AUDIO, true);
        }
        if (confUserEntity.getPublishVideo$RKCloudConferenceEngine_release()) {
            m165963S(confUserEntity.getUserId(), RKConfConstants.UserState.PUBLISH_VIDEO_CAMERA, true);
        }
    }

    /* renamed from: s0 */
    public final void m165979s0() {
        Handler handler = this.f148738e;
        if (handler != null) {
            AbstractC37289a.m153253b(handler, new Runnable() { // from class: w00.c
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.m165909I0(this.f148674a);
                }
            });
        }
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public void sendCustomMessage(String str, String msg, RKConfRequestCallBack callBack) {
        C35645f0.m144276p(msg, "msg");
        C35645f0.m144276p(callBack, "callBack");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "sendCustomMessage--enter, dest=" + str + ", msg=" + msg);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "sendCustomMessage--failed,NO ongoing meeting here.");
            callBack.onFailed(RKConfErrorCode.MEETING_UNSTARTED);
            return;
        }
        if (TextUtils.isEmpty(msg)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "sendCustomMessage--failed,message is empty.");
            callBack.onFailed(RKConfErrorCode.PARAMS_ERROR);
            return;
        }
        if (!AbstractC39372b.m160141a(this.f148740g)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "sendCustomMessage--failed,NO network.");
            callBack.onFailed(RKConfErrorCode.NO_NETWORK);
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            RoomInfoEntity roomInfoEntity = this.f148742i;
            C35645f0.m144273m(str);
            if (roomInfoEntity.getUserById(str) == null) {
                this.f148737d.mo153258c("RKCloudConferenceEngine", "sendCustomMessage--failed,receiver is not exist.");
                callBack.onFailed(RKConfErrorCode.USER_NOT_EXIST);
                return;
            }
        }
        C40609i.m165238h(this.f148736c.getHost$RKCloudConferenceEngine_release(), new SendMessage(this.f148741h.getMeetingId$RKCloudConferenceEngine_release(), msg, this.f148741h.getSs$RKCloudConferenceEngine_release(), str), new k(callBack, this.f148739f));
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public RKConfErrorCode setCameraDevice(CameraCaptureConfig device) {
        C35645f0.m144276p(device, "device");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "setCameraDevice: " + device);
        this.f148727B = device;
        if (this.f148729D) {
            InterfaceC32690f interfaceC32690fM132894e = C32685a.m132894e();
            Context context = this.f148740g;
            C35645f0.m144273m(context);
            interfaceC32690fM132894e.mo132924o(context, device, this);
        }
        RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
        C35645f0.m144275o(SUCCESS, "SUCCESS");
        return SUCCESS;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public void setMinimumVolumeBoundary(int i11) {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "setMinimumVolumeBoundary threshold = " + i11);
        C3084w c3084w = this.f148744k;
        if (c3084w != null) {
            c3084w.m4890I(i11);
        }
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public boolean setUserExt(String ext) {
        C35645f0.m144276p(ext, "ext");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "setUserExt: ext = " + ext);
        if (AbstractC39373c.m160142a(ext)) {
            this.f148736c.setExt$RKCloudConferenceEngine_release(ext);
            return true;
        }
        this.f148737d.mo153258c("RKCloudConferenceEngine", "setUserExt--failed,ext > 500.");
        return false;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public RKConfErrorCode setVideoDisplay(VideoDisplayConfig config) {
        C35645f0.m144276p(config, "config");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "setVideoDisplay: " + config);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "setVideoDisplay--failed,conference not started.");
            RKConfErrorCode MEETING_UNSTARTED = RKConfErrorCode.MEETING_UNSTARTED;
            C35645f0.m144275o(MEETING_UNSTARTED, "MEETING_UNSTARTED");
            return MEETING_UNSTARTED;
        }
        if (TextUtils.isEmpty(config.f113637a) || config.f113638b == null) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "setVideoDisplay--failed,Parameter is empty.");
            RKConfErrorCode PARAMS_ERROR = RKConfErrorCode.PARAMS_ERROR;
            C35645f0.m144275o(PARAMS_ERROR, "PARAMS_ERROR");
            return PARAMS_ERROR;
        }
        C3084w c3084w = this.f148744k;
        Boolean boolValueOf = c3084w != null ? Boolean.valueOf(c3084w.m4957y(config)) : null;
        this.f148737d.mo153259d("RKCloudConferenceEngine", "setVideoDisplay--finish " + boolValueOf);
        if (C35645f0.m144267g(boolValueOf, Boolean.TRUE)) {
            RKConfErrorCode rKConfErrorCode = RKConfErrorCode.SUCCESS;
            C35645f0.m144273m(rKConfErrorCode);
            return rKConfErrorCode;
        }
        RKConfErrorCode rKConfErrorCode2 = RKConfErrorCode.FAILURE_NO_REASON;
        C35645f0.m144273m(rKConfErrorCode2);
        return rKConfErrorCode2;
    }

    /* renamed from: u */
    public final void m165980u(GetRoomResponse getRoomResponse, final RKConfRequestCallBack rKConfRequestCallBack, boolean z11) {
        if (z11) {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "reJoinRoom success");
        } else {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "joinRoom success");
        }
        this.f148741h.setMeetingId$RKCloudConferenceEngine_release(getRoomResponse.m121176a());
        this.f148753t = this.f148741h.getMeetingId$RKCloudConferenceEngine_release() + "_" + this.f148736c.getUserId$RKCloudConferenceEngine_release();
        RoomServer roomServerM121177b = getRoomResponse.m121177b();
        this.f148741h.setLpsUrl$RKCloudConferenceEngine_release(roomServerM121177b.m121232b());
        this.f148741h.setRtcEngineUrl$RKCloudConferenceEngine_release("wss://" + roomServerM121177b.m121231a() + Constants.COLON_SEPARATOR + roomServerM121177b.m121234d());
        this.f148739f.post(new Runnable() { // from class: w00.b0
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165943p0(rKConfRequestCallBack);
            }
        });
        m165960P0();
        m165972j0();
        if (z11) {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "reJoinRoom--onSuccess--execute success.");
        } else {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "joinRoom--onSuccess--execute success.");
        }
    }

    /* renamed from: u0 */
    public final C37295c m165981u0() {
        C37295c c37295c = new C37295c();
        c37295c.m153312r(this.f148741h.getSs$RKCloudConferenceEngine_release());
        c37295c.m153305k(this.f148741h.getMeetingId$RKCloudConferenceEngine_release());
        c37295c.m153311q(this.f148741h.getRtcEngineUrl$RKCloudConferenceEngine_release());
        c37295c.m153306l(this.f148736c.getUserId$RKCloudConferenceEngine_release());
        c37295c.m153307m(this.f148736c.getUserName$RKCloudConferenceEngine_release());
        c37295c.m153304j(this.f148736c.getExt$RKCloudConferenceEngine_release());
        c37295c.m153308n(this.f148750q);
        c37295c.m153310p(this.f148741h.getReportSocketClose$RKCloudConferenceEngine_release());
        c37295c.m153309o(this.f148741h.getReportProtocolTime$RKCloudConferenceEngine_release());
        return c37295c;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public void unInit() {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "unInit--enter");
        Handler handler = this.f148738e;
        if (handler != null) {
            AbstractC37289a.m153253b(handler, new Runnable() { // from class: w00.e0
                @Override // java.lang.Runnable
                public final void run() {
                    C40879p0.m165928W0(this.f148681a);
                }
            });
        }
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public RKConfErrorCode updateShareFormat(VideoResolution resolution, int i11) {
        C35645f0.m144276p(resolution, "resolution");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "updateShareFormat--enter, " + resolution + " fps " + i11);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "updateShareFormat--failed,Current conference not started.");
            RKConfErrorCode MEETING_UNSTARTED = RKConfErrorCode.MEETING_UNSTARTED;
            C35645f0.m144275o(MEETING_UNSTARTED, "MEETING_UNSTARTED");
            return MEETING_UNSTARTED;
        }
        if (1 > i11 || i11 >= 31) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "updateShareFormat--failed,fps no in [1,30]");
            RKConfErrorCode PARAMS_ERROR = RKConfErrorCode.PARAMS_ERROR;
            C35645f0.m144275o(PARAMS_ERROR, "PARAMS_ERROR");
            return PARAMS_ERROR;
        }
        this.f148726A.f120e = i11;
        C3084w c3084w = this.f148744k;
        if (c3084w == null) {
            RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON;
        }
        if (C35645f0.m144267g(Boolean.valueOf(c3084w.m4959z(resolution, i11)), Boolean.TRUE)) {
            RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
            C35645f0.m144275o(SUCCESS, "SUCCESS");
            return SUCCESS;
        }
        RKConfErrorCode FAILURE_NO_REASON2 = RKConfErrorCode.FAILURE_NO_REASON;
        C35645f0.m144275o(FAILURE_NO_REASON2, "FAILURE_NO_REASON");
        return FAILURE_NO_REASON2;
    }

    /* renamed from: v */
    public final void m165982v(ProFileResponse proFileResponse, final RKConfRequestCallBack rKConfRequestCallBack) {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "onInitSuccess: ");
        Context context = this.f148740g;
        C35645f0.m144273m(context);
        String absolutePath = AbstractC39374d.m160147a(this.f148740g, this.f148736c.getLogPath$RKCloudConferenceEngine_release()).getAbsolutePath();
        C35645f0.m144275o(absolutePath, "getAbsolutePath(...)");
        C32685a.m132892b(context, absolutePath);
        Context context2 = this.f148740g;
        C37841f c37841f = this.f148737d;
        C39964a c39964a = this.f148745l;
        C35645f0.m144273m(c39964a);
        C3084w c3084w = new C3084w(context2, c37841f, c39964a, this, this);
        this.f148744k = c3084w;
        c3084w.m4874A(this.f148734a, this.f148736c.getUseMedia$RKCloudConferenceEngine_release());
        C38866j.m158674h(proFileResponse.m121214a());
        C40409a.m164257n(proFileResponse.m121214a());
        boolean zContains = proFileResponse.m121215b().contains("clientAction");
        boolean zContains2 = proFileResponse.m121215b().contains("socket_close");
        boolean zContains3 = proFileResponse.m121215b().contains("protocal_time");
        List<SdkConfig> listM121216c = proFileResponse.m121216c();
        if (listM121216c != null) {
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listM121216c, 10));
            for (SdkConfig sdkConfig : listM121216c) {
                arrayList.add(new C2846a(sdkConfig.m121240d(), sdkConfig.m121237a(), sdkConfig.m121239c(), sdkConfig.m121238b()));
            }
            C2851f.f2827a.m3121d(arrayList);
        }
        C40409a.m164253g(zContains);
        this.f148741h.setClientAction$RKCloudConferenceEngine_release(zContains);
        this.f148741h.setReportProtocolTime$RKCloudConferenceEngine_release(zContains3);
        this.f148741h.setReportSocketClose$RKCloudConferenceEngine_release(zContains2);
        this.f148741h.setSs$RKCloudConferenceEngine_release(proFileResponse.m121217d());
        C38866j.m158680p(proFileResponse.m121217d());
        this.f148746m = true;
        if (!TextUtils.isEmpty(proFileResponse.m121214a())) {
            Context context3 = this.f148740g;
            C35645f0.m144273m(context3);
            File fileM160147a = AbstractC39374d.m160147a(this.f148740g, this.f148736c.getLogPath$RKCloudConferenceEngine_release());
            C35645f0.m144275o(fileM160147a, "getCrashPath(...)");
            C38866j.m158669a(context3, fileM160147a);
        }
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.e
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165937k0(rKConfRequestCallBack);
            }
        });
        this.f148737d.mo153259d("RKCloudConferenceEngine", "init--onSuccess--execute success.");
    }

    /* renamed from: w0 */
    public final void m165983w0() throws CameraAccessException {
        this.f148737d.m155659f(this.f148740g, this.f148736c.getUserId$RKCloudConferenceEngine_release() + "_" + this.f148736c.getRoomId$RKCloudConferenceEngine_release(), this.f148736c.getLogPath$RKCloudConferenceEngine_release());
        this.f148737d.mo153259d("RKCloudConferenceEngine", "device info: " + AbstractC39374d.m160157k(this.f148740g));
        this.f148737d.mo153259d("RKCloudConferenceEngine", "sdk version : " + RKCloudConferenceEngine.Companion.m121117f());
        m165958L0();
        C2850e.m3114i(this.f148737d);
        C2850e.m3115j(this.f148737d);
        C2850e.m3113h(true);
    }

    /* renamed from: x0 */
    public final void m165984x0() {
        this.f148737d.mo153258c("RKCloudConferenceEngine", "innerLeaveRoom--enter");
        leaveRoom();
    }

    /* renamed from: z0 */
    public final void m165985z0() {
        this.f148737d.mo153258c("RKCloudConferenceEngine", "needClearDataWhenLeaveRoom--enter, execLeaveRoomFun=true");
        this.f148747n = false;
        this.f148737d.mo153259d("RKCloudConferenceEngine", "needClearDataWhenLeaveRoom--need call leaveRoom function.");
        try {
            C3084w c3084w = this.f148744k;
            if (c3084w != null) {
                c3084w.m4881D0();
            }
        } catch (Exception e11) {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "needClearDataWhenLeaveRoom--call leaveRoom function error, info: " + e11.getMessage());
        }
        deleteDataChannel();
        m165979s0();
        C32685a.m132901l(this);
        this.f148742i.clear$RKCloudConferenceEngine_release();
        this.f148750q = false;
        this.f148751r = 0;
        this.f148756w = false;
        this.f148757x = false;
        this.f148758y = false;
        this.f148759z = false;
        this.f148737d.mo153259d("RKCloudConferenceEngine", "needClearDataWhenLeaveRoom--finish.");
    }

    /* renamed from: C */
    public static final void m165899C(C40879p0 c40879p0, ConfUserEntity confUserEntity) {
        c40879p0.m165963S(confUserEntity.getUserId(), RKConfConstants.UserState.PUBLISH_VIDEO_SHARE, true);
    }

    /* renamed from: G0 */
    public static final void m165906G0(C40879p0 c40879p0) {
        c40879p0.m165954D0();
    }

    /* renamed from: O0 */
    public static final void m165918O0(C40879p0 c40879p0) {
        c40879p0.m165954D0();
    }

    /* renamed from: Q0 */
    public static final void m165921Q0(C40879p0 c40879p0) {
        c40879p0.m165971e0();
    }

    /* renamed from: V0 */
    public static final void m165927V0(C40879p0 c40879p0) {
        C32685a.m132894e().mo132925p(c40879p0);
    }

    /* renamed from: o */
    public static final void m165942o(RKLPSNotification rKLPSNotification, C40879p0 c40879p0) {
        for (C38853a c38853a : rKLPSNotification.m121123e()) {
            RKConfEventCallBack rKConfEventCallBack = c40879p0.f148735b;
            RtcConnection rtcConnection = c40879p0.f148733H;
            String strM158647c = c38853a.m158647c();
            RKConferenceEngineQualityType rKConferenceEngineQualityTypeType = RKConferenceEngineQualityType.type(c38853a.m158646b());
            C35645f0.m144275o(rKConferenceEngineQualityTypeType, "type(...)");
            RKConferenceEngineQualityType rKConferenceEngineQualityTypeType2 = RKConferenceEngineQualityType.type(c38853a.m158645a());
            C35645f0.m144275o(rKConferenceEngineQualityTypeType2, "type(...)");
            rKConfEventCallBack.onNetworkQuality(rtcConnection, strM158647c, rKConferenceEngineQualityTypeType, rKConferenceEngineQualityTypeType2);
        }
    }

    /* renamed from: t */
    public static final void m165945t(ConfUserEntity confUserEntity, C40879p0 c40879p0, String str) {
        if (confUserEntity.getPublishAudio$RKCloudConferenceEngine_release()) {
            c40879p0.f148735b.onRoomMemberStateChange(c40879p0.f148733H, str, RKConfConstants.UserState.UNPUBLISH_AUDIO);
        }
        if (confUserEntity.getPublishAudio$RKCloudConferenceEngine_release()) {
            c40879p0.f148735b.onRoomMemberStateChange(c40879p0.f148733H, str, RKConfConstants.UserState.UNPUBLISH_VIDEO_CAMERA);
        }
        if (confUserEntity.getPublishAudio$RKCloudConferenceEngine_release()) {
            c40879p0.f148735b.onRoomMemberStateChange(c40879p0.f148733H, str, RKConfConstants.UserState.UNPUBLISH_VIDEO_SHARE);
        }
        c40879p0.f148735b.onRoomMemberStateChange(c40879p0.f148733H, str, RKConfConstants.UserState.LEAVE);
    }

    /* renamed from: x */
    public static final void m165949x(RKConfRequestCallBack rKConfRequestCallBack, RKConfErrorCode rKConfErrorCode) {
        rKConfRequestCallBack.onFailed(rKConfErrorCode);
    }

    /* renamed from: L0 */
    public final void m165958L0() {
        for (Map.Entry entry : C29953g.m121346n().entrySet()) {
            this.f148737d.mo153259d("RKCloudConferenceEngine", entry.getKey() + "<=============================>");
            for (MediaCodecInfo mediaCodecInfo : (List) entry.getValue()) {
                C37841f c37841f = this.f148737d;
                Object key = entry.getKey();
                String name = mediaCodecInfo.getName();
                String string = Arrays.toString(mediaCodecInfo.getSupportedTypes());
                C35645f0.m144275o(string, "toString(...)");
                c37841f.mo153259d("RKCloudConferenceEngine", key + "->" + name + " " + string);
            }
        }
    }

    /* renamed from: X */
    public final void m165966X(ConfUserEntity confUserEntity, ConfUserEntity confUserEntity2) {
        if (confUserEntity.getPublishVideo$RKCloudConferenceEngine_release() != confUserEntity2.getPublishVideo$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeRemoteVideo: " + confUserEntity.getUserId() + "  publishVideo change to " + confUserEntity.getPublishVideo$RKCloudConferenceEngine_release());
            if (confUserEntity.getPublishVideo$RKCloudConferenceEngine_release()) {
                m165963S(confUserEntity.getUserId(), RKConfConstants.UserState.PUBLISH_VIDEO_CAMERA, true);
                return;
            } else {
                m165963S(confUserEntity.getUserId(), RKConfConstants.UserState.UNPUBLISH_VIDEO_CAMERA, true);
                return;
            }
        }
        if (confUserEntity.getPublishVideo$RKCloudConferenceEngine_release()) {
            if (this.f148752s.getOpenVideoUsers$RKCloudConferenceEngine_release().contains(confUserEntity.getUserId())) {
                this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeRemoteVideo: " + confUserEntity.getUserId() + "  enableSubscribeVideo(true)");
                C3084w c3084w = this.f148744k;
                if (c3084w != null) {
                    c3084w.m4882E(true, confUserEntity.getUserId(), "video");
                    return;
                }
                return;
            }
            this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeRemoteVideo: " + confUserEntity.getUserId() + "  updateUserState(PUBLISH_VIDEO_CAMERA)");
            m165963S(confUserEntity.getUserId(), RKConfConstants.UserState.PUBLISH_VIDEO_CAMERA, true);
            return;
        }
        if (this.f148752s.getOpenVideoUsers$RKCloudConferenceEngine_release().contains(confUserEntity.getUserId())) {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeRemoteVideo: " + confUserEntity.getUserId() + "  updateUserState(UNPUBLISH_VIDEO_CAMERA)");
            m165963S(confUserEntity.getUserId(), RKConfConstants.UserState.UNPUBLISH_VIDEO_CAMERA, true);
        }
    }

    @Override // q00.InterfaceC39158a
    /* renamed from: b */
    public void mo159506b(boolean z11) {
        this.f148737d.mo153259d("RKCloudConferenceEngine", "onReceiveAuthResult  authResult " + z11);
    }

    /* renamed from: b0 */
    public final boolean m165969b0(AudioSpeakModel audioSpeakModel) {
        return C32685a.m132902m(audioSpeakModel);
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public RKConfErrorCode enableSubscribeAudioStream(String userId, boolean z11) {
        RKConfErrorCode rKConfErrorCode;
        String str;
        C35645f0.m144276p(userId, "userId");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "enableSubscribeAudioStream--start, userId: " + userId + ", enable: " + z11);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enableSubscribeAudioStream--failed,Current conference not started.");
            RKConfErrorCode MEETING_UNSTARTED = RKConfErrorCode.MEETING_UNSTARTED;
            C35645f0.m144275o(MEETING_UNSTARTED, "MEETING_UNSTARTED");
            return MEETING_UNSTARTED;
        }
        if (TextUtils.isEmpty(userId)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enableSubscribeAudioStream--failed: Parameter is empty.");
            RKConfErrorCode PARAMS_ERROR = RKConfErrorCode.PARAMS_ERROR;
            C35645f0.m144275o(PARAMS_ERROR, "PARAMS_ERROR");
            return PARAMS_ERROR;
        }
        if (!this.f148736c.getUseMedia$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enableSubscribeAudioStream-- , useMedia == false ");
            RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON;
        }
        if (z11 && C36670g0.m149920c2(userId, this.f148736c.getUserId$RKCloudConferenceEngine_release(), true)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enableSubscribeAudioStream--failed,Can't subscriber yourself.");
            RKConfErrorCode AUDIO_SUBSCRIBE_FORBID_YOURSELF = RKConfErrorCode.AUDIO_SUBSCRIBE_FORBID_YOURSELF;
            C35645f0.m144275o(AUDIO_SUBSCRIBE_FORBID_YOURSELF, "AUDIO_SUBSCRIBE_FORBID_YOURSELF");
            return AUDIO_SUBSCRIBE_FORBID_YOURSELF;
        }
        ConfUserEntity userById = this.f148742i.getUserById(userId);
        if (userById == null) {
            if (z11) {
                this.f148737d.mo153258c("RKCloudConferenceEngine", "enableSubscribeAudioStream--failed,NO such userId " + userId);
                RKConfErrorCode UN_MEETING_USER = RKConfErrorCode.UN_MEETING_USER;
                C35645f0.m144275o(UN_MEETING_USER, "UN_MEETING_USER");
                return UN_MEETING_USER;
            }
            RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
            C35645f0.m144275o(SUCCESS, "SUCCESS");
            return SUCCESS;
        }
        boolean zM4880D = false;
        try {
            C3084w c3084w = this.f148744k;
            C35645f0.m144273m(c3084w);
            zM4880D = c3084w.m4880D(z11, userById.getUserId());
        } catch (Exception e11) {
            this.f148737d.mo153257b("RKCloudConferenceEngine", "enableSubscribeAudioStream--execute exception, info: " + e11.getMessage(), e11);
        }
        if (zM4880D) {
            if (z11) {
                this.f148742i.getOpenAudioUsers$RKCloudConferenceEngine_release().add(userId);
            } else {
                this.f148742i.getOpenAudioUsers$RKCloudConferenceEngine_release().remove(userId);
            }
            this.f148737d.mo153259d("RKCloudConferenceEngine", "enableSubscribeAudioStream end,userid=" + userId + ",enable=" + z11 + ",result=" + zM4880D);
            if (zM4880D) {
                RKConfErrorCode SUCCESS2 = RKConfErrorCode.SUCCESS;
                C35645f0.m144275o(SUCCESS2, "SUCCESS");
                return SUCCESS2;
            }
            RKConfErrorCode FAILURE_NO_REASON2 = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON2, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON2;
        }
        if (z11) {
            rKConfErrorCode = RKConfErrorCode.AUDIO_SUBSCRIBE_OPEN_FAILED;
            str = "AUDIO_SUBSCRIBE_OPEN_FAILED";
        } else {
            rKConfErrorCode = RKConfErrorCode.AUDIO_SUBSCRIBE_CANCEL_FAILED;
            str = "AUDIO_SUBSCRIBE_CANCEL_FAILED";
        }
        C35645f0.m144275o(rKConfErrorCode, str);
        return rKConfErrorCode;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public RKConfErrorCode enableSubscribeShareStream(String userId, boolean z11) {
        C35645f0.m144276p(userId, "userId");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "enableSubscribeShareStream--enter, userId=" + userId + ", enable=" + z11);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enableSubscribeShareStream--failed,conference not started.");
            RKConfErrorCode MEETING_UNSTARTED = RKConfErrorCode.MEETING_UNSTARTED;
            C35645f0.m144275o(MEETING_UNSTARTED, "MEETING_UNSTARTED");
            return MEETING_UNSTARTED;
        }
        if (TextUtils.isEmpty(userId)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enableSubscribeShareStream--failed,Parameter is empty.");
            RKConfErrorCode PARAMS_ERROR = RKConfErrorCode.PARAMS_ERROR;
            C35645f0.m144275o(PARAMS_ERROR, "PARAMS_ERROR");
            return PARAMS_ERROR;
        }
        if (!this.f148736c.getUseMedia$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enableSubscribeShareStream-- , useMedia == false ");
            RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON;
        }
        if (C36670g0.m149920c2(userId, this.f148736c.getUserId$RKCloudConferenceEngine_release(), true)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enableSubscribeShareStream--failed,Can't subscriber yourself.");
            RKConfErrorCode SHARE_SUBSCRIBE_FORBID_YOURSELF = RKConfErrorCode.SHARE_SUBSCRIBE_FORBID_YOURSELF;
            C35645f0.m144275o(SHARE_SUBSCRIBE_FORBID_YOURSELF, "SHARE_SUBSCRIBE_FORBID_YOURSELF");
            return SHARE_SUBSCRIBE_FORBID_YOURSELF;
        }
        if (this.f148742i.getUserById(userId) == null) {
            if (z11) {
                this.f148737d.mo153258c("RKCloudConferenceEngine", "enableSubscribeShareStream--failed,NO  such userId in the current conference.");
                RKConfErrorCode UN_MEETING_USER = RKConfErrorCode.UN_MEETING_USER;
                C35645f0.m144275o(UN_MEETING_USER, "UN_MEETING_USER");
                return UN_MEETING_USER;
            }
            RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
            C35645f0.m144275o(SUCCESS, "SUCCESS");
            return SUCCESS;
        }
        C3084w c3084w = this.f148744k;
        C35645f0.m144273m(c3084w);
        boolean zM4882E = c3084w.m4882E(z11, userId, "share");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "enableSubscribeShareStream--finish,userId: " + userId + ",enable: " + z11 + ",result:" + zM4882E);
        if (zM4882E) {
            if (z11) {
                this.f148742i.getOpenShareUsers$RKCloudConferenceEngine_release().add(userId);
            } else {
                this.f148742i.getOpenShareUsers$RKCloudConferenceEngine_release().remove(userId);
            }
            RKConfErrorCode SUCCESS2 = RKConfErrorCode.SUCCESS;
            C35645f0.m144275o(SUCCESS2, "SUCCESS");
            return SUCCESS2;
        }
        if (z11) {
            RKConfErrorCode SHARE_SUBSCRIBE_OPEN_FAILED = RKConfErrorCode.SHARE_SUBSCRIBE_OPEN_FAILED;
            C35645f0.m144275o(SHARE_SUBSCRIBE_OPEN_FAILED, "SHARE_SUBSCRIBE_OPEN_FAILED");
            return SHARE_SUBSCRIBE_OPEN_FAILED;
        }
        RKConfErrorCode SHARE_SUBSCRIBE_CANCEL_FAILED = RKConfErrorCode.SHARE_SUBSCRIBE_CANCEL_FAILED;
        C35645f0.m144275o(SHARE_SUBSCRIBE_CANCEL_FAILED, "SHARE_SUBSCRIBE_CANCEL_FAILED");
        return SHARE_SUBSCRIBE_CANCEL_FAILED;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public RKConfErrorCode enableSubscribeVideoStream(String userId, boolean z11) {
        C35645f0.m144276p(userId, "userId");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "enableSubscribeVideoStream--enter, userId=" + userId + ", enable=" + z11);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enableSubscribeVideoStream--failed,Current conference not started.");
            RKConfErrorCode MEETING_UNSTARTED = RKConfErrorCode.MEETING_UNSTARTED;
            C35645f0.m144275o(MEETING_UNSTARTED, "MEETING_UNSTARTED");
            return MEETING_UNSTARTED;
        }
        if (TextUtils.isEmpty(userId)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enableSubscribeVideoStream--failed,Parameter is empty.");
            RKConfErrorCode PARAMS_ERROR = RKConfErrorCode.PARAMS_ERROR;
            C35645f0.m144275o(PARAMS_ERROR, "PARAMS_ERROR");
            return PARAMS_ERROR;
        }
        if (!this.f148736c.getUseMedia$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enableSubscribeVideoStream-- , useMedia == false ");
            RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
            return FAILURE_NO_REASON;
        }
        if (C36670g0.m149920c2(userId, this.f148736c.getUserId$RKCloudConferenceEngine_release(), true)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "enableSubscribeVideoStream--failed,Can't subscriber yourself.");
            RKConfErrorCode CAMERA_SUBSCRIBE_FORBID_YOURSELF = RKConfErrorCode.CAMERA_SUBSCRIBE_FORBID_YOURSELF;
            C35645f0.m144275o(CAMERA_SUBSCRIBE_FORBID_YOURSELF, "CAMERA_SUBSCRIBE_FORBID_YOURSELF");
            return CAMERA_SUBSCRIBE_FORBID_YOURSELF;
        }
        ConfUserEntity userById = this.f148742i.getUserById(userId);
        if (userById == null) {
            if (z11) {
                this.f148737d.mo153258c("RKCloudConferenceEngine", "enableSubscribeVideoStream--failed,NO  such userId " + userId);
                RKConfErrorCode UN_MEETING_USER = RKConfErrorCode.UN_MEETING_USER;
                C35645f0.m144275o(UN_MEETING_USER, "UN_MEETING_USER");
                return UN_MEETING_USER;
            }
            RKConfErrorCode SUCCESS = RKConfErrorCode.SUCCESS;
            C35645f0.m144275o(SUCCESS, "SUCCESS");
            return SUCCESS;
        }
        C3084w c3084w = this.f148744k;
        C35645f0.m144273m(c3084w);
        boolean zM4882E = c3084w.m4882E(z11, userById.getUserId(), "video");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "enableSubscribeVideoStream--finish,userId: " + userId + ",enable: " + z11 + ",result:" + zM4882E);
        if (zM4882E) {
            if (z11) {
                this.f148742i.getOpenVideoUsers$RKCloudConferenceEngine_release().add(userId);
            } else {
                this.f148742i.getOpenVideoUsers$RKCloudConferenceEngine_release().remove(userId);
            }
            RKConfErrorCode SUCCESS2 = RKConfErrorCode.SUCCESS;
            C35645f0.m144275o(SUCCESS2, "SUCCESS");
            return SUCCESS2;
        }
        if (z11) {
            RKConfErrorCode CAMERA_SUBSCRIBE_OPEN_FAILED = RKConfErrorCode.CAMERA_SUBSCRIBE_OPEN_FAILED;
            C35645f0.m144275o(CAMERA_SUBSCRIBE_OPEN_FAILED, "CAMERA_SUBSCRIBE_OPEN_FAILED");
            return CAMERA_SUBSCRIBE_OPEN_FAILED;
        }
        RKConfErrorCode CAMERA_SUBSCRIBE_CANCEL_FAILED = RKConfErrorCode.CAMERA_SUBSCRIBE_CANCEL_FAILED;
        C35645f0.m144275o(CAMERA_SUBSCRIBE_CANCEL_FAILED, "CAMERA_SUBSCRIBE_CANCEL_FAILED");
        return CAMERA_SUBSCRIBE_CANCEL_FAILED;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public AudioSpeakModel getCurrSpeakerMode() {
        AudioSpeakModel audioSpeakModelM132896g = C32685a.m132896g();
        this.f148737d.mo153259d("RKCloudConferenceEngine", "getCurrSpeakerMode--enter, currAudioModel=" + audioSpeakModelM132896g);
        return audioSpeakModelM132896g;
    }

    @Override // s10.InterfaceC39966c
    /* renamed from: j */
    public void mo162503j(final C37301i stats) {
        C35645f0.m144276p(stats, "stats");
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.f0
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165920Q(this.f148684a, stats);
            }
        });
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public void kickOut(String userId, RKConfRequestCallBack callBack) {
        C35645f0.m144276p(userId, "userId");
        C35645f0.m144276p(callBack, "callBack");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "kickOut--enter, userId=" + userId);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "kickOut--failed,NO ongoing meeting here.");
            callBack.onFailed(RKConfErrorCode.MEETING_UNSTARTED);
            return;
        }
        if (TextUtils.isEmpty(userId)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "kickOut--failed,Parameter is empty.");
            callBack.onFailed(RKConfErrorCode.PARAMS_ERROR);
            return;
        }
        if (TextUtils.equals(userId, this.f148736c.getUserId$RKCloudConferenceEngine_release())) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "kickOut--failed,Forbid kick yourself.");
            callBack.onFailed(RKConfErrorCode.FORBID_OPERATION_YOURSELF);
            return;
        }
        ConfUserEntity userById = this.f148742i.getUserById(userId);
        if (userById == null) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "kickOut--failed,NO such user in the current conference.");
            callBack.onFailed(RKConfErrorCode.UN_MEETING_USER);
        } else if (!AbstractC39372b.m160141a(this.f148740g)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "kickOut--failed,NO network.");
            callBack.onFailed(RKConfErrorCode.NO_NETWORK);
        } else {
            C40609i.m165235e(this.f148736c.getHost$RKCloudConferenceEngine_release(), new KickOut(this.f148741h.getMeetingId$RKCloudConferenceEngine_release(), this.f148741h.getSs$RKCloudConferenceEngine_release(), userId), new f(userById, callBack, this.f148739f));
        }
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public void muteAudio(String userId, boolean z11, RKConfRequestCallBack callBack) {
        String str;
        C35645f0.m144276p(userId, "userId");
        C35645f0.m144276p(callBack, "callBack");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "muteAudio--enter, userId=" + userId + ", mute=" + z11);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteAudio--failed,NO ongoing meeting here .");
            callBack.onFailed(RKConfErrorCode.MEETING_UNSTARTED);
            return;
        }
        if (TextUtils.isEmpty(userId)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteAudio--failed,dest is empty.");
            callBack.onFailed(RKConfErrorCode.PARAMS_ERROR);
            return;
        }
        if (TextUtils.equals(userId, this.f148736c.getUserId$RKCloudConferenceEngine_release())) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteAudio--failed, forbid operation yourself.");
            callBack.onFailed(RKConfErrorCode.FORBID_OPERATION_YOURSELF);
            return;
        }
        if (!AbstractC39372b.m160141a(this.f148740g)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteAudio--failed,NO network.");
            callBack.onFailed(RKConfErrorCode.NO_NETWORK);
            return;
        }
        ConfUserEntity userById = this.f148742i.getUserById(userId);
        if (userById == null) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteAudio--failed," + userId + " not in the  conference.");
            callBack.onFailed(RKConfErrorCode.UN_MEETING_USER);
            return;
        }
        if (!userById.getPublishAudio$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteAudio--failed," + userId + " unpublish audio");
            callBack.onFailed(RKConfErrorCode.AUDIO_UNPUBLISH_FORBID_OPERATION);
            return;
        }
        if (z11) {
            str = "1";
        } else {
            str = "0";
        }
        C40609i.m165236f(this.f148736c.getHost$RKCloudConferenceEngine_release(), new Mute(this.f148741h.getMeetingId$RKCloudConferenceEngine_release(), this.f148741h.getSs$RKCloudConferenceEngine_release(), userById.getUserId(), str), new g(callBack, userById, z11, this.f148739f));
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public void muteVideo(String userId, boolean z11, RKConfRequestCallBack callBack) {
        String str;
        C35645f0.m144276p(userId, "userId");
        C35645f0.m144276p(callBack, "callBack");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "muteVideo--enter, userId=" + userId + ", mute=" + z11);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteVideo--failed,NO ongoing meeting here .");
            callBack.onFailed(RKConfErrorCode.MEETING_UNSTARTED);
            return;
        }
        if (TextUtils.isEmpty(userId)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteVideo--failed,dest is empty.");
            callBack.onFailed(RKConfErrorCode.PARAMS_ERROR);
            return;
        }
        if (TextUtils.equals(userId, this.f148736c.getUserId$RKCloudConferenceEngine_release())) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteVideo--failed, forbid operation yourself.");
            callBack.onFailed(RKConfErrorCode.FORBID_OPERATION_YOURSELF);
            return;
        }
        if (!AbstractC39372b.m160141a(this.f148740g)) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteVideo--failed,NO network.");
            callBack.onFailed(RKConfErrorCode.NO_NETWORK);
            return;
        }
        ConfUserEntity userById = this.f148742i.getUserById(userId);
        if (userById == null) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteVideo--failed," + userId + " not in the conference.");
            callBack.onFailed(RKConfErrorCode.UN_MEETING_USER);
            return;
        }
        if (!userById.getPublishVideo$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "muteVideo--failed," + userId + "  unpublish video");
            callBack.onFailed(RKConfErrorCode.CAMERA_UNPUBLISH_FORBID_OPERATION);
            return;
        }
        if (z11) {
            str = "1";
        } else {
            str = "0";
        }
        C40609i.m165240j(this.f148736c.getHost$RKCloudConferenceEngine_release(), new Mute(this.f148741h.getMeetingId$RKCloudConferenceEngine_release(), this.f148741h.getSs$RKCloudConferenceEngine_release(), userId, str), new i(callBack, userById, z11, this.f148739f));
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public void removeEngine(String str) {
        RKCloudConferenceEngine.C29934b.m121118a(this, str);
    }

    /* renamed from: s */
    public final void m165978s(ConfUserEntity confUserEntity, ConfUserEntity confUserEntity2) {
        if (confUserEntity.getPublishAudio$RKCloudConferenceEngine_release() != confUserEntity2.getPublishAudio$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeRemoteAudio: " + confUserEntity.getUserId() + "  publishAudio change to " + confUserEntity.getPublishAudio$RKCloudConferenceEngine_release());
            if (confUserEntity.getPublishAudio$RKCloudConferenceEngine_release()) {
                m165963S(confUserEntity.getUserId(), RKConfConstants.UserState.PUBLISH_AUDIO, true);
                return;
            } else {
                m165963S(confUserEntity.getUserId(), RKConfConstants.UserState.UNPUBLISH_AUDIO, true);
                return;
            }
        }
        if (confUserEntity.getPublishAudio$RKCloudConferenceEngine_release()) {
            if (this.f148752s.getOpenAudioUsers$RKCloudConferenceEngine_release().contains(confUserEntity.getUserId())) {
                this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeRemoteAudio: " + confUserEntity.getUserId() + "  enableSubscribeAudio(true)");
                C3084w c3084w = this.f148744k;
                if (c3084w != null) {
                    c3084w.m4880D(true, confUserEntity.getUserId());
                    return;
                }
                return;
            }
            this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeRemoteAudio: " + confUserEntity.getUserId() + "  updateUserState(PUBLISH_AUDIO)");
            m165963S(confUserEntity.getUserId(), RKConfConstants.UserState.PUBLISH_AUDIO, true);
            return;
        }
        if (this.f148752s.getOpenAudioUsers$RKCloudConferenceEngine_release().contains(confUserEntity.getUserId())) {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "resumeRemoteAudio: " + confUserEntity.getUserId() + "  updateUserState(UNPUBLISH_AUDIO)");
            m165963S(confUserEntity.getUserId(), RKConfConstants.UserState.UNPUBLISH_AUDIO, true);
        }
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public int setRemoteDefaultVideoStreamType(RKCloudConfVideoStreamType streamType) {
        C35645f0.m144276p(streamType, "streamType");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "setRemoteDefaultVideoStreamType--enter, enabled=" + streamType);
        if (!this.f148746m) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "setRemoteDefaultVideoStreamType--failed,SDK hasn't been initialized .");
            return -1;
        }
        if (this.f148747n) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "setRemoteDefaultVideoStreamType--failed, need execute before join room ");
            return -2;
        }
        C3084w c3084w = this.f148744k;
        C35645f0.m144273m(c3084w);
        return c3084w.m4926i(streamType);
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public int setRemoteVideoStreamType(String userId, RKCloudConfVideoStreamType type) {
        C35645f0.m144276p(userId, "userId");
        C35645f0.m144276p(type, "type");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "setRemoteVideoStreamType--enter, uid = " + userId + " streamType = " + type);
        if (!this.f148746m) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "setRemoteVideoStreamType--failed: SDK hasn't been initialized .");
            return -1;
        }
        if (!this.f148747n) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "setRemoteVideoStreamType--failed, need execute after join room ");
            return -2;
        }
        C3084w c3084w = this.f148744k;
        if (c3084w == null) {
            return -1;
        }
        return c3084w.m4928j(userId, type);
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public boolean setSpeaker(AudioSpeakModel speakModel) {
        C35645f0.m144276p(speakModel, "speakModel");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "setSpeaker--enter, parameters: speakModel=" + speakModel);
        this.f148755v = speakModel;
        if (!this.f148747n) {
            this.f148737d.mo153259d("RKCloudConferenceEngine", "setSpeaker save model return, wait joinRoom to set");
            return true;
        }
        boolean zM165969b0 = m165969b0(speakModel);
        this.f148737d.mo153259d("RKCloudConferenceEngine", "setSpeaker--finish, speakModel=" + speakModel + " result=" + zM165969b0);
        return zM165969b0;
    }

    @Override // com.rkcloud.conferenceengine.RKCloudConferenceEngine
    public int takeSnapshot(String userId, RKConfVideoSourceType type, String filePath) {
        C35645f0.m144276p(userId, "userId");
        C35645f0.m144276p(type, "type");
        C35645f0.m144276p(filePath, "filePath");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "takeSnapshot--: userId=" + userId + ",type=" + type + ",filePath=" + filePath);
        if (RKConfConstants.RoomState.STARTED != this.f148742i.getMeetingStatus$RKCloudConferenceEngine_release()) {
            this.f148737d.mo153258c("RKCloudConferenceEngine", "takeSnapshot--: MEETING_UNSTARTED");
            return RKConfErrorCode.MEETING_UNSTARTED.getCode();
        }
        l lVar = new l(userId, type, filePath);
        int i11 = b.f148760a[type.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                C3084w c3084w = this.f148744k;
                C35645f0.m144273m(c3084w);
                return c3084w.m4930k(userId, filePath, lVar);
            }
            throw new NoWhenBranchMatchedException();
        }
        C3084w c3084w2 = this.f148744k;
        C35645f0.m144273m(c3084w2);
        return c3084w2.m4884F(userId, filePath, lVar);
    }

    @Override // e10.InterfaceC32693i
    /* renamed from: b */
    public void mo132943b() {
        this.f148737d.mo153258c("RKCloudConferenceEngine", "onScreenCaptureInterrupt:");
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.k
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165923T0(this.f148703a);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [T, com.rkcloud.conferenceengine.entity.RKConfVideoSourceType] */
    /* JADX WARN: Type inference failed for: r11v5, types: [T, com.rkcloud.conferenceengine.entity.RKConfVideoSourceType] */
    @Override // c10.InterfaceC3085x
    /* renamed from: b */
    public void mo4963b(final String uid, String type, int i11, int i12, final int i13) {
        C35645f0.m144276p(uid, "uid");
        C35645f0.m144276p(type, "type");
        final int i14 = (i13 == 0 || i13 == 180) ? i11 : i12;
        final int i15 = (i13 == 0 || i13 == 180) ? i12 : i11;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = RKConfVideoSourceType.VIDEO_SOURCE_SCREEN_SHARE;
        if (C35645f0.m144267g("video", type)) {
            objectRef.element = RKConfVideoSourceType.VIDEO_SOURCE_CAMERA;
        }
        this.f148737d.mo153259d("RKCloudConferenceEngine", "onVideoSizeChanged: uid = " + uid + " , type = " + type + " , rotatedWidth = " + i14 + " , rotatedHeight = " + i15 + " , rotation = " + i13);
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.g
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165916N(this.f148686a, uid, objectRef, i14, i15, i13);
            }
        });
    }

    @Override // e10.InterfaceC32688d
    /* renamed from: a */
    public void mo132905a() {
        this.f148737d.mo153258c("RKCloudConferenceEngine", "onAudioDeviceSwitchError");
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.d0
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165915M0(this.f148679a);
            }
        });
    }

    @Override // e10.InterfaceC32687c
    /* renamed from: a */
    public void mo132904a(boolean z11, final String message) {
        C35645f0.m144276p(message, "message");
        this.f148737d.mo153259d("RKCloudConferenceEngine", "onCameraSwitched: success=" + z11 + ",message=" + message);
        if (z11) {
            return;
        }
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.d
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165934g0(this.f148677a, message);
            }
        });
    }

    @Override // z00.InterfaceC41824c
    /* renamed from: a */
    public void mo165968a(final String msg) {
        C35645f0.m144276p(msg, "msg");
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.q
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165938l0(this.f148791a, msg);
            }
        });
    }

    @Override // z00.InterfaceC41824c
    /* renamed from: a */
    public void mo165967a(final DataChannelState state, final String info) {
        C35645f0.m144276p(state, "state");
        C35645f0.m144276p(info, "info");
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.h0
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165904F(this.f148695a, state, info);
            }
        });
    }

    @Override // e10.InterfaceC32693i
    /* renamed from: a */
    public void mo132942a(final boolean z11) {
        this.f148737d.mo153258c("RKCloudConferenceEngine", "onScreenCapturedContentVisibilityChanged:" + z11);
        AbstractC37289a.m153253b(this.f148739f, new Runnable() { // from class: w00.m0
            @Override // java.lang.Runnable
            public final void run() {
                C40879p0.m165939m0(this.f148712a, z11);
            }
        });
    }
}
