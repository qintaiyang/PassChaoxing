package com.chaoxing.mobile.study.home.mainpage.p253ui;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.document.BookWeb;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.micro.MicroAppCenterActivity;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import jm.C35165e;
import org.json.JSONException;
import org.json.JSONObject;
import p013ah.C0147c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22300b {

    /* renamed from: c */
    public static final String f82151c = "appMarket";

    /* renamed from: d */
    public static C22300b f82152d;

    /* renamed from: a */
    public C12049g f82153a = C12049g.m46431n(C8104e.m30969l().m30979m());

    /* renamed from: b */
    public C21234p f82154b;

    /* renamed from: c */
    public static void m88747c() {
        f82152d = null;
    }

    /* renamed from: j */
    public final boolean m88757j(Resource resource) {
        return new JSONObject(resource.getContent()).optInt("viewModel", 0) == 1;
    }

    /* renamed from: d */
    public static C22300b m88748d() {
        if (f82152d == null) {
            f82152d = new C22300b();
        }
        return f82152d;
    }

    /* renamed from: f */
    public static boolean m88750f(String cataid, String key) {
        return Objects.equals(cataid, "100000009") && f82151c.equals(key);
    }

    /* renamed from: i */
    public static boolean m88751i(String cataid, String key) {
        return Objects.equals(cataid, "100000009") && "weidushu".equals(key);
    }

    /* renamed from: k */
    public static boolean m88752k(String cataid, String key) {
        return Objects.equals(cataid, "100000009") && "zhishipin".equals(key);
    }

    /* renamed from: a */
    public void m88753a(ResourceLog record) {
        if (record != null) {
            if (!"100000009".equals(record.getCataid())) {
                if ("100000015".equals(record.getCataid()) && "chaoxingExam".equals(record.getKey())) {
                    C35165e.m139689z();
                    return;
                }
                return;
            }
            if ("res_course".equals(record.getKey())) {
                C35165e.m139688y();
            } else if ("stukebiao".equals(record.getKey())) {
                C35165e.m139662A();
            } else if ("teakebiao".equals(record.getKey())) {
                C35165e.m139663B();
            }
        }
    }

    /* renamed from: l */
    public void m88758l(FragmentActivity activity, LifecycleOwner owner, ResourceLog resourceLog) {
        if (resourceLog == null || resourceLog.getResource() == null) {
            return;
        }
        Resource resource = resourceLog.getResource();
        m88760n(activity, owner, resource, resourceLog.getTopSign());
        if (resourceLog.getTopSign() >= 1) {
            C35165e.m139677n(resource.getCataid(), resource.getKey(), resource.getRid());
            m88753a(resourceLog);
        }
    }

    /* renamed from: m */
    public void m88759m(FragmentActivity activity, LifecycleOwner owner, Resource resource) {
        if (resource == null) {
            return;
        }
        m88760n(activity, owner, resource, 0);
    }

    /* renamed from: n */
    public void m88760n(FragmentActivity activity, LifecycleOwner owner, Resource resource, int topSign) {
        if (resource == null) {
            return;
        }
        if ("100000001".equals(resource.getCataid())) {
            DownloadTask downloadTaskM88755g = m88755g(resource);
            if (downloadTaskM88755g != null) {
                C0147c.m746i().m751h(activity, downloadTaskM88755g, this.f82153a);
                C20740h.m82046l().m82052f(activity, downloadTaskM88755g);
                return;
            } else {
                this.f82154b.m83857i(activity, owner, resource);
                C20740h.m82046l().m82057k(activity, resource);
                return;
            }
        }
        if ("100000019".equals(resource.getCataid())) {
            Object contents = resource.getContents();
            if (!(contents instanceof YunPan)) {
                this.f82154b.m83857i(activity, owner, resource);
                return;
            }
            YunPan yunPan = (YunPan) contents;
            if (C10355f0.m39459R(yunPan.getName())) {
                C21234p.m83848l(activity, C21234p.m83852y(yunPan), resource);
                return;
            } else {
                this.f82154b.m83857i(activity, owner, resource);
                return;
            }
        }
        if (m88756h(resource) && topSign == 0) {
            C20740h.m82046l().m82057k(activity, resource);
        }
        if (Objects.equals(resource.getCataid(), "100000015")) {
            Object objM82696o = ResourceClassBridge.m82696o(resource);
            if ((objM82696o instanceof ResWeb) && C33960f.m137127c(((ResWeb) objM82696o).getResUrl())) {
                return;
            }
        }
        if (Objects.equals(resource.getCataid(), "100000009") || Objects.equals(resource.getCataid(), "100000015")) {
            m88754b(resource);
        }
        if (!Objects.equals(resource.getCataid(), "100000009") || !Objects.equals(resource.getKey(), f82151c)) {
            this.f82154b.m83857i(activity, owner, resource);
        } else if (m88757j(resource) && (resource.getContents() instanceof AppInfo)) {
            MicroAppCenterActivity.m90331b5(activity, ((AppInfo) resource.getContents()).getUrl());
        }
    }

    public C22300b() {
        C21234p c21234p = new C21234p();
        this.f82154b = c21234p;
        c21234p.m83867w(1);
    }

    /* renamed from: e */
    public static boolean m88749e(ResourceLog resourceLog) {
        if (resourceLog.getSpeTop() != 1 && !m88750f(resourceLog.getCataid(), resourceLog.getKey())) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public final void m88754b(Resource resource) {
        if (m88752k(resource.getCataid(), resource.getKey())) {
            C35165e.m139681r();
            return;
        }
        if (m88751i(resource.getCataid(), resource.getKey())) {
            C35165e.m139682s();
            return;
        }
        Map<String, String> analysisMap = resource.getAnalysisMap();
        if (analysisMap == null) {
            analysisMap = new HashMap<>();
        }
        analysisMap.put("cxanalyzetag", "hp");
        resource.setAnalysisMap(analysisMap);
    }

    /* renamed from: g */
    public final DownloadTask m88755g(Resource resource) {
        String str;
        String content = resource.getContent();
        if (!C26117w.m106867s(content)) {
            try {
                String strOptString = new JSONObject(content).optString("key");
                if (!TextUtils.isEmpty(strOptString)) {
                    String[] strArrSplit = strOptString.split("_");
                    if (strArrSplit.length > 1) {
                        str = strArrSplit[1];
                    } else {
                        str = strArrSplit[0];
                    }
                    return this.f82153a.m46450u(str);
                }
                return null;
            } catch (JSONException e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /* renamed from: h */
    public boolean m88756h(Resource resource) {
        if (Objects.equals(resource.getCataid(), "100000004")) {
            Object contents = resource.getContents();
            if (contents instanceof BookWeb) {
                return "epub".equalsIgnoreCase(((BookWeb) contents).getType());
            }
            return false;
        }
        return false;
    }
}
