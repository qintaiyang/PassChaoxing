package com.chaoxing.aicore.persistent.message;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import com.chaoxing.aicore.persistent.message.model.AiTipMessage;
import com.chaoxing.aicore.persistent.message.stream.C5827a;
import com.chaoxing.aicore.persistent.message.stream.C5830d;
import com.chaoxing.aicore.persistent.message.stream.C5832f;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p006a5.C0092b;
import p942s5.C40005o;
import p978u5.AbstractC40454m;
import p978u5.AbstractC40462u;
import p978u5.C40449h;
import p978u5.C40451j;
import p978u5.C40457p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MessageCenter {

    /* renamed from: f */
    public static volatile MessageCenter f17023f;

    /* renamed from: a */
    public final CopyOnWriteArrayList<InterfaceC5783a> f17024a = new CopyOnWriteArrayList<>();

    /* renamed from: b */
    public final Handler f17025b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public final C5830d f17026c = new C5830d();

    /* renamed from: d */
    public final C5827a f17027d = new C5827a();

    /* renamed from: e */
    public final C5832f f17028e = new C5832f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Type {
        receive,
        receive_tip,
        update,
        cancel_receive
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.MessageCenter$a */
    public interface InterfaceC5783a {
        /* renamed from: J4 */
        void mo19343J4(AbstractC40454m message, MessageSetting messageSetting);

        /* renamed from: K2 */
        void mo19344K2(AbstractC40454m message);

        /* renamed from: S8 */
        void mo19345S8();

        /* renamed from: m4 */
        void mo19346m4(AiTipMessage message);
    }

    /* renamed from: q */
    public static MessageCenter m19324q() {
        if (f17023f == null) {
            synchronized (MessageCenter.class) {
                try {
                    if (f17023f == null) {
                        f17023f = new MessageCenter();
                    }
                } finally {
                }
            }
        }
        return f17023f;
    }

    /* renamed from: B */
    public void m19327B(AbstractC40454m message) {
        m19339w(message, new MessageSetting());
    }

    /* renamed from: E */
    public void m19329E(final AbstractC40454m message, @NonNull final MessageSetting setting) {
        if (message == null) {
            return;
        }
        this.f17025b.postDelayed(new Runnable() { // from class: com.chaoxing.aicore.persistent.message.f
            @Override // java.lang.Runnable
            public final void run() {
                MessageCenter.m19316d(this.f17061a, setting, message);
            }
        }, setting.m19347a());
    }

    /* renamed from: F */
    public void m19330F(final AbstractC40454m message, @NonNull final MessageSetting setting) {
        if (message == null) {
            return;
        }
        this.f17025b.postDelayed(new Runnable() { // from class: com.chaoxing.aicore.persistent.message.c
            @Override // java.lang.Runnable
            public final void run() {
                MessageCenter.m19315c(this.f17041a, message, setting);
            }
        }, setting.m19347a());
    }

    /* renamed from: k */
    public void m19331k(InterfaceC5783a onMessageListener) {
        if (this.f17024a.contains(onMessageListener)) {
            return;
        }
        this.f17024a.add(onMessageListener);
    }

    /* renamed from: l */
    public void m19332l() {
        this.f17025b.post(new Runnable() { // from class: com.chaoxing.aicore.persistent.message.g
            @Override // java.lang.Runnable
            public final void run() {
                MessageCenter.m19320h(this.f17064a);
            }
        });
    }

    /* renamed from: m */
    public void m19333m(AbstractC40454m message) {
        if (message instanceof C40451j) {
            this.f17026c.m19502a(message.m164478j());
        } else if (message instanceof AbstractC40462u) {
            this.f17027d.m19465a(message.m164478j());
        } else if (message instanceof C40457p) {
            this.f17028e.m19522a(message.m164478j());
        }
    }

    /* renamed from: n */
    public boolean m19334n() {
        return (this.f17026c.m19510i() && this.f17027d.m19473i() && this.f17028e.m19529h()) ? false : true;
    }

    /* renamed from: p */
    public void m19335p(final String msgId, final MessageSetting setting) {
        this.f17025b.postDelayed(new Runnable() { // from class: com.chaoxing.aicore.persistent.message.e
            @Override // java.lang.Runnable
            public final void run() {
                MessageCenter.m19317e(this.f17058a, msgId, setting);
            }
        }, setting.m19347a());
    }

    /* renamed from: t */
    public final void m19337t(Type type, AbstractC40454m message, MessageSetting messageSetting) {
        Iterator<InterfaceC5783a> it = this.f17024a.iterator();
        while (it.hasNext()) {
            InterfaceC5783a next = it.next();
            if (next != null) {
                if (type == Type.receive) {
                    next.mo19344K2(message);
                } else if (type == Type.receive_tip) {
                    next.mo19346m4((AiTipMessage) message);
                } else if (type == Type.update) {
                    next.mo19343J4(message, messageSetting);
                } else if (type == Type.cancel_receive) {
                    next.mo19345S8();
                }
            }
        }
    }

    /* renamed from: v */
    public void m19338v(AbstractC40454m message) {
        m19339w(message, new MessageSetting());
    }

    /* renamed from: w */
    public void m19339w(final AbstractC40454m message, @NonNull final MessageSetting setting) {
        if (message == null) {
            return;
        }
        this.f17025b.postDelayed(new Runnable() { // from class: com.chaoxing.aicore.persistent.message.b
            @Override // java.lang.Runnable
            public final void run() {
                MessageCenter.m19322j(this.f17037a, setting, message);
            }
        }, setting.m19347a());
    }

    /* renamed from: x */
    public void m19340x(final AiTipMessage message) {
        if (message == null) {
            return;
        }
        this.f17025b.post(new Runnable() { // from class: com.chaoxing.aicore.persistent.message.j
            @Override // java.lang.Runnable
            public final void run() {
                MessageCenter.m19314b(this.f17068a, message);
            }
        });
    }

    /* renamed from: y */
    public void m19341y() {
        this.f17026c.m19511j();
        this.f17027d.m19475k();
        this.f17024a.clear();
        f17023f = null;
    }

    /* renamed from: z */
    public void m19342z(InterfaceC5783a onMessageListener) {
        this.f17024a.remove(onMessageListener);
    }

    /* renamed from: A */
    public static void m19311A(AbstractC40454m message) {
        C40005o.m162628L(C0092b.m378f().m385g(), message).observeForever(new Observer() { // from class: com.chaoxing.aicore.persistent.message.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Log.d("ai replace message::", "result:" + ((Long) obj));
            }
        });
    }

    /* renamed from: D */
    public static C5830d m19312D() {
        return m19324q().f17026c;
    }

    /* renamed from: a */
    public static /* synthetic */ void m19313a(MessageCenter messageCenter, MessageSetting messageSetting, C40449h c40449h, Boolean bool) {
        messageCenter.getClass();
        if (messageSetting.m19349c() && bool == Boolean.TRUE) {
            c40449h.m164455V(1);
            messageCenter.m19337t(Type.update, c40449h, messageSetting);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m19314b(MessageCenter messageCenter, AiTipMessage aiTipMessage) {
        messageCenter.getClass();
        if (aiTipMessage.mo19405M() && !m19325s(aiTipMessage)) {
            messageCenter.m19336r(aiTipMessage);
        }
        messageCenter.m19337t(Type.receive_tip, aiTipMessage, new MessageSetting());
    }

    /* renamed from: c */
    public static /* synthetic */ void m19315c(MessageCenter messageCenter, AbstractC40454m abstractC40454m, MessageSetting messageSetting) {
        messageCenter.getClass();
        abstractC40454m.m164454U(System.currentTimeMillis());
        abstractC40454m.m164492q0(System.currentTimeMillis());
        if (abstractC40454m.mo19405M() && !m19325s(abstractC40454m)) {
            m19311A(abstractC40454m);
        }
        if (messageSetting.m19349c()) {
            messageCenter.m19337t(Type.receive, abstractC40454m, messageSetting);
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m19316d(final MessageCenter messageCenter, final MessageSetting messageSetting, final AbstractC40454m abstractC40454m) {
        messageCenter.getClass();
        if (messageSetting.m19350d() && !m19325s(abstractC40454m)) {
            C40005o.m162630N(C0092b.m378f().m385g(), abstractC40454m).observeForever(new Observer() { // from class: com.chaoxing.aicore.persistent.message.i
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    MessageCenter.m19319g(this.f17065a, messageSetting, abstractC40454m, (Boolean) obj);
                }
            });
        } else if (messageSetting.m19349c()) {
            messageCenter.m19337t(Type.update, abstractC40454m, messageSetting);
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m19317e(final MessageCenter messageCenter, String str, final MessageSetting messageSetting) {
        messageCenter.getClass();
        final C40449h c40449hM19384d = C5807m.m19384d(str);
        C40005o.m162647o(C0092b.m378f().m385g(), str).observeForever(new Observer() { // from class: com.chaoxing.aicore.persistent.message.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MessageCenter.m19313a(this.f17034a, messageSetting, c40449hM19384d, (Boolean) obj);
            }
        });
    }

    /* renamed from: g */
    public static /* synthetic */ void m19319g(MessageCenter messageCenter, MessageSetting messageSetting, AbstractC40454m abstractC40454m, Boolean bool) {
        messageCenter.getClass();
        if (messageSetting.m19349c() && bool == Boolean.TRUE) {
            messageCenter.m19337t(Type.update, abstractC40454m, messageSetting);
        }
    }

    /* renamed from: h */
    public static /* synthetic */ void m19320h(MessageCenter messageCenter) {
        messageCenter.getClass();
        messageCenter.m19337t(Type.cancel_receive, null, new MessageSetting());
    }

    /* renamed from: j */
    public static /* synthetic */ void m19322j(MessageCenter messageCenter, MessageSetting messageSetting, AbstractC40454m abstractC40454m) {
        messageCenter.getClass();
        if (messageSetting.m19350d() && abstractC40454m.mo19405M() && !m19325s(abstractC40454m)) {
            messageCenter.m19336r(abstractC40454m);
        }
        if (messageSetting.m19349c()) {
            messageCenter.m19337t(Type.receive, abstractC40454m, messageSetting);
        }
    }

    /* renamed from: o */
    public static C5827a m19323o() {
        return m19324q().f17027d;
    }

    /* renamed from: s */
    public static boolean m19325s(AbstractC40454m message) {
        if (message.m164488o() == AiPlatform.cx_chat) {
            return true;
        }
        return false;
    }

    /* renamed from: u */
    public static C5832f m19326u() {
        return m19324q().f17028e;
    }

    /* renamed from: C */
    public void m19328C(AbstractC40454m message, @NonNull MessageSetting setting) {
        m19339w(message, setting);
    }

    /* renamed from: r */
    public final void m19336r(AbstractC40454m aiMessage) {
        C40005o.m162625I(C0092b.m378f().m385g(), aiMessage).observeForever(new Observer() { // from class: com.chaoxing.aicore.persistent.message.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Log.d("ai replace message::", "result:" + ((Long) obj));
            }
        });
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.MessageCenter$b */
    public static class C5784b implements InterfaceC5783a {
        @Override // com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5783a
        /* renamed from: S8 */
        public void mo19345S8() {
        }

        @Override // com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5783a
        /* renamed from: K2 */
        public void mo19344K2(AbstractC40454m message) {
        }

        @Override // com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5783a
        /* renamed from: m4 */
        public void mo19346m4(AiTipMessage message) {
        }

        @Override // com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5783a
        /* renamed from: J4 */
        public void mo19343J4(AbstractC40454m message, MessageSetting messageSetting) {
        }
    }
}
