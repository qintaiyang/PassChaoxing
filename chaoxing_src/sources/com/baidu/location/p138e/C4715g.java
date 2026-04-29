package com.baidu.location.p138e;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import androidx.activity.C0264s;
import com.baidu.location.Address;
import com.baidu.location.Jni;
import com.baidu.location.Poi;
import com.chaoxing.mobile.rklive.C21707e;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p584ft.C33144d;

@NBSInstrumented
/* renamed from: com.baidu.location.e.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class C4715g {

    /* renamed from: b */
    private static final double[] f11371b = {45.0d, 135.0d, 225.0d, 315.0d};

    /* renamed from: a */
    private final C4712d f11372a;

    /* renamed from: c */
    private final int f11373c;

    /* renamed from: d */
    private final SQLiteDatabase f11374d;

    /* renamed from: e */
    private int f11375e = -1;

    /* renamed from: f */
    private int f11376f = -1;

    /* renamed from: com.baidu.location.e.g$a */
    public static final class a {

        /* renamed from: a */
        private double f11377a;

        /* renamed from: b */
        private double f11378b;

        private a(double d11, double d12) {
            this.f11377a = d11;
            this.f11378b = d12;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'a' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* renamed from: com.baidu.location.e.g$b */
    public static abstract class b {

        /* renamed from: a */
        public static final b f11379a;

        /* renamed from: b */
        public static final b f11380b;

        /* renamed from: c */
        public static final b f11381c;

        /* renamed from: d */
        public static final b f11382d;

        /* renamed from: j */
        private static final /* synthetic */ b[] f11383j;

        /* renamed from: e */
        private final int f11384e;

        /* renamed from: f */
        private final String f11385f;

        /* renamed from: g */
        private final String f11386g;

        /* renamed from: h */
        private final String f11387h;

        /* renamed from: i */
        private final int f11388i;

        private b(String str, int i11, String str2, String str3, String str4, int i12, int i13) {
            this.f11385f = str2;
            this.f11386g = str3;
            this.f11387h = str4;
            this.f11384e = i12;
            this.f11388i = i13;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public String m13471a(int i11, double d11, double d12) {
            HashSet hashSet = new HashSet();
            hashSet.add(C4715g.m13458b(i11, d11, d12));
            int i12 = this.f11384e;
            double d13 = i12 * 1.414d;
            if (i12 > 0) {
                for (int i13 = 0; i13 < C4715g.f11371b.length; i13++) {
                    double[] dArrM13459b = C4715g.m13459b(d12, d11, d13, C4715g.f11371b[i13]);
                    hashSet.add(C4715g.m13458b(i11, dArrM13459b[1], dArrM13459b[0]));
                }
            }
            StringBuffer stringBuffer = new StringBuffer();
            Iterator it = hashSet.iterator();
            boolean z11 = true;
            while (it.hasNext()) {
                String str = (String) it.next();
                if (z11) {
                    z11 = false;
                } else {
                    stringBuffer.append(',');
                }
                stringBuffer.append("\"");
                stringBuffer.append(str);
                stringBuffer.append("\"");
            }
            return String.format("SELECT * FROM %s WHERE gridkey IN (%s);", this.f11385f, stringBuffer.toString());
        }

        /* renamed from: a */
        public abstract List<String> mo13481a(JSONObject jSONObject, String str, int i11);

        static {
            int i11 = 1000;
            b bVar = new b("AREA", 0, "RGCAREA", "area", "addrv", 0, i11) { // from class: com.baidu.location.e.g.b.1
                /* JADX WARN: Removed duplicated region for block: B:45:0x00fe  */
                /* JADX WARN: Removed duplicated region for block: B:49:0x010a  */
                /* JADX WARN: Removed duplicated region for block: B:64:0x0191  */
                /* JADX WARN: Removed duplicated region for block: B:67:0x01b9  */
                @Override // com.baidu.location.p138e.C4715g.b
                /* renamed from: a */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public List<String> mo13481a(JSONObject jSONObject, String str, int i12) throws JSONException {
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    String str6;
                    String str7;
                    String string;
                    String string2;
                    String string3;
                    String string4;
                    String string5;
                    String str8 = "dist";
                    String str9 = SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT;
                    String str10 = "ctc";
                    String str11 = "prov";
                    String str12 = "cyc";
                    String str13 = "cy";
                    Iterator itKeys = jSONObject.keys();
                    StringBuffer stringBuffer = new StringBuffer();
                    StringBuffer stringBuffer2 = new StringBuffer();
                    ArrayList arrayList = new ArrayList();
                    int i13 = 0;
                    while (itKeys.hasNext()) {
                        String str14 = (String) itKeys.next();
                        try {
                            JSONObject jSONObject2 = jSONObject.getJSONObject(str14);
                            String string6 = null;
                            if (jSONObject2.has(str13)) {
                                try {
                                    str7 = str13;
                                    string = jSONObject2.getString(str13);
                                } catch (JSONException unused) {
                                    str2 = str8;
                                    str3 = str9;
                                    str4 = str10;
                                    str5 = str11;
                                    str6 = str12;
                                    str7 = str13;
                                    if (i13 % 50 != 49) {
                                    }
                                    i13++;
                                    str13 = str7;
                                    str8 = str2;
                                    str12 = str6;
                                    str11 = str5;
                                    str10 = str4;
                                    str9 = str3;
                                }
                            } else {
                                str7 = str13;
                                string = null;
                            }
                            try {
                                if (jSONObject2.has(str12)) {
                                    try {
                                        str6 = str12;
                                        string2 = jSONObject2.getString(str12);
                                    } catch (JSONException unused2) {
                                        str2 = str8;
                                        str3 = str9;
                                        str4 = str10;
                                        str5 = str11;
                                        str6 = str12;
                                        if (i13 % 50 != 49) {
                                        }
                                        i13++;
                                        str13 = str7;
                                        str8 = str2;
                                        str12 = str6;
                                        str11 = str5;
                                        str10 = str4;
                                        str9 = str3;
                                    }
                                } else {
                                    str6 = str12;
                                    string2 = null;
                                }
                                try {
                                    if (jSONObject2.has(str11)) {
                                        try {
                                            str5 = str11;
                                            string3 = jSONObject2.getString(str11);
                                        } catch (JSONException unused3) {
                                            str2 = str8;
                                            str3 = str9;
                                            str4 = str10;
                                            str5 = str11;
                                            if (i13 % 50 != 49) {
                                            }
                                            i13++;
                                            str13 = str7;
                                            str8 = str2;
                                            str12 = str6;
                                            str11 = str5;
                                            str10 = str4;
                                            str9 = str3;
                                        }
                                    } else {
                                        str5 = str11;
                                        string3 = null;
                                    }
                                    try {
                                        if (jSONObject2.has(str10)) {
                                            try {
                                                str4 = str10;
                                                string4 = jSONObject2.getString(str10);
                                            } catch (JSONException unused4) {
                                                str2 = str8;
                                                str3 = str9;
                                                str4 = str10;
                                                if (i13 % 50 != 49) {
                                                }
                                                i13++;
                                                str13 = str7;
                                                str8 = str2;
                                                str12 = str6;
                                                str11 = str5;
                                                str10 = str4;
                                                str9 = str3;
                                            }
                                        } else {
                                            str4 = str10;
                                            string4 = null;
                                        }
                                        try {
                                            if (jSONObject2.has(str9)) {
                                                try {
                                                    str3 = str9;
                                                    string5 = jSONObject2.getString(str9);
                                                } catch (JSONException unused5) {
                                                    str2 = str8;
                                                    str3 = str9;
                                                    if (i13 % 50 != 49) {
                                                    }
                                                    i13++;
                                                    str13 = str7;
                                                    str8 = str2;
                                                    str12 = str6;
                                                    str11 = str5;
                                                    str10 = str4;
                                                    str9 = str3;
                                                }
                                            } else {
                                                str3 = str9;
                                                string5 = null;
                                            }
                                            try {
                                                if (jSONObject2.has(str8)) {
                                                    try {
                                                        string6 = jSONObject2.getString(str8);
                                                        String str15 = string6;
                                                        if (stringBuffer.length() <= 0) {
                                                            str2 = str8;
                                                            try {
                                                                stringBuffer.append(",");
                                                            } catch (JSONException unused6) {
                                                                if (i13 % 50 != 49) {
                                                                }
                                                                i13++;
                                                                str13 = str7;
                                                                str8 = str2;
                                                                str12 = str6;
                                                                str11 = str5;
                                                                str10 = str4;
                                                                str9 = str3;
                                                            }
                                                        } else {
                                                            str2 = str8;
                                                        }
                                                    } catch (JSONException unused7) {
                                                        str2 = str8;
                                                        if (i13 % 50 != 49) {
                                                        }
                                                        i13++;
                                                        str13 = str7;
                                                        str8 = str2;
                                                        str12 = str6;
                                                        str11 = str5;
                                                        str10 = str4;
                                                        str9 = str3;
                                                    }
                                                    try {
                                                        stringBuffer.append("(\"");
                                                        stringBuffer.append(str14);
                                                        stringBuffer.append("\",\"");
                                                        stringBuffer.append(string);
                                                        stringBuffer.append("\",\"");
                                                        stringBuffer.append(string2);
                                                        stringBuffer.append("\",\"");
                                                        stringBuffer.append(string3);
                                                        stringBuffer.append("\",\"");
                                                        stringBuffer.append(string5);
                                                        stringBuffer.append("\",\"");
                                                        stringBuffer.append(string4);
                                                        stringBuffer.append("\",\"");
                                                        stringBuffer.append(str15);
                                                        stringBuffer.append("\",");
                                                        stringBuffer.append(System.currentTimeMillis() / 1000);
                                                        stringBuffer.append(",\"\")");
                                                        try {
                                                            b.m13478b(stringBuffer2, str14, str, 0);
                                                        } catch (JSONException unused8) {
                                                            if (i13 % 50 != 49) {
                                                            }
                                                            i13++;
                                                            str13 = str7;
                                                            str8 = str2;
                                                            str12 = str6;
                                                            str11 = str5;
                                                            str10 = str4;
                                                            str9 = str3;
                                                        }
                                                    } catch (JSONException unused9) {
                                                        if (i13 % 50 != 49) {
                                                        }
                                                        i13++;
                                                        str13 = str7;
                                                        str8 = str2;
                                                        str12 = str6;
                                                        str11 = str5;
                                                        str10 = str4;
                                                        str9 = str3;
                                                    }
                                                } else {
                                                    String str152 = string6;
                                                    if (stringBuffer.length() <= 0) {
                                                    }
                                                    stringBuffer.append("(\"");
                                                    stringBuffer.append(str14);
                                                    stringBuffer.append("\",\"");
                                                    stringBuffer.append(string);
                                                    stringBuffer.append("\",\"");
                                                    stringBuffer.append(string2);
                                                    stringBuffer.append("\",\"");
                                                    stringBuffer.append(string3);
                                                    stringBuffer.append("\",\"");
                                                    stringBuffer.append(string5);
                                                    stringBuffer.append("\",\"");
                                                    stringBuffer.append(string4);
                                                    stringBuffer.append("\",\"");
                                                    stringBuffer.append(str152);
                                                    stringBuffer.append("\",");
                                                    stringBuffer.append(System.currentTimeMillis() / 1000);
                                                    stringBuffer.append(",\"\")");
                                                    b.m13478b(stringBuffer2, str14, str, 0);
                                                }
                                            } catch (JSONException unused10) {
                                                str2 = str8;
                                            }
                                        } catch (JSONException unused11) {
                                            str2 = str8;
                                            str3 = str9;
                                        }
                                    } catch (JSONException unused12) {
                                        str2 = str8;
                                        str3 = str9;
                                        str4 = str10;
                                    }
                                } catch (JSONException unused13) {
                                    str2 = str8;
                                    str3 = str9;
                                    str4 = str10;
                                    str5 = str11;
                                }
                            } catch (JSONException unused14) {
                                str2 = str8;
                                str3 = str9;
                                str4 = str10;
                                str5 = str11;
                                str6 = str12;
                            }
                        } catch (JSONException unused15) {
                            str2 = str8;
                            str3 = str9;
                            str4 = str10;
                            str5 = str11;
                            str6 = str12;
                            str7 = str13;
                        }
                        if (i13 % 50 != 49 && stringBuffer.length() > 0) {
                            Locale locale = Locale.US;
                            arrayList.add(String.format(locale, "INSERT OR REPLACE INTO %s VALUES %s", "RGCAREA", stringBuffer));
                            arrayList.add(String.format(locale, "INSERT OR REPLACE INTO %s VALUES %s", "RGCUPDATE", stringBuffer2));
                            stringBuffer.setLength(0);
                        }
                        i13++;
                        str13 = str7;
                        str8 = str2;
                        str12 = str6;
                        str11 = str5;
                        str10 = str4;
                        str9 = str3;
                    }
                    if (stringBuffer.length() > 0) {
                        Locale locale2 = Locale.US;
                        arrayList.add(String.format(locale2, "INSERT OR REPLACE INTO %s VALUES %s", "RGCAREA", stringBuffer));
                        arrayList.add(String.format(locale2, "INSERT OR REPLACE INTO %s VALUES %s", "RGCUPDATE", stringBuffer2));
                        stringBuffer.setLength(0);
                    }
                    arrayList.add(String.format(Locale.US, "DELETE FROM RGCAREA WHERE gridkey NOT IN (SELECT gridkey FROM RGCAREA LIMIT %d);", Integer.valueOf(i12)));
                    return arrayList;
                }
            };
            f11379a = bVar;
            b bVar2 = new b("ROAD", 1, "RGCROAD", "road", "addrv", i11, 10000) { // from class: com.baidu.location.e.g.b.2
                /* JADX WARN: Removed duplicated region for block: B:115:0x018d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:67:0x016f  */
                @Override // com.baidu.location.p138e.C4715g.b
                /* renamed from: a */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public List<String> mo13481a(JSONObject jSONObject, String str, int i12) throws JSONException {
                    char c11;
                    JSONArray jSONArray;
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    String str6;
                    Iterator it;
                    String str7;
                    String str8;
                    String str9;
                    String str10;
                    String str11;
                    Iterator it2;
                    JSONObject jSONObject2;
                    String string;
                    Double dValueOf;
                    Double dValueOf2;
                    Double dValueOf3;
                    Double dValueOf4;
                    String str12 = "y2";
                    String str13 = "x2";
                    String str14 = "y1";
                    String str15 = "x1";
                    String str16 = "st";
                    Iterator itKeys = jSONObject.keys();
                    ArrayList arrayList = new ArrayList();
                    StringBuffer stringBuffer = new StringBuffer();
                    while (true) {
                        int i13 = 0;
                        if (!itKeys.hasNext()) {
                            break;
                        }
                        StringBuffer stringBuffer2 = new StringBuffer();
                        String str17 = (String) itKeys.next();
                        b.m13478b(stringBuffer, str17, str, 0);
                        try {
                            jSONArray = jSONObject.getJSONArray(str17);
                        } catch (JSONException unused) {
                            jSONArray = null;
                        }
                        if (jSONArray != null) {
                            while (i13 < jSONArray.length()) {
                                try {
                                    jSONObject2 = jSONArray.getJSONObject(i13);
                                    if (jSONObject2.has(str16)) {
                                        try {
                                            str11 = str16;
                                            string = jSONObject2.getString(str16);
                                        } catch (JSONException unused2) {
                                            str7 = str12;
                                            str8 = str13;
                                            str9 = str14;
                                            str10 = str15;
                                            str11 = str16;
                                        }
                                    } else {
                                        str11 = str16;
                                        string = null;
                                    }
                                    try {
                                        if (jSONObject2.has(str15)) {
                                            try {
                                                str10 = str15;
                                                dValueOf = Double.valueOf(jSONObject2.getDouble(str15));
                                            } catch (JSONException unused3) {
                                                str7 = str12;
                                                str8 = str13;
                                                str9 = str14;
                                                str10 = str15;
                                            }
                                        } else {
                                            str10 = str15;
                                            dValueOf = null;
                                        }
                                        try {
                                            if (jSONObject2.has(str14)) {
                                                try {
                                                    str9 = str14;
                                                    dValueOf2 = Double.valueOf(jSONObject2.getDouble(str14));
                                                } catch (JSONException unused4) {
                                                    str7 = str12;
                                                    str8 = str13;
                                                    str9 = str14;
                                                }
                                            } else {
                                                str9 = str14;
                                                dValueOf2 = null;
                                            }
                                            try {
                                                if (jSONObject2.has(str13)) {
                                                    try {
                                                        str8 = str13;
                                                        dValueOf3 = Double.valueOf(jSONObject2.getDouble(str13));
                                                    } catch (JSONException unused5) {
                                                        str7 = str12;
                                                        str8 = str13;
                                                    }
                                                } else {
                                                    str8 = str13;
                                                    dValueOf3 = null;
                                                }
                                            } catch (JSONException unused6) {
                                                str7 = str12;
                                                str8 = str13;
                                            }
                                        } catch (JSONException unused7) {
                                            str7 = str12;
                                            str8 = str13;
                                            str9 = str14;
                                        }
                                    } catch (JSONException unused8) {
                                        str7 = str12;
                                        str8 = str13;
                                        str9 = str14;
                                        str10 = str15;
                                    }
                                } catch (JSONException unused9) {
                                    str7 = str12;
                                    str8 = str13;
                                    str9 = str14;
                                    str10 = str15;
                                    str11 = str16;
                                }
                                try {
                                    if (jSONObject2.has(str12)) {
                                        try {
                                            dValueOf4 = Double.valueOf(jSONObject2.getDouble(str12));
                                        } catch (JSONException unused10) {
                                        }
                                    } else {
                                        dValueOf4 = null;
                                    }
                                } catch (JSONException unused11) {
                                    str7 = str12;
                                    it2 = itKeys;
                                    if (i13 % 50 != 49) {
                                    }
                                    i13++;
                                    str16 = str11;
                                    str15 = str10;
                                    str14 = str9;
                                    str13 = str8;
                                    itKeys = it2;
                                    str12 = str7;
                                }
                                if (string == null || dValueOf == null || dValueOf2 == null || dValueOf3 == null || dValueOf4 == null) {
                                    str7 = str12;
                                } else {
                                    str7 = str12;
                                    if (stringBuffer2.length() > 0) {
                                        try {
                                            stringBuffer2.append(",");
                                        } catch (JSONException unused12) {
                                        }
                                    }
                                    it2 = itKeys;
                                    try {
                                        stringBuffer2.append("(NULL,\"");
                                        stringBuffer2.append(str17);
                                        stringBuffer2.append("\",\"");
                                        stringBuffer2.append(string);
                                        stringBuffer2.append("\",");
                                        stringBuffer2.append(dValueOf);
                                        stringBuffer2.append(",");
                                        stringBuffer2.append(dValueOf2);
                                        stringBuffer2.append(",");
                                        stringBuffer2.append(dValueOf3);
                                        stringBuffer2.append(",");
                                        stringBuffer2.append(dValueOf4);
                                        stringBuffer2.append(")");
                                    } catch (JSONException unused13) {
                                        if (i13 % 50 != 49) {
                                        }
                                        i13++;
                                        str16 = str11;
                                        str15 = str10;
                                        str14 = str9;
                                        str13 = str8;
                                        itKeys = it2;
                                        str12 = str7;
                                    }
                                    if (i13 % 50 != 49 && stringBuffer2.length() > 0) {
                                        arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCROAD", stringBuffer2.toString()));
                                        stringBuffer2.setLength(0);
                                    }
                                    i13++;
                                    str16 = str11;
                                    str15 = str10;
                                    str14 = str9;
                                    str13 = str8;
                                    itKeys = it2;
                                    str12 = str7;
                                }
                                it2 = itKeys;
                                if (i13 % 50 != 49) {
                                }
                                i13++;
                                str16 = str11;
                                str15 = str10;
                                str14 = str9;
                                str13 = str8;
                                itKeys = it2;
                                str12 = str7;
                            }
                            str2 = str12;
                            str3 = str13;
                            str4 = str14;
                            str5 = str15;
                            str6 = str16;
                            it = itKeys;
                            if (stringBuffer2.length() > 0) {
                                arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCROAD", stringBuffer2.toString()));
                            }
                        } else {
                            str2 = str12;
                            str3 = str13;
                            str4 = str14;
                            str5 = str15;
                            str6 = str16;
                            it = itKeys;
                        }
                        str16 = str6;
                        str15 = str5;
                        str14 = str4;
                        str13 = str3;
                        itKeys = it;
                        str12 = str2;
                    }
                    if (stringBuffer.length() > 0) {
                        c11 = 0;
                        arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCUPDATE", stringBuffer));
                    } else {
                        c11 = 0;
                    }
                    Locale locale = Locale.US;
                    Object[] objArr = new Object[1];
                    objArr[c11] = Integer.valueOf(i12);
                    arrayList.add(String.format(locale, "DELETE FROM RGCROAD WHERE _id NOT IN (SELECT _id FROM RGCROAD LIMIT %d);", objArr));
                    return arrayList;
                }
            };
            f11380b = bVar2;
            b bVar3 = new b("SITE", 2, "RGCSITE", "site", "addrv", 100, C33144d.f127404d) { // from class: com.baidu.location.e.g.b.3
                /* JADX WARN: Removed duplicated region for block: B:54:0x0125  */
                /* JADX WARN: Removed duplicated region for block: B:98:0x0143 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
                @Override // com.baidu.location.p138e.C4715g.b
                /* renamed from: a */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public List<String> mo13481a(JSONObject jSONObject, String str, int i12) throws JSONException {
                    char c11;
                    JSONArray jSONArray;
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    Iterator it;
                    String str6;
                    String str7;
                    String str8;
                    String str9;
                    Iterator it2;
                    String string;
                    String string2;
                    Double dValueOf;
                    Double dValueOf2;
                    String str10 = "y";
                    String str11 = "x";
                    String str12 = "stn";
                    String str13 = "st";
                    Iterator itKeys = jSONObject.keys();
                    ArrayList arrayList = new ArrayList();
                    StringBuffer stringBuffer = new StringBuffer();
                    while (true) {
                        int i13 = 0;
                        if (!itKeys.hasNext()) {
                            break;
                        }
                        StringBuffer stringBuffer2 = new StringBuffer();
                        String str14 = (String) itKeys.next();
                        b.m13478b(stringBuffer, str14, str, 0);
                        try {
                            jSONArray = jSONObject.getJSONArray(str14);
                        } catch (JSONException unused) {
                            jSONArray = null;
                        }
                        if (jSONArray != null) {
                            while (i13 < jSONArray.length()) {
                                try {
                                    JSONObject jSONObject2 = jSONArray.getJSONObject(i13);
                                    if (jSONObject2.has(str13)) {
                                        try {
                                            str9 = str13;
                                            string = jSONObject2.getString(str13);
                                        } catch (JSONException unused2) {
                                            str6 = str10;
                                            str7 = str11;
                                            str8 = str12;
                                            str9 = str13;
                                            it2 = itKeys;
                                            if (i13 % 50 != 49) {
                                            }
                                            i13++;
                                            str13 = str9;
                                            str12 = str8;
                                            str11 = str7;
                                            itKeys = it2;
                                            str10 = str6;
                                        }
                                    } else {
                                        str9 = str13;
                                        string = null;
                                    }
                                    try {
                                        if (jSONObject2.has(str12)) {
                                            try {
                                                str8 = str12;
                                                string2 = jSONObject2.getString(str12);
                                            } catch (JSONException unused3) {
                                                str6 = str10;
                                                str7 = str11;
                                                str8 = str12;
                                                it2 = itKeys;
                                                if (i13 % 50 != 49) {
                                                }
                                                i13++;
                                                str13 = str9;
                                                str12 = str8;
                                                str11 = str7;
                                                itKeys = it2;
                                                str10 = str6;
                                            }
                                        } else {
                                            str8 = str12;
                                            string2 = null;
                                        }
                                        try {
                                            if (jSONObject2.has(str11)) {
                                                try {
                                                    str7 = str11;
                                                    dValueOf = Double.valueOf(jSONObject2.getDouble(str11));
                                                } catch (JSONException unused4) {
                                                    str6 = str10;
                                                    str7 = str11;
                                                    it2 = itKeys;
                                                    if (i13 % 50 != 49) {
                                                    }
                                                    i13++;
                                                    str13 = str9;
                                                    str12 = str8;
                                                    str11 = str7;
                                                    itKeys = it2;
                                                    str10 = str6;
                                                }
                                            } else {
                                                str7 = str11;
                                                dValueOf = null;
                                            }
                                            try {
                                                if (jSONObject2.has(str10)) {
                                                    try {
                                                        dValueOf2 = Double.valueOf(jSONObject2.getDouble(str10));
                                                    } catch (JSONException unused5) {
                                                        str6 = str10;
                                                        it2 = itKeys;
                                                        if (i13 % 50 != 49) {
                                                        }
                                                        i13++;
                                                        str13 = str9;
                                                        str12 = str8;
                                                        str11 = str7;
                                                        itKeys = it2;
                                                        str10 = str6;
                                                    }
                                                } else {
                                                    dValueOf2 = null;
                                                }
                                                str6 = str10;
                                                if (stringBuffer2.length() > 0) {
                                                    try {
                                                        stringBuffer2.append(",");
                                                    } catch (JSONException unused6) {
                                                        it2 = itKeys;
                                                        if (i13 % 50 != 49) {
                                                        }
                                                        i13++;
                                                        str13 = str9;
                                                        str12 = str8;
                                                        str11 = str7;
                                                        itKeys = it2;
                                                        str10 = str6;
                                                    }
                                                }
                                                it2 = itKeys;
                                                try {
                                                    stringBuffer2.append("(NULL,\"");
                                                    stringBuffer2.append(str14);
                                                    stringBuffer2.append("\",\"");
                                                    stringBuffer2.append(string);
                                                    stringBuffer2.append("\",\"");
                                                    stringBuffer2.append(string2);
                                                    stringBuffer2.append("\",");
                                                    stringBuffer2.append(dValueOf);
                                                    stringBuffer2.append(",");
                                                    stringBuffer2.append(dValueOf2);
                                                    stringBuffer2.append(")");
                                                } catch (JSONException unused7) {
                                                    if (i13 % 50 != 49) {
                                                    }
                                                    i13++;
                                                    str13 = str9;
                                                    str12 = str8;
                                                    str11 = str7;
                                                    itKeys = it2;
                                                    str10 = str6;
                                                }
                                            } catch (JSONException unused8) {
                                                str6 = str10;
                                                it2 = itKeys;
                                                if (i13 % 50 != 49) {
                                                }
                                                i13++;
                                                str13 = str9;
                                                str12 = str8;
                                                str11 = str7;
                                                itKeys = it2;
                                                str10 = str6;
                                            }
                                        } catch (JSONException unused9) {
                                            str6 = str10;
                                            str7 = str11;
                                        }
                                    } catch (JSONException unused10) {
                                        str6 = str10;
                                        str7 = str11;
                                        str8 = str12;
                                    }
                                } catch (JSONException unused11) {
                                    str6 = str10;
                                    str7 = str11;
                                    str8 = str12;
                                    str9 = str13;
                                }
                                if (i13 % 50 != 49 && stringBuffer2.length() > 0) {
                                    arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCSITE", stringBuffer2.toString()));
                                    stringBuffer2.setLength(0);
                                }
                                i13++;
                                str13 = str9;
                                str12 = str8;
                                str11 = str7;
                                itKeys = it2;
                                str10 = str6;
                            }
                            str2 = str10;
                            str3 = str11;
                            str4 = str12;
                            str5 = str13;
                            it = itKeys;
                            if (stringBuffer2.length() > 0) {
                                arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCSITE", stringBuffer2.toString()));
                            }
                        } else {
                            str2 = str10;
                            str3 = str11;
                            str4 = str12;
                            str5 = str13;
                            it = itKeys;
                        }
                        str13 = str5;
                        str12 = str4;
                        str11 = str3;
                        itKeys = it;
                        str10 = str2;
                    }
                    if (stringBuffer.length() > 0) {
                        c11 = 0;
                        arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCUPDATE", stringBuffer));
                    } else {
                        c11 = 0;
                    }
                    Locale locale = Locale.US;
                    Object[] objArr = new Object[1];
                    objArr[c11] = Integer.valueOf(i12);
                    arrayList.add(String.format(locale, "DELETE FROM RGCSITE WHERE _id NOT IN (SELECT _id FROM RGCSITE LIMIT %d);", objArr));
                    return arrayList;
                }
            };
            f11381c = bVar3;
            b bVar4 = new b("POI", 3, "RGCPOI", "poi", "poiv", 1000, 5000) { // from class: com.baidu.location.e.g.b.4
                /* JADX WARN: Removed duplicated region for block: B:68:0x01a5  */
                /* JADX WARN: Removed duplicated region for block: B:69:0x01be  */
                @Override // com.baidu.location.p138e.C4715g.b
                /* renamed from: a */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public List<String> mo13481a(JSONObject jSONObject, String str, int i12) throws JSONException {
                    char c11;
                    JSONArray jSONArray;
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    String str6;
                    String str7;
                    Iterator it;
                    StringBuffer stringBuffer;
                    String str8;
                    String str9;
                    String str10;
                    String str11;
                    String str12;
                    String str13;
                    int i13;
                    JSONObject jSONObject2;
                    String string;
                    String string2;
                    String string3;
                    Integer numValueOf;
                    Double dValueOf;
                    Double dValueOf2;
                    String str14 = "y";
                    String str15 = "x";
                    String str16 = C21707e.f80136a;
                    String str17 = SocializeProtocolConstants.PROTOCOL_KEY_REQUEST_TYPE;
                    String str18 = "ne";
                    String str19 = "pid";
                    Iterator itKeys = jSONObject.keys();
                    ArrayList arrayList = new ArrayList();
                    StringBuffer stringBuffer2 = new StringBuffer();
                    while (itKeys.hasNext()) {
                        StringBuffer stringBuffer3 = new StringBuffer();
                        String str20 = (String) itKeys.next();
                        char c12 = 0;
                        b.m13478b(stringBuffer2, str20, str, 1);
                        try {
                            jSONArray = jSONObject.getJSONArray(str20);
                        } catch (JSONException unused) {
                            jSONArray = null;
                        }
                        if (jSONArray != null) {
                            it = itKeys;
                            stringBuffer = stringBuffer2;
                            int i14 = 0;
                            while (i14 < jSONArray.length()) {
                                try {
                                    jSONObject2 = jSONArray.getJSONObject(i14);
                                    if (jSONObject2.has(str19)) {
                                        try {
                                            str13 = str19;
                                            string = jSONObject2.getString(str19);
                                        } catch (JSONException unused2) {
                                            str8 = str14;
                                            str9 = str15;
                                            str10 = str16;
                                            str11 = str17;
                                            str12 = str18;
                                            str13 = str19;
                                            i13 = i14;
                                            if (i13 % 50 != 49) {
                                            }
                                            i14 = i13 + 1;
                                            str19 = str13;
                                            str18 = str12;
                                            str17 = str11;
                                            str16 = str10;
                                            str15 = str9;
                                            str14 = str8;
                                            c12 = 0;
                                        }
                                    } else {
                                        str13 = str19;
                                        string = null;
                                    }
                                    try {
                                        if (jSONObject2.has(str18)) {
                                            try {
                                                str12 = str18;
                                                string2 = jSONObject2.getString(str18);
                                            } catch (JSONException unused3) {
                                                str8 = str14;
                                                str9 = str15;
                                                str10 = str16;
                                                str11 = str17;
                                                str12 = str18;
                                                i13 = i14;
                                                if (i13 % 50 != 49) {
                                                }
                                                i14 = i13 + 1;
                                                str19 = str13;
                                                str18 = str12;
                                                str17 = str11;
                                                str16 = str10;
                                                str15 = str9;
                                                str14 = str8;
                                                c12 = 0;
                                            }
                                        } else {
                                            str12 = str18;
                                            string2 = null;
                                        }
                                        try {
                                            if (jSONObject2.has(str17)) {
                                                try {
                                                    str11 = str17;
                                                    string3 = jSONObject2.getString(str17);
                                                } catch (JSONException unused4) {
                                                    str8 = str14;
                                                    str9 = str15;
                                                    str10 = str16;
                                                    str11 = str17;
                                                    i13 = i14;
                                                    if (i13 % 50 != 49) {
                                                    }
                                                    i14 = i13 + 1;
                                                    str19 = str13;
                                                    str18 = str12;
                                                    str17 = str11;
                                                    str16 = str10;
                                                    str15 = str9;
                                                    str14 = str8;
                                                    c12 = 0;
                                                }
                                            } else {
                                                str11 = str17;
                                                string3 = null;
                                            }
                                            try {
                                                if (jSONObject2.has(str16)) {
                                                    try {
                                                        str10 = str16;
                                                        numValueOf = Integer.valueOf(jSONObject2.getInt(str16));
                                                    } catch (JSONException unused5) {
                                                        str8 = str14;
                                                        str9 = str15;
                                                        str10 = str16;
                                                        i13 = i14;
                                                        if (i13 % 50 != 49) {
                                                        }
                                                        i14 = i13 + 1;
                                                        str19 = str13;
                                                        str18 = str12;
                                                        str17 = str11;
                                                        str16 = str10;
                                                        str15 = str9;
                                                        str14 = str8;
                                                        c12 = 0;
                                                    }
                                                } else {
                                                    str10 = str16;
                                                    numValueOf = null;
                                                }
                                                try {
                                                    if (jSONObject2.has(str15)) {
                                                        try {
                                                            str9 = str15;
                                                            dValueOf = Double.valueOf(jSONObject2.getDouble(str15));
                                                        } catch (JSONException unused6) {
                                                            str8 = str14;
                                                            str9 = str15;
                                                            i13 = i14;
                                                            if (i13 % 50 != 49) {
                                                            }
                                                            i14 = i13 + 1;
                                                            str19 = str13;
                                                            str18 = str12;
                                                            str17 = str11;
                                                            str16 = str10;
                                                            str15 = str9;
                                                            str14 = str8;
                                                            c12 = 0;
                                                        }
                                                    } else {
                                                        str9 = str15;
                                                        dValueOf = null;
                                                    }
                                                } catch (JSONException unused7) {
                                                    str8 = str14;
                                                    str9 = str15;
                                                }
                                            } catch (JSONException unused8) {
                                                str8 = str14;
                                                str9 = str15;
                                                str10 = str16;
                                            }
                                        } catch (JSONException unused9) {
                                            str8 = str14;
                                            str9 = str15;
                                            str10 = str16;
                                            str11 = str17;
                                        }
                                    } catch (JSONException unused10) {
                                        str8 = str14;
                                        str9 = str15;
                                        str10 = str16;
                                        str11 = str17;
                                        str12 = str18;
                                    }
                                } catch (JSONException unused11) {
                                    str8 = str14;
                                    str9 = str15;
                                    str10 = str16;
                                    str11 = str17;
                                    str12 = str18;
                                    str13 = str19;
                                }
                                try {
                                    if (jSONObject2.has(str14)) {
                                        try {
                                            dValueOf2 = Double.valueOf(jSONObject2.getDouble(str14));
                                        } catch (JSONException unused12) {
                                            str8 = str14;
                                            i13 = i14;
                                            if (i13 % 50 != 49) {
                                            }
                                            i14 = i13 + 1;
                                            str19 = str13;
                                            str18 = str12;
                                            str17 = str11;
                                            str16 = str10;
                                            str15 = str9;
                                            str14 = str8;
                                            c12 = 0;
                                        }
                                    } else {
                                        dValueOf2 = null;
                                    }
                                    str8 = str14;
                                    if (stringBuffer3.length() > 0) {
                                        try {
                                            stringBuffer3.append(",");
                                        } catch (JSONException unused13) {
                                            i13 = i14;
                                            if (i13 % 50 != 49) {
                                            }
                                            i14 = i13 + 1;
                                            str19 = str13;
                                            str18 = str12;
                                            str17 = str11;
                                            str16 = str10;
                                            str15 = str9;
                                            str14 = str8;
                                            c12 = 0;
                                        }
                                    }
                                    i13 = i14;
                                    try {
                                        stringBuffer3.append("(\"");
                                        stringBuffer3.append(string);
                                        stringBuffer3.append("\",\"");
                                        stringBuffer3.append(str20);
                                        stringBuffer3.append("\",\"");
                                        stringBuffer3.append(string2);
                                        stringBuffer3.append("\",\"");
                                        stringBuffer3.append(string3);
                                        stringBuffer3.append("\",");
                                        stringBuffer3.append(dValueOf);
                                        stringBuffer3.append(",");
                                        stringBuffer3.append(dValueOf2);
                                        stringBuffer3.append(",");
                                        stringBuffer3.append(numValueOf);
                                        stringBuffer3.append(")");
                                    } catch (JSONException unused14) {
                                        if (i13 % 50 != 49) {
                                        }
                                        i14 = i13 + 1;
                                        str19 = str13;
                                        str18 = str12;
                                        str17 = str11;
                                        str16 = str10;
                                        str15 = str9;
                                        str14 = str8;
                                        c12 = 0;
                                    }
                                } catch (JSONException unused15) {
                                    str8 = str14;
                                    i13 = i14;
                                    if (i13 % 50 != 49) {
                                    }
                                    i14 = i13 + 1;
                                    str19 = str13;
                                    str18 = str12;
                                    str17 = str11;
                                    str16 = str10;
                                    str15 = str9;
                                    str14 = str8;
                                    c12 = 0;
                                }
                                if (i13 % 50 != 49) {
                                    Locale locale = Locale.US;
                                    String string4 = stringBuffer3.toString();
                                    Object[] objArr = new Object[2];
                                    objArr[c12] = "RGCPOI";
                                    objArr[1] = string4;
                                    arrayList.add(String.format(locale, "INSERT OR REPLACE INTO %s VALUES %s", objArr));
                                    stringBuffer3.setLength(0);
                                }
                                i14 = i13 + 1;
                                str19 = str13;
                                str18 = str12;
                                str17 = str11;
                                str16 = str10;
                                str15 = str9;
                                str14 = str8;
                                c12 = 0;
                            }
                            str2 = str14;
                            str3 = str15;
                            str4 = str16;
                            str5 = str17;
                            str6 = str18;
                            str7 = str19;
                            if (stringBuffer3.length() > 0) {
                                arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCPOI", stringBuffer3.toString()));
                            }
                        } else {
                            str2 = str14;
                            str3 = str15;
                            str4 = str16;
                            str5 = str17;
                            str6 = str18;
                            str7 = str19;
                            it = itKeys;
                            stringBuffer = stringBuffer2;
                        }
                        itKeys = it;
                        stringBuffer2 = stringBuffer;
                        str19 = str7;
                        str18 = str6;
                        str17 = str5;
                        str16 = str4;
                        str15 = str3;
                        str14 = str2;
                    }
                    StringBuffer stringBuffer4 = stringBuffer2;
                    if (stringBuffer4.length() > 0) {
                        c11 = 0;
                        arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCUPDATE", stringBuffer4));
                    } else {
                        c11 = 0;
                    }
                    Locale locale2 = Locale.US;
                    Object[] objArr2 = new Object[1];
                    objArr2[c11] = Integer.valueOf(i12);
                    arrayList.add(String.format(locale2, "DELETE FROM RGCPOI WHERE pid NOT IN (SELECT pid FROM RGCPOI LIMIT %d);", objArr2));
                    return arrayList;
                }
            };
            f11382d = bVar4;
            f11383j = new b[]{bVar, bVar2, bVar3, bVar4};
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static void m13478b(StringBuffer stringBuffer, String str, String str2, int i11) {
            if (stringBuffer.length() > 0) {
                stringBuffer.append(",");
            }
            stringBuffer.append("(\"");
            stringBuffer.append(str);
            stringBuffer.append("\",\"");
            stringBuffer.append(str2);
            stringBuffer.append("\",");
            stringBuffer.append(i11);
            stringBuffer.append(",");
            stringBuffer.append(System.currentTimeMillis() / 86400000);
            stringBuffer.append(")");
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f11383j.clone();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public String m13475a(JSONObject jSONObject) {
            Iterator itKeys = jSONObject.keys();
            StringBuffer stringBuffer = new StringBuffer();
            while (itKeys.hasNext()) {
                String str = (String) itKeys.next();
                if (stringBuffer.length() != 0) {
                    stringBuffer.append(",");
                }
                stringBuffer.append("\"");
                stringBuffer.append(str);
                stringBuffer.append("\"");
            }
            return String.format(Locale.US, "DELETE FROM %s WHERE gridkey IN (%s)", this.f11385f, stringBuffer);
        }
    }

    /* renamed from: a */
    private double m13454a(double d11, double d12, double d13, double d14, double d15, double d16) {
        double d17 = d15 - d13;
        double d18 = d11 - d13;
        double d19 = d16 - d14;
        double d21 = d12 - d14;
        double d22 = (d17 * d18) + (d19 * d21);
        if (d22 <= 0.0d) {
            return Math.sqrt((d18 * d18) + (d21 * d21));
        }
        double d23 = (d17 * d17) + (d19 * d19);
        if (d22 >= d23) {
            double d24 = d11 - d15;
            double d25 = d12 - d16;
            return Math.sqrt((d24 * d24) + (d25 * d25));
        }
        double d26 = d22 / d23;
        double d27 = d11 - (d13 + (d17 * d26));
        double d28 = (d14 + (d19 * d26)) - d12;
        return Math.sqrt((d27 * d27) + (d28 * d28));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m13458b(int i11, double d11, double d12) {
        double d13;
        a aVar;
        int i12 = i11 * 5;
        char[] cArr = new char[i11 + 1];
        a aVar2 = new a(90.0d, -90.0d);
        a aVar3 = new a(180.0d, -180.0d);
        int i13 = 1;
        int i14 = 1;
        boolean z11 = true;
        int i15 = 0;
        while (i14 <= i12) {
            if (z11) {
                d13 = d11;
                aVar = aVar3;
            } else {
                d13 = d12;
                aVar = aVar2;
            }
            double d14 = (aVar.f11378b + aVar.f11377a) / 2.0d;
            i15 <<= i13;
            if (((int) (d13 * 1000000.0d)) > ((int) (d14 * 1000000.0d))) {
                aVar.f11378b = d14;
                i15 |= 1;
            } else {
                aVar.f11377a = d14;
            }
            if (i14 % 5 == 0) {
                cArr[(i14 / 5) - 1] = "0123456789bcdefghjkmnpqrstuvwxyz".charAt(i15);
                i15 = 0;
            }
            z11 = !z11;
            i14++;
            i13 = 1;
        }
        cArr[i11] = 0;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i16 = 0; i16 < i11; i16++) {
            stringBuffer.append(cArr[i16]);
        }
        return stringBuffer.toString();
    }

    /* renamed from: c */
    private double m13460c(double d11, double d12, double d13, double d14) {
        double d15 = d14 - d12;
        double d16 = d13 - d11;
        double radians = Math.toRadians(d11);
        Math.toRadians(d12);
        double radians2 = Math.toRadians(d13);
        Math.toRadians(d14);
        double radians3 = Math.toRadians(d15);
        double radians4 = Math.toRadians(d16) / 2.0d;
        double d17 = radians3 / 2.0d;
        double dSin = (Math.sin(radians4) * Math.sin(radians4)) + (Math.cos(radians) * Math.cos(radians2) * Math.sin(d17) * Math.sin(d17));
        return Math.atan2(Math.sqrt(dSin), Math.sqrt(1.0d - dSin)) * 2.0d * 6378137.0d;
    }

    /* renamed from: a */
    private static int m13455a(int i11, int i12) {
        double d11;
        int i13;
        if (100 > i12) {
            d11 = -0.1d;
            i13 = 60000;
        } else if (500 > i12) {
            d11 = -0.75d;
            i13 = 55500;
        } else {
            d11 = -0.5d;
            i13 = 0;
        }
        return ((int) ((d11 * i12) + i13)) + i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cc  */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.baidu.location.Poi] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<Poi> m13465b(double d11, double d12) {
        Cursor cursor;
        C4715g c4715g = this;
        ArrayList arrayList = new ArrayList();
        String strM13471a = b.f11382d.m13471a(c4715g.f11373c, d11, d12);
        Cursor cursor2 = null;
        try {
            SQLiteDatabase sQLiteDatabase = c4715g.f11374d;
            Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(strM13471a, null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, strM13471a, null);
            try {
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        cursor = null;
                        int i11 = 0;
                        while (!cursorRawQuery.isAfterLast()) {
                            try {
                                String string = cursorRawQuery.getString(0);
                                String string2 = cursorRawQuery.getString(2);
                                double d13 = cursorRawQuery.getDouble(4);
                                double d14 = cursorRawQuery.getDouble(5);
                                int i12 = cursorRawQuery.getInt(6);
                                double dM13460c = c4715g.m13460c(d12, d11, d14, d13);
                                if (dM13460c < b.f11382d.f11384e) {
                                    ?? poi = new Poi(new String(Base64.decode(string.getBytes(), 0)), new String(Base64.decode(string2.getBytes(), 0)), 1.0d, "", "");
                                    int iM13455a = m13455a(i12, Math.round((float) dM13460c));
                                    if (iM13455a > i11) {
                                        i11 = iM13455a;
                                        cursor = poi;
                                    }
                                }
                                cursorRawQuery.moveToNext();
                                c4715g = this;
                            } catch (Exception unused) {
                                cursor2 = cursorRawQuery;
                                if (cursor2 != null) {
                                    try {
                                        cursor2.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                                cursor2 = cursor;
                                if (cursor2 != null) {
                                }
                                return arrayList;
                            }
                        }
                        cursor2 = cursor;
                    }
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused3) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursorRawQuery;
                    if (cursor2 != null) {
                        try {
                            cursor2.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused5) {
                cursor = null;
            }
        } catch (Exception unused6) {
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
        if (cursor2 != null) {
            arrayList.add(cursor2);
        }
        return arrayList;
    }

    public C4715g(C4712d c4712d, SQLiteDatabase sQLiteDatabase, int i11) throws SQLException {
        this.f11372a = c4712d;
        this.f11374d = sQLiteDatabase;
        this.f11373c = i11;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            try {
                if (!C0264s.m968a(sQLiteDatabase)) {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RGCAREA(gridkey VARCHAR(10) PRIMARY KEY, country VARCHAR(100),countrycode VARCHAR(100), province VARCHAR(100), city VARCHAR(100), citycode VARCHAR(100), district VARCHAR(100), timestamp INTEGER, version VARCHAR(50))");
                } else {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS RGCAREA(gridkey VARCHAR(10) PRIMARY KEY, country VARCHAR(100),countrycode VARCHAR(100), province VARCHAR(100), city VARCHAR(100), citycode VARCHAR(100), district VARCHAR(100), timestamp INTEGER, version VARCHAR(50))");
                }
                if (!C0264s.m968a(sQLiteDatabase)) {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RGCROAD(_id INTEGER PRIMARY KEY AUTOINCREMENT, gridkey VARCHAR(10), street VARCHAR(100), x1 DOUBLE, y1 DOUBLE, x2 DOUBLE, y2 DOUBLE)");
                } else {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS RGCROAD(_id INTEGER PRIMARY KEY AUTOINCREMENT, gridkey VARCHAR(10), street VARCHAR(100), x1 DOUBLE, y1 DOUBLE, x2 DOUBLE, y2 DOUBLE)");
                }
                if (!C0264s.m968a(sQLiteDatabase)) {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RGCSITE(_id INTEGER PRIMARY KEY AUTOINCREMENT, gridkey VARCHAR(10), street VARCHAR(100), streetnumber VARCHAR(100), x DOUBLE, y DOUBLE)");
                } else {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS RGCSITE(_id INTEGER PRIMARY KEY AUTOINCREMENT, gridkey VARCHAR(10), street VARCHAR(100), streetnumber VARCHAR(100), x DOUBLE, y DOUBLE)");
                }
                if (!C0264s.m968a(sQLiteDatabase)) {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RGCPOI(pid VARCHAR(50) PRIMARY KEY , gridkey VARCHAR(10), name VARCHAR(100), type VARCHAR(50), x DOUBLE, y DOUBLE, rank INTEGER)");
                } else {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS RGCPOI(pid VARCHAR(50) PRIMARY KEY , gridkey VARCHAR(10), name VARCHAR(100), type VARCHAR(50), x DOUBLE, y DOUBLE, rank INTEGER)");
                }
                if (!C0264s.m968a(sQLiteDatabase)) {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RGCUPDATE(gridkey VARCHAR(10), version VARCHAR(50), type INTEGER, timestamp INTEGER, PRIMARY KEY(gridkey, type))");
                } else {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS RGCUPDATE(gridkey VARCHAR(10), version VARCHAR(50), type INTEGER, timestamp INTEGER, PRIMARY KEY(gridkey, type))");
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c0 A[Catch: all -> 0x01b3, Exception -> 0x01b7, TRY_LEAVE, TryCatch #32 {Exception -> 0x01b7, all -> 0x01b3, blocks: (B:96:0x01a5, B:98:0x01ad, B:106:0x01c0), top: B:211:0x01a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01cb A[Catch: all -> 0x0215, Exception -> 0x0225, TryCatch #16 {Exception -> 0x0225, blocks: (B:108:0x01c5, B:110:0x01cb, B:112:0x01d1), top: B:182:0x01c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x023d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0194 A[Catch: Exception -> 0x0199, TRY_ENTER, TRY_LEAVE, TryCatch #14 {Exception -> 0x0199, blocks: (B:92:0x0194, B:85:0x0184), top: B:180:0x00c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ad A[Catch: all -> 0x01b3, Exception -> 0x01b7, TryCatch #32 {Exception -> 0x01b7, all -> 0x01b3, blocks: (B:96:0x01a5, B:98:0x01ad, B:106:0x01c0), top: B:211:0x01a5 }] */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r2v16, types: [android.database.sqlite.SQLiteDatabase, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v17, types: [android.database.sqlite.SQLiteDatabase, java.lang.Object] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Address m13462a(double d11, double d12) throws Throwable {
        Object obj;
        String str;
        String str2;
        ?? r15;
        Cursor cursorRawQuery;
        String string;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String string2;
        String str9;
        Cursor cursor;
        Cursor cursor2;
        Cursor cursorRawQuery2;
        Cursor cursor3;
        String string3;
        double[] dArrCoorEncrypt;
        double[] dArrCoorEncrypt2;
        Cursor cursorRawQuery3;
        Cursor cursor4;
        Cursor cursor5;
        Cursor cursor6;
        String string4;
        String string5;
        double d13;
        int i11 = 4;
        int i12 = 5;
        int i13 = 3;
        int i14 = 2;
        Cursor cursor7 = null;
        try {
            String strM13471a = b.f11381c.m13471a(this.f11373c, d11, d12);
            SQLiteDatabase sQLiteDatabase = this.f11374d;
            if (C0264s.m968a(sQLiteDatabase)) {
                cursorRawQuery3 = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, strM13471a, null);
            } else {
                try {
                    cursorRawQuery3 = sQLiteDatabase.rawQuery(strM13471a, null);
                } catch (Exception unused) {
                    obj = null;
                    str = null;
                    str2 = str;
                    r15 = obj;
                    if (cursor7 != null) {
                        try {
                            cursor7.close();
                        } catch (Exception unused2) {
                        }
                    }
                    if (str == null) {
                    }
                    String strM13471a2 = b.f11379a.m13471a(this.f11373c, d11, d12);
                    ?? r22 = this.f11374d;
                    cursorRawQuery = !C0264s.m968a(r22) ? r22.rawQuery(strM13471a2, r15) : NBSSQLiteInstrumentation.rawQuery(r22, strM13471a2, r15);
                    try {
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                            }
                        } catch (Exception unused3) {
                            string = r15;
                            str3 = string;
                        }
                        if (str8 != null) {
                        }
                        if (str3 != null) {
                        }
                        if (str4 != null) {
                        }
                        if (str5 != null) {
                        }
                        if (str6 != null) {
                        }
                        if (str7 != null) {
                        }
                        if (str2 != null) {
                        }
                        return new Address.Builder().country(str8).countryCode(str3).province(str4).city(str5).cityCode(str6).district(str7).street(str2 != null ? new String(Base64.decode(str2.getBytes(), i11)) : str2).streetNumber(str != null ? new String(Base64.decode(str.getBytes(), i11)) : str).build();
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursorRawQuery != null) {
                            try {
                                cursorRawQuery.close();
                            } catch (Exception unused4) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (cursor7 != null) {
                        try {
                            cursor7.close();
                        } catch (Exception unused5) {
                        }
                    }
                    throw th;
                }
            }
            try {
                try {
                    if (cursorRawQuery3.moveToFirst()) {
                        str = null;
                        str2 = null;
                        double d14 = Double.MAX_VALUE;
                        while (!cursorRawQuery3.isAfterLast()) {
                            try {
                                string4 = cursorRawQuery3.getString(2);
                                string5 = cursorRawQuery3.getString(3);
                                d13 = cursorRawQuery3.getDouble(i12);
                                cursor6 = cursor7;
                                cursor4 = cursorRawQuery3;
                            } catch (Exception unused6) {
                                cursor6 = cursor7;
                                cursor4 = cursorRawQuery3;
                            }
                            try {
                                double dM13460c = m13460c(d12, d11, d13, cursorRawQuery3.getDouble(4));
                                if (dM13460c < d14 && dM13460c <= b.f11381c.f11384e) {
                                    d14 = dM13460c;
                                    str2 = string4;
                                    str = string5;
                                }
                                cursor4.moveToNext();
                                cursor7 = cursor6;
                                cursorRawQuery3 = cursor4;
                                i12 = 5;
                            } catch (Exception unused7) {
                                cursor5 = cursor6;
                                cursor7 = cursor4;
                                r15 = cursor5;
                                if (cursor7 != null) {
                                }
                                if (str == null) {
                                }
                                String strM13471a22 = b.f11379a.m13471a(this.f11373c, d11, d12);
                                ?? r222 = this.f11374d;
                                cursorRawQuery = !C0264s.m968a(r222) ? r222.rawQuery(strM13471a22, r15) : NBSSQLiteInstrumentation.rawQuery(r222, strM13471a22, r15);
                                if (cursorRawQuery.moveToFirst()) {
                                }
                                if (str8 != null) {
                                }
                                if (str3 != null) {
                                }
                                if (str4 != null) {
                                }
                                if (str5 != null) {
                                }
                                if (str6 != null) {
                                }
                                if (str7 != null) {
                                }
                                if (str2 != null) {
                                }
                                return new Address.Builder().country(str8).countryCode(str3).province(str4).city(str5).cityCode(str6).district(str7).street(str2 != null ? new String(Base64.decode(str2.getBytes(), i11)) : str2).streetNumber(str != null ? new String(Base64.decode(str.getBytes(), i11)) : str).build();
                            } catch (Throwable th4) {
                                th = th4;
                                cursor7 = cursor4;
                                if (cursor7 != null) {
                                }
                                throw th;
                            }
                        }
                        r15 = cursor7;
                        cursor7 = str;
                    } else {
                        r15 = 0;
                        str2 = null;
                    }
                    try {
                        cursorRawQuery3.close();
                    } catch (Exception unused8) {
                    }
                    str = cursor7;
                } catch (Exception unused9) {
                    cursor5 = null;
                    cursor4 = cursorRawQuery3;
                    str = null;
                    str2 = null;
                }
            } catch (Throwable th5) {
                th = th5;
                cursor4 = cursorRawQuery3;
            }
        } catch (Exception unused10) {
            obj = null;
            str = null;
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            if (str == null) {
                try {
                    try {
                        String strM13471a3 = b.f11380b.m13471a(this.f11373c, d11, d12);
                        ?? r42 = this.f11374d;
                        if (C0264s.m968a(r42)) {
                            cursorRawQuery2 = NBSSQLiteInstrumentation.rawQuery(r42, strM13471a3, r15);
                        } else {
                            try {
                                cursorRawQuery2 = r42.rawQuery(strM13471a3, r15);
                            } catch (Exception unused11) {
                                cursor2 = r15;
                                i11 = 0;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                String strM13471a222 = b.f11379a.m13471a(this.f11373c, d11, d12);
                                ?? r2222 = this.f11374d;
                                cursorRawQuery = !C0264s.m968a(r2222) ? r2222.rawQuery(strM13471a222, r15) : NBSSQLiteInstrumentation.rawQuery(r2222, strM13471a222, r15);
                                if (cursorRawQuery.moveToFirst()) {
                                    str3 = r15;
                                    str4 = str3;
                                    str5 = str4;
                                    str6 = str5;
                                    string2 = str6;
                                    str9 = r15;
                                    try {
                                        cursorRawQuery.close();
                                    } catch (Exception unused12) {
                                    }
                                    str7 = string2;
                                    str8 = str9;
                                }
                                if (str8 != null) {
                                }
                                if (str3 != null) {
                                }
                                if (str4 != null) {
                                }
                                if (str5 != null) {
                                }
                                if (str6 != null) {
                                }
                                if (str7 != null) {
                                }
                                if (str2 != null) {
                                }
                                return new Address.Builder().country(str8).countryCode(str3).province(str4).city(str5).cityCode(str6).district(str7).street(str2 != null ? new String(Base64.decode(str2.getBytes(), i11)) : str2).streetNumber(str != null ? new String(Base64.decode(str.getBytes(), i11)) : str).build();
                            }
                        }
                        try {
                            try {
                                if (cursorRawQuery2.moveToFirst()) {
                                    double[] dArrCoorEncrypt3 = Jni.coorEncrypt(d11, d12, "wgs842mc");
                                    String str10 = str2;
                                    double d15 = Double.MAX_VALUE;
                                    while (!cursorRawQuery2.isAfterLast()) {
                                        try {
                                            string3 = cursorRawQuery2.getString(i14);
                                            dArrCoorEncrypt = Jni.coorEncrypt(cursorRawQuery2.getDouble(i13), cursorRawQuery2.getDouble(i11), "wgs842mc");
                                            dArrCoorEncrypt2 = Jni.coorEncrypt(cursorRawQuery2.getDouble(5), cursorRawQuery2.getDouble(6), "wgs842mc");
                                            cursor3 = cursorRawQuery2;
                                            i11 = 0;
                                        } catch (Exception unused13) {
                                            cursor3 = cursorRawQuery2;
                                            i11 = 0;
                                        }
                                        try {
                                            double dM13454a = m13454a(dArrCoorEncrypt3[0], dArrCoorEncrypt3[1], dArrCoorEncrypt[0], dArrCoorEncrypt[1], dArrCoorEncrypt2[0], dArrCoorEncrypt2[1]);
                                            if (dM13454a < d15 && dM13454a <= b.f11380b.f11384e) {
                                                d15 = dM13454a;
                                                str10 = string3;
                                            }
                                            cursor3.moveToNext();
                                            cursorRawQuery2 = cursor3;
                                            i13 = 3;
                                            i14 = 2;
                                            i11 = 4;
                                        } catch (Exception unused14) {
                                            str2 = str10;
                                            cursor2 = cursor3;
                                            if (cursor2 != null) {
                                            }
                                            String strM13471a2222 = b.f11379a.m13471a(this.f11373c, d11, d12);
                                            ?? r22222 = this.f11374d;
                                            cursorRawQuery = !C0264s.m968a(r22222) ? r22222.rawQuery(strM13471a2222, r15) : NBSSQLiteInstrumentation.rawQuery(r22222, strM13471a2222, r15);
                                            if (cursorRawQuery.moveToFirst()) {
                                            }
                                            if (str8 != null) {
                                            }
                                            if (str3 != null) {
                                            }
                                            if (str4 != null) {
                                            }
                                            if (str5 != null) {
                                            }
                                            if (str6 != null) {
                                            }
                                            if (str7 != null) {
                                            }
                                            if (str2 != null) {
                                            }
                                            return new Address.Builder().country(str8).countryCode(str3).province(str4).city(str5).cityCode(str6).district(str7).street(str2 != null ? new String(Base64.decode(str2.getBytes(), i11)) : str2).streetNumber(str != null ? new String(Base64.decode(str.getBytes(), i11)) : str).build();
                                        } catch (Throwable th7) {
                                            th = th7;
                                            cursor = cursor3;
                                            if (cursor != null) {
                                                try {
                                                    cursor.close();
                                                } catch (Exception unused15) {
                                                }
                                            }
                                            throw th;
                                        }
                                    }
                                    str2 = str10;
                                }
                                i11 = 0;
                                cursorRawQuery2.close();
                            } catch (Throwable th8) {
                                th = th8;
                                cursor3 = cursorRawQuery2;
                            }
                        } catch (Exception unused16) {
                            cursor3 = cursorRawQuery2;
                            i11 = 0;
                        }
                    } catch (Exception unused17) {
                        i11 = 0;
                        cursor2 = r15;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    cursor = r15;
                }
            } else {
                i11 = 0;
            }
        } catch (Exception unused18) {
        }
        String strM13471a22222 = b.f11379a.m13471a(this.f11373c, d11, d12);
        try {
            ?? r222222 = this.f11374d;
            cursorRawQuery = !C0264s.m968a(r222222) ? r222222.rawQuery(strM13471a22222, r15) : NBSSQLiteInstrumentation.rawQuery(r222222, strM13471a22222, r15);
            if (!cursorRawQuery.moveToFirst() || cursorRawQuery.isAfterLast()) {
                str3 = r15;
                str4 = str3;
                str5 = str4;
                str6 = str5;
                string2 = str6;
                str9 = r15;
            } else {
                string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(C30777bt.f117938O));
                try {
                    str3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("countrycode"));
                    try {
                        str4 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("province"));
                    } catch (Exception unused19) {
                        str4 = r15;
                        str5 = str4;
                        str6 = str5;
                        if (cursorRawQuery != null) {
                            try {
                                cursorRawQuery.close();
                            } catch (Exception unused20) {
                            }
                        }
                        str7 = r15;
                        str8 = string;
                        if (str8 != null) {
                        }
                        if (str3 != null) {
                        }
                        if (str4 != null) {
                        }
                        if (str5 != null) {
                        }
                        if (str6 != null) {
                        }
                        if (str7 != null) {
                        }
                        if (str2 != null) {
                        }
                        return new Address.Builder().country(str8).countryCode(str3).province(str4).city(str5).cityCode(str6).district(str7).street(str2 != null ? new String(Base64.decode(str2.getBytes(), i11)) : str2).streetNumber(str != null ? new String(Base64.decode(str.getBytes(), i11)) : str).build();
                    }
                    try {
                        str5 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("city"));
                        try {
                            str6 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("citycode"));
                        } catch (Exception unused21) {
                            str6 = r15;
                        }
                    } catch (Exception unused22) {
                        str5 = r15;
                        str6 = str5;
                        if (cursorRawQuery != null) {
                        }
                        str7 = r15;
                        str8 = string;
                        if (str8 != null) {
                        }
                        if (str3 != null) {
                        }
                        if (str4 != null) {
                        }
                        if (str5 != null) {
                        }
                        if (str6 != null) {
                        }
                        if (str7 != null) {
                        }
                        if (str2 != null) {
                        }
                        return new Address.Builder().country(str8).countryCode(str3).province(str4).city(str5).cityCode(str6).district(str7).street(str2 != null ? new String(Base64.decode(str2.getBytes(), i11)) : str2).streetNumber(str != null ? new String(Base64.decode(str.getBytes(), i11)) : str).build();
                    }
                } catch (Exception unused23) {
                    str3 = r15;
                    str4 = str3;
                    str5 = str4;
                    str6 = str5;
                    if (cursorRawQuery != null) {
                    }
                    str7 = r15;
                    str8 = string;
                    if (str8 != null) {
                    }
                    if (str3 != null) {
                    }
                    if (str4 != null) {
                    }
                    if (str5 != null) {
                    }
                    if (str6 != null) {
                    }
                    if (str7 != null) {
                    }
                    if (str2 != null) {
                    }
                    return new Address.Builder().country(str8).countryCode(str3).province(str4).city(str5).cityCode(str6).district(str7).street(str2 != null ? new String(Base64.decode(str2.getBytes(), i11)) : str2).streetNumber(str != null ? new String(Base64.decode(str.getBytes(), i11)) : str).build();
                }
                try {
                    string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("district"));
                    str9 = string;
                } catch (Exception unused24) {
                    if (cursorRawQuery != null) {
                    }
                    str7 = r15;
                    str8 = string;
                    if (str8 != null) {
                    }
                    if (str3 != null) {
                    }
                    if (str4 != null) {
                    }
                    if (str5 != null) {
                    }
                    if (str6 != null) {
                    }
                    if (str7 != null) {
                    }
                    if (str2 != null) {
                    }
                    return new Address.Builder().country(str8).countryCode(str3).province(str4).city(str5).cityCode(str6).district(str7).street(str2 != null ? new String(Base64.decode(str2.getBytes(), i11)) : str2).streetNumber(str != null ? new String(Base64.decode(str.getBytes(), i11)) : str).build();
                }
            }
            cursorRawQuery.close();
            str7 = string2;
            str8 = str9;
        } catch (Exception unused25) {
            string = r15;
            cursorRawQuery = string;
            str3 = cursorRawQuery;
        } catch (Throwable th10) {
            th = th10;
            cursorRawQuery = r15;
        }
        if (str8 != null) {
            str8 = new String(Base64.decode(str8.getBytes(), i11));
        }
        if (str3 != null) {
            str3 = new String(Base64.decode(str3.getBytes(), i11));
        }
        if (str4 != null) {
            str4 = new String(Base64.decode(str4.getBytes(), i11));
        }
        if (str5 != null) {
            str5 = new String(Base64.decode(str5.getBytes(), i11));
        }
        if (str6 != null) {
            str6 = new String(Base64.decode(str6.getBytes(), i11));
        }
        if (str7 != null) {
            str7 = new String(Base64.decode(str7.getBytes(), i11));
        }
        return new Address.Builder().country(str8).countryCode(str3).province(str4).city(str5).cityCode(str6).district(str7).street(str2 != null ? new String(Base64.decode(str2.getBytes(), i11)) : str2).streetNumber(str != null ? new String(Base64.decode(str.getBytes(), i11)) : str).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0285 A[Catch: Exception -> 0x0264, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x0264, blocks: (B:139:0x0285, B:121:0x0260), top: B:159:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x026c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0273 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x027e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01db  */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.baidu.location.e.g] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r7v0, types: [org.json.JSONObject] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject m13466b() {
        Cursor cursorRawQuery;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase;
        String str;
        Integer num;
        Integer num2;
        Cursor cursorRawQuery2;
        String str2;
        String str3;
        String str4;
        Cursor cursor2;
        Cursor cursor3;
        C4715g c4715g;
        String str5;
        ?? r12 = this;
        String str6 = "poi";
        ?? jSONObject = new JSONObject();
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 86400000);
        try {
            try {
                sQLiteDatabase = r12.f11374d;
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            r12 = "poi";
            cursorRawQuery = null;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            cursorRawQuery = null;
            cursor = null;
        }
        if (sQLiteDatabase != null) {
            try {
                if (sQLiteDatabase.isOpen()) {
                    JSONArray jSONArray = new JSONArray();
                    JSONArray jSONArray2 = new JSONArray();
                    JSONArray jSONArray3 = new JSONArray();
                    JSONArray jSONArray4 = new JSONArray();
                    SQLiteDatabase sQLiteDatabase2 = r12.f11374d;
                    num = 1;
                    num2 = 0;
                    String str7 = String.format("SELECT * FROM RGCUPDATE WHERE type=%d AND %d > timestamp+%d ORDER BY gridkey", null, Integer.valueOf(iCurrentTimeMillis), Integer.valueOf(r12.f11372a.m13436l().m13409p()));
                    if (C0264s.m968a(sQLiteDatabase2)) {
                        cursorRawQuery2 = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase2, str7, null);
                    } else {
                        cursor = null;
                        try {
                            cursorRawQuery2 = sQLiteDatabase2.rawQuery(str7, null);
                        } catch (Exception unused3) {
                            cursorRawQuery = null;
                            r12 = "poi";
                            if (cursor != null) {
                            }
                            if (cursorRawQuery != null) {
                            }
                            if (!jSONObject.has(r12)) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            cursorRawQuery = null;
                            if (cursor != null) {
                            }
                            if (cursorRawQuery != null) {
                            }
                        }
                    }
                    cursor = cursorRawQuery2;
                    try {
                        SQLiteDatabase sQLiteDatabase3 = r12.f11374d;
                        String str8 = String.format("SELECT * FROM RGCUPDATE WHERE type=%d AND %d > timestamp+%d ORDER BY gridkey", 1, Integer.valueOf(iCurrentTimeMillis), Integer.valueOf(r12.f11372a.m13436l().m13410q()));
                        if (C0264s.m968a(sQLiteDatabase3)) {
                            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase3, str8, null);
                        } else {
                            try {
                                cursorRawQuery = sQLiteDatabase3.rawQuery(str8, null);
                            } catch (Exception unused4) {
                                cursorRawQuery = null;
                                r12 = "poi";
                                if (cursor != null) {
                                }
                                if (cursorRawQuery != null) {
                                }
                                if (!jSONObject.has(r12)) {
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                cursorRawQuery = null;
                                if (cursor != null) {
                                }
                                if (cursorRawQuery != null) {
                                }
                            }
                        }
                        try {
                            try {
                                if (cursor.moveToFirst()) {
                                    try {
                                        HashSet hashSet = new HashSet();
                                        while (!cursor.isAfterLast()) {
                                            String string = cursor.getString(0);
                                            str3 = str6;
                                            try {
                                                String string2 = cursor.getString(1);
                                                jSONArray3.put(string);
                                                hashSet.add(string2);
                                                if (stringBuffer2.length() > 0) {
                                                    stringBuffer2.append(",");
                                                }
                                                stringBuffer2.append("\"");
                                                stringBuffer2.append(string);
                                                stringBuffer2.append("\"");
                                                cursor.moveToNext();
                                                str6 = str3;
                                            } catch (Exception unused5) {
                                                r12 = str3;
                                                if (cursor != null) {
                                                }
                                                if (cursorRawQuery != null) {
                                                }
                                                if (!jSONObject.has(r12)) {
                                                }
                                            }
                                        }
                                        str3 = str6;
                                        int size = hashSet.size();
                                        String[] strArr = new String[size];
                                        hashSet.toArray(strArr);
                                        for (int i11 = 0; i11 < size; i11++) {
                                            jSONArray4.put(strArr[i11]);
                                        }
                                    } catch (Exception unused6) {
                                        str3 = str6;
                                        r12 = str3;
                                        if (cursor != null) {
                                            try {
                                                cursor.close();
                                            } catch (Exception unused7) {
                                            }
                                        }
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                            r12 = r12;
                                        }
                                        return !jSONObject.has(r12) ? jSONObject : jSONObject;
                                    }
                                } else {
                                    str3 = "poi";
                                }
                                try {
                                    if (cursorRawQuery.moveToFirst()) {
                                        HashSet hashSet2 = new HashSet();
                                        while (!cursorRawQuery.isAfterLast()) {
                                            String string3 = cursorRawQuery.getString(0);
                                            String string4 = cursorRawQuery.getString(1);
                                            jSONArray.put(string3);
                                            hashSet2.add(string4);
                                            if (stringBuffer.length() > 0) {
                                                stringBuffer.append(",");
                                            }
                                            stringBuffer.append("\"");
                                            stringBuffer.append(string3);
                                            stringBuffer.append("\"");
                                            cursorRawQuery.moveToNext();
                                        }
                                        int size2 = hashSet2.size();
                                        String[] strArr2 = new String[size2];
                                        hashSet2.toArray(strArr2);
                                        for (int i12 = 0; i12 < size2; i12++) {
                                            jSONArray2.put(strArr2[i12]);
                                        }
                                    }
                                    if (jSONArray3.length() != 0) {
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("gk", jSONArray3);
                                        jSONObject2.put("ver", jSONArray4);
                                        jSONObject.put("addr", jSONObject2);
                                    }
                                    if (jSONArray.length() != 0) {
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("gk", jSONArray);
                                        jSONObject3.put("ver", jSONArray2);
                                        str2 = str3;
                                        try {
                                            jSONObject.put(str2, jSONObject3);
                                            str4 = str2;
                                        } catch (Exception unused8) {
                                            str = str2;
                                            r12 = str;
                                            if (cursor != null) {
                                            }
                                            if (cursorRawQuery != null) {
                                            }
                                            if (!jSONObject.has(r12)) {
                                            }
                                        }
                                    } else {
                                        str4 = str3;
                                    }
                                    cursor2 = cursor;
                                    cursor3 = cursorRawQuery;
                                    r12 = str4;
                                } catch (Exception unused9) {
                                    str2 = str3;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                if (cursor != null) {
                                    try {
                                        cursor.close();
                                    } catch (Exception unused10) {
                                    }
                                }
                                if (cursorRawQuery != null) {
                                    throw th;
                                }
                                try {
                                    cursorRawQuery.close();
                                    throw th;
                                } catch (Exception unused11) {
                                    throw th;
                                }
                            }
                        } catch (Exception unused12) {
                            str2 = "poi";
                        }
                    } catch (Exception unused13) {
                        str = "poi";
                        cursorRawQuery = null;
                    } catch (Throwable th6) {
                        th = th6;
                        cursorRawQuery = null;
                    }
                } else {
                    r12 = "poi";
                    num = 1;
                    num2 = 0;
                    cursor2 = null;
                    cursor3 = null;
                }
                try {
                    try {
                        if (stringBuffer2.length() > 0) {
                            try {
                                str5 = String.format(Locale.US, "UPDATE RGCUPDATE SET timestamp=timestamp+1 WHERE type = %d AND gridkey IN (%s)", num2, stringBuffer2.toString());
                                c4715g = this;
                            } catch (Exception unused14) {
                            }
                            try {
                                SQLiteDatabase sQLiteDatabase4 = c4715g.f11374d;
                                if (sQLiteDatabase4 != null) {
                                    if (C0264s.m968a(sQLiteDatabase4)) {
                                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase4, str5);
                                    } else {
                                        sQLiteDatabase4.execSQL(str5);
                                    }
                                }
                            } catch (Exception unused15) {
                                cursorRawQuery = cursor3;
                                cursor = cursor2;
                                r12 = r12;
                                if (cursor != null) {
                                }
                                if (cursorRawQuery != null) {
                                }
                                if (!jSONObject.has(r12)) {
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                cursorRawQuery = cursor3;
                                cursor = cursor2;
                                if (cursor != null) {
                                }
                                if (cursorRawQuery != null) {
                                }
                            }
                        } else {
                            c4715g = this;
                        }
                        if (stringBuffer.length() > 0) {
                            String str9 = String.format(Locale.US, "UPDATE RGCUPDATE SET timestamp=timestamp+1 WHERE type = %d AND gridkey IN (%s)", num, stringBuffer.toString());
                            SQLiteDatabase sQLiteDatabase5 = c4715g.f11374d;
                            if (sQLiteDatabase5 != null) {
                                if (C0264s.m968a(sQLiteDatabase5)) {
                                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase5, str9);
                                } else {
                                    sQLiteDatabase5.execSQL(str9);
                                }
                            }
                        }
                        if (cursor2 != null) {
                            try {
                                cursor2.close();
                            } catch (Exception unused16) {
                            }
                        }
                    } catch (Exception unused17) {
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
            } catch (Exception unused18) {
                str = "poi";
                cursorRawQuery = null;
                cursor = null;
            } catch (Throwable th9) {
                th = th9;
                cursorRawQuery = null;
                cursor = null;
            }
            if (cursor3 != null) {
                cursor3.close();
                r12 = r12;
            }
        }
        if (!jSONObject.has(r12) && !jSONObject.has("addr")) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static double[] m13459b(double d11, double d12, double d13, double d14) {
        double radians = Math.toRadians(d11);
        double radians2 = Math.toRadians(d12);
        double radians3 = Math.toRadians(d14);
        double d15 = d13 / 6378137.0d;
        double dAsin = Math.asin((Math.sin(radians) * Math.cos(d15)) + (Math.cos(radians) * Math.sin(d15) * Math.cos(radians3)));
        return new double[]{Math.toDegrees(dAsin), Math.toDegrees(radians2 + Math.atan2(Math.sin(radians3) * Math.sin(d15) * Math.cos(radians), Math.cos(d15) - (Math.sin(radians) * Math.sin(dAsin))))};
    }

    /* renamed from: a */
    public void m13463a(JSONObject jSONObject) {
        SQLiteDatabase sQLiteDatabase = this.f11374d;
        if (sQLiteDatabase != null) {
            try {
                if (sQLiteDatabase.isOpen()) {
                    try {
                        this.f11374d.beginTransaction();
                        for (b bVar : b.values()) {
                            if (jSONObject.has(bVar.f11386g)) {
                                String string = jSONObject.has(bVar.f11387h) ? jSONObject.getString(bVar.f11387h) : "";
                                ArrayList<String> arrayList = new ArrayList();
                                JSONObject jSONObject2 = jSONObject.getJSONObject(bVar.f11386g);
                                arrayList.add(bVar.m13475a(jSONObject2));
                                arrayList.addAll(bVar.mo13481a(jSONObject2, string, bVar.f11388i));
                                for (String str : arrayList) {
                                    SQLiteDatabase sQLiteDatabase2 = this.f11374d;
                                    if (C0264s.m968a(sQLiteDatabase2)) {
                                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, str);
                                    } else {
                                        sQLiteDatabase2.execSQL(str);
                                    }
                                }
                            }
                        }
                        this.f11374d.setTransactionSuccessful();
                        this.f11375e = -1;
                        this.f11376f = -1;
                        this.f11374d.endTransaction();
                    } catch (Exception unused) {
                        this.f11374d.endTransaction();
                    } catch (Throwable th2) {
                        try {
                            this.f11374d.endTransaction();
                        } catch (Exception unused2) {
                        }
                        throw th2;
                    }
                }
            } catch (Exception unused3) {
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:31:0x0074
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* renamed from: a */
    public boolean m13464a() {
        /*
            r7 = this;
            com.baidu.location.e.d r0 = r7.f11372a
            com.baidu.location.e.c r0 = r0.m13436l()
            boolean r0 = r0.m13405l()
            r1 = 0
            if (r0 == 0) goto L8f
            int r0 = r7.f11376f
            r2 = -1
            if (r0 != r2) goto L8f
            int r0 = r7.f11375e
            if (r0 != r2) goto L8f
            android.database.sqlite.SQLiteDatabase r0 = r7.f11374d
            if (r0 == 0) goto L8f
            boolean r0 = r0.isOpen()
            if (r0 == 0) goto L8f
            r0 = 0
            android.database.sqlite.SQLiteDatabase r2 = r7.f11374d     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L35
            java.lang.String r3 = "SELECT COUNT(*) FROM RGCSITE;"
            boolean r4 = androidx.activity.C0264s.m968a(r2)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L35
            if (r4 != 0) goto L38
            android.database.Cursor r2 = r2.rawQuery(r3, r0)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L35
            goto L3c
        L31:
            r1 = move-exception
            r2 = r1
            r1 = r0
            goto L76
        L35:
            r2 = r0
            goto L83
        L38:
            android.database.Cursor r2 = com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation.rawQuery(r2, r3, r0)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L35
        L3c:
            r2.moveToFirst()     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L5b
            int r3 = r2.getInt(r1)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L5b
            r7.f11376f = r3     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L5b
            android.database.sqlite.SQLiteDatabase r3 = r7.f11374d     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L5b
            java.lang.String r4 = "SELECT COUNT(*) FROM RGCAREA;"
            boolean r5 = androidx.activity.C0264s.m968a(r3)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L5b
            if (r5 != 0) goto L60
            android.database.Cursor r0 = r3.rawQuery(r4, r0)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L5b
            goto L64
        L55:
            r1 = move-exception
            r6 = r1
            r1 = r0
            r0 = r2
            r2 = r6
            goto L76
        L5b:
            r6 = r2
            r2 = r0
            r0 = r6
            goto L83
        L60:
            android.database.Cursor r0 = com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation.rawQuery(r3, r4, r0)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L5b
        L64:
            r0.moveToFirst()     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L5b
            int r3 = r0.getInt(r1)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L5b
            r7.f11375e = r3     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L5b
            r2.close()     // Catch: java.lang.Exception -> L70
        L70:
            r0.close()     // Catch: java.lang.Exception -> L74
            goto L8f
        L74:
            goto L8f
        L76:
            if (r0 == 0) goto L7d
            r0.close()     // Catch: java.lang.Exception -> L7c
            goto L7d
        L7c:
        L7d:
            if (r1 == 0) goto L82
            r1.close()     // Catch: java.lang.Exception -> L82
        L82:
            throw r2
        L83:
            if (r0 == 0) goto L8a
            r0.close()     // Catch: java.lang.Exception -> L89
            goto L8a
        L89:
        L8a:
            if (r2 == 0) goto L8f
            r2.close()     // Catch: java.lang.Exception -> L74
        L8f:
            int r0 = r7.f11376f
            if (r0 != 0) goto L99
            int r0 = r7.f11375e
            if (r0 != 0) goto L99
            r0 = 1
            return r0
        L99:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.p138e.C4715g.m13464a():boolean");
    }
}
