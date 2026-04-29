package eg;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.conferencesw.bean.ChannelTokenInfo;
import com.chaoxing.mobile.conferencesw.bean.LessonGroupData;
import com.chaoxing.mobile.conferencesw.bean.MeetExtend;
import com.chaoxing.mobile.conferencesw.bean.MeetingBean;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.p294to.TMsg;
import de.C32518b;
import de.C32535s;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: eg.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C32813c {

    /* renamed from: a */
    public static final String f126467a = "HyDataUtil";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eg.c$a */
    public class a implements Observer<C32518b<TData<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f126468a;

        public a(final Observer val$observer) {
            this.f126468a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<ContactPersonInfo>> apiResponse) {
            Observer observer = this.f126468a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eg.c$b */
    public class b implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f126469a;

        public b(final Observer val$observer) {
            this.f126469a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f126469a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eg.c$c */
    public class c implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f126470a;

        public c(final Observer val$observer) {
            this.f126470a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f126470a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eg.c$d */
    public class d implements Observer<C32518b<TData<LessonGroupData>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f126471a;

        public d(final Observer val$observer) {
            this.f126471a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<LessonGroupData>> apiResponse) {
            Observer observer = this.f126471a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eg.c$e */
    public class e implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f126472a;

        public e(final Observer val$observer) {
            this.f126472a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f126472a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eg.c$f */
    public class f implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f126473a;

        public f(final Observer val$observer) {
            this.f126473a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f126473a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eg.c$g */
    public class g implements Observer<C32518b<TData<MeetingBean>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f126474a;

        public g(final Observer val$observer) {
            this.f126474a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<MeetingBean>> apiResponse) {
            Observer observer = this.f126474a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eg.c$h */
    public class h implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f126475a;

        public h(final Observer val$observer) {
            this.f126475a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f126475a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eg.c$i */
    public class i implements Observer<C32518b<TData<Map<String, Object>>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f126476a;

        public i(final Observer val$observer) {
            this.f126476a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Map<String, Object>>> apiResponse) {
            Observer observer = this.f126476a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eg.c$j */
    public class j implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f126477a;

        public j(final Observer val$observer) {
            this.f126477a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f126477a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eg.c$l */
    public class l implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f126478a;

        public l(final Observer val$observer) {
            this.f126478a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f126478a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m133411a(Observer observer, C32518b c32518b) {
        if (observer != null) {
            observer.onChanged(c32518b);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m133412b(Observer observer, C32518b c32518b) {
        if (observer != null) {
            observer.onChanged(c32518b);
        }
    }

    /* renamed from: c */
    public static LiveData<C32518b<TData<String>>> m133413c(String puid, String mainScreenDeviceId, String requestUuid) {
        return ((InterfaceC32814d) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133483w(puid, mainScreenDeviceId, requestUuid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static void m133414d(Context context, String uuid, String pwd, String qrcode, int nextNotEnterPwd, Observer<C32518b<TData<Map<String, Object>>>> observer) {
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133449B(AccountManager.m97946E().m97969F().getPuid(), uuid, pwd, qrcode, nextNotEnterPwd).observe((LifecycleOwner) context, new i(observer));
    }

    /* renamed from: e */
    public static void m133415e(String uuid, String memberPuid, String classid, int isBan, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133486z(AccountManager.m97946E().m97969F().getPuid(), memberPuid, classid, uuid, isBan).observeForever(new l(observer));
    }

    /* renamed from: f */
    public static void m133416f(HashMap<String, String> map, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133454G(map).observeForever(new k());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public static void m133417g(Context context, String channelCodes, String activityId, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133462b(channelCodes, activityId).observe((LifecycleOwner) context, new j(observer));
    }

    /* renamed from: j */
    public static LiveData<C32518b<TData<MeetingBean>>> m133420j(String uuid, String classid, String qrcode, String ext, @Nullable String from) {
        return ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133450C(AccountManager.m97946E().m97969F().getPuid(), uuid, classid, qrcode, ext, from);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public static void m133421k(Context context, String uuid, String classid, String qrcode, String ext, @Nullable String from, Observer<C32518b<TData<MeetingBean>>> observer) {
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133450C(AccountManager.m97946E().m97969F().getPuid(), uuid, classid, qrcode, ext, from).observe((LifecycleOwner) context, new g(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public static void m133422l(Context context, String qrcode, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133469i(AccountManager.m97946E().m97969F().getPuid(), qrcode).observe((LifecycleOwner) context, new f(observer));
    }

    /* renamed from: o */
    public static LiveData<C32518b<TData<String>>> m133425o(String meet_uuid, long groupId, String activityId, String userAttendIds, int opt) {
        return ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133484x(meet_uuid, activityId, groupId, userAttendIds, opt);
    }

    /* renamed from: p */
    public static void m133426p(String puid, String meetUUid, String type, int value, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133468h(puid, meetUUid, type, value).observeForever(new b(observer));
    }

    /* renamed from: r */
    public static void m133428r(String meet_uuid, String meet_classId, String activityId, int type, Observer<C32518b<TData<LessonGroupData>>> observer) {
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133463c(meet_uuid, meet_classId, activityId, type).observeForever(new d(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s */
    public static void m133429s(Context context, String qrcode, String uuid, int type, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133478r(AccountManager.m97946E().m97969F().getPuid(), qrcode, uuid, type).observe((LifecycleOwner) context, new h(observer));
    }

    /* renamed from: t */
    public static void m133430t(String channel, int meetid, String createrPuid, int join, int out) {
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133448A(AccountManager.m97946E().m97969F().getPuid(), channel, meetid, createrPuid, join, out).observeForever(new n());
    }

    /* renamed from: u */
    public static void m133431u(String shareUid, String meetUUid, int isEnd, String channelId, String openVideoPeople, int tag, String groupId, String activityId, Observer<C32518b<TData<ContactPersonInfo>>> observer) {
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133464d(shareUid, meetUUid, isEnd, channelId, openVideoPeople, tag, groupId, activityId).observeForever(new a(observer));
    }

    /* renamed from: v */
    public static void m133432v(String channel, int meetid, int level) {
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133474n(meetid, channel, AccountManager.m97946E().m97969F().getPuid(), level).observeForever(new m());
    }

    /* renamed from: w */
    public static void m133433w(String meet_uuid, String meet_classId, String activityId, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133460M(meet_uuid, meet_classId, activityId).observeForever(new e(observer));
    }

    /* renamed from: h */
    public static LiveData<C32518b<TMsg<ChannelTokenInfo>>> m133418h(String channelCode) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return ((InterfaceC32814d) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133475o(puid, puid, channelCode);
    }

    /* renamed from: i */
    public static LiveData<C32518b<TMsg<ChannelTokenInfo>>> m133419i(String puid, String channelCode) {
        return ((InterfaceC32814d) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133475o(puid, AccountManager.m97946E().m97969F().getPuid(), channelCode);
    }

    /* renamed from: m */
    public static void m133423m(String puid, String meetUUid, long activityId, final Observer<C32518b<TData<MeetExtend>>> observer) {
        C6335d.m22919d().mo22909i(f126467a, "getMeetingSetting..");
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133477q(puid, meetUUid, activityId).observeForever(new Observer() { // from class: eg.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C32813c.m133412b(observer, (C32518b) obj);
            }
        });
    }

    /* renamed from: n */
    public static void m133424n(String uuid, String puid, String name, String fid, String schoolName, String phone, String aliasName, final Observer<C32518b<TDataListNew<String>>> observer) {
        C6335d.m22919d().mo22909i(f126467a, "getWatermarkInfo..");
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133467g(uuid, puid, name, fid, schoolName, phone, aliasName).observeForever(new Observer() { // from class: eg.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C32813c.m133411a(observer, (C32518b) obj);
            }
        });
    }

    /* renamed from: q */
    public static void m133427q(String puid, String meetUUid, String params, long activityId, long groupId, Observer<C32518b<TData<String>>> observer) {
        C6335d.m22919d().mo22909i(f126467a, "meetSet..");
        ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133457J(puid, meetUUid, params, activityId, groupId).observeForever(new c(observer));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eg.c$k */
    public class k implements Observer<C32518b<TData<String>>> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eg.c$m */
    public class m implements Observer<C32518b<TData<String>>> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eg.c$n */
    public class n implements Observer<C32518b<TData<String>>> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
        }
    }
}
