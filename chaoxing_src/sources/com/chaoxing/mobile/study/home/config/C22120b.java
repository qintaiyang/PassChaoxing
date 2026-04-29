package com.chaoxing.mobile.study.home.config;

import androidx.lifecycle.LiveData;
import ax.C2815a;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.study.home.config.bean.BannerBean;
import com.chaoxing.mobile.study.home.config.bean.MicroConfig;
import com.chaoxing.mobile.study.home.config.bean.RecommendAdsData;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import java.io.IOException;
import java.util.List;
import okhttp3.ResponseBody;
import om.InterfaceC38256a;
import org.json.JSONObject;
import p1063wv.C41243d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.config.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22120b {

    /* renamed from: a */
    public static volatile C22120b f81591a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.config.b$a */
    public class a extends AbstractC33340c<RecommendAdsData> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public RecommendAdsData mo879a(ResponseBody responseBody) throws IOException {
            return C22120b.m88106f(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.config.b$b */
    public class b extends C2815a<RecommendAdsData> {
    }

    /* renamed from: c */
    public static C22120b m88105c() {
        if (f81591a == null) {
            synchronized (C22120b.class) {
                try {
                    if (f81591a == null) {
                        f81591a = new C22120b();
                    }
                } finally {
                }
            }
        }
        return f81591a;
    }

    /* renamed from: b */
    public LiveData<C32518b<DataModel<List<BannerBean>>>> m88107b() {
        return ((InterfaceC38256a) C32535s.m132434f(InterfaceC38256a.f141168a).m160426g(InterfaceC38256a.class)).m157959f("client");
    }

    /* renamed from: d */
    public void m88108d(String fid, InterfaceC39534f<DataModel<MicroConfig>> callback) {
        ((InterfaceC38256a) C32535s.m132434f(InterfaceC38256a.f141171d).m160426g(InterfaceC38256a.class)).m157949C(fid).mo160392i(callback);
    }

    /* renamed from: e */
    public LiveData<C32518b<RecommendAdsData>> m88109e() {
        return ((InterfaceC38256a) new C33346i().m135176k(new a()).m135169d(C32535s.a.f125887b, InterfaceC38256a.f141168a).m160426g(InterfaceC38256a.class)).m157964k();
    }

    /* renamed from: f */
    public static RecommendAdsData m88106f(String ss2) {
        if (C26117w.m106865q(ss2)) {
            return null;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(ss2).optJSONObject("msg");
            if (jSONObjectOptJSONObject != null) {
                return (RecommendAdsData) C41243d.m166798a().m107936s(jSONObjectOptJSONObject.toString(), new b().m2969g());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return null;
    }
}
