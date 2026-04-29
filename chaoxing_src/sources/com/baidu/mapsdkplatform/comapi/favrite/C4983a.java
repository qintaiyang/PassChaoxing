package com.baidu.mapsdkplatform.comapi.favrite;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comjni.map.favorite.NAFavorite;
import com.meizu.cloud.pushsdk.notification.model.AdvertisementOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.favrite.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4983a {

    /* renamed from: a */
    private static C4983a f13975a;

    /* renamed from: b */
    private NAFavorite f13976b = null;

    /* renamed from: c */
    private boolean f13977c = false;

    /* renamed from: d */
    private boolean f13978d = false;

    /* renamed from: e */
    private Vector<String> f13979e = null;

    /* renamed from: f */
    private Vector<String> f13980f = null;

    /* renamed from: g */
    private boolean f13981g = false;

    /* renamed from: h */
    private d f13982h;

    /* renamed from: i */
    private c f13983i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.favrite.a$b */
    public class b implements Comparator<String> {
        public b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            return str2.compareTo(str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.favrite.a$c */
    public class c {

        /* renamed from: a */
        private long f13985a;

        /* renamed from: b */
        private long f13986b;

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m14892a() {
            return this.f13986b - this.f13985a > 1000;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m14894b() {
            this.f13986b = System.currentTimeMillis();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m14896c() {
            this.f13985a = System.currentTimeMillis();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.favrite.a$d */
    public class d {

        /* renamed from: a */
        private String f13988a;

        /* renamed from: b */
        private long f13989b;

        /* renamed from: c */
        private long f13990c;

        private d() {
            this.f13989b = 5000L;
            this.f13990c = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public boolean m14905c() {
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public boolean m14902b() {
            return TextUtils.isEmpty(this.f13988a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m14900a(String str) {
            this.f13988a = str;
            this.f13990c = System.currentTimeMillis();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public String m14898a() {
            return this.f13988a;
        }
    }

    /* renamed from: h */
    private void m14878h() {
        this.f13977c = false;
        this.f13978d = false;
    }

    /* renamed from: a */
    public synchronized int m14881a(String str, FavSyncPoi favSyncPoi) {
        if (this.f13976b == null) {
            return 0;
        }
        if (str != null && !str.equals("") && favSyncPoi != null) {
            m14878h();
            ArrayList<String> arrayListM14889d = m14889d();
            if ((arrayListM14889d != null ? arrayListM14889d.size() : 0) + 1 > 500) {
                return -2;
            }
            if (arrayListM14889d != null && arrayListM14889d.size() > 0) {
                Iterator<String> it = arrayListM14889d.iterator();
                while (it.hasNext()) {
                    FavSyncPoi favSyncPoiM14884b = m14884b(it.next());
                    if (favSyncPoiM14884b != null && str.equals(favSyncPoiM14884b.f13966b)) {
                        return -1;
                    }
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                favSyncPoi.f13966b = str;
                String strValueOf = String.valueOf(System.currentTimeMillis());
                String str2 = strValueOf + "_" + favSyncPoi.hashCode();
                favSyncPoi.f13972h = strValueOf;
                favSyncPoi.f13965a = str2;
                jSONObject.put("bdetail", favSyncPoi.f13973i);
                jSONObject.put("uspoiname", favSyncPoi.f13966b);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("x", favSyncPoi.f13967c.getDoubleX());
                jSONObject2.put("y", favSyncPoi.f13967c.getDoubleY());
                jSONObject.put(AdvertisementOption.PRIORITY_VALID_TIME, jSONObject2);
                jSONObject.put("ncityid", favSyncPoi.f13969e);
                jSONObject.put("npoitype", favSyncPoi.f13971g);
                jSONObject.put("uspoiuid", favSyncPoi.f13970f);
                jSONObject.put("addr", favSyncPoi.f13968d);
                jSONObject.put("addtimesec", favSyncPoi.f13972h);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("Fav_Sync", jSONObject);
                jSONObject3.put("Fav_Content", favSyncPoi.f13974j);
                if (!this.f13976b.m16618a(str2, jSONObject3.toString())) {
                    return 0;
                }
                m14878h();
                return 1;
            } catch (JSONException unused) {
                return 0;
            } finally {
                m14880j();
            }
        }
        return -1;
    }

    /* renamed from: b */
    public void m14885b() {
        C4983a c4983a = f13975a;
        if (c4983a != null) {
            NAFavorite nAFavorite = c4983a.f13976b;
            if (nAFavorite != null) {
                nAFavorite.m16623c();
                f13975a.f13976b = null;
            }
            f13975a = null;
        }
    }

    /* renamed from: c */
    public boolean m14888c(String str) {
        return (this.f13976b == null || str == null || str.equals("") || !this.f13976b.m16621b(str)) ? false : true;
    }

    /* renamed from: f */
    public static C4983a m14876f() {
        if (f13975a == null) {
            synchronized (C4983a.class) {
                try {
                    if (f13975a == null) {
                        C4983a c4983a = new C4983a();
                        f13975a = c4983a;
                        c4983a.m14877g();
                    }
                } finally {
                }
            }
        }
        return f13975a;
    }

    /* renamed from: g */
    private boolean m14877g() {
        if (this.f13976b == null) {
            NAFavorite nAFavorite = new NAFavorite();
            this.f13976b = nAFavorite;
            if (nAFavorite.m16620b() == 0) {
                this.f13976b = null;
                return false;
            }
            m14878h();
            m14879i();
        }
        return true;
    }

    /* renamed from: i */
    private boolean m14879i() {
        if (this.f13976b == null) {
            return false;
        }
        String str = SysOSUtil.getModuleFileName() + "/";
        this.f13976b.m16617a(1);
        return this.f13976b.m16619a(str, "fav_poi", "fifo", 10, 501, -1);
    }

    /* renamed from: j */
    public static boolean m14880j() {
        NAFavorite nAFavorite;
        C4983a c4983a = f13975a;
        return (c4983a == null || (nAFavorite = c4983a.f13976b) == null || !nAFavorite.m16625d()) ? false : true;
    }

    /* renamed from: c */
    public String m14887c() {
        String strM16615a;
        if (this.f13983i.m14892a() && !this.f13982h.m14905c() && !this.f13982h.m14902b()) {
            return this.f13982h.m14898a();
        }
        this.f13983i.m14896c();
        if (this.f13976b == null) {
            return null;
        }
        ArrayList<String> arrayListM14890e = m14890e();
        JSONObject jSONObject = new JSONObject();
        if (arrayListM14890e != null) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = arrayListM14890e.iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    String next = it.next();
                    if (next != null && !next.equals("data_version") && (strM16615a = this.f13976b.m16615a(next)) != null && !strM16615a.equals("")) {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(strM16615a).optJSONObject("Fav_Sync");
                        jSONObjectOptJSONObject.put("key", next);
                        jSONArray.put(i11, jSONObjectOptJSONObject);
                        i11++;
                    }
                }
                if (i11 > 0) {
                    jSONObject.put("favcontents", jSONArray);
                    jSONObject.put("favpoinum", i11);
                }
            } catch (JSONException unused) {
                return null;
            }
        }
        this.f13983i.m14894b();
        this.f13982h.m14900a(jSONObject.toString());
        return this.f13982h.m14898a();
    }

    /* renamed from: d */
    public ArrayList<String> m14889d() {
        if (this.f13976b == null) {
            return null;
        }
        if (this.f13977c && this.f13979e != null) {
            return new ArrayList<>(this.f13979e);
        }
        try {
            Bundle bundle = new Bundle();
            this.f13976b.m16614a(bundle);
            String[] stringArray = bundle.getStringArray("rstString");
            if (stringArray != null) {
                Vector<String> vector = this.f13979e;
                if (vector == null) {
                    this.f13979e = new Vector<>();
                } else {
                    vector.clear();
                }
                for (String str : stringArray) {
                    if (!str.equals("data_version")) {
                        this.f13979e.add(str);
                    }
                }
                if (this.f13979e.size() > 0) {
                    try {
                        Collections.sort(this.f13979e, new b());
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    this.f13977c = true;
                }
            } else {
                Vector<String> vector2 = this.f13979e;
                if (vector2 != null) {
                    vector2.clear();
                    this.f13979e = null;
                }
            }
            Vector<String> vector3 = this.f13979e;
            if (vector3 == null || vector3.size() == 0) {
                return null;
            }
            return new ArrayList<>(this.f13979e);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: e */
    public ArrayList<String> m14890e() {
        String strM16615a;
        if (this.f13976b == null) {
            return null;
        }
        if (this.f13978d && this.f13980f != null) {
            return new ArrayList<>(this.f13980f);
        }
        try {
            Bundle bundle = new Bundle();
            this.f13976b.m16614a(bundle);
            String[] stringArray = bundle.getStringArray("rstString");
            if (stringArray != null) {
                Vector<String> vector = this.f13980f;
                if (vector == null) {
                    this.f13980f = new Vector<>();
                } else {
                    vector.clear();
                }
                for (int i11 = 0; i11 < stringArray.length; i11++) {
                    if (!stringArray[i11].equals("data_version") && (strM16615a = this.f13976b.m16615a(stringArray[i11])) != null && !strM16615a.equals("")) {
                        this.f13980f.add(stringArray[i11]);
                    }
                }
                if (this.f13980f.size() > 0) {
                    try {
                        Collections.sort(this.f13980f, new b());
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    this.f13978d = true;
                }
            } else {
                Vector<String> vector2 = this.f13980f;
                if (vector2 != null) {
                    vector2.clear();
                    this.f13980f = null;
                }
            }
            Vector<String> vector3 = this.f13980f;
            if (vector3 != null && !vector3.isEmpty()) {
                return new ArrayList<>(this.f13980f);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private C4983a() {
        this.f13982h = new d();
        this.f13983i = new c();
    }

    /* renamed from: b */
    public FavSyncPoi m14884b(String str) {
        if (this.f13976b != null && str != null && !str.equals("")) {
            try {
                if (!m14888c(str)) {
                    return null;
                }
                FavSyncPoi favSyncPoi = new FavSyncPoi();
                String strM16615a = this.f13976b.m16615a(str);
                if (strM16615a != null && !strM16615a.equals("")) {
                    JSONObject jSONObject = new JSONObject(strM16615a);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("Fav_Sync");
                    String strOptString = jSONObject.optString("Fav_Content");
                    favSyncPoi.f13966b = jSONObjectOptJSONObject.optString("uspoiname");
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(AdvertisementOption.PRIORITY_VALID_TIME);
                    favSyncPoi.f13967c = new Point(jSONObjectOptJSONObject2.optInt("x"), jSONObjectOptJSONObject2.optInt("y"));
                    favSyncPoi.f13969e = jSONObjectOptJSONObject.optString("ncityid");
                    favSyncPoi.f13970f = jSONObjectOptJSONObject.optString("uspoiuid");
                    favSyncPoi.f13971g = jSONObjectOptJSONObject.optInt("npoitype");
                    favSyncPoi.f13968d = jSONObjectOptJSONObject.optString("addr");
                    favSyncPoi.f13972h = jSONObjectOptJSONObject.optString("addtimesec");
                    favSyncPoi.f13973i = jSONObjectOptJSONObject.optBoolean("bdetail");
                    favSyncPoi.f13974j = strOptString;
                    favSyncPoi.f13965a = str;
                    return favSyncPoi;
                }
                return null;
            } catch (NullPointerException e11) {
                e11.printStackTrace();
            } catch (JSONException e12) {
                e12.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /* renamed from: b */
    public synchronized boolean m14886b(String str, FavSyncPoi favSyncPoi) {
        boolean z11 = false;
        if (this.f13976b != null && str != null && !str.equals("") && favSyncPoi != null) {
            if (!m14888c(str)) {
                return false;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uspoiname", favSyncPoi.f13966b);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("x", favSyncPoi.f13967c.getDoubleX());
                jSONObject2.put("y", favSyncPoi.f13967c.getDoubleY());
                jSONObject.put(AdvertisementOption.PRIORITY_VALID_TIME, jSONObject2);
                jSONObject.put("ncityid", favSyncPoi.f13969e);
                jSONObject.put("npoitype", favSyncPoi.f13971g);
                jSONObject.put("uspoiuid", favSyncPoi.f13970f);
                jSONObject.put("addr", favSyncPoi.f13968d);
                String strValueOf = String.valueOf(System.currentTimeMillis());
                favSyncPoi.f13972h = strValueOf;
                jSONObject.put("addtimesec", strValueOf);
                jSONObject.put("bdetail", false);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("Fav_Sync", jSONObject);
                jSONObject3.put("Fav_Content", favSyncPoi.f13974j);
                m14878h();
                NAFavorite nAFavorite = this.f13976b;
                if (nAFavorite != null) {
                    if (nAFavorite.m16622b(str, jSONObject3.toString())) {
                        z11 = true;
                    }
                }
                return z11;
            } catch (JSONException unused) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: a */
    public synchronized boolean m14883a(String str) {
        if (this.f13976b == null) {
            return false;
        }
        if (str != null && !str.equals("")) {
            if (!m14888c(str)) {
                return false;
            }
            m14878h();
            return this.f13976b.m16624c(str);
        }
        return false;
    }

    /* renamed from: a */
    public synchronized boolean m14882a() {
        if (this.f13976b == null) {
            return false;
        }
        m14878h();
        boolean zM16616a = this.f13976b.m16616a();
        m14880j();
        return zM16616a;
    }
}
