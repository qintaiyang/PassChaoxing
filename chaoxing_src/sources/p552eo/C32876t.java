package p552eo;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.FolderShare;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24197p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: eo.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32876t {

    /* renamed from: a */
    public MediatorLiveData<List<ResourceLog>> f126703a = new MediatorLiveData<>();

    /* renamed from: b */
    public Map<String, Object> f126704b = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: eo.t$a */
    public class a implements C24197p.h {

        /* renamed from: a */
        public final /* synthetic */ FolderShare f126705a;

        /* renamed from: b */
        public final /* synthetic */ ResourceLog f126706b;

        public a(final FolderShare val$shareInfo, final ResourceLog val$resourceLog) {
            this.f126705a = val$shareInfo;
            this.f126706b = val$resourceLog;
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: b */
        public void mo40634b(ContactPersonInfo personInfo) {
            C32876t.this.f126704b.put(this.f126705a.getOwner(), personInfo);
            this.f126706b.setParams(personInfo);
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(this.f126706b);
            C32876t.this.f126703a.setValue(arrayList);
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: a */
        public void mo40633a() {
        }
    }

    /* renamed from: c */
    public LiveData<List<ResourceLog>> m133673c() {
        return this.f126703a;
    }

    /* renamed from: d */
    public void m133674d(Context context, List<ResourceLog> list) {
        YunPan yunPan;
        FolderShare shareInfo;
        if (list != null) {
            boolean z11 = false;
            for (ResourceLog resourceLog : list) {
                if (resourceLog.getResource() != null && (resourceLog.getResource().getContents() instanceof YunPan) && (yunPan = (YunPan) resourceLog.getResource().getContents()) != null && !yunPan.isfile() && (shareInfo = yunPan.getShareInfo()) != null && Objects.equals(CloudDiskFile1.FOLDER_TYPE.RES_TYPE_YUNPAN_SHARED_RWFOLDER.name(), yunPan.getRestype()) && !Objects.equals(AccountManager.m97946E().m97969F().getPuid(), yunPan.getShareInfo().getOwner())) {
                    if (this.f126704b.containsKey(shareInfo.getOwner())) {
                        resourceLog.setParams((ContactPersonInfo) this.f126704b.get(shareInfo.getOwner()));
                        z11 = true;
                    } else {
                        C24197p.m98584k(context).m98590o(shareInfo.getOwner(), new a(shareInfo, resourceLog));
                    }
                }
            }
            if (z11) {
                this.f126703a.setValue(list);
            }
        }
    }
}
