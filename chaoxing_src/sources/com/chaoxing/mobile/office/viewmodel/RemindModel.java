package com.chaoxing.mobile.office.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.office.apiresponse.PunchReminderResponse;
import com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.viewmodel.RemindModel;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import de.C32535s;
import p40.InterfaceC38909e;
import p584ft.C33154n;
import p817ok.InterfaceC38155b;
import pk.C39002a2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RemindModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<C32518b<PunchReminderResponse>> f74008a;

    /* renamed from: b */
    public final MediatorLiveData<C32518b<WiFiBaseResponse>> f74009b;

    /* renamed from: c */
    public MediatorLiveData<C32518b<PunchReminderResponse>> m79607c() {
        return this.f74008a;
    }

    /* renamed from: d */
    public MediatorLiveData<C32518b<WiFiBaseResponse>> m79608d() {
        return this.f74009b;
    }

    /* renamed from: e */
    public void m79609e() {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        aSQueryParams.setDeptId(C39002a2.m159036a());
        aSQueryParams.setUid(AccountManager.m97946E().m97969F().getPuid());
        aSQueryParams.setEnc(C33154n.m134641f("[datetime=" + aSQueryParams.getDateTime() + "][fid=" + aSQueryParams.getDeptId() + "][sign=officeApp][uid=" + aSQueryParams.getUid() + "]" + C20077a2.m79228a()));
        final LiveData<C32518b<PunchReminderResponse>> liveDataM157091Q = ((InterfaceC38155b) C32535s.m132429a().m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157091Q(aSQueryParams.getDeptId(), aSQueryParams.getUid(), aSQueryParams.getDateTime(), aSQueryParams.getSign(), aSQueryParams.getEnc());
        this.f74008a.addSource(liveDataM157091Q, new Observer() { // from class: tk.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RemindModel.m79605a(this.f146899a, liveDataM157091Q, (C32518b) obj);
            }
        });
    }

    /* renamed from: f */
    public void m79610f(String noticeConfig) {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        aSQueryParams.setDeptId(C39002a2.m159036a());
        aSQueryParams.setUid(AccountManager.m97946E().m97969F().getPuid());
        aSQueryParams.setEnc(C33154n.m134641f("[datetime=" + aSQueryParams.getDateTime() + "][fid=" + aSQueryParams.getDeptId() + "][noticeConfig=" + noticeConfig + "][sign=officeApp][uid=" + aSQueryParams.getUid() + "]" + C20077a2.m79228a()));
        final LiveData<C32518b<WiFiBaseResponse>> liveDataM157110m = ((InterfaceC38155b) C32535s.m132429a().m135168c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157110m(aSQueryParams.getDeptId(), aSQueryParams.getUid(), noticeConfig, aSQueryParams.getDateTime(), aSQueryParams.getSign(), aSQueryParams.getEnc());
        this.f74009b.addSource(liveDataM157110m, new Observer() { // from class: tk.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RemindModel.m79606b(this.f146901a, liveDataM157110m, (C32518b) obj);
            }
        });
    }

    public RemindModel(@InterfaceC38909e Application application) {
        super(application);
        this.f74008a = new MediatorLiveData<>();
        this.f74009b = new MediatorLiveData<>();
    }

    /* renamed from: a */
    public static /* synthetic */ void m79605a(RemindModel remindModel, LiveData liveData, C32518b c32518b) {
        remindModel.getClass();
        if (C20086d1.m79259b(c32518b) && c32518b.m132375f()) {
            return;
        }
        remindModel.f74008a.removeSource(liveData);
        remindModel.f74008a.setValue(c32518b);
    }

    /* renamed from: b */
    public static /* synthetic */ void m79606b(RemindModel remindModel, LiveData liveData, C32518b c32518b) {
        remindModel.getClass();
        if (C20086d1.m79259b(c32518b) && c32518b.m132375f()) {
            return;
        }
        remindModel.f74009b.removeSource(liveData);
        remindModel.f74009b.setValue(c32518b);
    }
}
