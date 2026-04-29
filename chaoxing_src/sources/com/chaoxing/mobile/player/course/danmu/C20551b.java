package com.chaoxing.mobile.player.course.danmu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.util.C10005b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.course.danmu.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class C20551b {

    /* renamed from: a */
    public static final String f75600a = "@赞同@";

    /* renamed from: b */
    public static final String f75601b = "@不赞同@";

    /* renamed from: c */
    public static final String f75602c = "@感动@";

    /* renamed from: d */
    public static final String f75603d = "@听不懂@";

    /* renamed from: e */
    public static final String f75604e = "@讲得好@";

    /* renamed from: f */
    public static final String f75605f = "@鼓掌@";

    /* renamed from: g */
    public static final String f75606g = "@有趣@";

    /* renamed from: h */
    public static final String f75607h = "@好难@";

    /* renamed from: i */
    public static final Map<String, Integer> f75608i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.danmu.b$b */
    public static final class b {

        /* renamed from: a */
        public final String f75609a;

        /* renamed from: b */
        public final int f75610b;

        public b(String info, int id2) {
            this.f75609a = info;
            this.f75610b = id2;
        }

        /* renamed from: a */
        public int m81373a() {
            return this.f75610b;
        }

        /* renamed from: b */
        public String m81374b() {
            return this.f75609a;
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap(4);
        linkedHashMap.put(f75600a, Integer.valueOf(C8207R.drawable.chaoxing_course_bigemoji_1));
        linkedHashMap.put(f75601b, Integer.valueOf(C8207R.drawable.chaoxing_course_bigemoji_2));
        linkedHashMap.put(f75602c, Integer.valueOf(C8207R.drawable.chaoxing_course_bigemoji_3));
        linkedHashMap.put(f75603d, Integer.valueOf(C8207R.drawable.chaoxing_course_bigemoji_4));
        linkedHashMap.put(f75604e, Integer.valueOf(C8207R.drawable.chaoxing_course_bigemoji_5));
        linkedHashMap.put(f75605f, Integer.valueOf(C8207R.drawable.chaoxing_course_bigemoji_6));
        linkedHashMap.put(f75606g, Integer.valueOf(C8207R.drawable.chaoxing_course_bigemoji_7));
        linkedHashMap.put(f75607h, Integer.valueOf(C8207R.drawable.chaoxing_course_bigemoji_8));
        f75608i = Collections.unmodifiableMap(linkedHashMap);
    }

    /* renamed from: a */
    public static int m81368a(String key) {
        return f75608i.get(key).intValue();
    }

    /* renamed from: b */
    public static List<Integer> m81369b() {
        Collection<Integer> collectionValues = f75608i.values();
        ArrayList arrayList = new ArrayList(collectionValues.size());
        arrayList.addAll(collectionValues);
        return arrayList;
    }

    /* renamed from: c */
    public static List<b> m81370c() {
        Map<String, Integer> map = f75608i;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            arrayList.add(new b(entry.getKey(), entry.getValue().intValue()));
        }
        return arrayList;
    }

    /* renamed from: d */
    public static Spannable m81371d(Context context, String key) throws Resources.NotFoundException {
        if (context == null) {
            throw new NullPointerException("context is null");
        }
        SpannableString spannableString = new SpannableString(key);
        Drawable drawable = context.getResources().getDrawable(m81368a(key));
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        spannableString.setSpan(new C10005b(drawable, 0), 0, key.length(), 17);
        return spannableString;
    }

    /* renamed from: e */
    public static boolean m81372e(String key) {
        return f75608i.containsKey(key);
    }
}
