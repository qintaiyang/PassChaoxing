package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.fl */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32015fl implements InterfaceC32019fp {

    /* renamed from: a */
    private String f122740a;

    /* renamed from: a */
    private List<C32015fl> f122741a;

    /* renamed from: a */
    private String[] f122742a;

    /* renamed from: b */
    private String f122743b;

    /* renamed from: b */
    private String[] f122744b;

    /* renamed from: c */
    private String f122745c;

    public C32015fl(String str, String str2, String[] strArr, String[] strArr2) {
        this.f122741a = null;
        this.f122740a = str;
        this.f122743b = str2;
        this.f122742a = strArr;
        this.f122744b = strArr2;
    }

    /* renamed from: a */
    public String m129701a() {
        return this.f122740a;
    }

    /* renamed from: a */
    public Bundle m129699a() {
        Bundle bundle = new Bundle();
        bundle.putString("ext_ele_name", this.f122740a);
        bundle.putString("ext_ns", this.f122743b);
        bundle.putString("ext_text", this.f122745c);
        Bundle bundle2 = new Bundle();
        String[] strArr = this.f122742a;
        if (strArr != null && strArr.length > 0) {
            int i11 = 0;
            while (true) {
                String[] strArr2 = this.f122742a;
                if (i11 >= strArr2.length) {
                    break;
                }
                bundle2.putString(strArr2[i11], this.f122744b[i11]);
                i11++;
            }
        }
        bundle.putBundle("attributes", bundle2);
        List<C32015fl> list = this.f122741a;
        if (list != null && list.size() > 0) {
            bundle.putParcelableArray("children", m129697a(this.f122741a));
        }
        return bundle;
    }

    /* renamed from: b */
    public String m129705b() {
        return this.f122743b;
    }

    /* renamed from: c */
    public String m129706c() {
        return !TextUtils.isEmpty(this.f122745c) ? C32027fx.m129785b(this.f122745c) : this.f122745c;
    }

    @Override // com.xiaomi.push.InterfaceC32019fp
    /* renamed from: d */
    public String mo129707d() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<");
        sb2.append(this.f122740a);
        if (!TextUtils.isEmpty(this.f122743b)) {
            sb2.append(" ");
            sb2.append("xmlns=");
            sb2.append("\"");
            sb2.append(this.f122743b);
            sb2.append("\"");
        }
        String[] strArr = this.f122742a;
        if (strArr != null && strArr.length > 0) {
            for (int i11 = 0; i11 < this.f122742a.length; i11++) {
                if (!TextUtils.isEmpty(this.f122744b[i11])) {
                    sb2.append(" ");
                    sb2.append(this.f122742a[i11]);
                    sb2.append("=\"");
                    sb2.append(C32027fx.m129782a(this.f122744b[i11]));
                    sb2.append("\"");
                }
            }
        }
        if (TextUtils.isEmpty(this.f122745c)) {
            List<C32015fl> list = this.f122741a;
            if (list == null || list.size() <= 0) {
                sb2.append("/>");
            } else {
                sb2.append(">");
                Iterator<C32015fl> it = this.f122741a.iterator();
                while (it.hasNext()) {
                    sb2.append(it.next().mo129707d());
                }
                sb2.append("</");
                sb2.append(this.f122740a);
                sb2.append(">");
            }
        } else {
            sb2.append(">");
            sb2.append(this.f122745c);
            sb2.append("</");
            sb2.append(this.f122740a);
            sb2.append(">");
        }
        return sb2.toString();
    }

    public String toString() {
        return mo129707d();
    }

    public C32015fl(String str, String str2, String[] strArr, String[] strArr2, String str3, List<C32015fl> list) {
        this.f122740a = str;
        this.f122743b = str2;
        this.f122742a = strArr;
        this.f122744b = strArr2;
        this.f122745c = str3;
        this.f122741a = list;
    }

    /* renamed from: a */
    public Parcelable m129700a() {
        return m129699a();
    }

    /* renamed from: a */
    public static Parcelable[] m129698a(C32015fl[] c32015flArr) {
        if (c32015flArr == null) {
            return null;
        }
        Parcelable[] parcelableArr = new Parcelable[c32015flArr.length];
        for (int i11 = 0; i11 < c32015flArr.length; i11++) {
            parcelableArr[i11] = c32015flArr[i11].m129700a();
        }
        return parcelableArr;
    }

    /* renamed from: a */
    public static Parcelable[] m129697a(List<C32015fl> list) {
        return m129698a((C32015fl[]) list.toArray(new C32015fl[list.size()]));
    }

    /* renamed from: a */
    public static C32015fl m129696a(Bundle bundle) {
        ArrayList arrayList;
        String string = bundle.getString("ext_ele_name");
        String string2 = bundle.getString("ext_ns");
        String string3 = bundle.getString("ext_text");
        Bundle bundle2 = bundle.getBundle("attributes");
        Set<String> setKeySet = bundle2.keySet();
        String[] strArr = new String[setKeySet.size()];
        String[] strArr2 = new String[setKeySet.size()];
        int i11 = 0;
        for (String str : setKeySet) {
            strArr[i11] = str;
            strArr2[i11] = bundle2.getString(str);
            i11++;
        }
        if (bundle.containsKey("children")) {
            Parcelable[] parcelableArray = bundle.getParcelableArray("children");
            arrayList = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                arrayList.add(m129696a((Bundle) parcelable));
            }
        } else {
            arrayList = null;
        }
        return new C32015fl(string, string2, strArr, strArr2, string3, arrayList);
    }

    /* renamed from: a */
    public String m129702a(String str) {
        if (str != null) {
            if (this.f122742a == null) {
                return null;
            }
            int i11 = 0;
            while (true) {
                String[] strArr = this.f122742a;
                if (i11 >= strArr.length) {
                    return null;
                }
                if (str.equals(strArr[i11])) {
                    return this.f122744b[i11];
                }
                i11++;
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: a */
    public void m129703a(C32015fl c32015fl) {
        if (this.f122741a == null) {
            this.f122741a = new ArrayList();
        }
        if (this.f122741a.contains(c32015fl)) {
            return;
        }
        this.f122741a.add(c32015fl);
    }

    /* renamed from: a */
    public void m129704a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f122745c = C32027fx.m129782a(str);
        } else {
            this.f122745c = str;
        }
    }
}
