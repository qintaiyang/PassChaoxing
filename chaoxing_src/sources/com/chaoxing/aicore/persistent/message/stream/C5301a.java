package com.chaoxing.aicore.persistent.message.stream;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.coze.bean.CozeMessageData;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.platform.star.session.C5345c;
import com.chaoxing.aicore.request.C5403s;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import p363u5.AbstractC7392u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.stream.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5301a {

    /* renamed from: a */
    public final ConcurrentLinkedDeque<AbstractC7392u> f15371a = new ConcurrentLinkedDeque<>();

    /* renamed from: b */
    public void m16206b() {
        Iterator<AbstractC7392u> it = this.f15371a.iterator();
        while (it.hasNext()) {
            m16208d(it.next());
        }
    }

    /* renamed from: d */
    public void m16208d(AbstractC7392u message) {
        if (message != null) {
            MessageStreamState messageStreamStateM24719t = message.m24719t();
            MessageStreamState messageStreamState = MessageStreamState.end;
            if (messageStreamStateM24719t.isAtLeast(messageStreamState)) {
                return;
            }
            message.m24705l0(messageStreamState);
            message.m24691e0(false);
            if (message.m24717s() != null) {
                message.m24717s().m16237s("", true, true);
            }
        }
    }

    /* renamed from: e */
    public AbstractC7392u m16209e(@NonNull String msgId) {
        Iterator<AbstractC7392u> it = this.f15371a.iterator();
        while (it.hasNext()) {
            AbstractC7392u next = it.next();
            if (TextUtils.equals(next.m24700j(), msgId)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: f */
    public void m16210f(AbstractC7392u message) {
        this.f15371a.clear();
        if (message != null) {
            MessageStreamState messageStreamStateM24719t = message.m24719t();
            MessageStreamState messageStreamState = MessageStreamState.interrupt;
            if (messageStreamStateM24719t.isAtLeast(messageStreamState)) {
                return;
            }
            message.m24681Z(3);
            C5303c c5303cM24717s = message.m24717s();
            if (c5303cM24717s != null && !c5303cM24717s.m16224f() && (!message.m24761y0() || !c5303cM24717s.m16225g())) {
                c5303cM24717s.m16223e();
                String reasoning_content = message.m24754A0().getReasoning_content();
                String strM16222d = c5303cM24717s.m16222d();
                if (reasoning_content.length() >= strM16222d.length()) {
                    message.m24754A0().setReasoning_content(c5303cM24717s.m16222d());
                    message.m24754A0().setContent("");
                } else {
                    message.m24754A0().setContent(strM16222d.substring(reasoning_content.length()));
                }
            }
            message.m24691e0(false);
            message.m24705l0(messageStreamState);
            MessageCenter.m16064q().m16078v(message);
        }
    }

    /* renamed from: g */
    public void m16211g() {
        AbstractC7392u abstractC7392uPollFirst = this.f15371a.pollFirst();
        if (abstractC7392uPollFirst != null) {
            m16210f(abstractC7392uPollFirst);
        }
    }

    /* renamed from: h */
    public void m16212h() {
        AbstractC7392u abstractC7392uPeekFirst = this.f15371a.peekFirst();
        if (abstractC7392uPeekFirst == null || abstractC7392uPeekFirst.m24719t() != MessageStreamState.end) {
            return;
        }
        m16210f(abstractC7392uPeekFirst);
    }

    /* renamed from: i */
    public boolean m16213i() {
        return this.f15371a.isEmpty();
    }

    /* renamed from: j */
    public void m16214j(AbstractC7392u message) {
        if (message == null || message.m24761y0()) {
            return;
        }
        message.m24756C0(true);
        message.m24691e0(true);
        AbstractC7392u abstractC7392uPeekFirst = this.f15371a.peekFirst();
        if (abstractC7392uPeekFirst == null || !TextUtils.equals(abstractC7392uPeekFirst.m24700j(), message.m24700j())) {
            return;
        }
        MessageCenter.m16064q().m16078v(message);
    }

    /* renamed from: n */
    public void m16218n(AbstractC7392u message, CozeMessageData data, boolean isFirst) {
        String content;
        String str;
        String str2;
        if (message == null || message.m24719t().isAtLeast(MessageStreamState.end)) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(data.getReasoning_content());
        if (zIsEmpty) {
            content = (data.getContent() == null || message.m24761y0()) ? "" : data.getContent();
            if (isFirst) {
                str = content;
            } else {
                str = message.m24754A0().getContent() + content;
            }
            message.m24754A0().setContent(str);
        } else {
            content = data.getReasoning_content();
            if (isFirst) {
                str2 = content;
            } else {
                str2 = message.m24754A0().getReasoning_content() + content;
            }
            message.m24754A0().setReasoning_content(str2);
        }
        message.m24705l0(MessageStreamState.appending);
        if (message.m24717s() != null) {
            message.m24717s().m16237s(content, false, zIsEmpty);
        }
    }

    /* renamed from: a */
    public void m16205a(String msgId) {
        AbstractC7392u abstractC7392uM16216l = m16216l(msgId);
        if (abstractC7392uM16216l != null) {
            abstractC7392uM16216l.m24705l0(MessageStreamState.close);
            abstractC7392uM16216l.m24691e0(false);
            MessageCenter.m16064q().m16078v(abstractC7392uM16216l);
        }
        AbstractC7392u abstractC7392uPeekFirst = this.f15371a.peekFirst();
        if (abstractC7392uPeekFirst != null) {
            MessageCenter.m16064q().m16078v(abstractC7392uPeekFirst);
        }
    }

    /* renamed from: c */
    public void m16207c(String msgId) {
        m16208d(m16209e(msgId));
    }

    /* renamed from: k */
    public void m16215k() {
        m16211g();
    }

    /* renamed from: l */
    public AbstractC7392u m16216l(@NonNull String msgId) {
        AbstractC7392u abstractC7392uM16209e = m16209e(msgId);
        if (abstractC7392uM16209e != null) {
            this.f15371a.remove(abstractC7392uM16209e);
        }
        return abstractC7392uM16209e;
    }

    /* renamed from: m */
    public AbstractC7392u m16217m(String msgId, C5403s param, CozeMessageData data) {
        AbstractC7392u abstractC7392uM16209e = m16209e(msgId);
        if (abstractC7392uM16209e != null) {
            return abstractC7392uM16209e;
        }
        AbstractC7392u abstractC7392uM16139s = C5281m.m16139s(data);
        abstractC7392uM16139s.m24680Y(msgId);
        abstractC7392uM16139s.m24703k0(new C5303c(abstractC7392uM16139s));
        abstractC7392uM16139s.m24705l0(MessageStreamState.start);
        C5345c.m16416m(abstractC7392uM16139s, param);
        this.f15371a.addLast(abstractC7392uM16139s);
        AbstractC7392u abstractC7392uPeekFirst = this.f15371a.peekFirst();
        if (abstractC7392uPeekFirst != null && TextUtils.equals(abstractC7392uPeekFirst.m24700j(), abstractC7392uM16139s.m24700j())) {
            MessageCenter.m16064q().m16078v(abstractC7392uM16139s);
        }
        return abstractC7392uM16139s;
    }
}
