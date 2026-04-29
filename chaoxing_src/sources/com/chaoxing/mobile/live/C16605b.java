package com.chaoxing.mobile.live;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import com.chaoxing.mobile.chat.util.C10005b;
import com.fanzhou.C25727R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class C16605b {

    /* renamed from: a */
    public static final String f59300a = "[太棒啦]";

    /* renamed from: b */
    public static final String f59301b = "[轻踩一下]";

    /* renamed from: c */
    public static final String f59302c = "[一般一般]";

    /* renamed from: d */
    public static final String f59303d = "[有些困惑]";

    /* renamed from: e */
    public static final Map<String, Integer> f59304e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.b$b */
    public static final class b {

        /* renamed from: a */
        public final String f59305a;

        /* renamed from: b */
        public final int f59306b;

        public b(String info, int id2) {
            this.f59305a = info;
            this.f59306b = id2;
        }

        /* renamed from: a */
        public int m64569a() {
            return this.f59306b;
        }

        /* renamed from: b */
        public String m64570b() {
            return this.f59305a;
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap(4);
        linkedHashMap.put(f59300a, Integer.valueOf(C25727R.drawable.chaoxing_live_bigemoji_1));
        linkedHashMap.put(f59301b, Integer.valueOf(C25727R.drawable.chaoxing_live_bigemoji_2));
        linkedHashMap.put(f59302c, Integer.valueOf(C25727R.drawable.chaoxing_live_bigemoji_3));
        linkedHashMap.put(f59303d, Integer.valueOf(C25727R.drawable.chaoxing_live_bigemoji_4));
        f59304e = Collections.unmodifiableMap(linkedHashMap);
    }

    /* renamed from: a */
    public static int m64564a(String key) {
        return f59304e.get(key).intValue();
    }

    /* renamed from: b */
    public static List<Integer> m64565b() {
        Collection<Integer> collectionValues = f59304e.values();
        ArrayList arrayList = new ArrayList(collectionValues.size());
        arrayList.addAll(collectionValues);
        return arrayList;
    }

    /* renamed from: c */
    public static List<b> m64566c() {
        Map<String, Integer> map = f59304e;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            arrayList.add(new b(entry.getKey(), entry.getValue().intValue()));
        }
        return arrayList;
    }

    /* renamed from: d */
    public static Spannable m64567d(Context context, String key) throws Resources.NotFoundException {
        if (context == null) {
            throw new NullPointerException("context is null");
        }
        SpannableString spannableString = new SpannableString(key);
        Drawable drawable = context.getResources().getDrawable(m64564a(key));
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        spannableString.setSpan(new C10005b(drawable, 0), 0, key.length(), 17);
        return spannableString;
    }

    /* renamed from: e */
    public static boolean m64568e(String key) {
        return f59304e.containsKey(key);
    }
}
