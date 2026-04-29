package com.xiaomi.push;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ci */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31931ci {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.ci$a */
    public static class a extends AbstractC31930ch {
        public a() {
            super(1);
        }

        @Override // com.xiaomi.push.AbstractC31930ch
        /* renamed from: a */
        public String mo128981a(Context context, String str, List<InterfaceC31888at> list) {
            if (list == null) {
                return C31889au.m128671a(context, new URL(str));
            }
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            for (InterfaceC31888at interfaceC31888at : list) {
                builderBuildUpon.appendQueryParameter(interfaceC31888at.mo128658a(), interfaceC31888at.mo128659b());
            }
            return C31889au.m128671a(context, new URL(builderBuildUpon.toString()));
        }
    }

    /* renamed from: a */
    public static String m128988a(Context context, String str, List<InterfaceC31888at> list) {
        return m128989a(context, str, list, new a(), true);
    }

    /* renamed from: a */
    public static String m128989a(Context context, String str, List<InterfaceC31888at> list, AbstractC31930ch abstractC31930ch, boolean z11) throws NumberFormatException {
        String str2;
        C31925cc c31925ccM128957a;
        IOException iOException;
        String str3;
        String str4;
        if (!C31889au.m128680a(context)) {
            return null;
        }
        try {
            ArrayList<String> arrayList = new ArrayList<>();
            if (z11) {
                c31925ccM128957a = C31929cg.m128947a().m128957a(str);
                if (c31925ccM128957a != null) {
                    arrayList = c31925ccM128957a.m128916a(str);
                }
            } else {
                c31925ccM128957a = null;
            }
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
            Iterator<String> it = arrayList.iterator();
            String str5 = null;
            while (it.hasNext()) {
                String next = it.next();
                ArrayList arrayList2 = list != null ? new ArrayList(list) : null;
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                } catch (IOException e11) {
                    str2 = null;
                    iOException = e11;
                    str3 = str5;
                }
                if (!abstractC31930ch.m128982a(context, next, (List<InterfaceC31888at>) arrayList2)) {
                    return str5;
                }
                String strMo128981a = abstractC31930ch.mo128981a(context, next, (List<InterfaceC31888at>) arrayList2);
                try {
                } catch (IOException e12) {
                    e = e12;
                    str3 = strMo128981a;
                    str2 = null;
                }
                if (!TextUtils.isEmpty(strMo128981a)) {
                    if (c31925ccM128957a != null) {
                        try {
                            str2 = null;
                            str4 = next;
                            c31925ccM128957a = c31925ccM128957a;
                            c31925ccM128957a.m128924a(str4, System.currentTimeMillis() - jCurrentTimeMillis, m128985a(abstractC31930ch, next, arrayList2, strMo128981a));
                        } catch (IOException e13) {
                            e = e13;
                            str2 = null;
                        }
                    }
                    return strMo128981a;
                }
                str4 = next;
                str2 = null;
                if (c31925ccM128957a != null) {
                    try {
                        str3 = strMo128981a;
                        try {
                            c31925ccM128957a.m128925a(str4, System.currentTimeMillis() - jCurrentTimeMillis, m128985a(abstractC31930ch, str4, arrayList2, strMo128981a), null);
                        } catch (IOException e14) {
                            e = e14;
                            next = str4;
                        }
                    } catch (IOException e15) {
                        e = e15;
                        next = str4;
                    }
                } else {
                    str3 = strMo128981a;
                }
                str5 = str3;
                e = e15;
                next = str4;
                str3 = strMo128981a;
                iOException = e;
                if (c31925ccM128957a != null) {
                    try {
                        c31925ccM128957a.m128925a(next, System.currentTimeMillis() - jCurrentTimeMillis, m128985a(abstractC31930ch, next, arrayList2, str3), iOException);
                    } catch (MalformedURLException e16) {
                        e = e16;
                        e.printStackTrace();
                        return str2;
                    }
                }
                iOException.printStackTrace();
                str5 = str3;
            }
            return str5;
        } catch (MalformedURLException e17) {
            e = e17;
            str2 = null;
        }
    }

    /* renamed from: a */
    private static int m128985a(AbstractC31930ch abstractC31930ch, String str, List<InterfaceC31888at> list, String str2) {
        if (abstractC31930ch.m128980a() == 1) {
            return m128983a(str.length(), m128986a(str2));
        }
        if (abstractC31930ch.m128980a() != 2) {
            return -1;
        }
        return m128984a(str.length(), m128987a(list), m128986a(str2));
    }

    /* renamed from: a */
    public static int m128987a(List<InterfaceC31888at> list) {
        int length = 0;
        for (InterfaceC31888at interfaceC31888at : list) {
            if (!TextUtils.isEmpty(interfaceC31888at.mo128658a())) {
                length += interfaceC31888at.mo128658a().length();
            }
            if (!TextUtils.isEmpty(interfaceC31888at.mo128659b())) {
                length += interfaceC31888at.mo128659b().length();
            }
        }
        return length * 2;
    }

    /* renamed from: a */
    public static int m128986a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return 0;
        }
    }

    /* renamed from: a */
    public static int m128983a(int i11, int i12) {
        return (((i12 + 243) / 1448) * InterfaceC32369r.f125242t0) + 1080 + i11 + i12;
    }

    /* renamed from: a */
    public static int m128984a(int i11, int i12, int i13) {
        return (((i12 + 200) / 1448) * InterfaceC32369r.f125242t0) + 1011 + i12 + i11 + i13;
    }
}
