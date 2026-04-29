package p741lf;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
import com.chaoxing.mobile.clouddisk.service.CloudDownService;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.liulishuo.okdownload.C28854g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import nf.C37945b;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p812of.C38142b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lf.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37453b {

    /* renamed from: g */
    public static volatile C37453b f138224g;

    /* renamed from: a */
    public boolean f138225a;

    /* renamed from: b */
    public boolean f138226b;

    /* renamed from: c */
    public CloudDownService f138227c;

    /* renamed from: d */
    public c f138228d;

    /* renamed from: e */
    public InterfaceC37456e f138229e;

    /* renamed from: f */
    public MirrorConfig f138230f = new MirrorConfig("", 0, "");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lf.b$a */
    public class a implements Observer<C32518b<DataModel<List<CloudObject>>>> {

        /* renamed from: a */
        public final /* synthetic */ C28854g f138231a;

        /* renamed from: b */
        public final /* synthetic */ Context f138232b;

        /* renamed from: c */
        public final /* synthetic */ MediatorLiveData f138233c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: lf.b$a$a, reason: collision with other inner class name */
        public class C42271a implements InterfaceC40731c<DownCloudData> {

            /* renamed from: a */
            public final /* synthetic */ C32518b f138235a;

            public C42271a(final C32518b val$apiResponse) {
                this.f138235a = val$apiResponse;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: a */
            public DownCloudData m153863a() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (Objects.equals(a.this.f138231a.m115274M(), ((CloudObject) ((List) ((DataModel) this.f138235a.f125855c).getData()).get(0)).getObjectid())) {
                    DownCloudData downCloudDataM157042v = C38142b.m157025p(a.this.f138232b).m157042v((String) a.this.f138231a.m115274M(), ((CloudObject) ((List) ((DataModel) this.f138235a.f125855c).getData()).get(0)).getDownload(), C37453b.this.f138230f.getIsMirror());
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return downCloudDataM157042v;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }

            @Override // p1015vd.InterfaceC40731c
            public /* bridge */ /* synthetic */ DownCloudData doInBackground() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                DownCloudData downCloudDataM153863a = m153863a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return downCloudDataM153863a;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: lf.b$a$b */
        public class b implements Observer<CallData<DownCloudData>> {

            /* renamed from: a */
            public final /* synthetic */ LiveData f138237a;

            public b(final LiveData val$liveData) {
                this.f138237a = val$liveData;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable CallData<DownCloudData> callData) {
                if (callData == null || callData.getData() == null) {
                    return;
                }
                a.this.f138233c.removeSource(this.f138237a);
                a.this.f138233c.postValue(callData.getData());
            }
        }

        public a(final C28854g val$task, final Context val$context, final MediatorLiveData val$updateDownLiveData) {
            this.f138231a = val$task;
            this.f138232b = val$context;
            this.f138233c = val$updateDownLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<List<CloudObject>>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel<List<CloudObject>> dataModel = apiResponse.f125855c;
                    if (dataModel != null && dataModel.getData() != null) {
                        LiveData liveDataExecute = C40729a.m165577c(new C42271a(apiResponse)).execute();
                        this.f138233c.addSource(liveDataExecute, new b(liveDataExecute));
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lf.b$b */
    public class b implements Observer<C32518b<DataModel<List<CloudObject>>>> {

        /* renamed from: a */
        public final /* synthetic */ List f138239a;

        /* renamed from: b */
        public final /* synthetic */ Context f138240b;

        /* renamed from: c */
        public final /* synthetic */ List f138241c;

        /* renamed from: d */
        public final /* synthetic */ MediatorLiveData f138242d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: lf.b$b$a */
        public class a implements InterfaceC40731c<List<DownCloudData>> {

            /* renamed from: a */
            public final /* synthetic */ C32518b f138244a;

            public a(final C32518b val$apiResponse) {
                this.f138244a = val$apiResponse;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: a */
            public List<DownCloudData> m153866a() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                List<CloudObject> list = (List) ((DataModel) this.f138244a.f125855c).getData();
                for (DownCloudData downCloudData : b.this.f138239a) {
                    for (CloudObject cloudObject : list) {
                        if (Objects.equals(downCloudData.getObjectId(), cloudObject.getObjectid())) {
                            downCloudData.setRemoteUrl(cloudObject.getDownload());
                        }
                    }
                }
                C38142b c38142bM157025p = C38142b.m157025p(b.this.f138240b);
                b bVar = b.this;
                List<DownCloudData> listM157043w = c38142bM157025p.m157043w(bVar.f138241c, bVar.f138239a);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return listM157043w;
            }

            @Override // p1015vd.InterfaceC40731c
            public /* bridge */ /* synthetic */ List<DownCloudData> doInBackground() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                List<DownCloudData> listM153866a = m153866a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return listM153866a;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: lf.b$b$b, reason: collision with other inner class name */
        public class C42272b implements Observer<CallData<List<DownCloudData>>> {

            /* renamed from: a */
            public final /* synthetic */ LiveData f138246a;

            public C42272b(final LiveData val$liveData) {
                this.f138246a = val$liveData;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable CallData<List<DownCloudData>> callData) {
                if (callData == null || callData.getData() == null) {
                    return;
                }
                b.this.f138242d.removeSource(this.f138246a);
                b.this.f138242d.postValue(callData.getData());
            }
        }

        public b(final List val$list, final Context val$context, final List val$objectIdList, final MediatorLiveData val$updateDownLiveData) {
            this.f138239a = val$list;
            this.f138240b = val$context;
            this.f138241c = val$objectIdList;
            this.f138242d = val$updateDownLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<List<CloudObject>>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel<List<CloudObject>> dataModel = apiResponse.f125855c;
                    if (dataModel != null && dataModel.getData() != null) {
                        LiveData liveDataExecute = C40729a.m165577c(new a(apiResponse)).execute();
                        this.f138242d.addSource(liveDataExecute, new C42272b(liveDataExecute));
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lf.b$c */
    public class c implements ServiceConnection {
        public c() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            C37453b.this.f138227c = ((CloudDownService.BinderC10404d) service).m39747a();
            C37453b.this.f138225a = true;
            C37453b.this.f138226b = false;
            if (C37453b.this.f138229e != null) {
                C37453b.this.f138229e.mo39860a();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            C37453b.this.f138225a = false;
            if (C37453b.this.f138229e != null) {
                C37453b.this.f138229e.mo39861b();
            }
            C37453b.this.f138230f = new MirrorConfig("", 0, "");
        }
    }

    /* renamed from: g */
    public synchronized void m153854g(Context context, InterfaceC37456e callbacks) {
        try {
            this.f138229e = callbacks;
            if (this.f138226b) {
                return;
            }
            if (!this.f138225a) {
                this.f138226b = true;
                Intent intent = new Intent(context.getApplicationContext(), (Class<?>) CloudDownService.class);
                if (Build.VERSION.SDK_INT >= 26) {
                    context.startForegroundService(intent);
                }
                this.f138228d = new c();
                context.getApplicationContext().bindService(intent, this.f138228d, 1);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: k */
    public static C37453b m153853k() {
        if (f138224g == null) {
            synchronized (C37453b.class) {
                try {
                    if (f138224g == null) {
                        f138224g = new C37453b();
                    }
                } finally {
                }
            }
        }
        return f138224g;
    }

    /* renamed from: h */
    public CloudDownService m153855h() {
        CloudDownService cloudDownService;
        if (!this.f138225a || (cloudDownService = this.f138227c) == null) {
            return null;
        }
        return cloudDownService;
    }

    /* renamed from: i */
    public LiveData<DownCloudData> m153856i(Context context, C28854g task) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        new C37945b().m156281d("", (String) task.m115274M(), this.f138230f).observeForever(new a(task, context, mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: j */
    public LiveData<List<DownCloudData>> m153857j(Context context, List<DownCloudData> list) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ArrayList arrayList = new ArrayList();
        String str = "";
        for (int i11 = 0; i11 < list.size(); i11++) {
            DownCloudData downCloudData = list.get(i11);
            downCloudData.getType();
            DownCloudData.DownType.TYPE_PERSONAL_CLOUD_MIRROR.ordinal();
            arrayList.add(downCloudData.getObjectId());
            str = i11 == list.size() - 1 ? str + downCloudData.getObjectId() : str + downCloudData.getObjectId() + ",";
        }
        new C37945b().m156281d("", str, this.f138230f).observeForever(new b(list, context, arrayList, mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: l */
    public boolean m153858l() {
        return this.f138225a;
    }

    /* renamed from: m */
    public void m153859m(MirrorConfig mirrorConfig) {
        if (mirrorConfig == null) {
            mirrorConfig = new MirrorConfig("", 0, "");
        }
        this.f138230f = mirrorConfig;
    }

    /* renamed from: n */
    public void m153860n(Context context, DownCloudData data) {
        CloudDownService.m39726j(context, data);
    }

    /* renamed from: o */
    public void m153861o(Context context, ArrayList<DownCloudData> list) {
        CloudDownService.m39727k(context, list);
    }
}
