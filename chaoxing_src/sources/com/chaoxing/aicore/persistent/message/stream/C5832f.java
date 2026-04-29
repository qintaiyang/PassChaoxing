package com.chaoxing.aicore.persistent.message.stream;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.bean.PPTData;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import java.util.concurrent.ConcurrentHashMap;
import p978u5.C40457p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.stream.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5832f {

    /* renamed from: a */
    public final ConcurrentHashMap<String, C40457p> f17116a = new ConcurrentHashMap<>();

    /* renamed from: i */
    public void m19530i() {
        m19528g(null);
    }

    /* renamed from: a */
    public void m19522a(String msgId) {
        C40457p c40457pRemove = this.f17116a.remove(msgId);
        if (c40457pRemove != null) {
            c40457pRemove.m164509A0().setStructState(1);
            c40457pRemove.m164483l0(MessageStreamState.close);
            MessageCenter.m19324q().m19338v(c40457pRemove);
        }
    }

    /* renamed from: b */
    public boolean m19523b(@NonNull String msgId) {
        return this.f17116a.get(msgId) != null;
    }

    /* renamed from: c */
    public C40457p m19524c(String msgId, String append) {
        C40457p c40457p = this.f17116a.get(msgId);
        if (c40457p != null) {
            MessageStreamState messageStreamStateM164497t = c40457p.m164497t();
            MessageStreamState messageStreamState = MessageStreamState.end;
            if (!messageStreamStateM164497t.isAtLeast(messageStreamState)) {
                if (append == null) {
                    append = "";
                }
                c40457p.m164509A0().setStructure(c40457p.m164509A0().getStructure() + append);
                c40457p.m164483l0(messageStreamState);
                if (c40457p.m164495s() != null) {
                    c40457p.m164495s().m19497s(append, true, true);
                }
            }
        }
        return c40457p;
    }

    /* renamed from: d */
    public C40457p m19525d(@NonNull String msgId) {
        return this.f17116a.get(msgId);
    }

    /* renamed from: e */
    public void m19526e(String msgId) {
        C40457p c40457pRemove = this.f17116a.remove(msgId);
        if (c40457pRemove != null) {
            MessageStreamState messageStreamStateM164497t = c40457pRemove.m164497t();
            MessageStreamState messageStreamState = MessageStreamState.interrupt;
            if (messageStreamStateM164497t.isAtLeast(messageStreamState)) {
                return;
            }
            c40457pRemove.m164459Z(3);
            C5829c c5829cM164495s = c40457pRemove.m164495s();
            if (c5829cM164495s != null) {
                c5829cM164495s.m19483e();
                c40457pRemove.m164509A0().setStructure(c5829cM164495s.m19482d());
            }
            c40457pRemove.m164483l0(messageStreamState);
            MessageCenter.m19324q().m19338v(c40457pRemove);
        }
    }

    /* renamed from: f */
    public void m19527f() {
        if (this.f17116a.isEmpty()) {
            return;
        }
        for (String str : this.f17116a.keySet()) {
            C40457p c40457p = this.f17116a.get(str);
            if (c40457p != null && c40457p.m164497t() == MessageStreamState.end) {
                m19526e(str);
            }
        }
    }

    /* renamed from: g */
    public void m19528g(String curMsgId) {
        for (String str : this.f17116a.keySet()) {
            if (!TextUtils.equals(str, curMsgId)) {
                m19526e(str);
            }
        }
    }

    /* renamed from: h */
    public boolean m19529h() {
        return this.f17116a.isEmpty();
    }

    /* renamed from: j */
    public C40457p m19531j(String msgId) {
        return this.f17116a.remove(msgId);
    }

    /* renamed from: k */
    public C40457p m19532k(String msgId) {
        if (!this.f17116a.isEmpty()) {
            m19528g(msgId);
        }
        C40457p c40457p = this.f17116a.get(msgId);
        if (c40457p != null) {
            return c40457p;
        }
        C40457p c40457p2 = new C40457p(new PPTData());
        c40457p2.m164458Y(msgId);
        c40457p2.m164481k0(new C5829c(c40457p2));
        c40457p2.m164483l0(MessageStreamState.start);
        this.f17116a.put(msgId, c40457p2);
        return c40457p2;
    }

    /* renamed from: l */
    public void m19533l(String msgId, String append) {
        C40457p c40457p = this.f17116a.get(msgId);
        if (c40457p == null || !TextUtils.equals(msgId, c40457p.m164478j())) {
            return;
        }
        if (append == null) {
            append = "";
        }
        c40457p.m164509A0().setStructure(c40457p.m164509A0().getStructure() + append);
        c40457p.m164483l0(MessageStreamState.appending);
        if (c40457p.m164495s() != null) {
            c40457p.m164495s().m19497s(append, false, true);
        }
    }
}
