package p544ef;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.bean.ChatAppBean;
import com.chaoxing.mobile.chat.bean.CodeData;
import com.chaoxing.mobile.chat.bean.SendMessageToSelfResponse;
import com.chaoxing.mobile.chat.bean.SettingPermissionSuBean;
import com.chaoxing.mobile.chat.bean.TopBean;
import com.chaoxing.mobile.group.dao.C14141d;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.chaoxing.study.common.httpclient.ResponseMsg;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import de.C32518b;
import de.C32535s;
import es.C32890h;
import es.C32898p;
import ge.C33346i;
import java.io.File;
import java.util.List;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import p678j9.C35095f;
import p678j9.C35109t;
import p693js.C35189c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.InterfaceC39530d;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ef.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32810a {

    /* renamed from: a */
    public static final String f126458a = "ChattingRepository";

    /* renamed from: b */
    public static C32810a f126459b = new C32810a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ef.a$a */
    public class a implements InterfaceC40499d<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f126460a;

        public a(final MediatorLiveData val$liveData) {
            this.f126460a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ContactPersonInfo contactPersonInfo) {
            MediatorLiveData mediatorLiveData = this.f126460a;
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
    /* renamed from: ef.a$b */
    public class b implements InterfaceC40498c<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ String f126462a;

        /* renamed from: b */
        public final /* synthetic */ Context f126463b;

        public b(final String val$uid, final Context val$context) {
            this.f126462a = val$uid;
            this.f126463b = val$context;
        }

        /* renamed from: a */
        public ContactPersonInfo m133410a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TextUtils.isEmpty(this.f126462a)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(this.f126463b).m139874Q(this.f126462a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return contactPersonInfoM139874Q;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ContactPersonInfo doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ContactPersonInfo contactPersonInfoM133410a = m133410a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return contactPersonInfoM133410a;
        }
    }

    /* renamed from: e */
    public static C32810a m133397e() {
        return f126459b;
    }

    /* renamed from: d */
    public LiveData<ContactPersonInfo> m133401d(Context context, String uid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new b(uid, context)).mo31205b(new a(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: f */
    public InterfaceC39530d<ResponseData2<List<TopBean>>> m133402f(String puid) {
        return ((InterfaceC41629a) C35095f.m139223e("https://im.chaoxing.com/").m140461n(C32535s.a.f125887b).m140462o(InterfaceC41629a.class)).m168572e(puid);
    }

    /* renamed from: g */
    public LiveData<C35109t<ResponseMsg<String>>> m133403g(String versionAUa, String versionBUa) {
        return ((InterfaceC41629a) C35095f.m139223e("https://appswh.chaoxing.com/").m140461n(C32898p.m133723e(C32898p.f126771b)).m140462o(InterfaceC41629a.class)).m168542E(versionAUa, versionBUa);
    }

    /* renamed from: h */
    public void m133404h(File file, String myPuid, String msgType, String audioLength, String ext, Observer<C35109t<ResponseData2<SendMessageToSelfResponse>>> observer) {
        if (file == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f126458a, " = sendMsgToSelfImageVoice = ");
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("multipart/form-data"), file);
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        type.addFormDataPart("file", file.getName(), requestBodyCreate).addFormDataPart("users", myPuid).addFormDataPart("fromuid", myPuid).addFormDataPart("msgType", msgType).addFormDataPart(C14141d.a.f48555d, "users").addFormDataPart(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, ext).addFormDataPart("audioLength", audioLength);
        ((InterfaceC41629a) C35095f.m139223e("https://learn.chaoxing.com/").m140461n(C32535s.a.f125887b).m140462o(InterfaceC41629a.class)).m168570d(type.build()).observeForever(observer);
    }

    /* renamed from: l */
    public InterfaceC39530d<ResponseData2<String>> m133408l(String puid, String operateArrayStr) {
        return ((InterfaceC41629a) C35095f.m139223e("https://im.chaoxing.com/").m140461n(C32535s.a.f125887b).m140462o(InterfaceC41629a.class)).m168540C(puid, operateArrayStr);
    }

    /* renamed from: a */
    public LiveData<C32518b<String>> m133398a(String openai, String imUsername) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String fid = AccountManager.m97946E().m97969F().getFid();
        C33346i c33346iM132429a = C32535s.m132429a();
        Pair<String, String> pair = C32898p.f126770a;
        return ((InterfaceC41629a) c33346iM132429a.m135166a(new C32890h((String) pair.first, (String) pair.second)).m135168c(InterfaceC41629a.f151106c).m160426g(InterfaceC41629a.class)).m168544G(openai, imUsername, puid, fid);
    }

    /* renamed from: b */
    public LiveData<C32518b<String>> m133399b(String openai, String imUsername, String chatId, String chatType, String msgId, String msgType, String ext) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String fid = AccountManager.m97946E().m97969F().getFid();
        C33346i c33346iM132429a = C32535s.m132429a();
        Pair<String, String> pair = C32898p.f126770a;
        return ((InterfaceC41629a) c33346iM132429a.m135166a(new C32890h((String) pair.first, (String) pair.second)).m135168c(InterfaceC41629a.f151106c).m160426g(InterfaceC41629a.class)).m168590r(openai, imUsername, puid, fid, chatId, chatType, msgId, msgType, ext);
    }

    /* renamed from: c */
    public LiveData<C32518b<TDataList<ChatAppBean>>> m133400c(String groupId) {
        C6335d.m22919d().mo22935D("getChatApp");
        return ((InterfaceC41629a) C32535s.m132434f("https://im.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168538A(AccountManager.m97946E().m97969F().getPuid(), groupId);
    }

    /* renamed from: i */
    public void m133405i(String msg, String ext, Observer<C35109t<ResponseData2<SendMessageToSelfResponse>>> observer) {
        if (TextUtils.isEmpty(msg)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f126458a, " = sendMsgToSelfText = ");
        ((InterfaceC41629a) C35095f.m139223e("https://learn.chaoxing.com/").m140461n(C32535s.a.f125887b).m140462o(InterfaceC41629a.class)).m168552O(msg, ext, "txt").observeForever(observer);
    }

    /* renamed from: j */
    public LiveData<C32518b<CodeData<SettingPermissionSuBean>>> m133406j(String sid) {
        C6335d.m22919d().mo22935D("settingPermissionSu..." + sid);
        return ((InterfaceC41629a) C32535s.m132434f(InterfaceC41629a.f151105b).m160426g(InterfaceC41629a.class)).m168551N(sid, "1002", String.valueOf(System.currentTimeMillis()));
    }

    /* renamed from: k */
    public LiveData<C32518b<TData<String>>> m133407k(String groupId) {
        C6335d.m22919d().m23008u().mo22935D("syncChatGroupAdmin...");
        return ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168573e0(groupId);
    }
}
