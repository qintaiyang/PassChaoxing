package p812of;

import ae.C0133a;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10362m;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.clouddisk.persistence.p218db.CloudDownDatabase;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.liulishuo.okdownload.C28854g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.open.apireq.BaseResp;
import ie.C33960f;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import o40.C38092b;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: of.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38142b {

    /* renamed from: b */
    public static volatile C38142b f140858b;

    /* renamed from: a */
    public CloudDownDatabase f140859a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.b$a */
    public class a implements InterfaceC34336c0<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ String f140860a;

        /* renamed from: b */
        public final /* synthetic */ String f140861b;

        /* renamed from: c */
        public final /* synthetic */ Context f140862c;

        /* renamed from: d */
        public final /* synthetic */ CloudBaseResponse f140863d;

        public a(final String val$uid, final String val$objectId, final Context val$context, final CloudBaseResponse val$result) {
            this.f140860a = val$uid;
            this.f140861b = val$objectId;
            this.f140862c = val$context;
            this.f140863d = val$result;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<CloudBaseResponse> emitter) throws Exception {
            if (C38142b.this.f140859a.mo39548h().mo39563b(this.f140860a, this.f140861b) > 0) {
                C38142b.this.m157030i(new File(C10362m.m39538a(this.f140862c).getDirectory(), this.f140861b));
                this.f140863d.setResult(true);
                this.f140863d.setMsg("删除成功");
            }
            emitter.onNext(this.f140863d);
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.b$b */
    public class b implements InterfaceC39432g<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f140865a;

        public b(final MediatorLiveData val$liveData) {
            this.f140865a = val$liveData;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CloudBaseResponse baseResponseResult) throws Exception {
            if (baseResponseResult != null) {
                this.f140865a.postValue(baseResponseResult);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.b$c */
    public class c implements InterfaceC34336c0<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ String f140867a;

        /* renamed from: b */
        public final /* synthetic */ Context f140868b;

        /* renamed from: c */
        public final /* synthetic */ CloudBaseResponse f140869c;

        public c(final String val$puid, final Context val$context, final CloudBaseResponse val$result) {
            this.f140867a = val$puid;
            this.f140868b = val$context;
            this.f140869c = val$result;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<CloudBaseResponse> emitter) throws Exception {
            int iMo39565d = C38142b.this.f140859a.mo39548h().mo39565d(this.f140867a, DownCloudData.DownState.STATE_COMPLETE.ordinal());
            C38142b.this.m157030i(C10362m.m39538a(this.f140868b).getDirectory());
            if (iMo39565d > 0) {
                this.f140869c.setResult(true);
                this.f140869c.setMsg("删除成功");
            }
            emitter.onNext(this.f140869c);
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.b$d */
    public class d implements InterfaceC39432g<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f140871a;

        public d(final MediatorLiveData val$liveData) {
            this.f140871a = val$liveData;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CloudBaseResponse baseResponseResult) throws Exception {
            if (baseResponseResult != null) {
                MediatorLiveData mediatorLiveData = this.f140871a;
                mediatorLiveData.removeSource(mediatorLiveData);
                this.f140871a.postValue(baseResponseResult);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.b$e */
    public class e implements InterfaceC34336c0<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ List f140873a;

        /* renamed from: b */
        public final /* synthetic */ CloudBaseResponse f140874b;

        public e(final List val$list, final CloudBaseResponse val$result) {
            this.f140873a = val$list;
            this.f140874b = val$result;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<CloudBaseResponse> emitter) throws Exception {
            boolean z11;
            for (DownCloudData downCloudData : this.f140873a) {
                Integer num = -1000;
                if (num.equals(downCloudData.getResId()) || Integer.valueOf(BaseResp.CODE_ERROR_PARAMS).equals(downCloudData.getResId())) {
                    break;
                }
                if (downCloudData.getDownState() == DownCloudData.DownState.STATE_PREPARE.ordinal() || downCloudData.getDownState() == DownCloudData.DownState.STATE_DOWNLOADING.ordinal() || downCloudData.getDownState() == DownCloudData.DownState.STATE_PAUSE.ordinal() || downCloudData.getDownState() == DownCloudData.DownState.STATE_ERROR.ordinal()) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
            this.f140874b.setResult(z11);
            emitter.onNext(this.f140874b);
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.b$f */
    public class f implements InterfaceC39432g<Result<List<DownCloudData>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f140876a;

        public f(final MediatorLiveData val$liveData) {
            this.f140876a = val$liveData;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Result<List<DownCloudData>> listResult) throws Exception {
            if (listResult != null) {
                MediatorLiveData mediatorLiveData = this.f140876a;
                mediatorLiveData.removeSource(mediatorLiveData);
                this.f140876a.postValue(listResult);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.b$g */
    public class g implements InterfaceC34336c0<Result<List<DownCloudData>>> {

        /* renamed from: a */
        public final /* synthetic */ List f140878a;

        /* renamed from: b */
        public final /* synthetic */ List f140879b;

        /* renamed from: c */
        public final /* synthetic */ Result f140880c;

        public g(final List val$tasks, final List val$value, final Result val$result) {
            this.f140878a = val$tasks;
            this.f140879b = val$value;
            this.f140880c = val$result;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<Result<List<DownCloudData>>> emitter) throws Exception {
            if (C33960f.m137141q(this.f140878a)) {
                int i11 = 0;
                for (DownCloudData downCloudData : this.f140879b) {
                    if (downCloudData.getDownState() == DownCloudData.DownState.STATE_DOWNLOADING.ordinal() && C33960f.m137141q(this.f140878a)) {
                        Iterator it = this.f140878a.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (Objects.equals(((C28854g) it.next()).m115274M(), downCloudData.getObjectId())) {
                                    i11 = 1;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                }
                this.f140880c.setStatus(i11);
                this.f140880c.setResult(1);
                this.f140880c.setData(this.f140879b);
            } else {
                this.f140880c.setResult(0);
                this.f140880c.setData(this.f140879b);
            }
            emitter.onNext(this.f140880c);
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.b$h */
    public class h implements Observer<List<DownCloudData>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f140882a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f140883b;

        public h(final MediatorLiveData val$allList, final LiveData val$liveData) {
            this.f140882a = val$allList;
            this.f140883b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<DownCloudData> list) {
            if (list != null) {
                this.f140882a.removeSource(this.f140883b);
                this.f140882a.postValue(C38142b.this.m157039s(list));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.b$i */
    public class i implements Observer<List<DownCloudData>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f140885a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f140886b;

        public i(final MediatorLiveData val$allList, final LiveData val$liveData) {
            this.f140885a = val$allList;
            this.f140886b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<DownCloudData> list) {
            if (list != null) {
                this.f140885a.removeSource(this.f140886b);
                this.f140885a.postValue(C38142b.this.m157039s(list));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: of.b$j */
    public class j implements InterfaceC40731c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Context f140888a;

        public j(final Context val$context) {
            this.f140888a = val$context;
        }

        /* renamed from: a */
        public Boolean m157051a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            File directory = C10362m.m39538a(this.f140888a).getDirectory();
            ArrayList arrayList = new ArrayList();
            if (directory != null && directory.exists()) {
                ArrayList<File> arrayList2 = new ArrayList();
                C38142b.this.m157036o(directory, arrayList2);
                for (File file : arrayList2) {
                    DownCloudData downCloudData = new DownCloudData();
                    if (file.getName().endsWith(".temp")) {
                        downCloudData.setName(file.getName().substring(0, file.getName().indexOf(".temp")));
                        downCloudData.setDownState(DownCloudData.DownState.STATE_PAUSE.ordinal());
                        downCloudData.setDownSize(file.length());
                    } else {
                        downCloudData.setName(file.getName());
                        downCloudData.setTotalSize(file.length());
                        downCloudData.setDownState(DownCloudData.DownState.STATE_COMPLETE.ordinal());
                    }
                    downCloudData.setLocalPath(file.getAbsolutePath());
                    downCloudData.setObjectId(file.getParentFile().getName());
                    downCloudData.setId(file.getParentFile().getName());
                    downCloudData.setPuid(AccountManager.m97946E().m97969F().getPuid());
                    downCloudData.setLastInsertTime(file.lastModified());
                    DownCloudData downCloudDataMo39568g = C38142b.this.f140859a.mo39548h().mo39568g(AccountManager.m97946E().m97969F().getPuid(), downCloudData.getObjectId());
                    if (downCloudDataMo39568g == null) {
                        try {
                            downCloudData.setContent(C0133a.m642g(C10355f0.m39474d(downCloudDataMo39568g)));
                            C38142b.this.m157040t(downCloudData);
                            arrayList.add(downCloudData);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            C6335d.m22919d().m23008u().mo22952m("getlocalError_" + C0133a.m642g(downCloudDataMo39568g) + "_" + e11.getMessage());
                        }
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ Boolean doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM157051a = m157051a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM157051a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.b$k */
    public class k implements Comparator<DownCloudData> {
        public k() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(DownCloudData o12, DownCloudData o22) {
            return o12.compareTo(o22);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.b$l */
    public class l implements InterfaceC39432g<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f140891a;

        public l(final MediatorLiveData val$liveData) {
            this.f140891a = val$liveData;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CloudBaseResponse baseResponseResult) throws Exception {
            if (baseResponseResult != null) {
                this.f140891a.postValue(baseResponseResult);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.b$m */
    public class m implements InterfaceC34336c0<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ DownCloudData f140893a;

        /* renamed from: b */
        public final /* synthetic */ CloudBaseResponse f140894b;

        public m(final DownCloudData val$data, final CloudBaseResponse val$result) {
            this.f140893a = val$data;
            this.f140894b = val$result;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<CloudBaseResponse> emitter) throws Exception {
            DownCloudData downCloudDataMo39568g = C38142b.this.f140859a.mo39548h().mo39568g(AccountManager.m97946E().m97969F().getPuid(), this.f140893a.getObjectId());
            if (downCloudDataMo39568g != null) {
                downCloudDataMo39568g.setDownState(this.f140893a.getDownState());
                downCloudDataMo39568g.setLocalPath(this.f140893a.getLocalPath());
                downCloudDataMo39568g.setLastInsertTime(this.f140893a.getLastInsertTime());
                downCloudDataMo39568g.setSpeed(this.f140893a.getSpeed());
                if (this.f140893a.getDownSize() > 0) {
                    downCloudDataMo39568g.setDownSize(this.f140893a.getDownSize());
                }
                if (this.f140893a.getTotalSize() > 0) {
                    downCloudDataMo39568g.setTotalSize(this.f140893a.getTotalSize());
                }
                C38142b.this.f140859a.mo39548h().mo39562a(downCloudDataMo39568g);
            } else {
                C38142b.this.f140859a.mo39548h().mo39574m(this.f140893a);
            }
            this.f140894b.setResult(true);
            this.f140894b.setMsg("插入成功");
            emitter.onNext(this.f140894b);
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.b$n */
    public class n implements InterfaceC39432g<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f140896a;

        public n(final MediatorLiveData val$liveData) {
            this.f140896a = val$liveData;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CloudBaseResponse baseResponseResult) throws Exception {
            if (baseResponseResult != null) {
                this.f140896a.postValue(baseResponseResult);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.b$o */
    public class o implements InterfaceC34336c0<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ List f140898a;

        /* renamed from: b */
        public final /* synthetic */ CloudBaseResponse f140899b;

        public o(final List val$list, final CloudBaseResponse val$result) {
            this.f140898a = val$list;
            this.f140899b = val$result;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<CloudBaseResponse> emitter) throws Exception {
            List<DownCloudData> listMo39569h = C38142b.this.f140859a.mo39548h().mo39569h(AccountManager.m97946E().m97969F().getPuid());
            if (listMo39569h != null && !listMo39569h.isEmpty()) {
                for (DownCloudData downCloudData : this.f140898a) {
                    Iterator<DownCloudData> it = listMo39569h.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            DownCloudData next = it.next();
                            if (Objects.equals(downCloudData.getObjectId(), next.getObjectId())) {
                                next.setLastInsertTime(downCloudData.getLastInsertTime());
                                next.setDownState(downCloudData.getDownState());
                                break;
                            }
                        }
                    }
                }
            }
            C38142b.this.f140859a.mo39548h().mo39564c(listMo39569h);
            this.f140899b.setResult(true);
            this.f140899b.setMsg("插入成功");
            emitter.onNext(this.f140899b);
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.b$p */
    public class p implements InterfaceC39432g<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f140901a;

        public p(final MediatorLiveData val$liveData) {
            this.f140901a = val$liveData;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CloudBaseResponse baseResponseResult) throws Exception {
            if (baseResponseResult != null) {
                this.f140901a.postValue(baseResponseResult);
            }
        }
    }

    /* renamed from: p */
    public static C38142b m157025p(Context context) {
        if (f140858b == null) {
            synchronized (C38142b.class) {
                try {
                    if (f140858b == null) {
                        f140858b = new C38142b(context);
                    }
                } finally {
                }
            }
        }
        return f140858b;
    }

    /* renamed from: e */
    public LiveData<List<DownCloudData>> m157026e(List<String> objectIds) {
        return this.f140859a.mo39548h().mo39573l(AccountManager.m97946E().m97969F().getPuid(), objectIds);
    }

    /* renamed from: f */
    public LiveData<CloudBaseResponse> m157027f(List<DownCloudData> list) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        CloudBaseResponse cloudBaseResponse = new CloudBaseResponse();
        cloudBaseResponse.setResult(false);
        AbstractC34882z.create(new e(list, cloudBaseResponse)).subscribeOn(C34864b.m138670e()).observeOn(C38092b.m156823c()).subscribe(new d(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: g */
    public LiveData<DownCloudData> m157028g(String objectId) {
        return this.f140859a.mo39548h().mo39572k(AccountManager.m97946E().m97969F().getPuid(), objectId);
    }

    /* renamed from: h */
    public LiveData<CloudBaseResponse> m157029h(Context context, String puid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        CloudBaseResponse cloudBaseResponse = new CloudBaseResponse();
        cloudBaseResponse.setResult(false);
        AbstractC34882z.create(new c(puid, context, cloudBaseResponse)).subscribeOn(C34864b.m138670e()).observeOn(C38092b.m156823c()).subscribe(new b(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: j */
    public LiveData<CloudBaseResponse> m157031j(Context context, String uid, String objectId) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        CloudBaseResponse cloudBaseResponse = new CloudBaseResponse();
        cloudBaseResponse.setResult(false);
        AbstractC34882z.create(new a(uid, objectId, context, cloudBaseResponse)).subscribeOn(C34864b.m138670e()).observeOn(C38092b.m156823c()).subscribe(new p(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: k */
    public LiveData<List<DownCloudData>> m157032k() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<List<DownCloudData>> liveDataMo39566e = this.f140859a.mo39548h().mo39566e(AccountManager.m97946E().m97969F().getPuid());
        mediatorLiveData.addSource(liveDataMo39566e, new h(mediatorLiveData, liveDataMo39566e));
        return mediatorLiveData;
    }

    /* renamed from: l */
    public LiveData<List<DownCloudData>> m157033l() {
        return this.f140859a.mo39548h().mo39566e(AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: m */
    public LiveData<DownCloudData> m157034m(String objectId) {
        return this.f140859a.mo39548h().mo39572k(AccountManager.m97946E().m97969F().getPuid(), objectId);
    }

    /* renamed from: n */
    public LiveData<List<DownCloudData>> m157035n() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<List<DownCloudData>> liveDataMo39570i = this.f140859a.mo39548h().mo39570i(AccountManager.m97946E().m97969F().getPuid(), DownCloudData.DownState.STATE_DOWNLOADING.ordinal());
        mediatorLiveData.addSource(liveDataMo39570i, new i(mediatorLiveData, liveDataMo39570i));
        return mediatorLiveData;
    }

    /* renamed from: q */
    public LiveData<CallData<Boolean>> m157037q(Context context, int type) {
        return C40729a.m165577c(new j(context)).execute();
    }

    /* renamed from: r */
    public LiveData<Result<List<DownCloudData>>> m157038r(List<C28854g> tasks, List<DownCloudData> value) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        AbstractC34882z.create(new g(tasks, value, new Result())).subscribeOn(C34864b.m138670e()).observeOn(C38092b.m156823c()).subscribe(new f(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: s */
    public final List<DownCloudData> m157039s(List<DownCloudData> downList) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Collections.sort(downList, new k());
        if (downList.size() > 0) {
            for (DownCloudData downCloudData : downList) {
                if (downCloudData.getDownState() == DownCloudData.DownState.STATE_PREPARE.ordinal() || downCloudData.getDownState() == DownCloudData.DownState.STATE_DOWNLOADING.ordinal() || downCloudData.getDownState() == DownCloudData.DownState.STATE_ERROR.ordinal() || downCloudData.getDownState() == DownCloudData.DownState.STATE_PAUSE.ordinal()) {
                    arrayList2.add(downCloudData);
                } else if (downCloudData.getDownState() == DownCloudData.DownState.STATE_COMPLETE.ordinal()) {
                    arrayList3.add(downCloudData);
                }
            }
        }
        if (arrayList2.size() > 0) {
            DownCloudData downCloudData2 = new DownCloudData();
            downCloudData2.setResId("-1000");
            arrayList.add(downCloudData2);
            arrayList.addAll(arrayList2);
        }
        if (arrayList3.size() > 0) {
            DownCloudData downCloudData3 = new DownCloudData();
            downCloudData3.setResId(CloudFragment.f35803o1);
            arrayList.add(downCloudData3);
            arrayList.addAll(arrayList3);
        }
        return arrayList;
    }

    /* renamed from: t */
    public void m157040t(DownCloudData data) {
        DownCloudData downCloudDataMo39568g = this.f140859a.mo39548h().mo39568g(AccountManager.m97946E().m97969F().getPuid(), data.getObjectId());
        if (downCloudDataMo39568g == null) {
            this.f140859a.mo39548h().mo39574m(data);
            return;
        }
        downCloudDataMo39568g.setDownState(data.getDownState());
        downCloudDataMo39568g.setLocalPath(data.getLocalPath());
        downCloudDataMo39568g.setLastInsertTime(data.getLastInsertTime());
        if (C33960f.m137137m(data.getSpeed())) {
            downCloudDataMo39568g.setSpeed(data.getSpeed());
        }
        if (data.getDownSize() > 0) {
            downCloudDataMo39568g.setDownSize(data.getDownSize());
        }
        if (data.getTotalSize() > 0) {
            downCloudDataMo39568g.setTotalSize(data.getTotalSize());
        }
        this.f140859a.mo39548h().mo39562a(downCloudDataMo39568g);
    }

    /* renamed from: u */
    public void m157041u(List<DownCloudData> list) {
        this.f140859a.mo39548h().mo39564c(list);
    }

    /* renamed from: v */
    public DownCloudData m157042v(String objectId, String downUrl, int isMirror) {
        DownCloudData downCloudDataMo39568g = this.f140859a.mo39548h().mo39568g(AccountManager.m97946E().m97969F().getPuid(), objectId);
        if (downCloudDataMo39568g != null) {
            downCloudDataMo39568g.setRemoteUrl(downUrl);
            this.f140859a.mo39548h().mo39562a(downCloudDataMo39568g);
        }
        return downCloudDataMo39568g;
    }

    /* renamed from: w */
    public List<DownCloudData> m157043w(List<String> objectIds, List<DownCloudData> list) {
        List<DownCloudData> listMo39567f = this.f140859a.mo39548h().mo39567f(AccountManager.m97946E().m97969F().getPuid(), objectIds);
        if (C33960f.m137141q(listMo39567f)) {
            for (DownCloudData downCloudData : listMo39567f) {
                for (DownCloudData downCloudData2 : list) {
                    if (Objects.equals(downCloudData2.getObjectId(), downCloudData.getObjectId())) {
                        downCloudData.setRemoteUrl(downCloudData2.getRemoteUrl());
                    }
                }
            }
            this.f140859a.mo39548h().mo39564c(listMo39567f);
        }
        return listMo39567f;
    }

    /* renamed from: x */
    public LiveData<CloudBaseResponse> m157044x(DownCloudData data) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        CloudBaseResponse cloudBaseResponse = new CloudBaseResponse();
        cloudBaseResponse.setResult(false);
        AbstractC34882z.create(new m(data, cloudBaseResponse)).subscribeOn(C34864b.m138670e()).observeOn(C38092b.m156823c()).subscribe(new l(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: y */
    public LiveData<CloudBaseResponse> m157045y(List<DownCloudData> list) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        CloudBaseResponse cloudBaseResponse = new CloudBaseResponse();
        cloudBaseResponse.setResult(false);
        AbstractC34882z.create(new o(list, cloudBaseResponse)).subscribeOn(C34864b.m138670e()).observeOn(C38092b.m156823c()).subscribe(new n(mediatorLiveData));
        return mediatorLiveData;
    }

    public C38142b(Context context) {
        this.f140859a = CloudDownDatabase.m39547i(context);
    }

    /* renamed from: i */
    public final void m157030i(File dir) {
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    file.delete();
                } else {
                    m157030i(file);
                }
            }
        }
        dir.delete();
    }

    /* renamed from: o */
    public final void m157036o(File fileDir, List<File> downFileList) {
        File[] fileArrListFiles = fileDir.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    m157036o(file, downFileList);
                } else {
                    downFileList.add(file);
                }
            }
        }
    }
}
