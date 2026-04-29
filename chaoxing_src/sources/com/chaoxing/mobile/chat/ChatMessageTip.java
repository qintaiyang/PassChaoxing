package com.chaoxing.mobile.chat;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.internal.view.SupportMenu;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.BaseUser;
import com.chaoxing.mobile.chat.bean.InviteExt;
import com.chaoxing.mobile.chat.bean.MsgHref;
import com.chaoxing.mobile.chat.bean.SenType;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.util.C10014f0;
import com.chaoxing.mobile.chat.util.C10033r;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.mine.C24702w;
import com.chaoxing.study.mine.MyInfoEditActivity;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.taobao.accs.utl.BaseMonitor;
import ie.C33968n;
import ie.InterfaceC33966l;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p514df.C32557j0;
import p514df.C32581v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatMessageTip implements Parcelable {
    public static final Parcelable.Creator<ChatMessageTip> CREATOR = new C8535c();
    public static final int TYPE_CALL_END_BY_OTHER = 7;
    public static final int TYPE_CMD_MESSAGE_TIP = 23;
    public static final int TYPE_ENTER_COURSE = 2;
    public static final int TYPE_EXIT_COURSE = 3;
    public static final int TYPE_JOIN_CHAT = 4;
    public static final int TYPE_JOIN_CHAT_NEW = 10;
    public static final int TYPE_JOIN_CONTACT_CHAT = 5;
    public static final int TYPE_LOCAL_MESSAGE_TIP_0FID = 31;
    public static final int TYPE_MEETING_FEEDBACK = 22;
    public static final int TYPE_MESSAGE_ANTIFRAUD_TIPS = 9;
    public static final int TYPE_MESSAGE_INCLUDE_ILLEGAL_CONTENT = 8;
    public static final String TYPE_READ_STATUS = "TYPE_READ_STATUS";
    public static final int TYPE_RED_PACKET = 1;
    public static final int TYPE_REVOKE_BY_CHAODUN = 21;
    public static final int TYPE_REVOKE_BY_ME = 6;
    private String action;
    InterfaceC8612c chatRecordCallback;
    private String deptName;
    private String description;
    boolean fromConversation;

    /* renamed from: id */
    private String f28022id;
    private String inviteExt;
    private List<BaseUser> listUser;
    private InterfaceC8546n mChatReportCallback;
    private SenType mSenType;
    private String msg;
    private String msgTip;
    private int noGroupName;
    private String reason;
    private String showDefaultUserName;
    private String showUserId;
    private int textColor;
    private long time;
    private String tip;
    private int type;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ChatMessageTip$a */
    public class C8533a implements InterfaceC33966l<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ String f28023a;

        public C8533a(final String val$uid) {
            this.f28023a = val$uid;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContactPersonInfo run() throws Throwable {
            return ChatMessageTip.this.getPersonByUid(this.f28023a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ChatMessageTip$b */
    public class C8534b extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ Context f28025a;

        /* renamed from: b */
        public final /* synthetic */ String f28026b;

        public C8534b(final Context val$context, final String val$userId) {
            this.f28025a = val$context;
            this.f28026b = val$userId;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            ChatMessageTip.openUserProfile(this.f28025a, this.f28026b);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ChatMessageTip$c */
    public class C8535c implements Parcelable.Creator<ChatMessageTip> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatMessageTip createFromParcel(Parcel source) {
            return new ChatMessageTip(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChatMessageTip[] newArray(int size) {
            return new ChatMessageTip[size];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ChatMessageTip$d */
    public class C8536d extends ClickableSpan {
        public C8536d() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            LessonOnlineManager.m41729V3().m42018Y4(null, true);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ChatMessageTip$e */
    public class C8537e extends ClickableSpan {
        public C8537e() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            InterfaceC8612c interfaceC8612c = ChatMessageTip.this.chatRecordCallback;
            if (interfaceC8612c != null) {
                interfaceC8612c.mo32487g4();
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ChatMessageTip$f */
    public class C8538f extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ Context f28030a;

        public C8538f(final Context val$context) {
            this.f28030a = val$context;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            EventBus.getDefault().post(new C32557j0(this.f28030a, ChatMessageTip.this.description));
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ChatMessageTip$g */
    public class C8539g extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ Context f28032a;

        public C8539g(final Context val$context) {
            this.f28032a = val$context;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            Intent intent = new Intent(this.f28032a, (Class<?>) MyInfoEditActivity.class);
            if (!Activity.class.isInstance(this.f28032a)) {
                intent.addFlags(268435456);
            }
            this.f28032a.startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ChatMessageTip$h */
    public class C8540h extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ Context f28034a;

        public C8540h(final Context val$context) {
            this.f28034a = val$context;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            EventBus.getDefault().post(new C32557j0(this.f28034a, ChatMessageTip.this.description));
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ChatMessageTip$i */
    public class C8541i extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ Context f28036a;

        public C8541i(final Context val$context) {
            this.f28036a = val$context;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            EventBus.getDefault().post(new C32557j0(this.f28036a, ChatMessageTip.this.description));
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ChatMessageTip$j */
    public class C8542j extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ MsgHref f28038a;

        /* renamed from: b */
        public final /* synthetic */ Context f28039b;

        /* renamed from: c */
        public final /* synthetic */ String f28040c;

        public C8542j(final MsgHref val$msgHref, final Context val$context, final String val$key) {
            this.f28038a = val$msgHref;
            this.f28039b = val$context;
            this.f28040c = val$key;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (this.f28038a.getType() == 1) {
                if (ChatMessageTip.this.mChatReportCallback != null) {
                    ChatMessageTip.this.mChatReportCallback.mo32310a();
                }
            } else {
                C22674c.m90872c(this.f28039b, this.f28040c, this.f28038a.getHref());
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ChatMessageTip$k */
    public class C8543k extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ Context f28042a;

        public C8543k(final Context val$context) {
            this.f28042a = val$context;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            EventBus.getDefault().post(new C32581v0(this.f28042a));
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ChatMessageTip$l */
    public class C8544l implements InterfaceC33966l<ContactPersonInfo> {
        public C8544l() {
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContactPersonInfo run() throws Throwable {
            ChatMessageTip chatMessageTip = ChatMessageTip.this;
            return chatMessageTip.getPersonByUid(chatMessageTip.showUserId);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ChatMessageTip$m */
    public class C8545m implements InterfaceC33966l<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ String f28045a;

        public C8545m(final String val$uid) {
            this.f28045a = val$uid;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContactPersonInfo run() throws Throwable {
            return ChatMessageTip.this.getPersonByUid(this.f28045a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ChatMessageTip$n */
    public interface InterfaceC8546n {
        /* renamed from: a */
        void mo32310a();
    }

    public ChatMessageTip() {
    }

    public static void openUserProfile(Context context, String userId) {
        Intent intentM101055b = C24702w.m101055b(context, null, userId);
        if (!Activity.class.isInstance(context)) {
            intentM101055b.addFlags(268435456);
        }
        context.startActivity(intentM101055b);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void releaseCallback() {
        this.chatRecordCallback = null;
    }

    public ChatMessageTip(Parcel in2) {
        this.msg = in2.readString();
        this.action = in2.readString();
        this.msgTip = in2.readString();
        this.type = in2.readInt();
        this.f28022id = in2.readString();
        this.showUserId = in2.readString();
        this.showDefaultUserName = in2.readString();
        this.deptName = in2.readString();
        this.time = in2.readLong();
        this.textColor = in2.readInt();
        this.description = in2.readString();
        this.listUser = in2.createTypedArrayList(BaseUser.CREATOR);
        this.inviteExt = in2.readString();
    }

    private CharSequence createMeetFeedback(Context context, boolean fromConversation) {
        if (fromConversation) {
            return "使用过程中出现问题？点击反馈";
        }
        SpannableString spannableString = new SpannableString("使用过程中出现问题？点击反馈");
        spannableString.setSpan(new C8536d(), 12, spannableString.length(), 33);
        return spannableString;
    }

    private CharSequence createMsgForCallEndByOther(Context context, boolean fromConversation) {
        if (fromConversation) {
            return "通话被其他应用中断";
        }
        SpannableString spannableString = new SpannableString("通话被其他应用中断 重新拨打");
        spannableString.setSpan(new C8543k(context), 9, spannableString.length(), 33);
        return spannableString;
    }

    private CharSequence createMsgForIllegalContent(Context context, boolean fromConversation) {
        String str;
        if (fromConversation) {
            return "消息中包含违规词";
        }
        if (TextUtils.isEmpty(this.description)) {
            str = "";
        } else {
            str = " " + context.getString(C8207R.string.message_tip_re_edit);
        }
        SpannableString spannableString = new SpannableString("消息中包含违规词" + str);
        spannableString.setSpan(new ForegroundColorSpan(-499359), 0, 8, 33);
        if (!TextUtils.isEmpty(str)) {
            spannableString.setSpan(new C8541i(context), 8, str.length() + 8, 33);
        }
        return spannableString;
    }

    private CharSequence createMsgForJoinChat(Context context) {
        List<BaseUser> list = this.listUser;
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.listUser.size() == 1) {
            BaseUser baseUser = this.listUser.get(0);
            sb2.append(getShowName2(context, baseUser.getUid(), baseUser.getName()));
        } else {
            sb2.append("\"");
            for (BaseUser baseUser2 : this.listUser) {
                sb2.append(getShowName3(context, baseUser2.getUid(), baseUser2.getName()));
                sb2.append("、");
            }
            sb2.deleteCharAt(sb2.length() - 1);
            sb2.append("\"");
        }
        if (TextUtils.isEmpty(this.showUserId)) {
            sb2.append(context.getString(C8207R.string.pcenter_wechat_invate_tag2));
        } else {
            sb2.insert(0, getShowName2(context, this.showUserId, this.showDefaultUserName) + context.getString(C8207R.string.pcenter_wechat_invate));
            sb2.append(context.getString(C8207R.string.pcenter_wechat_join));
        }
        String string = sb2.toString();
        this.msg = string;
        return string;
    }

    private CharSequence createMsgForJoinChatNew(Context context) {
        List<BaseUser> list = this.listUser;
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.listUser.size() == 1) {
            BaseUser baseUser = this.listUser.get(0);
            sb2.append(getShowName2(context, baseUser.getUid(), baseUser.getName()));
        } else {
            sb2.append("\"");
            for (BaseUser baseUser2 : this.listUser) {
                sb2.append(getShowName3(context, baseUser2.getUid(), baseUser2.getName()));
                sb2.append("、");
            }
            sb2.deleteCharAt(sb2.length() - 1);
            sb2.append("\"");
        }
        if (!TextUtils.isEmpty(this.showUserId)) {
            sb2.insert(0, getShowName2(context, this.showUserId, this.showDefaultUserName) + this.action);
        }
        sb2.append(this.msgTip);
        String string = sb2.toString();
        this.msg = string;
        return string;
    }

    private CharSequence createMsgForJoinContactChat(Context context) {
        List<BaseUser> list = this.listUser;
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getString(C8207R.string.message_welcome_tag));
        for (BaseUser baseUser : this.listUser) {
            sb2.append(getShowName3(context, baseUser.getUid(), baseUser.getName()));
            sb2.append("、");
        }
        sb2.deleteCharAt(sb2.length() - 1);
        sb2.append(context.getString(C8207R.string.contact_wechat_join));
        String string = sb2.toString();
        this.msg = string;
        return string;
    }

    private CharSequence createMsgForRevokeByMe(Context context, boolean fromConversation) {
        String string = context.getString(C8207R.string.withdrew_a_message);
        String string2 = context.getString(C8207R.string.message_only_visible_to_you);
        if (fromConversation || System.currentTimeMillis() - this.time > 600000 || TextUtils.isEmpty(this.description)) {
            return string + string2;
        }
        String str = " " + context.getString(C8207R.string.message_tip_re_edit);
        SpannableString spannableString = new SpannableString(string + str + string2);
        spannableString.setSpan(new C8538f(context), string.length(), string.length() + str.length(), 33);
        return spannableString;
    }

    private CharSequence createMsgForTip0Fid(Context context, boolean fromConversation) {
        String str = this.msg;
        if (fromConversation) {
            return str;
        }
        SpannableString colorText = getColorText(str, context.getResources().getColor(C8207R.color.gray_868686));
        int iIndexOf = !TextUtils.isEmpty(str) ? str.indexOf("绑定单位") : -1;
        if (iIndexOf == -1) {
            iIndexOf = str.indexOf(BaseMonitor.ALARM_POINT_BIND);
        }
        if (iIndexOf != -1) {
            colorText.setSpan(new C8539g(context), iIndexOf, iIndexOf + 4, 33);
        }
        return colorText;
    }

    private SpannableString getColorText(String msg, int color) {
        SpannableString spannableString = new SpannableString(msg);
        spannableString.setSpan(new ForegroundColorSpan(color), 0, msg.length(), 33);
        return spannableString;
    }

    private CharSequence getMsgForCMDMessageTip(Context context) {
        if (TextUtils.isEmpty(this.tip)) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.tip);
        if (TextUtils.isEmpty(this.uid)) {
            return spannableStringBuilder;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (TextUtils.equals(AccountManager.m97946E().m97969F().getUid(), this.uid)) {
            spannableStringBuilder2.append((CharSequence) "你");
        } else {
            spannableStringBuilder2.append((CharSequence) "\"");
            String str = this.uid;
            spannableStringBuilder2.append((CharSequence) getShowName4(context, str, str));
            spannableStringBuilder2.append((CharSequence) "\"");
        }
        return spannableStringBuilder.replace(this.tip.indexOf(this.uid), this.uid.length(), (CharSequence) spannableStringBuilder2);
    }

    private CharSequence getMsgForJoinChat(Context context) {
        InterfaceC8612c interfaceC8612c;
        List<BaseUser> list = this.listUser;
        if (list == null || list.isEmpty()) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.listUser.size() == 1) {
            BaseUser baseUser = this.listUser.get(0);
            if (TextUtils.equals(AccountManager.m97946E().m97969F().getUid(), baseUser.getUid())) {
                spannableStringBuilder.append((CharSequence) context.getString(C8207R.string.pcenter_wechat_invate_tag1));
            } else {
                spannableStringBuilder.append((CharSequence) "\"");
                spannableStringBuilder.append((CharSequence) getShowName4(context, baseUser.getUid(), baseUser.getName()));
                spannableStringBuilder.append((CharSequence) "\"");
            }
        } else {
            spannableStringBuilder.append((CharSequence) "\"");
            for (BaseUser baseUser2 : this.listUser) {
                if (TextUtils.equals(AccountManager.m97946E().m97969F().getUid(), baseUser2.getUid())) {
                    spannableStringBuilder.append((CharSequence) context.getString(C8207R.string.pcenter_wechat_invate_tag3)).append((CharSequence) "、");
                } else {
                    spannableStringBuilder.append((CharSequence) getShowName4(context, baseUser2.getUid(), baseUser2.getName())).append((CharSequence) "、");
                }
            }
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            spannableStringBuilder.append((CharSequence) "\"");
        }
        if (TextUtils.isEmpty(this.showUserId)) {
            spannableStringBuilder.append((CharSequence) context.getString(C8207R.string.pcenter_wechat_invate_tag2));
        } else {
            spannableStringBuilder.insert(0, (CharSequence) context.getString(C8207R.string.pcenter_wechat_invate));
            if (TextUtils.equals(AccountManager.m97946E().m97969F().getUid(), this.showUserId)) {
                spannableStringBuilder.insert(0, (CharSequence) context.getString(C8207R.string.pcenter_wechat_invate_tag1));
            } else {
                spannableStringBuilder.insert(0, (CharSequence) "\"");
                spannableStringBuilder.insert(0, (CharSequence) getShowName4(context, this.showUserId, this.showDefaultUserName));
                spannableStringBuilder.insert(0, (CharSequence) "\"");
            }
            spannableStringBuilder.append((CharSequence) context.getString(C8207R.string.pcenter_wechat_join));
        }
        try {
            InviteExt inviteExt = (InviteExt) C10033r.m38320g().m38325h(this.inviteExt, InviteExt.class);
            if (inviteExt != null && !inviteExt.getMessageIds().isEmpty()) {
                spannableStringBuilder.append((CharSequence) context.getString(C8207R.string.pcenter_wechat_invate_message_list, String.valueOf(inviteExt.getMessageIds().size())));
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22903b("getMsgForJoinChat", "JSONObject e", e11);
        }
        if (this.noGroupName == 1 && (interfaceC8612c = this.chatRecordCallback) != null && interfaceC8612c.mo32476Q5()) {
            spannableStringBuilder.append((CharSequence) context.getString(C8207R.string.message_to_facilitate_future_search));
            spannableStringBuilder.append((CharSequence) getSpanCreateGroupName(context));
        }
        return spannableStringBuilder;
    }

    private CharSequence getMsgForJoinChatNew(Context context) {
        List<BaseUser> list = this.listUser;
        if (list == null || list.isEmpty()) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.listUser.size() == 1) {
            BaseUser baseUser = this.listUser.get(0);
            if (TextUtils.equals(AccountManager.m97946E().m97969F().getUid(), baseUser.getUid())) {
                spannableStringBuilder.append((CharSequence) context.getString(C8207R.string.pcenter_wechat_invate_tag1));
            } else {
                spannableStringBuilder.append((CharSequence) "\"");
                spannableStringBuilder.append((CharSequence) getShowName4(context, baseUser.getUid(), baseUser.getName()));
                spannableStringBuilder.append((CharSequence) "\"");
            }
        } else {
            spannableStringBuilder.append((CharSequence) "\"");
            for (BaseUser baseUser2 : this.listUser) {
                if (TextUtils.equals(AccountManager.m97946E().m97969F().getUid(), baseUser2.getUid())) {
                    spannableStringBuilder.append((CharSequence) context.getString(C8207R.string.pcenter_wechat_invate_tag3)).append((CharSequence) "、");
                } else {
                    spannableStringBuilder.append((CharSequence) getShowName4(context, baseUser2.getUid(), baseUser2.getName())).append((CharSequence) "、");
                }
            }
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            spannableStringBuilder.append((CharSequence) "\"");
        }
        if (!TextUtils.isEmpty(this.showUserId)) {
            spannableStringBuilder.insert(0, (CharSequence) this.action);
            if (TextUtils.equals(AccountManager.m97946E().m97969F().getUid(), this.showUserId)) {
                spannableStringBuilder.insert(0, (CharSequence) context.getString(C8207R.string.pcenter_wechat_invate_tag1));
            } else {
                spannableStringBuilder.insert(0, (CharSequence) "\"");
                spannableStringBuilder.insert(0, (CharSequence) getShowName4(context, this.showUserId, this.showDefaultUserName));
                spannableStringBuilder.insert(0, (CharSequence) "\"");
            }
        }
        spannableStringBuilder.append((CharSequence) this.msgTip);
        return spannableStringBuilder;
    }

    private CharSequence getMsgForJoinContactChat(Context context) {
        List<BaseUser> list = this.listUser;
        if (list == null || list.isEmpty()) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) context.getString(C8207R.string.message_welcome_tag));
        for (BaseUser baseUser : this.listUser) {
            if (TextUtils.equals(AccountManager.m97946E().m97969F().getUid(), baseUser.getUid())) {
                spannableStringBuilder.append((CharSequence) context.getString(C8207R.string.pcenter_wechat_invate_tag1)).append((CharSequence) "、");
            } else {
                spannableStringBuilder.append((CharSequence) getShowName4(context, baseUser.getUid(), baseUser.getName())).append((CharSequence) "、");
            }
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        spannableStringBuilder.append((CharSequence) context.getString(C8207R.string.contact_wechat_join));
        return spannableStringBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ContactPersonInfo getPersonByUid(String uid) {
        InterfaceC8612c interfaceC8612c = this.chatRecordCallback;
        return (interfaceC8612c == null || interfaceC8612c.mo32492o5() == null) ? this.fromConversation ? C8768q1.m33733O0(null).m33859X0(uid) : C8768q1.m33733O0(null).m33859X0(uid) : this.chatRecordCallback.mo32492o5().m32635D0(uid);
    }

    private String getShowName(Context context) {
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) C33968n.m137220a(null, new C8544l());
        String strM33759m0 = contactPersonInfo != null ? C8768q1.m33759m0(contactPersonInfo) : null;
        return TextUtils.isEmpty(strM33759m0) ? this.showDefaultUserName : strM33759m0;
    }

    private SpannableString getSpanCreateGroupName(Context context) {
        SpannableString spannableString = new SpannableString(context.getString(C8207R.string.message_give_the_group_chat_a_name));
        spannableString.setSpan(new C8537e(), 0, r5.length() - 1, 33);
        return spannableString;
    }

    private SpannableString getSpanName(Context context, String userId, String userName) {
        SpannableString spannableString = new SpannableString(userName);
        spannableString.setSpan(new C8534b(context, userId), 0, userName.length(), 33);
        return spannableString;
    }

    public CharSequence createMsg(Context context, boolean fromConversation) {
        int i11 = this.type;
        if (i11 == 2) {
            String str = getShowName(context) + "加入了课堂";
            this.msg = str;
            return str;
        }
        if (i11 != 3) {
            return i11 == 4 ? createMsgForJoinChat(context) : i11 == 10 ? createMsgForJoinChatNew(context) : i11 == 5 ? createMsgForJoinContactChat(context) : i11 == 6 ? createMsgForRevokeByMe(context, fromConversation) : i11 == 7 ? createMsgForCallEndByOther(context, fromConversation) : i11 == 8 ? createMsgForIllegalContent(context, fromConversation) : i11 == 9 ? createMsgForAntiFraudContent(context) : i11 == 21 ? createMsgForRevokeByChaoDun(context, fromConversation) : i11 == 31 ? createMsgForTip0Fid(context, fromConversation) : i11 == 22 ? createMeetFeedback(context, fromConversation) : this.msg;
        }
        return getColorText(getShowName(context) + "退出了课堂", SupportMenu.CATEGORY_MASK);
    }

    public String getAction() {
        return this.action;
    }

    public InterfaceC8612c getChatRecordCallback() {
        return this.chatRecordCallback;
    }

    public String getDeptName() {
        return this.deptName;
    }

    public String getDescription() {
        return this.description;
    }

    public String getId() {
        return this.f28022id;
    }

    public String getInviteExt() {
        return this.inviteExt;
    }

    public List<BaseUser> getListUser() {
        return this.listUser;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getMsgTip() {
        return this.msgTip;
    }

    public int getNoGroupName() {
        return this.noGroupName;
    }

    public String getReason() {
        return this.reason;
    }

    public SenType getSenType() {
        return this.mSenType;
    }

    public String getShowDefaultUserName() {
        return this.showDefaultUserName;
    }

    public CharSequence getShowMsg(Context context, boolean fromConversation) {
        this.fromConversation = fromConversation;
        if (this.type == 1) {
            return C10014f0.m38225d(context, this);
        }
        if (TextUtils.isEmpty(this.msg)) {
            return createMsg(context, fromConversation);
        }
        if (this.textColor == 0) {
            return Html.fromHtml(this.msg);
        }
        if (fromConversation) {
            return this.msg;
        }
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(this.textColor);
        SpannableString spannableString = new SpannableString(this.msg);
        spannableString.setSpan(foregroundColorSpan, 0, this.msg.length(), 33);
        return spannableString;
    }

    public CharSequence getShowMsgChatRecord(InterfaceC8612c chatRecordCallback, Context context) {
        this.chatRecordCallback = chatRecordCallback;
        int i11 = this.type;
        return i11 == 4 ? getMsgForJoinChat(context) : i11 == 10 ? getMsgForJoinChatNew(context) : i11 == 5 ? getMsgForJoinContactChat(context) : i11 == 23 ? getMsgForCMDMessageTip(context) : createMsg(context, false);
    }

    public String getShowUserId() {
        return this.showUserId;
    }

    public int getTextColor() {
        return this.textColor;
    }

    public long getTime() {
        return this.time;
    }

    public String getTip() {
        return this.tip;
    }

    public int getType() {
        return this.type;
    }

    public String getUid() {
        return this.uid;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setChatReportCallback(InterfaceC8546n pChatReportCallback) {
        this.mChatReportCallback = pChatReportCallback;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setId(String id2) {
        this.f28022id = id2;
    }

    public void setInviteExt(String inviteExt) {
        this.inviteExt = inviteExt;
    }

    public void setListUser(List<BaseUser> listUser) {
        this.listUser = listUser;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setMsgTip(String msgTip) {
        this.msgTip = msgTip;
    }

    public void setNoGroupName(int noGroupName) {
        this.noGroupName = noGroupName;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setSenType(SenType pSenType) {
        this.mSenType = pSenType;
    }

    public void setShowDefaultUserName(String showDefaultUserName) {
        this.showDefaultUserName = showDefaultUserName;
    }

    public void setShowUserId(String showUserId) {
        this.showUserId = showUserId;
    }

    public void setTextColor(int textColor) {
        this.textColor = textColor;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.msg);
        dest.writeString(this.action);
        dest.writeString(this.msgTip);
        dest.writeInt(this.type);
        dest.writeString(this.f28022id);
        dest.writeString(this.showUserId);
        dest.writeString(this.showDefaultUserName);
        dest.writeString(this.deptName);
        dest.writeLong(this.time);
        dest.writeInt(this.textColor);
        dest.writeString(this.description);
        dest.writeTypedList(this.listUser);
        dest.writeString(this.uid);
        dest.writeString(this.tip);
        dest.writeInt(this.noGroupName);
        dest.writeString(this.inviteExt);
    }

    private CharSequence createMsgForAntiFraudContent(Context context) {
        SenType senType = getSenType();
        if (senType == null) {
            return "";
        }
        String msg = senType.getMsg();
        List<MsgHref> msgHref = senType.getMsgHref();
        SpannableString spannableString = new SpannableString(msg);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#A5A5A5")), 0, msg.length(), 33);
        if (msgHref != null && !msgHref.isEmpty()) {
            for (int i11 = 0; i11 < msgHref.size(); i11++) {
                MsgHref msgHref2 = msgHref.get(i11);
                String key = msgHref2.getKey();
                int iIndexOf = msg.indexOf(key);
                spannableString.setSpan(new C8542j(msgHref2, context, key), iIndexOf, key.length() + iIndexOf, 33);
            }
        }
        return spannableString;
    }

    private CharSequence createMsgForRevokeByChaoDun(Context context, boolean fromConversation) {
        String str;
        String reason = getReason();
        if (TextUtils.isEmpty(reason)) {
            reason = "您的消息违反平台相关规定";
        }
        if (!fromConversation && !TextUtils.isEmpty(this.description)) {
            if (!TextUtils.isEmpty(this.description)) {
                str = " 重新编辑";
            } else {
                str = "";
            }
            SpannableString colorText = getColorText(reason + str, SupportMenu.CATEGORY_MASK);
            if (!TextUtils.isEmpty(str)) {
                colorText.setSpan(new C8540h(context), reason.length(), reason.length() + str.length(), 33);
            }
            return colorText;
        }
        return reason;
    }

    private String getShowName2(Context context, String uid, String name) {
        String strM33759m0 = null;
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        if (uid.equals(AccountManager.m97946E().m97969F().getUid())) {
            return context.getString(C8207R.string.pcenter_wechat_invate_tag1);
        }
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) C33968n.m137220a(null, new C8545m(uid));
        if (contactPersonInfo != null) {
            strM33759m0 = C8768q1.m33759m0(contactPersonInfo);
        }
        if (!TextUtils.isEmpty(strM33759m0)) {
            name = strM33759m0;
        }
        return "\"" + name + "\"";
    }

    private String getShowName3(Context context, String uid, String name) {
        String strM33759m0 = null;
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        if (uid.equals(AccountManager.m97946E().m97969F().getUid())) {
            return context.getString(C8207R.string.pcenter_wechat_invate_tag3);
        }
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) C33968n.m137220a(null, new C8533a(uid));
        if (contactPersonInfo != null) {
            strM33759m0 = C8768q1.m33759m0(contactPersonInfo);
        }
        if (TextUtils.isEmpty(strM33759m0)) {
            return name;
        }
        return strM33759m0;
    }

    private SpannableString getShowName4(Context context, String uid, String name) {
        String strM33759m0 = null;
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        String uid2 = AccountManager.m97946E().m97969F().getUid();
        if (uid.equals(uid2)) {
            return getSpanName(context, uid2, context.getString(C8207R.string.pcenter_wechat_invate_tag3));
        }
        ContactPersonInfo personByUid = getPersonByUid(uid);
        if (personByUid != null) {
            strM33759m0 = C8768q1.m33759m0(personByUid);
        }
        if (!TextUtils.isEmpty(strM33759m0)) {
            name = strM33759m0;
        }
        return getSpanName(context, uid, name);
    }

    public void readFromParcel(Parcel source) {
        this.msg = source.readString();
        this.action = source.readString();
        this.msgTip = source.readString();
        this.type = source.readInt();
        this.f28022id = source.readString();
        this.showUserId = source.readString();
        this.showDefaultUserName = source.readString();
        this.deptName = source.readString();
        this.time = source.readLong();
        this.textColor = source.readInt();
        this.noGroupName = source.readInt();
        this.description = source.readString();
        this.uid = source.readString();
        this.tip = source.readString();
        this.listUser = source.createTypedArrayList(BaseUser.CREATOR);
        this.inviteExt = source.readString();
    }
}
