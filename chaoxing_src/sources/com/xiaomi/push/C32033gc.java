package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.service.C32172az;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.gc */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32033gc {
    /* renamed from: a */
    public static void m129840a(Context context, InterfaceC32035ge interfaceC32035ge, List<C32040gj> list) {
        HashMap<String, ArrayList<C32040gj>> mapM129838a = m129838a(context, list);
        if (mapM129838a != null && mapM129838a.size() != 0) {
            m129839a(context, interfaceC32035ge, mapM129838a);
            return;
        }
        AbstractC31818b.m128227a("TinyData TinyDataCacheUploader.uploadTinyData itemsUploading == null || itemsUploading.size() == 0  ts:" + System.currentTimeMillis());
    }

    /* renamed from: a */
    private static HashMap<String, ArrayList<C32040gj>> m129838a(Context context, List<C32040gj> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        HashMap<String, ArrayList<C32040gj>> map = new HashMap<>();
        for (C32040gj c32040gj : list) {
            m129841a(context, c32040gj);
            ArrayList<C32040gj> arrayList = map.get(c32040gj.m129878c());
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map.put(c32040gj.m129878c(), arrayList);
            }
            arrayList.add(c32040gj);
        }
        return map;
    }

    /* renamed from: a */
    private static void m129841a(Context context, C32040gj c32040gj) {
        if (c32040gj.f122964a) {
            c32040gj.m129862a("push_sdk_channel");
        }
        if (TextUtils.isEmpty(c32040gj.m129882d())) {
            c32040gj.m129887f(C32172az.m130922a());
        }
        c32040gj.m129872b(System.currentTimeMillis());
        if (TextUtils.isEmpty(c32040gj.m129885e())) {
            c32040gj.m129884e(context.getPackageName());
        }
        if (TextUtils.isEmpty(c32040gj.m129878c())) {
            c32040gj.m129884e(c32040gj.m129885e());
        }
    }

    /* renamed from: a */
    private static void m129839a(Context context, InterfaceC32035ge interfaceC32035ge, HashMap<String, ArrayList<C32040gj>> map) {
        for (Map.Entry<String, ArrayList<C32040gj>> entry : map.entrySet()) {
            try {
                ArrayList<C32040gj> value = entry.getValue();
                if (value != null && value.size() != 0) {
                    interfaceC32035ge.mo129847a(value, value.get(0).m129885e(), entry.getKey());
                }
            } catch (Exception unused) {
            }
        }
    }
}
