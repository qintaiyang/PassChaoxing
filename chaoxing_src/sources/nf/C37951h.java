package nf;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.mobile.clouddisk.bean.AuthSetting;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudUserListResponse;
import com.chaoxing.mobile.clouddisk.bean.UnitPerson;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p047bk.C2987b;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nf.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37951h {
    /* renamed from: a */
    public LiveData<C32518b<CloudBaseResponse>> m156314a(String fid, String folderId, MirrorConfig mirror, String addArray) {
        HashMap map = new HashMap(4);
        map.put("fid", fid);
        map.put("folderId", folderId);
        map.put("addMemberArray", addArray);
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m135168c(C2987b.m4497r(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140534T0(map);
    }

    /* renamed from: d */
    public LiveData<List<AuthSetting>> m156317d(CloudDiskFile1 folder, UnitPerson person) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        AuthSetting authSetting = new AuthSetting("可见", "open", person.getOpen() == 1, true);
        AuthSetting authSetting2 = new AuthSetting("新建/上传", "create", person.getCreate() == 1, true);
        AuthSetting authSetting3 = new AuthSetting("下载", "download", person.getDownload() == 1, true);
        AuthSetting authSetting4 = new AuthSetting("保存/转发", "forward", person.getForward() == 1, true);
        if (person.getDownload() != 1) {
            authSetting4.setOperable(false);
        }
        AuthSetting authSetting5 = new AuthSetting("删除", "delete", person.getDelete() == 1, true);
        AuthSetting authSetting6 = new AuthSetting("重命名", "rename", person.getRename() == 1, true);
        AuthSetting authSetting7 = new AuthSetting("移动", "move", person.getMove() == 1, true);
        AuthSetting authSetting8 = new AuthSetting("编辑文档", "edit", person.getEdit() == 1, true);
        AuthSetting authSetting9 = new AuthSetting("审批", "audit", person.getAudit() == 1, true);
        if (person.getRole() == UnitPerson.RoleType.WFW_MANAGER.ordinal()) {
            arrayList.add(authSetting.setOperable(false));
            arrayList.add(authSetting2.setOperable(false).setAuthorStatus(person.getCreate()));
            arrayList.add(authSetting3.setOperable(false).setAuthorStatus(person.getDownload()));
            arrayList.add(authSetting4.setOperable(false));
            arrayList.add(authSetting8.setOperable(false));
            arrayList.add(authSetting6.setOperable(false));
            arrayList.add(authSetting7.setOperable(false));
            arrayList.add(authSetting5.setOperable(false));
            arrayList.add(authSetting9.setOperable(true));
        } else if (person.getRole() == UnitPerson.RoleType.UNIT_MEMBER.ordinal()) {
            arrayList.add(authSetting.setOperable((folder == null || C26117w.m106852d(folder.getResid(), "0")) ? false : true));
            arrayList.add(authSetting2.setOperable(true).setAuthorStatus(person.getCreate()));
            arrayList.add(authSetting3.setOperable(true).setAuthorStatus(person.getDownload()));
            arrayList.add(authSetting4);
            arrayList.add(authSetting8.setOperable(true));
            arrayList.add(authSetting6.setOperable(true));
            arrayList.add(authSetting7.setOperable(true));
            arrayList.add(authSetting5.setOperable(true));
            arrayList.add(authSetting9.setOperable(false));
        } else {
            if (folder != null && !C26117w.m106852d(folder.getResid(), "0")) {
                z11 = true;
            }
            arrayList.add(authSetting.setOperable(z11));
            arrayList.add(authSetting2.setOperable(true).setAuthorStatus(person.getCreate()));
            arrayList.add(authSetting3.setOperable(true).setAuthorStatus(person.getDownload()));
            arrayList.add(authSetting4);
            arrayList.add(authSetting8.setOperable(true));
            arrayList.add(authSetting6.setOperable(true));
            arrayList.add(authSetting7.setOperable(true));
            arrayList.add(authSetting5.setOperable(true));
            arrayList.add(authSetting9.setOperable(true));
        }
        mediatorLiveData.postValue(arrayList);
        return mediatorLiveData;
    }

    /* renamed from: b */
    public LiveData<C32518b<CloudBaseResponse>> m156315b(String fid, String folderId, MirrorConfig mirror, String id2) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m135168c(C2987b.m4497r(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140528Q0(AccountManager.m97946E().m97969F().getPuid(), fid, folderId, id2);
    }

    /* renamed from: c */
    public LiveData<C32518b<CloudUserListResponse>> m156316c(String fid, String folderId, MirrorConfig mirror) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m135168c(C2987b.m4497r(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140605v(fid, AccountManager.m97946E().m97969F().getPuid(), folderId);
    }

    /* renamed from: e */
    public LiveData<C32518b<CloudBaseResponse>> m156318e(String fid, String folderId, MirrorConfig mirror, String memberAuthArray) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m135168c(C2987b.m4497r(mirror.getFid(), mirror.getIsMirror(), mirror.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140524O0(AccountManager.m97946E().m97969F().getPuid(), fid, folderId, memberAuthArray);
    }
}
