package com.baidu.p121b;

import android.content.Context;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.p121b.p122a.C4573a;
import com.baidu.p121b.p123b.AbstractC4585a;
import com.baidu.p121b.p123b.C4587c;
import com.baidu.p121b.p129d.C4615b;
import com.baidu.p121b.p130e.C4618a;
import com.baidu.p121b.p131f.C4620a;
import com.baidu.p121b.p131f.C4622c;
import com.baidu.speech.utils.cuid.util.DeviceId;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.b.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4624h {

    /* renamed from: b */
    private static String f10158b;

    /* renamed from: a */
    C4592c f10159a;

    /* renamed from: c */
    private Context f10160c;

    /* renamed from: d */
    private C4618a.a f10161d;

    /* renamed from: e */
    private C4587c f10162e;

    /* renamed from: com.baidu.b.h$a */
    public static class a {

        /* renamed from: a */
        public static final String[] f10163a = {ExifInterface.GPS_MEASUREMENT_INTERRUPTED, DeviceId.CUIDInfo.I_FIXED, "0"};

        /* renamed from: b */
        private String f10164b;

        /* renamed from: c */
        private String f10165c;

        /* renamed from: d */
        private String f10166d;

        /* renamed from: e */
        private long f10167e;

        /* renamed from: f */
        private String f10168f;

        /* renamed from: g */
        private int f10169g = 1;

        /* renamed from: b */
        public String m12608b() {
            String str = this.f10165c;
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f10164b);
            sb2.append("|");
            sb2.append(str);
            if (ExifInterface.GPS_MEASUREMENT_INTERRUPTED.equals(str)) {
                sb2.append(this.f10166d);
            }
            if (!TextUtils.isEmpty(this.f10168f)) {
                sb2.append(this.f10168f);
            }
            return sb2.toString().trim();
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f10169g == aVar.f10169g && this.f10164b.equals(aVar.f10164b) && this.f10165c.equals(aVar.f10165c) && this.f10166d.equals(aVar.f10166d) && ((str = this.f10168f) == (str2 = aVar.f10168f) || (str != null && str.equals(str2)))) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.f10164b, this.f10165c, this.f10166d, this.f10168f, Integer.valueOf(this.f10169g)});
        }

        /* renamed from: a */
        public String m12607a() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("dik", this.f10164b);
                jSONObject.put("v270fk", this.f10165c);
                jSONObject.put("cck", this.f10166d);
                jSONObject.put("vsk", this.f10169g);
                jSONObject.put("ctk", this.f10167e);
                jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_ENTITY_KEY, this.f10168f);
                return jSONObject.toString();
            } catch (JSONException e11) {
                C4622c.m12582a(e11);
                return null;
            }
        }
    }

    /* renamed from: a */
    public a m12597a() {
        a aVar;
        AbstractC4585a.d dVar = new AbstractC4585a.d();
        dVar.f10017a = true;
        List listM12420a = this.f10162e.m12420a();
        Collections.sort(listM12420a, AbstractC4585a.f10006a);
        List<C4584b> listM12467b = this.f10159a.m12467b(this.f10160c);
        if (listM12467b == null) {
            return null;
        }
        for (C4584b c4584b : listM12467b) {
            if (!c4584b.f10005d && c4584b.f10004c) {
                Iterator it = listM12420a.iterator();
                while (it.hasNext()) {
                    AbstractC4585a.e eVarMo12405a = ((AbstractC4585a) it.next()).mo12405a(c4584b.f10002a.packageName, dVar);
                    if (eVarMo12405a != null && eVarMo12405a.m12418b() && (aVar = eVarMo12405a.f10018a) != null) {
                        return aVar;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public static void m12595b(String str) {
        f10158b = str;
    }

    /* renamed from: d */
    private static String m12596d(String str) {
        try {
            return new C4620a("ABCDEFGHIJKLMNOPQRSTUVWXYZ234567=", false, false).m12579a(new C4573a().m12347a(str.getBytes("UTF-8")));
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public a m12598a(C4619f c4619f) {
        if (c4619f == null) {
            throw new IllegalArgumentException("arg non-nullable is expected");
        }
        a aVar = new a();
        aVar.f10167e = System.currentTimeMillis();
        aVar.f10169g = 1;
        try {
            aVar.f10165c = c4619f.f10149b.substring(0, 1);
            aVar.f10164b = c4619f.f10148a;
            aVar.f10166d = m12596d(c4619f.f10148a);
            for (String str : a.f10163a) {
                if (str.equals(aVar.f10165c)) {
                    return aVar;
                }
            }
            String str2 = c4619f.f10149b;
            if (str2 != null && str2.length() >= 2) {
                aVar.f10168f = c4619f.f10149b.substring(1);
            }
            return aVar;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public a m12599c(String str) throws NoSuchAlgorithmException {
        String strM12550a = C4615b.m12550a(("com.baidu" + m12593a(this.f10160c)).getBytes(), true);
        a aVar = new a();
        aVar.f10167e = System.currentTimeMillis();
        aVar.f10169g = 1;
        aVar.f10164b = strM12550a;
        aVar.f10165c = ExifInterface.LONGITUDE_EAST;
        aVar.f10166d = m12596d(strM12550a);
        aVar.f10168f = "RO";
        return aVar;
    }

    public C4624h(Context context, C4618a c4618a, C4592c c4592c) {
        if (context != null) {
            this.f10160c = context.getApplicationContext();
            C4618a.a aVarM12561a = c4618a.m12559b().m12561a("bohrium");
            this.f10161d = aVarM12561a;
            aVarM12561a.m12563a();
            this.f10159a = c4592c;
            m12594a(c4618a);
            return;
        }
        throw new NullPointerException("context should not be null!!!");
    }

    /* renamed from: a */
    public static a m12591a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("dik", "");
            String strOptString2 = jSONObject.optString("cck", "");
            long jOptLong = jSONObject.optLong("ctk", 0L);
            int iOptInt = jSONObject.optInt("vsk", 1);
            String strOptString3 = jSONObject.optString(SocializeProtocolConstants.PROTOCOL_KEY_ENTITY_KEY, "");
            String strOptString4 = jSONObject.optString("v270fk", ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
            if (!TextUtils.isEmpty(strOptString)) {
                a aVar = new a();
                aVar.f10164b = strOptString;
                aVar.f10166d = strOptString2;
                aVar.f10167e = jOptLong;
                aVar.f10169g = iOptInt;
                aVar.f10168f = strOptString3;
                aVar.f10165c = strOptString4;
                return aVar;
            }
        } catch (Exception e11) {
            C4622c.m12582a(e11);
        }
        return null;
    }

    /* renamed from: a */
    public static a m12592a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                String strM12596d = m12596d(str);
                long jCurrentTimeMillis = System.currentTimeMillis();
                a aVar = new a();
                aVar.f10164b = str;
                aVar.f10166d = strM12596d;
                aVar.f10167e = jCurrentTimeMillis;
                aVar.f10169g = 1;
                aVar.f10168f = str3;
                aVar.f10165c = str2;
                return aVar;
            } catch (Exception e11) {
                C4622c.m12582a(e11);
            }
        }
        return null;
    }

    /* renamed from: a */
    private String m12593a(Context context) {
        String str = f10158b;
        return TextUtils.isEmpty(str) ? "123456" : str;
    }

    /* renamed from: a */
    private void m12594a(C4618a c4618a) {
        C4587c c4587c = new C4587c(new C4572a());
        AbstractC4585a.a aVar = new AbstractC4585a.a();
        aVar.f10011a = this.f10160c;
        aVar.f10012b = c4618a;
        AbstractC4585a.c cVar = new AbstractC4585a.c();
        for (AbstractC4585a abstractC4585a : c4587c.m12420a()) {
            abstractC4585a.m12407a(aVar);
            abstractC4585a.mo12408a(cVar);
        }
        this.f10162e = c4587c;
    }
}
