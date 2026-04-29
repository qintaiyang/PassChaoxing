package com.chaoxing.monitor.api;

import ae.C0133a;
import android.text.TextUtils;
import android.util.Log;
import ax.C2815a;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.monitor.bean.MonitorUserEventData;
import com.chaoxing.monitor.utils.C23437d;
import com.chaoxing.monitor.utils.C23439f;
import com.chaoxing.xingyun.apm.bean.ApmCheckResponse;
import ie.C33960f;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.ResponseBody;
import p050bq.C3011a;
import p678j9.C35095f;
import p711k9.InterfaceC35290d;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.monitor.api.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23423a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.monitor.api.a$a */
    public class a implements InterfaceC39534f<Map<String, String>> {

        /* renamed from: a */
        public final /* synthetic */ Map f86696a;

        public a(final Map val$olduserEventDatasMap) {
            this.f86696a = val$olduserEventDatasMap;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<Map<String, String>> call, Throwable t11) {
            Log.i("ChaoxingMonitor", "上传用户行为接口请求失败");
            C23437d.m94071d(this.f86696a);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<Map<String, String>> call, C39533e0<Map<String, String>> response) {
            if (response.m160417g()) {
                Map<String, String> mapM160413a = response.m160413a();
                if (!mapM160413a.isEmpty() && mapM160413a.containsKey("type") && TextUtils.equals(mapM160413a.get("type"), "success")) {
                    Log.i("ChaoxingMonitor", "上传用户行为返回成功：" + mapM160413a);
                    return;
                }
                Log.i("ChaoxingMonitor", "上传用户行为返回失败：" + mapM160413a);
                C23437d.m94071d(this.f86696a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.monitor.api.a$b */
    public class b implements InterfaceC35290d<DataModel<String>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.monitor.api.a$b$a */
        public class a extends C2815a<Map<String, String>> {
            public a() {
            }
        }

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DataModel<String> mo19124b(ResponseBody body) throws IOException {
            return C23423a.m94033c((Map) C0133a.m638c(body.string(), new a().m2969g()));
        }
    }

    /* renamed from: a */
    public static InterfaceC39530d<DataModel<String>> m94031a(Map<String, String> params, String version) {
        return ((InterfaceC23424b) C35095f.m139223e(InterfaceC23424b.f86698a).m140463p(new b()).m140462o(InterfaceC23424b.class)).m94038c(params, version);
    }

    /* renamed from: b */
    public static synchronized void m94032b() {
        if (C33960f.m137136l(C3011a.f3257d)) {
            HashMap map = new HashMap();
            map.putAll(C23437d.m94072e());
            List<MonitorUserEventData> listM94068a = C23437d.m94068a(map);
            if (listM94068a != null && listM94068a.size() > 0) {
                ((InterfaceC23424b) C35095f.m139223e(InterfaceC23424b.f86698a).m140462o(InterfaceC23424b.class)).m94036a(C23437d.m94070c(listM94068a), C23439f.f86717c).mo160392i(new a(map));
            }
        }
    }

    /* renamed from: c */
    public static DataModel<String> m94033c(Map<String, String> map) {
        DataModel<String> dataModel = new DataModel<>();
        if (map != null) {
            boolean zEquals = TextUtils.equals(map.get("type"), "success");
            dataModel.setResult(zEquals ? 1 : 0);
            if (!zEquals) {
                for (String str : map.keySet()) {
                    if (!TextUtils.equals("type", str)) {
                        dataModel.setErrorMsg(String.format("[%s]%s", str, map.get(str)));
                    }
                }
            }
        }
        return dataModel;
    }

    /* renamed from: d */
    public static InterfaceC39530d<ApmCheckResponse> m94034d(Map<String, String> params, String version) {
        return ((InterfaceC23424b) C35095f.m139223e(InterfaceC23424b.f86698a).m140462o(InterfaceC23424b.class)).m94037b(params, version);
    }
}
