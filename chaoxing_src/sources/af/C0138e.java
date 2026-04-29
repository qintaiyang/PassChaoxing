package af;

import com.chaoxing.mobile.chat.bean.EmMessage;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: af.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0138e {

    /* renamed from: a */
    public EMConversation f418a;

    /* renamed from: b */
    public EmMessage f419b;

    /* renamed from: c */
    public String f420c;

    /* renamed from: d */
    public Boolean f421d;

    /* renamed from: e */
    public String f422e;

    /* renamed from: a */
    public String m681a() {
        if (this.f420c == null) {
            this.f420c = this.f418a.conversationId();
        }
        return this.f420c;
    }

    /* renamed from: b */
    public EMConversation m682b() {
        return this.f418a;
    }

    /* renamed from: c */
    public String m683c() {
        if (this.f422e == null) {
            this.f422e = this.f418a.getExtField();
        }
        return this.f422e;
    }

    /* renamed from: d */
    public EmMessage m684d() {
        EMConversation eMConversation;
        EMMessage lastMessage;
        if (this.f419b == null && (eMConversation = this.f418a) != null && (lastMessage = eMConversation.getLastMessage()) != null) {
            this.f419b = new EmMessage(lastMessage);
        }
        return this.f419b;
    }

    /* renamed from: f */
    public int m686f() {
        EMConversation eMConversation = this.f418a;
        if (eMConversation == null) {
            return 0;
        }
        return eMConversation.getUnreadMsgCount();
    }

    /* renamed from: g */
    public boolean m687g() {
        if (this.f421d == null) {
            this.f421d = Boolean.valueOf(this.f418a.isGroup());
        }
        return this.f421d.booleanValue();
    }

    /* renamed from: h */
    public void m688h(String extField) {
        this.f422e = extField;
        this.f418a.setExtField(extField);
    }

    public C0138e(EMConversation emConversation) {
        this.f418a = emConversation;
    }

    /* renamed from: e */
    public EMMessage m685e() {
        EmMessage emMessageM684d = m684d();
        if (emMessageM684d != null) {
            return emMessageM684d.getEMMessage();
        }
        return null;
    }
}
