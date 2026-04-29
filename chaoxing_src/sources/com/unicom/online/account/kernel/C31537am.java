package com.unicom.online.account.kernel;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.unicom.online.account.kernel.am */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31537am {
    /* renamed from: a */
    public static String m127415a(Context context, String str) {
        try {
            return context.getSharedPreferences("cu_auth", 0).getString(str, "");
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
            return "";
        }
    }

    /* renamed from: a */
    public static void m127416a(Context context, String str, List<C31542d> list) {
        if (list.size() == 0) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i11 = 0; i11 < list.size(); i11++) {
                C31542d c31542d = list.get(i11);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("domain", c31542d.f121058a);
                jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, c31542d.f121059b);
                jSONObject.put("expire", c31542d.f121060c);
                jSONArray.put(jSONObject);
            }
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("cu_auth", 0).edit();
            editorEdit.putString(str, jSONArray.toString());
            editorEdit.apply();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public static List<C31542d> m127417b(Context context, String str) {
        try {
            String string = context.getSharedPreferences("cu_auth", 0).getString(str, null);
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = new JSONArray(string);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                C31542d c31542d = new C31542d();
                c31542d.f121058a = jSONObject.optString("domain");
                c31542d.f121059b = jSONObject.optString(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
                c31542d.f121060c = jSONObject.optLong("expire");
                arrayList.add(c31542d);
            }
            return arrayList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return new ArrayList();
        }
    }
}
