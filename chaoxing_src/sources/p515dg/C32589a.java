package p515dg;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.conferencesw.bean.MeetExtend;
import com.chaoxing.mobile.conferencesw.bean.MeetRecordData;
import com.chaoxing.mobile.conferencesw.bean.MeetRoomBgData;
import com.chaoxing.mobile.conferencesw.bean.VirtureBgBean;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataListNew;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import eg.InterfaceC32814d;
import java.lang.reflect.InvocationTargetException;
import p693js.C35189c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dg.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C32589a {

    /* renamed from: a */
    public static C32589a f125943a = new C32589a();

    /* renamed from: b */
    public static boolean f125944b = false;

    /* renamed from: c */
    public static String f125945c = "SP_KEY_MEET_OPEN_STATUS_";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: dg.a$a */
    public class a implements InterfaceC40499d<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f125946a;

        public a(final MediatorLiveData val$liveData) {
            this.f125946a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ContactPersonInfo contactPersonInfo) {
            MediatorLiveData mediatorLiveData = this.f125946a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(contactPersonInfo);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: dg.a$b */
    public class b implements InterfaceC40498c<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ Context f125948a;

        /* renamed from: b */
        public final /* synthetic */ String f125949b;

        public b(final Context val$context, final String val$puid) {
            this.f125948a = val$context;
            this.f125949b = val$puid;
        }

        /* renamed from: a */
        public ContactPersonInfo m132511a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ContactPersonInfo contactPersonInfoM139873P = C35189c.m139842N(this.f125948a).m139873P(this.f125949b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return contactPersonInfoM139873P;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ContactPersonInfo doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ContactPersonInfo contactPersonInfoM132511a = m132511a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return contactPersonInfoM132511a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: dg.a$c */
    public class c implements Observer<C32518b<TData<Boolean>>> {

        /* renamed from: a */
        public final /* synthetic */ String f125951a;

        /* renamed from: b */
        public final /* synthetic */ String f125952b;

        public c(final String val$puid, final String val$fid) {
            this.f125951a = val$puid;
            this.f125952b = val$fid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<Boolean>> tDataApiResponse) {
            TData<Boolean> tData;
            if (tDataApiResponse != null) {
                try {
                    if (!tDataApiResponse.m132376g() || (tData = tDataApiResponse.f125855c) == null) {
                        return;
                    }
                    boolean zBooleanValue = tData.getData().booleanValue();
                    C32589a.f125944b = zBooleanValue;
                    C32589a.m132494q(this.f125951a, this.f125952b, zBooleanValue);
                    C6335d.m22919d().m23008u().mo22909i("getMeetOpenStatus", " ==== " + C32589a.f125944b);
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().mo22903b("getMeetOpenStatus", "error ==== ", e11);
                }
            }
        }
    }

    /* renamed from: f */
    public static C32589a m132490f() {
        return f125943a;
    }

    /* renamed from: a */
    public LiveData<C32518b<TData<String>>> m132495a(String puid, String idCode, int type) {
        return ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133476p(puid, idCode, type);
    }

    /* renamed from: b */
    public LiveData<C32518b<TData<String>>> m132496b(String puid, String url) {
        return ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133466f(puid, url);
    }

    /* renamed from: c */
    public LiveData<C32518b<TData<MeetRecordData>>> m132497c(int viewMaxUid, String meetUuid, String recodingId, String openVideoPeople, String openAudioPeople, int tag) {
        return ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133453F(viewMaxUid, meetUuid, recodingId, openVideoPeople, openAudioPeople, tag);
    }

    /* renamed from: d */
    public LiveData<C32518b<TData<String>>> m132498d(String puid, String url) {
        return ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133482v(puid, url);
    }

    /* renamed from: e */
    public LiveData<C32518b<TData<String>>> m132499e(String puid, String uuid, String recoding_id, String resourceId, String sid) {
        return ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133465e(puid, uuid, recoding_id, resourceId, sid);
    }

    /* renamed from: j */
    public LiveData<C32518b<TData<MeetRoomBgData>>> m132500j(String puid, String uuid) {
        return ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133456I(puid, uuid);
    }

    /* renamed from: k */
    public LiveData<C32518b<TData<MeetExtend>>> m132501k(String puid, String meetUUid, long activityId) {
        return ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133477q(puid, meetUUid, activityId);
    }

    /* renamed from: l */
    public LiveData<ContactPersonInfo> m132502l(Context context, String puid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new b(context, puid)).mo31205b(new a(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: m */
    public LiveData<C32518b<TDataListNew<VirtureBgBean>>> m132503m(String puid) {
        return ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133459L(puid);
    }

    /* renamed from: n */
    public LiveData<C32518b<TData<String>>> m132504n(String meetUuid, String recodingId, String resourceId, String sId) {
        return ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133452E(meetUuid, recodingId, resourceId, sId);
    }

    /* renamed from: o */
    public LiveData<C32518b<TData<String>>> m132505o(String puid, String uuid, String recoding_id, String resourceId, String sid, String shareUid, String openVideoPeople, String openAudioPeople, int tag) {
        return ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133473m(puid, uuid, recoding_id, resourceId, sid, shareUid, openVideoPeople, openAudioPeople, tag);
    }

    /* renamed from: p */
    public LiveData<C32518b<TData<String>>> m132506p(String puid, String violationIdStr) {
        return ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133485y(puid, violationIdStr);
    }

    /* renamed from: r */
    public LiveData<C32518b<TData<MeetRecordData>>> m132507r(String puid, String uuid, String shareUid, String openVideoPeople, String openAudioPeople, int tag, int autoRecord) {
        return ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133481u(puid, uuid, shareUid, openVideoPeople, openAudioPeople, tag, autoRecord);
    }

    /* renamed from: s */
    public LiveData<C32518b<TData<String>>> m132508s(String imgUrl, String checkConUuid, String meetUuid, String puid, int checkType) {
        return ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133458K(imgUrl, checkConUuid, meetUuid, puid, checkType);
    }

    /* renamed from: t */
    public LiveData<C32518b<TData<String>>> m132509t(String puid, String uuid, String recoding_id, String resourceId, String sid, String viewMaxUid, String viewMaxState, String openVideoPeople, String openAudioPeople, int tag) {
        return ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133471k(puid, uuid, recoding_id, resourceId, sid, viewMaxUid, viewMaxState, openVideoPeople, openAudioPeople, tag);
    }

    /* renamed from: g */
    public static LiveData<C32518b<TData<Boolean>>> m132491g(String puid, String fid) {
        C6335d.m22919d().mo22935D("getMeetOpenStatus..." + puid + " " + fid);
        return ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133472l(puid, fid);
    }

    /* renamed from: h */
    public static void m132492h() {
        if (!AccountManager.m97946E().m98012c0()) {
            String fid = AccountManager.m97946E().m97969F().getFid();
            String puid = AccountManager.m97946E().m97969F().getPuid();
            f125944b = m132493i(puid, fid);
            C6335d.m22919d().m23008u().mo22909i("getMeetOpenStatus", "sp ==== " + f125944b);
            m132491g(puid, fid).observeForever(new c(puid, fid));
        }
    }

    /* renamed from: i */
    public static boolean m132493i(String puid, String fid) {
        if (!TextUtils.isEmpty(puid) && !TextUtils.isEmpty(fid)) {
            return ((Boolean) C22775j0.m91366e(C6759c.m24570a(), f125945c + puid + "_" + fid, Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    /* renamed from: q */
    public static void m132494q(String puid, String fid, boolean state) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!TextUtils.isEmpty(puid) && !TextUtils.isEmpty(fid)) {
            C22775j0.m91370i(C6759c.m24570a(), f125945c + puid + "_" + fid, Boolean.valueOf(state));
            f125944b = state;
        }
    }
}
