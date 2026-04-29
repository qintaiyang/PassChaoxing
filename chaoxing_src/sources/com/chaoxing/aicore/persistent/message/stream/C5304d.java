package com.chaoxing.aicore.persistent.message.stream;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import java.util.concurrent.ConcurrentHashMap;
import p363u5.C7381j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.stream.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5304d {

    /* renamed from: a */
    public final ConcurrentHashMap<String, C7381j> f15384a = new ConcurrentHashMap<>();

    /* renamed from: j */
    public void m16251j() {
        m16249h(null);
    }

    /* renamed from: m */
    public void m16254m(String msgId, String append) {
        m16255n(msgId, append, false);
    }

    /* renamed from: a */
    public void m16242a(String msgId) {
        C7381j c7381jRemove = this.f15384a.remove(msgId);
        if (c7381jRemove != null) {
            c7381jRemove.m24705l0(MessageStreamState.close);
            MessageCenter.m16064q().m16078v(c7381jRemove);
        }
    }

    /* renamed from: b */
    public boolean m16243b(@NonNull String msgId) {
        return this.f15384a.get(msgId) != null;
    }

    /* renamed from: c */
    public C7381j m16244c(String msgId) {
        return m16245d(msgId, "");
    }

    /* renamed from: d */
    public C7381j m16245d(String msgId, String append) {
        C7381j c7381j = this.f15384a.get(msgId);
        if (c7381j != null) {
            MessageStreamState messageStreamStateM24719t = c7381j.m24719t();
            MessageStreamState messageStreamState = MessageStreamState.end;
            if (!messageStreamStateM24719t.isAtLeast(messageStreamState)) {
                if (append == null) {
                    append = "";
                }
                c7381j.m24753w0().setAnswer(c7381j.m24753w0().getAnswer() + append);
                c7381j.m24705l0(messageStreamState);
                if (c7381j.m24717s() != null) {
                    c7381j.m24717s().m16237s(append, true, true);
                }
            }
        }
        return c7381j;
    }

    /* renamed from: e */
    public C7381j m16246e(@NonNull String msgId) {
        return this.f15384a.get(msgId);
    }

    /* renamed from: f */
    public void m16247f(String msgId) {
        C7381j c7381jRemove = this.f15384a.remove(msgId);
        if (c7381jRemove != null) {
            MessageStreamState messageStreamStateM24719t = c7381jRemove.m24719t();
            MessageStreamState messageStreamState = MessageStreamState.interrupt;
            if (messageStreamStateM24719t.isAtLeast(messageStreamState)) {
                return;
            }
            c7381jRemove.m24681Z(3);
            if (c7381jRemove.m24717s() == null) {
                c7381jRemove.m24705l0(messageStreamState);
                MessageCenter.m16064q().m16078v(c7381jRemove);
                return;
            }
            c7381jRemove.m24717s().m16223e();
            String thoughtChain = c7381jRemove.m24753w0().getThoughtChain();
            String strM16222d = c7381jRemove.m24717s().m16222d();
            if (thoughtChain.length() >= strM16222d.length()) {
                c7381jRemove.m24753w0().setThoughtChain(strM16222d);
                c7381jRemove.m24753w0().setAnswer("");
            } else {
                c7381jRemove.m24753w0().setAnswer(strM16222d.substring(thoughtChain.length()));
            }
            c7381jRemove.m24705l0(messageStreamState);
            MessageCenter.m16064q().m16078v(c7381jRemove);
        }
    }

    /* renamed from: g */
    public void m16248g() {
        if (this.f15384a.isEmpty()) {
            return;
        }
        for (String str : this.f15384a.keySet()) {
            C7381j c7381j = this.f15384a.get(str);
            if (c7381j != null && c7381j.m24719t() == MessageStreamState.end) {
                m16247f(str);
            }
        }
    }

    /* renamed from: h */
    public void m16249h(String curMsgId) {
        for (String str : this.f15384a.keySet()) {
            if (!TextUtils.equals(str, curMsgId)) {
                m16247f(str);
            }
        }
    }

    /* renamed from: i */
    public boolean m16250i() {
        return this.f15384a.isEmpty();
    }

    /* renamed from: k */
    public C7381j m16252k(String msgId) {
        return this.f15384a.remove(msgId);
    }

    /* renamed from: l */
    public C7381j m16253l(String msgId, AiData data) {
        if (!this.f15384a.isEmpty()) {
            m16249h(msgId);
        }
        C7381j c7381j = this.f15384a.get(msgId);
        if (c7381j != null) {
            return c7381j;
        }
        C7381j c7381jM16126f = C5281m.m16126f(data);
        c7381jM16126f.m24680Y(msgId);
        c7381jM16126f.m24703k0(new C5303c(c7381jM16126f));
        c7381jM16126f.m24705l0(MessageStreamState.start);
        this.f15384a.put(msgId, c7381jM16126f);
        return c7381jM16126f;
    }

    /* renamed from: n */
    public void m16255n(String msgId, String append, boolean isChain) {
        m16256o(msgId, append, isChain, new MessageSetting());
    }

    /* renamed from: o */
    public void m16256o(String msgId, String append, boolean isChain, MessageSetting setting) {
        C7381j c7381j = this.f15384a.get(msgId);
        if (c7381j == null || c7381j.m24719t().isAtLeast(MessageStreamState.end)) {
            return;
        }
        if (append == null) {
            append = "";
        }
        if (isChain) {
            c7381j.m24753w0().setThoughtChain(c7381j.m24753w0().getThoughtChain() + append);
        } else {
            c7381j.m24753w0().setAnswer(c7381j.m24753w0().getAnswer() + append);
        }
        boolean z9 = c7381j.m24719t() == MessageStreamState.start;
        if (z9 && isChain) {
            c7381j.m24753w0().setChainExpand(true);
            c7381j.m24651E0(System.currentTimeMillis());
        }
        c7381j.m24705l0(MessageStreamState.appending);
        if (c7381j.m24717s() != null) {
            c7381j.m24717s().m16237s(append, false, !isChain);
        }
        if (z9) {
            MessageCenter.m16064q().m16079w(c7381j, setting);
        }
    }
}
