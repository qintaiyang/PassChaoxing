package com.fanzhou.document;

import com.chaoxing.mobile.rss.p248ui.NewRssArticleFragment;
import java.util.HashMap;
import java.util.Map;
import sv.C40097a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.document.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25821c {

    /* renamed from: a */
    public static final String[] f98816a = {"localapp", "jour", "np", "video", "audio", NewRssArticleFragment.f80521Q, "fzbook", "dxbook", C40097a.c.f146144f, "opds", "webapp", "mybook", "myJour", "mynp", "erya", "app", "srss", "urss"};

    /* renamed from: b */
    public static final int f98817b = 0;

    /* renamed from: c */
    public static final int f98818c = 1;

    /* renamed from: d */
    public static final int f98819d = 2;

    /* renamed from: e */
    public static final int f98820e = 3;

    /* renamed from: f */
    public static final int f98821f = 4;

    /* renamed from: g */
    public static final int f98822g = 5;

    /* renamed from: h */
    public static final int f98823h = 6;

    /* renamed from: i */
    public static final int f98824i = 7;

    /* renamed from: j */
    public static final int f98825j = 8;

    /* renamed from: k */
    public static final int f98826k = 9;

    /* renamed from: l */
    public static final int f98827l = 10;

    /* renamed from: m */
    public static final int f98828m = 11;

    /* renamed from: n */
    public static final int f98829n = 12;

    /* renamed from: o */
    public static final int f98830o = 13;

    /* renamed from: p */
    public static final int f98831p = 14;

    /* renamed from: q */
    public static final int f98832q = 15;

    /* renamed from: r */
    public static final int f98833r = 16;

    /* renamed from: s */
    public static final int f98834s = 17;

    /* renamed from: t */
    public static final Map<Integer, String> f98835t;

    /* renamed from: u */
    public static final int f98836u = 101;

    /* renamed from: v */
    public static final int f98837v = 102;

    /* renamed from: a */
    public static int m105404a(String typeStr) {
        if (typeStr != null && !typeStr.equals("")) {
            int i11 = 0;
            while (true) {
                String[] strArr = f98816a;
                if (i11 >= strArr.length) {
                    for (Map.Entry<Integer, String> entry : f98835t.entrySet()) {
                        if (typeStr.equals(entry.getValue())) {
                            return entry.getKey().intValue();
                        }
                    }
                } else {
                    if (typeStr.equals(strArr[i11])) {
                        return i11;
                    }
                    i11++;
                }
            }
        }
        return 0;
    }

    static {
        HashMap map = new HashMap();
        f98835t = map;
        map.put(101, "hdgg");
        map.put(102, "xljz");
    }

    /* renamed from: b */
    public static String m105405b(int type) {
        if (type < 0) {
            return "";
        }
        String[] strArr = f98816a;
        return type < strArr.length ? strArr[type] : f98835t.get(Integer.valueOf(type));
    }
}
