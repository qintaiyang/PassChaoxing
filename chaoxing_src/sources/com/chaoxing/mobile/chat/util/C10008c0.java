package com.chaoxing.mobile.chat.util;

import af.C0134a;
import af.C0139f;
import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.bean.MsgReadUserInfo;
import com.chaoxing.mobile.chat.bean.MsgReadUsers;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8724h2;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.notify.p239ui.NoticeSettingsActivity;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import p1063wv.C41243d;
import p740le.AbstractC37441f;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10008c0 extends AbstractC37441f<String, MsgReadUsers> {

    /* renamed from: d */
    public static C10008c0 f33483d;

    /* renamed from: e */
    public static final Executor f33484e = C10881c.m41482b(10, 10, 999);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.c0$a */
    public class a extends C2815a<MsgReadUsers> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.c0$b */
    public class b extends C2815a<MsgReadUsers> {
        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.util.c0$c */
    public class c implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f33487a;

        public c(final EMMessage val$emMessage) {
            this.f33487a = val$emMessage;
        }

        /* renamed from: a */
        public Void m38193a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C10008c0.this.m38192o(this.f33487a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM38193a = m38193a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM38193a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.c0$d */
    public class d extends C2815a<MsgReadUsers> {
        public d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.c0$e */
    public class e extends C2815a<MsgReadUsers> {
        public e() {
        }
    }

    /* renamed from: o */
    public final synchronized MsgReadUsers m38192o(EMMessage emMessage) {
        MsgReadUsers msgReadUsers;
        MsgReadUsers msgReadUsers2;
        C6335d.m22919d().m23008u().mo22909i("initReadUsers", "initReadUsersSync start");
        String strConversationId = emMessage.conversationId();
        C0139f c0139fM33452c = C8724h2.m33450d().m33452c(strConversationId);
        if (c0139fM33452c == null) {
            return null;
        }
        C0134a c0134aM690b = c0139fM33452c.m690b();
        int intAttribute = emMessage.getIntAttribute(NoticeSettingsActivity.f70937C0, 0);
        if (!c0134aM690b.m653k() && intAttribute != 1) {
            return null;
        }
        MsgReadUsers msgReadUsersM153793e = m153793e(emMessage.getMsgId());
        if (msgReadUsersM153793e != null && !msgReadUsersM153793e.isEmpty()) {
            return msgReadUsersM153793e;
        }
        String stringAttribute = emMessage.getStringAttribute("msgReadUserInfoList", "");
        if (!TextUtils.isEmpty(stringAttribute) && (msgReadUsers2 = (MsgReadUsers) C41243d.m166798a().m107936s(stringAttribute, new d().m2969g())) != null && !msgReadUsers2.isEmpty()) {
            mo38185a(emMessage.getMsgId(), msgReadUsers2);
            return msgReadUsers2;
        }
        if (c0139fM33452c.m697i().isEmpty() || c0139fM33452c.m689a().isEmpty()) {
            try {
                C8717g0.m33305q0(strConversationId);
            } catch (HyphenateException e11) {
                C6335d.m22919d().m23008u().mo22903b("initReadUsers", "error", e11);
            }
        }
        ArrayList<String> arrayList = new ArrayList(c0139fM33452c.m689a());
        arrayList.addAll(c0139fM33452c.m697i());
        if (arrayList.isEmpty()) {
            return null;
        }
        arrayList.add(c0139fM33452c.m698j());
        arrayList.remove(EMClient.getInstance().getCurrentUser());
        MsgReadUsers msgReadUsers3 = new MsgReadUsers();
        for (String str : arrayList) {
            MsgReadUserInfo msgReadUserInfo = new MsgReadUserInfo();
            msgReadUserInfo.setFromUid(str);
            msgReadUsers3.add(msgReadUserInfo);
        }
        MsgReadUsers msgReadUsersM153793e2 = m153793e(emMessage.getMsgId());
        if (msgReadUsersM153793e2 != null && !msgReadUsersM153793e2.isEmpty()) {
            return msgReadUsersM153793e2;
        }
        String stringAttribute2 = emMessage.getStringAttribute("msgReadUserInfoList", "");
        if (!TextUtils.isEmpty(stringAttribute2) && (msgReadUsers = (MsgReadUsers) C41243d.m166798a().m107936s(stringAttribute2, new e().m2969g())) != null && !msgReadUsers.isEmpty()) {
            mo38185a(emMessage.getMsgId(), msgReadUsers);
            return msgReadUsers;
        }
        mo38185a(emMessage.getMsgId(), msgReadUsers3);
        emMessage.setAttribute("msgReadUserInfoList", C41243d.m166798a().m107913D(msgReadUsers3));
        EMClient.getInstance().chatManager().updateMessage(emMessage);
        return msgReadUsers3;
    }

    /* renamed from: i */
    public static C10008c0 m38184i() {
        if (f33483d == null) {
            f33483d = new C10008c0(2000, 1500);
        }
        return f33483d;
    }

    @Override // p740le.AbstractC37441f
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo38185a(String key, MsgReadUsers obj) {
        if (obj == null || obj.isEmpty()) {
            return;
        }
        super.mo38185a(key, obj);
    }

    /* renamed from: n */
    public void m38191n(final EMMessage emMessage) {
        if (emMessage == null || emMessage.getType() == EMMessage.Type.CMD) {
            return;
        }
        C40496a.m164887c().m31224b(new c(emMessage), f33484e).execute();
    }

    public C10008c0(int maxCacheSize, int keepCacheSize) {
        super(maxCacheSize, keepCacheSize);
    }

    /* renamed from: j */
    public MsgReadUsers m38187j(EMMessage emMessage) {
        return m38189l(emMessage.getMsgId(), emMessage);
    }

    /* renamed from: k */
    public MsgReadUsers m38188k(String msgid) {
        MsgReadUsers msgReadUsersM153793e = m153793e(msgid);
        if (msgReadUsersM153793e != null && !msgReadUsersM153793e.isEmpty()) {
            return msgReadUsersM153793e;
        }
        EMMessage message = EMClient.getInstance().chatManager().getMessage(msgid);
        if (message != null) {
            return m38189l(msgid, message);
        }
        return new MsgReadUsers();
    }

    /* renamed from: l */
    public MsgReadUsers m38189l(String msgid, EMMessage emMessage) {
        String stringAttribute;
        MsgReadUsers msgReadUsersM153793e;
        MsgReadUsers msgReadUsersM153793e2 = m153793e(msgid);
        if (msgReadUsersM153793e2 != null && !msgReadUsersM153793e2.isEmpty()) {
            return msgReadUsersM153793e2;
        }
        if (emMessage == null) {
            stringAttribute = "";
        } else {
            stringAttribute = emMessage.getStringAttribute("msgReadUserInfoList", null);
        }
        if (!TextUtils.isEmpty(stringAttribute)) {
            msgReadUsersM153793e = (MsgReadUsers) C41243d.m166798a().m107936s(stringAttribute, new a().m2969g());
            mo38185a(msgid, msgReadUsersM153793e);
        } else {
            m38191n(emMessage);
            msgReadUsersM153793e = m153793e(msgid);
        }
        if (msgReadUsersM153793e == null) {
            MsgReadUsers msgReadUsers = new MsgReadUsers();
            mo38185a(msgid, msgReadUsers);
            return msgReadUsers;
        }
        return msgReadUsersM153793e;
    }

    /* renamed from: m */
    public MsgReadUsers m38190m(String msgid, EMMessage emMessage) {
        String stringAttribute;
        MsgReadUsers msgReadUsersM38192o;
        MsgReadUsers msgReadUsersM153793e = m153793e(msgid);
        if (msgReadUsersM153793e != null && !msgReadUsersM153793e.isEmpty()) {
            return msgReadUsersM153793e;
        }
        if (emMessage == null) {
            stringAttribute = "";
        } else {
            stringAttribute = emMessage.getStringAttribute("msgReadUserInfoList", null);
        }
        if (!TextUtils.isEmpty(stringAttribute)) {
            msgReadUsersM38192o = (MsgReadUsers) C41243d.m166798a().m107936s(stringAttribute, new b().m2969g());
            mo38185a(msgid, msgReadUsersM38192o);
        } else {
            msgReadUsersM38192o = m38192o(emMessage);
        }
        if (msgReadUsersM38192o == null) {
            C6335d.m22919d().m23008u().mo22909i("initReadUsersSync", "initReadUsersSync is null");
            MsgReadUsers msgReadUsers = new MsgReadUsers();
            mo38185a(msgid, msgReadUsers);
            return msgReadUsers;
        }
        return msgReadUsersM38192o;
    }
}
