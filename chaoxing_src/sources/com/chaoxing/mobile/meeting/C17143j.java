package com.chaoxing.mobile.meeting;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttMeeting;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.meeting.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17143j {

    /* renamed from: a */
    public static final String f61225a = "MeetingUtils";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.meeting.j$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f61226a;

        /* renamed from: b */
        public final /* synthetic */ String f61227b;

        public b(final Context val$context, final String val$value) {
            this.f61226a = val$context;
            this.f61227b = val$value;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C17143j.m66421g(this.f61226a, this.f61227b);
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.meeting.j$c */
    public class c implements InterfaceC17136c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC17139f f61228a;

        public c(final InterfaceC17139f val$listener) {
            this.f61228a = val$listener;
        }

        @Override // com.chaoxing.mobile.meeting.InterfaceC17136c
        public void onError(String errMsg) {
            InterfaceC17139f interfaceC17139f = this.f61228a;
            if (C26117w.m106865q(errMsg)) {
                errMsg = "连接失败";
            }
            interfaceC17139f.mo35374a(errMsg);
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00a2  */
        @Override // com.chaoxing.mobile.meeting.InterfaceC17136c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onSuccess(String httpBackJson) {
            String string;
            int i11;
            string = "创建失败";
            if (C26117w.m106865q(httpBackJson)) {
                InterfaceC17139f interfaceC17139f = this.f61228a;
                if (interfaceC17139f != null) {
                    interfaceC17139f.mo35374a("服务器返回错误");
                    return;
                }
                return;
            }
            int i12 = 0;
            try {
                JSONObject jSONObject = new JSONObject(httpBackJson);
                i11 = jSONObject.has("result") ? jSONObject.getInt("result") : 0;
                try {
                    string = jSONObject.has("errorMsg") ? jSONObject.getString("errorMsg") : "创建失败";
                    if (jSONObject.has("data")) {
                        String string2 = jSONObject.getString("data");
                        if (!TextUtils.isEmpty(string2)) {
                            JSONObject jSONObject2 = new JSONObject(string2);
                            if (jSONObject2.has("id")) {
                                i12 = jSONObject2.getInt("id");
                            } else {
                                this.f61228a.mo35374a("会议Id不存在");
                            }
                        }
                    } else {
                        this.f61228a.mo35374a("数据为空");
                    }
                } catch (JSONException unused) {
                    InterfaceC17139f interfaceC17139f2 = this.f61228a;
                    if (interfaceC17139f2 != null) {
                        interfaceC17139f2.mo35374a("解析异常");
                    }
                    if (i11 == 1) {
                    }
                }
            } catch (JSONException unused2) {
                i11 = 0;
            }
            if (i11 == 1) {
                InterfaceC17139f interfaceC17139f3 = this.f61228a;
                if (interfaceC17139f3 != null) {
                    interfaceC17139f3.mo35374a(string);
                    return;
                }
                return;
            }
            AttMeeting attMeeting = new AttMeeting(i12 + "", "");
            Attachment attachment = new Attachment();
            attachment.setAtt_meeting(attMeeting);
            attachment.setAttachmentType(36);
            InterfaceC17139f interfaceC17139f4 = this.f61228a;
            if (interfaceC17139f4 != null) {
                interfaceC17139f4.mo35375b(attachment);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.meeting.j$a */
    public class a implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* renamed from: a */
    public static void m66415a(Context context, String sourceId, int sourceType, final InterfaceC17139f listener) {
        C17140g.m66406a("https://authen.chaoxing.com/apis/meet/createMeet?sourceType=1&sourceId=" + sourceId, new c(listener));
    }

    /* renamed from: e */
    public static void m66419e(Context context, String id2, String mTransmitUrl) {
        AttWebPage attWebPage = new AttWebPage();
        attWebPage.setContent(AccountManager.m97946E().m97969F().getName() + "    " + new SimpleDateFormat("MM-dd HH:mm").format(new Date(System.currentTimeMillis())).toString());
        attWebPage.setTitle("视频会议");
        attWebPage.setLogo("https://home-yd.chaoxing.com/res/images/home/zqq/sphy.png");
        attWebPage.setUrl(mTransmitUrl);
        attWebPage.setShowContent(1);
        ArrayList<Attachment> arrayList = new ArrayList<>();
        arrayList.add(C13449m.m51848i(attWebPage));
        new C18599q(context).m73238t(11, "meeting_" + id2, arrayList, false, true, true, false, true, null);
    }

    /* renamed from: f */
    public static void m66420f(Context context, String mTransmitUrl) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(25);
        AttWebPage attWebPage = new AttWebPage();
        attWebPage.setContent(AccountManager.m97946E().m97969F().getName() + "    " + new SimpleDateFormat("MM-dd HH:mm").format(new Date(System.currentTimeMillis())).toString());
        attWebPage.setTitle("视频会议");
        attWebPage.setLogo("https://home-yd.chaoxing.com/res/images/home/zqq/sphy.png");
        attWebPage.setUrl(mTransmitUrl);
        attWebPage.setShowContent(1);
        sourceData.setAttWebPage(attWebPage);
        C13449m.m51824N(context, sourceData, 0);
    }

    /* renamed from: g */
    public static void m66421g(Context context, String value) {
        String str;
        String string;
        String string2;
        JSONObject jSONObject;
        C6335d.m22919d().mo22909i("ChaoXingMeeting", "webp: " + value);
        try {
            jSONObject = new JSONObject(value);
            if (jSONObject.has("id")) {
                str = jSONObject.getInt("id") + "";
            } else {
                str = "";
            }
            try {
                string2 = jSONObject.has("incode") ? jSONObject.getString("incode") : "";
                try {
                    string = jSONObject.has("transmitUrl") ? jSONObject.getString("transmitUrl") : "";
                } catch (JSONException unused) {
                    string = "";
                }
            } catch (JSONException unused2) {
                string = "";
                string2 = string;
                String str2 = string;
                String str3 = string2;
                String puid = AccountManager.m97946E().m97969F().getPuid();
                m66417c(context, str + "", str3, str2, puid, puid, C26117w.m106852d(puid, string));
            }
        } catch (JSONException unused3) {
            str = "";
            string = str;
        }
        String string3 = jSONObject.has("puid") ? jSONObject.getString("puid") : "";
        String str22 = string;
        String str32 = string2;
        String puid2 = AccountManager.m97946E().m97969F().getPuid();
        m66417c(context, str + "", str32, str22, puid2, puid2, C26117w.m106852d(puid2, string3));
    }

    /* renamed from: b */
    public static void m66416b(Context context, String meetingRoomId) {
        if (!C26117w.m106865q(meetingRoomId)) {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            Intent intent = new Intent(context, (Class<?>) MeetingActivity.class);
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

    /* renamed from: c */
    public static void m66417c(Context context, String meetingRoomId, String mInviteCode, String transmitUrl, String mUid, String mPwd, boolean isManagerUser) {
        if (!C26117w.m106865q(meetingRoomId)) {
            Intent intent = new Intent(context, (Class<?>) MeetingActivity.class);
            intent.putExtra("meetingRoomId", meetingRoomId);
            intent.putExtra("mInviteCode", mInviteCode);
            intent.putExtra("meetingUid", mUid);
            intent.putExtra("meetingPwd", mPwd);
            intent.putExtra("transmitUrl", transmitUrl);
            intent.putExtra("isManagerUser", isManagerUser);
            context.startActivity(intent);
        }
    }

    /* renamed from: d */
    public static Intent m66418d(Context context, String meetingRoomId, String mInviteCode, String transmitUrl) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        Intent intent = new Intent(context, (Class<?>) MeetingActivity.class);
        intent.putExtra("meetingRoomId", meetingRoomId);
        intent.putExtra("mInviteCode", mInviteCode);
        intent.putExtra("meetingUid", puid);
        intent.putExtra("meetingPwd", puid);
        intent.putExtra("transmitUrl", transmitUrl);
        return intent;
    }

    /* renamed from: h */
    public static void m66422h(final Context context, final String value) {
        if (C17145l.m66428A()) {
            C6518a.m23606k(context, "你有正在进行的会议，请先关闭...").m23623s();
            return;
        }
        if (C33960f.m137135k(context)) {
            CustomerDialog customerDialog = new CustomerDialog(context);
            customerDialog.m24879v("提示");
            customerDialog.m24883z(C8207R.string.not_wifi_tip);
            customerDialog.setCancelable(false);
            customerDialog.m24864I(EditorForHtmlFragment.f41743O1, new a());
            customerDialog.m24869N("继续", new b(context, value));
            customerDialog.show();
            return;
        }
        m66421g(context, value);
    }
}
