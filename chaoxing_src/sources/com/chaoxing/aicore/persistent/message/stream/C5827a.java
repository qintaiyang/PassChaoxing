package com.chaoxing.aicore.persistent.message.stream;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.coze.bean.CozeMessageData;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.platform.star.session.C5871c;
import com.chaoxing.aicore.request.C5929s;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import p978u5.AbstractC40462u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.stream.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5827a {

    /* renamed from: a */
    public final ConcurrentLinkedDeque<AbstractC40462u> f17098a = new ConcurrentLinkedDeque<>();

    /* renamed from: b */
    public void m19466b() {
        Iterator<AbstractC40462u> it = this.f17098a.iterator();
        while (it.hasNext()) {
            m19468d(it.next());
        }
    }

    /* renamed from: d */
    public void m19468d(AbstractC40462u message) {
        if (message != null) {
            MessageStreamState messageStreamStateM164497t = message.m164497t();
            MessageStreamState messageStreamState = MessageStreamState.end;
            if (messageStreamStateM164497t.isAtLeast(messageStreamState)) {
                return;
            }
            message.m164483l0(messageStreamState);
            message.m164469e0(false);
            if (message.m164495s() != null) {
                message.m164495s().m19497s("", true, true);
            }
        }
    }

    /* renamed from: e */
    public AbstractC40462u m19469e(@NonNull String msgId) {
        Iterator<AbstractC40462u> it = this.f17098a.iterator();
        while (it.hasNext()) {
            AbstractC40462u next = it.next();
            if (TextUtils.equals(next.m164478j(), msgId)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: f */
    public void m19470f(AbstractC40462u message) {
        this.f17098a.clear();
        if (message != null) {
            MessageStreamState messageStreamStateM164497t = message.m164497t();
            MessageStreamState messageStreamState = MessageStreamState.interrupt;
            if (messageStreamStateM164497t.isAtLeast(messageStreamState)) {
                return;
            }
            message.m164459Z(3);
            C5829c c5829cM164495s = message.m164495s();
            if (c5829cM164495s != null && !c5829cM164495s.m19484f() && (!message.m164539y0() || !c5829cM164495s.m19485g())) {
                c5829cM164495s.m19483e();
                String reasoning_content = message.m164532A0().getReasoning_content();
                String strM19482d = c5829cM164495s.m19482d();
                if (reasoning_content.length() >= strM19482d.length()) {
                    message.m164532A0().setReasoning_content(c5829cM164495s.m19482d());
                    message.m164532A0().setContent("");
                } else {
                    message.m164532A0().setContent(strM19482d.substring(reasoning_content.length()));
                }
            }
            message.m164469e0(false);
            message.m164483l0(messageStreamState);
            MessageCenter.m19324q().m19338v(message);
        }
    }

    /* renamed from: g */
    public void m19471g() {
        AbstractC40462u abstractC40462uPollFirst = this.f17098a.pollFirst();
        if (abstractC40462uPollFirst != null) {
            m19470f(abstractC40462uPollFirst);
        }
    }

    /* renamed from: h */
    public void m19472h() {
        AbstractC40462u abstractC40462uPeekFirst = this.f17098a.peekFirst();
        if (abstractC40462uPeekFirst == null || abstractC40462uPeekFirst.m164497t() != MessageStreamState.end) {
            return;
        }
        m19470f(abstractC40462uPeekFirst);
    }

    /* renamed from: i */
    public boolean m19473i() {
        return this.f17098a.isEmpty();
    }

    /* renamed from: j */
    public void m19474j(AbstractC40462u message) {
        if (message == null || message.m164539y0()) {
            return;
        }
        message.m164534C0(true);
        message.m164469e0(true);
        AbstractC40462u abstractC40462uPeekFirst = this.f17098a.peekFirst();
        if (abstractC40462uPeekFirst == null || !TextUtils.equals(abstractC40462uPeekFirst.m164478j(), message.m164478j())) {
            return;
        }
        MessageCenter.m19324q().m19338v(message);
    }

    /* renamed from: n */
    public void m19478n(AbstractC40462u message, CozeMessageData data, boolean isFirst) {
        String content;
        String str;
        String str2;
        if (message == null || message.m164497t().isAtLeast(MessageStreamState.end)) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(data.getReasoning_content());
        if (zIsEmpty) {
            content = (data.getContent() == null || message.m164539y0()) ? "" : data.getContent();
            if (isFirst) {
                str = content;
            } else {
                str = message.m164532A0().getContent() + content;
            }
            message.m164532A0().setContent(str);
        } else {
            content = data.getReasoning_content();
            if (isFirst) {
                str2 = content;
            } else {
                str2 = message.m164532A0().getReasoning_content() + content;
            }
            message.m164532A0().setReasoning_content(str2);
        }
        message.m164483l0(MessageStreamState.appending);
        if (message.m164495s() != null) {
            message.m164495s().m19497s(content, false, zIsEmpty);
        }
    }

    /* renamed from: a */
    public void m19465a(String msgId) {
        AbstractC40462u abstractC40462uM19476l = m19476l(msgId);
        if (abstractC40462uM19476l != null) {
            abstractC40462uM19476l.m164483l0(MessageStreamState.close);
            abstractC40462uM19476l.m164469e0(false);
            MessageCenter.m19324q().m19338v(abstractC40462uM19476l);
        }
        AbstractC40462u abstractC40462uPeekFirst = this.f17098a.peekFirst();
        if (abstractC40462uPeekFirst != null) {
            MessageCenter.m19324q().m19338v(abstractC40462uPeekFirst);
        }
    }

    /* renamed from: c */
    public void m19467c(String msgId) {
        m19468d(m19469e(msgId));
    }

    /* renamed from: k */
    public void m19475k() {
        m19471g();
    }

    /* renamed from: l */
    public AbstractC40462u m19476l(@NonNull String msgId) {
        AbstractC40462u abstractC40462uM19469e = m19469e(msgId);
        if (abstractC40462uM19469e != null) {
            this.f17098a.remove(abstractC40462uM19469e);
        }
        return abstractC40462uM19469e;
    }

    /* renamed from: m */
    public AbstractC40462u m19477m(String msgId, C5929s param, CozeMessageData data) {
        AbstractC40462u abstractC40462uM19469e = m19469e(msgId);
        if (abstractC40462uM19469e != null) {
            return abstractC40462uM19469e;
        }
        AbstractC40462u abstractC40462uM19399s = C5807m.m19399s(data);
        abstractC40462uM19399s.m164458Y(msgId);
        abstractC40462uM19399s.m164481k0(new C5829c(abstractC40462uM19399s));
        abstractC40462uM19399s.m164483l0(MessageStreamState.start);
        C5871c.m19676m(abstractC40462uM19399s, param);
        this.f17098a.addLast(abstractC40462uM19399s);
        AbstractC40462u abstractC40462uPeekFirst = this.f17098a.peekFirst();
        if (abstractC40462uPeekFirst != null && TextUtils.equals(abstractC40462uPeekFirst.m164478j(), abstractC40462uM19399s.m164478j())) {
            MessageCenter.m19324q().m19338v(abstractC40462uM19399s);
        }
        return abstractC40462uM19399s;
    }
}
