package com.baidu.p088b;

import android.content.Context;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.p088b.p089a.C4047a;
import com.baidu.p088b.p090b.AbstractC4059a;
import com.baidu.p088b.p090b.C4061c;
import com.baidu.p088b.p096d.C4089b;
import com.baidu.p088b.p097e.C4092a;
import com.baidu.p088b.p098f.C4094a;
import com.baidu.p088b.p098f.C4096c;
import com.baidu.speech.utils.cuid.util.DeviceId;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.b.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4098h {

    /* renamed from: b */
    private static String f8431b;

    /* renamed from: a */
    C4066c f8432a;

    /* renamed from: c */
    private Context f8433c;

    /* renamed from: d */
    private C4092a.a f8434d;

    /* renamed from: e */
    private C4061c f8435e;

    /* renamed from: com.baidu.b.h$a */
    public static class a {

        /* renamed from: a */
        public static final String[] f8436a = {ExifInterface.GPS_MEASUREMENT_INTERRUPTED, DeviceId.CUIDInfo.I_FIXED, "0"};

        /* renamed from: b */
        private String f8437b;

        /* renamed from: c */
        private String f8438c;

        /* renamed from: d */
        private String f8439d;

        /* renamed from: e */
        private long f8440e;

        /* renamed from: f */
        private String f8441f;

        /* renamed from: g */
        private int f8442g = 1;

        /* renamed from: b */
        public String m9327b() {
            String str = this.f8438c;
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.f8437b);
            sb.append("|");
            sb.append(str);
            if (ExifInterface.GPS_MEASUREMENT_INTERRUPTED.equals(str)) {
                sb.append(this.f8439d);
            }
            if (!TextUtils.isEmpty(this.f8441f)) {
                sb.append(this.f8441f);
            }
            return sb.toString().trim();
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f8442g == aVar.f8442g && this.f8437b.equals(aVar.f8437b) && this.f8438c.equals(aVar.f8438c) && this.f8439d.equals(aVar.f8439d) && ((str = this.f8441f) == (str2 = aVar.f8441f) || (str != null && str.equals(str2)))) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.f8437b, this.f8438c, this.f8439d, this.f8441f, Integer.valueOf(this.f8442g)});
        }

        /* renamed from: a */
        public String m9326a() throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("dik", this.f8437b);
                jSONObject.put("v270fk", this.f8438c);
                jSONObject.put("cck", this.f8439d);
                jSONObject.put("vsk", this.f8442g);
                jSONObject.put("ctk", this.f8440e);
                jSONObject.put("ek", this.f8441f);
                return jSONObject.toString();
            } catch (JSONException e10) {
                C4096c.m9301a(e10);
                return null;
            }
        }
    }

    /* renamed from: a */
    public a m9316a() {
        a aVar;
        AbstractC4059a.d dVar = new AbstractC4059a.d();
        dVar.f8290a = true;
        List listM9139a = this.f8435e.m9139a();
        Collections.sort(listM9139a, AbstractC4059a.f8279a);
        List<C4058b> listM9186b = this.f8432a.m9186b(this.f8433c);
        if (listM9186b == null) {
            return null;
        }
        for (C4058b c4058b : listM9186b) {
            if (!c4058b.f8278d && c4058b.f8277c) {
                Iterator it = listM9139a.iterator();
                while (it.hasNext()) {
                    AbstractC4059a.e eVarMo9124a = ((AbstractC4059a) it.next()).mo9124a(c4058b.f8275a.packageName, dVar);
                    if (eVarMo9124a != null && eVarMo9124a.m9137b() && (aVar = eVarMo9124a.f8291a) != null) {
                        return aVar;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public static void m9314b(String str) {
        f8431b = str;
    }

    /* renamed from: d */
    private static String m9315d(String str) {
        try {
            return new C4094a("ABCDEFGHIJKLMNOPQRSTUVWXYZ234567=", false, false).m9298a(new C4047a().m9066a(str.getBytes("UTF-8")));
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public a m9317a(C4093f c4093f) {
        if (c4093f == null) {
            throw new IllegalArgumentException("arg non-nullable is expected");
        }
        a aVar = new a();
        aVar.f8440e = System.currentTimeMillis();
        aVar.f8442g = 1;
        try {
            aVar.f8438c = c4093f.f8422b.substring(0, 1);
            aVar.f8437b = c4093f.f8421a;
            aVar.f8439d = m9315d(c4093f.f8421a);
            for (String str : a.f8436a) {
                if (str.equals(aVar.f8438c)) {
                    return aVar;
                }
            }
            String str2 = c4093f.f8422b;
            if (str2 != null && str2.length() >= 2) {
                aVar.f8441f = c4093f.f8422b.substring(1);
            }
            return aVar;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public a m9318c(String str) throws NoSuchAlgorithmException {
        String strM9269a = C4089b.m9269a(("com.baidu" + m9312a(this.f8433c)).getBytes(), true);
        a aVar = new a();
        aVar.f8440e = System.currentTimeMillis();
        aVar.f8442g = 1;
        aVar.f8437b = strM9269a;
        aVar.f8438c = ExifInterface.LONGITUDE_EAST;
        aVar.f8439d = m9315d(strM9269a);
        aVar.f8441f = "RO";
        return aVar;
    }

    public C4098h(Context context, C4092a c4092a, C4066c c4066c) {
        if (context != null) {
            this.f8433c = context.getApplicationContext();
            C4092a.a aVarM9280a = c4092a.m9278b().m9280a("bohrium");
            this.f8434d = aVarM9280a;
            aVarM9280a.m9282a();
            this.f8432a = c4066c;
            m9313a(c4092a);
            return;
        }
        throw new NullPointerException("context should not be null!!!");
    }

    /* renamed from: a */
    public static a m9310a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("dik", "");
            String strOptString2 = jSONObject.optString("cck", "");
            long jOptLong = jSONObject.optLong("ctk", 0L);
            int iOptInt = jSONObject.optInt("vsk", 1);
            String strOptString3 = jSONObject.optString("ek", "");
            String strOptString4 = jSONObject.optString("v270fk", ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
            if (!TextUtils.isEmpty(strOptString)) {
                a aVar = new a();
                aVar.f8437b = strOptString;
                aVar.f8439d = strOptString2;
                aVar.f8440e = jOptLong;
                aVar.f8442g = iOptInt;
                aVar.f8441f = strOptString3;
                aVar.f8438c = strOptString4;
                return aVar;
            }
        } catch (Exception e10) {
            C4096c.m9301a(e10);
        }
        return null;
    }

    /* renamed from: a */
    public static a m9311a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                String strM9315d = m9315d(str);
                long jCurrentTimeMillis = System.currentTimeMillis();
                a aVar = new a();
                aVar.f8437b = str;
                aVar.f8439d = strM9315d;
                aVar.f8440e = jCurrentTimeMillis;
                aVar.f8442g = 1;
                aVar.f8441f = str3;
                aVar.f8438c = str2;
                return aVar;
            } catch (Exception e10) {
                C4096c.m9301a(e10);
            }
        }
        return null;
    }

    /* renamed from: a */
    private String m9312a(Context context) {
        String str = f8431b;
        return TextUtils.isEmpty(str) ? "123456" : str;
    }

    /* renamed from: a */
    private void m9313a(C4092a c4092a) {
        C4061c c4061c = new C4061c(new C4046a());
        AbstractC4059a.a aVar = new AbstractC4059a.a();
        aVar.f8284a = this.f8433c;
        aVar.f8285b = c4092a;
        AbstractC4059a.c cVar = new AbstractC4059a.c();
        for (AbstractC4059a abstractC4059a : c4061c.m9139a()) {
            abstractC4059a.m9126a(aVar);
            abstractC4059a.mo9127a(cVar);
        }
        this.f8435e = c4061c;
    }
}
