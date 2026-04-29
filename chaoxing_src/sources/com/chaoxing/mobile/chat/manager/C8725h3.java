package com.chaoxing.mobile.chat.manager;

import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.h3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8725h3 {

    /* renamed from: c */
    public static C8725h3 f28875c = new C8725h3();

    /* renamed from: a */
    public String f28876a;

    /* renamed from: b */
    public Map<String, Integer> f28877b = new HashMap();

    /* renamed from: d */
    public static C8725h3 m33459d() {
        return f28875c;
    }

    /* renamed from: b */
    public void m33461b() {
        this.f28877b.clear();
    }

    /* renamed from: c */
    public String m33462c() {
        return this.f28876a;
    }

    /* renamed from: e */
    public int m33463e(String cid) {
        int iIntValue = this.f28877b.containsKey(cid) ? this.f28877b.get(cid).intValue() : -1;
        C6335d.m22919d().mo22909i("NoteUploadingManager", "------getStatus-----cid-----" + cid + "-------status===" + iIntValue);
        return iIntValue;
    }

    /* renamed from: g */
    public void m33465g(String currentCid) {
        this.f28876a = currentCid;
    }

    /* renamed from: a */
    public void m33460a(String cid, int status) {
        C6335d.m22919d().mo22909i("NoteUploadingManager", "--------addCid--------cid-----" + cid + "-------status===" + status);
        this.f28876a = cid;
        if (TextUtils.isEmpty(cid)) {
            return;
        }
        this.f28877b.put(cid, Integer.valueOf(status));
    }

    /* renamed from: f */
    public void m33464f(String cid) {
        C6335d.m22919d().mo22909i("NoteUploadingManager", "------romoveCid------cid-----" + cid);
        if (TextUtils.equals(cid, this.f28876a)) {
            this.f28876a = "";
        }
        if (!TextUtils.isEmpty(cid) && this.f28877b.containsKey(cid)) {
            this.f28877b.remove(cid);
        }
    }
}
