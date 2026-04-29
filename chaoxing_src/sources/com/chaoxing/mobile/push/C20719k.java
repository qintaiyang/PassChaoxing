package com.chaoxing.mobile.push;

import android.text.TextUtils;
import java.util.LinkedList;
import java.util.Queue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.push.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20719k {

    /* renamed from: b */
    public static C20719k f76078b = null;

    /* renamed from: c */
    public static final int f76079c = 2;

    /* renamed from: a */
    public Queue<String> f76080a = new LinkedList();

    /* renamed from: c */
    public static C20719k m81935c() {
        if (f76078b == null) {
            f76078b = new C20719k();
        }
        return f76078b;
    }

    /* renamed from: a */
    public boolean m81936a(String pushContent) {
        if (this.f76080a.contains(pushContent) || TextUtils.isEmpty(pushContent)) {
            return true;
        }
        this.f76080a.add(pushContent);
        if (this.f76080a.size() <= 2) {
            return false;
        }
        this.f76080a.remove();
        return false;
    }

    /* renamed from: b */
    public boolean m81937b(String id2) {
        if (TextUtils.isEmpty(id2) || this.f76080a.contains(id2) || TextUtils.isEmpty(id2)) {
            return true;
        }
        this.f76080a.add(id2);
        if (this.f76080a.size() > 2) {
            this.f76080a.remove();
            return false;
        }
        return false;
    }
}
