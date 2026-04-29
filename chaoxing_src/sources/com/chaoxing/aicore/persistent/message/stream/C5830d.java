package com.chaoxing.aicore.persistent.message.stream;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import java.util.concurrent.ConcurrentHashMap;
import p978u5.C40451j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.stream.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5830d {

    /* renamed from: a */
    public final ConcurrentHashMap<String, C40451j> f17111a = new ConcurrentHashMap<>();

    /* renamed from: j */
    public void m19511j() {
        m19509h(null);
    }

    /* renamed from: m */
    public void m19514m(String msgId, String append) {
        m19515n(msgId, append, false);
    }

    /* renamed from: a */
    public void m19502a(String msgId) {
        C40451j c40451jRemove = this.f17111a.remove(msgId);
        if (c40451jRemove != null) {
            c40451jRemove.m164483l0(MessageStreamState.close);
            MessageCenter.m19324q().m19338v(c40451jRemove);
        }
    }

    /* renamed from: b */
    public boolean m19503b(@NonNull String msgId) {
        return this.f17111a.get(msgId) != null;
    }

    /* renamed from: c */
    public C40451j m19504c(String msgId) {
        return m19505d(msgId, "");
    }

    /* renamed from: d */
    public C40451j m19505d(String msgId, String append) {
        C40451j c40451j = this.f17111a.get(msgId);
        if (c40451j != null) {
            MessageStreamState messageStreamStateM164497t = c40451j.m164497t();
            MessageStreamState messageStreamState = MessageStreamState.end;
            if (!messageStreamStateM164497t.isAtLeast(messageStreamState)) {
                if (append == null) {
                    append = "";
                }
                c40451j.m164531w0().setAnswer(c40451j.m164531w0().getAnswer() + append);
                c40451j.m164483l0(messageStreamState);
                if (c40451j.m164495s() != null) {
                    c40451j.m164495s().m19497s(append, true, true);
                }
            }
        }
        return c40451j;
    }

    /* renamed from: e */
    public C40451j m19506e(@NonNull String msgId) {
        return this.f17111a.get(msgId);
    }

    /* renamed from: f */
    public void m19507f(String msgId) {
        C40451j c40451jRemove = this.f17111a.remove(msgId);
        if (c40451jRemove != null) {
            MessageStreamState messageStreamStateM164497t = c40451jRemove.m164497t();
            MessageStreamState messageStreamState = MessageStreamState.interrupt;
            if (messageStreamStateM164497t.isAtLeast(messageStreamState)) {
                return;
            }
            c40451jRemove.m164459Z(3);
            if (c40451jRemove.m164495s() == null) {
                c40451jRemove.m164483l0(messageStreamState);
                MessageCenter.m19324q().m19338v(c40451jRemove);
                return;
            }
            c40451jRemove.m164495s().m19483e();
            String thoughtChain = c40451jRemove.m164531w0().getThoughtChain();
            String strM19482d = c40451jRemove.m164495s().m19482d();
            if (thoughtChain.length() >= strM19482d.length()) {
                c40451jRemove.m164531w0().setThoughtChain(strM19482d);
                c40451jRemove.m164531w0().setAnswer("");
            } else {
                c40451jRemove.m164531w0().setAnswer(strM19482d.substring(thoughtChain.length()));
            }
            c40451jRemove.m164483l0(messageStreamState);
            MessageCenter.m19324q().m19338v(c40451jRemove);
        }
    }

    /* renamed from: g */
    public void m19508g() {
        if (this.f17111a.isEmpty()) {
            return;
        }
        for (String str : this.f17111a.keySet()) {
            C40451j c40451j = this.f17111a.get(str);
            if (c40451j != null && c40451j.m164497t() == MessageStreamState.end) {
                m19507f(str);
            }
        }
    }

    /* renamed from: h */
    public void m19509h(String curMsgId) {
        for (String str : this.f17111a.keySet()) {
            if (!TextUtils.equals(str, curMsgId)) {
                m19507f(str);
            }
        }
    }

    /* renamed from: i */
    public boolean m19510i() {
        return this.f17111a.isEmpty();
    }

    /* renamed from: k */
    public C40451j m19512k(String msgId) {
        return this.f17111a.remove(msgId);
    }

    /* renamed from: l */
    public C40451j m19513l(String msgId, AiData data) {
        if (!this.f17111a.isEmpty()) {
            m19509h(msgId);
        }
        C40451j c40451j = this.f17111a.get(msgId);
        if (c40451j != null) {
            return c40451j;
        }
        C40451j c40451jM19386f = C5807m.m19386f(data);
        c40451jM19386f.m164458Y(msgId);
        c40451jM19386f.m164481k0(new C5829c(c40451jM19386f));
        c40451jM19386f.m164483l0(MessageStreamState.start);
        this.f17111a.put(msgId, c40451jM19386f);
        return c40451jM19386f;
    }

    /* renamed from: n */
    public void m19515n(String msgId, String append, boolean isChain) {
        m19516o(msgId, append, isChain, new MessageSetting());
    }

    /* renamed from: o */
    public void m19516o(String msgId, String append, boolean isChain, MessageSetting setting) {
        C40451j c40451j = this.f17111a.get(msgId);
        if (c40451j == null || c40451j.m164497t().isAtLeast(MessageStreamState.end)) {
            return;
        }
        if (append == null) {
            append = "";
        }
        if (isChain) {
            c40451j.m164531w0().setThoughtChain(c40451j.m164531w0().getThoughtChain() + append);
        } else {
            c40451j.m164531w0().setAnswer(c40451j.m164531w0().getAnswer() + append);
        }
        boolean z11 = c40451j.m164497t() == MessageStreamState.start;
        if (z11 && isChain) {
            c40451j.m164531w0().setChainExpand(true);
            c40451j.m164429E0(System.currentTimeMillis());
        }
        c40451j.m164483l0(MessageStreamState.appending);
        if (c40451j.m164495s() != null) {
            c40451j.m164495s().m19497s(append, false, !isChain);
        }
        if (z11) {
            MessageCenter.m19324q().m19339w(c40451j, setting);
        }
    }
}
