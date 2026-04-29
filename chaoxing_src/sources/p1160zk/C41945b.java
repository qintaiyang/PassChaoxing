package p1160zk;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.personalinfo.dynamic.TabDataCounter;
import com.chaoxing.mobile.personalinfo.dynamic.module.Subject;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoListData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ie.C33964j;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import l30.C37317b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zk.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41945b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zk.b$a */
    public class a implements InterfaceC40499d<TabDataCounter> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f152313a;

        public a(final MutableLiveData val$result) {
            this.f152313a = val$result;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TabDataCounter dataCounter) {
            this.f152313a.postValue(dataCounter);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            this.f152313a.postValue(new TabDataCounter());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: zk.b$b */
    public class b implements InterfaceC40498c<TabDataCounter> {

        /* renamed from: a */
        public final /* synthetic */ String f152315a;

        /* renamed from: b */
        public final /* synthetic */ String f152316b;

        public b(final String val$myPuid, final String val$puid) {
            this.f152315a = val$myPuid;
            this.f152316b = val$puid;
        }

        /* renamed from: a */
        public TabDataCounter m169836a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TabDataCounter tabDataCounter = new TabDataCounter();
            int iM169833e = C41945b.this.m169833e(this.f152315a, this.f152316b);
            int iM169832d = C41945b.this.m169832d(this.f152316b);
            tabDataCounter.setZhiVideoCount(iM169833e);
            tabDataCounter.setSubjectCount(iM169832d);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tabDataCounter;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TabDataCounter doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TabDataCounter tabDataCounterM169836a = m169836a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tabDataCounterM169836a;
        }
    }

    /* renamed from: d */
    public final int m169832d(String puid) {
        DataModel<List<Subject>> dataModelM160413a;
        try {
            C39533e0<DataModel<List<Subject>>> c39533e0Execute = ((InterfaceC41944a) C32535s.m132431c("https://yz4.chaoxing.com/").m160426g(InterfaceC41944a.class)).m169828c(puid, C33964j.m137169c(puid + new SimpleDateFormat(C37317b.f137893b).format(new Date()) + "<|:)&AWS"), 1).execute();
            if (!c39533e0Execute.m160417g() || (dataModelM160413a = c39533e0Execute.m160413a()) == null || dataModelM160413a.getResult() != 1) {
                return -1;
            }
            List<Subject> data = dataModelM160413a.getData();
            if (data != null) {
                return !data.isEmpty() ? 1 : 0;
            }
            return 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    /* renamed from: e */
    public final int m169833e(String myPuid, String puid) {
        DataModel<VideoListData> dataModelM160413a;
        try {
            C39533e0<DataModel<VideoListData>> c39533e0Execute = ((InterfaceC41944a) C32535s.m132431c("https://lcyd.chaoxing.com/").m160426g(InterfaceC41944a.class)).m169826a(myPuid, puid).execute();
            if (!c39533e0Execute.m160417g() || (dataModelM160413a = c39533e0Execute.m160413a()) == null || dataModelM160413a.getResult() != 1) {
                return -1;
            }
            VideoListData data = dataModelM160413a.getData();
            List<VideoItem> list = data != null ? data.getList() : null;
            if (list != null) {
                return !list.isEmpty() ? 1 : 0;
            }
            return 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    /* renamed from: c */
    public LiveData<C32518b<DataModel<List<Subject>>>> m169831c(String puid, int start, int size) throws NoSuchAlgorithmException {
        return ((InterfaceC41944a) C32535s.m132431c("https://yz4.chaoxing.com/").m160426g(InterfaceC41944a.class)).m169827b(puid, C33964j.m137169c(puid + new SimpleDateFormat(C37317b.f137893b).format(new Date()) + "<|:)&AWS"), 1, start, size);
    }

    /* renamed from: f */
    public LiveData<TabDataCounter> m169834f(final String myPuid, final String puid) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        C40496a.m164887c().mo31222a(new b(myPuid, puid)).mo31205b(new a(mutableLiveData));
        return mutableLiveData;
    }
}
