package p969tu;

import ae.C0133a;
import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.xingyun.apm.bean.ApmNetData;
import com.chaoxing.xingyun.apm.bean.DevData;
import com.chaoxing.xingyun.apm.bean.MetricsData;
import com.chaoxing.xingyun.apm.bean.NetData;
import com.chaoxing.xingyun.apm.monitor.performance.C25190a;
import com.chaoxing.xingyun.apm.recorder.C25191a;
import com.chaoxing.xingyun.apm.storage.model.NetModel;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tu.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40354a implements InterfaceC40357d<ApmNetData> {

    /* renamed from: b */
    public static final int f147107b = 1024;

    /* renamed from: a */
    public final List<String> f147108a = new ArrayList();

    @Override // p969tu.InterfaceC40357d
    /* renamed from: a */
    public void mo163946a(Context appContext) {
        if (this.f147108a.isEmpty()) {
            return;
        }
        C25191a.m102879d(appContext, this.f147108a, 0);
    }

    @Override // p969tu.InterfaceC40357d
    /* renamed from: c */
    public void mo163948c(Context appContext) {
        if (this.f147108a.isEmpty()) {
            return;
        }
        C25191a.m102878c(appContext, this.f147108a);
    }

    @Override // p969tu.InterfaceC40357d
    /* renamed from: d */
    public void mo163949d(Context appContext) {
        if (this.f147108a.isEmpty()) {
            return;
        }
        C25191a.m102884i(appContext, this.f147108a, 1);
    }

    /* renamed from: e */
    public final List<Object> m163950e(DevData devData) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(devData.getDid());
        arrayList.add(Integer.valueOf(devData.getAid()));
        arrayList.add(devData.getDm());
        arrayList.add(devData.getOs());
        arrayList.add(Integer.valueOf(devData.getIsRoot()));
        return arrayList;
    }

    /* renamed from: g */
    public final List<Object> m163952g(MetricsData metricsData) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(metricsData.getM());
        arrayList.add(metricsData.getFs());
        arrayList.add(metricsData.getCpu());
        return arrayList;
    }

    @Override // p969tu.InterfaceC40357d
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public ApmNetData mo163947b(Context appContext) {
        this.f147108a.clear();
        try {
            List<NetModel> listM102883h = C25191a.m102883h(appContext, 1024);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (NetModel netModel : listM102883h) {
                List<Object> listM163951f = m163951f(netModel);
                if (listM163951f != null) {
                    arrayList.add(listM163951f);
                    this.f147108a.add(netModel.getRecordId());
                } else {
                    arrayList2.add(netModel.getRecordId());
                }
            }
            if (!arrayList2.isEmpty()) {
                C25191a.m102881f(appContext, arrayList2);
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            List<Object> listM163950e = m163950e(C25190a.m102869a().m102870b(appContext));
            List<Object> listM163952g = m163952g(C25190a.m102869a().m102871c());
            ApmNetData apmNetData = new ApmNetData();
            apmNetData.setType("networkPerfMetrics");
            apmNetData.setDev(listM163950e);
            apmNetData.setMetrics(listM163952g);
            apmNetData.setActions(arrayList);
            return apmNetData;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    public final List<Object> m163951f(NetModel netModel) {
        if (TextUtils.isEmpty(netModel.getData())) {
            return null;
        }
        try {
            NetData netData = (NetData) C0133a.m637b(netModel.getData(), NetData.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(netData.getUrl());
            arrayList.add(Long.valueOf(netData.getVisit_time()));
            arrayList.add(Integer.valueOf(netData.getRequest_method()));
            arrayList.add(Integer.valueOf(netData.getCode()));
            arrayList.add(Long.valueOf(netData.getResponse_time()));
            arrayList.add(Long.valueOf(netData.getClient_time()));
            arrayList.add(Long.valueOf(netData.getDns_time()));
            arrayList.add(Long.valueOf(netData.getTcp_time()));
            arrayList.add(Long.valueOf(netData.getSsl_time()));
            arrayList.add(Long.valueOf(netData.getFp_time()));
            arrayList.add(Long.valueOf(netData.getRb()));
            arrayList.add(netData.getHead());
            return arrayList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
