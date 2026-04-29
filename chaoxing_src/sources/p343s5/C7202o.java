package p343s5;

import a5.d;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.C5283n;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.p174db.AiMessageCacheDatabase;
import com.chaoxing.aicore.persistent.message.p174db.model.AiMessageCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p257k5.C6099a;
import p311p4.C6610a;
import p311p4.InterfaceC6612c;
import p353t5.InterfaceC7273a;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;
import p363u5.C7379h;
import p412z4.C7905a;
import p414z6.C7910b;
import q50.l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s5.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7202o {
    /* renamed from: r */
    public static AbstractC7384m m24135r(Context context, String robotId, String conId, String platform) {
        List<AbstractC7384m> listM24103B = m24103B(context, robotId, conId, platform, 1);
        if (listM24103B.isEmpty()) {
            return null;
        }
        return listM24103B.get(0);
    }

    /* renamed from: s */
    public static AbstractC7384m m24136s(Context context, String conId, String platform) {
        List<AbstractC7384m> listM24104C = m24104C(context, conId, platform, 1);
        if (listM24104C.isEmpty()) {
            return null;
        }
        return listM24104C.get(0);
    }

    /* renamed from: t */
    public static AbstractC7384m m24137t(Context context, String robotId, String platform) {
        List<AbstractC7384m> listM24106E = m24106E(context, robotId, platform, 1);
        if (listM24106E.isEmpty()) {
            return null;
        }
        return listM24106E.get(0);
    }

    /* renamed from: G */
    public static String m24108G(AbstractC7384m message) {
        return message instanceof AbstractC7375d ? message.m24725y() : message.m24724x();
    }

    /* renamed from: H */
    public static long m24109H(Context context, AbstractC7384m message) throws Exception {
        long jMo24420j = -1;
        if (message != null && message.mo16145M()) {
            AiMessageCache aiMessageCacheM24130m = m24130m(message);
            if (aiMessageCacheM24130m == null) {
                return -1L;
            }
            String strM24108G = m24108G(message);
            AiMessageCache aiMessageCacheMo24418h = m24111J(context, strM24108G).mo24418h(message.m24700j());
            if (aiMessageCacheMo24418h != null) {
                aiMessageCacheM24130m.setId(aiMessageCacheMo24418h.getId());
                aiMessageCacheM24130m.setCreate_time(aiMessageCacheMo24418h.getCreate_time());
                return m24111J(context, strM24108G).mo24421k(aiMessageCacheM24130m);
            }
            jMo24420j = m24111J(context, strM24108G).mo24420j(aiMessageCacheM24130m);
            if (jMo24420j >= 0 && d.e().m15749k().m15800d()) {
                C7910b.m26177a().mo26181a(message);
            }
        }
        return jMo24420j;
    }

    /* renamed from: K */
    public static long m24112K(Context context, AbstractC7384m message) throws Exception {
        AiMessageCache aiMessageCacheM24130m;
        if (message == null || !message.mo16145M() || (aiMessageCacheM24130m = m24130m(message)) == null) {
            return -1L;
        }
        return m24111J(context, m24108G(message)).mo24416f(aiMessageCacheM24130m);
    }

    @WorkerThread
    /* renamed from: x */
    public static C6099a m24141x(Context context, C7203p condition) throws Exception {
        if (TextUtils.equals(condition.f22623f, AiPlatform.star.name())) {
            return m24102A(context, condition);
        }
        if (TextUtils.equals(condition.f22623f, AiPlatform.coze.name())) {
            return m24143z(context, condition);
        }
        if (TextUtils.equals(condition.f22623f, AiPlatform.robot.name())) {
            return m24143z(context, condition);
        }
        if (TextUtils.equals(condition.f22623f, AiPlatform.learning.name())) {
            return m24143z(context, condition);
        }
        C6099a c6099a = new C6099a();
        c6099a.m20456f(new ArrayList());
        return c6099a;
    }

    @WorkerThread
    /* renamed from: A */
    public static C6099a m24102A(Context appContext, C7203p condition) throws Exception {
        List<AiMessageCache> listMo24425o = m24111J(appContext, condition.m24144a()).mo24425o(condition.f22622e, condition.f22624g);
        boolean z9 = false;
        if (listMo24425o.size() == condition.f22624g && !listMo24425o.isEmpty()) {
            if (m24111J(appContext, condition.m24144a()).mo24413c(listMo24425o.get(listMo24425o.size() - 1).getCreate_time()) > 0) {
                z9 = true;
            }
        }
        List<AbstractC7384m> listM16191a = C5283n.m16191a(appContext, listMo24425o);
        if (condition.f22625h) {
            m24133p(listM16191a);
        }
        C6099a c6099a = new C6099a();
        c6099a.m20456f(listM16191a);
        c6099a.m20454d(z9);
        return c6099a;
    }

    /* renamed from: B */
    public static List<AbstractC7384m> m24103B(Context context, String robotId, String conId, String platform, int count) {
        return C5283n.m16191a(context, m24111J(context, m24107F()).mo24411a(robotId, conId, platform, count));
    }

    /* renamed from: C */
    public static List<AbstractC7384m> m24104C(Context context, String conId, String platform, int count) {
        return C5283n.m16191a(context, m24111J(context, m24107F()).mo24414d(conId, platform, count));
    }

    /* renamed from: D */
    public static List<AbstractC7384m> m24105D(Context context, String conId, long startTime, String platform, int count) {
        return C5283n.m16191a(context, m24111J(context, m24107F()).mo24430t(conId, startTime, platform, count));
    }

    /* renamed from: E */
    public static List<AbstractC7384m> m24106E(Context context, String robotId, String platform, int count) {
        return C5283n.m16191a(context, m24111J(context, m24107F()).mo24429s(robotId, platform, count));
    }

    /* renamed from: F */
    public static String m24107F() {
        String uid = AiAccountManager.m15657c().m15659d().getUid();
        if (TextUtils.isEmpty(uid)) {
            return C5281m.f15346b;
        }
        return uid;
    }

    /* renamed from: I */
    public static LiveData<Long> m24110I(Context context, final AbstractC7384m message) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: s5.a
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return Long.valueOf(C7202o.m24109H(applicationContext, message));
            }
        }).execute(), new l() { // from class: s5.f
            public final Object invoke(Object obj) {
                return C7202o.m24120c((AiCallData) obj);
            }
        });
    }

    /* renamed from: J */
    public static InterfaceC7273a m24111J(Context context, String uid) {
        return AiMessageCacheDatabase.m16100h(context, uid).mo16101i();
    }

    /* renamed from: L */
    public static LiveData<Long> m24113L(Context context, final AbstractC7384m message) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: s5.i
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return Long.valueOf(C7202o.m24112K(applicationContext, message));
            }
        }).execute(), new l() { // from class: s5.j
            public final Object invoke(Object obj) {
                return C7202o.m24129l((AiCallData) obj);
            }
        });
    }

    /* renamed from: M */
    public static boolean m24114M(Context context, AbstractC7384m message) throws Exception {
        AiMessageCache aiMessageCacheM24130m = m24130m(message);
        if (aiMessageCacheM24130m == null) {
            return false;
        }
        String strM24108G = m24108G(message);
        AiMessageCache aiMessageCacheMo24418h = m24111J(context, strM24108G).mo24418h(message.m24700j());
        if (aiMessageCacheMo24418h == null) {
            return false;
        }
        aiMessageCacheM24130m.setId(aiMessageCacheMo24418h.getId());
        aiMessageCacheM24130m.setCreate_time(aiMessageCacheMo24418h.getCreate_time());
        if (m24111J(context, strM24108G).mo24421k(aiMessageCacheM24130m) <= 0) {
            return false;
        }
        return true;
    }

    /* renamed from: N */
    public static LiveData<Boolean> m24115N(Context context, final AbstractC7384m message) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: s5.g
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return Boolean.valueOf(C7202o.m24114M(applicationContext, message));
            }
        }).execute(), new l() { // from class: s5.h
            public final Object invoke(Object obj) {
                return C7202o.m24125h((AiCallData) obj);
            }
        });
    }

    /* renamed from: O */
    public static boolean m24116O(Context context, String msgId, MessageExtra messageExtra) {
        if (m24111J(context, m24107F()).mo24419i(msgId, C7905a.m26119g(messageExtra)) > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: P */
    public static LiveData<Boolean> m24117P(Context context, final String msgId, final MessageExtra messageExtra) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: s5.k
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return Boolean.valueOf(C7202o.m24116O(applicationContext, msgId, messageExtra));
            }
        }).execute(), new l() { // from class: s5.l
            public final Object invoke(Object obj) {
                return C7202o.m24119b((AiCallData) obj);
            }
        });
    }

    /* renamed from: b */
    public static /* synthetic */ Boolean m24119b(AiCallData aiCallData) {
        boolean z9;
        if (aiCallData.isSuccess() && aiCallData.getData() == Boolean.TRUE) {
            z9 = true;
        } else {
            z9 = false;
        }
        return Boolean.valueOf(z9);
    }

    /* renamed from: c */
    public static /* synthetic */ Long m24120c(AiCallData aiCallData) {
        long jLongValue;
        if (aiCallData.isSuccess()) {
            jLongValue = ((Long) aiCallData.getData()).longValue();
        } else {
            jLongValue = -1;
        }
        return Long.valueOf(jLongValue);
    }

    /* renamed from: f */
    public static /* synthetic */ C6099a m24123f(AiCallData aiCallData) {
        if (aiCallData.isSuccess()) {
            return (C6099a) aiCallData.getData();
        }
        C6099a c6099a = new C6099a();
        c6099a.m20456f(new ArrayList());
        return c6099a;
    }

    /* renamed from: h */
    public static /* synthetic */ Boolean m24125h(AiCallData aiCallData) {
        boolean z9;
        if (aiCallData.isSuccess() && aiCallData.getData() == Boolean.TRUE) {
            z9 = true;
        } else {
            z9 = false;
        }
        return Boolean.valueOf(z9);
    }

    /* renamed from: l */
    public static /* synthetic */ Long m24129l(AiCallData aiCallData) {
        long jLongValue;
        if (aiCallData.isSuccess()) {
            jLongValue = ((Long) aiCallData.getData()).longValue();
        } else {
            jLongValue = -1;
        }
        return Long.valueOf(jLongValue);
    }

    /* renamed from: m */
    public static AiMessageCache m24130m(AbstractC7384m message) {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        String strMo16146u0 = message.mo16146u0();
        if (TextUtils.isEmpty(strMo16146u0)) {
            return null;
        }
        AiMessageCache aiMessageCache = new AiMessageCache();
        aiMessageCache.setMsg_id(message.m24700j());
        aiMessageCache.setUid(message.m24725y());
        aiMessageCache.setTo_uid(message.m24724x());
        aiMessageCache.setMsg(strMo16146u0);
        aiMessageCache.setMsg_type(message.m24704l().name());
        if (message.m24698i() != null) {
            aiMessageCache.setExtra(C7905a.m26119g(message.m24698i()));
        }
        if (message.m24692f() > 0) {
            jCurrentTimeMillis = message.m24692f();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        aiMessageCache.setCreate_time(jCurrentTimeMillis);
        if (message.m24726z() > 0) {
            jCurrentTimeMillis2 = message.m24726z();
        } else {
            jCurrentTimeMillis2 = System.currentTimeMillis();
        }
        aiMessageCache.setUpdate_time(jCurrentTimeMillis2);
        aiMessageCache.setS_conversation_id(message.m24661A());
        aiMessageCache.setS_message_id(message.m24662B());
        aiMessageCache.setRobot_id(message.m24715r());
        aiMessageCache.setPlatform(message.m24710o().name());
        aiMessageCache.setTaskId(message.m24722v());
        aiMessageCache.setTaskName(message.m24723w());
        aiMessageCache.setDelete_state(message.m24694g());
        aiMessageCache.setMsg_state(message.m24702k());
        return aiMessageCache;
    }

    /* renamed from: n */
    public static boolean m24131n(Context context, String msgId) {
        boolean z9;
        if (m24111J(context, m24107F()).mo24412b(msgId) > 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9 && d.e().m15749k().m15800d()) {
            C7910b.m26177a().mo26182b(msgId);
        }
        return z9;
    }

    /* renamed from: o */
    public static LiveData<Boolean> m24132o(Context context, final String msgId) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: s5.m
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return Boolean.valueOf(C7202o.m24131n(applicationContext, msgId));
            }
        }).execute(), new l() { // from class: s5.n
            public final Object invoke(Object obj) {
                return (Boolean) ((AiCallData) obj).getData();
            }
        });
    }

    /* renamed from: p */
    public static void m24133p(List<AbstractC7384m> messageList) {
        Iterator<AbstractC7384m> it = messageList.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof C7379h) {
                it.remove();
            }
        }
    }

    /* renamed from: q */
    public static List<AbstractC7384m> m24134q(Context context, String puid) {
        return C5283n.m16191a(context, m24111J(context, puid).mo24422l());
    }

    /* renamed from: u */
    public static AbstractC7384m m24138u(Context context, String robotId, long time, String platform) {
        List<AbstractC7384m> listM16191a = C5283n.m16191a(context, m24111J(context, m24107F()).mo24417g(robotId, time, platform, 1));
        if (!listM16191a.isEmpty()) {
            return listM16191a.get(0);
        }
        return null;
    }

    /* renamed from: v */
    public static AbstractC7384m m24139v(Context context, String msgId) {
        AiMessageCache aiMessageCacheMo24418h = m24111J(context, m24107F()).mo24418h(msgId);
        if (aiMessageCacheMo24418h == null) {
            return null;
        }
        return C5283n.m16192b(aiMessageCacheMo24418h);
    }

    /* renamed from: w */
    public static LiveData<AbstractC7384m> m24140w(Context context, final String msgId) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: s5.b
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C7202o.m24139v(applicationContext, msgId);
            }
        }).execute(), new l() { // from class: s5.c
            public final Object invoke(Object obj) {
                return (AbstractC7384m) ((AiCallData) obj).getData();
            }
        });
    }

    @MainThread
    /* renamed from: y */
    public static LiveData<C6099a> m24142y(Context context, final C7203p condition) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: s5.d
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C7202o.m24141x(applicationContext, condition);
            }
        }).execute(), new l() { // from class: s5.e
            public final Object invoke(Object obj) {
                return C7202o.m24123f((AiCallData) obj);
            }
        });
    }

    @WorkerThread
    /* renamed from: z */
    public static C6099a m24143z(Context appContext, C7203p condition) throws Exception {
        List<AiMessageCache> listMo24417g;
        InterfaceC7273a interfaceC7273aM24111J = m24111J(appContext, condition.m24144a());
        if (!TextUtils.isEmpty(condition.f22620c)) {
            listMo24417g = interfaceC7273aM24111J.mo24427q(condition.f22619b, condition.f22620c, condition.f22622e, condition.f22623f, condition.f22624g);
        } else {
            listMo24417g = interfaceC7273aM24111J.mo24417g(condition.f22619b, condition.f22622e, condition.f22623f, condition.f22624g);
        }
        boolean z9 = false;
        if (listMo24417g.size() == condition.f22624g && !listMo24417g.isEmpty()) {
            long create_time = listMo24417g.get(listMo24417g.size() - 1).getCreate_time();
            if (TextUtils.isEmpty(condition.f22620c) ? interfaceC7273aM24111J.mo24426p(condition.f22619b, create_time, condition.f22623f) > 0 : interfaceC7273aM24111J.mo24428r(condition.f22619b, condition.f22620c, create_time, condition.f22623f) > 0) {
                z9 = true;
            }
        }
        List<AbstractC7384m> listM16191a = C5283n.m16191a(appContext, listMo24417g);
        if (condition.f22625h) {
            m24133p(listM16191a);
        }
        C6099a c6099a = new C6099a();
        c6099a.m20456f(listM16191a);
        c6099a.m20454d(z9);
        return c6099a;
    }
}
