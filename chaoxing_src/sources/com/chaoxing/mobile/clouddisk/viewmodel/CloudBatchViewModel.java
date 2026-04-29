package com.chaoxing.mobile.clouddisk.viewmodel;

import ae.C0133a;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudFolderShareResponse;
import com.chaoxing.mobile.clouddisk.bean.FolderShare;
import com.chaoxing.mobile.clouddisk.bean.IllegalParams;
import com.chaoxing.mobile.clouddisk.p219ui.CloudBatchEditActivity;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import jm.C35162b;
import nf.C37945b;
import p812of.C38141a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudBatchViewModel extends AndroidViewModel {

    /* renamed from: r */
    public static final int f36520r = 10;

    /* renamed from: a */
    public CloudBatchEditActivity.Params f36521a;

    /* renamed from: b */
    public C37945b f36522b;

    /* renamed from: c */
    public List<CloudDiskFile1> f36523c;

    /* renamed from: d */
    public List<CloudDiskFile1> f36524d;

    /* renamed from: e */
    public MediatorLiveData<Boolean> f36525e;

    /* renamed from: f */
    public MediatorLiveData<List<CloudDiskFile1>> f36526f;

    /* renamed from: g */
    public MediatorLiveData<List<CloudDiskFile1>> f36527g;

    /* renamed from: h */
    public MediatorLiveData<Boolean> f36528h;

    /* renamed from: i */
    public MediatorLiveData<Boolean> f36529i;

    /* renamed from: j */
    public MediatorLiveData<Boolean> f36530j;

    /* renamed from: k */
    public MediatorLiveData<Boolean> f36531k;

    /* renamed from: l */
    public MediatorLiveData<Boolean> f36532l;

    /* renamed from: m */
    public MediatorLiveData<String> f36533m;

    /* renamed from: n */
    public MediatorLiveData<ArrayList<Attachment>> f36534n;

    /* renamed from: o */
    public int f36535o;

    /* renamed from: p */
    public int f36536p;

    /* renamed from: q */
    public boolean f36537q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudBatchViewModel$a */
    public class C10825a implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36538a;

        public C10825a(final LiveData val$liveData) {
            this.f36538a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudBatchViewModel.this.f36531k.postValue(Boolean.TRUE);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudBatchViewModel.this.f36531k.postValue(Boolean.FALSE);
                CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                if (cloudBaseResponse != null && cloudBaseResponse.getResult()) {
                    CloudBatchViewModel.this.f36529i.removeSource(this.f36538a);
                    CloudBatchViewModel.this.f36533m.postValue(apiResponse.f125855c.getMsg());
                    CloudBatchViewModel.this.f36529i.postValue(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudBatchViewModel.this.f36531k.postValue(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudBatchViewModel$b */
    public class C10826b implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ List f36540a;

        public C10826b(final List val$normalList) {
            this.f36540a = val$normalList;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudBatchViewModel.this.f36531k.postValue(Boolean.TRUE);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudBatchViewModel.this.f36531k.postValue(Boolean.FALSE);
                CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                if (cloudBaseResponse != null && cloudBaseResponse.getResult()) {
                    if (this.f36540a.size() > 1) {
                        CloudBatchViewModel.this.m41237Z(this.f36540a);
                        return;
                    } else {
                        CloudBatchViewModel.this.f36529i.postValue(Boolean.TRUE);
                        CloudBatchViewModel.this.f36533m.postValue(apiResponse.f125855c.getMsg());
                        return;
                    }
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudBatchViewModel.this.f36531k.postValue(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudBatchViewModel$c */
    public class C10827c implements Observer<C32518b<CloudBaseResponse>> {
        public C10827c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudBatchViewModel.this.f36531k.setValue(Boolean.TRUE);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudBatchViewModel.this.f36531k.setValue(Boolean.FALSE);
                CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                if (cloudBaseResponse != null && cloudBaseResponse.getResult()) {
                    CloudBatchViewModel.this.m41232U();
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudBatchViewModel.this.f36531k.setValue(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudBatchViewModel$d */
    public class C10828d implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ List f36543a;

        public C10828d(final List val$shareList) {
            this.f36543a = val$shareList;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudBatchViewModel.this.f36531k.setValue(Boolean.TRUE);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudBatchViewModel.this.f36531k.setValue(Boolean.FALSE);
                CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                if (cloudBaseResponse != null && cloudBaseResponse.getResult()) {
                    if (!this.f36543a.isEmpty()) {
                        CloudBatchViewModel.this.m41254v(this.f36543a);
                        return;
                    } else {
                        CloudBatchViewModel.this.m41232U();
                        return;
                    }
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudBatchViewModel.this.f36531k.setValue(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudBatchViewModel$e */
    public class C10829e implements Observer<C32518b<CloudBaseResponse>> {
        public C10829e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudBatchViewModel.this.f36531k.setValue(Boolean.TRUE);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudBatchViewModel.this.f36531k.setValue(Boolean.FALSE);
                CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                if (cloudBaseResponse != null && cloudBaseResponse.getResult()) {
                    CloudBatchViewModel.this.m41232U();
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudBatchViewModel.this.f36531k.setValue(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudBatchViewModel$f */
    public class C10830f implements Observer<C32518b<CloudFolderShareResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36546a;

        /* renamed from: b */
        public final /* synthetic */ List f36547b;

        /* renamed from: c */
        public final /* synthetic */ List f36548c;

        /* renamed from: d */
        public final /* synthetic */ List f36549d;

        public C10830f(final LiveData val$liveData, final List val$folders, final List val$shareList, final List val$files) {
            this.f36546a = val$liveData;
            this.f36547b = val$folders;
            this.f36548c = val$shareList;
            this.f36549d = val$files;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudFolderShareResponse> apiResponse) {
            FolderShare data;
            if (apiResponse.m132375f()) {
                CloudBatchViewModel.this.f36531k.setValue(Boolean.TRUE);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudBatchViewModel.this.f36531k.setValue(Boolean.FALSE);
                CloudBatchViewModel.this.f36534n.removeSource(this.f36546a);
                CloudFolderShareResponse cloudFolderShareResponse = apiResponse.f125855c;
                if (cloudFolderShareResponse != null && cloudFolderShareResponse.getResult() && (data = apiResponse.f125855c.getData()) != null) {
                    for (Object obj : this.f36547b) {
                        if (obj instanceof CloudDiskFile1) {
                            CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) obj;
                            if (!cloudDiskFile1.isIsfile()) {
                                cloudDiskFile1.setShareInfo(data);
                            }
                        }
                    }
                    this.f36548c.addAll(this.f36547b);
                }
                this.f36548c.addAll(this.f36549d);
                CloudBatchViewModel.this.f36534n.postValue(CloudBatchViewModel.this.m41252t(this.f36548c));
                return;
            }
            if (apiResponse.m132373d()) {
                CloudBatchViewModel.this.f36531k.setValue(Boolean.FALSE);
                this.f36548c.addAll(this.f36549d);
                CloudBatchViewModel.this.f36534n.postValue(CloudBatchViewModel.this.m41252t(this.f36548c));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudBatchViewModel$g */
    public class C10831g implements Observer<C32518b<DataModel<List<CloudObject>>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36551a;

        public C10831g(final LiveData val$liveData) {
            this.f36551a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<List<CloudObject>>> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudBatchViewModel.this.f36531k.setValue(Boolean.TRUE);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudBatchViewModel.this.f36531k.setValue(Boolean.FALSE);
                DataModel<List<CloudObject>> dataModel = apiResponse.f125855c;
                if (dataModel != null && dataModel.getData() != null) {
                    for (CloudDiskFile1 cloudDiskFile1 : CloudBatchViewModel.this.f36524d) {
                        for (CloudObject cloudObject : apiResponse.f125855c.getData()) {
                            if (Objects.equals(cloudDiskFile1.getObjectId(), cloudObject.getObjectid())) {
                                cloudDiskFile1.setDownUrl(cloudObject.getDownload());
                            }
                        }
                    }
                    CloudBatchViewModel.this.f36527g.removeSource(this.f36551a);
                    CloudBatchViewModel.this.f36527g.postValue(CloudBatchViewModel.this.f36524d);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudBatchViewModel.this.f36531k.setValue(Boolean.FALSE);
            }
        }
    }

    /* renamed from: K */
    private String m41202K(List<CloudDiskFile1> list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            CloudDiskFile1 cloudDiskFile1 = list.get(i11);
            if (!cloudDiskFile1.isIsfile()) {
                if (i11 == list.size() - 1) {
                    sb2.append(cloudDiskFile1.getResid() + "");
                } else {
                    sb2.append(cloudDiskFile1.getResid() + ",");
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: R */
    private boolean m41203R() {
        return this.f36521a.yunPanType != CloudFragment.CLOUD_TYPE.TYPE_UNIT_CLOUD.ordinal();
    }

    /* renamed from: A */
    public final String m41214A(List<CloudDiskFile1> selfList) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < selfList.size(); i11++) {
            if (i11 == selfList.size() - 1) {
                stringBuffer.append(selfList.get(i11).getResid() + "");
            } else {
                stringBuffer.append(selfList.get(i11).getResid() + ",");
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: B */
    public MediatorLiveData<List<CloudDiskFile1>> m41215B() {
        return this.f36527g;
    }

    /* renamed from: C */
    public MediatorLiveData<Boolean> m41216C() {
        return this.f36528h;
    }

    /* renamed from: D */
    public int m41217D() {
        return this.f36536p;
    }

    /* renamed from: E */
    public final void m41218E(List<CloudDiskFile1> folders, List<CloudDiskFile1> files) {
        ArrayList arrayList = new ArrayList();
        LiveData<C32518b<CloudFolderShareResponse>> liveDataM156282e = this.f36522b.m156282e(AccountManager.m97946E().m97969F().getPuid(), m41202K(folders));
        this.f36534n.addSource(liveDataM156282e, new C10830f(liveDataM156282e, folders, arrayList, files));
    }

    /* renamed from: F */
    public MediatorLiveData<List<CloudDiskFile1>> m41219F() {
        return this.f36526f;
    }

    /* renamed from: G */
    public CloudBatchEditActivity.Params m41220G() {
        return this.f36521a;
    }

    /* renamed from: H */
    public MediatorLiveData<Boolean> m41221H() {
        return this.f36530j;
    }

    /* renamed from: I */
    public MediatorLiveData<Boolean> m41222I() {
        return this.f36525e;
    }

    /* renamed from: J */
    public List<CloudDiskFile1> m41223J() {
        return this.f36524d;
    }

    /* renamed from: L */
    public MediatorLiveData<Boolean> m41224L() {
        return this.f36532l;
    }

    /* renamed from: M */
    public MediatorLiveData<ArrayList<Attachment>> m41225M() {
        return this.f36534n;
    }

    /* renamed from: N */
    public MediatorLiveData<Boolean> m41226N() {
        return this.f36531k;
    }

    /* renamed from: O */
    public boolean m41227O() {
        CloudBatchEditActivity.Params params = this.f36521a;
        if (params == null || !params.sortable) {
            return false;
        }
        if (!C10355f0.m39445F0(params != null ? params.folder : null)) {
            return false;
        }
        CloudBatchEditActivity.Params params2 = this.f36521a;
        return !C10355f0.m39471b0(params2 != null ? params2.folder : null);
    }

    /* renamed from: P */
    public MediatorLiveData<Boolean> m41228P() {
        return this.f36529i;
    }

    /* renamed from: Q */
    public int m41229Q() {
        return this.f36535o;
    }

    /* renamed from: S */
    public boolean m41230S() {
        return (this.f36524d.isEmpty() || this.f36523c.isEmpty() || this.f36524d.size() != this.f36523c.size()) ? false : true;
    }

    /* renamed from: T */
    public boolean m41231T(CloudDiskFile1 cloudDiskFile) {
        return this.f36524d.contains(cloudDiskFile);
    }

    /* renamed from: U */
    public final void m41232U() {
        Iterator<CloudDiskFile1> it = this.f36523c.iterator();
        while (it.hasNext()) {
            CloudDiskFile1 next = it.next();
            Iterator<CloudDiskFile1> it2 = this.f36524d.iterator();
            while (it2.hasNext()) {
                if (C26117w.m106852d(next.getResid(), it2.next().getResid())) {
                    it.remove();
                }
            }
        }
        this.f36524d.clear();
        this.f36530j.postValue(Boolean.FALSE);
        this.f36526f.postValue(this.f36523c);
    }

    /* renamed from: V */
    public void m41233V(int mEndPosition) {
        this.f36536p = mEndPosition;
    }

    /* renamed from: W */
    public void m41234W(CloudBatchEditActivity.Params params) {
        if (params == null) {
            params = new CloudBatchEditActivity.Params();
        }
        this.f36521a = params;
        this.f36522b.m156283f(params.mirrorConfig);
    }

    /* renamed from: X */
    public void m41235X(int mStartPosition) {
        this.f36535o = mStartPosition;
    }

    /* renamed from: a */
    public void m41238a(boolean selected, CloudDiskFile1 cloudDiskFile) {
        if (selected) {
            this.f36524d.add(cloudDiskFile);
        } else {
            this.f36524d.remove(cloudDiskFile);
        }
        if (C33960f.m137131g(this.f36524d)) {
            this.f36525e.postValue(Boolean.TRUE);
        } else {
            this.f36525e.postValue(Boolean.FALSE);
        }
        if (this.f36524d.size() > 10) {
            this.f36532l.postValue(Boolean.TRUE);
        } else {
            this.f36532l.postValue(Boolean.FALSE);
        }
    }

    /* renamed from: c0 */
    public void m41241c0(int fromPosition, int toPosition) {
        Collections.swap(this.f36523c, fromPosition, toPosition);
    }

    /* renamed from: d0 */
    public void m41242d0(int from, int to2) {
        if (to2 == from || from < 0 || to2 < 0) {
            return;
        }
        this.f36537q = true;
        if (to2 <= from ? !(this.f36523c.get(to2 + 1).getTopsort() <= 0 || this.f36523c.get(to2).getTopsort() != 0) : !(this.f36523c.get(to2 - 1).getTopsort() <= 0 || this.f36523c.get(to2).getTopsort() != 0)) {
            this.f36537q = false;
            CloudDiskFile1 cloudDiskFile1Remove = this.f36523c.remove(to2);
            for (int i11 = 0; i11 < this.f36523c.size(); i11++) {
                if (cloudDiskFile1Remove.getTopsort() > 1) {
                    if (this.f36523c.get(i11).getTopsort() != cloudDiskFile1Remove.getTopsort()) {
                        this.f36523c.add(i11, cloudDiskFile1Remove);
                        to2 = i11;
                        break;
                    }
                } else {
                    if (this.f36523c.get(i11).getTopsort() == cloudDiskFile1Remove.getTopsort()) {
                        this.f36523c.add(i11, cloudDiskFile1Remove);
                        to2 = i11;
                        break;
                    }
                }
            }
        }
        m41243f0(from, to2);
        this.f36526f.postValue(this.f36523c);
        this.f36528h.postValue(Boolean.valueOf(this.f36537q));
    }

    /* renamed from: f0 */
    public final void m41243f0(int from, int to2) {
        if (this.f36535o == -1 || this.f36536p == -1) {
            this.f36535o = from;
            this.f36536p = to2;
        }
        int iMin = Math.min(this.f36535o, from);
        this.f36535o = iMin;
        this.f36535o = Math.min(iMin, to2);
        int iMax = Math.max(this.f36536p, from);
        this.f36536p = iMax;
        this.f36536p = Math.max(iMax, to2);
    }

    /* renamed from: m */
    public void m41245m() {
        if (this.f36524d.isEmpty()) {
            return;
        }
        if (m41203R()) {
            if (C10355f0.m39462U(this.f36521a.folder)) {
                C35162b.m139545a();
            } else {
                C35162b.m139546b();
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (C10355f0.m39462U(this.f36521a.folder)) {
            arrayList2.addAll(this.f36524d);
        } else {
            for (CloudDiskFile1 cloudDiskFile1 : this.f36524d) {
                if (cloudDiskFile1.getShareInfo() == null) {
                    arrayList.add(cloudDiskFile1);
                } else if (C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile1.getShareInfo().getOwner())) {
                    arrayList.add(cloudDiskFile1);
                } else {
                    arrayList2.add(cloudDiskFile1);
                }
            }
        }
        if (m41203R()) {
            m41253u(arrayList, arrayList2);
        } else {
            m41255w(this.f36524d);
        }
    }

    /* renamed from: n */
    public void m41246n() {
        String str = "";
        String str2 = "";
        for (int i11 = 0; i11 < this.f36524d.size(); i11++) {
            CloudDiskFile1 cloudDiskFile1 = this.f36524d.get(i11);
            if (C33960f.m137129e(cloudDiskFile1.getDownUrl())) {
                if (i11 == this.f36524d.size() - 1) {
                    str = str + cloudDiskFile1.getResid();
                    str2 = str2 + cloudDiskFile1.getObjectId();
                } else {
                    String str3 = str + cloudDiskFile1.getResid() + ",";
                    str2 = str2 + cloudDiskFile1.getObjectId() + ",";
                    str = str3;
                }
            }
        }
        if (!C33960f.m137139o(str)) {
            this.f36527g.postValue(this.f36524d);
        } else {
            LiveData<C32518b<DataModel<List<CloudObject>>>> liveDataM156281d = this.f36522b.m156281d(str, str2, this.f36521a.mirrorConfig);
            this.f36527g.addSource(liveDataM156281d, new C10831g(liveDataM156281d));
        }
    }

    /* renamed from: o */
    public void m41247o() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (CloudDiskFile1 cloudDiskFile1 : this.f36524d) {
            if (cloudDiskFile1.isIsfile()) {
                arrayList2.add(cloudDiskFile1);
            } else {
                arrayList.add(cloudDiskFile1);
            }
        }
        m41218E(arrayList, arrayList2);
    }

    /* renamed from: p */
    public boolean m41248p() {
        for (CloudDiskFile1 cloudDiskFile1 : this.f36524d) {
            if (!cloudDiskFile1.isIsfile() || C10355f0.m39491l0(cloudDiskFile1)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: q */
    public boolean m41249q() {
        Iterator<CloudDiskFile1> it = this.f36524d.iterator();
        while (it.hasNext()) {
            if (!it.next().isIsfile() && C10355f0.m39462U(this.f36521a.folder)) {
                return !C10355f0.m39462U(this.f36521a.folder);
            }
        }
        return true;
    }

    /* renamed from: r */
    public boolean m41250r() {
        return this.f36524d.size() <= 10;
    }

    /* renamed from: s */
    public void m41251s() {
        ArrayList<CloudDiskFile1> arrayList = new ArrayList();
        if (this.f36524d.isEmpty()) {
            return;
        }
        arrayList.clear();
        arrayList.addAll(this.f36524d);
        ArrayList arrayList2 = new ArrayList();
        for (CloudDiskFile1 cloudDiskFile1 : arrayList) {
            IllegalParams illegalParams = new IllegalParams();
            if (C10355f0.m39513w0(cloudDiskFile1) || C10355f0.m39469a0(cloudDiskFile1) || C10355f0.m39455N(cloudDiskFile1) || C10355f0.m39466Y(cloudDiskFile1)) {
                illegalParams.setFileName(cloudDiskFile1.getName());
                illegalParams.setObjectId(cloudDiskFile1.getObjectId());
            }
            arrayList2.add(illegalParams);
        }
        C38141a.m157018b().m157019a(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getFid(), arrayList2);
    }

    /* renamed from: t */
    public final ArrayList<Attachment> m41252t(List<CloudDiskFile1> shareList) {
        ArrayList<Attachment> arrayList = new ArrayList<>();
        for (CloudDiskFile1 cloudDiskFile1 : shareList) {
            if (C10355f0.m39491l0(cloudDiskFile1)) {
                arrayList.add(C13449m.m51860u((Resource) C0133a.m637b(cloudDiskFile1.getExtinfo(), Resource.class), AccountManager.m97946E().m97969F()));
            } else {
                arrayList.add(C13449m.m51851l(cloudDiskFile1));
            }
        }
        return arrayList;
    }

    /* renamed from: v */
    public final void m41254v(List<CloudDiskFile1> shareList) {
        try {
            this.f36526f.addSource(this.f36522b.m156279b(AccountManager.m97946E().m97969F().getPuid(), this.f36521a.folder.getShareInfo().getRw().getShareid(), m41214A(shareList)), new C10829e());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: w */
    public final void m41255w(List<CloudDiskFile1> selfList) {
        this.f36526f.addSource(this.f36522b.m156280c(AccountManager.m97946E().m97969F().getPuid(), m41214A(selfList), this.f36521a.fid), new C10827c());
    }

    /* renamed from: x */
    public List<CloudDiskFile1> m41256x() {
        if (this.f36521a != null) {
            this.f36523c.clear();
            this.f36523c.addAll(this.f36521a.list);
        }
        return this.f36523c;
    }

    /* renamed from: y */
    public final String m41257y(List<CloudDiskFile1> moveList) {
        String str = "";
        for (int i11 = 0; i11 < moveList.size(); i11++) {
            CloudDiskFile1 cloudDiskFile1 = moveList.get(i11);
            str = i11 == moveList.size() - 1 ? str + cloudDiskFile1.getResid() : str + cloudDiskFile1.getResid() + ",";
        }
        return str;
    }

    /* renamed from: z */
    public final String m41258z(List<CloudDiskFile1> moveList) {
        String str = "";
        for (int i11 = 0; i11 < moveList.size(); i11++) {
            CloudDiskFile1 cloudDiskFile1 = moveList.get(i11);
            str = i11 == moveList.size() - 1 ? str + cloudDiskFile1.getSort() : str + cloudDiskFile1.getSort() + ",";
        }
        return str;
    }

    public CloudBatchViewModel(@NonNull Application application) {
        super(application);
        this.f36523c = new ArrayList();
        this.f36524d = new ArrayList();
        this.f36525e = new MediatorLiveData<>();
        this.f36526f = new MediatorLiveData<>();
        this.f36527g = new MediatorLiveData<>();
        this.f36528h = new MediatorLiveData<>();
        this.f36529i = new MediatorLiveData<>();
        this.f36530j = new MediatorLiveData<>();
        this.f36531k = new MediatorLiveData<>();
        this.f36532l = new MediatorLiveData<>();
        this.f36533m = new MediatorLiveData<>();
        this.f36534n = new MediatorLiveData<>();
        this.f36535o = -1;
        this.f36536p = -1;
        this.f36522b = new C37945b();
    }

    /* renamed from: Y */
    public final void m41236Y(List<CloudDiskFile1> topList, List<CloudDiskFile1> normalList) {
        m41240b0(topList, normalList);
    }

    /* renamed from: Z */
    public final void m41237Z(List<CloudDiskFile1> normalList) {
        String resid;
        String strM41257y = m41257y(normalList);
        String strM41258z = m41258z(normalList);
        C37945b c37945b = this.f36522b;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        CloudDiskFile1 cloudDiskFile1 = this.f36521a.folder;
        if (cloudDiskFile1 == null) {
            resid = "0";
        } else {
            resid = cloudDiskFile1.getResid();
        }
        LiveData<C32518b<CloudBaseResponse>> liveDataM156284g = c37945b.m156284g(puid, resid, strM41257y, strM41258z);
        this.f36529i.addSource(liveDataM156284g, new C10825a(liveDataM156284g));
    }

    /* renamed from: a0 */
    public void m41239a0() {
        C35162b.m139560p();
        if (this.f36536p + 1 <= this.f36523c.size()) {
            List<CloudDiskFile1> listSubList = this.f36523c.subList(this.f36535o, this.f36536p + 1);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (CloudDiskFile1 cloudDiskFile1 : listSubList) {
                if (cloudDiskFile1.getTopsort() > 0) {
                    arrayList.add(cloudDiskFile1);
                } else {
                    arrayList2.add(cloudDiskFile1);
                }
            }
            if (arrayList.size() > 1 && arrayList2.size() > 1) {
                m41236Y(arrayList, arrayList2);
            } else if (arrayList.size() > 1) {
                m41240b0(arrayList, arrayList2);
            } else if (arrayList2.size() > 1) {
                m41237Z(arrayList2);
            }
        }
    }

    /* renamed from: b0 */
    public final void m41240b0(List<CloudDiskFile1> topList, List<CloudDiskFile1> normalList) {
        String resid;
        String strM41257y = m41257y(topList);
        String strM41258z = m41258z(topList);
        C37945b c37945b = this.f36522b;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        CloudDiskFile1 cloudDiskFile1 = this.f36521a.folder;
        if (cloudDiskFile1 == null) {
            resid = "0";
        } else {
            resid = cloudDiskFile1.getResid();
        }
        this.f36529i.addSource(c37945b.m156285h(puid, resid, strM41257y, strM41258z), new C10826b(normalList));
    }

    /* renamed from: l */
    public void m41244l() {
        if (m41230S()) {
            this.f36524d.clear();
            this.f36525e.postValue(Boolean.TRUE);
            this.f36530j.postValue(Boolean.FALSE);
        } else {
            this.f36524d.clear();
            this.f36524d.addAll(this.f36523c);
            this.f36525e.postValue(Boolean.FALSE);
            this.f36530j.postValue(Boolean.TRUE);
        }
        if (this.f36524d.size() > 10) {
            this.f36532l.postValue(Boolean.TRUE);
        } else {
            this.f36532l.postValue(Boolean.FALSE);
        }
    }

    /* renamed from: u */
    public final void m41253u(List<CloudDiskFile1> selfList, List<CloudDiskFile1> shareList) {
        if (!selfList.isEmpty()) {
            this.f36526f.addSource(this.f36522b.m156278a(AccountManager.m97946E().m97969F().getPuid(), m41214A(selfList)), new C10828d(shareList));
        } else if (!shareList.isEmpty()) {
            m41254v(shareList);
        }
    }
}
