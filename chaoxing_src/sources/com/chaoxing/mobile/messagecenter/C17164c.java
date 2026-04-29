package com.chaoxing.mobile.messagecenter;

import android.provider.BaseColumns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.messagecenter.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17164c {

    /* renamed from: a */
    public static final String f61323a = "db_message_center";

    /* renamed from: b */
    public static final int f61324b = 2;

    /* renamed from: c */
    public static final String f61325c = "tb_message_category";

    /* renamed from: d */
    public static final String f61326d = "tb_message_profile";

    /* renamed from: e */
    public static final String f61327e = "tb_message_body";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.messagecenter.c$a */
    public static final class a implements BaseColumns {

        /* renamed from: a */
        public static final String f61328a = "tb_message_body";

        /* renamed from: c */
        public static final String f61330c = "msg_id";

        /* renamed from: d */
        public static final String f61331d = "type_id";

        /* renamed from: e */
        public static final String f61332e = "body";

        /* renamed from: b */
        public static final String f61329b = "cate_id";

        /* renamed from: f */
        public static final String[] f61333f = {"_id", f61329b, "msg_id", "type_id", "body"};
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.messagecenter.c$b */
    public static final class b implements BaseColumns {

        /* renamed from: a */
        public static final String f61334a = "tb_message_category";

        /* renamed from: b */
        public static final String f61335b = "id";

        /* renamed from: c */
        public static final String f61336c = "name";

        /* renamed from: d */
        public static final String f61337d = "need_login";

        /* renamed from: e */
        public static final String f61338e = "unit_id";

        /* renamed from: f */
        public static final String[] f61339f = {"_id", "id", "name", f61337d, f61338e};
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.messagecenter.c$c */
    public static final class c implements BaseColumns {

        /* renamed from: a */
        public static final String f61340a = "tb_message_profile";

        /* renamed from: b */
        public static final String f61341b = "uid";

        /* renamed from: c */
        public static final String f61342c = "id";

        /* renamed from: d */
        public static final String f61343d = "cata_id";

        /* renamed from: e */
        public static final String f61344e = "type_id";

        /* renamed from: g */
        public static final String f61346g = "title";

        /* renamed from: h */
        public static final String f61347h = "sender";

        /* renamed from: j */
        public static final String f61349j = "send_time";

        /* renamed from: k */
        public static final String f61350k = "end_time";

        /* renamed from: l */
        public static final String f61351l = "update_time";

        /* renamed from: m */
        public static final String f61352m = "description";

        /* renamed from: n */
        public static final String f61353n = "body";

        /* renamed from: f */
        public static final String f61345f = "type_name";

        /* renamed from: i */
        public static final String f61348i = "sender_name";

        /* renamed from: o */
        public static final String f61354o = "logo_img";

        /* renamed from: p */
        public static final String f61355p = "invalid";

        /* renamed from: q */
        public static final String f61356q = "unread";

        /* renamed from: r */
        public static final String[] f61357r = {"_id", "id", "uid", "cata_id", "type_id", f61345f, "title", "sender", f61348i, "send_time", "end_time", "update_time", "description", "body", f61354o, f61355p, f61356q};
    }
}
