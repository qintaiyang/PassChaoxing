package com.chaoxing.mobile.chat.viewmodel;

import af.C0139f;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.EmMessage;
import com.chaoxing.mobile.chat.bean.MessageSearchResult;
import com.chaoxing.mobile.chat.manager.C8692b2;
import com.chaoxing.mobile.chat.manager.C8698c2;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.search.ChatSearchBean;
import com.chaoxing.mobile.chat.p217ui.search.ChatSearchModelActionType;
import com.chaoxing.mobile.chat.p217ui.search.ChatSearchModelHeaderType;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p693js.C35189c;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MessageSearchViewModel extends AndroidViewModel {

    /* renamed from: f */
    public static final String f33587f = "MessageSearchViewModel";

    /* renamed from: g */
    public static Executor f33588g = C10881c.m41487g();

    /* renamed from: a */
    public Application f33589a;

    /* renamed from: b */
    public long f33590b;

    /* renamed from: c */
    public int f33591c;

    /* renamed from: d */
    public InterfaceC40497b f33592d;

    /* renamed from: e */
    public String f33593e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.viewmodel.MessageSearchViewModel$a */
    public class C10042a implements InterfaceC40499d<List<MessageSearchResult>> {

        /* renamed from: a */
        public final /* synthetic */ String f33594a;

        /* renamed from: b */
        public final /* synthetic */ long f33595b;

        /* renamed from: c */
        public final /* synthetic */ MutableLiveData f33596c;

        public C10042a(final String val$kw, final long val$time, final MutableLiveData val$messageSearchResultLiveData) {
            this.f33594a = val$kw;
            this.f33595b = val$time;
            this.f33596c = val$messageSearchResultLiveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<MessageSearchResult> messageSearchResults) {
            MessageSearchViewModel.this.f33593e = "";
            C6335d.m22919d().m23008u().mo22909i(MessageSearchViewModel.f33587f, messageSearchResults.size() + " kw = " + this.f33594a + " = onComplete = " + (System.currentTimeMillis() - this.f33595b));
            this.f33596c.postValue(messageSearchResults);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            MessageSearchViewModel.this.f33593e = "";
            C6335d.m22919d().m23008u().mo22908e(MessageSearchViewModel.f33587f, "searchMessageRecord....onError", tr2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.viewmodel.MessageSearchViewModel$b */
    public class RunnableC10043b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$kw;
        final /* synthetic */ MutableLiveData val$messageSearchResultLiveData;

        public RunnableC10043b(final String val$kw, final MutableLiveData val$messageSearchResultLiveData) {
            this.val$kw = val$kw;
            this.val$messageSearchResultLiveData = val$messageSearchResultLiveData;
        }

        @Override // java.lang.Runnable
        public void run() {
            List<EMMessage> listSearchMsgFromDB;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            MessageSearchViewModel.this.f33590b = System.currentTimeMillis() + 10000;
            MessageSearchViewModel.this.f33591c = 0;
            for (int i11 = 0; i11 < 5 && (listSearchMsgFromDB = EMClient.getInstance().chatManager().searchMsgFromDB(this.val$kw, MessageSearchViewModel.this.f33590b, 2000, (String) null, EMConversation.EMSearchDirection.UP)) != null && !listSearchMsgFromDB.isEmpty(); i11++) {
                arrayList.addAll(MessageSearchViewModel.this.m38363i(listSearchMsgFromDB, this.val$kw));
                if (listSearchMsgFromDB.size() < 2000 || MessageSearchViewModel.this.f33591c >= 1000) {
                    break;
                }
            }
            this.val$messageSearchResultLiveData.postValue(arrayList);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.viewmodel.MessageSearchViewModel$c */
    public class RunnableC10044c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$kw;
        final /* synthetic */ int val$messageCount;
        final /* synthetic */ MutableLiveData val$messageSearchResultLiveData;

        public RunnableC10044c(final String val$kw, final int val$messageCount, final MutableLiveData val$messageSearchResultLiveData) {
            this.val$kw = val$kw;
            this.val$messageCount = val$messageCount;
            this.val$messageSearchResultLiveData = val$messageSearchResultLiveData;
        }

        @Override // java.lang.Runnable
        public void run() {
            List<EMMessage> listSearchMsgFromDB;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<MessageSearchResult> arrayList = new ArrayList();
            long jCurrentTimeMillis = System.currentTimeMillis() + 10000;
            for (int i11 = 0; i11 < 5 && (listSearchMsgFromDB = EMClient.getInstance().chatManager().searchMsgFromDB(this.val$kw, jCurrentTimeMillis, 2000, (String) null, EMConversation.EMSearchDirection.UP)) != null && !listSearchMsgFromDB.isEmpty(); i11++) {
                arrayList.addAll(MessageSearchViewModel.this.m38363i(listSearchMsgFromDB, this.val$kw));
                if (listSearchMsgFromDB.size() < 2000 || this.val$messageCount >= 1000) {
                    break;
                }
            }
            C6335d.m22919d().m23008u().mo22909i(MessageSearchViewModel.f33587f, "" + arrayList.size());
            ArrayList arrayList2 = new ArrayList();
            for (MessageSearchResult messageSearchResult : arrayList) {
                if (messageSearchResult != null) {
                    ChatSearchBean chatSearchBean = new ChatSearchBean();
                    chatSearchBean.setTitle(messageSearchResult.getTitle());
                    chatSearchBean.setHeaderUrl(messageSearchResult.getPic());
                    List<EmMessage> listMsg = messageSearchResult.getListMsg();
                    boolean z11 = true;
                    if (listMsg != null) {
                        if (listMsg.size() > 1) {
                            chatSearchBean.setContent(MessageSearchViewModel.this.f33589a.getString(C8207R.string.message_tip_related_to, Integer.valueOf(listMsg.size())));
                            if (messageSearchResult.getConversationType() == 0) {
                                chatSearchBean.setActionType(ChatSearchModelActionType.CHAT_SEARCH_MODEL_TYPE_RECORD_CHAT_MULTIPLE);
                            } else {
                                chatSearchBean.setActionType(ChatSearchModelActionType.CHAT_SEARCH_MODEL_TYPE_RECORD_GROUP_CHAT_MULTIPLE);
                            }
                        } else {
                            if (messageSearchResult.getConversationType() == 0) {
                                chatSearchBean.setActionType(ChatSearchModelActionType.CHAT_SEARCH_MODEL_TYPE_RECORD_CHAT);
                            } else {
                                chatSearchBean.setActionType(ChatSearchModelActionType.CHAT_SEARCH_MODEL_TYPE_RECORD_GROUP_CHAT);
                            }
                            int conversationType = messageSearchResult.getConversationType();
                            EmMessage emMessage = messageSearchResult.getListMsg().get(0);
                            String message = ((EMTextMessageBody) emMessage.getEMMessage().getBody()).getMessage();
                            ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(MessageSearchViewModel.this.f33589a).m139874Q(emMessage.getFrom());
                            String uid = AccountManager.m97946E().m97969F().getUid();
                            if ((conversationType != 0 || TextUtils.equals(uid, emMessage.getFrom())) && contactPersonInfoM139874Q != null && !TextUtils.isEmpty(contactPersonInfoM139874Q.getShowName())) {
                                chatSearchBean.setContent(contactPersonInfoM139874Q.getShowName() + Constants.COLON_SEPARATOR + message);
                            } else {
                                chatSearchBean.setContent(message);
                            }
                        }
                    }
                    int iconType = messageSearchResult.getIconType();
                    if (iconType == 0) {
                        chatSearchBean.setHeaderUrl(ImageUrlBuilder.m98169l(messageSearchResult.getPic()).m98180k(120).m98171b());
                    } else if (iconType == 1) {
                        chatSearchBean.setHeaderUrl(MessageSearchViewModel.this.m38364j(messageSearchResult.getListPic()));
                    }
                    if (messageSearchResult.getConversationType() == 2) {
                        if (messageSearchResult.getImageResource() == C8207R.drawable.icon_class_chat) {
                            chatSearchBean.setHeaderType(ChatSearchModelHeaderType.CHAT_SEARCH_MODEL_HEADER_TYPE_CLASS_SPACE);
                        } else {
                            chatSearchBean.setHeaderType(ChatSearchModelHeaderType.CHAT_SEARCH_MODEL_HEADER_TYPE_CLASS_COURSE);
                        }
                    } else {
                        chatSearchBean.setHeaderType(ChatSearchModelHeaderType.CHAT_SEARCH_MODEL_HEADER_TYPE_URL);
                    }
                    chatSearchBean.setId(messageSearchResult.getId());
                    if (messageSearchResult.getConversationInfo() == null || messageSearchResult.getConversationInfo().getTop() <= 0) {
                        z11 = false;
                    }
                    chatSearchBean.setTop(z11);
                    arrayList2.add(chatSearchBean);
                }
            }
            this.val$messageSearchResultLiveData.postValue(arrayList2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: h */
    private ChatCourseInfo m38362h(String conversationId) {
        ConversationInfo conversationInfoFromJsonStr;
        Clazz clazzM33000i = C8698c2.m32992l(this.f33589a).m33000i(conversationId);
        if (clazzM33000i != null && clazzM33000i.course != null) {
            return C8768q1.m33739a0(clazzM33000i);
        }
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(conversationId);
        if (conversation == null || (conversationInfoFromJsonStr = ConversationInfo.fromJsonStr(conversation.getExtField())) == null) {
            return null;
        }
        return conversationInfoFromJsonStr.getChatCourseInfo();
    }

    /* renamed from: i */
    public List<MessageSearchResult> m38363i(List<EMMessage> list, String kw2) {
        String message;
        if (list == null) {
            return new ArrayList();
        }
        HashMap map = new HashMap();
        for (EMMessage eMMessage : list) {
            if (this.f33590b > eMMessage.getMsgTime()) {
                this.f33590b = eMMessage.getMsgTime() - 1;
            }
            if (TextUtils.isEmpty(eMMessage.getStringAttribute(C8560b.f28090a, null)) && TextUtils.isEmpty(eMMessage.getStringAttribute("attachment", null)) && !eMMessage.getBooleanAttribute(C8560b.f28094c, false) && TextUtils.isEmpty(eMMessage.getStringAttribute("expression_id", null)) && TextUtils.isEmpty(eMMessage.getStringAttribute("temp_video_path", null)) && eMMessage.getType() == EMMessage.Type.TXT && (message = ((EMTextMessageBody) eMMessage.getBody()).getMessage()) != null && message.contains(kw2)) {
                String strConversationId = eMMessage.conversationId();
                if (!TextUtils.isEmpty(strConversationId)) {
                    int i11 = 1;
                    this.f33591c++;
                    if (((MessageSearchResult) map.get(strConversationId)) == null) {
                        MessageSearchResult messageSearchResult = new MessageSearchResult();
                        messageSearchResult.setId(strConversationId);
                        if (eMMessage.getChatType() == EMMessage.ChatType.Chat) {
                            ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(this.f33589a).m139874Q(strConversationId);
                            if (contactPersonInfoM139874Q == null) {
                                messageSearchResult.setTitle(strConversationId);
                                messageSearchResult.setImageResource(C25727R.drawable.ic_group_head_item);
                                messageSearchResult.setIconType(2);
                            } else {
                                messageSearchResult.setTitle(contactPersonInfoM139874Q.getShowName());
                                messageSearchResult.setPic(contactPersonInfoM139874Q.getPic());
                                messageSearchResult.setIconType(0);
                            }
                            messageSearchResult.setConversationType(0);
                        } else {
                            C0139f c0139fM33295m0 = C8717g0.m33295m0(strConversationId);
                            if (c0139fM33295m0 != null) {
                                boolean zM33755k1 = C8768q1.m33755k1(c0139fM33295m0);
                                ChatCourseInfo chatCourseInfoM38362h = (C8768q1.m33765o1(c0139fM33295m0) || zM33755k1) ? m38362h(strConversationId) : null;
                                if (chatCourseInfoM38362h != null) {
                                    messageSearchResult.setTitle(chatCourseInfoM38362h.getCoursename());
                                    messageSearchResult.setChatCourseInfo(chatCourseInfoM38362h);
                                    messageSearchResult.setImageResource(zM33755k1 ? C8207R.drawable.icon_class_chat : C8207R.drawable.resource_course_logo);
                                    messageSearchResult.setIconType(2);
                                    messageSearchResult.setConversationType(2);
                                    i11 = 11;
                                } else {
                                    messageSearchResult.setTitle(C8768q1.m33733O0(this.f33589a).m33799E0(c0139fM33295m0));
                                    messageSearchResult.setListPic(C8768q1.m33733O0(this.f33589a).m33813I0(c0139fM33295m0, null));
                                    messageSearchResult.setIconType(1);
                                    messageSearchResult.setConversationType(1);
                                    if (C8768q1.m33773s1(c0139fM33295m0)) {
                                        messageSearchResult.setChatCourseInfo(m38362h(strConversationId));
                                    }
                                }
                            } else {
                                messageSearchResult.setTitle(this.f33589a.getString(C8207R.string.student_group_chat));
                                messageSearchResult.setImageResource(C8207R.drawable.ic_default_group_avatar);
                                messageSearchResult.setIconType(2);
                                messageSearchResult.setConversationType(1);
                            }
                            i11 = 2;
                        }
                        ConversationInfo conversationInfo = new ConversationInfo();
                        conversationInfo.setId(strConversationId);
                        conversationInfo.setType(i11);
                        C8692b2.m32942s(this.f33589a).m32963x(conversationInfo);
                        messageSearchResult.setConversationInfo(conversationInfo);
                        map.put(strConversationId, messageSearchResult);
                    }
                    MessageSearchResult messageSearchResult2 = (MessageSearchResult) map.get(strConversationId);
                    messageSearchResult2.getListMsg().add(new EmMessage(eMMessage));
                    if (eMMessage.getMsgTime() > messageSearchResult2.getLastMsgTime()) {
                        messageSearchResult2.setLastMsgTime(eMMessage.getMsgTime());
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList(map.values());
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: j */
    public final String m38364j(List<String> pics) {
        if (pics == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = pics.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append(",");
        }
        return sb2.toString();
    }

    /* renamed from: k */
    public LiveData<List<MessageSearchResult>> m38365k(LifecycleOwner owner, final String kw2) {
        this.f33593e = kw2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        InterfaceC40497b interfaceC40497b = this.f33592d;
        if (interfaceC40497b != null) {
            interfaceC40497b.cancel();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC40497b interfaceC40497bMo31222a = C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.viewmodel.a
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return MessageSearchViewModel.m38355a(this.f33607a, kw2);
            }
        });
        this.f33592d = interfaceC40497bMo31222a;
        interfaceC40497bMo31222a.mo31204a(owner, new C10042a(kw2, jCurrentTimeMillis, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: l */
    public LiveData<List<MessageSearchResult>> m38366l(String kw2) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        f33588g.execute(new RunnableC10043b(kw2, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: m */
    public LiveData<List<ChatSearchBean>> m38367m(String kw2) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        f33588g.execute(new RunnableC10044c(kw2, 0, mutableLiveData));
        return mutableLiveData;
    }

    public MessageSearchViewModel(@NonNull Application application) {
        super(application);
        this.f33589a = application;
    }

    /* renamed from: a */
    public static /* synthetic */ List m38355a(MessageSearchViewModel messageSearchViewModel, String str) {
        messageSearchViewModel.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(EMClient.getInstance().chatManager().getAllConversations().values());
        long jCurrentTimeMillis = System.currentTimeMillis() + 10000;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            EMConversation eMConversation = (EMConversation) it.next();
            if (!messageSearchViewModel.f33592d.isCanceled() && (TextUtils.equals(str, messageSearchViewModel.f33593e) || TextUtils.isEmpty(messageSearchViewModel.f33593e))) {
                String str2 = str;
                arrayList.addAll(messageSearchViewModel.m38363i(eMConversation.searchMsgFromDB(str2, jCurrentTimeMillis, 50, (String) null, EMConversation.EMSearchDirection.UP), str2));
                str = str2;
            } else {
                C6335d.m22919d().mo22905d(f33587f, "searchMessageRecord....return");
                return new ArrayList();
            }
        }
        return arrayList;
    }
}
