package ai;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.library.network.Status;
import com.chaoxing.mobile.clouddisk.upload.C10818m;
import com.chaoxing.mobile.group.branch.TopicList;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import p047bk.C2986a;
import p047bk.C2989d;
import p1157zh.InterfaceC41941b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ai.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0154g {

    /* renamed from: a */
    public static C0154g f633a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.g$a */
    public class a implements InterfaceC39534f<TData<TopicList>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f634a;

        public a(final MediatorLiveData val$topicList) {
            this.f634a = val$topicList;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<TopicList>> call, C39533e0<TData<TopicList>> response) {
            if (response.m160417g()) {
                this.f634a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<TopicList>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.g$b */
    public class b implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f636a;

        public b(final MediatorLiveData val$deleteResponse) {
            this.f636a = val$deleteResponse;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f636a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.g$c */
    public class c implements InterfaceC39534f<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f638a;

        public c(final MediatorLiveData val$moveTopicListResponse) {
            this.f638a = val$moveTopicListResponse;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                this.f638a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.g$d */
    public class d extends AbstractC33340c<Result> {

        /* renamed from: a */
        public final /* synthetic */ Result f640a;

        /* renamed from: b */
        public final /* synthetic */ Context f641b;

        public d(final Result val$result, final Context val$context) {
            this.f640a = val$result;
            this.f641b = val$context;
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            this.f640a.setRawData(responseBody.string());
            DataParser.parseResultStatus(this.f641b, this.f640a);
            return this.f640a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.g$e */
    public class e extends AbstractC33340c<Result> {

        /* renamed from: a */
        public final /* synthetic */ Result f643a;

        /* renamed from: b */
        public final /* synthetic */ Context f644b;

        public e(final Result val$result, final Context val$context) {
            this.f643a = val$result;
            this.f644b = val$context;
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            this.f643a.setRawData(responseBody.string());
            DataParser.parseResultStatus(this.f644b, this.f643a);
            return this.f643a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.g$f */
    public class f extends AbstractC33340c<Result> {

        /* renamed from: a */
        public final /* synthetic */ Context f646a;

        public f(final Context val$context) {
            this.f646a = val$context;
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            Result result = new Result();
            result.setRawData(responseBody.string());
            DataParser.parseResultStatus(this.f646a, result);
            return result;
        }
    }

    /* renamed from: b */
    public static C0154g m872b() {
        if (f633a == null) {
            synchronized (C0154g.class) {
                try {
                    if (f633a == null) {
                        f633a = new C0154g();
                    }
                } finally {
                }
            }
        }
        return f633a;
    }

    /* renamed from: a */
    public LiveData<TData<String>> m873a(String bbsid, String uuids) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169806r0(bbsid, AccountManager.m97946E().m97969F().getPuid(), uuids).mo160392i(new b(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: c */
    public LiveData<TData<TopicList>> m874c(String bbsid, int mContentImgMaxW, Map<String, Object> paramMap) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169819y(bbsid, AccountManager.m97946E().m97969F().getPuid(), mContentImgMaxW, paramMap).mo160392i(new a(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: e */
    public LiveData<TData<String>> m876e(String bbsid, String uuids, String folder_uuid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC41941b) C32535s.m132432d(C2989d.m4505b().m4506a(bbsid), true).m160426g(InterfaceC41941b.class)).m169742D(bbsid, AccountManager.m97946E().m97969F().getPuid(), uuids, folder_uuid).mo160392i(new c(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: f */
    public LiveData<C32518b<Result>> m877f(Context context, UriFile file, String bbsid, String circleId) {
        Result result = new Result();
        C10818m c10818m = null;
        try {
            c10818m = new C10818m(file, null);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (c10818m == null) {
            MediatorLiveData mediatorLiveData = new MediatorLiveData();
            mediatorLiveData.postValue(new C32518b(Status.ERROR, 200, result, new Exception("上传失败")));
            return mediatorLiveData;
        }
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        type.addFormDataPart("file", file.getName(), c10818m);
        if (C33960f.m137137m(bbsid)) {
            type.addFormDataPart("bbsid", bbsid);
        }
        if (C33960f.m137137m(circleId)) {
            type.addFormDataPart("circleId", circleId);
        }
        type.addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid());
        return ((InterfaceC41941b) C32535s.m132430b().m135176k(new e(result, context)).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2989d.m4505b().m4506a(bbsid)).m160426g(InterfaceC41941b.class)).m169803q(type.build());
    }

    /* renamed from: g */
    public LiveData<C32518b<Result>> m878g(Context context, UriFile file, HashMap<String, String> fieldsMap) {
        Result result = new Result();
        C10818m c10818m = null;
        try {
            c10818m = new C10818m(file, null);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (c10818m == null) {
            MediatorLiveData mediatorLiveData = new MediatorLiveData();
            mediatorLiveData.postValue(new C32518b(Status.ERROR, 200, result, new Exception("上传失败")));
            return mediatorLiveData;
        }
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        if (file != null) {
            type.addFormDataPart("introduce_imgs", file.getName(), c10818m);
        }
        if (fieldsMap != null && !fieldsMap.isEmpty()) {
            for (String str : fieldsMap.keySet()) {
                type.addFormDataPart(str, fieldsMap.get(str));
            }
        }
        return ((InterfaceC41941b) C32535s.m132430b().m135176k(new d(result, context)).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2986a.f3179e).m160426g(InterfaceC41941b.class)).m169821z(type.build());
    }

    /* renamed from: d */
    public LiveData<C32518b<Result>> m875d(Context context, String uuid, int lockReply, String bbsid) {
        return ((InterfaceC41941b) C32535s.m132430b().m135176k(new f(context)).m135168c(C2989d.m4505b().m4506a(bbsid)).m160426g(InterfaceC41941b.class)).m169753I0(uuid, lockReply);
    }
}
