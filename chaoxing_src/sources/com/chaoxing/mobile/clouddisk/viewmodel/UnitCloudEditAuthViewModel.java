package com.chaoxing.mobile.clouddisk.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.clouddisk.bean.AuthSetting;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.p219ui.UnitCloudPersonSettingActivity;
import com.chaoxing.mobile.clouddisk.viewmodel.UnitCloudEditAuthViewModel;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import et.C32902c;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import nf.C37951h;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class UnitCloudEditAuthViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C37951h f36618a;

    /* renamed from: b */
    public UnitCloudPersonSettingActivity.Params f36619b;

    /* renamed from: c */
    public MediatorLiveData<List<AuthSetting>> f36620c;

    /* renamed from: d */
    public MediatorLiveData<String> f36621d;

    /* renamed from: e */
    public MediatorLiveData<Boolean> f36622e;

    /* renamed from: f */
    public MediatorLiveData<Boolean> f36623f;

    /* renamed from: g */
    public List<AuthSetting> f36624g;

    /* renamed from: h */
    public boolean f36625h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.UnitCloudEditAuthViewModel$a */
    public class C10848a implements Observer<List<AuthSetting>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36626a;

        public C10848a(final LiveData val$liveData) {
            this.f36626a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<AuthSetting> authSettings) {
            UnitCloudEditAuthViewModel.this.f36620c.removeSource(this.f36626a);
            if (C33960f.m137141q(authSettings)) {
                UnitCloudEditAuthViewModel.this.f36624g.clear();
                UnitCloudEditAuthViewModel.this.f36624g.addAll(authSettings);
                UnitCloudEditAuthViewModel.this.f36620c.postValue(UnitCloudEditAuthViewModel.this.f36624g);
            }
        }
    }

    /* renamed from: d */
    public final String m41351d() {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", this.f36619b.person.getId());
            jSONObject.put("isChange", 1);
            for (AuthSetting authSetting : this.f36624g) {
                if ("create".equals(authSetting.getOptions())) {
                    jSONObject.put(authSetting.getOptions(), authSetting.getAuthorStatus());
                    jSONObject.put(C32902c.c.f126783a, authSetting.getAuthorStatus());
                } else if ("download".equals(authSetting.getOptions())) {
                    jSONObject.put(authSetting.getOptions(), authSetting.getAuthorStatus());
                } else {
                    jSONObject.put(authSetting.getOptions(), authSetting.isChecked() ? 1 : 0);
                }
            }
            jSONArray.put(jSONObject);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONArray.toString();
    }

    /* renamed from: e */
    public MediatorLiveData<List<AuthSetting>> m41352e() {
        return this.f36620c;
    }

    /* renamed from: f */
    public UnitCloudPersonSettingActivity.Params m41353f() {
        return this.f36619b;
    }

    /* renamed from: g */
    public void m41354g() {
        C37951h c37951h = this.f36618a;
        UnitCloudPersonSettingActivity.Params params = this.f36619b;
        LiveData<List<AuthSetting>> liveDataM156317d = c37951h.m156317d(params.folder, params.person);
        this.f36620c.addSource(liveDataM156317d, new C10848a(liveDataM156317d));
    }

    /* renamed from: h */
    public MediatorLiveData<Boolean> m41355h() {
        return this.f36622e;
    }

    /* renamed from: i */
    public MediatorLiveData<Boolean> m41356i() {
        return this.f36623f;
    }

    /* renamed from: j */
    public MediatorLiveData<String> m41357j() {
        return this.f36621d;
    }

    /* renamed from: k */
    public boolean m41358k() {
        return this.f36625h;
    }

    /* renamed from: l */
    public void m41359l(UnitCloudPersonSettingActivity.Params params) {
        if (params.mirrorConfig == null) {
            params.mirrorConfig = new MirrorConfig(AccountManager.m97946E().m97969F().getFid(), 0, "");
        }
        this.f36619b = params;
    }

    /* renamed from: m */
    public void m41360m() {
        C37951h c37951h = this.f36618a;
        UnitCloudPersonSettingActivity.Params params = this.f36619b;
        String str = params.fid;
        CloudDiskFile1 cloudDiskFile1 = params.folder;
        this.f36621d.addSource(c37951h.m156318e(str, cloudDiskFile1 != null ? cloudDiskFile1.getResid() : "0", this.f36619b.mirrorConfig, m41351d()), new Observer() { // from class: rf.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UnitCloudEditAuthViewModel.m41348a(this.f143566a, (C32518b) obj);
            }
        });
    }

    /* renamed from: n */
    public void m41361n(int isEnable, AuthSetting item) {
        Iterator<AuthSetting> it = this.f36624g.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AuthSetting next = it.next();
            if (Objects.equals(item.getOptions(), next.getOptions())) {
                if ("create".equals(next.getOptions())) {
                    this.f36619b.person.setCreate(isEnable);
                    this.f36619b.person.setUpload(isEnable);
                } else if ("download".equals(next.getOptions())) {
                    this.f36619b.person.setDownload(isEnable);
                }
                item.setAuthorStatus(isEnable);
            }
        }
        this.f36623f.postValue(Boolean.TRUE);
        this.f36620c.postValue(this.f36624g);
    }

    /* renamed from: o */
    public void m41362o(boolean z11, AuthSetting authSetting) {
        Iterator<AuthSetting> it = this.f36624g.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AuthSetting next = it.next();
            if (Objects.equals(authSetting.getOptions(), next.getOptions())) {
                if ("open".equals(next.getOptions())) {
                    this.f36619b.person.setOpen(z11 ? 1 : 0);
                    m41354g();
                } else if ("create".equals(next.getOptions())) {
                    this.f36619b.person.setCreate(z11 ? 1 : 0);
                    this.f36619b.person.setUpload(z11 ? 1 : 0);
                } else if ("forward".equals(next.getOptions())) {
                    next.setOperable(authSetting.isOperable());
                    this.f36619b.person.setForward(z11 ? 1 : 0);
                } else if ("delete".equals(next.getOptions())) {
                    this.f36619b.person.setDelete(z11 ? 1 : 0);
                } else if ("download".equals(next.getOptions())) {
                    this.f36619b.person.setDownload(z11 ? 1 : 0);
                } else if ("rename".equals(next.getOptions())) {
                    this.f36619b.person.setRename(z11 ? 1 : 0);
                } else if ("move".equals(next.getOptions())) {
                    this.f36619b.person.setMove(z11 ? 1 : 0);
                } else if ("audit".equals(next.getOptions())) {
                    this.f36619b.person.setAudit(z11 ? 1 : 0);
                } else if ("edit".equals(next.getOptions())) {
                    this.f36619b.person.setEdit(z11 ? 1 : 0);
                }
                next.setChecked(z11);
            }
        }
        this.f36623f.postValue(Boolean.TRUE);
        this.f36620c.postValue(this.f36624g);
    }

    public UnitCloudEditAuthViewModel(@NonNull Application application) {
        super(application);
        this.f36620c = new MediatorLiveData<>();
        this.f36621d = new MediatorLiveData<>();
        this.f36622e = new MediatorLiveData<>();
        this.f36623f = new MediatorLiveData<>();
        this.f36624g = new ArrayList();
        this.f36625h = false;
        this.f36618a = new C37951h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m41348a(UnitCloudEditAuthViewModel unitCloudEditAuthViewModel, C32518b c32518b) {
        unitCloudEditAuthViewModel.getClass();
        if (c32518b.m132375f()) {
            unitCloudEditAuthViewModel.f36622e.postValue(Boolean.TRUE);
            return;
        }
        if (c32518b.m132376g()) {
            MediatorLiveData<Boolean> mediatorLiveData = unitCloudEditAuthViewModel.f36622e;
            Boolean bool = Boolean.FALSE;
            mediatorLiveData.postValue(bool);
            T t11 = c32518b.f125855c;
            if (t11 != 0) {
                String msg = ((CloudBaseResponse) t11).getMsg();
                if (((CloudBaseResponse) c32518b.f125855c).getResult()) {
                    if (C33960f.m137129e(msg)) {
                        msg = "操作成功";
                    }
                    unitCloudEditAuthViewModel.f36625h = true;
                    unitCloudEditAuthViewModel.f36623f.setValue(bool);
                } else if (C33960f.m137129e(msg)) {
                    msg = "操作失败";
                }
                unitCloudEditAuthViewModel.f36621d.setValue(msg);
                return;
            }
            return;
        }
        if (c32518b.m132373d()) {
            unitCloudEditAuthViewModel.f36622e.postValue(Boolean.FALSE);
        }
    }
}
