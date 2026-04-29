package com.chaoxing.mobile.chat.manager;

import af.C0139f;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ChatMessageBody;
import com.chaoxing.mobile.chat.manager.C8750m3;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.k2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8739k2 extends C10880b {

    /* renamed from: e */
    public static final String f28916e = "ForwardToMessageManger";

    /* renamed from: f */
    public static final int f28917f = 1;

    /* renamed from: g */
    public static final int f28918g = 2;

    /* renamed from: h */
    public static final int f28919h = 6;

    /* renamed from: i */
    public static final int f28920i = 7;

    /* renamed from: j */
    public static final int f28921j = 8;

    /* renamed from: k */
    public static final int f28922k = 9;

    /* renamed from: l */
    public static Executor f28923l = C10881c.f36807b;

    /* renamed from: b */
    public List<ConversationInfo> f28924b;

    /* renamed from: c */
    public C8722h0 f28925c;

    /* renamed from: d */
    public C8768q1 f28926d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.k2$a */
    public class a implements C8750m3.n {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f28927a;

        /* renamed from: b */
        public final /* synthetic */ int f28928b;

        /* renamed from: c */
        public final /* synthetic */ List f28929c;

        /* renamed from: d */
        public final /* synthetic */ List f28930d;

        /* renamed from: e */
        public final /* synthetic */ List f28931e;

        public a(final InterfaceC26057a val$listener, final int val$msgCount, final List val$listAttachment, final List val$listMessageBody, final List val$conversationInfoList) {
            this.f28927a = val$listener;
            this.f28928b = val$msgCount;
            this.f28929c = val$listAttachment;
            this.f28930d = val$listMessageBody;
            this.f28931e = val$conversationInfoList;
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: a */
        public void mo32713a(boolean isLimite, String msg) {
            if (isLimite) {
                if (!TextUtils.isEmpty(msg)) {
                    C6518a.m23606k(C8739k2.this.f36805a, msg).m23618n(17, 0, 0).m23623s();
                }
                InterfaceC26057a interfaceC26057a = this.f28927a;
                if (interfaceC26057a != null) {
                    interfaceC26057a.onPostExecute(9);
                }
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: c */
        public void mo32715c(boolean isLimite, int canSendCount, String msg) {
            boolean z11;
            if (isLimite || canSendCount <= 0) {
                if (!TextUtils.isEmpty(msg)) {
                    C6518a.m23606k(C8739k2.this.f36805a, msg).m23618n(17, 0, 0).m23623s();
                }
                InterfaceC26057a interfaceC26057a = this.f28927a;
                if (interfaceC26057a != null) {
                    interfaceC26057a.onPostExecute(9);
                    return;
                }
                return;
            }
            if (canSendCount < this.f28928b) {
                List list = this.f28929c;
                if (list != null) {
                    if (canSendCount < list.size()) {
                        for (int size = this.f28929c.size() - 1; size >= canSendCount; size--) {
                            this.f28929c.remove(size);
                        }
                    }
                    canSendCount = Math.max(0, canSendCount - this.f28929c.size());
                }
                List list2 = this.f28930d;
                if (list2 != null && canSendCount < list2.size()) {
                    for (int size2 = this.f28930d.size() - 1; size2 >= canSendCount; size2--) {
                        this.f28930d.remove(size2);
                    }
                }
                if (!TextUtils.isEmpty(msg)) {
                    C6518a.m23606k(C8739k2.this.f36805a, msg).m23618n(17, 0, 0).m23623s();
                }
                InterfaceC26057a interfaceC26057a2 = this.f28927a;
                if (interfaceC26057a2 != null) {
                    interfaceC26057a2.onPostExecute(9);
                }
                z11 = false;
            } else {
                z11 = true;
            }
            C8739k2.this.m33505k(this.f28929c, this.f28930d, this.f28927a, this.f28931e, z11);
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: b */
        public void mo32714b(boolean isLimite, String msg) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.k2$b */
    public class b implements InterfaceC40499d<Integer> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f28933a;

        /* renamed from: b */
        public final /* synthetic */ boolean f28934b;

        public b(final InterfaceC26057a val$listener, final boolean val$showToast) {
            this.f28933a = val$listener;
            this.f28934b = val$showToast;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Integer success) {
            InterfaceC26057a interfaceC26057a = this.f28933a;
            if (interfaceC26057a != null) {
                if (this.f28934b) {
                    interfaceC26057a.onPostExecute(success);
                } else {
                    interfaceC26057a.onPostExecute(9);
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            InterfaceC26057a interfaceC26057a = this.f28933a;
            if (interfaceC26057a != null) {
                if (this.f28934b) {
                    interfaceC26057a.onPostExecute(2);
                } else {
                    interfaceC26057a.onPostExecute(9);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.k2$c */
    public class c implements InterfaceC40498c<Integer> {

        /* renamed from: a */
        public final /* synthetic */ List f28936a;

        /* renamed from: b */
        public final /* synthetic */ List f28937b;

        /* renamed from: c */
        public final /* synthetic */ List f28938c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.k2$c$a */
        public class a implements EMCallBack {

            /* renamed from: a */
            public final /* synthetic */ EMMessage f28940a;

            public a(final EMMessage val$emMessage) {
                this.f28940a = val$emMessage;
            }

            @Override // com.hyphenate.EMCallBack
            public void onError(int i11, String s11) {
                synchronized (c.this.f28938c) {
                    c.this.f28938c.notifyAll();
                }
            }

            @Override // com.hyphenate.EMCallBack
            public void onSuccess() {
                synchronized (c.this.f28938c) {
                    c.this.f28938c.notifyAll();
                }
                C8717g0.m33310t0().m33340O1(this.f28940a);
            }

            @Override // com.hyphenate.EMCallBack
            public void onProgress(int i11, String s11) {
            }
        }

        public c(final List val$conversationInfoList, final List val$listAttachment, final List val$listMessageBody) {
            this.f28936a = val$conversationInfoList;
            this.f28937b = val$listAttachment;
            this.f28938c = val$listMessageBody;
        }

        /* renamed from: a */
        public Integer m33514a() {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = 1;
            if (this.f28936a.size() > 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            String uid = AccountManager.m97946E().m97969F().getUid();
            boolean z12 = true;
            for (ConversationInfo conversationInfo : this.f28936a) {
                if (conversationInfo.getType() == 2 || conversationInfo.getType() == 11) {
                    EMGroup eMGroupM33298n0 = null;
                    try {
                        C0139f c0139fM33452c = C8724h2.m33450d().m33452c(conversationInfo.getId());
                        if (c0139fM33452c != null) {
                            eMGroupM33298n0 = c0139fM33452c.m692d();
                        }
                    } catch (Exception e11) {
                        C6335d.m22919d().m23008u().mo22909i(C8739k2.f28916e, "forwardConversationMsg...e = " + e11);
                    }
                    if (eMGroupM33298n0 == null) {
                        eMGroupM33298n0 = C8717g0.m33298n0(conversationInfo.getId());
                    }
                    if (eMGroupM33298n0 != null) {
                        if (!C8717g0.m33264a1(eMGroupM33298n0, uid) && C8717g0.m33290k1(eMGroupM33298n0)) {
                            if (!z11) {
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return 6;
                            }
                        }
                    } else if (!z11) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return 8;
                    }
                }
                List list = this.f28937b;
                if (list != null && !list.isEmpty()) {
                    Iterator it = this.f28937b.iterator();
                    while (it.hasNext()) {
                        if (!C8739k2.this.m33501g((Attachment) it.next(), conversationInfo)) {
                            z12 = false;
                        }
                        SystemClock.sleep(300L);
                    }
                }
                List list2 = this.f28938c;
                if (list2 != null && !list2.isEmpty()) {
                    for (ChatMessageBody chatMessageBody : this.f28938c) {
                        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(chatMessageBody.getType());
                        eMMessageCreateSendMessage.addBody(chatMessageBody.getMessageBody());
                        if (!TextUtils.isEmpty(chatMessageBody.getTextMixings())) {
                            try {
                                eMMessageCreateSendMessage.setAttribute(C8560b.f28125r0, new JSONArray(chatMessageBody.getTextMixings()));
                            } catch (JSONException unused) {
                            }
                        }
                        if (!C8739k2.this.m33509o(eMMessageCreateSendMessage, conversationInfo, new a(eMMessageCreateSendMessage))) {
                            z12 = false;
                        }
                        try {
                            synchronized (this.f28938c) {
                                try {
                                    this.f28938c.wait(5000L);
                                } catch (Throwable th2) {
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    throw th2;
                                }
                            }
                        } catch (InterruptedException e12) {
                            e12.printStackTrace();
                        }
                    }
                }
            }
            if (!z12) {
                i11 = 2;
            }
            Integer numValueOf = Integer.valueOf(i11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Integer doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM33514a = m33514a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM33514a;
        }
    }

    /* renamed from: j */
    public boolean m33504j(final List<Attachment> listAttachment, final List<ChatMessageBody> listMessageBody, final InterfaceC26057a listener) {
        if ((listAttachment == null || listAttachment.isEmpty()) && (listMessageBody == null || listMessageBody.isEmpty())) {
            if (listener != null) {
                listener.onPostExecute(2);
            }
            return false;
        }
        ArrayList arrayList = new ArrayList(this.f28924b);
        if (arrayList.isEmpty()) {
            if (listener != null) {
                listener.onPostExecute(2);
            }
            return false;
        }
        C8750m3.m33574y(this.f36805a).m33586n(((ConversationInfo) arrayList.get(0)).getId(), new a(listener, (listAttachment != null ? listAttachment.size() : 0) + (listMessageBody != null ? listMessageBody.size() : 0), listAttachment, listMessageBody, arrayList));
        return true;
    }

    /* renamed from: l */
    public boolean m33506l(EMMessage emMessage, ConversationInfo conversationInfo) {
        return m33509o(emMessage, conversationInfo, null);
    }

    /* renamed from: e */
    public void m33499e(List<ConversationInfo> list) {
        this.f28924b.addAll(list);
    }

    /* renamed from: f */
    public void m33500f(String groupId) {
        ConversationInfo conversationInfo = new ConversationInfo();
        conversationInfo.setId(groupId);
        conversationInfo.setType(2);
        this.f28924b.add(conversationInfo);
    }

    /* renamed from: i */
    public boolean m33503i(final List<Attachment> listAttachment, final InterfaceC26057a listener) {
        if (listAttachment == null || listAttachment.isEmpty()) {
            return false;
        }
        return m33504j(listAttachment, null, listener);
    }

    /* renamed from: m */
    public boolean m33507m(List<ChatMessageBody> listMessageBody1, final InterfaceC26057a listener) {
        if (listMessageBody1 == null || listMessageBody1.isEmpty()) {
            return false;
        }
        return m33504j(null, listMessageBody1, listener);
    }

    /* renamed from: n */
    public ConversationInfo m33508n() {
        if (this.f28924b.isEmpty()) {
            return null;
        }
        return this.f28924b.get(0);
    }

    /* renamed from: p */
    public void m33510p(ConversationInfo conversationInfo) {
        this.f28924b.clear();
        this.f28924b.add(conversationInfo);
    }

    /* renamed from: q */
    public void m33511q(EMGroup emGroup) {
        ConversationInfo conversationInfo = new ConversationInfo();
        conversationInfo.setListPic(this.f28926d.m33821K0(emGroup, new ArrayList()));
        conversationInfo.setTitle(this.f28926d.m33806G0(emGroup));
        conversationInfo.setId(emGroup.getGroupId());
        conversationInfo.setType(2);
        this.f28924b.clear();
        this.f28924b.add(conversationInfo);
    }

    /* renamed from: r */
    public void m33512r(ContactPersonInfo personInfo) {
        ConversationInfo conversationInfoM33880h0 = this.f28926d.m33880h0(personInfo);
        this.f28924b.clear();
        this.f28924b.add(conversationInfoM33880h0);
    }

    public C8739k2(Context mContext) {
        super(mContext);
        this.f28925c = new C8722h0(mContext);
        this.f28926d = C8768q1.m33733O0(mContext);
        this.f28924b = new ArrayList();
    }

    /* renamed from: g */
    public boolean m33501g(Attachment attachment, ConversationInfo conversationInfo) {
        boolean z11;
        if (conversationInfo.getType() != 2 && conversationInfo.getType() != 11) {
            z11 = false;
        } else {
            z11 = true;
        }
        return this.f28925c.m33443d(conversationInfo.getId(), z11, attachment);
    }

    /* renamed from: h */
    public boolean m33502h(Attachment attachment, ConversationInfo conversationInfo, EMCallBack emCallBack) {
        boolean z11;
        if (conversationInfo.getType() != 2 && conversationInfo.getType() != 11) {
            z11 = false;
        } else {
            z11 = true;
        }
        return this.f28925c.m33444e(conversationInfo.getId(), z11, attachment, emCallBack);
    }

    /* renamed from: k */
    public final void m33505k(List<Attachment> listAttachment, List<ChatMessageBody> listMessageBody, InterfaceC26057a listener, List<ConversationInfo> conversationInfoList, boolean showToast) {
        C6335d.m22919d().m23008u().mo22909i(f28916e, "forwardConversationMsg...");
        C40496a.m164887c().m31224b(new c(conversationInfoList, listAttachment, listMessageBody), f28923l).mo31205b(new b(listener, showToast));
    }

    /* renamed from: o */
    public boolean m33509o(EMMessage emMessage, ConversationInfo conversationInfo, EMCallBack emCallBack) {
        boolean z11 = true;
        if (emMessage.getType() == EMMessage.Type.TXT) {
            String message = ((EMTextMessageBody) emMessage.getBody()).getMessage();
            if (TextUtils.isEmpty(message) || message.trim().isEmpty()) {
                return true;
            }
        }
        if (conversationInfo.getType() != 2 && conversationInfo.getType() != 11) {
            z11 = false;
        }
        return this.f28925c.m33448i(conversationInfo.getId(), z11, emMessage, emCallBack);
    }
}
