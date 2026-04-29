package com.chaoxing.mobile.conferencesw;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10807b;
import com.chaoxing.mobile.clouddisk.upload.CloudUploadConfig;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.bean.C11277c;
import com.chaoxing.mobile.conferencesw.bean.TokenInfo;
import com.chaoxing.mobile.util.C22803x0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26099e;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rkcloud.conferenceengine.RKCloudConferenceEngine;
import com.rkcloud.conferenceengine.constants.RKConfErrorCode;
import com.rkcloud.conferenceengine.entity.ConfUserEntity;
import com.rkcloud.conferenceengine.entity.RKConfVideoSourceType;
import com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack;
import com.rkcloud.data.AudioSpeakModel;
import io.agora.rtm.ResultCallback;
import io.agora.rtm.RtmChannelMember;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;
import p1136yw.C41784a;
import p878q9.C39258a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import wf.C41201c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.n1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11335n1 {

    /* renamed from: m */
    public static final String f38456m = "n1";

    /* renamed from: n */
    public static final int f38457n = 10086;

    /* renamed from: a */
    public Context f38458a;

    /* renamed from: b */
    public Handler f38459b;

    /* renamed from: c */
    public C11277c f38460c;

    /* renamed from: d */
    public String f38461d;

    /* renamed from: e */
    public int f38462e;

    /* renamed from: f */
    public String f38463f;

    /* renamed from: g */
    public String f38464g;

    /* renamed from: i */
    public int f38466i;

    /* renamed from: j */
    public int f38467j;

    /* renamed from: k */
    public int f38468k;

    /* renamed from: h */
    public int f38465h = 0;

    /* renamed from: l */
    public AudioSpeakModel f38469l = AudioSpeakModel.SPEAKER;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.n1$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C11335n1 c11335n1 = C11335n1.this;
            c11335n1.m43524w(c11335n1.f38461d, C11335n1.this.f38464g);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.n1$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C11335n1 c11335n1 = C11335n1.this;
            c11335n1.m43525x(c11335n1.f38461d, C11335n1.this.f38464g);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.n1$c */
    public class c implements RKConfRequestCallBack {
        public c() {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode rkConfErrorCode) {
            C6335d.m22919d().mo22909i(C11335n1.f38456m, String.format("sendWaitingRoomMessage2Peer--onSuccess", new Object[0]));
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object o11) {
            C6335d.m22919d().mo22909i(C11335n1.f38456m, String.format("sendWaitingRoomMessage2Peer--onSuccess", new Object[0]));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.n1$d */
    public class d implements InterfaceC40499d<String> {
        public d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String s11) {
            if (!TextUtils.isEmpty(s11)) {
                C11335n1.this.m43507g0(s11);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.n1$e */
    public class e implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ File f38472a;

        public e(final File val$file) {
            this.f38472a = val$file;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int upload, int total) {
            if (C11335n1.this.f38460c != null) {
                C11335n1.this.f38460c.mo42302e(upload, total);
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            if (result.getStatus() == 1) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                if (C11335n1.this.f38460c != null) {
                    C11335n1.this.f38460c.mo42301d(cloudDiskFile1);
                }
            } else {
                C6518a.m23606k(C11335n1.this.f38458a, result.getMessage()).m23623s();
                if (C11335n1.this.f38460c != null) {
                    C11335n1.this.f38460c.mo42301d(null);
                }
            }
            C26099e.m106604b(this.f38472a);
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.n1$f */
    public class f extends RtmChannelMember {

        /* renamed from: a */
        public final /* synthetic */ ConfUserEntity f38474a;

        public f(final ConfUserEntity val$user) {
            this.f38474a = val$user;
        }

        @Override // io.agora.rtm.RtmChannelMember
        public String getChannelId() {
            return "";
        }

        @Override // io.agora.rtm.RtmChannelMember
        public String getUserId() {
            return this.f38474a.getUserId();
        }
    }

    /* renamed from: H */
    public RKConfErrorCode m43481H(boolean isShare, Intent intent) {
        return m43482I(isShare, intent, true);
    }

    /* renamed from: a */
    public static /* synthetic */ String m43468a() throws InterruptedException {
        String str;
        Exception e11;
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        File[] fileArrListFiles3;
        try {
            Thread.sleep(1000L);
            String nowDataFormat = DateUtils.getNowDataFormat("yyyyMMddHHmmssSSS");
            File directory = C39258a.m159707i(C6759c.m24570a(), "rkSdkLog", new String[0]).getDirectory();
            str = C39258a.m159706h(C6759c.m24570a()).getDirectory().getPath() + File.separator + "ketang_android_" + AccountManager.m97946E().m97969F().getPuid() + "_5_logs_" + nowDataFormat + ".zip";
            if (directory != null) {
                try {
                    if (directory.exists() && (fileArrListFiles = directory.listFiles()) != null && fileArrListFiles.length > 0) {
                        for (File file : fileArrListFiles) {
                            String strM91566l = C22803x0.m91566l(file.getPath(), str, "");
                            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
                            String str2 = f38456m;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(!TextUtils.isEmpty(strM91566l));
                            sb2.append("; zip rongke log = ");
                            sb2.append(file.getName());
                            abstractC6346oM23008u.mo22909i(str2, sb2.toString());
                        }
                    }
                } catch (Exception e12) {
                    e11 = e12;
                    C6335d.m22919d().m23008u().mo22908e(f38456m, "zipDump..e = ", e11);
                    return str;
                }
            }
            File directory2 = C39258a.m159707i(C6759c.m24570a(), CrashHianalyticsData.EVENT_ID_CRASH, new String[0]).getDirectory();
            if (directory2 != null && directory2.exists() && (fileArrListFiles3 = directory2.listFiles()) != null && fileArrListFiles3.length > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - 432000000;
                for (File file2 : fileArrListFiles3) {
                    if (jCurrentTimeMillis <= file2.lastModified()) {
                        String strM91566l2 = C22803x0.m91566l(file2.getPath(), str, "");
                        AbstractC6346o abstractC6346oM23008u2 = C6335d.m22919d().m23008u();
                        String str3 = f38456m;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(!TextUtils.isEmpty(strM91566l2));
                        sb3.append("; zip crash log = ");
                        sb3.append(file2.getName());
                        abstractC6346oM23008u2.mo22909i(str3, sb3.toString());
                    }
                }
            }
            File file3 = new File(C39258a.m159704f(C6759c.m24570a()).getDirectory(), "log");
            if (file3.exists() && (fileArrListFiles2 = file3.listFiles()) != null && fileArrListFiles2.length > 0) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone(C41784a.f151568a));
                for (File file4 : fileArrListFiles2) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    long j11 = jCurrentTimeMillis2 - 86400000;
                    String str4 = simpleDateFormat.format(Long.valueOf(jCurrentTimeMillis2));
                    String str5 = simpleDateFormat.format(Long.valueOf(j11));
                    if (!TextUtils.isEmpty(str4) && file4.getName().startsWith(str4)) {
                        String strM91566l3 = C22803x0.m91566l(file4.getPath(), str, "");
                        AbstractC6346o abstractC6346oM23008u3 = C6335d.m22919d().m23008u();
                        String str6 = f38456m;
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(!TextUtils.isEmpty(strM91566l3));
                        sb4.append("; zip  fileLogcat = ");
                        sb4.append(file3.getName());
                        abstractC6346oM23008u3.mo22909i(str6, sb4.toString());
                    } else if (!TextUtils.isEmpty(str4) && file4.getName().startsWith(str5)) {
                        String strM91566l4 = C22803x0.m91566l(file4.getPath(), str, "");
                        AbstractC6346o abstractC6346oM23008u4 = C6335d.m22919d().m23008u();
                        String str7 = f38456m;
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(!TextUtils.isEmpty(strM91566l4));
                        sb5.append("; zip  fileLogcat = ");
                        sb5.append(file3.getName());
                        abstractC6346oM23008u4.mo22909i(str7, sb5.toString());
                    }
                }
            }
            return str;
        } catch (Exception e13) {
            str = "";
            e11 = e13;
        }
    }

    /* renamed from: A */
    public void m43474A(String userId, String content) {
        C11312j1.m43298M(this.f38458a).m43369h0(userId, content);
    }

    /* renamed from: B */
    public void m43475B(boolean muteVideo, boolean muteAudio) {
        C11312j1.m43298M(this.f38458a).m43370i0(muteAudio, muteVideo);
    }

    /* renamed from: C */
    public int m43476C(boolean muted) {
        return C11312j1.m43298M(this.f38458a).m43371j0(muted);
    }

    /* renamed from: D */
    public int m43477D(boolean mute) {
        return C11312j1.m43298M(this.f38458a).m43373l0(mute);
    }

    /* renamed from: E */
    public int m43478E(boolean mute, ViewGroup viewGroup) {
        return C11312j1.m43298M(this.f38458a).m43374m0(mute, viewGroup);
    }

    /* renamed from: F */
    public void m43479F(int uid, boolean mute) {
        C11312j1.m43298M(this.f38458a).m43375n0(uid, mute);
    }

    /* renamed from: G */
    public void m43480G(String userId, boolean isClose) {
        C11312j1.m43298M(this.f38458a).m43377p0(userId, isClose);
    }

    /* renamed from: I */
    public RKConfErrorCode m43482I(boolean isShare, Intent intent, boolean publishAudio) {
        LessonOnlineManager.f37127K1 = isShare;
        return C11312j1.m43298M(this.f38458a).m43379r0(isShare, intent, publishAudio);
    }

    /* renamed from: J */
    public int m43483J(boolean publish) {
        RKConfErrorCode rKConfErrorCodeM43352Q0 = C11312j1.m43298M(this.f38458a).m43352Q0(publish);
        return (rKConfErrorCodeM43352Q0 == null || !rKConfErrorCodeM43352Q0.isSame(RKConfErrorCode.SUCCESS)) ? -1 : 0;
    }

    /* renamed from: K */
    public void m43484K(ResultCallback<List<RtmChannelMember>> callback) {
        List<ConfUserEntity> listM43349P = C11312j1.m43298M(this.f38458a).m43349P();
        ArrayList arrayList = new ArrayList();
        Iterator<ConfUserEntity> it = listM43349P.iterator();
        while (it.hasNext()) {
            arrayList.add(new f(it.next()));
        }
        callback.onSuccess(arrayList);
    }

    /* renamed from: N */
    public void m43487N(int status, String callID, RKConfRequestCallBack callBack) {
        C11312j1.m43298M(this.f38458a).m43381t0(status, callID, callBack);
    }

    /* renamed from: O */
    public void m43488O(int uid) {
        m43491R(uid + "", m43516o());
    }

    /* renamed from: P */
    public void m43489P(String content) {
        C11312j1.m43298M(this.f38458a).m43384v0(content);
    }

    /* renamed from: Q */
    public void m43490Q(String content, RKConfRequestCallBack callBack) {
        C11312j1.m43298M(this.f38458a).m43386w0(content, callBack);
    }

    /* renamed from: R */
    public void m43491R(String userId, String content) {
        C11312j1.m43298M(this.f38458a).m43388x0(userId, content);
    }

    /* renamed from: S */
    public void m43492S(String userId, String content, RKConfRequestCallBack requestCallBack) {
        C11312j1.m43298M(this.f38458a).m43390y0(userId, content, requestCallBack);
    }

    /* renamed from: T */
    public void m43493T(String content, RKConfRequestCallBack callBack) {
        C11312j1.m43298M(this.f38458a).m43392z0(content, callBack);
    }

    /* renamed from: U */
    public void m43494U(int recordStatus, String recordUid, String recodingId, String sid, String resourceId) {
        C11312j1.m43298M(this.f38458a).m43323B0(recordStatus, recordUid, recodingId, sid, resourceId);
    }

    /* renamed from: V */
    public void m43495V(int recordStatus, int uid) {
        C11312j1.m43298M(this.f38458a).m43325C0(recordStatus, uid);
    }

    /* renamed from: W */
    public void m43496W(int uid) {
        C11312j1.m43298M(this.f38458a).m43327D0(uid);
    }

    /* renamed from: X */
    public void m43497X(String activityId, RKConfRequestCallBack callBack) {
        C11312j1.m43298M(this.f38458a).m43329E0(activityId, callBack);
    }

    /* renamed from: Y */
    public void m43498Y(String content) {
        C11312j1.m43298M(this.f38458a).m43331F0("", content, new c());
    }

    /* renamed from: Z */
    public void m43499Z(String content, RKConfRequestCallBack callBack) {
        C11312j1.m43298M(this.f38458a).m43331F0("", content, callBack);
    }

    /* renamed from: a0 */
    public void m43500a0(C11277c onlineCourseListener) {
        this.f38460c = onlineCourseListener;
    }

    /* renamed from: b0 */
    public void m43501b0(Activity activity) {
        C11312j1.m43298M(this.f38458a).m43335H0(activity);
    }

    /* renamed from: c0 */
    public void m43502c0(Activity activity) {
        C11312j1.m43298M(this.f38458a).m43337I0(activity);
    }

    /* renamed from: d0 */
    public void m43503d0(Context context) {
        if (LessonOnlineManager.f37127K1) {
            C6335d.m22919d().m23008u().mo22909i(f38456m, "stopScreenCapture...");
            C11312j1.m43298M(context).m43339J0(context);
            LessonOnlineManager.f37127K1 = false;
        }
    }

    /* renamed from: e0 */
    public void m43504e0() {
        C11312j1.m43298M(this.f38458a).m43343L0();
    }

    /* renamed from: f0 */
    public void m43505f0(String channel, int uid, String filePath) {
        C11312j1.m43298M(this.f38458a).m43348O0(C11350s1.m43549F(uid), uid > C11350s1.f38502r ? RKConfVideoSourceType.VIDEO_SOURCE_SCREEN_SHARE : RKConfVideoSourceType.VIDEO_SOURCE_CAMERA, filePath);
    }

    /* renamed from: g */
    public void m43506g(int state) {
        C11312j1.m43298M(this.f38458a).m43385w(state);
    }

    /* renamed from: i */
    public void m43510i(boolean needReportVoice, int cycleTime) {
        C11312j1.m43298M(this.f38458a).m43324C(needReportVoice, cycleTime);
    }

    /* renamed from: j */
    public void m43511j(String user, boolean isEnable) {
        C11312j1.m43298M(this.f38458a).m43326D(user, isEnable);
    }

    /* renamed from: k */
    public void m43512k(String user, boolean isEnable, ViewGroup showVideoView) {
        C11312j1.m43298M(this.f38458a).m43330F(user, isEnable, showVideoView);
    }

    /* renamed from: l */
    public void m43513l(UserStatusData userStatusData, boolean isEnable, ViewGroup showVideoView) {
        C11312j1.m43298M(this.f38458a).m43332G(userStatusData, isEnable, showVideoView);
    }

    /* renamed from: o */
    public String m43516o() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("role", 3);
            jSONObject.put(C41201c.f149576F, jSONObject2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: p */
    public AudioSpeakModel m43517p() {
        return C11312j1.m43298M(this.f38458a).m43342L();
    }

    /* renamed from: q */
    public void m43518q() {
        C11312j1.m43298M(this.f38458a).m43347O();
    }

    /* renamed from: r */
    public LessonOnlineManager.AudioRoute m43519r() {
        return C11312j1.m43298M(this.f38458a).m43351Q(m43517p());
    }

    /* renamed from: u */
    public void m43522u(String uid, String name) {
        C11312j1.m43298M(this.f38458a).m43333G0(this.f38460c);
        C11312j1.m43298M(this.f38458a).m43353R(this.f38462e, this.f38466i, this.f38467j, this.f38468k, this.f38465h, this.f38459b);
        C11312j1.m43298M(this.f38458a).m43358W(this.f38461d, this.f38463f, uid, name, this.f38460c);
        if (C11330m.f38446r == 1 && C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
            this.f38459b.postDelayed(new a(), 500L);
        }
        if (C11330m.f38452x == 0 && C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
            this.f38459b.postDelayed(new b(), 500L);
        }
    }

    /* renamed from: v */
    public void m43523v() {
        C11312j1.m43298M(this.f38458a).m43333G0(this.f38460c);
        C11312j1.m43298M(this.f38458a).m43353R(this.f38462e, this.f38466i, this.f38467j, this.f38468k, this.f38465h, this.f38459b);
        C11312j1.m43298M(this.f38458a).m43358W(this.f38461d, this.f38463f, AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getName(), this.f38460c);
    }

    /* renamed from: w */
    public void m43524w(String channel, String rongke_wait_token) {
        C11312j1.m43298M(this.f38458a).m43353R(this.f38462e, this.f38466i, this.f38467j, this.f38468k, this.f38465h, this.f38459b);
        C11312j1.m43298M(this.f38458a).m43363b0(channel + "waitRoom", rongke_wait_token, this.f38460c);
    }

    /* renamed from: x */
    public void m43525x(String channel, String rongke_wait_token) {
        C11312j1.m43298M(this.f38458a).m43353R(this.f38462e, this.f38466i, this.f38467j, this.f38468k, this.f38465h, this.f38459b);
        C11312j1.m43298M(this.f38458a).m43363b0(channel + "middlePage", rongke_wait_token, this.f38460c);
    }

    public C11335n1(Context context) {
        this.f38458a = context.getApplicationContext();
    }

    /* renamed from: L */
    public void m43485L() {
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        String str = f38456m;
        abstractC6346oM23008u.mo22909i(str, "reEnterClass enterGroupChannel.....");
        m43503d0(this.f38458a);
        m43486M();
        C11312j1.m43298M(this.f38458a).m43365d0(false);
        C11312j1.m43298M(this.f38458a).m43366e0();
        C6335d.m22919d().m23008u().mo22909i(str, "leave all... reJoin");
        C11312j1.m43298M(this.f38458a).m43333G0(this.f38460c);
        C11277c c11277c = this.f38460c;
        if (c11277c != null) {
            c11277c.mo42319x(null);
        }
        LessonOnlineManager.m41729V3().f37250h = null;
        C11312j1.m43298M(this.f38458a).f38299t = true;
        C11312j1.m43298M(this.f38458a).m43358W(this.f38461d, this.f38463f, AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getName(), this.f38460c);
    }

    /* renamed from: M */
    public final void m43486M() {
        UserStatusData userStatusDataM43568B;
        if (C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid()) && (userStatusDataM43568B = C11350s1.m43545A().m43568B()) != null) {
            LessonOnlineManager.m41729V3().f37210Q0 = !userStatusDataM43568B.containStatus(2);
            LessonOnlineManager.m41729V3().f37208P0 = !userStatusDataM43568B.containStatus(1);
        }
    }

    /* renamed from: g0 */
    public final void m43507g0(String path) {
        C6335d.m22919d().m23008u().mo22909i(f38456m, "uploadLog  = " + path);
        File file = new File(path);
        CloudUploadConfig cloudUploadConfig = new CloudUploadConfig();
        cloudUploadConfig.putRequestParams("srcAsHd", "1");
        C10807b.m41066p().m41068B(Uri.fromFile(file), cloudUploadConfig, new e(file));
    }

    /* renamed from: h */
    public boolean m43508h(AudioSpeakModel speakModel) {
        C6335d.m22919d().m23008u().mo22909i(f38456m, "speakModel..." + speakModel);
        return C11312j1.m43298M(this.f38458a).m43389y(speakModel);
    }

    /* renamed from: h0 */
    public void m43509h0() {
        C6335d.m22919d().m23008u().mo22909i(f38456m, "zipDump...");
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.conferencesw.m1
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C11335n1.m43468a();
            }
        }).mo31205b(new d());
    }

    /* renamed from: m */
    public void m43514m(TokenInfo tokenInfo) {
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        String str = f38456m;
        abstractC6346oM23008u.mo22909i(str, "enterGroupChannel....." + tokenInfo.getChannelId() + " = channel = " + this.f38461d);
        m43486M();
        m43503d0(this.f38458a);
        RKCloudConferenceEngine rKCloudConferenceEngineM43338J = C11312j1.m43298M(this.f38458a).m43338J();
        RKCloudConferenceEngine rKCloudConferenceEngineM43340K = C11312j1.m43298M(this.f38458a).m43340K();
        C6335d.m22919d().m23008u().mo22909i(str, "enterGroupChannel engine->" + rKCloudConferenceEngineM43338J);
        C6335d.m22919d().m23008u().mo22909i(str, "enterGroupChannel engineEx->" + rKCloudConferenceEngineM43340K);
        C11312j1.m43298M(this.f38458a).m43365d0(false);
        LessonOnlineManager.m41729V3().f37250h = null;
        m43515n(tokenInfo);
    }

    /* renamed from: n */
    public final void m43515n(TokenInfo tokenInfo) {
        C6335d.m22919d().m23008u().mo22909i(f38456m, "enterGroupChannel leave all success");
        C11350s1.m43545A().m43604q();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String name = AccountManager.m97946E().m97969F().getName();
        C11312j1.m43298M(this.f38458a).m43333G0(this.f38460c);
        C11277c c11277c = this.f38460c;
        if (c11277c != null) {
            c11277c.mo42319x(tokenInfo);
        }
        C11312j1.m43298M(this.f38458a).m43360Y(this.f38461d, this.f38463f, puid, false, true, this.f38460c);
        C11312j1.m43298M(this.f38458a).m43359X(tokenInfo.getChannelId(), tokenInfo.getGrouptokens().getRongke_token(), puid, name, true, true, this.f38460c);
    }

    /* renamed from: s */
    public void m43520s(String channel, int clazzMemberRole, String rongke_token, int audioStatus, int videoStatus, int screenStatus, Handler handler, String rongke_wait_token, int bType) {
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        String str = f38456m;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[课堂初始化] init enter: channel=");
        sb2.append(channel);
        sb2.append(", clazzMemberRole=");
        sb2.append(clazzMemberRole);
        sb2.append(", audioStatus=");
        sb2.append(audioStatus);
        sb2.append(", videoStatus=");
        sb2.append(videoStatus);
        sb2.append(", screenStatus=");
        sb2.append(screenStatus);
        sb2.append(", rongke_tokenPresent=");
        boolean z11 = true;
        sb2.append(!TextUtils.isEmpty(rongke_token));
        sb2.append(", rongke_wait_tokenPresent=");
        sb2.append(!TextUtils.isEmpty(rongke_wait_token));
        sb2.append(", handlerNonNull=");
        if (handler == null) {
            z11 = false;
        }
        sb2.append(z11);
        sb2.append(", bType=");
        sb2.append(bType);
        abstractC6346oM23008u.mo22909i(str, sb2.toString());
        this.f38461d = channel;
        this.f38462e = clazzMemberRole;
        this.f38463f = rongke_token;
        this.f38466i = audioStatus;
        this.f38467j = videoStatus;
        this.f38468k = screenStatus;
        this.f38459b = handler;
        this.f38464g = rongke_wait_token;
        this.f38465h = bType;
    }

    /* renamed from: t */
    public void m43521t() {
        m43522u(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getName());
    }

    /* renamed from: y */
    public void m43526y() {
        C6335d.m22919d().m23008u().mo22909i(f38456m, "leave..." + this.f38461d);
        C11312j1.m43298M(this.f38458a).m43364c0();
        C11350s1.m43545A().m43606r();
    }

    /* renamed from: z */
    public void m43527z() {
        C6335d.m22919d().m23008u().mo22909i(f38456m, "leaveWaitRoom..." + this.f38461d);
        C11312j1.m43298M(this.f38458a).m43368g0();
    }
}
