package com.chaoxing.mobile.webapp.jsprotocal.resource;

import android.app.Activity;
import be.C2947a;
import com.android.common.utils.CommonUtils;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.course.p225ui.MyCourseFragment;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.resource.C21593y;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import ml.C37768e;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;
import p1063wv.C41243d;
import p514df.C32562m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SUBSCRIBE_RES")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23181w extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.w$a */
    public class a implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ String f85579a;

        public a(final String val$value) {
            this.f85579a = val$value;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C23181w.this.m92987N(chooseFolder, this.f85579a);
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.w$b */
    public class b implements C21593y.n {

        /* renamed from: a */
        public final /* synthetic */ String f85581a;

        public b(final String val$value) {
            this.f85581a = val$value;
        }

        @Override // com.chaoxing.mobile.resource.C21593y.n
        /* renamed from: a */
        public void mo85397a(String raw, Result result) {
            if (C23181w.this.f84533d == null || C23181w.this.m91909j() == null || C23181w.this.m91909j().isFinishing()) {
                return;
            }
            C23181w.this.f84533d.m106547q();
            if (result.getStatus() != 1) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", 0);
                    C23181w.this.m91916q(jSONObject.toString());
                    return;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            try {
                Resource resource = (Resource) C41243d.m166798a().m107935r(this.f85581a, Resource.class);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("key", resource.getKey());
                jSONObject2.put("cataid", resource.getCataid());
                jSONObject2.put("status", 1);
                C23181w.this.m91916q(jSONObject2.toString());
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21593y.n
        /* renamed from: b */
        public void mo85398b(String raw, String loading) {
            if (C26117w.m106865q(loading)) {
                C23181w.this.f84533d.m106530M(loading, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m92984K(String value) throws InterruptedException {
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
            m92985L(resource);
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
            m92986M(value);
            return;
        }
        CloudDiskFile1 cloudDiskFile1 = new CloudDiskFile1();
        cloudDiskFile1.setResid("0");
        m92987N(cloudDiskFile1, value);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(final String value) throws InterruptedException {
        if (CommonUtils.isFastClick(this.f84532c)) {
            return;
        }
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
        } else if (C16758f.m64957a(this.f84530a, false)) {
            m92984K(value);
        }
    }

    public C23181w(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: L */
    private void m92985L(Resource resource) throws InterruptedException {
        String cpi;
        if (C26117w.m106852d(resource.getCataid(), "100000002")) {
            C37768e c37768eM155323q = C37768e.m155323q(m91909j());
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
                m91916q(String.format("{\"key\":\"%s\", \"cataid\":\"%s\", \"status\":%d}", resource.getKey(), resource.getCataid(), 1));
                WebViewerUtil.m93623c().m93629h(1);
                C2947a.m4223g(MyCourseFragment.f40227s1).postValue(resource);
                EventBus.getDefault().post(new C32562m(resource));
            }
        }
    }

    /* renamed from: M */
    private void m92986M(final String value) {
        C10365p.m39541a(m91909j(), new a(value));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m92987N(CloudDiskFile1 chooseFolder, String value) {
        C21593y.m85391q(m91909j(), value, chooseFolder, new b(value));
    }
}
