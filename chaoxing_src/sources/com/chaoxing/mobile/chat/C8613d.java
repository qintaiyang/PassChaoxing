package com.chaoxing.mobile.chat;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tg.C40282a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8613d extends C40282a {

    /* renamed from: e */
    public static final String f28173e = "ChatSharedPreferences";

    /* renamed from: k */
    public static String m32500k(List<String> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append(",");
        }
        return sb2.deleteCharAt(sb2.length() - 1).toString();
    }

    /* renamed from: m */
    public static List<String> m32502m(String strs) {
        String[] strArrSplit = strs.split(",");
        ArrayList arrayList = new ArrayList();
        for (String str : strArrSplit) {
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* renamed from: j */
    public static List<String> m32499j(Context context, String hxId) {
        C6335d.m22919d().m23008u().mo22909i(f28173e, hxId + "getGroupsOfNotificationDisabledNew...");
        return m32502m(C40282a.m163629f(context, "GroupsOfNotificationDisabledNew" + hxId, ""));
    }

    /* renamed from: l */
    public static void m32501l(Context context, List<String> list, String hxId) {
        C6335d.m22919d().m23008u().mo22909i(f28173e, hxId + "setGroupsOfNotificationDisabledNew..." + list);
        C40282a.m163632i(context, "GroupsOfNotificationDisabledNew" + hxId, m32500k(list));
    }
}
