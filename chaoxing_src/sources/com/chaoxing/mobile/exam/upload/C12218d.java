package com.chaoxing.mobile.exam.upload;

import com.chaoxing.mobile.webapp.bean.CollectData;
import ie.C33964j;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.exam.upload.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12218d {
    /* renamed from: a */
    public static String m47179a(CollectData collectData) {
        StringBuilder sb2 = new StringBuilder("collect_data_");
        sb2.append(collectData.getLocalPath() + "_");
        return C33964j.m137169c(sb2.toString());
    }

    /* renamed from: b */
    public static String m47180b(List<CollectData> list) {
        StringBuilder sb2 = new StringBuilder("collect_data_");
        for (int i11 = 0; i11 < list.size(); i11++) {
            CollectData collectData = list.get(i11);
            if (i11 == list.size() - 1) {
                sb2.append(collectData.getLocalPath());
            } else {
                sb2.append(collectData.getLocalPath() + "_");
            }
        }
        return C33964j.m137169c(sb2.toString());
    }
}
