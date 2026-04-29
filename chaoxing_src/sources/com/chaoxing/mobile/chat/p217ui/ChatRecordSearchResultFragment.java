package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.p217ui.picker.DatePickerDialog;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.chat.util.C10041z;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.DefaultListFragment;
import com.chaoxing.mobile.notify.widget.SearchChatPersonMessageHeader;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONObject;
import p693js.C35189c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRecordSearchResultFragment extends DefaultListFragment implements AdapterView.OnItemClickListener {

    /* renamed from: A */
    public static final String f29882A = "KEY_END_TIME";

    /* renamed from: B */
    public static Executor f29883B = C10881c.m41482b(2, 2, 10);

    /* renamed from: y */
    public static final String f29884y = "ChatRecordSearchResultFragment";

    /* renamed from: z */
    public static final String f29885z = "KEY_START_TIME";

    /* renamed from: p */
    public C9937p f29887p;

    /* renamed from: q */
    public EMConversation f29888q;

    /* renamed from: r */
    public int f29889r;

    /* renamed from: t */
    public long f29891t;

    /* renamed from: u */
    public long f29892u;

    /* renamed from: v */
    public ContactPersonInfo f29893v;

    /* renamed from: w */
    public DatePickerDialog f29894w;

    /* renamed from: x */
    public SearchChatPersonMessageHeader f29895x;

    /* renamed from: o */
    public List<ConversationInfo> f29886o = new ArrayList();

    /* renamed from: s */
    public long f29890s = System.currentTimeMillis() + 10000;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRecordSearchResultFragment$a */
    public class C8866a implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C8866a() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            ChatRecordSearchResultFragment chatRecordSearchResultFragment = ChatRecordSearchResultFragment.this;
            chatRecordSearchResultFragment.m34712Y9(chatRecordSearchResultFragment.f36743l);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRecordSearchResultFragment$b */
    public class C8867b implements InterfaceC40499d<List<ConversationInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f29897a;

        public C8867b(final List val$listUid) {
            this.f29897a = val$listUid;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ConversationInfo> list) {
            if (C26119y.m106919e0(ChatRecordSearchResultFragment.this.getContext())) {
                return;
            }
            ChatRecordSearchResultFragment.this.f36738g.setVisibility(8);
            if (list != null) {
                ChatRecordSearchResultFragment.this.f29886o.addAll(list);
                ChatRecordSearchResultFragment.this.f29887p.notifyDataSetChanged();
            }
            if (ChatRecordSearchResultFragment.this.f29886o.isEmpty()) {
                ChatRecordSearchResultFragment.this.f36740i.setVisibility(0);
            } else {
                ChatRecordSearchResultFragment.this.f36740i.setVisibility(8);
            }
            ChatRecordSearchResultFragment.this.f36737f.m107074y();
            if (this.f29897a.isEmpty()) {
                return;
            }
            ChatRecordSearchResultFragment.this.m34710V9(this.f29897a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChatRecordSearchResultFragment.this.f36738g.setVisibility(8);
            ChatRecordSearchResultFragment.this.f36737f.m107074y();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRecordSearchResultFragment$c */
    public class C8868c implements InterfaceC40499d<List<ConversationInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f29899a;

        /* renamed from: b */
        public final /* synthetic */ List f29900b;

        public C8868c(final String val$kw, final List val$listUid) {
            this.f29899a = val$kw;
            this.f29900b = val$listUid;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ConversationInfo> list) {
            if (TextUtils.equals(this.f29899a, ChatRecordSearchResultFragment.this.f36743l) && !C26119y.m106919e0(ChatRecordSearchResultFragment.this.getContext())) {
                ChatRecordSearchResultFragment.this.f36738g.setVisibility(8);
                if (list != null) {
                    ChatRecordSearchResultFragment.this.f29886o.addAll(list);
                    ChatRecordSearchResultFragment.this.f29887p.notifyDataSetChanged();
                } else if (ChatRecordSearchResultFragment.this.f29886o.isEmpty()) {
                    ChatRecordSearchResultFragment.this.f29887p.notifyDataSetChanged();
                    ChatRecordSearchResultFragment.this.f36740i.setVisibility(0);
                    return;
                }
                ChatRecordSearchResultFragment.this.m22178i9().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChatRecordSearchResultFragment.this.f36737f.m107075z(true, null);
                    }
                }, 10L);
                ChatRecordSearchResultFragment.this.f36740i.setVisibility(8);
                if (this.f29900b.isEmpty()) {
                    return;
                }
                ChatRecordSearchResultFragment.this.m34710V9(this.f29900b);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChatRecordSearchResultFragment.this.f36738g.setVisibility(8);
            ChatRecordSearchResultFragment.this.f36737f.m107074y();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRecordSearchResultFragment$d */
    public class C8869d implements InterfaceC40498c<List<ConversationInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f29902a;

        /* renamed from: b */
        public final /* synthetic */ List f29903b;

        public C8869d(final String val$kw, final List val$listUid) {
            this.f29902a = val$kw;
            this.f29903b = val$listUid;
        }

        /* renamed from: a */
        public List<ConversationInfo> m34740a() {
            List<EMMessage> listSearchMsgFromDB;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!TextUtils.equals(this.f29902a, ChatRecordSearchResultFragment.this.f36743l)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            if (C26119y.m106919e0(ChatRecordSearchResultFragment.this.getContext())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            if (ChatRecordSearchResultFragment.this.f29889r == C10883e.f36874p0) {
                EMConversation eMConversation = ChatRecordSearchResultFragment.this.f29888q;
                ChatRecordSearchResultFragment chatRecordSearchResultFragment = ChatRecordSearchResultFragment.this;
                listSearchMsgFromDB = eMConversation.searchMsgFromDB("", chatRecordSearchResultFragment.f29890s, 200, chatRecordSearchResultFragment.f29893v.getUid(), EMConversation.EMSearchDirection.UP);
            } else {
                listSearchMsgFromDB = ChatRecordSearchResultFragment.this.f29888q.searchMsgFromDB(this.f29902a, ChatRecordSearchResultFragment.this.f29890s, 200, (String) null, EMConversation.EMSearchDirection.UP);
            }
            if (listSearchMsgFromDB != null && !listSearchMsgFromDB.isEmpty()) {
                ChatRecordSearchResultFragment.this.f36737f.setHasMoreData(true);
                ArrayList arrayList = new ArrayList();
                Context context = ChatRecordSearchResultFragment.this.getContext();
                for (EMMessage eMMessage : listSearchMsgFromDB) {
                    if (ChatRecordSearchResultFragment.this.f29890s > eMMessage.getMsgTime()) {
                        ChatRecordSearchResultFragment.this.f29890s = eMMessage.getMsgTime();
                    }
                    ConversationInfo conversationInfoM34727T9 = ChatRecordSearchResultFragment.this.m34727T9(context, eMMessage, this.f29902a, this.f29903b);
                    if (conversationInfoM34727T9 != null) {
                        arrayList.add(conversationInfoM34727T9);
                    }
                }
                ChatRecordSearchResultFragment chatRecordSearchResultFragment2 = ChatRecordSearchResultFragment.this;
                chatRecordSearchResultFragment2.f29890s--;
                chatRecordSearchResultFragment2.m34734da(arrayList);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return arrayList;
            }
            ChatRecordSearchResultFragment.this.f36737f.setHasMoreData(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ConversationInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ConversationInfo> listM34740a = m34740a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM34740a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRecordSearchResultFragment$e */
    public class C8870e extends C26058b {
        public C8870e() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj == null || C26119y.m106919e0(ChatRecordSearchResultFragment.this.getContext())) {
                return;
            }
            ChatRecordSearchResultFragment.this.m34736fa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRecordSearchResultFragment$f */
    public class C8871f implements Comparator<ConversationInfo> {
        public C8871f() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ConversationInfo o12, ConversationInfo o22) {
            if (o12.getLastMsgTime() == o22.getLastMsgTime()) {
                return 0;
            }
            if (o12.getLastMsgTime() > o22.getLastMsgTime()) {
                return -1;
            }
            return 1;
        }
    }

    /* renamed from: T9 */
    public final ConversationInfo m34727T9(Context context, EMMessage emMessage, String kw2, List<String> listUid) {
        String message;
        ContactPersonInfo contactPersonInfoM139874Q = null;
        if (context == null || emMessage.getBooleanAttribute(C10041z.f33584a, false) || !TextUtils.isEmpty(emMessage.getStringAttribute(C8560b.f28090a, null))) {
            return null;
        }
        String stringAttribute = emMessage.getStringAttribute("attachment", null);
        if (TextUtils.isEmpty(stringAttribute)) {
            message = null;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(stringAttribute);
                message = "[" + C8280a.m31749d(jSONObject.optInt("attachmentType"), jSONObject) + "]";
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22936H("convertMessage...", e11);
                message = "[附件]";
            }
        }
        if (emMessage.getBooleanAttribute(C8560b.f28094c, false)) {
            message = "[语音通话]";
        }
        String stringAttribute2 = emMessage.getStringAttribute("expression_id", null);
        if (!TextUtils.isEmpty(stringAttribute2)) {
            message = stringAttribute2.equals("chaoxing_1") ? "[笑]" : stringAttribute2.equals("chaoxing_2") ? "[怒]" : stringAttribute2.equals("chaoxing_3") ? "[帅]" : stringAttribute2.equals("chaoxing_4") ? "[吃惊]" : stringAttribute2.equals("chaoxing_5") ? "[哭泣]" : stringAttribute2.equals("chaoxing_6") ? "[喜欢]" : stringAttribute2.equals("chaoxing_7") ? "[糟糕]" : stringAttribute2.equals("chaoxing_8") ? "[困倦]" : stringAttribute2.equals("chaoxing_9") ? "[天啊]" : stringAttribute2.equals("chaoxing_11") ? "[怪笑]" : stringAttribute2.equals("chaoxing_12") ? "[晕厥]" : stringAttribute2.equals("chaoxing_13") ? "[求关注]" : stringAttribute2.equals("chaoxing_14") ? "[难堪]" : stringAttribute2.equals("chaoxing_15") ? "[学习]" : stringAttribute2.equals("chaoxing_16") ? "[加油]" : stringAttribute2.equals("chaoxing_17") ? "[抱歉]" : stringAttribute2.equals("chaoxing_18") ? "[感谢学习通]" : stringAttribute2.equals("chaoxing_19") ? "[感谢]" : stringAttribute2.equals("chaoxing_20") ? "[馋]" : stringAttribute2.equals("chaoxing_21") ? "[生日快乐]" : stringAttribute2.equals("chaoxing_22") ? "[亲]" : stringAttribute2.equals("chaoxing_23") ? "[撅嘴]" : stringAttribute2.equals("chaoxing_24") ? "[吃瓜]" : stringAttribute2.equals("chaoxing_25") ? "[拍手]" : stringAttribute2.equals("chaoxing_26") ? "[比心]" : "[笑脸]";
        }
        if (emMessage.getType() == EMMessage.Type.IMAGE) {
            message = "[图片]";
        } else if (emMessage.getType() == EMMessage.Type.LOCATION) {
            message = "[位置]";
        } else if (emMessage.getType() == EMMessage.Type.FILE) {
            message = "[文件]";
        } else if (emMessage.getType() != EMMessage.Type.CMD) {
            if (emMessage.getType() == EMMessage.Type.CUSTOM) {
                message = "[自定义消息]";
            } else if (emMessage.getType() == EMMessage.Type.VOICE) {
                message = "[语音]";
            } else if (emMessage.getType() == EMMessage.Type.VIDEO) {
                message = "[视频]";
            }
        }
        if (emMessage.getType() == EMMessage.Type.TXT && C26115u.m106829l(stringAttribute2)) {
            EMTextMessageBody eMTextMessageBody = (EMTextMessageBody) emMessage.getBody();
            if (!C26115u.m106829l(eMTextMessageBody.getMessage())) {
                message = eMTextMessageBody.getMessage();
            }
        }
        if (C26115u.m106829l(message) || !(C26115u.m106829l(kw2) || message.contains(kw2))) {
            return null;
        }
        ConversationInfo conversationInfo = new ConversationInfo();
        conversationInfo.setId(emMessage.getMsgId());
        conversationInfo.setContent(new SpannableString(message));
        conversationInfo.setLastMsgTime(emMessage.getMsgTime());
        String from = emMessage.getFrom();
        try {
            contactPersonInfoM139874Q = C35189c.m139842N(getContext()).m139874Q(from);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (contactPersonInfoM139874Q == null) {
            listUid.add(from);
            conversationInfo.setTitle(from);
            conversationInfo.setTitle2(from);
        } else {
            conversationInfo.setTitle(contactPersonInfoM139874Q.getShowName());
            conversationInfo.setPic(contactPersonInfoM139874Q.getPic());
        }
        return conversationInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V9 */
    public void m34710V9(List<String> listContactid) {
        if (listContactid == null || listContactid.isEmpty()) {
            return;
        }
        C24197p.m98584k(getContext()).m98591p("ChatRecordSearchResultFragment", listContactid, new C8870e());
    }

    /* renamed from: W9 */
    private void m34711W9(DatePickerDialog dialog) {
        EMConversation eMConversation;
        List<EMMessage> listSearchMsgFromDB;
        if (dialog == null) {
            return;
        }
        long jM38064d = dialog.m38064d();
        long jM38063c = dialog.m38063c();
        this.f29891t = jM38064d;
        this.f29892u = jM38063c;
        if (jM38064d == 0 && (eMConversation = this.f29888q) != null && (listSearchMsgFromDB = eMConversation.searchMsgFromDB(1L, 2, EMConversation.EMSearchDirection.DOWN)) != null && listSearchMsgFromDB.size() > 0) {
            this.f29891t = listSearchMsgFromDB.get(0).getMsgTime();
        }
        m34728U9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y9 */
    public void m34712Y9(String kw2) {
        if (this.f29889r == C10883e.f36874p0) {
            m34730Z9(kw2);
        } else {
            ArrayList arrayList = new ArrayList();
            C40496a.m164887c().m31224b(new C8869d(kw2, arrayList), f29883B).mo31205b(new C8868c(kw2, arrayList));
        }
    }

    /* renamed from: S9 */
    public final void m34726S9() {
        SearchChatPersonMessageHeader searchChatPersonMessageHeader = new SearchChatPersonMessageHeader(getContext());
        this.f29895x = searchChatPersonMessageHeader;
        searchChatPersonMessageHeader.setOnCloseClick(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatRecordSearchResultFragment.m34713n9(this.f33324a, view);
            }
        });
        this.f29895x.m77567a();
        this.f36737f.addHeaderView(this.f29895x);
    }

    /* renamed from: U9 */
    public final void m34728U9() {
        long j11 = this.f29892u;
        if (j11 > 0) {
            this.f29890s = j11;
        } else {
            this.f29890s = System.currentTimeMillis() + 10000;
        }
    }

    /* renamed from: Z9 */
    public final void m34730Z9(final String kw2) {
        C40496a.m164887c().m31224b(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.ui.u
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return ChatRecordSearchResultFragment.m34714o9(this.f33337a, kw2);
            }
        }, f29883B).mo31204a(getViewLifecycleOwner(), new C8867b(new ArrayList()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
    
        r9.f36737f.setHasMoreData(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007d, code lost:
    
        return null;
     */
    /* renamed from: aa */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<ConversationInfo> m34731aa(String kw2, long start, long end) {
        ConversationInfo conversationInfoM34727T9;
        ArrayList arrayList = new ArrayList();
        if (this.f29888q == null || this.f29893v == null) {
            return arrayList;
        }
        long msgTime = this.f29890s;
        while (true) {
            String str = kw2;
            List<EMMessage> listSearchMsgFromDB = this.f29888q.searchMsgFromDB(str, msgTime, 200, this.f29893v.getUid(), EMConversation.EMSearchDirection.UP);
            if (listSearchMsgFromDB == null || listSearchMsgFromDB.isEmpty()) {
                break;
            }
            this.f36737f.setHasMoreData(true);
            for (int size = listSearchMsgFromDB.size() - 1; size >= 0; size--) {
                EMMessage eMMessage = listSearchMsgFromDB.get(size);
                msgTime = eMMessage.getMsgTime();
                if (this.f29891t <= msgTime && msgTime <= this.f29890s && (conversationInfoM34727T9 = m34727T9(getContext(), eMMessage, str, new ArrayList())) != null) {
                    arrayList.add(conversationInfoM34727T9);
                }
            }
            if (listSearchMsgFromDB.size() < 200 || msgTime <= start) {
                break;
            }
            kw2 = str;
        }
        this.f29890s = msgTime;
        return arrayList;
    }

    /* renamed from: ba */
    public final void m34732ba() {
        SearchChatPersonMessageHeader searchChatPersonMessageHeader = this.f29895x;
        if (searchChatPersonMessageHeader == null) {
            return;
        }
        long j11 = this.f29891t;
        if (j11 <= 0) {
            long j12 = this.f29892u;
            if (j12 <= 0 && j12 <= j11) {
                searchChatPersonMessageHeader.m77567a();
                return;
            }
        }
        searchChatPersonMessageHeader.m77570d();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy年MM月dd日");
        if (C10025l.m38280m(this.f29891t, this.f29892u)) {
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd日");
            this.f29895x.setDate(simpleDateFormat.format(Long.valueOf(this.f29891t)) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + simpleDateFormat2.format(Long.valueOf(this.f29892u)));
            return;
        }
        if (C10025l.m38281n(this.f29891t, this.f29892u)) {
            SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("MM月dd日");
            this.f29895x.setDate(simpleDateFormat.format(Long.valueOf(this.f29891t)) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + simpleDateFormat3.format(Long.valueOf(this.f29892u)));
            return;
        }
        if (this.f29891t == 0) {
            this.f29895x.setDate(simpleDateFormat.format(Long.valueOf(this.f29892u)) + "之前");
            return;
        }
        if (this.f29892u == 0) {
            this.f29895x.setDate(simpleDateFormat.format(Long.valueOf(this.f29891t)) + "之后");
            return;
        }
        this.f29895x.setDate(simpleDateFormat.format(Long.valueOf(this.f29891t)) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + simpleDateFormat.format(Long.valueOf(this.f29892u)));
    }

    /* renamed from: ca */
    public final void m34733ca() {
        List<EMMessage> listSearchMsgFromDB;
        if (this.f29894w == null) {
            EMConversation eMConversation = this.f29888q;
            if (eMConversation == null || (listSearchMsgFromDB = eMConversation.searchMsgFromDB(1L, 2, EMConversation.EMSearchDirection.DOWN)) == null || listSearchMsgFromDB.size() == 0) {
                return;
            } else {
                this.f29894w = new DatePickerDialog(getContext()).m38068h(new Date(listSearchMsgFromDB.get(0).getMsgTime()), new Date()).m38067g(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.q
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ChatRecordSearchResultFragment.m34717r9(this.f33274a, view);
                    }
                });
            }
        }
        this.f29894w.show();
    }

    /* renamed from: da */
    public final void m34734da(List<ConversationInfo> list) {
        if (list == null) {
            return;
        }
        Collections.sort(list, new C8871f());
    }

    /* renamed from: ea */
    public final void m34735ea(ConversationInfo conversationInfo) {
        Intent intent = this.f29889r == C10883e.f36873p ? new Intent(getContext(), (Class<?>) CourseChatForSearchActivity.class) : new Intent(getContext(), (Class<?>) ChattingForSearchActivity.class);
        intent.putExtras(getArguments());
        intent.putExtra("kw", this.f36744m);
        intent.putExtra(C10883e.f36843a, C10883e.f36829M);
        if (this.f29888q.isGroup()) {
            intent.putExtra("imGroupName", this.f29888q.conversationId());
        } else {
            intent.putExtra("imUsername", this.f29888q.conversationId());
        }
        intent.putExtra("firstMsgTime", conversationInfo.getLastMsgTime());
        startActivity(intent);
    }

    /* renamed from: fa */
    public void m34736fa() {
        ContactPersonInfo contactPersonInfoM139874Q;
        for (ConversationInfo conversationInfo : this.f29886o) {
            if (!TextUtils.isEmpty(conversationInfo.getTitle2())) {
                try {
                    contactPersonInfoM139874Q = C35189c.m139842N(getContext()).m139874Q(conversationInfo.getTitle2());
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    contactPersonInfoM139874Q = null;
                }
                if (contactPersonInfoM139874Q != null) {
                    conversationInfo.setTitle2(null);
                    conversationInfo.setTitle(contactPersonInfoM139874Q.getShowName());
                    conversationInfo.setPic(contactPersonInfoM139874Q.getPic());
                }
            }
        }
        this.f29887p.notifyDataSetChanged();
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m34713n9(ChatRecordSearchResultFragment chatRecordSearchResultFragment, View view) {
        chatRecordSearchResultFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        chatRecordSearchResultFragment.f29891t = 0L;
        chatRecordSearchResultFragment.f29892u = 0L;
        chatRecordSearchResultFragment.f29895x.m77567a();
        chatRecordSearchResultFragment.m34729X9();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o9 */
    public static /* synthetic */ List m34714o9(ChatRecordSearchResultFragment chatRecordSearchResultFragment, String str) {
        if (C26119y.m106919e0(chatRecordSearchResultFragment.getContext())) {
            return null;
        }
        C6335d.m22919d().mo22905d("ChatRecordSearchResultFragment", chatRecordSearchResultFragment.f29891t + " =search= " + chatRecordSearchResultFragment.f29890s);
        List<ConversationInfo> listM34731aa = chatRecordSearchResultFragment.m34731aa(str, chatRecordSearchResultFragment.f29891t, chatRecordSearchResultFragment.f29890s);
        chatRecordSearchResultFragment.m34734da(listM34731aa);
        return listM34731aa;
    }

    /* renamed from: p9 */
    public static /* synthetic */ void m34715p9(ChatRecordSearchResultFragment chatRecordSearchResultFragment, View view) {
        chatRecordSearchResultFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        chatRecordSearchResultFragment.m34733ca();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: q9 */
    public static /* synthetic */ void m34716q9(ChatRecordSearchResultFragment chatRecordSearchResultFragment, View view) {
        chatRecordSearchResultFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        Intent intent = new Intent(chatRecordSearchResultFragment.f36745n, (Class<?>) ChatRecordSearchResultActivity.class);
        Bundle arguments = chatRecordSearchResultFragment.getArguments();
        arguments.putLong(f29885z, chatRecordSearchResultFragment.f29891t);
        arguments.putLong(f29882A, chatRecordSearchResultFragment.f29892u);
        intent.putExtras(arguments);
        chatRecordSearchResultFragment.startActivity(intent);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: r9 */
    public static /* synthetic */ void m34717r9(ChatRecordSearchResultFragment chatRecordSearchResultFragment, View view) {
        chatRecordSearchResultFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        chatRecordSearchResultFragment.m34711W9(chatRecordSearchResultFragment.f29894w);
        chatRecordSearchResultFragment.m34732ba();
        chatRecordSearchResultFragment.m34729X9();
        chatRecordSearchResultFragment.f29894w.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        m34728U9();
        this.f29886o.clear();
        this.f29887p.notifyDataSetChanged();
        this.f36737f.setHasMoreData(true);
        m34712Y9(keyword);
    }

    /* renamed from: X9 */
    public final void m34729X9() {
        m34728U9();
        this.f36737f.setHasMoreData(true);
        this.f29886o.clear();
        this.f29887p.notifyDataSetChanged();
        m34730Z9(this.f36744m);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null) {
            getActivity().finish();
            return;
        }
        String string = arguments.getString("conversationId");
        this.f29891t = arguments.getLong(f29885z, 0L);
        this.f29892u = arguments.getLong(f29882A, 0L);
        if (!TextUtils.isEmpty(string)) {
            this.f29888q = EMClient.getInstance().chatManager().getConversation(string);
        }
        if (this.f29888q == null) {
            getActivity().finish();
            return;
        }
        this.f36740i.setTipText(getString(C25727R.string.common_no_search_result));
        this.f29889r = arguments.getInt(C10883e.f36843a);
        C9937p c9937p = new C9937p(this.f29886o);
        this.f29887p = c9937p;
        this.f36737f.setAdapter((BaseAdapter) c9937p);
        this.f36737f.setOnItemClickListener(this);
        this.f36737f.setLoadNextPageListener(new C8866a());
        if (this.f29889r == C10883e.f36874p0) {
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) arguments.getParcelable("personInfo");
            this.f29893v = contactPersonInfo;
            if (contactPersonInfo == null) {
                getActivity().finish();
                return;
            }
            this.f36736e.f36801f.setVisibility(0);
            this.f36736e.f36801f.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatRecordSearchResultFragment.m34715p9(this.f33280a, view);
                }
            });
            this.f36736e.f36801f.setBackgroundResource(C8207R.drawable.ic_chat_search_person_sort);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f36736e.f36801f.getLayoutParams();
            if (marginLayoutParams != null) {
                marginLayoutParams.rightMargin = (int) C6514d.m23592a(getContext(), 8.0f);
            }
            if (this.f36742k == null) {
                m34726S9();
                m34732ba();
                m41443j9();
                this.f36741j.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.s
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ChatRecordSearchResultFragment.m34716q9(this.f33295a, view);
                    }
                });
            }
            this.f36736e.f36798c.setText(this.f29893v.getShowName());
            m34712Y9(null);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        ConversationInfo conversationInfo = (ConversationInfo) parent.getItemAtPosition(position);
        if (conversationInfo != null) {
            m34735ea(conversationInfo);
        }
        NBSActionInstrumentation.onItemClickExit();
    }
}
