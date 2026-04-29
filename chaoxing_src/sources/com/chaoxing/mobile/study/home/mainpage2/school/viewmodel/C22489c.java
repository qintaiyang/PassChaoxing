package com.chaoxing.mobile.study.home.mainpage2.school.viewmodel;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import ax.C2815a;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.config.bean.BannerBean;
import com.chaoxing.mobile.study.home.mainpage2.school.bean.SchoolData;
import java.util.ArrayList;
import java.util.List;
import okhttp3.ResponseBody;
import om.InterfaceC38256a;
import p678j9.C35095f;
import p678j9.C35109t;
import p711k9.InterfaceC35290d;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage2.school.viewmodel.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22489c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.school.viewmodel.c$a */
    public class a extends C2815a<DataModel<SchoolData>> {
    }

    /* renamed from: b */
    public static LiveData<C35109t<DataModel<List<BannerBean>>>> m89797b() {
        return ((InterfaceC38256a) C35095f.m139223e(InterfaceC38256a.f141168a).m140462o(InterfaceC38256a.class)).m157979z();
    }

    /* renamed from: c */
    public static LiveData<C35109t<DataModel<SchoolData>>> m89798c() {
        return ((InterfaceC38256a) C35095f.m139223e("https://apps.chaoxing.com/").m140463p(new InterfaceC35290d() { // from class: com.chaoxing.mobile.study.home.mainpage2.school.viewmodel.b
            @Override // retrofit2.InterfaceC39540i
            /* renamed from: b */
            public final Object mo19124b(ResponseBody responseBody) {
                return C22489c.m89799d(responseBody.string());
            }
        }).m140462o(InterfaceC38256a.class)).m157962i();
    }

    /* renamed from: d */
    public static DataModel<SchoolData> m89799d(String json) {
        DataModel<SchoolData> dataModel = (DataModel) C40262a.m163449b(json, new a().m2969g());
        if (dataModel.getResult() == 1 && dataModel.getData() != null && dataModel.getData().getList() != null) {
            SchoolData data = dataModel.getData();
            for (Resource resource : dataModel.getData().getList()) {
                if (!TextUtils.isEmpty(resource.getPid())) {
                    List<Resource> arrayList = data.getResMap().get(resource.getPid());
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        data.getResMap().put(resource.getPid(), arrayList);
                    }
                    arrayList.add(resource);
                }
            }
        }
        return dataModel;
    }
}
