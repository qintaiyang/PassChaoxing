package p812of;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.clouddisk.QuestionInfo;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.persistence.p218db.CloudListDatabase;
import de.C32518b;
import de.C32535s;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import java.util.List;
import o40.C38092b;
import p047bk.C2986a;
import p40.InterfaceC38910f;
import p716kf.InterfaceC35306b;
import p963tb.C40267b;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: of.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38143c {

    /* renamed from: b */
    public static volatile C38143c f140903b;

    /* renamed from: a */
    public CloudListDatabase f140904a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.c$a */
    public class a implements Observer<List<CloudDiskFile1>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f140905a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f140906b;

        public a(final MediatorLiveData val$observableCloudLocalList, final LiveData val$liveData) {
            this.f140905a = val$observableCloudLocalList;
            this.f140906b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@InterfaceC38910f List<CloudDiskFile1> entities) {
            this.f140905a.removeSource(this.f140906b);
            this.f140905a.postValue(entities);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.c$b */
    public class b implements InterfaceC39432g<Boolean> {
        public b() {
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean b11) throws Exception {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: of.c$c */
    public class c implements InterfaceC34336c0<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ List f140909a;

        /* renamed from: b */
        public final /* synthetic */ String f140910b;

        /* renamed from: c */
        public final /* synthetic */ String f140911c;

        /* renamed from: d */
        public final /* synthetic */ int f140912d;

        public c(final List val$list, final String val$cfid, final String val$userId, final int val$cloudType) {
            this.f140909a = val$list;
            this.f140910b = val$cfid;
            this.f140911c = val$userId;
            this.f140912d = val$cloudType;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<Boolean> emitter) throws Exception {
            for (CloudDiskFile1 cloudDiskFile1 : this.f140909a) {
                cloudDiskFile1.setCfid(this.f140910b);
                cloudDiskFile1.setCloudUserId(this.f140911c);
                cloudDiskFile1.setCloudType(this.f140912d);
            }
            C38143c.this.f140904a.mo39556h().mo39581c(this.f140911c, this.f140912d, this.f140910b);
            C38143c.this.f140904a.mo39556h().mo39579a(this.f140909a);
            emitter.onNext(Boolean.TRUE);
            emitter.onComplete();
        }
    }

    /* renamed from: c */
    public synchronized LiveData<List<CloudDiskFile1>> m157058c(String userId, int cloudType, String cfid) {
        MediatorLiveData mediatorLiveData;
        mediatorLiveData = new MediatorLiveData();
        LiveData<List<CloudDiskFile1>> liveDataMo39580b = this.f140904a.mo39556h().mo39580b(userId, cloudType, cfid);
        mediatorLiveData.addSource(liveDataMo39580b, new a(mediatorLiveData, liveDataMo39580b));
        return mediatorLiveData;
    }

    /* renamed from: e */
    public synchronized void m157060e(String userId, int cloudType, String cfid, List<CloudDiskFile1> list) {
        this.f140904a.mo39556h().mo39581c(userId, cloudType, cfid);
        this.f140904a.mo39556h().mo39579a(list);
    }

    /* renamed from: b */
    public static C38143c m157057b(Context context) {
        if (f140903b == null) {
            synchronized (C38143c.class) {
                try {
                    if (f140903b == null) {
                        f140903b = new C38143c(context);
                    }
                } finally {
                }
            }
        }
        return f140903b;
    }

    /* renamed from: d */
    public LiveData<C32518b<DataModel<QuestionInfo>>> m157059d(CloudDiskFile1 cloudFile) {
        return ((InterfaceC35306b) C32535s.m132429a().m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140567g1(C40267b.f146633w + "que/question-num", cloudFile.getPuid(), cloudFile.getResid(), cloudFile.getObjectId());
    }

    /* renamed from: f */
    public void m157061f(String userId, int cloudType, String cfid, List<CloudDiskFile1> list) {
        AbstractC34882z.create(new c(list, cfid, userId, cloudType)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new b());
    }

    public C38143c(Context context) {
        this.f140904a = CloudListDatabase.m39555i(context);
    }
}
