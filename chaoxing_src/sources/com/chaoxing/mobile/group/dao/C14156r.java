package com.chaoxing.mobile.group.dao;

import android.provider.BaseColumns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.dao.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14156r {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.dao.r$a */
    public static final class a implements BaseColumns {

        /* renamed from: a */
        public static final String f48600a = "tb_topic_reply_order";

        /* renamed from: b */
        public static final String f48601b = "id";

        /* renamed from: c */
        public static final String f48602c = "type";

        /* renamed from: d */
        public static final String f48603d = "orders";

        /* renamed from: e */
        public static final String[] f48604e = {"_id", "id", "type", f48603d};
    }

    /* renamed from: a */
    public static final String m54564a() {
        return "CREATE TABLE tb_topic_reply_order (_id INTEGER PRIMARY KEY AUTOINCREMENT, id INTEGER, type INTEGER, orders INTEGER)";
    }
}
