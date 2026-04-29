package p942s5;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5809n;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.p207db.AiMessageCacheDatabase;
import com.chaoxing.aicore.persistent.message.p207db.model.AiMessageCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p006a5.C0094d;
import p1145z4.C41869a;
import p1147z6.C41879b;
import p707k5.C35263a;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import p957t5.InterfaceC40192a;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;
import p978u5.C40449h;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s5.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40005o {
    /* renamed from: r */
    public static AbstractC40454m m162650r(Context context, String robotId, String conId, String platform) {
        List<AbstractC40454m> listM162618B = m162618B(context, robotId, conId, platform, 1);
        if (listM162618B.isEmpty()) {
            return null;
        }
        return listM162618B.get(0);
    }

    /* renamed from: s */
    public static AbstractC40454m m162651s(Context context, String conId, String platform) {
        List<AbstractC40454m> listM162619C = m162619C(context, conId, platform, 1);
        if (listM162619C.isEmpty()) {
            return null;
        }
        return listM162619C.get(0);
    }

    /* renamed from: t */
    public static AbstractC40454m m162652t(Context context, String robotId, String platform) {
        List<AbstractC40454m> listM162621E = m162621E(context, robotId, platform, 1);
        if (listM162621E.isEmpty()) {
            return null;
        }
        return listM162621E.get(0);
    }

    /* renamed from: G */
    public static String m162623G(AbstractC40454m message) {
        return message instanceof AbstractC40445d ? message.m164503y() : message.m164502x();
    }

    /* renamed from: H */
    public static long m162624H(Context context, AbstractC40454m message) throws Exception {
        long jMo163320j = -1;
        if (message != null && message.mo19405M()) {
            AiMessageCache aiMessageCacheM162645m = m162645m(message);
            if (aiMessageCacheM162645m == null) {
                return -1L;
            }
            String strM162623G = m162623G(message);
            AiMessageCache aiMessageCacheMo163318h = m162626J(context, strM162623G).mo163318h(message.m164478j());
            if (aiMessageCacheMo163318h != null) {
                aiMessageCacheM162645m.setId(aiMessageCacheMo163318h.getId());
                aiMessageCacheM162645m.setCreate_time(aiMessageCacheMo163318h.getCreate_time());
                return m162626J(context, strM162623G).mo163321k(aiMessageCacheM162645m);
            }
            jMo163320j = m162626J(context, strM162623G).mo163320j(aiMessageCacheM162645m);
            if (jMo163320j >= 0 && C0094d.m405e().m19009k().m19060d()) {
                C41879b.m169324a().mo169328a(message);
            }
        }
        return jMo163320j;
    }

    /* renamed from: K */
    public static long m162627K(Context context, AbstractC40454m message) throws Exception {
        AiMessageCache aiMessageCacheM162645m;
        if (message == null || !message.mo19405M() || (aiMessageCacheM162645m = m162645m(message)) == null) {
            return -1L;
        }
        return m162626J(context, m162623G(message)).mo163316f(aiMessageCacheM162645m);
    }

    @WorkerThread
    /* renamed from: x */
    public static C35263a m162656x(Context context, C40006p condition) throws Exception {
        if (TextUtils.equals(condition.f145897f, AiPlatform.star.name())) {
            return m162617A(context, condition);
        }
        if (TextUtils.equals(condition.f145897f, AiPlatform.coze.name())) {
            return m162658z(context, condition);
        }
        if (TextUtils.equals(condition.f145897f, AiPlatform.robot.name())) {
            return m162658z(context, condition);
        }
        if (TextUtils.equals(condition.f145897f, AiPlatform.learning.name())) {
            return m162658z(context, condition);
        }
        C35263a c35263a = new C35263a();
        c35263a.m140343f(new ArrayList());
        return c35263a;
    }

    @WorkerThread
    /* renamed from: A */
    public static C35263a m162617A(Context appContext, C40006p condition) throws Exception {
        List<AiMessageCache> listMo163325o = m162626J(appContext, condition.m162659a()).mo163325o(condition.f145896e, condition.f145898g);
        boolean z11 = false;
        if (listMo163325o.size() == condition.f145898g && !listMo163325o.isEmpty()) {
            if (m162626J(appContext, condition.m162659a()).mo163313c(listMo163325o.get(listMo163325o.size() - 1).getCreate_time()) > 0) {
                z11 = true;
            }
        }
        List<AbstractC40454m> listM19451a = C5809n.m19451a(appContext, listMo163325o);
        if (condition.f145899h) {
            m162648p(listM19451a);
        }
        C35263a c35263a = new C35263a();
        c35263a.m140343f(listM19451a);
        c35263a.m140341d(z11);
        return c35263a;
    }

    /* renamed from: B */
    public static List<AbstractC40454m> m162618B(Context context, String robotId, String conId, String platform, int count) {
        return C5809n.m19451a(context, m162626J(context, m162622F()).mo163311a(robotId, conId, platform, count));
    }

    /* renamed from: C */
    public static List<AbstractC40454m> m162619C(Context context, String conId, String platform, int count) {
        return C5809n.m19451a(context, m162626J(context, m162622F()).mo163314d(conId, platform, count));
    }

    /* renamed from: D */
    public static List<AbstractC40454m> m162620D(Context context, String conId, long startTime, String platform, int count) {
        return C5809n.m19451a(context, m162626J(context, m162622F()).mo163330t(conId, startTime, platform, count));
    }

    /* renamed from: E */
    public static List<AbstractC40454m> m162621E(Context context, String robotId, String platform, int count) {
        return C5809n.m19451a(context, m162626J(context, m162622F()).mo163329s(robotId, platform, count));
    }

    /* renamed from: F */
    public static String m162622F() {
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        if (TextUtils.isEmpty(uid)) {
            return "guest";
        }
        return uid;
    }

    /* renamed from: I */
    public static LiveData<Long> m162625I(Context context, final AbstractC40454m message) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: s5.a
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return Long.valueOf(C40005o.m162624H(applicationContext, message));
            }
        }).execute(), new InterfaceC39210l() { // from class: s5.f
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C40005o.m162635c((AiCallData) obj);
            }
        });
    }

    /* renamed from: J */
    public static InterfaceC40192a m162626J(Context context, String uid) {
        return AiMessageCacheDatabase.m19360h(context, uid).mo19361i();
    }

    /* renamed from: L */
    public static LiveData<Long> m162628L(Context context, final AbstractC40454m message) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: s5.i
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return Long.valueOf(C40005o.m162627K(applicationContext, message));
            }
        }).execute(), new InterfaceC39210l() { // from class: s5.j
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C40005o.m162644l((AiCallData) obj);
            }
        });
    }

    /* renamed from: M */
    public static boolean m162629M(Context context, AbstractC40454m message) throws Exception {
        AiMessageCache aiMessageCacheM162645m = m162645m(message);
        if (aiMessageCacheM162645m == null) {
            return false;
        }
        String strM162623G = m162623G(message);
        AiMessageCache aiMessageCacheMo163318h = m162626J(context, strM162623G).mo163318h(message.m164478j());
        if (aiMessageCacheMo163318h == null) {
            return false;
        }
        aiMessageCacheM162645m.setId(aiMessageCacheMo163318h.getId());
        aiMessageCacheM162645m.setCreate_time(aiMessageCacheMo163318h.getCreate_time());
        if (m162626J(context, strM162623G).mo163321k(aiMessageCacheM162645m) <= 0) {
            return false;
        }
        return true;
    }

    /* renamed from: N */
    public static LiveData<Boolean> m162630N(Context context, final AbstractC40454m message) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: s5.g
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return Boolean.valueOf(C40005o.m162629M(applicationContext, message));
            }
        }).execute(), new InterfaceC39210l() { // from class: s5.h
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C40005o.m162640h((AiCallData) obj);
            }
        });
    }

    /* renamed from: O */
    public static boolean m162631O(Context context, String msgId, MessageExtra messageExtra) {
        if (m162626J(context, m162622F()).mo163319i(msgId, C41869a.m169307g(messageExtra)) > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: P */
    public static LiveData<Boolean> m162632P(Context context, final String msgId, final MessageExtra messageExtra) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: s5.k
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return Boolean.valueOf(C40005o.m162631O(applicationContext, msgId, messageExtra));
            }
        }).execute(), new InterfaceC39210l() { // from class: s5.l
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C40005o.m162634b((AiCallData) obj);
            }
        });
    }

    /* renamed from: b */
    public static /* synthetic */ Boolean m162634b(AiCallData aiCallData) {
        boolean z11;
        if (aiCallData.isSuccess() && aiCallData.getData() == Boolean.TRUE) {
            z11 = true;
        } else {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    /* renamed from: c */
    public static /* synthetic */ Long m162635c(AiCallData aiCallData) {
        long jLongValue;
        if (aiCallData.isSuccess()) {
            jLongValue = ((Long) aiCallData.getData()).longValue();
        } else {
            jLongValue = -1;
        }
        return Long.valueOf(jLongValue);
    }

    /* renamed from: f */
    public static /* synthetic */ C35263a m162638f(AiCallData aiCallData) {
        if (aiCallData.isSuccess()) {
            return (C35263a) aiCallData.getData();
        }
        C35263a c35263a = new C35263a();
        c35263a.m140343f(new ArrayList());
        return c35263a;
    }

    /* renamed from: h */
    public static /* synthetic */ Boolean m162640h(AiCallData aiCallData) {
        boolean z11;
        if (aiCallData.isSuccess() && aiCallData.getData() == Boolean.TRUE) {
            z11 = true;
        } else {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    /* renamed from: l */
    public static /* synthetic */ Long m162644l(AiCallData aiCallData) {
        long jLongValue;
        if (aiCallData.isSuccess()) {
            jLongValue = ((Long) aiCallData.getData()).longValue();
        } else {
            jLongValue = -1;
        }
        return Long.valueOf(jLongValue);
    }

    /* renamed from: m */
    public static AiMessageCache m162645m(AbstractC40454m message) {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        String strMo19406u0 = message.mo19406u0();
        if (TextUtils.isEmpty(strMo19406u0)) {
            return null;
        }
        AiMessageCache aiMessageCache = new AiMessageCache();
        aiMessageCache.setMsg_id(message.m164478j());
        aiMessageCache.setUid(message.m164503y());
        aiMessageCache.setTo_uid(message.m164502x());
        aiMessageCache.setMsg(strMo19406u0);
        aiMessageCache.setMsg_type(message.m164482l().name());
        if (message.m164476i() != null) {
            aiMessageCache.setExtra(C41869a.m169307g(message.m164476i()));
        }
        if (message.m164470f() > 0) {
            jCurrentTimeMillis = message.m164470f();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        aiMessageCache.setCreate_time(jCurrentTimeMillis);
        if (message.m164504z() > 0) {
            jCurrentTimeMillis2 = message.m164504z();
        } else {
            jCurrentTimeMillis2 = System.currentTimeMillis();
        }
        aiMessageCache.setUpdate_time(jCurrentTimeMillis2);
        aiMessageCache.setS_conversation_id(message.m164439A());
        aiMessageCache.setS_message_id(message.m164440B());
        aiMessageCache.setRobot_id(message.m164493r());
        aiMessageCache.setPlatform(message.m164488o().name());
        aiMessageCache.setTaskId(message.m164500v());
        aiMessageCache.setTaskName(message.m164501w());
        aiMessageCache.setDelete_state(message.m164472g());
        aiMessageCache.setMsg_state(message.m164480k());
        return aiMessageCache;
    }

    /* renamed from: n */
    public static boolean m162646n(Context context, String msgId) {
        boolean z11;
        if (m162626J(context, m162622F()).mo163312b(msgId) > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 && C0094d.m405e().m19009k().m19060d()) {
            C41879b.m169324a().mo169329b(msgId);
        }
        return z11;
    }

    /* renamed from: o */
    public static LiveData<Boolean> m162647o(Context context, final String msgId) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: s5.m
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return Boolean.valueOf(C40005o.m162646n(applicationContext, msgId));
            }
        }).execute(), new InterfaceC39210l() { // from class: s5.n
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return (Boolean) ((AiCallData) obj).getData();
            }
        });
    }

    /* renamed from: p */
    public static void m162648p(List<AbstractC40454m> messageList) {
        Iterator<AbstractC40454m> it = messageList.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof C40449h) {
                it.remove();
            }
        }
    }

    /* renamed from: q */
    public static List<AbstractC40454m> m162649q(Context context, String puid) {
        return C5809n.m19451a(context, m162626J(context, puid).mo163322l());
    }

    /* renamed from: u */
    public static AbstractC40454m m162653u(Context context, String robotId, long time, String platform) {
        List<AbstractC40454m> listM19451a = C5809n.m19451a(context, m162626J(context, m162622F()).mo163317g(robotId, time, platform, 1));
        if (!listM19451a.isEmpty()) {
            return listM19451a.get(0);
        }
        return null;
    }

    /* renamed from: v */
    public static AbstractC40454m m162654v(Context context, String msgId) {
        AiMessageCache aiMessageCacheMo163318h = m162626J(context, m162622F()).mo163318h(msgId);
        if (aiMessageCacheMo163318h == null) {
            return null;
        }
        return C5809n.m19452b(aiMessageCacheMo163318h);
    }

    /* renamed from: w */
    public static LiveData<AbstractC40454m> m162655w(Context context, final String msgId) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: s5.b
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C40005o.m162654v(applicationContext, msgId);
            }
        }).execute(), new InterfaceC39210l() { // from class: s5.c
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return (AbstractC40454m) ((AiCallData) obj).getData();
            }
        });
    }

    @MainThread
    /* renamed from: y */
    public static LiveData<C35263a> m162657y(Context context, final C40006p condition) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: s5.d
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C40005o.m162656x(applicationContext, condition);
            }
        }).execute(), new InterfaceC39210l() { // from class: s5.e
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C40005o.m162638f((AiCallData) obj);
            }
        });
    }

    @WorkerThread
    /* renamed from: z */
    public static C35263a m162658z(Context appContext, C40006p condition) throws Exception {
        List<AiMessageCache> listMo163317g;
        InterfaceC40192a interfaceC40192aM162626J = m162626J(appContext, condition.m162659a());
        if (!TextUtils.isEmpty(condition.f145894c)) {
            listMo163317g = interfaceC40192aM162626J.mo163327q(condition.f145893b, condition.f145894c, condition.f145896e, condition.f145897f, condition.f145898g);
        } else {
            listMo163317g = interfaceC40192aM162626J.mo163317g(condition.f145893b, condition.f145896e, condition.f145897f, condition.f145898g);
        }
        boolean z11 = false;
        if (listMo163317g.size() == condition.f145898g && !listMo163317g.isEmpty()) {
            long create_time = listMo163317g.get(listMo163317g.size() - 1).getCreate_time();
            if (TextUtils.isEmpty(condition.f145894c) ? interfaceC40192aM162626J.mo163326p(condition.f145893b, create_time, condition.f145897f) > 0 : interfaceC40192aM162626J.mo163328r(condition.f145893b, condition.f145894c, create_time, condition.f145897f) > 0) {
                z11 = true;
            }
        }
        List<AbstractC40454m> listM19451a = C5809n.m19451a(appContext, listMo163317g);
        if (condition.f145899h) {
            m162648p(listM19451a);
        }
        C35263a c35263a = new C35263a();
        c35263a.m140343f(listM19451a);
        c35263a.m140341d(z11);
        return c35263a;
    }
}
