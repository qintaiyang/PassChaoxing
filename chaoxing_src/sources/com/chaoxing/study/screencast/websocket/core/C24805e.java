package com.chaoxing.study.screencast.websocket.core;

import java.util.TreeMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.screencast.websocket.core.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24805e {

    /* renamed from: a */
    public int f94356a;

    /* renamed from: b */
    public String f94357b;

    /* renamed from: c */
    public TreeMap<String, String> f94358c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.websocket.core.e$a */
    public static class a {

        /* renamed from: a */
        public static final int f94359a = 0;

        /* renamed from: b */
        public static final int f94360b = 1;

        /* renamed from: c */
        public static final int f94361c = 2;

        /* renamed from: d */
        public static final int f94362d = 3;
    }

    public C24805e(int i11, String str) {
        this.f94356a = i11;
        this.f94357b = str;
    }

    /* renamed from: a */
    public static C24805e m101444a() {
        return new C24805e(3, null);
    }

    /* renamed from: b */
    public static C24805e m101445b() {
        return new C24805e(2, null, null);
    }

    /* renamed from: c */
    public static C24805e m101446c(TreeMap<String, String> treeMap) {
        return new C24805e(2, treeMap, null);
    }

    /* renamed from: d */
    public static C24805e m101447d() {
        return new C24805e(1, null);
    }

    /* renamed from: e */
    public static C24805e m101448e() {
        return new C24805e(0, null);
    }

    /* renamed from: f */
    public static C24805e m101449f(String str) {
        return new C24805e(0, str);
    }

    /* renamed from: g */
    public String m101450g() {
        return this.f94357b;
    }

    /* renamed from: h */
    public TreeMap<String, String> m101451h() {
        return this.f94358c;
    }

    /* renamed from: i */
    public boolean m101452i() {
        return this.f94356a == 3;
    }

    /* renamed from: j */
    public boolean m101453j() {
        return this.f94356a == 2;
    }

    /* renamed from: k */
    public boolean m101454k() {
        return this.f94356a == 1;
    }

    /* renamed from: l */
    public boolean m101455l() {
        return this.f94356a == 0;
    }

    public C24805e(int i11, TreeMap<String, String> treeMap, String str) {
        this.f94356a = i11;
        this.f94358c = treeMap;
        this.f94357b = str;
    }
}
