package p741lf;

import ae.C0133a;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p812of.C38142b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lf.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37452a {

    /* renamed from: a */
    public static volatile C37452a f138191a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lf.a$a */
    public class a implements Observer<CallData<Boolean>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f138192a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f138193b;

        /* renamed from: c */
        public final /* synthetic */ List f138194c;

        public a(final MediatorLiveData val$addDownListLiveData, final LiveData val$liveData, final List val$downList) {
            this.f138192a = val$addDownListLiveData;
            this.f138193b = val$liveData;
            this.f138194c = val$downList;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CallData<Boolean> success) {
            if (success == null || success.getData() == null || !success.getData().booleanValue()) {
                return;
            }
            this.f138192a.removeSource(this.f138193b);
            this.f138192a.postValue(this.f138194c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: lf.a$b */
    public class b implements InterfaceC40731c<Result<DownCloudData>> {

        /* renamed from: a */
        public final /* synthetic */ Context f138196a;

        /* renamed from: b */
        public final /* synthetic */ DownCloudData f138197b;

        public b(final Context val$context, final DownCloudData val$data) {
            this.f138196a = val$context;
            this.f138197b = val$data;
        }

        /* renamed from: a */
        public Result<DownCloudData> m153838a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result<DownCloudData> result = new Result<>();
            C38142b.m157025p(this.f138196a).m157044x(this.f138197b);
            result.setData(this.f138197b);
            result.setResult(1);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return result;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ Result<DownCloudData> doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result<DownCloudData> resultM153838a = m153838a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return resultM153838a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lf.a$c */
    public class c implements Observer<CallData<Result<DownCloudData>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f138199a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f138200b;

        public c(final MediatorLiveData val$addDownLiveData, final LiveData val$liveData) {
            this.f138199a = val$addDownLiveData;
            this.f138200b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CallData<Result<DownCloudData>> response) {
            if (response != null) {
                this.f138199a.removeSource(this.f138200b);
                this.f138199a.postValue(response.getData());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: lf.a$d */
    public class d implements InterfaceC40731c<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ Context f138202a;

        /* renamed from: b */
        public final /* synthetic */ DownCloudData f138203b;

        public d(final Context val$context, final DownCloudData val$data) {
            this.f138202a = val$context;
            this.f138203b = val$data;
        }

        /* renamed from: a */
        public CloudBaseResponse m153840a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            CloudBaseResponse cloudBaseResponse = new CloudBaseResponse();
            C38142b.m157025p(this.f138202a).m157040t(this.f138203b);
            cloudBaseResponse.setResult(true);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return cloudBaseResponse;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ CloudBaseResponse doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            CloudBaseResponse cloudBaseResponseM153840a = m153840a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return cloudBaseResponseM153840a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lf.a$e */
    public class e implements Observer<CallData<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f138205a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f138206b;

        public e(final MediatorLiveData val$updateLiveData, final LiveData val$liveData) {
            this.f138205a = val$updateLiveData;
            this.f138206b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CallData<CloudBaseResponse> response) {
            if (response != null) {
                this.f138205a.removeSource(this.f138206b);
                this.f138205a.postValue(response.getData());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: lf.a$f */
    public class f implements InterfaceC40731c<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ Context f138208a;

        /* renamed from: b */
        public final /* synthetic */ DownCloudData f138209b;

        public f(final Context val$context, final DownCloudData val$data) {
            this.f138208a = val$context;
            this.f138209b = val$data;
        }

        /* renamed from: a */
        public CloudBaseResponse m153842a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            CloudBaseResponse cloudBaseResponse = new CloudBaseResponse();
            C38142b.m157025p(this.f138208a).m157040t(this.f138209b);
            cloudBaseResponse.setResult(true);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return cloudBaseResponse;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ CloudBaseResponse doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            CloudBaseResponse cloudBaseResponseM153842a = m153842a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return cloudBaseResponseM153842a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lf.a$g */
    public class g implements Observer<CallData<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f138211a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f138212b;

        public g(final MediatorLiveData val$updateLiveData, final LiveData val$liveData) {
            this.f138211a = val$updateLiveData;
            this.f138212b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CallData<CloudBaseResponse> response) {
            if (response != null) {
                this.f138211a.removeSource(this.f138212b);
                this.f138211a.postValue(response.getData());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: lf.a$h */
    public class h implements InterfaceC40731c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Context f138214a;

        /* renamed from: b */
        public final /* synthetic */ List f138215b;

        public h(final Context val$context, final List val$downList) {
            this.f138214a = val$context;
            this.f138215b = val$downList;
        }

        /* renamed from: a */
        public Boolean m153844a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            C38142b.m157025p(this.f138214a).m157041u(this.f138215b);
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ Boolean doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM153844a = m153844a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM153844a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lf.a$i */
    public class i implements Observer<CallData<Boolean>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f138217a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f138218b;

        /* renamed from: c */
        public final /* synthetic */ List f138219c;

        public i(final MediatorLiveData val$addDownListLiveData, final LiveData val$liveData, final List val$downList) {
            this.f138217a = val$addDownListLiveData;
            this.f138218b = val$liveData;
            this.f138219c = val$downList;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CallData<Boolean> success) {
            if (success == null || success.getData() == null || !success.getData().booleanValue()) {
                return;
            }
            this.f138217a.removeSource(this.f138218b);
            this.f138217a.postValue(this.f138219c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: lf.a$j */
    public class j implements InterfaceC40731c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Context f138221a;

        /* renamed from: b */
        public final /* synthetic */ List f138222b;

        public j(final Context val$context, final List val$downList) {
            this.f138221a = val$context;
            this.f138222b = val$downList;
        }

        /* renamed from: a */
        public Boolean m153846a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            C38142b.m157025p(this.f138221a).m157041u(this.f138222b);
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ Boolean doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM153846a = m153846a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM153846a;
        }
    }

    /* renamed from: d */
    public static C37452a m153829d() {
        if (f138191a == null) {
            synchronized (C37452a.class) {
                try {
                    if (f138191a == null) {
                        f138191a = new C37452a();
                    }
                } finally {
                }
            }
        }
        return f138191a;
    }

    /* renamed from: a */
    public LiveData<List<DownCloudData>> m153830a(Context context, List<Attachment> list) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ArrayList arrayList = new ArrayList();
        for (CloudDiskFile1 cloudDiskFile1 : C10355f0.m39498p(list)) {
            DownCloudData downCloudData = new DownCloudData();
            downCloudData.setContent(C0133a.m642g(cloudDiskFile1));
            if (cloudDiskFile1.getIsMirror() == 1) {
                downCloudData.setType(DownCloudData.DownType.TYPE_PERSONAL_CLOUD_MIRROR.ordinal());
            }
            downCloudData.setDownState(DownCloudData.DownState.STATE_PREPARE.ordinal());
            downCloudData.setPuid(AccountManager.m97946E().m97969F().getPuid());
            downCloudData.setLastInsertTime(System.currentTimeMillis());
            downCloudData.setName(cloudDiskFile1.getName());
            try {
                downCloudData.setTotalSize(Long.parseLong(cloudDiskFile1.getSize()));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            downCloudData.setRemoteUrl(cloudDiskFile1.getDownUrl());
            downCloudData.setResId(cloudDiskFile1.getResid());
            downCloudData.setId(cloudDiskFile1.getObjectId());
            downCloudData.setObjectId(cloudDiskFile1.getObjectId());
            arrayList.add(downCloudData);
        }
        LiveData liveDataExecute = C40729a.m165577c(new j(context, arrayList)).execute();
        mediatorLiveData.addSource(liveDataExecute, new a(mediatorLiveData, liveDataExecute, arrayList));
        return mediatorLiveData;
    }

    /* renamed from: b */
    public LiveData<Result<DownCloudData>> m153831b(Context context, CloudDiskFile1 cloudFile) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        DownCloudData downCloudData = new DownCloudData();
        if (cloudFile.getIsMirror() == 1) {
            downCloudData.setType(DownCloudData.DownType.TYPE_PERSONAL_CLOUD_MIRROR.ordinal());
        }
        downCloudData.setDownState(DownCloudData.DownState.STATE_PREPARE.ordinal());
        downCloudData.setPuid(AccountManager.m97946E().m97969F().getPuid());
        downCloudData.setLastInsertTime(System.currentTimeMillis());
        downCloudData.setRemoteUrl(cloudFile.getDownUrl());
        downCloudData.setContent(C0133a.m642g(cloudFile));
        downCloudData.setName(cloudFile.getName());
        try {
            downCloudData.setTotalSize(Long.parseLong(cloudFile.getSize()));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        downCloudData.setResId(cloudFile.getResid());
        downCloudData.setObjectId(cloudFile.getObjectId());
        downCloudData.setId(cloudFile.getObjectId());
        LiveData liveDataExecute = C40729a.m165577c(new b(context, downCloudData)).execute();
        mediatorLiveData.addSource(liveDataExecute, new c(mediatorLiveData, liveDataExecute));
        return mediatorLiveData;
    }

    /* renamed from: c */
    public LiveData<List<DownCloudData>> m153832c(Context context, List<CloudDiskFile1> list) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ArrayList arrayList = new ArrayList();
        for (CloudDiskFile1 cloudDiskFile1 : list) {
            DownCloudData downCloudData = new DownCloudData();
            if (cloudDiskFile1.getIsMirror() == 1) {
                downCloudData.setType(DownCloudData.DownType.TYPE_PERSONAL_CLOUD_MIRROR.ordinal());
            }
            downCloudData.setContent(C0133a.m642g(cloudDiskFile1));
            downCloudData.setDownState(DownCloudData.DownState.STATE_PREPARE.ordinal());
            downCloudData.setPuid(AccountManager.m97946E().m97969F().getPuid());
            downCloudData.setLastInsertTime(System.currentTimeMillis());
            downCloudData.setName(cloudDiskFile1.getName());
            try {
                downCloudData.setTotalSize(Long.parseLong(cloudDiskFile1.getSize()));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            downCloudData.setRemoteUrl(cloudDiskFile1.getDownUrl());
            downCloudData.setResId(cloudDiskFile1.getResid());
            downCloudData.setId(cloudDiskFile1.getObjectId());
            downCloudData.setObjectId(cloudDiskFile1.getObjectId());
            arrayList.add(downCloudData);
        }
        LiveData liveDataExecute = C40729a.m165577c(new h(context, arrayList)).execute();
        mediatorLiveData.addSource(liveDataExecute, new i(mediatorLiveData, liveDataExecute, arrayList));
        return mediatorLiveData;
    }

    /* renamed from: f */
    public LiveData<CloudBaseResponse> m153834f(Context context, DownCloudData data) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData liveDataExecute = C40729a.m165577c(new f(context, data)).execute();
        mediatorLiveData.addSource(liveDataExecute, new g(mediatorLiveData, liveDataExecute));
        return mediatorLiveData;
    }

    /* renamed from: g */
    public LiveData<CloudBaseResponse> m153835g(Context context, DownCloudData data) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData liveDataExecute = C40729a.m165577c(new d(context, data)).execute();
        mediatorLiveData.addSource(liveDataExecute, new e(mediatorLiveData, liveDataExecute));
        return mediatorLiveData;
    }

    /* renamed from: e */
    public LiveData<CloudBaseResponse> m153833e(Context context, DownCloudData data) {
        return m153835g(context, data);
    }

    /* renamed from: h */
    public LiveData<CloudBaseResponse> m153836h(Context context, DownCloudData data) {
        return m153834f(context, data);
    }
}
