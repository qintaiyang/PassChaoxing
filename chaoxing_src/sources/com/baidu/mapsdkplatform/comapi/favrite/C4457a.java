package com.baidu.mapsdkplatform.comapi.favrite;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comjni.map.favorite.NAFavorite;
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
public class C4457a {

    /* renamed from: a */
    private static C4457a f12248a;

    /* renamed from: b */
    private NAFavorite f12249b = null;

    /* renamed from: c */
    private boolean f12250c = false;

    /* renamed from: d */
    private boolean f12251d = false;

    /* renamed from: e */
    private Vector<String> f12252e = null;

    /* renamed from: f */
    private Vector<String> f12253f = null;

    /* renamed from: g */
    private boolean f12254g = false;

    /* renamed from: h */
    private d f12255h;

    /* renamed from: i */
    private c f12256i;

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
        private long f12258a;

        /* renamed from: b */
        private long f12259b;

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m11611a() {
            return this.f12259b - this.f12258a > 1000;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m11613b() {
            this.f12259b = System.currentTimeMillis();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m11615c() {
            this.f12258a = System.currentTimeMillis();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.favrite.a$d */
    public class d {

        /* renamed from: a */
        private String f12261a;

        /* renamed from: b */
        private long f12262b;

        /* renamed from: c */
        private long f12263c;

        private d() {
            this.f12262b = 5000L;
            this.f12263c = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public boolean m11624c() {
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public boolean m11621b() {
            return TextUtils.isEmpty(this.f12261a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m11619a(String str) {
            this.f12261a = str;
            this.f12263c = System.currentTimeMillis();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public String m11617a() {
            return this.f12261a;
        }
    }

    /* renamed from: h */
    private void m11597h() {
        this.f12250c = false;
        this.f12251d = false;
    }

    /* renamed from: a */
    public synchronized int m11600a(String str, FavSyncPoi favSyncPoi) {
        if (this.f12249b == null) {
            return 0;
        }
        if (str != null && !str.equals("") && favSyncPoi != null) {
            m11597h();
            ArrayList<String> arrayListM11608d = m11608d();
            if ((arrayListM11608d != null ? arrayListM11608d.size() : 0) + 1 > 500) {
                return -2;
            }
            if (arrayListM11608d != null && arrayListM11608d.size() > 0) {
                Iterator<String> it = arrayListM11608d.iterator();
                while (it.hasNext()) {
                    FavSyncPoi favSyncPoiM11603b = m11603b(it.next());
                    if (favSyncPoiM11603b != null && str.equals(favSyncPoiM11603b.f12239b)) {
                        return -1;
                    }
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                favSyncPoi.f12239b = str;
                String strValueOf = String.valueOf(System.currentTimeMillis());
                String str2 = strValueOf + "_" + favSyncPoi.hashCode();
                favSyncPoi.f12245h = strValueOf;
                favSyncPoi.f12238a = str2;
                jSONObject.put("bdetail", favSyncPoi.f12246i);
                jSONObject.put("uspoiname", favSyncPoi.f12239b);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("x", favSyncPoi.f12240c.getDoubleX());
                jSONObject2.put("y", favSyncPoi.f12240c.getDoubleY());
                jSONObject.put("pt", jSONObject2);
                jSONObject.put("ncityid", favSyncPoi.f12242e);
                jSONObject.put("npoitype", favSyncPoi.f12244g);
                jSONObject.put("uspoiuid", favSyncPoi.f12243f);
                jSONObject.put("addr", favSyncPoi.f12241d);
                jSONObject.put("addtimesec", favSyncPoi.f12245h);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("Fav_Sync", jSONObject);
                jSONObject3.put("Fav_Content", favSyncPoi.f12247j);
                if (!this.f12249b.m13337a(str2, jSONObject3.toString())) {
                    return 0;
                }
                m11597h();
                return 1;
            } catch (JSONException unused) {
                return 0;
            } finally {
                m11599j();
            }
        }
        return -1;
    }

    /* renamed from: b */
    public void m11604b() {
        C4457a c4457a = f12248a;
        if (c4457a != null) {
            NAFavorite nAFavorite = c4457a.f12249b;
            if (nAFavorite != null) {
                nAFavorite.m13342c();
                f12248a.f12249b = null;
            }
            f12248a = null;
        }
    }

    /* renamed from: c */
    public boolean m11607c(String str) {
        return (this.f12249b == null || str == null || str.equals("") || !this.f12249b.m13340b(str)) ? false : true;
    }

    /* renamed from: f */
    public static C4457a m11595f() {
        if (f12248a == null) {
            synchronized (C4457a.class) {
                try {
                    if (f12248a == null) {
                        C4457a c4457a = new C4457a();
                        f12248a = c4457a;
                        c4457a.m11596g();
                    }
                } finally {
                }
            }
        }
        return f12248a;
    }

    /* renamed from: g */
    private boolean m11596g() {
        if (this.f12249b == null) {
            NAFavorite nAFavorite = new NAFavorite();
            this.f12249b = nAFavorite;
            if (nAFavorite.m13339b() == 0) {
                this.f12249b = null;
                return false;
            }
            m11597h();
            m11598i();
        }
        return true;
    }

    /* renamed from: i */
    private boolean m11598i() {
        if (this.f12249b == null) {
            return false;
        }
        String str = SysOSUtil.getModuleFileName() + "/";
        this.f12249b.m13336a(1);
        return this.f12249b.m13338a(str, "fav_poi", "fifo", 10, 501, -1);
    }

    /* renamed from: j */
    public static boolean m11599j() {
        NAFavorite nAFavorite;
        C4457a c4457a = f12248a;
        return (c4457a == null || (nAFavorite = c4457a.f12249b) == null || !nAFavorite.m13344d()) ? false : true;
    }

    /* renamed from: c */
    public String m11606c() throws JSONException {
        String strM13334a;
        if (this.f12256i.m11611a() && !this.f12255h.m11624c() && !this.f12255h.m11621b()) {
            return this.f12255h.m11617a();
        }
        this.f12256i.m11615c();
        if (this.f12249b == null) {
            return null;
        }
        ArrayList<String> arrayListM11609e = m11609e();
        JSONObject jSONObject = new JSONObject();
        if (arrayListM11609e != null) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = arrayListM11609e.iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    String next = it.next();
                    if (next != null && !next.equals("data_version") && (strM13334a = this.f12249b.m13334a(next)) != null && !strM13334a.equals("")) {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(strM13334a).optJSONObject("Fav_Sync");
                        jSONObjectOptJSONObject.put("key", next);
                        jSONArray.put(i9, jSONObjectOptJSONObject);
                        i9++;
                    }
                }
                if (i9 > 0) {
                    jSONObject.put("favcontents", jSONArray);
                    jSONObject.put("favpoinum", i9);
                }
            } catch (JSONException unused) {
                return null;
            }
        }
        this.f12256i.m11613b();
        this.f12255h.m11619a(jSONObject.toString());
        return this.f12255h.m11617a();
    }

    /* renamed from: d */
    public ArrayList<String> m11608d() {
        if (this.f12249b == null) {
            return null;
        }
        if (this.f12250c && this.f12252e != null) {
            return new ArrayList<>(this.f12252e);
        }
        try {
            Bundle bundle = new Bundle();
            this.f12249b.m13333a(bundle);
            String[] stringArray = bundle.getStringArray("rstString");
            if (stringArray != null) {
                Vector<String> vector = this.f12252e;
                if (vector == null) {
                    this.f12252e = new Vector<>();
                } else {
                    vector.clear();
                }
                for (String str : stringArray) {
                    if (!str.equals("data_version")) {
                        this.f12252e.add(str);
                    }
                }
                if (this.f12252e.size() > 0) {
                    try {
                        Collections.sort(this.f12252e, new b());
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    this.f12250c = true;
                }
            } else {
                Vector<String> vector2 = this.f12252e;
                if (vector2 != null) {
                    vector2.clear();
                    this.f12252e = null;
                }
            }
            Vector<String> vector3 = this.f12252e;
            if (vector3 == null || vector3.size() == 0) {
                return null;
            }
            return new ArrayList<>(this.f12252e);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: e */
    public ArrayList<String> m11609e() {
        String strM13334a;
        if (this.f12249b == null) {
            return null;
        }
        if (this.f12251d && this.f12253f != null) {
            return new ArrayList<>(this.f12253f);
        }
        try {
            Bundle bundle = new Bundle();
            this.f12249b.m13333a(bundle);
            String[] stringArray = bundle.getStringArray("rstString");
            if (stringArray != null) {
                Vector<String> vector = this.f12253f;
                if (vector == null) {
                    this.f12253f = new Vector<>();
                } else {
                    vector.clear();
                }
                for (int i9 = 0; i9 < stringArray.length; i9++) {
                    if (!stringArray[i9].equals("data_version") && (strM13334a = this.f12249b.m13334a(stringArray[i9])) != null && !strM13334a.equals("")) {
                        this.f12253f.add(stringArray[i9]);
                    }
                }
                if (this.f12253f.size() > 0) {
                    try {
                        Collections.sort(this.f12253f, new b());
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    this.f12251d = true;
                }
            } else {
                Vector<String> vector2 = this.f12253f;
                if (vector2 != null) {
                    vector2.clear();
                    this.f12253f = null;
                }
            }
            Vector<String> vector3 = this.f12253f;
            if (vector3 != null && !vector3.isEmpty()) {
                return new ArrayList<>(this.f12253f);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private C4457a() {
        this.f12255h = new d();
        this.f12256i = new c();
    }

    /* renamed from: b */
    public FavSyncPoi m11603b(String str) {
        if (this.f12249b != null && str != null && !str.equals("")) {
            try {
                if (!m11607c(str)) {
                    return null;
                }
                FavSyncPoi favSyncPoi = new FavSyncPoi();
                String strM13334a = this.f12249b.m13334a(str);
                if (strM13334a != null && !strM13334a.equals("")) {
                    JSONObject jSONObject = new JSONObject(strM13334a);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("Fav_Sync");
                    String strOptString = jSONObject.optString("Fav_Content");
                    favSyncPoi.f12239b = jSONObjectOptJSONObject.optString("uspoiname");
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("pt");
                    favSyncPoi.f12240c = new Point(jSONObjectOptJSONObject2.optInt("x"), jSONObjectOptJSONObject2.optInt("y"));
                    favSyncPoi.f12242e = jSONObjectOptJSONObject.optString("ncityid");
                    favSyncPoi.f12243f = jSONObjectOptJSONObject.optString("uspoiuid");
                    favSyncPoi.f12244g = jSONObjectOptJSONObject.optInt("npoitype");
                    favSyncPoi.f12241d = jSONObjectOptJSONObject.optString("addr");
                    favSyncPoi.f12245h = jSONObjectOptJSONObject.optString("addtimesec");
                    favSyncPoi.f12246i = jSONObjectOptJSONObject.optBoolean("bdetail");
                    favSyncPoi.f12247j = strOptString;
                    favSyncPoi.f12238a = str;
                    return favSyncPoi;
                }
                return null;
            } catch (NullPointerException e10) {
                e10.printStackTrace();
            } catch (JSONException e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /* renamed from: b */
    public synchronized boolean m11605b(String str, FavSyncPoi favSyncPoi) {
        boolean z9 = false;
        if (this.f12249b != null && str != null && !str.equals("") && favSyncPoi != null) {
            if (!m11607c(str)) {
                return false;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uspoiname", favSyncPoi.f12239b);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("x", favSyncPoi.f12240c.getDoubleX());
                jSONObject2.put("y", favSyncPoi.f12240c.getDoubleY());
                jSONObject.put("pt", jSONObject2);
                jSONObject.put("ncityid", favSyncPoi.f12242e);
                jSONObject.put("npoitype", favSyncPoi.f12244g);
                jSONObject.put("uspoiuid", favSyncPoi.f12243f);
                jSONObject.put("addr", favSyncPoi.f12241d);
                String strValueOf = String.valueOf(System.currentTimeMillis());
                favSyncPoi.f12245h = strValueOf;
                jSONObject.put("addtimesec", strValueOf);
                jSONObject.put("bdetail", false);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("Fav_Sync", jSONObject);
                jSONObject3.put("Fav_Content", favSyncPoi.f12247j);
                m11597h();
                NAFavorite nAFavorite = this.f12249b;
                if (nAFavorite != null) {
                    if (nAFavorite.m13341b(str, jSONObject3.toString())) {
                        z9 = true;
                    }
                }
                return z9;
            } catch (JSONException unused) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: a */
    public synchronized boolean m11602a(String str) {
        if (this.f12249b == null) {
            return false;
        }
        if (str != null && !str.equals("")) {
            if (!m11607c(str)) {
                return false;
            }
            m11597h();
            return this.f12249b.m13343c(str);
        }
        return false;
    }

    /* renamed from: a */
    public synchronized boolean m11601a() {
        if (this.f12249b == null) {
            return false;
        }
        m11597h();
        boolean zM13335a = this.f12249b.m13335a();
        m11599j();
        return zM13335a;
    }
}
