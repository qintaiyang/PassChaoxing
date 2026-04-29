package com.chaoxing.mobile.chat.manager;

import af.C0138e;
import af.C0139f;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.SparseArray;
import androidx.annotation.ColorInt;
import androidx.core.internal.view.SupportMenu;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import ax.C2815a;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.ChatMessageTip;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.MessageSpecies;
import com.chaoxing.mobile.chat.bean.ChatMsgBody;
import com.chaoxing.mobile.chat.bean.ChatMsgReply;
import com.chaoxing.mobile.chat.bean.CxAiBean;
import com.chaoxing.mobile.chat.bean.EmMessage;
import com.chaoxing.mobile.chat.bean.MessageSearchResult;
import com.chaoxing.mobile.chat.bean.TopBean;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.chat.p217ui.C9861b3;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.chat.p217ui.CourseChatActivity;
import com.chaoxing.mobile.chat.p217ui.search.ChatSearchBean;
import com.chaoxing.mobile.chat.p217ui.search.ChatSearchModelActionType;
import com.chaoxing.mobile.chat.p217ui.search.ChatSearchModelHeaderType;
import com.chaoxing.mobile.chat.util.C10013f;
import com.chaoxing.mobile.chat.util.C10014f0;
import com.chaoxing.mobile.chat.util.C10019i;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.chat.util.C10033r;
import com.chaoxing.mobile.chat.util.C10040y;
import com.chaoxing.mobile.chat.util.C10041z;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.course.persistence.p224db.ClazzCache;
import com.chaoxing.mobile.course.persistence.p224db.ClazzCacheDatabase;
import com.chaoxing.mobile.course.persistence.p224db.dao.InterfaceC11569a;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.push.C20714f;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.util.C22774j;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24200p;
import com.chaoxing.study.contacts.C24201q;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24190i;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.p294to.TMsgList;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.C26060d;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26116v;
import com.fanzhou.util.C26117w;
import com.hyphenate.chat.EMChatManager;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMImageMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import de.C32535s;
import hk.C33662k;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33966l;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import junit.framework.C35212b;
import ml.C37768e;
import nr.C38004i;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.InterfaceC0113c;
import p1063wv.C41243d;
import p514df.C32561l0;
import p514df.C32567o0;
import p514df.C32573r0;
import p514df.C32577t0;
import p514df.C32582w;
import p514df.C32584x;
import p624he.C33627c;
import p693js.C35189c;
import p951t.C40111a;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.q1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8768q1 {

    /* renamed from: E */
    public static final String f29106E = "sp_chat_group_version";

    /* renamed from: F */
    public static final String f29107F = "SSP_KEY_MARK";

    /* renamed from: G */
    public static final int f29108G = 1;

    /* renamed from: I */
    public static final int f29110I = 1000;

    /* renamed from: J */
    public static final long f29111J = 7776000000L;

    /* renamed from: K */
    public static InterfaceC11569a f29112K = null;

    /* renamed from: L */
    public static C37768e f29113L = null;

    /* renamed from: N */
    public static final int f29115N = 50;

    /* renamed from: O */
    public static final int f29116O = 30;

    /* renamed from: y */
    public static final String f29117y = "ConversationManager";

    /* renamed from: z */
    public static C8768q1 f29118z;

    /* renamed from: b */
    public Context f29120b;

    /* renamed from: c */
    public C8692b2 f29121c;

    /* renamed from: d */
    public C8698c2 f29122d;

    /* renamed from: e */
    public InterfaceC40497b f29123e;

    /* renamed from: g */
    public C8814z2 f29125g;

    /* renamed from: h */
    public C8744l2 f29126h;

    /* renamed from: i */
    public ConversationFolderManager f29127i;

    /* renamed from: l */
    public InterfaceC40497b<Boolean> f29130l;

    /* renamed from: m */
    public InterfaceC40497b<Boolean> f29131m;

    /* renamed from: n */
    public SharedPreferences f29132n;

    /* renamed from: v */
    public InterfaceC40497b f29140v;

    /* renamed from: w */
    public InterfaceC40497b f29141w;

    /* renamed from: x */
    public String f29142x;

    /* renamed from: A */
    public static Executor f29102A = C10881c.m41482b(3, 3, 9999);

    /* renamed from: B */
    public static Executor f29103B = C10881c.m41487g();

    /* renamed from: C */
    public static Executor f29104C = C10881c.m41482b(8, 16, 9999);

    /* renamed from: D */
    public static Executor f29105D = C10881c.m41487g();

    /* renamed from: H */
    public static HashSet<String> f29109H = new HashSet<>();

    /* renamed from: M */
    public static int f29114M = 100;

    /* renamed from: a */
    public ConcurrentHashMap<String, Boolean> f29119a = new ConcurrentHashMap<>();

    /* renamed from: f */
    public final List<String> f29124f = new ArrayList();

    /* renamed from: j */
    public boolean f29128j = false;

    /* renamed from: k */
    public long f29129k = 0;

    /* renamed from: o */
    public boolean f29133o = true;

    /* renamed from: p */
    public List<String> f29134p = new ArrayList();

    /* renamed from: q */
    public Handler f29135q = new k(Looper.getMainLooper());

    /* renamed from: r */
    public CopyOnWriteArrayList<String> f29136r = new CopyOnWriteArrayList<>();

    /* renamed from: s */
    public CopyOnWriteArrayList<String> f29137s = new CopyOnWriteArrayList<>();

    /* renamed from: t */
    public boolean f29138t = false;

    /* renamed from: u */
    public boolean f29139u = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$a */
    public class a extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f29143a;

        public a(final List val$listContactid) {
            this.f29143a = val$listContactid;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            C8768q1.this.f29138t = false;
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("loadUserFormWeb . onPostExecute obj is null ? ");
            sb2.append(obj == null);
            abstractC6346oM23008u.mo22909i("ConversationManager", sb2.toString());
            C8768q1.this.m33882h2(this.f29143a);
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "loadDataQueue . waitLoadData remove = " + C8768q1.this.f29136r.size());
            if (obj != null) {
                EventBus.getDefault().post(C32582w.class);
            }
            C8768q1.this.m33797D1();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$a0 */
    public class a0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$kw;
        final /* synthetic */ List val$listAttentionAll;
        final /* synthetic */ MutableLiveData val$liveData;

        public a0(final Context val$context, final String val$kw, final List val$listAttentionAll, final MutableLiveData val$liveData) {
            this.val$context = val$context;
            this.val$kw = val$kw;
            this.val$listAttentionAll = val$listAttentionAll;
            this.val$liveData = val$liveData;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z11;
            EMConversation conversation;
            NBSRunnableInstrumentation.preRunMethod(this);
            List listM33825L1 = C8768q1.this.m33825L1(this.val$context, this.val$kw, this.val$listAttentionAll);
            List<ConversationInfo> listSynchronizedList = Collections.synchronizedList(new ArrayList());
            List<ConversationInfo> listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
            C8768q1.this.m33819J2(listSynchronizedList, listSynchronizedList2, null, this.val$kw, false);
            C8768q1.this.m33918z2(listSynchronizedList2, true);
            listSynchronizedList2.addAll(C8768q1.this.m33886j0(listSynchronizedList, new ArrayList(listM33825L1)));
            C8768q1.this.m33798D2(listSynchronizedList2, this.val$kw);
            ArrayList arrayList = new ArrayList();
            for (ConversationInfo conversationInfo : listSynchronizedList2) {
                if (conversationInfo != null) {
                    ChatSearchBean chatSearchBean = new ChatSearchBean();
                    if (conversationInfo.getType() == 1) {
                        chatSearchBean.setSourceName(ChatSearchBean.SOURCE_NAME_MESSAGE);
                    } else {
                        chatSearchBean.setSourceName(ChatSearchBean.SOURCE_NAME_CONTACT);
                    }
                    C0138e emConversation = conversationInfo.getEmConversation();
                    if (conversationInfo.getType() != 21 && conversationInfo.getType() != 3 && conversationInfo.getType() != 12 && conversationInfo.getType() != 20 && conversationInfo.getType() != 33 && conversationInfo.getType() != 18) {
                        if (emConversation == null && (conversation = EMClient.getInstance().chatManager().getConversation(conversationInfo.getId())) != null) {
                            emConversation = new C0138e(conversation);
                        }
                        if (emConversation != null) {
                            if (emConversation.m687g()) {
                                C6335d.m22919d().m23008u().mo22907e("ConversationManager", "错误的类型");
                            } else {
                                conversationInfo.isSmartService();
                                chatSearchBean.setHeaderUrl(conversationInfo.getPic());
                                chatSearchBean.setActionType(ChatSearchModelActionType.CHAT_SEARCH_MODEL_TYPE_CHAT);
                            }
                        } else {
                            chatSearchBean.setHeaderUrl(conversationInfo.getPic());
                            chatSearchBean.setActionType(ChatSearchModelActionType.CHAT_SEARCH_MODEL_TYPE_USER);
                        }
                        chatSearchBean.setId(conversationInfo.getId());
                        chatSearchBean.setTitle(conversationInfo.getTitle());
                        chatSearchBean.setTimestamp(conversationInfo.getLastMsgTime());
                        if (conversationInfo.getTop() > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        chatSearchBean.setTop(z11);
                        ConversationInfo conversationInfoM33909v0 = C8768q1.this.m33909v0(conversationInfo);
                        if (conversationInfoM33909v0 != null && conversationInfoM33909v0.getContent() != null) {
                            chatSearchBean.setContent(conversationInfoM33909v0.getContent().toString());
                        }
                        arrayList.add(chatSearchBean);
                    }
                }
            }
            this.val$liveData.postValue(arrayList);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$b */
    public class b implements InterfaceC33966l<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ EMConversation f29145a;

        public b(final EMConversation val$emConversation) {
            this.f29145a = val$emConversation;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContactPersonInfo run() throws Throwable {
            return C8768q1.this.m33859X0(this.f29145a.conversationId());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$b0 */
    public class b0 implements Comparator<ContactPersonInfo> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ContactPersonInfo o12, ContactPersonInfo o22) {
            if (o12 == null && o22 == null) {
                return 0;
            }
            if (o12 == null) {
                return 1;
            }
            if (o22 == null) {
                return -1;
            }
            if (o12.getManager() == 5 && o22.getManager() != 5) {
                return -1;
            }
            if (o12.getManager() != 5 && o22.getManager() == 5) {
                return 1;
            }
            if (o12.isSmartService() && !o22.isSmartService()) {
                return -1;
            }
            if (o12.isSmartService() || !o22.isSmartService()) {
                return Integer.compare(o22.getManager(), o12.getManager());
            }
            return 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$c */
    public class c implements InterfaceC33966l<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ EMConversation f29147a;

        public c(final EMConversation val$emConversation) {
            this.f29147a = val$emConversation;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContactPersonInfo run() throws Throwable {
            return C8768q1.this.m33859X0(this.f29147a.conversationId());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$d */
    public class d implements Comparator<ContactPersonInfo> {
        public d() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ContactPersonInfo o12, ContactPersonInfo o22) {
            if (o12.getLastReadTime() != o22.getLastReadTime()) {
                if (o12.getLastReadTime() < o22.getLastReadTime()) {
                    return 1;
                }
                return -1;
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$d0 */
    public class d0 extends C10040y.c {

        /* renamed from: a */
        public final /* synthetic */ boolean f29151a;

        /* renamed from: b */
        public final /* synthetic */ C0138e f29152b;

        /* renamed from: c */
        public final /* synthetic */ List f29153c;

        /* renamed from: d */
        public final /* synthetic */ List f29154d;

        /* renamed from: e */
        public final /* synthetic */ boolean f29155e;

        /* renamed from: f */
        public final /* synthetic */ List f29156f;

        /* renamed from: g */
        public final /* synthetic */ long f29157g;

        /* renamed from: h */
        public final /* synthetic */ String f29158h;

        public d0(final boolean val$fromSearch, final C0138e val$emConversation, final List val$list_groupid, final List val$list_contactid, final boolean val$loadCourseInfoFromDB, final List val$list_conversation, final long val$start, final String val$uuid) {
            this.f29151a = val$fromSearch;
            this.f29152b = val$emConversation;
            this.f29153c = val$list_groupid;
            this.f29154d = val$list_contactid;
            this.f29155e = val$loadCourseInfoFromDB;
            this.f29156f = val$list_conversation;
            this.f29157g = val$start;
            this.f29158h = val$uuid;
        }

        @Override // com.chaoxing.mobile.chat.util.C10040y.c
        /* renamed from: a */
        public void mo33923a() {
            synchronized (this.f29156f) {
                C6335d.m22919d().m23008u().mo22909i("ConversationManager", this.f29156f.size() + " 个 = loadConversation finish time = " + (System.currentTimeMillis() - this.f29157g) + " = " + this.f29158h);
                this.f29156f.notifyAll();
            }
        }

        @Override // com.chaoxing.mobile.chat.util.C10040y.c
        /* renamed from: b */
        public void mo33924b() {
            try {
                Thread.currentThread().setName("conversation_list_loadhelper");
                ConversationInfo conversationInfoM33851U = C8768q1.this.m33851U(this.f29151a, this.f29152b, this.f29153c, this.f29154d, this.f29155e);
                if (conversationInfoM33851U != null && conversationInfoM33851U.getType() > 0) {
                    this.f29156f.add(conversationInfoM33851U);
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22903b("ConversationManager", "conversation_list_loadhelper err", e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$e */
    public class e implements Comparator<ConversationInfo> {

        /* renamed from: a */
        public final /* synthetic */ boolean f29160a;

        public e(final boolean val$fromSearch) {
            this.f29160a = val$fromSearch;
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ConversationInfo lhs, ConversationInfo rhs) throws NumberFormatException {
            if (this.f29160a && lhs.getType() != rhs.getType()) {
                if (lhs.getType() == 21) {
                    return -1;
                }
                if (rhs.getType() == 21) {
                    return 1;
                }
            }
            if (lhs.getType() == 13) {
                return -1;
            }
            if (rhs.getType() == 13) {
                return 1;
            }
            if (lhs.getType() == 26) {
                return -1;
            }
            if (rhs.getType() == 26) {
                return 1;
            }
            if (lhs.getType() == 3) {
                return -1;
            }
            if (rhs.getType() == 3) {
                return 1;
            }
            if (!this.f29160a) {
                if (lhs.getTop() != rhs.getTop()) {
                    if (lhs.getTop() < 0 && rhs.getTop() >= 0) {
                        return 1;
                    }
                    if (lhs.getTop() >= 0 && rhs.getTop() < 0) {
                        return -1;
                    }
                    if (lhs.getTop() >= 0 && rhs.getTop() >= 0 && (lhs.isMyCareMessage() || rhs.isMyCareMessage())) {
                        if (lhs.isMyCareMessage() && rhs.isMyCareMessage()) {
                            if (lhs.getLastSortTime() != rhs.getLastSortTime()) {
                                return lhs.getLastSortTime() < rhs.getLastSortTime() ? 1 : -1;
                            }
                        } else {
                            if (lhs.isMyCareMessage() && !rhs.isMyCareMessage()) {
                                return -1;
                            }
                            if (!lhs.isMyCareMessage() && rhs.isMyCareMessage()) {
                                return 1;
                            }
                        }
                    }
                    return lhs.getTop() < rhs.getTop() ? -1 : 1;
                }
                if (lhs.getTop() >= 0) {
                    TopBean topBeanM32962v = C8768q1.this.f29121c.m32962v(lhs);
                    if (topBeanM32962v == null) {
                        return 1;
                    }
                    TopBean topBeanM32962v2 = C8768q1.this.f29121c.m32962v(rhs);
                    return (topBeanM32962v2 != null && topBeanM32962v.getId() < topBeanM32962v2.getId()) ? 1 : -1;
                }
            }
            if (lhs.isMyCareMessage() || rhs.isMyCareMessage()) {
                if (lhs.isMyCareMessage() && !rhs.isMyCareMessage()) {
                    return -1;
                }
                if (!lhs.isMyCareMessage() && rhs.isMyCareMessage()) {
                    return 1;
                }
            }
            if (lhs.getLastSortTime() != rhs.getLastSortTime()) {
                return lhs.getLastSortTime() < rhs.getLastSortTime() ? 1 : -1;
            }
            if (lhs.getType() != 2 || rhs.getType() != 2) {
                return 0;
            }
            String id2 = lhs.getId();
            String id3 = rhs.getId();
            if (id2.length() >= 18 && id3.length() < 18) {
                return 1;
            }
            if (id2.length() < 18 && id3.length() >= 18) {
                return -1;
            }
            if (lhs.getId().equals(rhs.getId())) {
                return 0;
            }
            try {
                long j11 = Long.parseLong(lhs.getId());
                long j12 = Long.parseLong(rhs.getId());
                if (j11 != j12) {
                    return j11 < j12 ? 1 : -1;
                }
            } catch (Exception unused) {
            }
            return rhs.getId().compareTo(lhs.getId());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$e0 */
    public class e0 extends C10040y.c {

        /* renamed from: a */
        public final /* synthetic */ boolean f29162a;

        /* renamed from: b */
        public final /* synthetic */ C0138e f29163b;

        /* renamed from: c */
        public final /* synthetic */ List f29164c;

        /* renamed from: d */
        public final /* synthetic */ List f29165d;

        /* renamed from: e */
        public final /* synthetic */ boolean f29166e;

        /* renamed from: f */
        public final /* synthetic */ List f29167f;

        public e0(final boolean val$fromSearch, final C0138e val$emConversation, final List val$list_groupid, final List val$list_contactid, final boolean val$loadCourseInfoFromDB, final List val$list_conversation) {
            this.f29162a = val$fromSearch;
            this.f29163b = val$emConversation;
            this.f29164c = val$list_groupid;
            this.f29165d = val$list_contactid;
            this.f29166e = val$loadCourseInfoFromDB;
            this.f29167f = val$list_conversation;
        }

        @Override // com.chaoxing.mobile.chat.util.C10040y.c
        /* renamed from: a */
        public void mo33923a() {
            synchronized (this.f29167f) {
                C6335d.m22919d().m23008u().mo22905d("ConversationManager", "list_conversation.notifyAll():");
                this.f29167f.notifyAll();
            }
        }

        @Override // com.chaoxing.mobile.chat.util.C10040y.c
        /* renamed from: b */
        public void mo33924b() {
            try {
                Thread.currentThread().setName("conversation_list_loadhelper");
                ConversationInfo conversationInfoM33851U = C8768q1.this.m33851U(this.f29162a, this.f29163b, this.f29164c, this.f29165d, this.f29166e);
                if (conversationInfoM33851U != null && conversationInfoM33851U.getType() > 0) {
                    this.f29167f.add(conversationInfoM33851U);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$f */
    public class f implements Comparator<ConversationInfo> {
        public f() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ConversationInfo lhs, ConversationInfo rhs) throws NumberFormatException {
            String id2 = lhs.getId();
            String id3 = rhs.getId();
            if (id2.length() >= 18 && id3.length() < 18) {
                return 1;
            }
            if (id2.length() < 18 && id3.length() >= 18) {
                return -1;
            }
            if (!lhs.getId().equals(rhs.getId())) {
                try {
                    long j11 = Long.parseLong(lhs.getId());
                    long j12 = Long.parseLong(rhs.getId());
                    if (j11 != j12) {
                        if (j11 < j12) {
                            return 1;
                        }
                        return -1;
                    }
                } catch (Exception unused) {
                }
                return rhs.getId().compareTo(lhs.getId());
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$f0 */
    public class f0 extends C10040y.c {

        /* renamed from: a */
        public final /* synthetic */ EMConversation f29170a;

        /* renamed from: b */
        public final /* synthetic */ HashMap f29171b;

        /* renamed from: c */
        public final /* synthetic */ long f29172c;

        public f0(final EMConversation val$emConversation, final HashMap val$map, final long val$start) {
            this.f29170a = val$emConversation;
            this.f29171b = val$map;
            this.f29172c = val$start;
        }

        @Override // com.chaoxing.mobile.chat.util.C10040y.c
        /* renamed from: b */
        public void mo33924b() {
            try {
                if (!this.f29170a.isGroup()) {
                    C8768q1.this.m33863Z0(this.f29170a.conversationId());
                } else {
                    C8768q1.this.m33855W((EMGroup) this.f29171b.get(this.f29170a.conversationId()));
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22903b("ConversationManager", "loadConversationCourseCache err", e11);
            }
        }

        @Override // com.chaoxing.mobile.chat.util.C10040y.c
        /* renamed from: a */
        public void mo33923a() {
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "loadConversationCourseCache finish time = " + (System.currentTimeMillis() - this.f29172c));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$g */
    public class g implements Comparator<C0139f> {
        public g() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C0139f lhs, C0139f rhs) throws NumberFormatException {
            String strM693e = lhs.m693e();
            String strM693e2 = rhs.m693e();
            if (strM693e.length() >= 18 && strM693e2.length() < 18) {
                return 1;
            }
            if (strM693e.length() < 18 && strM693e2.length() >= 18) {
                return -1;
            }
            if (!lhs.m693e().equals(rhs.m693e())) {
                try {
                    long j11 = Long.parseLong(lhs.m693e());
                    long j12 = Long.parseLong(rhs.m693e());
                    if (j11 != j12) {
                        if (j11 < j12) {
                            return 1;
                        }
                        return -1;
                    }
                } catch (Exception unused) {
                }
                return rhs.m693e().compareTo(lhs.m693e());
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$g0 */
    public class g0 extends C10040y.c {

        /* renamed from: a */
        public final /* synthetic */ boolean f29175a;

        /* renamed from: b */
        public final /* synthetic */ C0138e f29176b;

        /* renamed from: c */
        public final /* synthetic */ List f29177c;

        /* renamed from: d */
        public final /* synthetic */ List f29178d;

        /* renamed from: e */
        public final /* synthetic */ boolean f29179e;

        /* renamed from: f */
        public final /* synthetic */ boolean f29180f;

        /* renamed from: g */
        public final /* synthetic */ boolean f29181g;

        /* renamed from: h */
        public final /* synthetic */ List f29182h;

        public g0(final boolean val$fromSearch, final C0138e val$emConversation, final List val$list_groupid, final List val$list_contactid, final boolean val$loadCourseInfoFromDB, final boolean val$noNeedLoadGroupChat, final boolean val$noNeedLoadSingleChat, final List val$list_conversation) {
            this.f29175a = val$fromSearch;
            this.f29176b = val$emConversation;
            this.f29177c = val$list_groupid;
            this.f29178d = val$list_contactid;
            this.f29179e = val$loadCourseInfoFromDB;
            this.f29180f = val$noNeedLoadGroupChat;
            this.f29181g = val$noNeedLoadSingleChat;
            this.f29182h = val$list_conversation;
        }

        @Override // com.chaoxing.mobile.chat.util.C10040y.c
        /* renamed from: a */
        public void mo33923a() {
            synchronized (this.f29182h) {
                C6335d.m22919d().m23008u().mo22905d("ConversationManager", "list_conversation.notifyAll():");
                this.f29182h.notifyAll();
            }
        }

        @Override // com.chaoxing.mobile.chat.util.C10040y.c
        /* renamed from: b */
        public void mo33924b() {
            try {
                Thread.currentThread().setName("conversation_list_loadhelper");
                ConversationInfo conversationInfoM33853V = C8768q1.this.m33853V(this.f29175a, this.f29176b, this.f29177c, this.f29178d, this.f29179e, this.f29180f, this.f29181g);
                if (conversationInfoM33853V != null && conversationInfoM33853V.getType() > 0) {
                    this.f29182h.add(conversationInfoM33853V);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$h */
    public class h implements InterfaceC40499d<Integer> {
        public h() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Integer unReadMsgCount) {
            C8768q1.this.f29128j = false;
            C8768q1.this.f29129k = System.currentTimeMillis();
            if (unReadMsgCount.intValue() > 0) {
                C6335d.m22919d().m23008u().mo22909i("ConversationManager", "loadUnReadMsgCount unReadMsgCount = " + unReadMsgCount);
            }
            EventBus.getDefault().post(new C32577t0(unReadMsgCount.intValue(), "ConversationManager"));
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C8768q1.this.f29128j = false;
            C8768q1.this.f29129k = System.currentTimeMillis();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$h0 */
    public class h0 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ C0138e f29185a;

        /* renamed from: b */
        public final /* synthetic */ List f29186b;

        /* renamed from: c */
        public final /* synthetic */ ConversationInfo f29187c;

        public h0(final C0138e val$emConversation, final List val$list_contactid, final ConversationInfo val$conversationInfo) {
            this.f29185a = val$emConversation;
            this.f29186b = val$list_contactid;
            this.f29187c = val$conversationInfo;
        }

        /* renamed from: a */
        public Void m33929a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f29187c.setContent(C8768q1.this.m33836P0(this.f29185a, this.f29186b, this.f29187c));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM33929a = m33929a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM33929a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$i */
    public class i implements InterfaceC40498c<Integer> {
        public i() {
        }

        /* renamed from: a */
        public Integer m33930a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int iM33899q0 = C8768q1.this.m33899q0();
            C8768q1 c8768q1 = C8768q1.this;
            c8768q1.m33800E1(c8768q1.f29134p);
            Integer numValueOf = Integer.valueOf(iM33899q0);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Integer doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM33930a = m33930a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM33930a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$i0 */
    public class i0 extends C26058b {
        public i0() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            EventBus.getDefault().post(new C32561l0());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$j */
    public class j implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ List f29191a;

        /* renamed from: b */
        public final /* synthetic */ boolean f29192b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC26057a f29193c;

        public j(final List val$listGroupId, final boolean val$fromAllMyGroup, final InterfaceC26057a val$listener) {
            this.f29191a = val$listGroupId;
            this.f29192b = val$fromAllMyGroup;
            this.f29193c = val$listener;
        }

        /* renamed from: a */
        public Boolean m33931a() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean z11 = false;
            int i11 = 0;
            for (String str : this.f29191a) {
                try {
                    Thread.sleep(30L);
                } catch (HyphenateException e11) {
                    e11.printStackTrace();
                    if (e11.getErrorCode() == 606 || e11.getErrorCode() == 602 || e11.getErrorCode() == 600) {
                        C6335d.m22919d().m23008u().mo22909i("ConversationManager", "loadGroupDetail error deleteConversation");
                        C8717g0.m33263a0(C8768q1.this.f29120b, str);
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                if (C8768q1.this.f29131m.isCanceled()) {
                    synchronized (C8768q1.this.f29124f) {
                        try {
                            C8768q1.this.f29124f.remove(str);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } else {
                    EMGroup eMGroupM33300o0 = C8717g0.m33300o0(str);
                    if (eMGroupM33300o0 != null) {
                        C8717g0.m33259Y(eMGroupM33300o0);
                        i11++;
                    }
                    if (i11 % 20 == 0) {
                        if (this.f29192b) {
                            EventBus.getDefault().post(new C32573r0());
                        } else {
                            EventBus.getDefault().post(new C32561l0());
                        }
                        InterfaceC26057a interfaceC26057a = this.f29193c;
                        if (interfaceC26057a != null) {
                            interfaceC26057a.onPostExecute(Boolean.TRUE);
                        }
                    }
                    synchronized (C8768q1.this.f29124f) {
                        try {
                            C8768q1.this.f29124f.remove(str);
                        } finally {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                }
            }
            if (i11 > 0) {
                z11 = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM33931a = m33931a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM33931a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$j0 */
    public class j0 extends C2815a<TMsg<UserProfile>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$k */
    public class k extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public k(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1) {
                C8768q1.this.m33837P1();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$l */
    public class l implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ boolean f29195a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC26057a f29196b;

        public l(final boolean val$fromAllMyGroup, final InterfaceC26057a val$listener) {
            this.f29195a = val$fromAllMyGroup;
            this.f29196b = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean value) {
            if (value.booleanValue()) {
                if (this.f29195a) {
                    EventBus.getDefault().post(new C32573r0());
                } else {
                    EventBus.getDefault().post(new C32561l0());
                }
                InterfaceC26057a interfaceC26057a = this.f29196b;
                if (interfaceC26057a != null) {
                    interfaceC26057a.onPostExecute(value);
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$m */
    public class m implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0113c f29198a;

        public m(final InterfaceC0113c val$listener) {
            this.f29198a = val$listener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "muteAllUser onFailure t= " + t11.toString());
            InterfaceC0113c interfaceC0113c = this.f29198a;
            if (interfaceC0113c != null) {
                interfaceC0113c.mo575a(-100, t11.getMessage());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            int result;
            String errorMsg;
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "muteChatGroup onResponse");
            if (response != null && response.m160413a() != null) {
                TData<String> tDataM160413a = response.m160413a();
                if (tDataM160413a.getResult() == 1) {
                    InterfaceC0113c interfaceC0113c = this.f29198a;
                    if (interfaceC0113c != null) {
                        interfaceC0113c.onSuccess(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                result = tDataM160413a.getResult();
                errorMsg = tDataM160413a.getErrorMsg();
            } else {
                result = -100;
                errorMsg = "操作失败,请稍候重试";
            }
            InterfaceC0113c interfaceC0113c2 = this.f29198a;
            if (interfaceC0113c2 != null) {
                interfaceC0113c2.mo575a(result, errorMsg);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$n */
    public class n implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f29200a;

        public n(final InterfaceC26057a val$listener) {
            this.f29200a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            InterfaceC26057a interfaceC26057a = this.f29200a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(aBoolean);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC26057a interfaceC26057a = this.f29200a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$o */
    public class o implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f29202a;

        /* renamed from: b */
        public final /* synthetic */ String f29203b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.q1$o$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ C39533e0 val$response;

            public a(final C39533e0 val$response) {
                this.val$response = val$response;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6518a.m23606k(C6759c.m24570a(), ((TData) this.val$response.m160413a()).getErrorMsg()).m23623s();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public o(final String val$groupId, final String val$detail) {
            this.f29202a = val$groupId;
            this.f29203b = val$detail;
        }

        /* renamed from: a */
        public Boolean m33934a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                EMGroup eMGroupM33298n0 = C8717g0.m33298n0(this.f29202a);
                if (eMGroupM33298n0 == null) {
                    Boolean bool = Boolean.FALSE;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return bool;
                }
                C39533e0<TData<String>> c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168541D(this.f29202a, eMGroupM33298n0.getGroupName(), this.f29203b, eMGroupM33298n0.getMaxUserCount() + "").execute();
                if (c39533e0Execute != null && c39533e0Execute.m160413a() != null && c39533e0Execute.m160413a().getResult() == 1) {
                    C8717g0.m33259Y(C8717g0.m33300o0(this.f29202a));
                    Boolean bool2 = Boolean.TRUE;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return bool2;
                }
                if (c39533e0Execute != null && c39533e0Execute.m160413a() != null && c39533e0Execute.m160413a().getResult() == 0 && !TextUtils.isEmpty(c39533e0Execute.m160413a().getErrorMsg())) {
                    C8768q1.this.f29135q.post(new a(c39533e0Execute));
                }
                Boolean bool3 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool3;
            } catch (HyphenateException | IOException e11) {
                e11.printStackTrace();
                Boolean bool4 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool4;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM33934a = m33934a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM33934a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$p */
    public class p implements InterfaceC40499d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f29205a;

        public p(final InterfaceC26057a val$listener) {
            this.f29205a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object obj) {
            if (obj instanceof List) {
                List<ContactPersonInfo> list = (List) obj;
                if (!list.isEmpty()) {
                    C8768q1.this.m33841Q1(list, this.f29205a);
                    return;
                }
            }
            InterfaceC26057a interfaceC26057a = this.f29205a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$q */
    public class q implements InterfaceC40499d {

        /* renamed from: a */
        public final /* synthetic */ List f29207a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC26057a f29208b;

        public q(final List val$contacts, final InterfaceC26057a val$listener) {
            this.f29207a = val$contacts;
            this.f29208b = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object obj) {
            if (obj == null) {
                return;
            }
            TMsgList tMsgList = (TMsgList) obj;
            List<ContactPersonInfo> msg = tMsgList.getMsg();
            ArrayList arrayList = new ArrayList();
            if (tMsgList.getResult() == 1 && msg != null) {
                for (ContactPersonInfo contactPersonInfo : msg) {
                    if (contactPersonInfo.getStatus() == 1) {
                        String uid = AccountManager.m97946E().m97969F().getUid();
                        int i11 = 0;
                        while (true) {
                            if (i11 < this.f29207a.size()) {
                                ContactPersonInfo contactPersonInfo2 = (ContactPersonInfo) this.f29207a.get(i11);
                                if (!TextUtils.isEmpty(contactPersonInfo2.getPhone()) && C26117w.m106852d(contactPersonInfo2.getPhone(), contactPersonInfo.getPhone())) {
                                    this.f29207a.remove(i11);
                                    if (!contactPersonInfo.getUid().equals(uid)) {
                                        ConversationInfo conversationInfoM33880h0 = C8768q1.this.m33880h0(contactPersonInfo);
                                        conversationInfoM33880h0.setType(17);
                                        conversationInfoM33880h0.setContent(new SpannableString(C8768q1.this.f29120b.getString(C8207R.string.message_phone_contact) + contactPersonInfo2.getName()));
                                        arrayList.add(conversationInfoM33880h0);
                                        break;
                                    }
                                }
                                i11++;
                            }
                        }
                    }
                }
            }
            InterfaceC26057a interfaceC26057a = this.f29208b;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(arrayList);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$r */
    public class r implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$kw;
        final /* synthetic */ MutableLiveData val$liveData;
        final /* synthetic */ boolean val$withOutCouseChat;

        public r(final boolean val$withOutCouseChat, final String val$kw, final MutableLiveData val$liveData) {
            this.val$withOutCouseChat = val$withOutCouseChat;
            this.val$kw = val$kw;
            this.val$liveData = val$liveData;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<C0139f> listM33451b = C8724h2.m33450d().m33451b();
            if (this.val$withOutCouseChat) {
                C8768q1.this.m33879g2(listM33451b);
            }
            C8768q1.this.m33875f0(C8768q1.this.m33902r2(listM33451b, this.val$kw), this.val$liveData);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$s */
    public class s implements InterfaceC40498c<Object> {
        public s() {
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                EMClient.getInstance().groupManager().getJoinedGroupsFromServer();
                EMClient.getInstance().groupManager().loadAllGroups();
                C8724h2.m33450d().m33454f();
                C6335d.m22919d().m23008u().mo22909i("ConversationManager", "updateJoinedGroupsFromServer size... = ");
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22907e("ConversationManager", "update getJoinedGroupsFromServer e = " + e11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$t */
    public class t implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ MutableLiveData val$liveData;
        final /* synthetic */ boolean val$loadFromServer;
        final /* synthetic */ boolean val$withOutCouseChat;

        public t(final boolean val$loadFromServer, final boolean val$withOutCouseChat, final MutableLiveData val$liveData) {
            this.val$loadFromServer = val$loadFromServer;
            this.val$withOutCouseChat = val$withOutCouseChat;
            this.val$liveData = val$liveData;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$loadFromServer || C8768q1.this.f29133o) {
                C8768q1.this.f29133o = false;
                C8768q1.this.m33829M2();
            }
            List<C0139f> listM33451b = C8724h2.m33450d().m33451b();
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "convertGroupList execute size... = " + listM33451b.size());
            if (this.val$withOutCouseChat) {
                C8768q1.this.m33879g2(listM33451b);
            }
            C8768q1.this.m33875f0(listM33451b, this.val$liveData);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$u */
    public class u extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f29211a;

        /* renamed from: b */
        public final /* synthetic */ List f29212b;

        /* renamed from: c */
        public final /* synthetic */ List f29213c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.q1$u$a */
        public class a extends C26058b {
            public a() {
            }

            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) {
                u uVar = u.this;
                if (uVar.f29211a != null) {
                    List listM33877g0 = C8768q1.this.m33877g0(uVar.f29212b, null, uVar.f29213c);
                    AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("convertGroupList...2 = ");
                    sb2.append(listM33877g0 == null ? 0 : listM33877g0.size());
                    abstractC6346oM23008u.mo22909i("ConversationManager", sb2.toString());
                    u.this.f29211a.postValue(listM33877g0);
                }
            }
        }

        public u(final MutableLiveData val$liveData, final List val$listGroup, final List val$listPerson) {
            this.f29211a = val$liveData;
            this.f29212b = val$listGroup;
            this.f29213c = val$listPerson;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (this.f29211a != null) {
                ArrayList arrayList = new ArrayList();
                this.f29211a.postValue(C8768q1.this.m33877g0(this.f29212b, null, arrayList));
                C8768q1.this.m33822K1(arrayList, true, new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$v */
    public class v extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f29216a;

        /* renamed from: b */
        public final /* synthetic */ boolean f29217b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC26057a f29218c;

        public v(final List val$list_contactid, final boolean val$fromAllMyGroup, final InterfaceC26057a val$listener) {
            this.f29216a = val$list_contactid;
            this.f29217b = val$fromAllMyGroup;
            this.f29218c = val$listener;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            for (String str : this.f29216a) {
                if (C24201q.m98625c().m98629e(str) != null) {
                    i11++;
                } else if (!TextUtils.isEmpty(str)) {
                    arrayList.add(str);
                }
            }
            if (i11 > 0) {
                if (this.f29217b) {
                    EventBus.getDefault().post(new C32584x());
                } else {
                    EventBus.getDefault().post(new C32582w());
                }
                InterfaceC26057a interfaceC26057a = this.f29218c;
                if (interfaceC26057a != null) {
                    interfaceC26057a.onPostExecute(obj);
                }
            }
            if (C33960f.m137136l(C8768q1.this.f29120b)) {
                C8768q1.this.m33847S1(arrayList, this.f29217b, this.f29218c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$w */
    public class w extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f29220a;

        /* renamed from: b */
        public final /* synthetic */ List f29221b;

        /* renamed from: c */
        public final /* synthetic */ List f29222c;

        public w(final MutableLiveData val$liveData, final List val$listGroup, final List val$listPerson) {
            this.f29220a = val$liveData;
            this.f29221b = val$listGroup;
            this.f29222c = val$listPerson;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (this.f29220a != null) {
                List listM33877g0 = C8768q1.this.m33877g0(this.f29221b, null, this.f29222c);
                AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("convertGroupList...3 = ");
                sb2.append(listM33877g0 == null ? 0 : listM33877g0.size());
                abstractC6346oM23008u.mo22909i("ConversationManager", sb2.toString());
                this.f29220a.postValue(listM33877g0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$x */
    public class x extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ boolean f29224a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC26057a f29225b;

        public x(final boolean val$fromAllMyGroup, final InterfaceC26057a val$listener) {
            this.f29224a = val$fromAllMyGroup;
            this.f29225b = val$listener;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj == null) {
                return;
            }
            if (this.f29224a) {
                EventBus.getDefault().post(new C32584x());
            } else {
                EventBus.getDefault().post(new C32582w());
            }
            InterfaceC26057a interfaceC26057a = this.f29225b;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(obj);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$y */
    public class y implements InterfaceC40498c<Void> {
        public y() {
        }

        /* renamed from: a */
        public Void m33935a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                List listSynchronizedList = Collections.synchronizedList(new ArrayList());
                List<C0138e> listM38244d = C10019i.m38244d();
                if (listM38244d == null) {
                    listM38244d = new ArrayList<>();
                }
                if (listM38244d.isEmpty()) {
                    EMClient.getInstance().chatManager().loadAllConversations();
                    listM38244d = C10019i.m38244d();
                }
                if (listM38244d != null && listM38244d.size() > 0) {
                    for (C0138e c0138e : listM38244d) {
                        if (c0138e.m687g()) {
                            C0139f c0139fM33295m0 = C8717g0.m33295m0(c0138e.m681a());
                            if (c0139fM33295m0 != null) {
                                C8768q1.this.m33796D0(c0139fM33295m0, listSynchronizedList);
                            }
                        } else if (!listSynchronizedList.contains(c0138e.m681a())) {
                            listSynchronizedList.add(c0138e.m681a());
                        }
                    }
                    if (listSynchronizedList != null && listSynchronizedList.size() > 0) {
                        C8768q1.this.m33814I1(listSynchronizedList);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM33935a = m33935a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM33935a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$z */
    public class z implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$kw;
        final /* synthetic */ MutableLiveData val$liveData;

        public z(final String val$kw, final MutableLiveData val$liveData) {
            this.val$kw = val$kw;
            this.val$liveData = val$liveData;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11;
            ConversationInfo conversationInfoFromJsonStr;
            EMConversation conversation;
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ConversationInfo> listSynchronizedList = Collections.synchronizedList(new ArrayList());
            List<ConversationInfo> listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
            C8768q1.this.m33819J2(listSynchronizedList, null, listSynchronizedList2, this.val$kw, false);
            C8768q1.this.m33918z2(listSynchronizedList2, true);
            ArrayList arrayList = new ArrayList();
            for (ConversationInfo conversationInfo : listSynchronizedList2) {
                if (conversationInfo != null) {
                    ChatSearchBean chatSearchBean = new ChatSearchBean();
                    chatSearchBean.setSourceName(ChatSearchBean.SOURCE_NAME_MESSAGE);
                    C0138e emConversation = conversationInfo.getEmConversation();
                    if (conversationInfo.getType() != 21 && conversationInfo.getType() != 3 && conversationInfo.getType() != 12 && conversationInfo.getType() != 20 && conversationInfo.getType() != 33 && conversationInfo.getType() != 18) {
                        if (emConversation == null && (conversation = EMClient.getInstance().chatManager().getConversation(conversationInfo.getId())) != null) {
                            emConversation = new C0138e(conversation);
                        }
                        boolean z11 = false;
                        if (emConversation != null) {
                            if (emConversation.m687g()) {
                                C0139f c0139fM33295m0 = C8717g0.m33295m0(conversationInfo.getId());
                                if (c0139fM33295m0 == null) {
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return;
                                }
                                chatSearchBean.setHeaderType(ChatSearchModelHeaderType.CHAT_SEARCH_MODEL_HEADER_TYPE_URL);
                                chatSearchBean.setActionType(ChatSearchModelActionType.CHAT_SEARCH_MODEL_TYPE_GROUP_CHAT);
                                if (conversationInfo.getType() == 11) {
                                    boolean zM33755k1 = C8768q1.m33755k1(c0139fM33295m0);
                                    ChatCourseInfo chatCourseInfoM32999h = C8768q1.this.f29122d.m32999h(c0139fM33295m0.m693e());
                                    if (chatCourseInfoM32999h == null && (chatCourseInfoM32999h = C8768q1.this.m33913y0(c0139fM33295m0)) == null && (conversationInfoFromJsonStr = ConversationInfo.fromJsonStr(emConversation.m683c())) != null) {
                                        chatCourseInfoM32999h = conversationInfoFromJsonStr.getChatCourseInfo();
                                    }
                                    if (chatCourseInfoM32999h != null) {
                                        if (zM33755k1 && !C8717g0.m33258X0(c0139fM33295m0)) {
                                            conversationInfo.setTitle(c0139fM33295m0.m694f());
                                        } else {
                                            conversationInfo.setTitle(chatCourseInfoM32999h.coursename);
                                        }
                                        if (chatCourseInfoM32999h.isTeacher() && !TextUtils.isEmpty(chatCourseInfoM32999h.getClazzName())) {
                                            conversationInfo.setContent(new SpannableString(chatCourseInfoM32999h.getClazzName()));
                                        }
                                    } else {
                                        conversationInfo.setTitle(C8768q1.this.m33799E0(c0139fM33295m0));
                                    }
                                    if (zM33755k1) {
                                        i11 = C8207R.drawable.icon_class_chat;
                                        chatSearchBean.setHeaderType(ChatSearchModelHeaderType.CHAT_SEARCH_MODEL_HEADER_TYPE_CLASS_SPACE);
                                    } else {
                                        chatSearchBean.setHeaderType(ChatSearchModelHeaderType.CHAT_SEARCH_MODEL_HEADER_TYPE_CLASS_COURSE);
                                        i11 = C8207R.drawable.resource_course_logo;
                                        String title = conversationInfo.getTitle();
                                        if (!TextUtils.isEmpty(title) && title.length() > 4) {
                                            title = title.substring(0, 4);
                                        }
                                        new C9861b3(C8768q1.this.f29120b, title);
                                    }
                                    conversationInfo.setImageResourse(i11);
                                } else if (conversationInfo.getType() == 2) {
                                    List<String> listM33813I0 = C8768q1.this.m33813I0(c0139fM33295m0, new ArrayList());
                                    conversationInfo.setTitle(C8768q1.this.m33799E0(c0139fM33295m0));
                                    chatSearchBean.setHeaderUrl(C8768q1.this.m33791B1(listM33813I0));
                                }
                            } else {
                                C6335d.m22919d().m23008u().mo22907e("ConversationManager", "错误的类型 single");
                            }
                        } else {
                            C6335d.m22919d().m23008u().mo22907e("ConversationManager", "错误的类型 group  null");
                        }
                        chatSearchBean.setId(conversationInfo.getId());
                        chatSearchBean.setTitle(conversationInfo.getTitle());
                        chatSearchBean.setTimestamp(conversationInfo.getLastMsgTime());
                        if (conversationInfo.getTop() > 0) {
                            z11 = true;
                        }
                        chatSearchBean.setTop(z11);
                        ConversationInfo conversationInfoM33909v0 = C8768q1.this.m33909v0(conversationInfo);
                        if (conversationInfoM33909v0 != null && conversationInfoM33909v0.getContent() != null) {
                            chatSearchBean.setContent(conversationInfoM33909v0.getContent().toString());
                        }
                        arrayList.add(chatSearchBean);
                        C6335d.m22919d().m23008u().mo22907e("ConversationManager", chatSearchBean.toString());
                    }
                }
            }
            this.val$liveData.postValue(arrayList);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: E2 */
    public static UserProfile m33727E2(Context mContext, String uid, boolean insertDB) {
        try {
            if (TextUtils.isEmpty(AccountManager.m97946E().m97969F().getPuid())) {
                return null;
            }
            return (UserProfile) ((TMsg) C41243d.m166798a().m107936s(C33627c.m135959g(C21883s.m86684Fd(uid, AccountManager.m97946E().m97969F().getPuid(), null)), new j0().m2969g())).getMsg();
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e("ConversationManager", "syncGetUserFromUid error", e11);
            return null;
        }
    }

    /* renamed from: U0 */
    public static ChatMsgReply m33734U0(EMMessage emMessage, Attachment attachment) {
        if (emMessage == null) {
            return null;
        }
        boolean z11 = emMessage.getChatType() == EMMessage.ChatType.GroupChat;
        String strConversationId = emMessage.conversationId();
        ChatMsgReply chatMsgReply = new ChatMsgReply();
        chatMsgReply.setUid(emMessage.getFrom());
        ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(null).m139874Q(emMessage.getFrom());
        if (contactPersonInfoM139874Q != null) {
            chatMsgReply.setName(contactPersonInfoM139874Q.getShowName());
        }
        chatMsgReply.setTimestamp(emMessage.getMsgTime());
        chatMsgReply.setMessageId(emMessage.getMsgId());
        chatMsgReply.setMessageFrom(emMessage.getFrom());
        chatMsgReply.setMessageTo(emMessage.getTo());
        chatMsgReply.setGroup(z11);
        chatMsgReply.setJump_flag("msgType" + emMessage.getMsgId());
        if (z11) {
            chatMsgReply.setMessageGroupId(strConversationId);
        }
        ChatMsgBody chatMsgBody = new ChatMsgBody();
        String strM31747b = attachment != null ? C8280a.m31747b(attachment) : "";
        if (TextUtils.isEmpty(strM31747b)) {
            strM31747b = m33732N0().m33843R0(emMessage, new ArrayList(), false).toString();
        }
        chatMsgBody.setContent(strM31747b);
        if (emMessage.getType() == EMMessage.Type.IMAGE) {
            EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) emMessage.getBody();
            if (eMImageMessageBody != null) {
                chatMsgBody.setRemotePath(eMImageMessageBody.getRemoteUrl());
            }
        } else if (emMessage.getType() == EMMessage.Type.TXT && TextUtils.isEmpty(emMessage.getStringAttribute("attachment", null))) {
            chatMsgBody.setText(true);
        }
        chatMsgReply.setBody(chatMsgBody);
        return chatMsgReply;
    }

    /* renamed from: f2 */
    public static void m33749f2() {
        f29118z = null;
    }

    /* renamed from: k1 */
    public static boolean m33755k1(C0139f emGroup) {
        if (emGroup == null) {
            return false;
        }
        String strM691c = emGroup.m691c();
        return !TextUtils.isEmpty(strM691c) && "104".equals(C22774j.m91361b(strM691c, "groupType"));
    }

    /* renamed from: m0 */
    public static String m33759m0(ContactPersonInfo person) {
        return m33762n0(person, false);
    }

    /* renamed from: m1 */
    public static boolean m33760m1(C0139f emGroup) {
        if (emGroup == null) {
            return false;
        }
        String strM691c = emGroup.m691c();
        return !TextUtils.isEmpty(strM691c) && "103".equals(C22774j.m91361b(strM691c, "groupType"));
    }

    /* renamed from: o1 */
    public static boolean m33765o1(C0139f emGroup) {
        if (emGroup == null) {
            return false;
        }
        String strM691c = emGroup.m691c();
        return !TextUtils.isEmpty(strM691c) && "101".equals(C22774j.m91361b(strM691c, "groupType"));
    }

    /* renamed from: q1 */
    public static boolean m33769q1(C0139f emGroup) {
        if (emGroup == null) {
            return false;
        }
        String strM691c = emGroup.m691c();
        return !TextUtils.isEmpty(strM691c) && "102".equals(C22774j.m91361b(strM691c, "groupType"));
    }

    /* renamed from: s1 */
    public static boolean m33773s1(C0139f emGroup) {
        if (emGroup == null) {
            return false;
        }
        String strM691c = emGroup.m691c();
        return !TextUtils.isEmpty(strM691c) && "105".equals(C22774j.m91361b(strM691c, "groupType"));
    }

    /* renamed from: D1 */
    public final synchronized void m33797D1() {
        try {
            if (!this.f29138t && this.f29136r.size() > 0) {
                this.f29138t = true;
                C6335d.m22919d().m23008u().mo22909i("ConversationManager", "loadDataQueue...");
                final List listSynchronizedList = Collections.synchronizedList(new ArrayList());
                Iterator<String> it = this.f29136r.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (!TextUtils.isEmpty(next)) {
                        listSynchronizedList.add(next);
                    }
                    if (listSynchronizedList.size() >= f29114M) {
                        break;
                    }
                }
                if (listSynchronizedList == null || listSynchronizedList.size() <= 0) {
                    this.f29138t = false;
                } else {
                    C6335d.m22919d().m23008u().mo22909i("ConversationManager", "loadDataQueue . waitLoadData  = " + this.f29136r.size() + " listContactid  = " + listSynchronizedList.size());
                    C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.l1
                        @Override // p985ud.InterfaceC40498c
                        public final Object doInBackground() {
                            return C8768q1.m33743c(this.f28956a, listSynchronizedList);
                        }
                    }).execute();
                }
            }
        } finally {
        }
    }

    /* renamed from: E0 */
    public String m33799E0(C0139f emGroup) {
        return m33802F0(emGroup, false);
    }

    /* renamed from: E1 */
    public final void m33800E1(final List<String> listGroupId) {
        m33803F1(listGroupId, false);
    }

    /* renamed from: F1 */
    public final void m33803F1(final List<String> listGroupId, boolean fromAllMyGroup) {
        m33807G1(listGroupId, fromAllMyGroup, null);
    }

    /* renamed from: G2 */
    public void m33808G2(final List<ConversationInfo> list_conversation, String kw2) {
        m33811H2(list_conversation, kw2, true, "");
    }

    /* renamed from: H2 */
    public void m33811H2(final List<ConversationInfo> list_conversation, String kw2, boolean loadCourseInfoFromDB, String uuid) {
        m33823K2(false, list_conversation, kw2, loadCourseInfoFromDB, uuid);
    }

    /* renamed from: I0 */
    public List<String> m33813I0(C0139f emGroup, List<String> list_contactid) {
        return m33817J0(emGroup, list_contactid, false);
    }

    /* renamed from: I1 */
    public final void m33814I1(final List<String> list_contactid) {
        m33818J1(list_contactid, false);
    }

    /* renamed from: J1 */
    public final void m33818J1(final List<String> listContactid, final boolean fromAllMyGroup) {
        m33822K1(listContactid, fromAllMyGroup, null);
    }

    /* renamed from: K */
    public synchronized void m33820K(String uid) {
        try {
            if (TextUtils.isEmpty(uid)) {
                return;
            }
            if (this.f29137s == null) {
                this.f29137s = new CopyOnWriteArrayList<>();
            }
            if (this.f29136r == null) {
                this.f29136r = new CopyOnWriteArrayList<>();
            }
            boolean zContains = this.f29137s.contains(String.valueOf(uid));
            boolean zContains2 = this.f29136r.contains(String.valueOf(uid));
            if (!zContains && !zContains2) {
                this.f29137s.add(String.valueOf(uid));
            }
            m33856W0();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: Q0 */
    public Spannable m33840Q0(EMMessage emMessage, List<String> list_contactid) {
        return m33843R0(emMessage, list_contactid, true);
    }

    /* renamed from: Q1 */
    public void m33841Q1(final List<ContactPersonInfo> contacts, final InterfaceC26057a listener) {
        String strM87145l9 = C21883s.m87145l9(1);
        HashMap map = new HashMap();
        if (contacts == null || contacts.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (ContactPersonInfo contactPersonInfo : contacts) {
            try {
                if (!TextUtils.isEmpty(contactPersonInfo.getPhone())) {
                    jSONArray.put(Long.parseLong(contactPersonInfo.getPhone()));
                }
            } catch (NumberFormatException e11) {
                e11.printStackTrace();
            }
        }
        if (jSONArray.length() == 0) {
            return;
        }
        map.put("phones", jSONArray.toString());
        new C26060d(this.f29120b, strM87145l9, map, ContactPersonInfo.class, null).m106471f(new q(contacts, listener));
    }

    /* renamed from: R0 */
    public Spannable m33843R0(EMMessage emMessage, List<String> list_contactid, boolean withName) {
        return m33846S0(emMessage, list_contactid, withName, false);
    }

    /* renamed from: R1 */
    public final void m33844R1(List<String> listContactid, final boolean fromAllMyGroup) {
        m33847S1(listContactid, fromAllMyGroup, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ea  */
    /* renamed from: S0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Spannable m33846S0(EMMessage emMessage, List<String> list_contactid, boolean withName, boolean syncGetName) {
        JSONObject jSONObjectAttribute;
        String message;
        boolean z11;
        boolean z12;
        Object obj;
        ContactPersonInfo contactPersonInfoM98629e;
        if (emMessage == null || C10041z.m38348c(emMessage)) {
            return null;
        }
        if (list_contactid == null) {
            list_contactid = new ArrayList<>();
        }
        String stringAttribute = emMessage.getStringAttribute(C8560b.f28090a, null);
        String strM33759m0 = "";
        if (emMessage.getBooleanAttribute(C8560b.f28094c, false)) {
            message = "[" + C6759c.m24571b(C8207R.string.attach_voice_call) + "]";
        } else {
            if (!TextUtils.isEmpty(stringAttribute)) {
                ChatMessageTip chatMessageTip = (ChatMessageTip) C10033r.m38320g().m38326i(stringAttribute, ChatMessageTip.class, new i0());
                message = chatMessageTip == null ? "" : chatMessageTip.getShowMsg(this.f29120b, true);
                z11 = true;
                z12 = false;
                if (withName && emMessage.getChatType() == EMMessage.ChatType.GroupChat && !z11) {
                    String from = emMessage.getFrom();
                    contactPersonInfoM98629e = C24201q.m98625c().m98629e(from);
                    if (contactPersonInfoM98629e == null) {
                        strM33759m0 = m33759m0(contactPersonInfoM98629e);
                    } else if (syncGetName) {
                        if (C35189c.m139842N(this.f29120b).m139874Q(from) == null) {
                            UserProfile userProfileM33727E2 = m33727E2(this.f29120b, emMessage.getFrom(), true);
                            if (userProfileM33727E2 != null) {
                                strM33759m0 = userProfileM33727E2.getName();
                            }
                        } else {
                            strM33759m0 = m33759m0(contactPersonInfoM98629e);
                        }
                    }
                    if (TextUtils.isEmpty(strM33759m0)) {
                        message = strM33759m0 + Constants.COLON_SEPARATOR + ((Object) message);
                    } else {
                        if (!"course_user_id".equals(from)) {
                            message = from + Constants.COLON_SEPARATOR + ((Object) message);
                            if (!list_contactid.contains(from)) {
                                list_contactid.add(from);
                            }
                        }
                        m33820K(from);
                    }
                }
                if (message == null) {
                    return null;
                }
                if (!z12) {
                    return (z11 && (message instanceof String)) ? C10014f0.m38226e((String) message) : new SpannableString(message);
                }
                if ((message instanceof String) && message.length() > 90 && withName) {
                    message = ((String) message).substring(0, 90);
                }
                return new SpannableString(message);
            }
            int i11 = c0.f29149a[emMessage.getType().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    message = emMessage.getLongAttribute("gifFileSize", 0L) > 0 ? this.f29120b.getString(C8207R.string.gif_photo) : this.f29120b.getString(C8207R.string.pcenter_replyme_photo);
                } else if (i11 != 3) {
                    message = i11 != 4 ? null : "[文件]";
                } else {
                    message = emMessage.getStringAttribute("voiceToText", null);
                    if (message == null) {
                        message = this.f29120b.getString(C8207R.string.pcenter_replyme_voice);
                    }
                }
            } else if (TextUtils.isEmpty(emMessage.getStringAttribute("temp_video_path", null))) {
                try {
                    jSONObjectAttribute = emMessage.getJSONObjectAttribute("attachment");
                } catch (HyphenateException unused) {
                    jSONObjectAttribute = null;
                }
                EMTextMessageBody eMTextMessageBody = (EMTextMessageBody) emMessage.getBody();
                if (jSONObjectAttribute == null || jSONObjectAttribute.length() == 0) {
                    if (eMTextMessageBody != null) {
                        message = eMTextMessageBody.getMessage();
                        try {
                            Map<String, Object> mapExt = emMessage.ext();
                            if (mapExt != null && (obj = mapExt.get(C8683a.f28430c)) != null) {
                                CxAiBean cxAiBean = (CxAiBean) C41243d.m166798a().m107935r(obj.toString(), CxAiBean.class);
                                String content = cxAiBean.getChoices().get(cxAiBean.getChoices().size() - 1).getMessage().getContent();
                                if (!TextUtils.isEmpty(content)) {
                                    message = content;
                                }
                            }
                        } catch (Exception unused2) {
                        }
                    } else {
                        message = "";
                    }
                    z11 = false;
                    z12 = true;
                    if (withName) {
                        String from2 = emMessage.getFrom();
                        contactPersonInfoM98629e = C24201q.m98625c().m98629e(from2);
                        if (contactPersonInfoM98629e == null) {
                        }
                        if (TextUtils.isEmpty(strM33759m0)) {
                        }
                    }
                    if (message == null) {
                    }
                } else {
                    String message2 = eMTextMessageBody != null ? eMTextMessageBody.getMessage() : "";
                    if (TextUtils.isEmpty(message2)) {
                        message = "[" + C8280a.m31749d(jSONObjectAttribute.optInt("attachmentType"), jSONObjectAttribute) + "]";
                    } else {
                        message = message2;
                    }
                }
            } else {
                message = "[视频]";
            }
        }
        z11 = false;
        z12 = false;
        if (withName) {
        }
        if (message == null) {
        }
    }

    /* renamed from: U */
    public ConversationInfo m33851U(boolean fromSearch, C0138e emConversation, List<String> list_groupid, List<String> list_contactid, boolean loadCourseInfoFromDB) {
        ConversationInfo conversationInfoFromJsonStr;
        if (emConversation == null) {
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "convertAllEMConversation error con");
            return null;
        }
        if (emConversation.m682b() == null) {
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "convertAllEMConversation error EM");
            return null;
        }
        if (emConversation.m682b().getType() == EMConversation.EMConversationType.ChatRoom) {
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "convertAllEMConversation error type");
            return null;
        }
        ConversationInfo conversationInfoM33493c = C8738k1.m33490d().m33493c(emConversation.m681a(), true);
        if (conversationInfoM33493c == null) {
            conversationInfoM33493c = new ConversationInfo();
            conversationInfoM33493c.setId(emConversation.m681a());
            C8738k1.m33490d().m33491a(conversationInfoM33493c);
        }
        conversationInfoM33493c.setEmConversation(emConversation);
        EMMessage lastMessage = emConversation.m682b().getLastMessage();
        if (lastMessage != null) {
            conversationInfoM33493c.setLastMsgTime(lastMessage.getMsgTime());
        } else {
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "convertAllEMConversation error msg= " + conversationInfoM33493c.getId());
        }
        if (m33908u1(emConversation)) {
            conversationInfoM33493c.setNoDisturbing(true);
        }
        conversationInfoM33493c.setMyCareMessage(m33887j1(emConversation));
        if (m33884i1(conversationInfoM33493c.getId())) {
            conversationInfoM33493c.setAtMe(true);
        }
        if (m33789A1(conversationInfoM33493c.getId())) {
            conversationInfoM33493c.setReplyMe(true);
        }
        conversationInfoM33493c.setUnReadCount(emConversation.m686f());
        conversationInfoM33493c.setContent(m33836P0(emConversation, list_contactid, conversationInfoM33493c));
        InterfaceC40497b interfaceC40497b = this.f29123e;
        if (interfaceC40497b != null && interfaceC40497b.isCanceled()) {
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "convertAllEMConversation error task");
            return null;
        }
        if (emConversation.m687g()) {
            conversationInfoM33493c.setType(2);
            C0139f c0139fM33295m0 = C8717g0.m33295m0(emConversation.m681a());
            if (conversationInfoM33493c.getUnReadCount() == 0 && C8773r1.m33936c(this.f29120b).m33939d(conversationInfoM33493c.getId())) {
                conversationInfoM33493c.setShowNum(0);
            }
            if (m33773s1(c0139fM33295m0)) {
                conversationInfoM33493c.setShowNum(-1);
            }
            if (c0139fM33295m0 != null) {
                boolean zM33755k1 = m33755k1(c0139fM33295m0);
                if (m33765o1(c0139fM33295m0) || zM33755k1) {
                    conversationInfoM33493c.setType(11);
                    ChatCourseInfo chatCourseInfoM32999h = this.f29122d.m32999h(c0139fM33295m0.m693e());
                    if (chatCourseInfoM32999h == null && loadCourseInfoFromDB) {
                        chatCourseInfoM32999h = m33913y0(c0139fM33295m0);
                    }
                    if (chatCourseInfoM32999h == null && (conversationInfoFromJsonStr = ConversationInfo.fromJsonStr(emConversation.m683c())) != null) {
                        chatCourseInfoM32999h = conversationInfoFromJsonStr.getChatCourseInfo();
                    }
                    if (chatCourseInfoM32999h != null) {
                        conversationInfoM33493c.setType(11);
                        conversationInfoM33493c.setImageResourse(zM33755k1 ? C8207R.drawable.icon_class_chat : C8207R.drawable.resource_course_logo);
                        if (!zM33755k1 || C8717g0.m33258X0(c0139fM33295m0)) {
                            conversationInfoM33493c.setTitle(chatCourseInfoM32999h.coursename);
                        } else {
                            conversationInfoM33493c.setTitle(c0139fM33295m0.m694f());
                        }
                        if (chatCourseInfoM32999h.isTeacher() && !TextUtils.isEmpty(chatCourseInfoM32999h.getClazzName())) {
                            conversationInfoM33493c.setContent(new SpannableString(chatCourseInfoM32999h.getClazzName()));
                        }
                        conversationInfoM33493c.setChatCourseInfo(chatCourseInfoM32999h);
                        emConversation.m688h(conversationInfoM33493c.toJsonStr());
                        return conversationInfoM33493c;
                    }
                    conversationInfoM33493c.setListPic(m33813I0(c0139fM33295m0, list_contactid));
                    conversationInfoM33493c.setTitle(m33799E0(c0139fM33295m0));
                    int iM33277g0 = C8717g0.m33277g0(c0139fM33295m0);
                    int iM33286j0 = C8717g0.m33286j0(c0139fM33295m0);
                    if (((c0139fM33295m0.m689a() == null && c0139fM33295m0.m697i() == null) || iM33277g0 == 0 || (iM33277g0 != iM33286j0 && iM33286j0 < 4)) && list_groupid != null) {
                        list_groupid.add(emConversation.m681a());
                        return conversationInfoM33493c;
                    }
                } else {
                    conversationInfoM33493c.setListPic(m33813I0(c0139fM33295m0, list_contactid));
                    conversationInfoM33493c.setTitle(m33799E0(c0139fM33295m0));
                    if (m33773s1(c0139fM33295m0)) {
                        ChatCourseInfo chatCourseInfoM32999h2 = this.f29122d.m32999h(c0139fM33295m0.m693e());
                        if (chatCourseInfoM32999h2 == null && loadCourseInfoFromDB) {
                            chatCourseInfoM32999h2 = m33913y0(c0139fM33295m0);
                        }
                        if (chatCourseInfoM32999h2 != null) {
                            conversationInfoM33493c.setChatCourseInfo(chatCourseInfoM32999h2);
                            emConversation.m688h(conversationInfoM33493c.toJsonStr());
                        }
                        conversationInfoM33493c.setUnReadCount(0);
                    } else if (m33769q1(c0139fM33295m0)) {
                        conversationInfoM33493c.setGroupGroup(true);
                    }
                    int iM33277g02 = C8717g0.m33277g0(c0139fM33295m0);
                    int iM33286j02 = C8717g0.m33286j0(c0139fM33295m0);
                    if (((c0139fM33295m0.m689a() == null && c0139fM33295m0.m697i() == null) || iM33277g02 == 0 || (iM33277g02 != iM33286j02 && iM33286j02 < 4)) && list_groupid != null) {
                        list_groupid.add(emConversation.m681a());
                        return conversationInfoM33493c;
                    }
                }
            } else {
                conversationInfoM33493c.setTitle("未命名");
                if (list_groupid != null) {
                    list_groupid.add(emConversation.m681a());
                    return conversationInfoM33493c;
                }
            }
        } else {
            conversationInfoM33493c.setType(1);
            ContactPersonInfo contactPersonInfoM33863Z0 = m33863Z0(emConversation.m681a());
            if (contactPersonInfoM33863Z0 != null) {
                conversationInfoM33493c.setSmartService(contactPersonInfoM33863Z0.isSmartService());
                conversationInfoM33493c.setPic(contactPersonInfoM33863Z0.getPic());
                conversationInfoM33493c.setTitle(m33762n0(contactPersonInfoM33863Z0, fromSearch));
                conversationInfoM33493c.setTagObj(contactPersonInfoM33863Z0);
                return conversationInfoM33493c;
            }
            conversationInfoM33493c.setTitle(emConversation.m681a());
            if (!list_contactid.contains(emConversation.m681a())) {
                list_contactid.add(emConversation.m681a());
            }
        }
        return conversationInfoM33493c;
    }

    /* renamed from: W0 */
    public synchronized void m33856W0() {
        try {
            if (this.f29137s == null) {
                this.f29137s = new CopyOnWriteArrayList<>();
            }
            if (!this.f29139u && this.f29137s.size() != 0) {
                this.f29139u = true;
                final List listSynchronizedList = Collections.synchronizedList(new ArrayList());
                Iterator<String> it = this.f29137s.iterator();
                while (it.hasNext()) {
                    listSynchronizedList.add(it.next());
                    if (listSynchronizedList.size() >= f29114M) {
                        break;
                    }
                }
                if (listSynchronizedList.size() > 0) {
                    C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.p1
                        @Override // p985ud.InterfaceC40498c
                        public final Object doInBackground() {
                            return C8768q1.m33747e(this.f29092a, listSynchronizedList);
                        }
                    }).execute();
                } else {
                    this.f29139u = false;
                }
            }
        } finally {
        }
    }

    /* renamed from: X0 */
    public ContactPersonInfo m33859X0(String uid) {
        return m33861Y0(uid, false);
    }

    /* renamed from: Z */
    public ConversationInfo m33862Z(C0139f emGroup, List<String> listPerson) {
        ChatCourseInfo chatCourseInfoM32999h = null;
        if (emGroup == null) {
            return null;
        }
        ConversationInfo conversationInfo = new ConversationInfo();
        boolean zM33755k1 = m33755k1(emGroup);
        if ((m33765o1(emGroup) || zM33755k1) && (chatCourseInfoM32999h = this.f29122d.m32999h(emGroup.m693e())) == null) {
            chatCourseInfoM32999h = m33913y0(emGroup);
        }
        if (chatCourseInfoM32999h != null) {
            if (zM33755k1 && !C8717g0.m33258X0(emGroup)) {
                conversationInfo.setTitle(emGroup.m694f());
            } else if (TextUtils.isEmpty(chatCourseInfoM32999h.coursename)) {
                conversationInfo.setTitle(m33799E0(emGroup));
            } else {
                conversationInfo.setTitle(chatCourseInfoM32999h.coursename);
            }
            conversationInfo.setImageResourse(zM33755k1 ? C8207R.drawable.icon_class_chat : C8207R.drawable.resource_course_logo);
            conversationInfo.setChatCourseInfo(chatCourseInfoM32999h);
            conversationInfo.setType(11);
        } else {
            conversationInfo.setTitle(m33799E0(emGroup));
            conversationInfo.setListPic(m33813I0(emGroup, listPerson));
            conversationInfo.setType(2);
            if (m33773s1(emGroup)) {
                ChatCourseInfo chatCourseInfoM32999h2 = this.f29122d.m32999h(emGroup.m693e());
                if (chatCourseInfoM32999h2 == null) {
                    chatCourseInfoM32999h2 = m33913y0(emGroup);
                }
                if (chatCourseInfoM32999h2 != null) {
                    conversationInfo.setChatCourseInfo(chatCourseInfoM32999h2);
                }
            } else if (m33769q1(emGroup)) {
                conversationInfo.setGroupGroup(true);
            }
        }
        conversationInfo.setId(emGroup.m693e());
        conversationInfo.setLastMsgTime(0L);
        conversationInfo.setUnReadCount(0);
        if (emGroup.m698j().equals(AccountManager.m97946E().m97969F().getUid())) {
            conversationInfo.setMyGroup(true);
        }
        return conversationInfo;
    }

    /* renamed from: c0 */
    public ConversationInfo m33868c0(EMConversation emConversation) {
        if (emConversation == null) {
            return null;
        }
        C0138e c0138e = new C0138e(emConversation);
        ConversationInfo conversationInfo = new ConversationInfo();
        conversationInfo.setId(emConversation.conversationId());
        conversationInfo.setType(2);
        if (m33908u1(c0138e)) {
            conversationInfo.setNoDisturbing(true);
        }
        conversationInfo.setUnReadCount(c0138e.m686f());
        EMMessage eMMessageM685e = c0138e.m685e();
        if (m33884i1(conversationInfo.getId())) {
            conversationInfo.setAtMe(true);
        }
        conversationInfo.setMyCareMessage(m33887j1(c0138e));
        if (m33789A1(conversationInfo.getId())) {
            conversationInfo.setReplyMe(true);
        }
        List<String> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        List<String> listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        C0139f c0139fM33295m0 = C8717g0.m33295m0(emConversation.conversationId());
        if (c0139fM33295m0 == null) {
            conversationInfo.setTitle("未命名");
            if (listSynchronizedList2 != null) {
                listSynchronizedList2.add(emConversation.conversationId());
            }
            return null;
        }
        conversationInfo.setListPic(m33813I0(c0139fM33295m0, listSynchronizedList));
        conversationInfo.setTitle(m33799E0(c0139fM33295m0));
        int iM33277g0 = C8717g0.m33277g0(c0139fM33295m0);
        if (m33773s1(c0139fM33295m0)) {
            conversationInfo.setUnReadCount(0);
        }
        int iM33286j0 = C8717g0.m33286j0(c0139fM33295m0);
        if (((c0139fM33295m0.m689a() == null && c0139fM33295m0.m697i() == null) || iM33277g0 == 0 || (iM33277g0 != iM33286j0 && iM33286j0 < 4)) && listSynchronizedList2 != null) {
            listSynchronizedList2.add(emConversation.conversationId());
        }
        if (eMMessageM685e != null) {
            conversationInfo.setLastMsgTime(eMMessageM685e.getMsgTime());
            conversationInfo.setContent(m33836P0(c0138e, listSynchronizedList, conversationInfo));
        }
        m33800E1(listSynchronizedList2);
        m33814I1(listSynchronizedList);
        return conversationInfo;
    }

    /* renamed from: d1 */
    public int m33871d1(ConversationInfo conversationInfo) {
        int unReadCount = 0;
        if (conversationInfo == null) {
            return 0;
        }
        if (conversationInfo.getEmConversation() != null && conversationInfo.getEmConversation().m682b() != null) {
            unReadCount = conversationInfo.getEmConversation().m682b().getUnreadMsgCount();
        } else if (conversationInfo.getUnReadCount() > 0) {
            unReadCount = conversationInfo.getUnReadCount();
        }
        return (unReadCount != 0 || TextUtils.isEmpty(conversationInfo.getId())) ? unReadCount : m33876f1(conversationInfo.getId());
    }

    /* renamed from: e0 */
    public List<ConversationInfo> m33872e0(List<C0139f> listGroup) {
        return m33875f0(listGroup, null);
    }

    /* renamed from: h0 */
    public ConversationInfo m33880h0(ContactPersonInfo personInfo) {
        return m33883i0(personInfo, false);
    }

    /* renamed from: h2 */
    public final synchronized void m33882h2(List<String> listContactid) {
        if (this.f29136r != null && listContactid != null) {
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "removeWaitLoad..." + this.f29136r.size());
            for (String str : listContactid) {
                this.f29136r.remove(str);
                CopyOnWriteArrayList<String> copyOnWriteArrayList = this.f29137s;
                if (copyOnWriteArrayList != null) {
                    copyOnWriteArrayList.remove(str);
                }
            }
        }
    }

    /* renamed from: n2 */
    public List<C0138e> m33894n2(List<C0138e> listEmConversation, String kw2) {
        return m33896o2(listEmConversation, kw2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x013e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x001c A[SYNTHETIC] */
    /* renamed from: p0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m33897p0(List<ConversationInfo> list_conversation, boolean isLoadFolder) {
        int iM33871d1;
        if (C33960f.m137131g(list_conversation)) {
            return 0;
        }
        C32567o0 c32567o0 = new C32567o0();
        int iM33871d12 = 0;
        for (ConversationInfo conversationInfo : new ArrayList(list_conversation)) {
            if (conversationInfo.getType() == 21) {
                if (isLoadFolder) {
                    c32567o0.m132468a((ConversationFolderManager.FolderCache) conversationInfo.getTagObj());
                }
                iM33871d12 += m33871d1(conversationInfo);
            } else if (isLoadFolder || conversationInfo.getEmConversation() == null || conversationInfo.getEmConversation().m682b() == null || conversationInfo.getEmConversation().m682b().getType() != EMConversation.EMConversationType.ChatRoom) {
                if (!conversationInfo.isNoDisturbing()) {
                    if (conversationInfo.getShowNum() == 1) {
                        if (conversationInfo.getEmConversation() != null) {
                            iM33871d1 = m33871d1(conversationInfo);
                            if (conversationInfo.getEmConversation().m687g()) {
                                C0139f c0139fM33295m0 = C8717g0.m33295m0(conversationInfo.getId());
                                if (c0139fM33295m0 == null) {
                                    this.f29134p.add(conversationInfo.getEmConversation().m681a());
                                    C6335d.m22919d().m23008u().mo22909i("ConversationManager", "conversationInfo emGroup = null id =" + conversationInfo.getId() + " ; count = " + iM33871d1);
                                } else if (m33773s1(c0139fM33295m0)) {
                                    C6335d.m22919d().m23008u().mo22909i("ConversationManager", "conversationInfo isMeetingGroup id =" + conversationInfo.getId() + " ; count = " + iM33871d1);
                                }
                            }
                        } else {
                            iM33871d1 = m33871d1(conversationInfo);
                        }
                        iM33871d12 += iM33871d1;
                        if (iM33871d1 > 0) {
                            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "conversationInfo is =" + conversationInfo.getId() + " ; converUnreadCount = " + iM33871d1);
                        }
                    } else {
                        if (conversationInfo.getShowNum() == -1 && conversationInfo.getEmConversation() != null && conversationInfo.getEmConversation().m687g()) {
                            C0139f c0139fM33295m02 = C8717g0.m33295m0(conversationInfo.getId());
                            if (c0139fM33295m02 != null) {
                                if (m33773s1(c0139fM33295m02) && !TextUtils.isEmpty(conversationInfo.getId())) {
                                    iM33871d1 = m33876f1(conversationInfo.getId());
                                }
                                iM33871d12 += iM33871d1;
                                if (iM33871d1 > 0) {
                                }
                            }
                        }
                        iM33871d1 = 0;
                        iM33871d12 += iM33871d1;
                        if (iM33871d1 > 0) {
                        }
                    }
                }
            }
        }
        if (isLoadFolder) {
            EventBus.getDefault().postSticky(c32567o0);
        }
        return iM33871d12;
    }

    /* renamed from: s0 */
    public ChatCourseInfo m33903s0(Clazz clazz, boolean toChat) {
        ChatCourseInfo chatCourseInfo = null;
        if (clazz == null) {
            return null;
        }
        String str = clazz.chatid;
        if (str != null && (chatCourseInfo = this.f29122d.m32999h(str)) == null) {
            chatCourseInfo = m33913y0(C8717g0.m33295m0(clazz.chatid));
        }
        if (chatCourseInfo == null) {
            chatCourseInfo = new ChatCourseInfo();
            chatCourseInfo.setClassid(clazz.f23564id);
            chatCourseInfo.setClazzName(clazz.name);
            chatCourseInfo.setCourseid(clazz.course.f23564id);
            chatCourseInfo.setCoursename(clazz.course.name);
            chatCourseInfo.setIsMirror(clazz.course.isMirror);
        }
        if (toChat) {
            chatCourseInfo.setChatid(clazz.chatid);
            chatCourseInfo.setBbsid(clazz.bbsid);
            chatCourseInfo.setIsMirror(clazz.course.isMirror);
            chatCourseInfo.setTeacherfactor(clazz.course.teacherfactor);
            chatCourseInfo.setImageUrl(clazz.course.imageurl);
            chatCourseInfo.setClassscore(clazz.course.classscore);
            return chatCourseInfo;
        }
        ChatCourseInfo chatCourseInfo2 = new ChatCourseInfo();
        chatCourseInfo2.setClassid(chatCourseInfo.getClassid());
        chatCourseInfo2.setClazzName(chatCourseInfo.getClazzName());
        chatCourseInfo2.setCourseid(chatCourseInfo.getCourseid());
        chatCourseInfo2.setCoursename(chatCourseInfo.getCoursename());
        chatCourseInfo2.setIsMirror(chatCourseInfo.getIsMirror());
        return chatCourseInfo2;
    }

    /* renamed from: y2 */
    public void m33915y2(List<ConversationInfo> list) {
        m33918z2(list, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0113  */
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ChatCourseInfo m33916z0(EMGroup eMGroup) {
        JSONException jSONException;
        C8768q1 c8768q1;
        ContactPersonInfo contactPersonInfoM33863Z0;
        Clazz clazz;
        boolean z11;
        ClazzCache clazzCacheMo44419e;
        boolean z12;
        Course course;
        ArrayList<Clazz> arrayList;
        ChatCourseInfo chatCourseInfo = null;
        chatCourseInfo = null;
        if (eMGroup == null) {
            return null;
        }
        String description = eMGroup.getDescription();
        if (!TextUtils.isEmpty(description)) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(description).optJSONObject("courseInfo");
                if (jSONObjectOptJSONObject != null) {
                    ChatCourseInfo chatCourseInfo2 = (ChatCourseInfo) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), ChatCourseInfo.class);
                    if (chatCourseInfo2 != null) {
                        try {
                            String strOptString = jSONObjectOptJSONObject.optString("courseid ");
                            if (!TextUtils.isEmpty(strOptString)) {
                                try {
                                    chatCourseInfo2.setCourseid(strOptString);
                                } catch (JSONException e11) {
                                    jSONException = e11;
                                    chatCourseInfo = chatCourseInfo2;
                                    jSONException.printStackTrace();
                                    return chatCourseInfo;
                                }
                            }
                            boolean z13 = false;
                            if (TextUtils.isEmpty(chatCourseInfo2.getClassid())) {
                                c8768q1 = this;
                            } else {
                                C37768e c37768e = f29113L;
                                Resource resourceM155336t = c37768e != null ? c37768e.m155336t(chatCourseInfo2.getClassid()) : null;
                                if (resourceM155336t == null) {
                                    C37768e c37768e2 = f29113L;
                                    if (c37768e2 != null) {
                                        resourceM155336t = c37768e2.m155336t("tea_" + chatCourseInfo2.getCourseid());
                                    }
                                    if (resourceM155336t != null && (resourceM155336t.getContents() instanceof Course) && (course = (Course) resourceM155336t.getContents()) != null && (arrayList = course.clazzList) != null) {
                                        Iterator<Clazz> it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            Clazz next = it.next();
                                            if (next != null && TextUtils.equals(next.f23564id, chatCourseInfo2.getClassid())) {
                                                m33804F2(chatCourseInfo2, next.name, course.teacherfactor, course.name, course.imageurl, true);
                                                z11 = true;
                                                break;
                                            }
                                        }
                                    }
                                    z11 = false;
                                } else {
                                    if ((resourceM155336t.getContents() instanceof Clazz) && (clazz = (Clazz) resourceM155336t.getContents()) != null) {
                                        String str = clazz.name;
                                        Course course2 = clazz.course;
                                        m33804F2(chatCourseInfo2, str, course2.teacherfactor, course2.name, course2.imageurl, false);
                                        z11 = true;
                                        break;
                                    }
                                    z11 = false;
                                }
                                if (z11 || (clazzCacheMo44419e = f29112K.mo44419e(AccountManager.m97946E().m97969F().getPuid(), chatCourseInfo2.getClassid())) == null) {
                                    c8768q1 = this;
                                    z13 = z11;
                                } else if (clazzCacheMo44419e.getRole() == 1 || clazzCacheMo44419e.getRole() == 2) {
                                    z12 = true;
                                    chatCourseInfo2.setIsMirror(clazzCacheMo44419e.getIsMirror());
                                    String clazzName = clazzCacheMo44419e.getClazzName();
                                    String teacherfactor = clazzCacheMo44419e.getTeacherfactor();
                                    String courseName = clazzCacheMo44419e.getCourseName();
                                    String imgUrl = clazzCacheMo44419e.getImgUrl();
                                    c8768q1 = this;
                                    try {
                                        c8768q1.m33804F2(chatCourseInfo2, clazzName, teacherfactor, courseName, imgUrl, z12);
                                        z13 = true;
                                    } catch (JSONException e12) {
                                        e = e12;
                                        jSONException = e;
                                        chatCourseInfo = chatCourseInfo2;
                                        jSONException.printStackTrace();
                                        return chatCourseInfo;
                                    }
                                } else {
                                    if (clazzCacheMo44419e.getRole() != 3) {
                                        z12 = false;
                                    }
                                    chatCourseInfo2.setIsMirror(clazzCacheMo44419e.getIsMirror());
                                    String clazzName2 = clazzCacheMo44419e.getClazzName();
                                    String teacherfactor2 = clazzCacheMo44419e.getTeacherfactor();
                                    String courseName2 = clazzCacheMo44419e.getCourseName();
                                    String imgUrl2 = clazzCacheMo44419e.getImgUrl();
                                    c8768q1 = this;
                                    c8768q1.m33804F2(chatCourseInfo2, clazzName2, teacherfactor2, courseName2, imgUrl2, z12);
                                    z13 = true;
                                }
                            }
                            chatCourseInfo2.setChatid(eMGroup.getGroupId());
                            if (TextUtils.isEmpty(chatCourseInfo2.getTeacherfactor()) && (contactPersonInfoM33863Z0 = m33863Z0(eMGroup.getOwner())) != null && !TextUtils.isEmpty(contactPersonInfoM33863Z0.getShowName())) {
                                chatCourseInfo2.setTeacherfactor(contactPersonInfoM33863Z0.getShowName());
                            }
                            if (z13) {
                                c8768q1.f29122d.m33011u(chatCourseInfo2);
                                return chatCourseInfo2;
                            }
                        } catch (JSONException e13) {
                            e = e13;
                        }
                    }
                    return chatCourseInfo2;
                }
            } catch (JSONException e14) {
                jSONException = e14;
            }
        }
        return chatCourseInfo;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.q1$c0 */
    public static /* synthetic */ class c0 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f29149a;

        static {
            int[] iArr = new int[EMMessage.Type.values().length];
            f29149a = iArr;
            try {
                iArr[EMMessage.Type.TXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29149a[EMMessage.Type.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29149a[EMMessage.Type.VOICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29149a[EMMessage.Type.FILE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: A2 */
    public static void m33722A2(List<ContactPersonInfo> listAll) {
        if (listAll == null || listAll.isEmpty()) {
            return;
        }
        Collections.sort(listAll, new b0());
    }

    /* renamed from: H1 */
    public static List<EMMessage> m33728H1(String groupId) {
        EMConversation conversation;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(groupId) && (conversation = EMClient.getInstance().chatManager().getConversation(groupId, EMConversation.EMConversationType.GroupChat, false)) != null) {
            EMMessage lastMessage = conversation.getLastMessage();
            long jCurrentTimeMillis = System.currentTimeMillis() - 432000000;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (lastMessage != null) {
                jCurrentTimeMillis2 = lastMessage.getMsgTime() + 1;
            }
            List<EMMessage> listSearchMsgFromDB = conversation.searchMsgFromDB(jCurrentTimeMillis, jCurrentTimeMillis2, 100);
            if (listSearchMsgFromDB != null) {
                for (int size = listSearchMsgFromDB.size() - 1; size >= 0; size--) {
                    EMMessage eMMessage = listSearchMsgFromDB.get(size);
                    if (C10025l.m38268a(eMMessage.getMsgTime()) <= 5.0d && TextUtils.isEmpty(eMMessage.getStringAttribute(C8560b.f28090a, null)) && TextUtils.isEmpty(eMMessage.getStringAttribute(C10041z.f33584a, null)) && !eMMessage.getBooleanAttribute(C8560b.f28094c, false)) {
                        if (eMMessage.status() == EMMessage.Status.SUCCESS) {
                            arrayList.add(eMMessage);
                        } else {
                            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "getGroupChatMessageHistory = " + eMMessage.getMsgId() + " = " + eMMessage.status());
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: L */
    public static void m33729L(EMConversation conversation, boolean needUpdate) {
        if (conversation != null) {
            try {
                ConversationInfo conversationInfoFromJsonStr = ConversationInfo.fromJsonStr(conversation.getExtField());
                if (conversationInfoFromJsonStr == null) {
                    conversationInfoFromJsonStr = new ConversationInfo();
                    conversationInfoFromJsonStr.setType(2);
                }
                conversationInfoFromJsonStr.setNeedUpdateGroup(needUpdate);
                conversation.setExtField(conversationInfoFromJsonStr.toJsonStr());
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22909i("ConversationManager", "addUpdateGroupTag e = " + e11);
            }
        }
    }

    /* renamed from: M */
    public static void m33730M(EMGroup imGroup, boolean needUpdate) {
        if (imGroup == null) {
            return;
        }
        m33731N(imGroup.getGroupId(), needUpdate);
    }

    /* renamed from: O0 */
    public static C8768q1 m33733O0(Context mContext) {
        if (mContext == null) {
            mContext = C8104e.m30969l().m30979m();
        }
        if (f29118z == null) {
            f29118z = new C8768q1(mContext.getApplicationContext());
        }
        return f29118z;
    }

    /* renamed from: V0 */
    public static SpannableStringBuilder m33735V0() {
        return m33740a1(C6759c.m24570a().getResources().getString(C8207R.string.message_my_care_user_message) + " ", C6759c.m24570a().getResources().getColor(C8207R.color.red));
    }

    /* renamed from: X1 */
    public static boolean m33736X1(EMConversation conversation) {
        if (conversation != null) {
            try {
                ConversationInfo conversationInfoFromJsonStr = ConversationInfo.fromJsonStr(conversation.getExtField());
                zIsNeedUpdateGroup = conversationInfoFromJsonStr != null ? conversationInfoFromJsonStr.isNeedUpdateGroup() : false;
                C6335d.m22919d().m23008u().mo22909i("ConversationManager", "needUpdateGroup = " + zIsNeedUpdateGroup + " ; id = " + conversation.conversationId());
                return zIsNeedUpdateGroup;
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22909i("ConversationManager", "needUpdateGroup e = " + e11);
            }
        }
        return zIsNeedUpdateGroup;
    }

    /* renamed from: Y1 */
    public static boolean m33737Y1(EMGroup imGroup) {
        if (imGroup == null) {
            return false;
        }
        return m33736X1(EMClient.getInstance().chatManager().getConversation(imGroup.getGroupId(), EMConversation.EMConversationType.GroupChat));
    }

    /* renamed from: a0 */
    public static ChatCourseInfo m33739a0(Clazz clazz) {
        ChatCourseInfo chatCourseInfo = new ChatCourseInfo();
        int i11 = clazz.course.role;
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            chatCourseInfo.setIsTeacher(true);
        }
        chatCourseInfo.setChatid(clazz.chatid);
        chatCourseInfo.setClassid(clazz.f23564id);
        chatCourseInfo.setCourseid(clazz.course.f23564id);
        chatCourseInfo.setTeacherfactor(clazz.course.teacherfactor);
        chatCourseInfo.setCoursename(clazz.course.name);
        chatCourseInfo.setBbsid(clazz.bbsid);
        chatCourseInfo.setImageUrl(clazz.course.imageurl);
        chatCourseInfo.setClassscore(clazz.classscore);
        chatCourseInfo.setClazzName(clazz.name);
        return chatCourseInfo;
    }

    /* renamed from: a1 */
    public static SpannableStringBuilder m33740a1(String tag, @ColorInt int color) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tag);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(color), 0, tag.length(), 33);
        return spannableStringBuilder;
    }

    /* renamed from: b1 */
    public static SpannableStringBuilder m33742b1(String tag, @ColorInt int color, Spannable spannableContent) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tag);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(color), 0, tag.length(), 33);
        spannableStringBuilder.append(C22796u.m91474a(C6759c.m24570a(), SmileUtils.getSmiledText(C6759c.m24570a(), (CharSequence) spannableContent, true)));
        return spannableStringBuilder;
    }

    /* renamed from: c2 */
    public static void m33744c2(Context context, ConversationInfo conversationInfo) {
        if (context == null) {
            return;
        }
        Intent intentM33867b2 = m33732N0().m33867b2(conversationInfo.getId(), conversationInfo.getType() != 1);
        if (intentM33867b2 != null) {
            context.startActivity(intentM33867b2);
        }
    }

    /* renamed from: d2 */
    public static void m33746d2(Context context, EMConversation conversation) {
        Intent intentM33867b2;
        if (context == null || conversation == null || (intentM33867b2 = m33732N0().m33867b2(conversation.conversationId(), conversation.isGroup())) == null) {
            return;
        }
        context.startActivity(intentM33867b2);
    }

    /* renamed from: e */
    public static /* synthetic */ Void m33747e(C8768q1 c8768q1, List list) {
        Map<String, ContactPersonInfo> mapM139880W = C35189c.m139842N(c8768q1.f29120b).m139880W(list);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            if (mapM139880W != null ? mapM139880W.containsKey(str) : false) {
                C24201q.m98625c().m98633i(mapM139880W.get(str));
            } else {
                c8768q1.m33816J(str);
            }
            c8768q1.f29137s.remove(str);
        }
        if (mapM139880W != null && mapM139880W.size() > 0) {
            EventBus.getDefault().post(C32582w.class);
        }
        c8768q1.f29139u = false;
        c8768q1.m33856W0();
        c8768q1.m33797D1();
        return null;
    }

    /* renamed from: l1 */
    public static boolean m33757l1(EMGroup emGroup) {
        return m33755k1(new C0139f(emGroup));
    }

    /* renamed from: n0 */
    public static String m33762n0(ContactPersonInfo person, boolean aliasAndName) {
        if (person == null) {
            return "";
        }
        ContactPersonInfo contactPersonInfoM98786J = C24207u.m98746M(C6759c.m24570a()).m98786J(person.getUid());
        if (contactPersonInfoM98786J == null || TextUtils.isEmpty(contactPersonInfoM98786J.getAlias())) {
            return person.getShowName();
        }
        if (!aliasAndName) {
            return contactPersonInfoM98786J.getAlias();
        }
        return person.getShowName() + "(" + contactPersonInfoM98786J.getAlias() + ")";
    }

    /* renamed from: n1 */
    public static boolean m33763n1(EMGroup emGroup) {
        return m33760m1(new C0139f(emGroup));
    }

    /* renamed from: p1 */
    public static boolean m33767p1(EMGroup emGroup) {
        return m33765o1(new C0139f(emGroup));
    }

    /* renamed from: r1 */
    public static boolean m33771r1(EMGroup emGroup) {
        return m33769q1(new C0139f(emGroup));
    }

    /* renamed from: t1 */
    public static boolean m33775t1(EMGroup emGroup) {
        return m33773s1(new C0139f(emGroup));
    }

    /* renamed from: u2 */
    public static void m33777u2(Context context, String uid, String message) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("chat_info", 0).edit();
            editorEdit.putString("message_" + uid, message);
            editorEdit.putString("message_reply_" + uid, "");
            editorEdit.putLong("message_time_" + uid, System.currentTimeMillis());
            editorEdit.commit();
            Intent intent = new Intent(context, (Class<?>) ChattingActivity.class);
            intent.putExtra("imUsername", uid);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    /* renamed from: w1 */
    public static boolean m33782w1(boolean isGroup, String id2) {
        if (isGroup) {
            return C20714f.m81890t(id2);
        }
        return false;
    }

    /* renamed from: x1 */
    public static boolean m33785x1(EMGroup emGroup) {
        if (emGroup == null) {
            return false;
        }
        String description = emGroup.getDescription();
        if (TextUtils.isEmpty(description)) {
            return true;
        }
        return TextUtils.isEmpty(C22774j.m91361b(description, "groupType"));
    }

    /* renamed from: A0 */
    public List<ConversationInfo> m33788A0(List<C0138e> listAllEmConversation, List<String> list_groupid, List<String> list_contactid) {
        C0139f c0139fM33295m0;
        ConversationInfo conversationInfoM33858X;
        ArrayList arrayList = new ArrayList();
        for (C0138e c0138e : m33911x0(listAllEmConversation)) {
            InterfaceC40497b interfaceC40497b = this.f29123e;
            if (interfaceC40497b != null && interfaceC40497b.isCanceled()) {
                return new ArrayList();
            }
            if (c0138e.m685e() != null && (c0139fM33295m0 = C8717g0.m33295m0(c0138e.m681a())) != null) {
                ChatCourseInfo chatCourseInfoM32999h = this.f29122d.m32999h(c0139fM33295m0.m693e());
                if (chatCourseInfoM32999h == null) {
                    chatCourseInfoM32999h = m33913y0(c0139fM33295m0);
                }
                if (chatCourseInfoM32999h == null) {
                    conversationInfoM33858X = ConversationInfo.fromJsonStr(c0138e.m683c());
                    if (conversationInfoM33858X != null) {
                        chatCourseInfoM32999h = conversationInfoM33858X.getChatCourseInfo();
                    }
                } else {
                    conversationInfoM33858X = null;
                }
                if (chatCourseInfoM32999h != null) {
                    conversationInfoM33858X = m33858X(c0138e, chatCourseInfoM32999h, list_contactid);
                    c0138e.m688h(conversationInfoM33858X.toJsonStr());
                }
                if (conversationInfoM33858X != null) {
                    arrayList.add(conversationInfoM33858X);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: A1 */
    public final boolean m33789A1(String groupName) {
        List<String> listM33375z0 = C8717g0.m33312u0(this.f29120b.getApplicationContext()).m33375z0(groupName);
        return (listM33375z0 == null || listM33375z0.isEmpty()) ? false : true;
    }

    /* renamed from: B1 */
    public final String m33791B1(List<String> pics) {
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

    /* renamed from: B2 */
    public void m33792B2(List<C0139f> listGroup) {
        g gVar = new g();
        System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
        try {
            Collections.sort(listGroup, gVar);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e("ConversationManager", "listGroup error", e11);
        }
    }

    /* renamed from: C0 */
    public final List<String> m33793C0(List<ConversationInfo> list_conversation) {
        ArrayList arrayList = new ArrayList();
        for (ConversationInfo conversationInfo : list_conversation) {
            if (conversationInfo.getType() == 2) {
                arrayList.add(conversationInfo.getId());
            }
        }
        return arrayList;
    }

    /* renamed from: C1 */
    public void m33794C1() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            EMChatManager eMChatManagerChatManager = EMClient.getInstance().chatManager();
            Map<String, EMConversation> allConversations = eMChatManagerChatManager.getAllConversations();
            if (allConversations == null || allConversations.isEmpty()) {
                eMChatManagerChatManager.loadAllConversations();
                allConversations = eMChatManagerChatManager.getAllConversations();
            }
            ArrayList arrayList = new ArrayList(allConversations.values());
            if (arrayList.isEmpty()) {
                C6335d.m22919d().m23008u().mo22909i("ConversationManager", "loadConversationCourseCache..... == null");
                return;
            }
            List<EMGroup> allGroups = EMClient.getInstance().groupManager().getAllGroups();
            HashMap map = new HashMap();
            for (EMGroup eMGroup : allGroups) {
                map.put(eMGroup.getGroupId(), eMGroup);
            }
            C10040y c10040y = new C10040y(arrayList.size());
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "loadConversationCourseCache size = " + arrayList.size() + " group = " + allGroups.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c10040y.m38339d(new f0((EMConversation) it.next(), map, jCurrentTimeMillis), f29104C);
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e("ConversationManager", "loadConversationCourseCache..... = ", e11);
        }
    }

    /* renamed from: C2 */
    public void m33795C2(List<ConversationInfo> list) {
        f fVar = new f();
        System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
        Collections.sort(list, fVar);
    }

    /* renamed from: D0 */
    public final void m33796D0(C0139f emGroup, List<String> list_contactid) {
        if (emGroup == null || list_contactid == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(emGroup.m689a());
        arrayList.addAll(emGroup.m697i());
        if (arrayList.isEmpty()) {
            return;
        }
        emGroup.m696h();
        if (!arrayList.contains(emGroup.m698j())) {
            arrayList.add(0, emGroup.m698j());
        }
        if (arrayList.size() > 0) {
            for (int i11 = 0; i11 < arrayList.size() && i11 < 4; i11++) {
                String str = (String) arrayList.get(i11);
                if (str != null && str.length() > 0 && !list_contactid.contains(str)) {
                    list_contactid.add(str);
                }
            }
        }
    }

    /* renamed from: D2 */
    public void m33798D2(List<ConversationInfo> list, final String kw2) {
        try {
            System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
            Collections.sort(list, new Comparator() { // from class: com.chaoxing.mobile.chat.manager.m1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C26116v.m106844a(((ConversationInfo) obj).getFullpinyin()).compareTo(C26116v.m106844a(((ConversationInfo) obj2).getFullpinyin()));
                }
            });
            Collections.sort(list, new Comparator() { // from class: com.chaoxing.mobile.chat.manager.n1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C8768q1.m33738a(kw2, (ConversationInfo) obj, (ConversationInfo) obj2);
                }
            });
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e("ConversationManager", "sortPerson error = ", e11);
        }
    }

    /* renamed from: F */
    public final void m33801F(List<ConversationInfo> list, ConversationInfo conversationInfo) {
        if (conversationInfo == null) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            ConversationInfo conversationInfo2 = list.get(i11);
            if (conversationInfo2 != null && TextUtils.equals(conversationInfo.getId(), conversationInfo2.getId())) {
                list.remove(i11);
                list.add(i11, conversationInfo);
                return;
            }
        }
        list.add(conversationInfo);
    }

    /* renamed from: F2 */
    public final void m33804F2(ChatCourseInfo chatCourseInfo, String clazzName, String teacherfactor, String courseName, String imageUrl, boolean isTeacher) {
        if (chatCourseInfo == null) {
            return;
        }
        if (!TextUtils.isEmpty(clazzName)) {
            chatCourseInfo.setClazzName(clazzName);
        }
        if (!TextUtils.isEmpty(teacherfactor)) {
            chatCourseInfo.setTeacherfactor(teacherfactor);
        }
        if (!TextUtils.isEmpty(courseName)) {
            chatCourseInfo.setCoursename(courseName);
        }
        if (!TextUtils.isEmpty(imageUrl)) {
            chatCourseInfo.setImageUrl(imageUrl);
        }
        chatCourseInfo.setIsTeacher(isTeacher);
    }

    /* renamed from: G */
    public final void m33805G(List<ConversationInfo> list, List<ConversationInfo> list2) {
        if (list2 == null) {
            return;
        }
        for (int i11 = 0; i11 < list2.size(); i11++) {
            m33801F(list, list2.get(i11));
        }
    }

    /* renamed from: G0 */
    public String m33806G0(EMGroup emGroup) {
        if (emGroup == null) {
            return null;
        }
        return m33802F0(new C0139f(emGroup), false);
    }

    /* renamed from: G1 */
    public final void m33807G1(final List<String> listGroupId, final boolean fromAllMyGroup, final InterfaceC26057a listener) {
        if (listGroupId == null || listGroupId.isEmpty()) {
            return;
        }
        synchronized (this.f29124f) {
            try {
                for (int size = listGroupId.size() - 1; size >= 0; size--) {
                    String str = listGroupId.get(size);
                    if (this.f29124f.contains(str)) {
                        listGroupId.remove(size);
                    } else {
                        this.f29124f.add(str);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (listGroupId.isEmpty()) {
            return;
        }
        InterfaceC40497b<Boolean> interfaceC40497bM31224b = C40496a.m164887c().m31224b(new j(listGroupId, fromAllMyGroup, listener), f29102A);
        this.f29131m = interfaceC40497bM31224b;
        interfaceC40497bM31224b.mo31205b(new l(fromAllMyGroup, listener));
        if (fromAllMyGroup) {
            this.f29130l = this.f29131m;
        }
    }

    /* renamed from: H0 */
    public String m33810H0(EMGroup emGroup, boolean loadDb) {
        return m33802F0(new C0139f(emGroup), loadDb);
    }

    /* renamed from: I2 */
    public void m33815I2(final List<ConversationInfo> list_conversation, String kw2, boolean loadCourseInfoFromDB, boolean loadFolder, boolean noNeedLoadGroupChat, boolean noNeedLoadSingleChat) {
        List<C0138e> listM38244d;
        List<String> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        List<String> listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        try {
            listM38244d = C10019i.m38244d();
        } catch (Exception e11) {
            e11.printStackTrace();
            listM38244d = null;
        }
        if (listM38244d == null) {
            listM38244d = new ArrayList<>();
        }
        if (listM38244d.isEmpty()) {
            EMClient.getInstance().chatManager().loadAllConversations();
            listM38244d = C10019i.m38244d();
        }
        if (listM38244d == null) {
            return;
        }
        C8724h2.m33450d().m33454f();
        boolean zIsEmpty = TextUtils.isEmpty(kw2);
        boolean z11 = !zIsEmpty;
        if (listM38244d.size() > 0) {
            C10040y c10040y = new C10040y(listM38244d.size());
            for (C0138e c0138e : listM38244d) {
                InterfaceC40497b interfaceC40497b = this.f29123e;
                if (interfaceC40497b != null && interfaceC40497b.isCanceled()) {
                    return;
                } else {
                    c10040y.m38339d(new g0(z11, c0138e, listSynchronizedList2, listSynchronizedList, loadCourseInfoFromDB, noNeedLoadGroupChat, noNeedLoadSingleChat, list_conversation), f29104C);
                }
            }
            synchronized (list_conversation) {
                if (!c10040y.m38341f()) {
                    try {
                        list_conversation.wait(10000L);
                    } catch (InterruptedException e12) {
                        e12.printStackTrace();
                    }
                }
            }
        }
        if (loadFolder) {
            m33878g1(list_conversation, zIsEmpty);
        }
        if (!zIsEmpty) {
            List<ConversationInfo> listM33892l2 = m33892l2(list_conversation, kw2, false);
            list_conversation.clear();
            if (listM33892l2 != null) {
                list_conversation.addAll(listM33892l2);
            }
        }
        m33800E1(listSynchronizedList2);
        m33814I1(listSynchronizedList);
    }

    /* renamed from: J0 */
    public List<String> m33817J0(C0139f emGroup, List<String> list_contactid, boolean loadDb) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(emGroup.m689a());
        arrayList2.addAll(emGroup.m697i());
        int iM696h = emGroup.m696h();
        if (!arrayList2.contains(emGroup.m698j())) {
            arrayList2.add(0, emGroup.m698j());
        }
        for (int i11 = 0; i11 < iM696h; i11++) {
            if (i11 >= arrayList2.size()) {
                arrayList.add(null);
            } else {
                String str = (String) arrayList2.get(i11);
                ContactPersonInfo contactPersonInfoM98629e = C24201q.m98625c().m98629e(str);
                if (contactPersonInfoM98629e != null) {
                    arrayList.add(contactPersonInfoM98629e.getPic());
                } else {
                    if (loadDb) {
                        m33820K(str);
                    }
                    arrayList.add(null);
                    if (list_contactid != null && !list_contactid.contains(str)) {
                        list_contactid.add(str);
                    }
                }
            }
            if (arrayList.size() == 4) {
                break;
            }
        }
        return arrayList;
    }

    /* renamed from: J2 */
    public void m33819J2(final List<ConversationInfo> list_conversation, List<ConversationInfo> singleChat, List<ConversationInfo> groupChat, String kw2, boolean loadCourseInfoFromDB) {
        List<C0138e> listM38244d;
        List<String> list;
        List<String> list2;
        List<String> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        List<String> listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        try {
            listM38244d = C10019i.m38244d();
        } catch (Exception e11) {
            e11.printStackTrace();
            listM38244d = null;
        }
        if (listM38244d == null) {
            listM38244d = new ArrayList<>();
        }
        if (listM38244d.isEmpty()) {
            EMClient.getInstance().chatManager().loadAllConversations();
            listM38244d = C10019i.m38244d();
        }
        if (listM38244d == null) {
            return;
        }
        C8724h2.m33450d().m33454f();
        boolean zIsEmpty = TextUtils.isEmpty(kw2);
        boolean z11 = !zIsEmpty;
        if (listM38244d.size() > 0) {
            C10040y c10040y = new C10040y(listM38244d.size());
            for (C0138e c0138e : listM38244d) {
                InterfaceC40497b interfaceC40497b = this.f29123e;
                if (interfaceC40497b != null && interfaceC40497b.isCanceled()) {
                    return;
                }
                c10040y.m38339d(new e0(z11, c0138e, listSynchronizedList2, listSynchronizedList, loadCourseInfoFromDB, list_conversation), f29104C);
                listSynchronizedList2 = listSynchronizedList2;
            }
            list = listSynchronizedList2;
            list2 = listSynchronizedList;
            synchronized (list_conversation) {
                if (!c10040y.m38341f()) {
                    try {
                        list_conversation.wait(10000L);
                    } catch (InterruptedException e12) {
                        e12.printStackTrace();
                    }
                }
            }
        } else {
            list = listSynchronizedList2;
            list2 = listSynchronizedList;
        }
        m33878g1(list_conversation, zIsEmpty);
        if (!zIsEmpty) {
            List<ConversationInfo> listM33893m2 = m33893m2(list_conversation, singleChat, groupChat, kw2, false);
            list_conversation.clear();
            if (listM33893m2 != null) {
                list_conversation.addAll(listM33893m2);
            }
        }
        m33800E1(list);
        m33814I1(list2);
    }

    /* renamed from: K0 */
    public List<String> m33821K0(EMGroup emGroup, List<String> list_contactid) {
        return m33817J0(new C0139f(emGroup), list_contactid, false);
    }

    /* renamed from: K1 */
    public final void m33822K1(final List<String> listContactid, final boolean fromAllMyGroup, InterfaceC26057a listener) {
        if (listContactid == null || listContactid.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(listContactid);
        C35189c.m139842N(this.f29120b).m139850C0(arrayList, new v(arrayList, fromAllMyGroup, listener), f29102A);
    }

    /* renamed from: K2 */
    public void m33823K2(boolean notFolder, final List<ConversationInfo> list_conversation, String kw2, boolean loadCourseInfoFromDB, String uuid) {
        List<C0138e> listM38244d;
        List<ConversationInfo> list;
        List<String> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        List<String> listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        try {
            listM38244d = C10019i.m38244d();
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().m23008u().mo22908e("ConversationManager", "updateChatMessageWithCourse..... = ", e11);
            listM38244d = null;
        }
        if (listM38244d == null) {
            listM38244d = new ArrayList<>();
            C6335d.m22919d().m23008u().mo22907e("ConversationManager", "updateChatMessageWithCourse.....null");
        }
        if (listM38244d.isEmpty()) {
            C6335d.m22919d().m23008u().mo22907e("ConversationManager", "获取会话数据 加载环信数据库 start");
            EMClient.getInstance().chatManager().loadAllConversations();
            listM38244d = C10019i.m38244d();
            C6335d.m22919d().m23008u().mo22907e("ConversationManager", "获取会话数据 加载环信数据库 finish");
        }
        if (listM38244d == null) {
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "updateChatMessageWithCourse..... listEmConversation == null");
            return;
        }
        C8724h2.m33450d().m33454f();
        boolean zIsEmpty = TextUtils.isEmpty(kw2);
        boolean z11 = !zIsEmpty;
        if (listM38244d.size() > 0) {
            C10040y c10040y = new C10040y(listM38244d.size());
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            boolean z12 = loadCourseInfoFromDB;
            sb2.append(z12);
            sb2.append(" = loadConversation init size = ");
            sb2.append(listM38244d.size());
            sb2.append(" = ");
            String str = uuid;
            sb2.append(str);
            abstractC6346oM23008u.mo22909i("ConversationManager", sb2.toString());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (C0138e c0138e : listM38244d) {
                InterfaceC40497b interfaceC40497b = this.f29123e;
                if (interfaceC40497b != null && interfaceC40497b.isCanceled()) {
                    C6335d.m22919d().m23008u().mo22909i("ConversationManager", "loadConversation init task cancel = ");
                    return;
                } else {
                    c10040y.m38339d(new d0(z11, c0138e, listSynchronizedList2, listSynchronizedList, z12, list_conversation, jCurrentTimeMillis, str), f29104C);
                    z12 = loadCourseInfoFromDB;
                    str = uuid;
                }
            }
            list = list_conversation;
            synchronized (list_conversation) {
                if (!c10040y.m38341f()) {
                    try {
                        list.wait(10000L);
                    } catch (InterruptedException e12) {
                        e12.printStackTrace();
                    }
                }
            }
        } else {
            list = list_conversation;
        }
        if (!notFolder) {
            m33878g1(list, zIsEmpty);
        }
        if (!zIsEmpty) {
            List<ConversationInfo> listM33892l2 = m33892l2(list, kw2, false);
            list.clear();
            if (listM33892l2 != null) {
                list.addAll(listM33892l2);
            }
        }
        m33800E1(listSynchronizedList2);
        m33814I1(listSynchronizedList);
    }

    /* renamed from: L0 */
    public List<String> m33824L0(EMGroup emGroup, List<String> list_contactid, boolean loadDb) {
        return m33817J0(new C0139f(emGroup), list_contactid, loadDb);
    }

    /* renamed from: L2 */
    public void m33826L2(List<ConversationInfo> list_conversation, String kw2) {
        List<C0138e> listM38244d;
        List<String> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        ArrayList arrayList = new ArrayList();
        try {
            listM38244d = C10019i.m38244d();
        } catch (Exception e11) {
            e11.printStackTrace();
            listM38244d = null;
        }
        if (listM38244d == null || listM38244d.isEmpty()) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(kw2);
        boolean z11 = !zIsEmpty;
        Iterator<C0138e> it = listM38244d.iterator();
        while (it.hasNext()) {
            ConversationInfo conversationInfoM33860Y = m33860Y(z11, it.next(), arrayList, listSynchronizedList, 1);
            if (conversationInfoM33860Y != null && conversationInfoM33860Y.getType() > 0 && conversationInfoM33860Y.getType() != 11) {
                list_conversation.add(conversationInfoM33860Y);
            }
        }
        m33878g1(list_conversation, zIsEmpty);
        if (!zIsEmpty) {
            List<ConversationInfo> listM33892l2 = m33892l2(list_conversation, kw2, false);
            list_conversation.clear();
            list_conversation.addAll(listM33892l2);
        }
        m33800E1(arrayList);
        m33814I1(listSynchronizedList);
    }

    /* renamed from: M1 */
    public LiveData<List<ChatSearchBean>> m33828M1(Context context, String kw2) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        List<ContactPersonInfo> listM98793N = C24207u.m98746M(context).m98793N(1);
        if (!TextUtils.isEmpty(kw2)) {
            f29102A.execute(new a0(context, kw2, listM98793N, mutableLiveData));
        }
        return mutableLiveData;
    }

    /* renamed from: M2 */
    public void m33829M2() {
        InterfaceC40497b interfaceC40497b = this.f29140v;
        if (interfaceC40497b != null && !interfaceC40497b.isCanceled()) {
            this.f29140v.cancel();
        }
        InterfaceC40497b interfaceC40497bMo31222a = C40496a.m164886b().mo31222a(new s());
        this.f29140v = interfaceC40497bMo31222a;
        interfaceC40497bMo31222a.execute();
    }

    /* renamed from: N1 */
    public LiveData<List<ChatSearchBean>> m33830N1(Context context, String kw2) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (!TextUtils.isEmpty(kw2)) {
            f29102A.execute(new z(kw2, mutableLiveData));
        }
        return mutableLiveData;
    }

    /* renamed from: O */
    public void m33832O() {
        InterfaceC40497b<Boolean> interfaceC40497b = this.f29130l;
        if (interfaceC40497b == null || interfaceC40497b.isCanceled()) {
            return;
        }
        this.f29130l.cancel();
    }

    /* renamed from: O1 */
    public void m33833O1(final InterfaceC26057a listener) {
        new C24200p(this.f29120b).m98623f((LifecycleOwner) this.f29120b, "", new p(listener));
    }

    /* renamed from: O2 */
    public void m33834O2(List<ConversationInfo> list_conversation, String kw2) {
        List<C0138e> listM33894n2;
        List<String> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        ArrayList arrayList = new ArrayList();
        try {
            listM33894n2 = C10019i.m38244d();
        } catch (Exception e11) {
            e11.printStackTrace();
            listM33894n2 = null;
        }
        if (listM33894n2 == null || listM33894n2.isEmpty()) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(kw2);
        boolean z11 = !zIsEmpty;
        if (!zIsEmpty) {
            listM33894n2 = m33894n2(listM33894n2, kw2);
        }
        Iterator<C0138e> it = listM33894n2.iterator();
        while (it.hasNext()) {
            ConversationInfo conversationInfoM33860Y = m33860Y(z11, it.next(), arrayList, listSynchronizedList, 2);
            if (conversationInfoM33860Y != null && conversationInfoM33860Y.getType() > 0 && conversationInfoM33860Y.getType() != 11) {
                list_conversation.add(conversationInfoM33860Y);
            }
        }
        m33800E1(arrayList);
        m33814I1(listSynchronizedList);
    }

    /* renamed from: P0 */
    public Spannable m33836P0(C0138e emConversation, List<String> list_contactid, ConversationInfo conversationInfo) {
        InterfaceC40497b interfaceC40497b = this.f29123e;
        if (interfaceC40497b != null && interfaceC40497b.isCanceled()) {
            return null;
        }
        if (emConversation == null) {
            if (conversationInfo != null) {
                return conversationInfo.getContent();
            }
            return null;
        }
        Spannable spannableM33901r0 = m33901r0(emConversation.m681a());
        conversationInfo.setMsgStatus(EMMessage.Status.SUCCESS.ordinal());
        if (spannableM33901r0 != null) {
            conversationInfo.setDraft(true);
            conversationInfo.setCacheMsgTime(this.f29132n.getLong("message_time_" + emConversation.m681a(), 0L));
            return spannableM33901r0;
        }
        EMMessage eMMessageM685e = emConversation.m685e();
        if (eMMessageM685e != null && eMMessageM685e.direct() == EMMessage.Direct.SEND) {
            long msgTime = eMMessageM685e.getMsgTime();
            if (eMMessageM685e.status() == EMMessage.Status.INPROGRESS && (System.currentTimeMillis() - msgTime > 60000 || msgTime < C8717g0.f28745C)) {
                eMMessageM685e.setStatus(EMMessage.Status.FAIL);
            }
            conversationInfo.setMsgStatus(eMMessageM685e.status().ordinal());
        }
        Spannable spannableM33840Q0 = m33840Q0(eMMessageM685e, list_contactid);
        if (eMMessageM685e == null && spannableM33840Q0 == null) {
            spannableM33840Q0 = conversationInfo.getContent();
        }
        conversationInfo.setDraft(false);
        conversationInfo.setCacheMsgTime(0L);
        return spannableM33840Q0;
    }

    /* renamed from: P2 */
    public void m33838P2(List<ConversationInfo> list_conversation) {
        List<C0138e> listM38244d;
        ConversationInfo conversationInfoM33860Y;
        List<String> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        ArrayList arrayList = new ArrayList();
        try {
            listM38244d = C10019i.m38244d();
        } catch (Exception e11) {
            e11.printStackTrace();
            listM38244d = null;
        }
        if (listM38244d == null) {
            return;
        }
        for (C0138e c0138e : listM38244d) {
            if (!c0138e.m687g() && (conversationInfoM33860Y = m33860Y(true, c0138e, arrayList, listSynchronizedList, 0)) != null && conversationInfoM33860Y.getType() > 0 && conversationInfoM33860Y.getType() != 11) {
                list_conversation.add(conversationInfoM33860Y);
            }
        }
        m33800E1(arrayList);
        m33814I1(listSynchronizedList);
    }

    /* renamed from: Q */
    public void m33839Q() {
        ConcurrentHashMap<String, Boolean> concurrentHashMap = this.f29119a;
        if (concurrentHashMap == null) {
            return;
        }
        concurrentHashMap.clear();
        this.f29132n.edit().remove(f29107F).commit();
    }

    /* renamed from: R */
    public void m33842R(List<ConversationInfo> list) {
        if (this.f29132n == null || this.f29119a == null || list == null) {
            return;
        }
        for (ConversationInfo conversationInfo : list) {
            if (conversationInfo != null) {
                this.f29119a.remove(conversationInfo.getId());
            }
        }
        this.f29132n.edit().putString(f29107F, C41243d.m166798a().m107913D(this.f29119a)).apply();
    }

    /* renamed from: S1 */
    public final void m33847S1(List<String> listContactid, final boolean fromAllMyGroup, InterfaceC26057a listener) {
        if (listContactid == null || listContactid.isEmpty()) {
            return;
        }
        C24197p.m98584k(this.f29120b).m98591p("ConversationManager", listContactid, new x(fromAllMyGroup, listener));
    }

    /* renamed from: T1 */
    public void m33850T1(final EMConversation emConversation) {
        if (emConversation == null) {
            return;
        }
        new Thread(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.o1
            @Override // java.lang.Runnable
            public final void run() {
                C8768q1.m33741b(this.f29083a, emConversation);
            }
        }).start();
    }

    /* renamed from: U1 */
    public void m33852U1(final String groupId, final boolean silent, final InterfaceC0113c listener) {
        ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168550M(groupId, silent ? "1" : "0", "1").mo160392i(new m(listener));
    }

    /* renamed from: V1 */
    public final boolean m33854V1(C0139f emGroup) {
        if (emGroup == null || emGroup.m692d() == null) {
            return false;
        }
        EMGroup eMGroupM692d = emGroup.m692d();
        int memberCount = eMGroupM692d.getMemberCount();
        int size = eMGroupM692d.getAdminList().size();
        int size2 = eMGroupM692d.getMembers().size();
        if (memberCount != 0 && memberCount == size + size2 + 1) {
            return false;
        }
        if (emGroup.m692d().getMemberCount() <= 4 && !m33765o1(emGroup)) {
            return true;
        }
        m33731N(eMGroupM692d.getGroupId(), true);
        return false;
    }

    /* renamed from: W */
    public void m33855W(EMGroup emGroup) {
        if (emGroup == null) {
            return;
        }
        boolean zM33757l1 = m33757l1(emGroup);
        boolean zM33775t1 = m33775t1(emGroup);
        if ((m33767p1(emGroup) || zM33757l1 || zM33775t1) && this.f29122d.m32999h(emGroup.getGroupId()) == null) {
            m33916z0(emGroup);
        }
    }

    /* renamed from: W1 */
    public final boolean m33857W1(EMGroup emGroup) {
        return m33854V1(new C0139f(emGroup));
    }

    /* renamed from: X */
    public ConversationInfo m33858X(C0138e emConversation, ChatCourseInfo chatCourseInfo, List<String> list_contactid) {
        ConversationInfo conversationInfo = new ConversationInfo();
        conversationInfo.setType(11);
        conversationInfo.setImageResourse(C8207R.drawable.resource_course_logo);
        conversationInfo.setId(emConversation.m681a());
        C0139f c0139fM33295m0 = C8717g0.m33295m0(emConversation.m681a());
        if (!m33755k1(c0139fM33295m0) || C8717g0.m33258X0(c0139fM33295m0)) {
            conversationInfo.setTitle(chatCourseInfo.coursename);
        } else {
            conversationInfo.setTitle(c0139fM33295m0.m694f());
        }
        EMMessage eMMessageM685e = emConversation.m685e();
        if (eMMessageM685e == null) {
            return null;
        }
        conversationInfo.setChatCourseInfo(chatCourseInfo);
        conversationInfo.setLastMsgTime(eMMessageM685e.getMsgTime());
        conversationInfo.setUnReadCount(emConversation.m686f());
        if (!chatCourseInfo.isTeacher() || TextUtils.isEmpty(chatCourseInfo.getClazzName())) {
            conversationInfo.setContent(m33836P0(emConversation, list_contactid, conversationInfo));
        } else {
            conversationInfo.setContent(new SpannableString(chatCourseInfo.getClazzName()));
        }
        if (m33908u1(emConversation)) {
            conversationInfo.setNoDisturbing(true);
        }
        if (m33884i1(conversationInfo.getId())) {
            conversationInfo.setAtMe(true);
        }
        conversationInfo.setMyCareMessage(m33887j1(emConversation));
        if (m33789A1(conversationInfo.getId())) {
            conversationInfo.setReplyMe(true);
        }
        return conversationInfo;
    }

    /* renamed from: Z1 */
    public void m33864Z1(EMConversation emConversation, int unReadCount) {
        EMConversation eMConversationM682b;
        if (emConversation == null) {
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "onAllMessagesAsRead error ");
            return;
        }
        int unreadMsgCount = emConversation.getUnreadMsgCount();
        ConversationInfo conversationInfoM33493c = C8738k1.m33490d().m33493c(emConversation.conversationId(), false);
        if (conversationInfoM33493c != null && conversationInfoM33493c.getEmConversation() != null && (eMConversationM682b = conversationInfoM33493c.getEmConversation().m682b()) != null) {
            int unreadMsgCount2 = eMConversationM682b.getUnreadMsgCount();
            eMConversationM682b.markAllMessagesAsRead();
            conversationInfoM33493c.setUnReadCount(0);
            if (!eMConversationM682b.equals(emConversation)) {
                C8738k1.m33490d().m33494e(emConversation.conversationId());
                C6335d.m22919d().m23008u().mo22907e("ConversationManager", unreadMsgCount2 + " = error = conversation change = " + eMConversationM682b + " = " + emConversation);
            }
        }
        if (unReadCount == 0 && unreadMsgCount == 0) {
            return;
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28120p));
        eMMessageCreateSendMessage.setTo(EMClient.getInstance().getCurrentUser());
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
        eMMessageCreateSendMessage.setAttribute(C33662k.f128576m, unReadCount);
        EMMessage lastMessage = emConversation.getLastMessage();
        if (lastMessage == null) {
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "onAllMessagesAsRead . null = " + unreadMsgCount + " ; id= " + emConversation.conversationId() + " = " + unReadCount);
            return;
        }
        eMMessageCreateSendMessage.setAttribute("messageId", lastMessage.getMsgId());
        eMMessageCreateSendMessage.setAttribute("timestamp", lastMessage.getMsgTime());
        eMMessageCreateSendMessage.setAttribute("conversationId", emConversation.conversationId());
        eMMessageCreateSendMessage.setAttribute("conversationType", emConversation.getType() == EMConversation.EMConversationType.GroupChat ? 1 : 0);
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
        C6335d.m22919d().m23008u().mo22909i("ConversationManager", "onAllMessagesAsRead send = " + unreadMsgCount + " ; id= " + emConversation.conversationId() + " = " + unReadCount + " msgID = " + eMMessageCreateSendMessage.getMsgId());
    }

    /* renamed from: c1 */
    public List<ConversationInfo> m33869c1() {
        RemindBean remindBeanM156554e;
        List<MessageSpecies> listM34294x = this.f29125g.m34294x();
        ArrayList arrayList = new ArrayList();
        ConversationInfo conversationInfo = new ConversationInfo();
        conversationInfo.setTitle(this.f29120b.getString(C8207R.string.in_box));
        conversationInfo.setType(3);
        MessageSpecies messageSpeciesM34295y = this.f29125g.m34295y();
        if (messageSpeciesM34295y.getId() != 0) {
            conversationInfo.setId(messageSpeciesM34295y.getId() + "");
        } else {
            conversationInfo.setId(UUID.randomUUID().toString());
        }
        conversationInfo.setUnReadCount(messageSpeciesM34295y.getNoRead());
        conversationInfo.setLastMsgTime(messageSpeciesM34295y.getUpdateTime());
        conversationInfo.setShowNum(messageSpeciesM34295y.getShowNum());
        arrayList.add(conversationInfo);
        if (listM34294x != null && !listM34294x.isEmpty()) {
            for (MessageSpecies messageSpecies : new ArrayList(listM34294x)) {
                if (messageSpecies != null && messageSpecies.getAllCount() != 0) {
                    ConversationInfo conversationInfo2 = new ConversationInfo();
                    conversationInfo2.setId(messageSpecies.getId() + "");
                    conversationInfo2.setPic(messageSpecies.getLogo());
                    conversationInfo2.setTitle(messageSpecies.getName());
                    conversationInfo2.setShowNum(messageSpecies.getShowNum());
                    if (!TextUtils.isEmpty(messageSpecies.getSubtitle())) {
                        conversationInfo2.setContent(new SpannableString(messageSpecies.getSubtitle()));
                    }
                    conversationInfo2.setUnReadCount(messageSpecies.getNoRead());
                    conversationInfo2.setLastMsgTime(messageSpecies.getUpdateTime());
                    conversationInfo2.setType(ConversationInfo.convertFromMessageSpeciesType(messageSpecies.getType()));
                    conversationInfo2.setTagObj2(messageSpecies);
                    if (messageSpecies.getType() == 1) {
                        conversationInfo2.setId(messageSpecies.getUniqueId());
                        conversationInfo2.setType(10);
                    } else if (messageSpecies.getType() != 7 && messageSpecies.getType() == 13) {
                        messageSpecies.setNoRead(this.f29125g.m34268A());
                        conversationInfo2.setUnReadCount(this.f29125g.m34268A());
                        try {
                            remindBeanM156554e = C38004i.m156554e(this.f29120b);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            remindBeanM156554e = null;
                        }
                        if (remindBeanM156554e != null) {
                            conversationInfo2.setContent(new SpannableString(remindBeanM156554e.getRemindContent()));
                            conversationInfo2.setLastMsgTime(remindBeanM156554e.getCreatTime().longValue());
                        }
                    }
                    if (conversationInfo2.getType() > 0) {
                        arrayList.add(conversationInfo2);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d0 */
    public LiveData<List<ConversationInfo>> m33870d0(boolean loadFromServer, boolean withOutCouseChat) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        f29102A.execute(new t(loadFromServer, withOutCouseChat, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: e1 */
    public int m33873e1(EMConversation conversationInfo) {
        if (conversationInfo == null) {
            return 0;
        }
        int unreadMsgCount = conversationInfo.getUnreadMsgCount();
        return (unreadMsgCount != 0 || TextUtils.isEmpty(conversationInfo.conversationId())) ? unreadMsgCount : m33876f1(conversationInfo.conversationId());
    }

    /* renamed from: f0 */
    public List<ConversationInfo> m33875f0(List<C0139f> listGroup, MutableLiveData<List<ConversationInfo>> liveData) {
        if (listGroup == null) {
            return null;
        }
        m33792B2(listGroup);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<ConversationInfo> listM33877g0 = m33877g0(listGroup, arrayList, arrayList2);
        C6335d.m22919d().m23008u().mo22909i("ConversationManager", "convertGroupList list_groupid = " + arrayList.size());
        m33807G1(arrayList, true, new u(liveData, listGroup, arrayList2));
        m33822K1(arrayList2, true, new w(liveData, listGroup, arrayList2));
        if (liveData != null) {
            liveData.postValue(listM33877g0);
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("convertGroupList...3 = ");
            sb2.append(listM33877g0 == null ? 0 : listM33877g0.size());
            abstractC6346oM23008u.mo22909i("ConversationManager", sb2.toString());
        }
        return listM33877g0;
    }

    /* renamed from: g0 */
    public final List<ConversationInfo> m33877g0(List<C0139f> listGroup, List<String> list_groupid, List<String> listPerson) {
        if (listGroup == null) {
            return null;
        }
        if (list_groupid == null) {
            list_groupid = new ArrayList<>();
        }
        if (listPerson == null) {
            listPerson = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList();
        for (C0139f c0139f : listGroup) {
            C0139f c0139fM33295m0 = C8717g0.m33295m0(c0139f.m693e());
            if (c0139fM33295m0 != null) {
                c0139f = c0139fM33295m0;
            }
            ConversationInfo conversationInfoM33862Z = m33862Z(c0139f, listPerson);
            if (conversationInfoM33862Z != null) {
                conversationInfoM33862Z.setShowNum(c0139f.m696h());
                arrayList.add(conversationInfoM33862Z);
                boolean z11 = false;
                if (conversationInfoM33862Z.getListPic() == null) {
                    boolean zM33765o1 = m33765o1(c0139f);
                    if (!m33755k1(c0139f) && !zM33765o1) {
                        z11 = true;
                    }
                }
                if (c0139f.m696h() == 0 || z11) {
                    list_groupid.add(c0139f.m693e());
                    C6335d.m22919d().m23008u().mo22909i("ConversationManager", "convertGroupList... add = " + c0139f.m693e());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: g1 */
    public final void m33878g1(List<ConversationInfo> list, boolean rmoveFromRoot) {
        if (list == null) {
            return;
        }
        this.f29127i.m32750K();
        int i11 = 0;
        while (i11 < list.size()) {
            if (this.f29127i.m32771h(list.get(i11)) && rmoveFromRoot) {
                list.remove(i11);
                i11--;
            }
            i11++;
        }
        list.addAll(this.f29127i.m32743C());
    }

    /* renamed from: g2 */
    public final void m33879g2(List<C0139f> listEmGroup) {
        if (listEmGroup != null) {
            for (int size = listEmGroup.size() - 1; size >= 0; size--) {
                if (m33765o1(listEmGroup.get(size))) {
                    listEmGroup.remove(size);
                }
            }
        }
    }

    /* renamed from: h1 */
    public final List<MessageSearchResult> m33881h1(List<EMMessage> list, String kw2) {
        String message;
        if (list == null) {
            return new ArrayList();
        }
        HashMap map = new HashMap();
        for (EMMessage eMMessage : list) {
            if (TextUtils.isEmpty(eMMessage.getStringAttribute(C8560b.f28090a, null)) && TextUtils.isEmpty(eMMessage.getStringAttribute("attachment", null)) && !eMMessage.getBooleanAttribute(C8560b.f28094c, false) && TextUtils.isEmpty(eMMessage.getStringAttribute("expression_id", null)) && TextUtils.isEmpty(eMMessage.getStringAttribute("temp_video_path", null)) && eMMessage.getType() == EMMessage.Type.TXT && (message = ((EMTextMessageBody) eMMessage.getBody()).getMessage()) != null && message.contains(kw2)) {
                String strConversationId = eMMessage.conversationId();
                if (!TextUtils.isEmpty(strConversationId)) {
                    if (((MessageSearchResult) map.get(strConversationId)) == null) {
                        MessageSearchResult messageSearchResult = new MessageSearchResult();
                        messageSearchResult.setId(strConversationId);
                        int i11 = 1;
                        if (eMMessage.getChatType() == EMMessage.ChatType.Chat) {
                            ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(this.f29120b).m139874Q(strConversationId);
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
                                boolean zM33755k1 = m33755k1(c0139fM33295m0);
                                ChatCourseInfo chatCourseInfoM33905t0 = (m33765o1(c0139fM33295m0) || zM33755k1) ? m33905t0(strConversationId) : null;
                                if (chatCourseInfoM33905t0 != null) {
                                    messageSearchResult.setTitle(chatCourseInfoM33905t0.getCoursename());
                                    messageSearchResult.setChatCourseInfo(chatCourseInfoM33905t0);
                                    messageSearchResult.setImageResource(zM33755k1 ? C8207R.drawable.icon_class_chat : C8207R.drawable.resource_course_logo);
                                    messageSearchResult.setIconType(2);
                                    messageSearchResult.setConversationType(2);
                                    i11 = 11;
                                } else {
                                    messageSearchResult.setTitle(m33733O0(this.f29120b).m33799E0(c0139fM33295m0));
                                    messageSearchResult.setListPic(m33733O0(this.f29120b).m33813I0(c0139fM33295m0, null));
                                    messageSearchResult.setIconType(1);
                                    messageSearchResult.setConversationType(1);
                                    if (m33773s1(c0139fM33295m0)) {
                                        messageSearchResult.setChatCourseInfo(m33905t0(strConversationId));
                                    }
                                }
                            } else {
                                messageSearchResult.setTitle(this.f29120b.getString(C8207R.string.student_group_chat));
                                messageSearchResult.setImageResource(C8207R.drawable.ic_default_group_avatar);
                                messageSearchResult.setIconType(2);
                                messageSearchResult.setConversationType(1);
                            }
                            i11 = 2;
                        }
                        ConversationInfo conversationInfo = new ConversationInfo();
                        conversationInfo.setId(strConversationId);
                        conversationInfo.setType(i11);
                        C8692b2.m32942s(this.f29120b).m32963x(conversationInfo);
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

    /* renamed from: i0 */
    public ConversationInfo m33883i0(ContactPersonInfo personInfo, boolean fromSearch) {
        if (personInfo == null) {
            return null;
        }
        ConversationInfo conversationInfo = new ConversationInfo();
        conversationInfo.setId(personInfo.getUid());
        conversationInfo.setPic(personInfo.getPic());
        conversationInfo.setLastMsgTime(0L);
        conversationInfo.setUnReadCount(0);
        conversationInfo.setFullpinyin(personInfo.getFullpinyin());
        conversationInfo.setTitle(m33762n0(personInfo, fromSearch));
        String description = personInfo.getDescription();
        if (!TextUtils.isEmpty(description)) {
            conversationInfo.setContent(new SpannableString(description));
        } else if (!TextUtils.isEmpty(personInfo.getDept())) {
            conversationInfo.setContent(new SpannableString(personInfo.getDept()));
        }
        if (personInfo.getType() == 11) {
            conversationInfo.setType(16);
            return conversationInfo;
        }
        if (personInfo.getType() == 14) {
            conversationInfo.setType(27);
            return conversationInfo;
        }
        if (personInfo.getCata() == 1 || personInfo.getCata() == 16) {
            conversationInfo.setType(28);
            return conversationInfo;
        }
        if (personInfo.getCata() == 17 || personInfo.getCata() == 2) {
            conversationInfo.setType(29);
            return conversationInfo;
        }
        conversationInfo.setType(8);
        return conversationInfo;
    }

    /* renamed from: i1 */
    public final boolean m33884i1(String groupName) {
        List<String> listM33357b0 = C8717g0.m33312u0(this.f29120b.getApplicationContext()).m33357b0(groupName);
        return (listM33357b0 == null || listM33357b0.isEmpty()) ? false : true;
    }

    /* renamed from: j0 */
    public List<ConversationInfo> m33886j0(List<ConversationInfo> list_conversation_temp, List<ContactPersonInfo> listPersonInfo) {
        ConversationInfo conversationInfoM33880h0;
        ArrayList arrayList = new ArrayList();
        if (list_conversation_temp != null && !list_conversation_temp.isEmpty()) {
            for (int i11 = 0; i11 < list_conversation_temp.size(); i11++) {
                ConversationInfo conversationInfo = list_conversation_temp.get(i11);
                if (conversationInfo.getType() == 1) {
                    arrayList.add(conversationInfo.getId());
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (listPersonInfo != null && listPersonInfo.size() > 0) {
            for (int i12 = 0; i12 < listPersonInfo.size(); i12++) {
                ContactPersonInfo contactPersonInfo = listPersonInfo.get(i12);
                if (!arrayList.contains(contactPersonInfo.getUid()) && (conversationInfoM33880h0 = m33880h0(contactPersonInfo)) != null) {
                    conversationInfoM33880h0.setId(contactPersonInfo.getPuid());
                    arrayList2.add(conversationInfoM33880h0);
                }
            }
        }
        return arrayList2;
    }

    /* renamed from: j1 */
    public final boolean m33887j1(C0138e emConversation) {
        ConversationInfo conversationInfoFromJsonStr;
        if (emConversation == null || emConversation.m682b() == null) {
            return false;
        }
        try {
            conversationInfoFromJsonStr = ConversationInfo.fromJsonStr(emConversation.m682b().getExtField());
        } catch (Exception e11) {
            e11.printStackTrace();
            conversationInfoFromJsonStr = null;
        }
        if (conversationInfoFromJsonStr != null) {
            return conversationInfoFromJsonStr.isMyCareMessage();
        }
        return false;
    }

    /* renamed from: j2 */
    public List<ContactPersonInfo> m33888j2(String kw2) {
        ContactPersonInfo contactPersonInfo;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        m33838P2(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (ConversationInfo conversationInfo : arrayList2) {
            if (!TextUtils.isEmpty(conversationInfo.getTitle()) && conversationInfo.getTitle().contains(kw2)) {
                arrayList3.add(conversationInfo);
            }
        }
        if (!arrayList3.isEmpty()) {
            m33915y2(arrayList3);
            for (ConversationInfo conversationInfo2 : arrayList3) {
                Parcelable tagObj = conversationInfo2.getTagObj();
                if (tagObj == null || !(tagObj instanceof ContactPersonInfo)) {
                    contactPersonInfo = new ContactPersonInfo();
                    contactPersonInfo.setUid(conversationInfo2.getId());
                    contactPersonInfo.setName(conversationInfo2.getTitle());
                } else {
                    contactPersonInfo = (ContactPersonInfo) tagObj;
                }
                contactPersonInfo.setType(19);
                contactPersonInfo.setLastReadTime(conversationInfo2.getLastMsgTime());
                arrayList.add(contactPersonInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: l0 */
    public void m33891l0(final String groupId, final JSONObject detailJson, final InterfaceC26057a listener) {
        String string;
        if (detailJson != null) {
            JSONObject jSONObjectOptJSONObject = detailJson.optJSONObject("courseInfo");
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.remove("imageUrl");
            }
            string = detailJson.toString();
        } else {
            string = "";
        }
        m33889k0(groupId, string, listener);
    }

    /* renamed from: l2 */
    public List<ConversationInfo> m33892l2(List<ConversationInfo> listConversation, String kw2, boolean onlyMyGroup) {
        ContactPersonInfo contactPersonInfo;
        String strM33762n0;
        if (listConversation == null) {
            listConversation = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(kw2)) {
            return listConversation;
        }
        if (!listConversation.isEmpty()) {
            String uid = AccountManager.m97946E().m97969F().getUid();
            for (int i11 = 0; i11 < listConversation.size(); i11++) {
                ConversationInfo conversationInfo = listConversation.get(i11);
                InterfaceC40497b interfaceC40497b = this.f29123e;
                if (interfaceC40497b != null && interfaceC40497b.isCanceled()) {
                    break;
                }
                if (conversationInfo.getType() != 11 && conversationInfo.getType() != 21) {
                    if (conversationInfo.getType() != 1 && conversationInfo.getType() != 2) {
                        arrayList.add(conversationInfo);
                    }
                    EMConversation conversation = EMClient.getInstance().chatManager().getConversation(conversationInfo.getId());
                    if (conversation != null) {
                        if (conversation.isGroup()) {
                            C0139f c0139fM33295m0 = C8717g0.m33295m0(conversation.conversationId());
                            if (c0139fM33295m0 != null && (!onlyMyGroup || c0139fM33295m0.m698j().equals(uid))) {
                                if (!TextUtils.isEmpty(c0139fM33295m0.m694f()) && c0139fM33295m0.m694f().contains(kw2)) {
                                    arrayList.add(conversationInfo);
                                } else if (conversationInfo.getTitle().contains(kw2)) {
                                    arrayList.add(conversationInfo);
                                }
                            }
                        } else if (!onlyMyGroup && (contactPersonInfo = (ContactPersonInfo) C33968n.m137220a(null, new c(conversation))) != null && (strM33762n0 = m33762n0(contactPersonInfo, true)) != null && strM33762n0.contains(kw2)) {
                            arrayList.add(conversationInfo);
                        }
                    }
                } else if (!TextUtils.isEmpty(conversationInfo.getTitle()) && conversationInfo.getTitle().contains(kw2)) {
                    arrayList.add(conversationInfo);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: m2 */
    public List<ConversationInfo> m33893m2(List<ConversationInfo> listConversation, List<ConversationInfo> singleChat, List<ConversationInfo> groupChat, String kw2, boolean onlyMyGroup) {
        ContactPersonInfo contactPersonInfo;
        String strM33762n0;
        if (listConversation == null) {
            listConversation = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(kw2)) {
            return listConversation;
        }
        if (!listConversation.isEmpty()) {
            String uid = AccountManager.m97946E().m97969F().getUid();
            for (int i11 = 0; i11 < listConversation.size(); i11++) {
                ConversationInfo conversationInfo = listConversation.get(i11);
                InterfaceC40497b interfaceC40497b = this.f29123e;
                if (interfaceC40497b != null && interfaceC40497b.isCanceled()) {
                    break;
                }
                if (conversationInfo.getType() != 11 && conversationInfo.getType() != 21) {
                    if (conversationInfo.getType() != 1 && conversationInfo.getType() != 2) {
                        arrayList.add(conversationInfo);
                        m33812I(conversationInfo, singleChat, groupChat);
                    }
                    EMConversation conversation = EMClient.getInstance().chatManager().getConversation(conversationInfo.getId());
                    if (conversation != null) {
                        if (conversation.isGroup()) {
                            C0139f c0139fM33295m0 = C8717g0.m33295m0(conversation.conversationId());
                            if (c0139fM33295m0 != null && (!onlyMyGroup || c0139fM33295m0.m698j().equals(uid))) {
                                if (!TextUtils.isEmpty(c0139fM33295m0.m694f()) && c0139fM33295m0.m694f().contains(kw2)) {
                                    arrayList.add(conversationInfo);
                                    m33812I(conversationInfo, singleChat, groupChat);
                                } else if (!TextUtils.isEmpty(conversationInfo.getTitle()) && conversationInfo.getTitle().contains(kw2)) {
                                    arrayList.add(conversationInfo);
                                    m33812I(conversationInfo, singleChat, groupChat);
                                }
                            }
                        } else if (!onlyMyGroup && (contactPersonInfo = (ContactPersonInfo) C33968n.m137220a(null, new b(conversation))) != null && (strM33762n0 = m33762n0(contactPersonInfo, true)) != null && strM33762n0.contains(kw2)) {
                            arrayList.add(conversationInfo);
                            m33812I(conversationInfo, singleChat, groupChat);
                        }
                    }
                } else if (!TextUtils.isEmpty(conversationInfo.getTitle()) && conversationInfo.getTitle().contains(kw2)) {
                    arrayList.add(conversationInfo);
                    m33812I(conversationInfo, singleChat, groupChat);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: o0 */
    public List<ConversationInfo> m33895o0() {
        List<ConversationInfo> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        try {
            m33831N2(listSynchronizedList);
            m33811H2(listSynchronizedList, "", false, "");
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "getAllConversationInfo..  finish = " + listSynchronizedList.size());
            return listSynchronizedList;
        } catch (IllegalStateException e11) {
            e11.printStackTrace();
            return listSynchronizedList;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
    /* renamed from: q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m33899q0() {
        int iM33871d1;
        ArrayList<EMConversation> arrayList;
        try {
            Iterator<ConversationInfo> it = m33869c1().iterator();
            iM33871d1 = 0;
            while (it.hasNext()) {
                try {
                    iM33871d1 += m33871d1(it.next());
                } catch (Exception e11) {
                    e = e11;
                    C6335d.m22919d().m23008u().mo22903b("ConversationManager", "getAllUnReadMsgCount1 err", e);
                    arrayList = new ArrayList(EMClient.getInstance().chatManager().getAllConversations().values());
                    if (!C33960f.m137131g(arrayList)) {
                    }
                }
            }
        } catch (Exception e12) {
            e = e12;
            iM33871d1 = 0;
        }
        arrayList = new ArrayList(EMClient.getInstance().chatManager().getAllConversations().values());
        if (!C33960f.m137131g(arrayList)) {
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "getAllUnReadMsgCount1 null EM=" + iM33871d1);
            return iM33871d1;
        }
        for (EMConversation eMConversation : arrayList) {
            if (!m33910v1(eMConversation)) {
                char c11 = (eMConversation.getUnreadMsgCount() == 0 && C8773r1.m33936c(this.f29120b).m33939d(eMConversation.conversationId())) ? (char) 0 : (char) 1;
                if (eMConversation.isGroup() && m33773s1(C8717g0.m33295m0(eMConversation.conversationId()))) {
                    c11 = 65535;
                }
                int iM33873e1 = c11 == 1 ? m33873e1(eMConversation) : c11 == 65535 ? m33876f1(eMConversation.conversationId()) : 0;
                iM33871d1 += iM33873e1;
                if (iM33873e1 > 0) {
                    C6335d.m22919d().m23008u().mo22909i("ConversationManager", "conversationInfo1 is =" + eMConversation.conversationId() + " ; converUnreadCount = " + iM33873e1);
                }
            }
        }
        return iM33871d1;
    }

    /* renamed from: q2 */
    public LiveData<List<ConversationInfo>> m33900q2(String kw2, boolean withOutCouseChat) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        f29102A.execute(new r(withOutCouseChat, kw2, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: r0 */
    public final Spannable m33901r0(String conversionId) {
        String string = this.f29132n.getString("message_" + conversionId, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        if (string.length() > 90) {
            string = string.substring(0, 90);
        }
        return new SpannableStringBuilder(string);
    }

    /* renamed from: s2 */
    public List<MessageSearchResult> m33904s2(String kw2) {
        this.f29142x = kw2;
        new MutableLiveData();
        InterfaceC40497b interfaceC40497b = this.f29141w;
        if (interfaceC40497b != null) {
            interfaceC40497b.cancel();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(EMClient.getInstance().chatManager().getAllConversations().values());
        long jCurrentTimeMillis = System.currentTimeMillis() + 10000;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            EMConversation eMConversation = (EMConversation) it.next();
            if (this.f29141w.isCanceled() || !(TextUtils.equals(kw2, this.f29142x) || TextUtils.isEmpty(this.f29142x))) {
                C6335d.m22919d().mo22905d("ConversationManager", "searchMessageRecord....return");
                return new ArrayList();
            }
            String str = kw2;
            arrayList.addAll(m33881h1(eMConversation.searchMsgFromDB(str, jCurrentTimeMillis, 50, (String) null, EMConversation.EMSearchDirection.UP), str));
            kw2 = str;
        }
        return arrayList;
    }

    /* renamed from: t0 */
    public final ChatCourseInfo m33905t0(String conversationId) {
        ConversationInfo conversationInfoFromJsonStr;
        Clazz clazzM33000i = C8698c2.m32992l(this.f29120b).m33000i(conversationId);
        if (clazzM33000i != null && clazzM33000i.course != null) {
            return m33739a0(clazzM33000i);
        }
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(conversationId);
        if (conversation == null || (conversationInfoFromJsonStr = ConversationInfo.fromJsonStr(conversation.getExtField())) == null) {
            return null;
        }
        return conversationInfoFromJsonStr.getChatCourseInfo();
    }

    /* renamed from: t2 */
    public void m33906t2(List<ContactPersonInfo> listPerson) {
        if (listPerson == null || listPerson.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        m33838P2(arrayList);
        if (!arrayList.isEmpty()) {
            m33915y2(arrayList);
            for (ConversationInfo conversationInfo : arrayList) {
                map.put(conversationInfo.getId(), Long.valueOf(conversationInfo.getLastMsgTime()));
            }
        }
        for (int i11 = 0; i11 < listPerson.size(); i11++) {
            ContactPersonInfo contactPersonInfo = listPerson.get(i11);
            Long l11 = (Long) map.get(contactPersonInfo.getUid());
            if (l11 != null) {
                contactPersonInfo.setLastReadTime(l11.longValue());
                contactPersonInfo.setType(19);
            }
        }
        d dVar = new d();
        System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
        try {
            Collections.sort(listPerson, dVar);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e("ConversationManager", "searchSingleChatContact error", e11);
        }
    }

    /* renamed from: u1 */
    public final boolean m33908u1(C0138e emConversation) {
        if (emConversation == null) {
            return false;
        }
        return emConversation.m682b() != null ? m33910v1(emConversation.m682b()) : m33782w1(emConversation.m687g(), emConversation.m681a());
    }

    /* renamed from: v1 */
    public final boolean m33910v1(EMConversation emConversation) {
        if (emConversation == null) {
            return false;
        }
        return C20714f.m81888r(emConversation);
    }

    /* renamed from: x0 */
    public List<C0138e> m33911x0(List<C0138e> listAllEmConversation) {
        ArrayList arrayList = new ArrayList();
        if (listAllEmConversation != null && !listAllEmConversation.isEmpty()) {
            for (C0138e c0138e : listAllEmConversation) {
                InterfaceC40497b interfaceC40497b = this.f29123e;
                if (interfaceC40497b != null && interfaceC40497b.isCanceled()) {
                    return new ArrayList();
                }
                if (c0138e.m687g()) {
                    C0139f c0139fM33295m0 = C8717g0.m33295m0(c0138e.m681a());
                    if (m33765o1(c0139fM33295m0) || m33755k1(c0139fM33295m0)) {
                        arrayList.add(c0138e);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: x2 */
    public void m33912x2(InterfaceC40497b task) {
        this.f29123e = task;
    }

    /* renamed from: y0 */
    public ChatCourseInfo m33913y0(C0139f emGroup) {
        if (emGroup == null) {
            return null;
        }
        return m33916z0(emGroup.m692d());
    }

    /* renamed from: y1 */
    public boolean m33914y1(String groupName) {
        List<String> listM33365s0 = C8717g0.m33312u0(this.f29120b.getApplicationContext()).m33365s0(groupName);
        return (listM33365s0 == null || listM33365s0.isEmpty()) ? false : true;
    }

    /* renamed from: z1 */
    public boolean m33917z1(EMMessage emMessage) {
        String stringAttribute = emMessage.getStringAttribute("attachment", null);
        if (TextUtils.isEmpty(stringAttribute)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(stringAttribute);
            if (jSONObject.optInt("attachmentType") == 25) {
                if (jSONObject.optJSONObject("att_web").optInt("type") == 1) {
                    return true;
                }
            }
            return false;
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().m23008u().mo22908e("ConversationManager", (String) null, e11);
            return false;
        }
    }

    /* renamed from: z2 */
    public void m33918z2(List<ConversationInfo> list, boolean fromSearch) {
        if (list == null) {
            return;
        }
        this.f29121c.m32964y(list);
        e eVar = new e(fromSearch);
        System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
        try {
            Collections.sort(list, eVar);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e("ConversationManager", "sortConversationList error", e11);
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < list.size() && list.get(i11).getTop() > 0) {
            i12 = i11 + 1;
            i11 = i12;
        }
        int i13 = i12 + 20;
        if (list.size() <= i13) {
            return;
        }
        SparseArray sparseArray = new SparseArray();
        for (int i14 = i12; i14 < list.size(); i14++) {
            ConversationInfo conversationInfo = list.get(i14);
            if (conversationInfo.getType() == 3 || conversationInfo.getType() == 15 || conversationInfo.getType() == 22 || conversationInfo.getType() == 23) {
                sparseArray.put(i14, conversationInfo);
            }
        }
        int size = sparseArray.size();
        for (int i15 = 0; i15 < size; i15++) {
            int i16 = (i13 - size) + i15;
            if (sparseArray.keyAt(i15) > i16) {
                ConversationInfo conversationInfo2 = (ConversationInfo) sparseArray.valueAt(i15);
                list.remove(conversationInfo2);
                list.add(i16, conversationInfo2);
            }
        }
        int i17 = i12 + 5;
        sparseArray.clear();
        for (int i18 = 0; i18 < list.size(); i18++) {
            ConversationInfo conversationInfo3 = list.get(i18);
            if (conversationInfo3.getType() == 22) {
                sparseArray.put(i18, conversationInfo3);
            }
        }
        int size2 = sparseArray.size();
        for (int i19 = 0; i19 < size2; i19++) {
            int i21 = (i17 - size2) + i19;
            if (sparseArray.keyAt(i19) > i21) {
                ConversationInfo conversationInfo4 = (ConversationInfo) sparseArray.valueAt(i19);
                list.remove(conversationInfo4);
                list.add(i21, conversationInfo4);
            }
        }
    }

    public C8768q1(Context mContext) {
        this.f29120b = mContext;
        this.f29121c = C8692b2.m32942s(mContext);
        this.f29122d = C8698c2.m32992l(mContext);
        this.f29125g = new C8814z2(mContext);
        this.f29127i = ConversationFolderManager.m32731F(mContext);
        this.f29126h = C8744l2.m33520e(mContext);
        this.f29132n = mContext.getSharedPreferences("chat_info", 0);
        f29112K = ClazzCacheDatabase.m44398i(mContext).mo44399h();
        try {
            f29113L = C37768e.m155323q(mContext);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e("ConversationManager", "init ResCourseDao", e11);
        }
        String string = this.f29132n.getString(f29107F, "");
        if (!TextUtils.isEmpty(string)) {
            this.f29119a.putAll((Map) C41243d.m166798a().m107935r(string, Map.class));
        }
    }

    /* renamed from: N */
    public static void m33731N(String groupId, boolean needUpdate) {
        if (TextUtils.isEmpty(groupId)) {
            return;
        }
        m33729L(EMClient.getInstance().chatManager().getConversation(groupId, EMConversation.EMConversationType.GroupChat), needUpdate);
    }

    /* renamed from: N0 */
    public static C8768q1 m33732N0() {
        return m33733O0(C8104e.m30969l().m30979m());
    }

    /* renamed from: a */
    public static /* synthetic */ int m33738a(String str, ConversationInfo conversationInfo, ConversationInfo conversationInfo2) {
        String strM106844a = C26116v.m106844a(conversationInfo.getTitle());
        String strM106844a2 = C26116v.m106844a(conversationInfo2.getTitle());
        String strM106844a3 = C26116v.m106844a(conversationInfo.getFullpinyin());
        String strM106844a4 = C26116v.m106844a(conversationInfo2.getFullpinyin());
        int iM98586t = C24197p.m98586t(str, strM106844a, strM106844a2, strM106844a3, strM106844a4);
        if (iM98586t == 0) {
            return strM106844a3.compareTo(strM106844a4);
        }
        return iM98586t;
    }

    /* renamed from: b */
    public static /* synthetic */ void m33741b(C8768q1 c8768q1, EMConversation eMConversation) {
        c8768q1.getClass();
        c8768q1.m33864Z1(eMConversation, eMConversation.getUnreadMsgCount());
        eMConversation.markAllMessagesAsRead();
    }

    /* renamed from: c */
    public static /* synthetic */ Void m33743c(C8768q1 c8768q1, List list) {
        c8768q1.getClass();
        C24197p.m98584k(C8104e.m30969l().m30979m()).m98593r(list, c8768q1.new a(list));
        return null;
    }

    /* renamed from: v2 */
    public static void m33779v2(Context context, String uid, String message) {
        if (!TextUtils.isEmpty(uid) && !TextUtils.isEmpty(message)) {
            EMMessage eMMessageCreateTxtSendMessage = EMMessage.createTxtSendMessage(message, uid);
            eMMessageCreateTxtSendMessage.setChatType(EMMessage.ChatType.Chat);
            ChatRecordManager.m32615r1(context, eMMessageCreateTxtSendMessage);
        }
    }

    /* renamed from: w0 */
    public static List<EMConversation> m33781w0(String nameKw) {
        ChatCourseInfo chatCourseInfoM32999h;
        Context contextM24570a = C6759c.m24570a();
        ArrayList arrayList = new ArrayList();
        for (EMConversation eMConversation : new ArrayList(EMClient.getInstance().chatManager().getAllConversations().values())) {
            String strConversationId = eMConversation.conversationId();
            if (eMConversation.isGroup()) {
                EMGroup group = EMClient.getInstance().groupManager().getGroup(strConversationId);
                if (group != null) {
                    String strM33806G0 = m33733O0(contextM24570a).m33806G0(group);
                    if (m33757l1(group) && !C8717g0.m33260Y0(group)) {
                        strM33806G0 = group.getGroupName();
                    } else if (m33767p1(group) && (chatCourseInfoM32999h = C8698c2.m32992l(contextM24570a).m32999h(strConversationId)) != null && !C26117w.m106867s(chatCourseInfoM32999h.coursename)) {
                        strM33806G0 = chatCourseInfoM32999h.coursename;
                    }
                    if (strM33806G0 != null && strM33806G0.contains(nameKw)) {
                        arrayList.add(eMConversation);
                    }
                }
            } else {
                ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(contextM24570a).m139874Q(strConversationId);
                if (contactPersonInfoM139874Q != null && contactPersonInfoM139874Q.getName() != null && contactPersonInfoM139874Q.getName().contains(nameKw)) {
                    arrayList.add(eMConversation);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: w2 */
    public static void m33783w2(Context context, String name, String message) {
        List<ContactPersonInfo> listM139881X = C35189c.m139842N(context).m139881X(name);
        if (listM139881X.isEmpty()) {
            return;
        }
        Iterator<ContactPersonInfo> it = listM139881X.iterator();
        EMConversation conversation = null;
        while (it.hasNext()) {
            conversation = EMClient.getInstance().chatManager().getConversation(it.next().getUid());
            if (conversation != null) {
                break;
            }
        }
        if (conversation != null) {
            m33733O0(context).m33846S0(conversation.getLastMessage(), new ArrayList(), false, false);
            C10013f.m38221e(context, conversation.conversationId(), message);
            return;
        }
        C10013f.m38221e(context, listM139881X.get(0).getUid(), message);
    }

    /* renamed from: B0 */
    public boolean m33790B0(String id2) {
        if (TextUtils.isEmpty(id2)) {
            return false;
        }
        return m33849T0(id2);
    }

    /* renamed from: F0 */
    public String m33802F0(C0139f emGroup, boolean loadDb) {
        if (!C8717g0.m33258X0(emGroup)) {
            return emGroup.m694f();
        }
        ArrayList arrayList = new ArrayList(emGroup.m689a());
        arrayList.addAll(emGroup.m697i());
        if (arrayList.isEmpty()) {
            return "未命名";
        }
        if (!arrayList.contains(emGroup.m698j())) {
            arrayList.add(0, emGroup.m698j());
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            String str = (String) arrayList2.get(i12);
            ContactPersonInfo contactPersonInfoM98629e = C24201q.m98625c().m98629e(str);
            if (contactPersonInfoM98629e != null) {
                sb2.append(m33759m0(contactPersonInfoM98629e));
                sb2.append("、");
                i11++;
                if (i11 == 4 || i12 > 8) {
                    break;
                }
            } else if (loadDb) {
                m33820K(str);
            }
        }
        if (sb2.length() == 0) {
            return "未命名";
        }
        sb2.deleteCharAt(sb2.length() - 1);
        if (arrayList2.size() > 4) {
            sb2.append(C35212b.f133044f);
            return sb2.toString();
        }
        return sb2.toString();
    }

    /* renamed from: H */
    public void m33809H(String id2, boolean mark) {
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        if (!TextUtils.isEmpty(id2) && (concurrentHashMap = this.f29119a) != null) {
            if (mark) {
                concurrentHashMap.put(id2, Boolean.valueOf(mark));
            } else {
                concurrentHashMap.remove(id2);
            }
            this.f29132n.edit().putString(f29107F, C41243d.m166798a().m107913D(this.f29119a)).commit();
        }
    }

    /* renamed from: I */
    public final void m33812I(ConversationInfo conversationInfo, List<ConversationInfo> singleChat, List<ConversationInfo> groupChat) {
        if (conversationInfo.getType() != 2 && conversationInfo.getType() != 11) {
            if (singleChat != null) {
                singleChat.add(conversationInfo);
            }
        } else if (groupChat != null) {
            groupChat.add(conversationInfo);
        }
    }

    /* renamed from: J */
    public final void m33816J(String uid) {
        if (!TextUtils.isEmpty(uid)) {
            if (this.f29136r == null) {
                this.f29136r = new CopyOnWriteArrayList<>();
            }
            if (!this.f29136r.contains(String.valueOf(uid))) {
                C6335d.m22919d().m23008u().mo22909i("ConversationManager", "addToWaitLoad id = " + uid);
                this.f29136r.add(String.valueOf(uid));
            }
        }
    }

    /* renamed from: L1 */
    public final List<ContactPersonInfo> m33825L1(Context context, String kw2, List<ContactPersonInfo> listAttentionAll) {
        C6335d.m22919d().m23008u().mo22909i("ConversationManager", "loadSearchContact.通讯录.");
        if (TextUtils.isEmpty(kw2)) {
            return new ArrayList();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<ContactPersonInfo> listM98509h = C24190i.m98503i(context).m98509h(C35189c.m139842N(context).m139892h0(kw2));
        ArrayList arrayList = new ArrayList();
        if (listM98509h.size() > 500) {
            arrayList.addAll(listM98509h);
        } else {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "searchTime1:" + (jCurrentTimeMillis2 - jCurrentTimeMillis));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(listM98509h);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "searchTime2:" + (jCurrentTimeMillis3 - jCurrentTimeMillis2));
            ArrayList arrayList3 = new ArrayList();
            for (ContactPersonInfo contactPersonInfo : listAttentionAll) {
                if (contactPersonInfo.isSearchResult(kw2)) {
                    contactPersonInfo.setType(14);
                    int iIndexOf = arrayList2.indexOf(contactPersonInfo);
                    if (iIndexOf < 0) {
                        arrayList3.add(contactPersonInfo);
                    } else {
                        arrayList2.remove(iIndexOf);
                    }
                }
            }
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "searchTime3:" + (jCurrentTimeMillis4 - jCurrentTimeMillis3));
            arrayList.addAll(listM98509h);
            arrayList.addAll(arrayList3);
            jCurrentTimeMillis = jCurrentTimeMillis4;
        }
        long jCurrentTimeMillis5 = System.currentTimeMillis();
        C6335d.m22919d().m23008u().mo22909i("ConversationManager", "searchTime4:" + (jCurrentTimeMillis5 - jCurrentTimeMillis));
        return arrayList;
    }

    /* renamed from: M0 */
    public List<String> m33827M0(String conversationID, List<String> list_contactid) {
        if (TextUtils.isEmpty(conversationID)) {
            return null;
        }
        return m33817J0(C8717g0.m33295m0(conversationID), list_contactid, false);
    }

    /* renamed from: N2 */
    public final void m33831N2(List<ConversationInfo> list_all_conversation) {
        List<ConversationInfo> listM33869c1 = m33869c1();
        if (!listM33869c1.isEmpty()) {
            ConversationInfo conversationInfoM32747H = this.f29127i.m32747H(listM33869c1, true);
            if (conversationInfoM32747H != null) {
                listM33869c1.add(conversationInfoM32747H);
            }
            for (ConversationInfo conversationInfo : listM33869c1) {
                if (conversationInfo != null) {
                    list_all_conversation.add(conversationInfo);
                }
            }
        }
    }

    /* renamed from: P */
    public void m33835P(ConversationInfo conversationInfo) {
        if (conversationInfo.getTop() >= 0) {
            this.f29121c.m32956n(conversationInfo);
        } else {
            this.f29121c.m32955m(conversationInfo);
        }
    }

    /* renamed from: P1 */
    public void m33837P1() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.f29128j && jCurrentTimeMillis - this.f29129k >= 300) {
            C6335d.m22919d().m23008u().mo22909i("ConversationManager", "loadUnReadMsgCount...");
            this.f29128j = true;
            C40496a.m164887c().m31224b(new i(), f29103B).mo31205b(new h());
        } else {
            this.f29135q.removeMessages(1);
            this.f29135q.sendEmptyMessageDelayed(1, 300L);
        }
    }

    /* renamed from: S */
    public void m33845S() {
        C6335d.m22919d().m23008u().mo22909i("ConversationManager", "clearAllNoReadMsg markMessagesAsRead");
        Iterator<EMConversation> it = EMClient.getInstance().chatManager().getAllConversations().values().iterator();
        while (it.hasNext()) {
            m33850T1(it.next());
        }
        m33839Q();
        C17267s.m66908b(this.f29120b);
        this.f29125g.m34280i();
    }

    /* renamed from: T */
    public void m33848T() {
        C6335d.m22919d().m23008u().mo22909i("ConversationManager", "clearNoReadMsg markMessagesAsRead");
        Iterator<EMConversation> it = EMClient.getInstance().chatManager().getAllConversations().values().iterator();
        while (it.hasNext()) {
            m33850T1(it.next());
        }
        m33839Q();
        C17267s.m66908b(this.f29120b);
        this.f29125g.m34281j();
    }

    /* renamed from: T0 */
    public boolean m33849T0(String id2) {
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        if (!TextUtils.isEmpty(id2) && (concurrentHashMap = this.f29119a) != null) {
            return Boolean.TRUE.equals(concurrentHashMap.get(id2));
        }
        return false;
    }

    /* renamed from: V */
    public final ConversationInfo m33853V(boolean fromSearch, C0138e emConversation, List<String> list_groupid, List<String> list_contactid, boolean loadCourseInfoFromDB, boolean noNeedLoadGroupChat, boolean noNeedLoadSingleChat) {
        ChatCourseInfo chatCourseInfoM33913y0;
        if (emConversation.m682b().getType() == EMConversation.EMConversationType.ChatRoom) {
            return null;
        }
        ConversationInfo conversationInfoM33493c = C8738k1.m33490d().m33493c(emConversation.m681a(), true);
        if (conversationInfoM33493c == null) {
            conversationInfoM33493c = new ConversationInfo();
            conversationInfoM33493c.setId(emConversation.m681a());
            C8738k1.m33490d().m33491a(conversationInfoM33493c);
        }
        conversationInfoM33493c.setEmConversation(emConversation);
        EMMessage eMMessageM685e = emConversation.m685e();
        if (eMMessageM685e == null) {
            return null;
        }
        conversationInfoM33493c.setLastMsgTime(eMMessageM685e.getMsgTime());
        if (m33908u1(emConversation)) {
            conversationInfoM33493c.setNoDisturbing(true);
        }
        if (m33884i1(conversationInfoM33493c.getId())) {
            conversationInfoM33493c.setAtMe(true);
        }
        conversationInfoM33493c.setMyCareMessage(m33887j1(emConversation));
        if (m33789A1(conversationInfoM33493c.getId())) {
            conversationInfoM33493c.setReplyMe(true);
        }
        conversationInfoM33493c.setUnReadCount(emConversation.m686f());
        InterfaceC40497b interfaceC40497b = this.f29123e;
        if (interfaceC40497b != null && interfaceC40497b.isCanceled()) {
            return null;
        }
        if (emConversation.m687g()) {
            if (noNeedLoadGroupChat) {
                return null;
            }
            conversationInfoM33493c.setType(2);
            C0139f c0139fM33295m0 = C8717g0.m33295m0(emConversation.m681a());
            if (conversationInfoM33493c.getUnReadCount() == 0 && C8773r1.m33936c(this.f29120b).m33939d(conversationInfoM33493c.getId())) {
                conversationInfoM33493c.setShowNum(0);
            }
            if (m33773s1(c0139fM33295m0)) {
                conversationInfoM33493c.setShowNum(-1);
            }
            if (c0139fM33295m0 != null) {
                boolean zM33755k1 = m33755k1(c0139fM33295m0);
                if (!m33765o1(c0139fM33295m0) && !zM33755k1) {
                    if (m33769q1(c0139fM33295m0)) {
                        conversationInfoM33493c.setGroupGroup(true);
                    }
                } else {
                    if (loadCourseInfoFromDB && (chatCourseInfoM33913y0 = m33913y0(c0139fM33295m0)) != null) {
                        conversationInfoM33493c.setChatCourseInfo(chatCourseInfoM33913y0);
                        emConversation.m688h(conversationInfoM33493c.toJsonStr());
                    }
                    conversationInfoM33493c.setType(11);
                }
                int iM33277g0 = C8717g0.m33277g0(c0139fM33295m0);
                int iM33286j0 = C8717g0.m33286j0(c0139fM33295m0);
                if (((c0139fM33295m0.m689a() == null && c0139fM33295m0.m697i() == null) || iM33277g0 == 0 || (iM33277g0 != iM33286j0 && iM33286j0 < 4)) && list_groupid != null) {
                    list_groupid.add(emConversation.m681a());
                    return conversationInfoM33493c;
                }
            } else {
                conversationInfoM33493c.setTitle("未命名");
                if (list_groupid != null) {
                    list_groupid.add(emConversation.m681a());
                }
                return null;
            }
        } else {
            if (noNeedLoadSingleChat) {
                return null;
            }
            conversationInfoM33493c.setType(1);
            ContactPersonInfo contactPersonInfoM33863Z0 = m33863Z0(emConversation.m681a());
            if (contactPersonInfoM33863Z0 != null) {
                conversationInfoM33493c.setSmartService(contactPersonInfoM33863Z0.isSmartService());
                conversationInfoM33493c.setPic(contactPersonInfoM33863Z0.getPic());
                conversationInfoM33493c.setTitle(m33762n0(contactPersonInfoM33863Z0, fromSearch));
                conversationInfoM33493c.setTagObj(contactPersonInfoM33863Z0);
                return conversationInfoM33493c;
            }
            conversationInfoM33493c.setTitle(emConversation.m681a());
            if (!list_contactid.contains(emConversation.m681a())) {
                list_contactid.add(emConversation.m681a());
            }
        }
        return conversationInfoM33493c;
    }

    /* renamed from: Y */
    public final ConversationInfo m33860Y(boolean fromSearch, final C0138e emConversation, List<String> list_groupid, final List<String> list_contactid, int showStatus) {
        if (emConversation.m682b().getType() == EMConversation.EMConversationType.ChatRoom) {
            return null;
        }
        ConversationInfo conversationInfoM33493c = C8738k1.m33490d().m33493c(emConversation.m681a(), true);
        if (conversationInfoM33493c == null) {
            conversationInfoM33493c = new ConversationInfo();
            conversationInfoM33493c.setId(emConversation.m681a());
            C8738k1.m33490d().m33491a(conversationInfoM33493c);
        }
        EMMessage eMMessageM685e = emConversation.m685e();
        if (eMMessageM685e == null) {
            return null;
        }
        conversationInfoM33493c.setLastMsgTime(eMMessageM685e.getMsgTime());
        if (m33908u1(emConversation)) {
            conversationInfoM33493c.setNoDisturbing(true);
        }
        conversationInfoM33493c.setUnReadCount(emConversation.m686f());
        if (m33884i1(conversationInfoM33493c.getId())) {
            conversationInfoM33493c.setAtMe(true);
        }
        conversationInfoM33493c.setMyCareMessage(m33887j1(emConversation));
        if (m33789A1(conversationInfoM33493c.getId())) {
            conversationInfoM33493c.setReplyMe(true);
        }
        C40496a.m164887c().m31224b(new h0(emConversation, list_contactid, conversationInfoM33493c), f29102A).execute();
        InterfaceC40497b interfaceC40497b = this.f29123e;
        if (interfaceC40497b != null && interfaceC40497b.isCanceled()) {
            return null;
        }
        if (emConversation.m687g()) {
            conversationInfoM33493c.setType(2);
            C0139f c0139fM33295m0 = C8717g0.m33295m0(emConversation.m681a());
            if (conversationInfoM33493c.getUnReadCount() == 0 && C8773r1.m33936c(this.f29120b).m33939d(conversationInfoM33493c.getId())) {
                conversationInfoM33493c.setShowNum(0);
            }
            if (c0139fM33295m0 != null) {
                if (showStatus == 2) {
                    if (!c0139fM33295m0.m698j().equals(AccountManager.m97946E().m97969F().getUid())) {
                        return null;
                    }
                }
                if (m33765o1(c0139fM33295m0) || m33755k1(c0139fM33295m0)) {
                    return null;
                }
                conversationInfoM33493c.setListPic(m33813I0(c0139fM33295m0, list_contactid));
                conversationInfoM33493c.setTitle(m33799E0(c0139fM33295m0));
                if (m33773s1(c0139fM33295m0)) {
                    ChatCourseInfo chatCourseInfoM32999h = this.f29122d.m32999h(c0139fM33295m0.m693e());
                    if (chatCourseInfoM32999h == null) {
                        chatCourseInfoM32999h = m33913y0(c0139fM33295m0);
                    }
                    if (chatCourseInfoM32999h != null) {
                        conversationInfoM33493c.setChatCourseInfo(chatCourseInfoM32999h);
                        emConversation.m688h(conversationInfoM33493c.toJsonStr());
                    }
                    conversationInfoM33493c.setUnReadCount(0);
                }
                int iM33277g0 = C8717g0.m33277g0(c0139fM33295m0);
                int iM33286j0 = C8717g0.m33286j0(c0139fM33295m0);
                if (((c0139fM33295m0.m689a() == null && c0139fM33295m0.m697i() == null) || iM33277g0 == 0 || (iM33277g0 != iM33286j0 && iM33286j0 < 4)) && list_groupid != null) {
                    list_groupid.add(emConversation.m681a());
                    return conversationInfoM33493c;
                }
            } else {
                conversationInfoM33493c.setTitle("未命名");
                if (list_groupid != null) {
                    list_groupid.add(emConversation.m681a());
                }
                return null;
            }
        } else {
            if (showStatus != 0) {
                return null;
            }
            conversationInfoM33493c.setType(1);
            ContactPersonInfo contactPersonInfoM33863Z0 = m33863Z0(emConversation.m681a());
            if (contactPersonInfoM33863Z0 != null) {
                conversationInfoM33493c.setPic(contactPersonInfoM33863Z0.getPic());
                conversationInfoM33493c.setTitle(m33762n0(contactPersonInfoM33863Z0, fromSearch));
                conversationInfoM33493c.setTagObj(contactPersonInfoM33863Z0);
                return conversationInfoM33493c;
            }
            conversationInfoM33493c.setTitle(emConversation.m681a());
            if (!list_contactid.contains(emConversation.m681a())) {
                list_contactid.add(emConversation.m681a());
            }
        }
        return conversationInfoM33493c;
    }

    /* renamed from: Y0 */
    public ContactPersonInfo m33861Y0(String uid, boolean isSynchronized) {
        C35189c c35189cM139842N;
        ContactPersonInfo contactPersonInfoM98629e = C24201q.m98625c().m98629e(uid);
        if (contactPersonInfoM98629e == null) {
            if (isSynchronized && Looper.myLooper() != Looper.getMainLooper() && (c35189cM139842N = C35189c.m139842N(this.f29120b)) != null) {
                return c35189cM139842N.m139874Q(uid);
            }
            m33820K(uid);
        }
        return contactPersonInfoM98629e;
    }

    /* renamed from: Z0 */
    public ContactPersonInfo m33863Z0(String uid) {
        return m33859X0(uid);
    }

    /* renamed from: a2 */
    public Intent m33865a2(String msgId, String toUsername, String fromUsername, String groupChatId) {
        EMConversation conversation;
        ConversationInfo conversationInfoFromJsonStr;
        C6335d.m22919d().m23008u().mo22905d("ConversationManager", "onClickHXNotification openChatPage -- 1");
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (TextUtils.isEmpty(groupChatId)) {
            Intent intent = new Intent(this.f29120b, (Class<?>) ChattingActivity.class);
            if (!TextUtils.equals(fromUsername, uid)) {
                toUsername = fromUsername;
            }
            intent.putExtra("imUsername", toUsername);
            C6335d.m22919d().m23008u().mo22905d("ConversationManager", "onClickHXNotification openChatPage -- 2");
            return intent;
        }
        C0139f c0139fM33295m0 = C8717g0.m33295m0(groupChatId);
        if (c0139fM33295m0 == null) {
            C6335d.m22919d().m23008u().mo22905d("ConversationManager", "onClickHXNotification openChatPage -- 3");
            return null;
        }
        ChatCourseInfo chatCourseInfoM32999h = this.f29122d.m32999h(c0139fM33295m0.m693e());
        if (chatCourseInfoM32999h == null) {
            chatCourseInfoM32999h = m33913y0(c0139fM33295m0);
        }
        if (chatCourseInfoM32999h == null && (conversation = EMClient.getInstance().chatManager().getConversation(groupChatId)) != null) {
            String extField = conversation.getExtField();
            if (!TextUtils.isEmpty(extField) && (conversationInfoFromJsonStr = ConversationInfo.fromJsonStr(extField)) != null) {
                chatCourseInfoM32999h = conversationInfoFromJsonStr.getChatCourseInfo();
            }
        }
        Intent intent2 = new Intent();
        if (chatCourseInfoM32999h != null) {
            intent2.putExtra("chatCourseInfo", chatCourseInfoM32999h);
            intent2.putExtra("imGroupName", groupChatId);
            intent2.setClass(this.f29120b, CourseChatActivity.class);
            C6335d.m22919d().m23008u().mo22905d("ConversationManager", "onClickHXNotification openChatPage -- 4");
            return intent2;
        }
        intent2.putExtra("imGroupName", groupChatId);
        intent2.setClass(this.f29120b, ChattingActivity.class);
        C6335d.m22919d().m23008u().mo22905d("ConversationManager", "onClickHXNotification openChatPage -- 5");
        return intent2;
    }

    /* renamed from: b0 */
    public ConversationInfo m33866b0(String conversationId) {
        return m33868c0(EMClient.getInstance().chatManager().getConversation(conversationId, EMConversation.EMConversationType.GroupChat));
    }

    /* renamed from: b2 */
    public Intent m33867b2(String toUsername, boolean isGroup) {
        EMConversation conversation;
        ConversationInfo conversationInfoFromJsonStr;
        C6335d.m22919d().m23008u().mo22905d("ConversationManager", "openChatPage = " + toUsername + " group = " + isGroup);
        if (!isGroup) {
            Intent intent = new Intent(this.f29120b, (Class<?>) ChattingActivity.class);
            intent.putExtra("imUsername", toUsername);
            return intent;
        }
        C0139f c0139fM33295m0 = C8717g0.m33295m0(toUsername);
        if (c0139fM33295m0 == null) {
            C6335d.m22919d().m23008u().mo22905d("ConversationManager", "openChatPage emGroup null");
            return null;
        }
        ChatCourseInfo chatCourseInfoM32999h = this.f29122d.m32999h(c0139fM33295m0.m693e());
        if (chatCourseInfoM32999h == null) {
            chatCourseInfoM32999h = m33913y0(c0139fM33295m0);
        }
        if (chatCourseInfoM32999h == null && (conversation = EMClient.getInstance().chatManager().getConversation(toUsername)) != null) {
            String extField = conversation.getExtField();
            if (!TextUtils.isEmpty(extField) && (conversationInfoFromJsonStr = ConversationInfo.fromJsonStr(extField)) != null) {
                chatCourseInfoM32999h = conversationInfoFromJsonStr.getChatCourseInfo();
            }
        }
        Intent intent2 = new Intent();
        if (chatCourseInfoM32999h != null) {
            intent2.putExtra("chatCourseInfo", chatCourseInfoM32999h);
            intent2.putExtra("imGroupName", toUsername);
            intent2.setClass(this.f29120b, CourseChatActivity.class);
            C6335d.m22919d().m23008u().mo22905d("ConversationManager", "openChatPage Course");
            return intent2;
        }
        intent2.putExtra("imGroupName", toUsername);
        intent2.setClass(this.f29120b, ChattingActivity.class);
        C6335d.m22919d().m23008u().mo22905d("ConversationManager", "openChatPage emGroup");
        return intent2;
    }

    /* renamed from: e2 */
    public void m33874e2() {
        C6335d.m22919d().m23008u().mo22909i("ConversationManager", "preLoadImPersonsInfo....");
        C40496a.m164887c().m31224b(new y(), f29105D).execute();
    }

    /* renamed from: f1 */
    public int m33876f1(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        return m33849T0(str) ? 1 : 0;
    }

    /* renamed from: i2 */
    public List<ConversationInfo> m33885i2(List<ConversationInfo> listConversation, String kw2) {
        EMMessage lastMessage;
        if (TextUtils.isEmpty(kw2)) {
            return listConversation;
        }
        if (listConversation == null || listConversation.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (ConversationInfo conversationInfo : listConversation) {
            InterfaceC40497b interfaceC40497b = this.f29123e;
            if (interfaceC40497b != null && interfaceC40497b.isCanceled()) {
                return null;
            }
            EMConversation conversation = EMClient.getInstance().chatManager().getConversation(conversationInfo.getId());
            if (conversation != null && (lastMessage = conversation.getLastMessage()) != null && lastMessage.getType() == EMMessage.Type.TXT) {
                String message = ((EMTextMessageBody) lastMessage.getBody()).getMessage();
                if (!TextUtils.isEmpty(message) && TextUtils.isEmpty(lastMessage.getStringAttribute("attachment", null)) && message.contains(kw2)) {
                    arrayList.add(conversationInfo);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: k0 */
    public final void m33889k0(final String groupId, final String detail, final InterfaceC26057a listener) {
        C40496a.m164887c().m31224b(new o(groupId, detail), f29102A).mo31205b(new n(listener));
    }

    /* renamed from: k2 */
    public final void m33890k2(List<EMConversation> listEmConversation, String kw2, List<EMConversation> listSearchResult) {
        String message;
        for (EMConversation eMConversation : listEmConversation) {
            EMMessage lastMessage = eMConversation.getLastMessage();
            if (lastMessage != null && lastMessage.getType() == EMMessage.Type.TXT && (message = ((EMTextMessageBody) lastMessage.getBody()).getMessage()) != null && message.contains(kw2)) {
                listSearchResult.add(eMConversation);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x0031, code lost:
    
        continue;
     */
    /* renamed from: o2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<C0138e> m33896o2(List<C0138e> listEmConversation, String kw2, boolean onlyMyGroup) {
        ContactPersonInfo contactPersonInfoM33863Z0;
        String strM33759m0;
        if (TextUtils.isEmpty(kw2)) {
            return listEmConversation;
        }
        if (listEmConversation == null || listEmConversation.isEmpty()) {
            return null;
        }
        String uid = AccountManager.m97946E().m97969F().getUid();
        ArrayList arrayList = new ArrayList();
        List<ContactPersonInfo> listM139849C = C35189c.m139842N(this.f29120b).m139849C(kw2);
        for (C0138e c0138e : listEmConversation) {
            InterfaceC40497b interfaceC40497b = this.f29123e;
            if (interfaceC40497b != null && interfaceC40497b.isCanceled()) {
                return null;
            }
            if (c0138e.m687g()) {
                C0139f c0139fM33295m0 = C8717g0.m33295m0(c0138e.m681a());
                if (c0139fM33295m0 != null && (!onlyMyGroup || c0139fM33295m0.m698j().equals(uid))) {
                    if (!TextUtils.isEmpty(c0139fM33295m0.m694f())) {
                        if (c0139fM33295m0.m694f().contains(kw2)) {
                            arrayList.add(c0138e);
                        }
                    } else {
                        ArrayList arrayList2 = new ArrayList(c0139fM33295m0.m689a());
                        arrayList2.addAll(c0139fM33295m0.m697i());
                        if (!arrayList2.isEmpty() && listM139849C != null && !listM139849C.isEmpty()) {
                            Iterator it = arrayList2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    String str = (String) it.next();
                                    InterfaceC40497b interfaceC40497b2 = this.f29123e;
                                    if (interfaceC40497b2 != null && interfaceC40497b2.isCanceled()) {
                                        return null;
                                    }
                                    Iterator<ContactPersonInfo> it2 = listM139849C.iterator();
                                    while (it2.hasNext()) {
                                        if (str.equals(it2.next().getUid())) {
                                            arrayList.add(c0138e);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (!onlyMyGroup && (contactPersonInfoM33863Z0 = m33863Z0(c0138e.m681a())) != null && (strM33759m0 = m33759m0(contactPersonInfoM33863Z0)) != null && strM33759m0.contains(kw2)) {
                arrayList.add(c0138e);
            }
        }
        return arrayList;
    }

    /* renamed from: p2 */
    public final boolean m33898p2(C0139f emGroup, String kw2) {
        ChatCourseInfo chatCourseInfoM32999h;
        String strM33799E0;
        if (!m33765o1(emGroup) && !m33755k1(emGroup)) {
            chatCourseInfoM32999h = null;
        } else {
            chatCourseInfoM32999h = this.f29122d.m32999h(emGroup.m693e());
            if (chatCourseInfoM32999h == null) {
                chatCourseInfoM32999h = m33913y0(emGroup);
            }
        }
        if (chatCourseInfoM32999h != null) {
            if (m33755k1(emGroup) && !C8717g0.m33258X0(emGroup)) {
                strM33799E0 = emGroup.m694f();
            } else if (!TextUtils.isEmpty(chatCourseInfoM32999h.coursename)) {
                strM33799E0 = chatCourseInfoM32999h.coursename;
            } else {
                strM33799E0 = m33799E0(emGroup);
            }
        } else {
            strM33799E0 = m33799E0(emGroup);
        }
        if (strM33799E0 != null && strM33799E0.contains(kw2)) {
            return true;
        }
        return false;
    }

    /* renamed from: r2 */
    public List<C0139f> m33902r2(List<C0139f> listEmGroup, String kw2) {
        if (TextUtils.isEmpty(kw2)) {
            return listEmGroup;
        }
        if (listEmGroup == null || listEmGroup.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C0139f c0139f : listEmGroup) {
            InterfaceC40497b interfaceC40497b = this.f29123e;
            if (interfaceC40497b != null && interfaceC40497b.isCanceled()) {
                return null;
            }
            if (m33898p2(c0139f, kw2)) {
                arrayList.add(c0139f);
            }
        }
        return arrayList;
    }

    /* renamed from: u0 */
    public final ConversationInfo m33907u0(List<ConversationInfo> list_conversation_temp, String uid) {
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        for (int i11 = 0; i11 < list_conversation_temp.size(); i11++) {
            ConversationInfo conversationInfo = list_conversation_temp.get(i11);
            if (conversationInfo.getType() == 1 && uid.equals(conversationInfo.getId())) {
                list_conversation_temp.remove(i11);
                return conversationInfo;
            }
        }
        return null;
    }

    /* renamed from: v0 */
    public final ConversationInfo m33909v0(ConversationInfo conversationInfo) {
        String str;
        EMMessage eMMessageM685e;
        conversationInfo.setContent(m33836P0(conversationInfo.getEmConversation(), new ArrayList(), conversationInfo));
        if (conversationInfo.getContent() != null && conversationInfo.getContent().length() > 0) {
            if (conversationInfo.getType() != 1 && m33733O0(this.f29120b).m33914y1(conversationInfo.getId())) {
                C0138e emConversation = conversationInfo.getEmConversation();
                if (emConversation != null && (eMMessageM685e = emConversation.m685e()) != null && !TextUtils.equals(EMClient.getInstance().getCurrentUser(), eMMessageM685e.getFrom())) {
                    conversationInfo.setContent(m33742b1(this.f29120b.getResources().getString(C8207R.string.group_public_tag) + " ", this.f29120b.getResources().getColor(C8207R.color.red), conversationInfo.getContent()));
                    return conversationInfo;
                }
            } else {
                if (conversationInfo.getType() != 1 && (conversationInfo.isAtMe() || conversationInfo.isReplyMe())) {
                    String strM32919f = C8689b.m32916e(this.f29120b).m32919f(conversationInfo.getId());
                    String strM33541c = C8745l3.m33538b(this.f29120b).m33541c(conversationInfo.getId());
                    if (!TextUtils.isEmpty(strM32919f) && !TextUtils.isEmpty(strM33541c)) {
                        if (Long.parseLong(strM32919f) > Long.parseLong(strM33541c)) {
                            str = this.f29120b.getResources().getString(C8207R.string.at_me_tag) + " ";
                        } else {
                            str = this.f29120b.getResources().getString(C8207R.string.reply_me_tag) + " ";
                        }
                    } else if (!TextUtils.isEmpty(strM32919f)) {
                        str = this.f29120b.getResources().getString(C8207R.string.at_me_tag) + " ";
                    } else {
                        str = this.f29120b.getResources().getString(C8207R.string.reply_me_tag) + " ";
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(SupportMenu.CATEGORY_MASK), 0, str.length(), 33);
                    spannableStringBuilder.append(C22796u.m91474a(this.f29120b, SmileUtils.getSmiledText(this.f29120b, (CharSequence) conversationInfo.getContent(), true)));
                    conversationInfo.setContent(spannableStringBuilder);
                    return conversationInfo;
                }
                boolean zIsMyCareMessage = conversationInfo.isMyCareMessage();
                C6335d.m22919d().m23008u().mo22909i("ConversationManager", conversationInfo.getId() + " = isMyCareMessage = " + zIsMyCareMessage);
                CharSequence charSequenceM91474a = C22796u.m91474a(this.f29120b, SmileUtils.getSmiledText(this.f29120b, (CharSequence) conversationInfo.getContent(), true));
                if (conversationInfo.isDraft()) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("[草稿]");
                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(SupportMenu.CATEGORY_MASK), 0, 4, 33);
                    spannableStringBuilder2.append(charSequenceM91474a);
                    charSequenceM91474a = spannableStringBuilder2;
                } else if (conversationInfo.isNoDisturbing() && conversationInfo.getUnReadCount() > 0) {
                    String str2 = this.f29120b.getResources().getString(C8207R.string.n_not_read, Integer.valueOf(conversationInfo.getUnReadCount())) + " ";
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str2);
                    spannableStringBuilder3.setSpan(new ForegroundColorSpan(-6710887), 0, str2.length(), 33);
                    if (zIsMyCareMessage) {
                        spannableStringBuilder3.append((CharSequence) m33735V0()).append(charSequenceM91474a);
                    } else {
                        spannableStringBuilder3.append(charSequenceM91474a);
                    }
                    charSequenceM91474a = spannableStringBuilder3;
                } else if (zIsMyCareMessage) {
                    charSequenceM91474a = m33735V0().append(charSequenceM91474a);
                }
                if (charSequenceM91474a == null) {
                    charSequenceM91474a = "";
                }
                conversationInfo.setContent(new SpannableString(charSequenceM91474a));
            }
        }
        return conversationInfo;
    }
}
