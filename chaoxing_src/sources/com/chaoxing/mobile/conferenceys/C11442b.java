package com.chaoxing.mobile.conferenceys;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.conferencesw.CmdMeetRtcBroadcastScreenActivity;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18489a0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import p584ft.C33147g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferenceys.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11442b {

    /* renamed from: a */
    public static final String f39003a = "MeetingUtils";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferenceys.b$a */
    public class a implements ViewOnClickListenerC18489a0.c {

        /* renamed from: a */
        public final /* synthetic */ Activity f39004a;

        /* renamed from: b */
        public final /* synthetic */ String f39005b;

        public a(final Activity val$context, final String val$meetingRoomId) {
            this.f39004a = val$context;
            this.f39005b = val$meetingRoomId;
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18489a0.c
        /* renamed from: a */
        public void mo43904a() {
            C6335d.m22919d().m23008u().mo22905d("MeetingUtils", "onEnterNewClass");
            Intent intent = new Intent(this.f39004a, (Class<?>) LesssonOnlineActivitySw.class);
            intent.putExtra("channel", this.f39005b);
            if (!Activity.class.isInstance(this.f39004a)) {
                intent.addFlags(268435456);
            }
            this.f39004a.startActivity(intent);
        }
    }

    /* renamed from: d */
    public static void m43897d(Activity mActivity, String rtc_appid, String meetingRoomId, String rtc_video_token, String rtc_screen_token, String rtm_video_token, String courseid, String uuid, int audioStatus, int videoStatus, int setAudioAndVideo, int screenStatus, String classId, int hosterLimit, String statPointerURL, String statTalkPointerURL, String sharePointerURL, int compareMemLimit, int compareChosenMemLimit, String jobUrl, String ext, String from) {
        Intent intent = new Intent(mActivity, (Class<?>) LesssonOnlineActivitySw.class);
        intent.putExtra(CmdMeetRtcBroadcastScreenActivity.f37005y, rtc_appid);
        intent.putExtra("channel", meetingRoomId);
        intent.putExtra(CmdMeetRtcBroadcastScreenActivity.f37006z, rtc_video_token);
        intent.putExtra(CmdMeetRtcBroadcastScreenActivity.f36991A, rtc_screen_token);
        intent.putExtra(CmdMeetRtcBroadcastScreenActivity.f36992B, rtm_video_token);
        intent.putExtra("courseid", courseid);
        intent.putExtra("uuid", uuid);
        intent.putExtra("audioStatus", audioStatus);
        intent.putExtra("videoStatus", videoStatus);
        intent.putExtra("setAudioAndVideo", setAudioAndVideo);
        intent.putExtra(C8560b.f28101f0, screenStatus);
        intent.putExtra("classId", classId);
        intent.putExtra("hosterLimit", hosterLimit);
        intent.putExtra("statPointerURL", statPointerURL);
        intent.putExtra("statTalkPointerURL", statTalkPointerURL);
        intent.putExtra("sharePointerURL", sharePointerURL);
        intent.putExtra("compareMemLimit", compareMemLimit);
        intent.putExtra("compareChosenMemLimit", compareChosenMemLimit);
        intent.putExtra("jobUrl", jobUrl);
        intent.putExtra(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, ext);
        if (!C26117w.m106865q(from)) {
            intent.putExtra("from", from);
        }
        intent.addFlags(131072);
        mActivity.startActivity(intent);
    }

    /* renamed from: b */
    public static void m43895b(Activity mActivity, Bundle bundle) {
        Intent intent = new Intent(mActivity, (Class<?>) LesssonOnlineActivitySw.class);
        intent.putExtras(bundle);
        intent.addFlags(131072);
        mActivity.startActivity(intent);
    }

    /* renamed from: c */
    public static void m43896c(Activity mActivity, String meetingRoomId, String uuid, String classId, String ext) {
        Intent intent = new Intent(mActivity, (Class<?>) LesssonOnlineActivitySw.class);
        intent.putExtra("channel", meetingRoomId);
        intent.putExtra("uuid", uuid);
        intent.putExtra("classId", classId);
        intent.putExtra(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, ext);
        intent.addFlags(131072);
        mActivity.startActivity(intent);
    }

    /* renamed from: f */
    public static void m43899f(Activity mActivity, Bundle bundle) {
        Intent intent = new Intent(mActivity, (Class<?>) LesssonOnlineActivitySw.class);
        intent.putExtras(bundle);
        intent.addFlags(335544320);
        mActivity.startActivity(intent);
    }

    /* renamed from: g */
    public static void m43900g(Activity mActivity) {
        Intent intent = new Intent(mActivity, (Class<?>) LesssonOnlineActivitySw.class);
        intent.putExtra("fromPop", true);
        intent.addFlags(131072);
        mActivity.startActivity(intent);
    }

    /* renamed from: h */
    public static void m43901h(Application application) {
        Intent intent = new Intent(application, (Class<?>) LesssonOnlineActivitySw.class);
        intent.putExtra("fromPop", true);
        intent.addFlags(131072);
        intent.addFlags(268435456);
        application.startActivity(intent);
    }

    /* renamed from: i */
    public static void m43902i(Activity context, String meetingRoomId) throws Resources.NotFoundException {
        if (C33147g.m134601b(1000L) || C26117w.m106865q(meetingRoomId)) {
            return;
        }
        if (C26117w.m106867s(LessonOnlineManager.m41732W3(context).m42149n3())) {
            Intent intent = new Intent(context, (Class<?>) LesssonOnlineActivitySw.class);
            intent.putExtra("channel", meetingRoomId);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            return;
        }
        if (C26117w.m106852d(meetingRoomId, LessonOnlineManager.m41732W3(context).m42149n3())) {
            m43900g(context);
        } else if (LessonOnlineManager.m41729V3().m42161o6()) {
            LessonOnlineManager.m41729V3().m42138l9();
        } else {
            m43903j(context, new a(context, meetingRoomId));
        }
    }

    /* renamed from: j */
    public static void m43903j(Activity activity, ViewOnClickListenerC18489a0.c onJoinBlockListener) {
        if (activity == null || activity.isDestroyed()) {
            return;
        }
        try {
            ViewOnClickListenerC18489a0 viewOnClickListenerC18489a0 = new ViewOnClickListenerC18489a0(activity);
            viewOnClickListenerC18489a0.m72518g(onJoinBlockListener);
            viewOnClickListenerC18489a0.showAtLocation(activity.getWindow().getDecorView(), 80, 0, 0);
            C6778g.m24682d().m24684b(viewOnClickListenerC18489a0);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z("MeetingUtils", e11);
            C6518a.m23606k(activity, activity.getString(C8207R.string.course_online_conflict)).m23623s();
        }
    }

    /* renamed from: a */
    public static boolean m43894a(Context context, String reason) {
        boolean zM32820i0 = VoiceCallManager.m32820i0();
        if (zM32820i0) {
            C6335d.m22919d().m23008u().mo22935D("fxa joinMeeting in voice,return reason:" + reason);
            if (Build.VERSION.SDK_INT < 30) {
                C6518a.m23606k(context, context.getString(C8207R.string.course_online_voice_calling_reject_meeting)).m23618n(17, 0, 0).m23623s();
                return zM32820i0;
            }
            Toast toastMakeText = Toast.makeText(context, context.getString(C8207R.string.course_online_voice_calling_reject_meeting), 1);
            toastMakeText.setGravity(17, 0, 0);
            toastMakeText.show();
        }
        return zM32820i0;
    }

    /* renamed from: e */
    public static void m43898e(Context context, String meetingRoomId, String chatRoomId) {
        if (!C26117w.m106865q(meetingRoomId)) {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            Intent intent = new Intent(context, (Class<?>) LesssonOnlineActivityYS.class);
            intent.putExtra("chatRoomId", chatRoomId);
            intent.putExtra("meetingRoomId", meetingRoomId);
            intent.putExtra("mInviteCode", "");
            intent.putExtra("meetingUid", puid);
            intent.putExtra("meetingPwd", puid);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        }
    }
}
