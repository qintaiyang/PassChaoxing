package com.chaoxing.mobile.robot.p247ui;

import android.util.SparseArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.robot.ui.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class C21817i {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.ui.i$a */
    public static final class a {

        /* renamed from: a */
        public static final String f80406a = "QUIT_POETRY";

        /* renamed from: b */
        public static final String f80407b = "INPUT_POETRY";
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.ui.i$b */
    public static final class b {

        /* renamed from: a */
        public static final String f80408a = "text";

        /* renamed from: b */
        public static final String f80409b = "nounCard";
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.ui.i$c */
    public static final class c {

        /* renamed from: a */
        public static final String f80410a = "event";

        /* renamed from: b */
        public static final String f80411b = "text";

        /* renamed from: c */
        public static final String f80412c = "SCREENINGOPEN";

        /* renamed from: d */
        public static final String f80413d = "SCREENINGClOSE";
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.ui.i$d */
    public static final class d {

        /* renamed from: a */
        public static final int f80414a = 0;

        /* renamed from: b */
        public static final int f80415b = 1;

        /* renamed from: c */
        public static final int f80416c = 2;

        /* renamed from: d */
        public static final int f80417d = 3;

        /* renamed from: e */
        public static final int f80418e = 4;

        /* renamed from: f */
        public static final int f80419f = 5;

        /* renamed from: g */
        public static final int f80420g = 6;

        /* renamed from: h */
        public static final int f80421h = 7;

        /* renamed from: i */
        public static final int f80422i = 8;

        /* renamed from: j */
        public static final int f80423j = 9;

        /* renamed from: k */
        public static final SparseArray<String> f80424k;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(10);
            f80424k = sparseArray;
            sparseArray.put(0, "robot_eye.json");
            sparseArray.put(1, "robot_sad.json");
            sparseArray.put(2, "robot_doubt.json");
            sparseArray.put(3, "robot_encourage.json");
            sparseArray.put(4, "robot_helpless.json");
            sparseArray.put(5, "robot_smile.json");
            sparseArray.put(6, "robot_proud.json");
            sparseArray.put(7, "robot_naughty.json");
            sparseArray.put(8, "robot_shy.json");
            sparseArray.put(9, "robot_porn.json");
        }

        /* renamed from: a */
        public static String m86261a(int emojiType) {
            SparseArray<String> sparseArray = f80424k;
            return sparseArray.indexOfKey(emojiType) < 0 ? sparseArray.get(0) : sparseArray.get(emojiType);
        }
    }

    public C21817i() {
        throw new UnsupportedOperationException();
    }
}
