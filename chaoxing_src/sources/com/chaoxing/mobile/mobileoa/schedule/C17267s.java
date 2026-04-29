package com.chaoxing.mobile.mobileoa.schedule;

import ae.C0133a;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatMessage;
import com.chaoxing.mobile.attachment.model.AttScheduleInfo;
import com.chaoxing.mobile.chat.manager.C8698c2;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.ChattingForSearchActivity;
import com.chaoxing.mobile.chat.p217ui.CourseChatForSearchActivity;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17267s {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.s$a */
    public class a implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ Context f61793a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.mobileoa.schedule.s$a$a, reason: collision with other inner class name */
        public class C42113a implements InterfaceC17269u {
            public C42113a() {
            }

            @Override // com.chaoxing.mobile.mobileoa.schedule.InterfaceC17269u
            /* renamed from: a */
            public void mo66752a() {
            }

            @Override // com.chaoxing.mobile.mobileoa.schedule.InterfaceC17269u
            /* renamed from: b */
            public void mo66753b() {
            }
        }

        public a(final Context val$context) {
            this.f61793a = val$context;
        }

        /* renamed from: a */
        public String m66917a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C17255g.m66790i(this.f61793a).m66817a(AccountManager.m97946E().m97969F().getUid());
                C17265q.m66895g(this.f61793a, AccountManager.m97946E().m97969F().getUid(), new C42113a());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM66917a = m66917a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM66917a;
        }
    }

    /* renamed from: c */
    public static boolean m66909c(Activity activity, int type, String contentJson, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) ScheduleDetailActivity.class);
        intent.putExtra("typeFrom", 1);
        intent.putExtra("attContent", contentJson);
        activity.startActivityForResult(intent, requestCode);
        return true;
    }

    /* renamed from: f */
    public static void m66912f(Context context, Attachment attachment) {
        AttChatMessage att_chat_message;
        Intent intent;
        if (attachment == null || (att_chat_message = attachment.getAtt_chat_message()) == null) {
            return;
        }
        String conversationId = att_chat_message.getConversationId();
        String messageId = att_chat_message.getMessageId();
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(conversationId);
        EMMessage message = null;
        if (conversation != null && (conversation.getType() != EMConversation.EMConversationType.GroupChat || EMClient.getInstance().groupManager().getGroup(conversationId) != null)) {
            message = conversation.getMessage(messageId, true);
        }
        if (message == null) {
            C6518a.m23605j(context, C8207R.string.message_not_exist).m23623s();
            return;
        }
        Clazz clazzM33000i = C8698c2.m32992l(context).m33000i(conversationId);
        if (clazzM33000i != null) {
            intent = new Intent(context, (Class<?>) CourseChatForSearchActivity.class);
            intent.putExtra("chatCourseInfo", C8768q1.m33739a0(clazzM33000i));
        } else {
            intent = new Intent(context, (Class<?>) ChattingForSearchActivity.class);
        }
        intent.putExtra(C10883e.f36843a, C10883e.f36829M);
        if (conversation.isGroup()) {
            intent.putExtra("imGroupName", conversation.conversationId());
        } else {
            intent.putExtra("imUsername", conversation.conversationId());
        }
        intent.putExtra("firstMsgTime", message.getMsgTime());
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: h */
    public static boolean m66914h(Context context, int type, String contentJson) {
        Intent intent = new Intent(context, (Class<?>) ScheduleDetailActivity.class);
        intent.putExtra("typeFrom", 1);
        intent.putExtra("attContent", contentJson);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        return true;
    }

    /* renamed from: i */
    public static boolean m66915i(Context context, int type, String contentText, String contentJson) {
        Intent intent = new Intent(context, (Class<?>) ScheduleDetailActivity.class);
        intent.putExtra("typeFrom", 1);
        intent.putExtra("attContent", contentJson);
        intent.putExtra("contentText", contentText);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        return true;
    }

    /* renamed from: j */
    public static void m66916j(Context context, AttScheduleInfo info) {
        if (info == null) {
            C6518a.m23606k(context, "参数不能为空").m23623s();
            return;
        }
        Intent intent = new Intent(context, (Class<?>) ScheduleDetailActivity.class);
        ScheduleInfo scheduleInfo = (ScheduleInfo) C0133a.m637b(C0133a.m642g(info), ScheduleInfo.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("cardInfo", scheduleInfo);
        intent.putExtra("typeFrom", -2);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static void m66907a(Context context) throws Throwable {
        C17266r.m66897e(context).m66898a();
    }

    /* renamed from: b */
    public static void m66908b(Context context) {
        C40496a.m164887c().m31224b(new a(context), C10881c.m41482b(2, 2, 10)).execute();
    }

    /* renamed from: d */
    public static int m66910d(Context context) {
        return C17255g.m66790i(context).m66796F(AccountManager.m97946E().m97969F().getUid());
    }

    /* renamed from: e */
    public static void m66911e(Context context) {
        C24204b.m98704Z();
        Intent intent = new Intent(context, (Class<?>) ScheduleListActivity.class);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: g */
    public static void m66913g(Context context, String account) throws Throwable {
        C17266r.m66897e(context).m66902f(account);
    }
}
