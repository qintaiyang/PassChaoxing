package com.xiaomi.push.service;

import android.content.SharedPreferences;
import com.xiaomi.push.C31897bb;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32212y {

    /* renamed from: a */
    private static Object f124239a = new Object();

    /* renamed from: a */
    private static Map<String, Queue<String>> f124240a = new HashMap();

    /* renamed from: a */
    public static boolean m131235a(XMPushService xMPushService, String str, String str2) {
        synchronized (f124239a) {
            try {
                SharedPreferences sharedPreferences = xMPushService.getSharedPreferences("push_message_ids", 0);
                Queue<String> queue = f124240a.get(str);
                if (queue == null) {
                    String[] strArrSplit = sharedPreferences.getString(str, "").split(",");
                    LinkedList linkedList = new LinkedList();
                    for (String str3 : strArrSplit) {
                        linkedList.add(str3);
                    }
                    f124240a.put(str, linkedList);
                    queue = linkedList;
                }
                if (queue.contains(str2)) {
                    return true;
                }
                queue.add(str2);
                if (queue.size() > 25) {
                    queue.poll();
                }
                String strM128762a = C31897bb.m128762a(queue, ",");
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(str, strM128762a);
                editorEdit.commit();
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
