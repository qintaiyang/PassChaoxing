package com.chaoxing.mobile.study.home.mainpage.view.banner;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage.view.banner.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22327a {

    /* renamed from: a */
    public static final int f82328a = 10000;

    /* renamed from: a */
    public static int m88929a(int pageSize) {
        return 5000 - (5000 % pageSize);
    }

    /* renamed from: b */
    public static int m88930b(int position, int pageSize) {
        if (pageSize == 0) {
            return 0;
        }
        return (position + pageSize) % pageSize;
    }
}
