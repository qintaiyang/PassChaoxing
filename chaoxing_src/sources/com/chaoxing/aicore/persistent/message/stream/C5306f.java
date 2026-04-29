package com.chaoxing.aicore.persistent.message.stream;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.bean.PPTData;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import java.util.concurrent.ConcurrentHashMap;
import p363u5.C7387p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.stream.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5306f {

    /* renamed from: a */
    public final ConcurrentHashMap<String, C7387p> f15389a = new ConcurrentHashMap<>();

    /* renamed from: i */
    public void m16270i() {
        m16268g(null);
    }

    /* renamed from: a */
    public void m16262a(String msgId) {
        C7387p c7387pRemove = this.f15389a.remove(msgId);
        if (c7387pRemove != null) {
            c7387pRemove.m24731A0().setStructState(1);
            c7387pRemove.m24705l0(MessageStreamState.close);
            MessageCenter.m16064q().m16078v(c7387pRemove);
        }
    }

    /* renamed from: b */
    public boolean m16263b(@NonNull String msgId) {
        return this.f15389a.get(msgId) != null;
    }

    /* renamed from: c */
    public C7387p m16264c(String msgId, String append) {
        C7387p c7387p = this.f15389a.get(msgId);
        if (c7387p != null) {
            MessageStreamState messageStreamStateM24719t = c7387p.m24719t();
            MessageStreamState messageStreamState = MessageStreamState.end;
            if (!messageStreamStateM24719t.isAtLeast(messageStreamState)) {
                if (append == null) {
                    append = "";
                }
                c7387p.m24731A0().setStructure(c7387p.m24731A0().getStructure() + append);
                c7387p.m24705l0(messageStreamState);
                if (c7387p.m24717s() != null) {
                    c7387p.m24717s().m16237s(append, true, true);
                }
            }
        }
        return c7387p;
    }

    /* renamed from: d */
    public C7387p m16265d(@NonNull String msgId) {
        return this.f15389a.get(msgId);
    }

    /* renamed from: e */
    public void m16266e(String msgId) {
        C7387p c7387pRemove = this.f15389a.remove(msgId);
        if (c7387pRemove != null) {
            MessageStreamState messageStreamStateM24719t = c7387pRemove.m24719t();
            MessageStreamState messageStreamState = MessageStreamState.interrupt;
            if (messageStreamStateM24719t.isAtLeast(messageStreamState)) {
                return;
            }
            c7387pRemove.m24681Z(3);
            C5303c c5303cM24717s = c7387pRemove.m24717s();
            if (c5303cM24717s != null) {
                c5303cM24717s.m16223e();
                c7387pRemove.m24731A0().setStructure(c5303cM24717s.m16222d());
            }
            c7387pRemove.m24705l0(messageStreamState);
            MessageCenter.m16064q().m16078v(c7387pRemove);
        }
    }

    /* renamed from: f */
    public void m16267f() {
        if (this.f15389a.isEmpty()) {
            return;
        }
        for (String str : this.f15389a.keySet()) {
            C7387p c7387p = this.f15389a.get(str);
            if (c7387p != null && c7387p.m24719t() == MessageStreamState.end) {
                m16266e(str);
            }
        }
    }

    /* renamed from: g */
    public void m16268g(String curMsgId) {
        for (String str : this.f15389a.keySet()) {
            if (!TextUtils.equals(str, curMsgId)) {
                m16266e(str);
            }
        }
    }

    /* renamed from: h */
    public boolean m16269h() {
        return this.f15389a.isEmpty();
    }

    /* renamed from: j */
    public C7387p m16271j(String msgId) {
        return this.f15389a.remove(msgId);
    }

    /* renamed from: k */
    public C7387p m16272k(String msgId) {
        if (!this.f15389a.isEmpty()) {
            m16268g(msgId);
        }
        C7387p c7387p = this.f15389a.get(msgId);
        if (c7387p != null) {
            return c7387p;
        }
        C7387p c7387p2 = new C7387p(new PPTData());
        c7387p2.m24680Y(msgId);
        c7387p2.m24703k0(new C5303c(c7387p2));
        c7387p2.m24705l0(MessageStreamState.start);
        this.f15389a.put(msgId, c7387p2);
        return c7387p2;
    }

    /* renamed from: l */
    public void m16273l(String msgId, String append) {
        C7387p c7387p = this.f15389a.get(msgId);
        if (c7387p == null || !TextUtils.equals(msgId, c7387p.m24700j())) {
            return;
        }
        if (append == null) {
            append = "";
        }
        c7387p.m24731A0().setStructure(c7387p.m24731A0().getStructure() + append);
        c7387p.m24705l0(MessageStreamState.appending);
        if (c7387p.m24717s() != null) {
            c7387p.m24717s().m16237s(append, false, true);
        }
    }
}
