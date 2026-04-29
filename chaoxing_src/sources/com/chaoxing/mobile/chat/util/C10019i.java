package com.chaoxing.mobile.chat.util;

import af.C0134a;
import af.C0138e;
import android.text.SpannableString;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.EmMessage;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.util.C22775j0;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p1063wv.C41243d;
import p951t.C40111a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10019i {

    /* renamed from: a */
    public static String f33509a = "ConversationUtil";

    /* renamed from: b */
    public static long f33510b = 0;

    /* renamed from: c */
    public static CopyOnWriteArrayList<ConversationInfo> f33511c = new CopyOnWriteArrayList<>();

    /* renamed from: d */
    public static ConcurrentHashMap<String, Long> f33512d = new ConcurrentHashMap<>();

    /* renamed from: e */
    public static long f33513e = 0;

    /* renamed from: f */
    public static Comparator<C0138e> f33514f = new a();

    /* renamed from: g */
    public static final String f33515g = "SP_KEY_LOCAL_MESSAGE_LIST_";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.i$b */
    public class b extends C2815a<ArrayList<String>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.i$c */
    public class c extends Thread {
        final /* synthetic */ List val$list;
        final /* synthetic */ String val$uid;

        public c(final List val$list, final String val$uid) {
            this.val$list = val$list;
            this.val$uid = val$uid;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList<ConversationInfo> arrayList = new ArrayList(this.val$list);
            ArrayList arrayList2 = new ArrayList();
            for (ConversationInfo conversationInfo : arrayList) {
                if (conversationInfo != null) {
                    if (conversationInfo.getContent() != null) {
                        conversationInfo.setContentStr(conversationInfo.getContent().toString());
                    }
                    String jsonStr = conversationInfo.toJsonStr();
                    if (!TextUtils.isEmpty(jsonStr)) {
                        arrayList2.add(jsonStr);
                        if (arrayList2.size() >= 20) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            C22775j0.m91371j(C6759c.m24570a(), C10019i.f33515g + this.val$uid, C41243d.m166798a().m107913D(arrayList2));
        }
    }

    /* renamed from: e */
    public static List<C0138e> m38245e(Map<String, EMConversation> hashtable) {
        return m38246f(hashtable, false);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.i$a */
    public class a implements Comparator<C0138e> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C0138e lhs, C0138e rhs) {
            EmMessage emMessageM684d = lhs.m684d();
            EmMessage emMessageM684d2 = rhs.m684d();
            if (emMessageM684d == emMessageM684d2) {
                return 0;
            }
            if (emMessageM684d == null) {
                return 1;
            }
            if (emMessageM684d2 == null) {
                return -1;
            }
            if (emMessageM684d.getMsgTime() == emMessageM684d2.getMsgTime()) {
                return 0;
            }
            if (emMessageM684d.getMsgTime() <= emMessageM684d2.getMsgTime()) {
                return 1;
            }
            return -1;
        }
    }

    /* renamed from: f */
    public static List<C0138e> m38246f(Map<String, EMConversation> hashtable, boolean sort) {
        if (hashtable == null) {
            return null;
        }
        Collection<EMConversation> collectionValues = hashtable.values();
        ArrayList arrayList = new ArrayList();
        for (EMConversation eMConversation : collectionValues) {
            if (eMConversation.getType() != EMConversation.EMConversationType.ChatRoom) {
                arrayList.add(new C0138e(eMConversation));
            }
        }
        if (sort) {
            System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
            Collections.sort(arrayList, f33514f);
        }
        return arrayList;
    }

    /* renamed from: h */
    public static List<ConversationInfo> m38248h() {
        if (f33511c == null) {
            f33511c = new CopyOnWriteArrayList<>();
        }
        return f33511c;
    }

    /* renamed from: i */
    public static LiveData<List<ConversationInfo>> m38249i() {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        CopyOnWriteArrayList<ConversationInfo> copyOnWriteArrayList = f33511c;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.util.g
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return C10019i.m38241a(mediatorLiveData);
                }
            }).execute();
            return mediatorLiveData;
        }
        mediatorLiveData.postValue(f33511c);
        return mediatorLiveData;
    }

    /* renamed from: l */
    public static void m38252l(List<ConversationInfo> listConversationTemp) {
        if (f33511c == null) {
            f33511c = new CopyOnWriteArrayList<>();
        }
        f33511c.clear();
        if (listConversationTemp == null || listConversationTemp.size() <= 0) {
            return;
        }
        if (listConversationTemp.size() <= 20) {
            f33511c.addAll(listConversationTemp);
        } else {
            f33511c.addAll(listConversationTemp.subList(0, 20));
        }
    }

    /* renamed from: m */
    public static void m38253m(int unReadMsgCount) {
        CopyOnWriteArrayList<ConversationInfo> copyOnWriteArrayList = f33511c;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0 || unReadMsgCount == 0) {
            return;
        }
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.util.h
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C10019i.m38242b();
            }
        }).execute();
    }

    /* renamed from: a */
    public static /* synthetic */ Object m38241a(MutableLiveData mutableLiveData) {
        String currentUser = EMClient.getInstance().getCurrentUser();
        if (TextUtils.isEmpty(currentUser)) {
            C6335d.m22919d().m23008u().mo22909i(f33509a, "loadLocalMessageList is null uid");
            return null;
        }
        String strM91367f = C22775j0.m91367f(C6759c.m24570a(), f33515g + currentUser, "");
        if (!TextUtils.isEmpty(strM91367f)) {
            C6335d.m22919d().m23008u().mo22909i(f33509a, "loadLocalMessageList load");
            try {
                List list = (List) C41243d.m166798a().m107936s(strM91367f, new b().m2969g());
                ArrayList arrayList = new ArrayList();
                Map<String, EMConversation> allConversations = EMClient.getInstance().chatManager().getAllConversations();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ConversationInfo conversationInfoFromJsonStr = ConversationInfo.fromJsonStr((String) it.next());
                    if (conversationInfoFromJsonStr != null) {
                        if (!TextUtils.isEmpty(conversationInfoFromJsonStr.getContentStr())) {
                            conversationInfoFromJsonStr.setContent(new SpannableString(conversationInfoFromJsonStr.getContentStr()));
                        }
                        EMConversation eMConversation = allConversations.get(conversationInfoFromJsonStr.getId());
                        if (eMConversation != null) {
                            conversationInfoFromJsonStr.setUnReadCount(eMConversation.getUnreadMsgCount());
                            conversationInfoFromJsonStr.setNoDisturbing(C8768q1.m33782w1(eMConversation.isGroup(), conversationInfoFromJsonStr.getId()));
                        }
                        arrayList.add(conversationInfoFromJsonStr);
                    }
                }
                C6335d.m22919d().m23008u().mo22909i(f33509a, "loadLocalMessageList size = " + arrayList.size());
                mutableLiveData.postValue(arrayList);
                m38252l(arrayList);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(f33509a, "loadLocalMessageList e ", e11);
            }
        }
        return null;
    }

    /* renamed from: b */
    public static /* synthetic */ Object m38242b() {
        Map<String, EMConversation> allConversations = EMClient.getInstance().chatManager().getAllConversations();
        Iterator<ConversationInfo> it = f33511c.iterator();
        while (it.hasNext()) {
            ConversationInfo next = it.next();
            EMConversation eMConversation = allConversations.get(next.getId());
            if (eMConversation != null) {
                next.setUnReadCount(eMConversation.getUnreadMsgCount());
                next.setNoDisturbing(C8768q1.m33782w1(eMConversation.isGroup(), next.getId()));
                EMMessage lastMessage = eMConversation.getLastMessage();
                if (lastMessage != null) {
                    next.setLastMsgTime(lastMessage.getMsgTime());
                }
            }
        }
        C8768q1.m33732N0().m33918z2(f33511c, false);
        return null;
    }

    /* renamed from: c */
    public static boolean m38243c(C0138e emConversation) {
        EmMessage emMessageM684d = emConversation.m684d();
        if (emMessageM684d != null && emMessageM684d.getEMMessage().getBooleanAttribute("isOnlineLesson", false)) {
            return true;
        }
        C0134a c0134aM38195g = C10009d.m38194h().m38195g(emConversation.m681a());
        if (c0134aM38195g == null) {
            return false;
        }
        return c0134aM38195g.m651i();
    }

    /* renamed from: d */
    public static List<C0138e> m38244d() {
        Map<String, EMConversation> allConversations = EMClient.getInstance().chatManager().getAllConversations();
        f33510b = System.currentTimeMillis();
        return m38245e(allConversations);
    }

    /* renamed from: g */
    public static long m38247g(String conversationId) {
        Long l11;
        if (!TextUtils.isEmpty(conversationId) && f33512d.containsKey(conversationId) && (l11 = f33512d.get(conversationId)) != null) {
            return l11.longValue();
        }
        return 0L;
    }

    /* renamed from: j */
    public static void m38250j(List<ConversationInfo> list) {
        if (!EMClient.getInstance().isSdkInited()) {
            return;
        }
        String currentUser = EMClient.getInstance().getCurrentUser();
        if (TextUtils.isEmpty(currentUser)) {
            CopyOnWriteArrayList<ConversationInfo> copyOnWriteArrayList = f33511c;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.clear();
            }
            C6335d.m22919d().m23008u().mo22909i(f33509a, "saveLocalMessageList is null uid");
            return;
        }
        if (list == null) {
            CopyOnWriteArrayList<ConversationInfo> copyOnWriteArrayList2 = f33511c;
            if (copyOnWriteArrayList2 != null) {
                copyOnWriteArrayList2.clear();
            }
            C22775j0.m91372k(C6759c.m24570a(), f33515g + currentUser);
            return;
        }
        m38252l(list);
        new c(list, currentUser).start();
    }

    /* renamed from: k */
    public static void m38251k(String conversationId, long time) {
        if (TextUtils.isEmpty(conversationId)) {
            return;
        }
        f33512d.put(conversationId, Long.valueOf(time));
    }
}
