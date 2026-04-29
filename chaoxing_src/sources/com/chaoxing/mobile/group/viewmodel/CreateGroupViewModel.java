package com.chaoxing.mobile.group.viewmodel;

import ai.C0150c;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.course.bean.TData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.fanzhou.loader.Data1;
import com.fanzhou.loader.Result;
import de.C32518b;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CreateGroupViewModel extends AndroidViewModel {
    public CreateGroupViewModel(@NonNull Application application) {
        super(application);
    }

    /* renamed from: a */
    public LiveData<C32518b<Data1<ContactsDepartmentInfo>>> m61596a(String deptid, String groupId) {
        return C0150c.m761m().m763b(deptid, groupId);
    }

    /* renamed from: b */
    public LiveData<C32518b<Result<Group>>> m61597b(String url, String uids, String eps_name, String deptids, String avatarPath) {
        return C0150c.m761m().m769h(url, uids, eps_name, deptids, avatarPath);
    }

    /* renamed from: c */
    public LiveData<C32518b<TData<Group>>> m61598c(Map<String, String> map) {
        return C0150c.m761m().m770i(map);
    }

    /* renamed from: d */
    public LiveData<C32518b<TData<Group>>> m61599d(Map<String, String> map) {
        return C0150c.m761m().m775o(map);
    }
}
