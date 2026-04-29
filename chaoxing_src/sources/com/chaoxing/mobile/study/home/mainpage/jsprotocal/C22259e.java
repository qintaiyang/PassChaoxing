package com.chaoxing.mobile.study.home.mainpage.jsprotocal;

import android.app.Activity;
import android.webkit.WebView;
import androidx.lifecycle.LifecycleOwner;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.C21593y;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import ml.C37768e;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage.jsprotocal.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22259e extends AbstractC22255a {

    /* renamed from: g */
    public LifecycleOwner f82023g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.jsprotocal.e$a */
    public class a implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ String f82024a;

        public a(final String val$value) {
            this.f82024a = val$value;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C22259e.this.m88583r(chooseFolder, this.f82024a);
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.jsprotocal.e$b */
    public class b implements C21593y.n {
        public b() {
        }

        @Override // com.chaoxing.mobile.resource.C21593y.n
        /* renamed from: a */
        public void mo85397a(String raw, Result result) {
            Activity activity = C22259e.this.f82004a;
            if (activity == null || activity.isFinishing()) {
                return;
            }
            if (result.getStatus() == 1) {
                try {
                    Activity activity2 = C22259e.this.f82004a;
                    C6518a.m23606k(activity2, activity2.getResources().getString(C8207R.string.subscribe_to_my_collection)).m23623s();
                    return;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", 0);
                C22259e.this.m88554j(jSONObject.toString());
                C6518a.m23606k(C22259e.this.f82004a, result.getMessage()).m23623s();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21593y.n
        /* renamed from: b */
        public void mo85398b(String raw, String loading) {
            C26117w.m106865q(loading);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m88580o(String value) throws InterruptedException {
        Exception e11;
        int iOptInt;
        Resource resource;
        try {
            JSONObject jSONObject = new JSONObject(value);
            iOptInt = jSONObject.optInt("ignoreFolder", 0);
            try {
                jSONObject.optInt("collectionFolder", 0);
                resource = (Resource) C41243d.m166798a().m107935r(value, Resource.class);
            } catch (Exception e12) {
                e11 = e12;
                e11.printStackTrace();
                resource = null;
                if (resource != null) {
                }
            }
        } catch (Exception e13) {
            e11 = e13;
            iOptInt = 0;
        }
        if (resource != null) {
            return;
        }
        if (C26117w.m106852d(resource.getCataid(), "100000002")) {
            m88581p(resource);
            return;
        }
        Object contents = resource.getContents();
        if (contents instanceof AppInfo) {
            AppInfo appInfo = (AppInfo) contents;
            if (appInfo.getOtherConfigs() != null && C26117w.m106852d(appInfo.getOtherConfigs().m31654a(), AccountManager.m97946E().m97969F().getPuid())) {
                return;
            }
        }
        if (iOptInt != 1) {
            m88582q(value);
            return;
        }
        CloudDiskFile1 cloudDiskFile1 = new CloudDiskFile1();
        cloudDiskFile1.setResid("0");
        m88583r(cloudDiskFile1, value);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.jsprotocal.AbstractC22255a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(final String value) throws InterruptedException {
        if (CommonUtils.isFastClick(this.f82005b)) {
            return;
        }
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
        } else if (C16758f.m64957a(this.f82004a, false)) {
            m88580o(value);
        }
    }

    /* renamed from: q */
    public final void m88582q(final String value) {
        C10365p.m39541a(this.f82004a, new a(value));
    }

    /* renamed from: r */
    public final void m88583r(CloudDiskFile1 chooseFolder, String value) {
        C21593y.m85391q(this.f82004a, value, chooseFolder, new b());
    }

    public C22259e(Activity activity, LifecycleOwner owner, WebView vWeb) {
        super(activity, vWeb);
        this.f82005b = "CLIENT_SUBSCRIBE_RES";
        this.f82023g = owner;
    }

    /* renamed from: p */
    public final void m88581p(Resource resource) throws InterruptedException {
        String cpi;
        if (C26117w.m106852d(resource.getCataid(), "100000002")) {
            C37768e c37768eM155323q = C37768e.m155323q(this.f82004a);
            Object contents = resource.getContents();
            if (contents instanceof Course) {
                cpi = ((Course) contents).cpi;
            } else if (contents instanceof Clazz) {
                cpi = ((Clazz) contents).cpi;
            } else if (contents instanceof FolderInfo) {
                cpi = ((FolderInfo) contents).getCpi();
            } else {
                cpi = "";
            }
            if (!c37768eM155323q.m155328k(AccountManager.m97946E().m97969F().getUid(), resource.getCataid(), resource.getKey(), cpi)) {
                resource.setOwner(AccountManager.m97946E().m97969F().getUid());
                c37768eM155323q.m155324g(resource);
                C21097f.m83252H().m83271K(this.f82004a, this.f82023g);
                m88554j(String.format("{\"key\":\"%s\", \"cataid\":\"%s\", \"status\":%d}", resource.getKey(), resource.getCataid(), 1));
                WebViewerUtil.m93623c().m93629h(1);
            }
        }
    }
}
