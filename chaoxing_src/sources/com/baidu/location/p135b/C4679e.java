package com.baidu.location.p135b;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.util.Base64;
import com.baidu.location.BDLocation;
import com.baidu.location.p143h.C4806i;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: com.baidu.location.b.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4679e {

    /* renamed from: a */
    private SharedPreferences f10818a = null;

    /* renamed from: b */
    private boolean f10819b = false;

    /* renamed from: c */
    private Deque<String> f10820c = new LinkedList();

    /* renamed from: d */
    private Deque<String> f10821d = new LinkedList();

    /* renamed from: e */
    private Deque<String> f10822e = new LinkedList();

    /* renamed from: f */
    private int f10823f = 5;

    /* renamed from: g */
    private int f10824g = 5;

    /* renamed from: h */
    private int f10825h = 1;

    /* renamed from: i */
    private int f10826i = 1;

    /* renamed from: com.baidu.location.b.e$a */
    public static class a {

        /* renamed from: a */
        private static C4679e f10827a = new C4679e();
    }

    /* renamed from: a */
    public static C4679e m12918a() {
        return a.f10827a;
    }

    /* renamed from: b */
    public String m12928b() {
        return m12919a(this.f10826i, this.f10825h);
    }

    /* renamed from: c */
    public synchronized String m12929c() {
        return m12919a(this.f10826i, this.f10825h);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m12919a(int i11, int i12) {
        String str;
        if (i11 == 1) {
            String strM12925c = m12925c(this.f10822e);
            if ("".equals(strM12925c)) {
                str = "";
            } else {
                str = "&ll_pre=" + strM12925c;
            }
        }
        if (i12 != 1) {
            return str;
        }
        String strM12923b = m12923b(this.f10820c);
        if (!"".equals(strM12923b)) {
            str = str + "&cl_pre=" + strM12923b;
        }
        String strM12923b2 = m12923b(this.f10821d);
        if ("".equals(strM12923b2)) {
            return str;
        }
        return str + "&wf_pre=" + strM12923b2;
    }

    /* renamed from: b */
    private String m12923b(Deque<String> deque) {
        if (deque == null || deque.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        String strPeekFirst = deque.peekFirst();
        if (strPeekFirst != null) {
            try {
                String[] strArrSplit = strPeekFirst.split(",");
                int i11 = 0;
                for (String str : deque) {
                    if (strArrSplit.length != 3) {
                        break;
                    }
                    String[] strArrSplit2 = str.split(",");
                    if (i11 == 0) {
                        sb2.append(strPeekFirst);
                    } else if (strArrSplit2.length != 3) {
                        i11++;
                    } else {
                        try {
                            sb2.append((int) ((Double.parseDouble(strArrSplit[0]) - Double.parseDouble(strArrSplit2[0])) * Math.pow(10.0d, 6.0d)));
                            sb2.append(",");
                            sb2.append((int) ((Double.parseDouble(strArrSplit[1]) - Double.parseDouble(strArrSplit2[1])) * Math.pow(10.0d, 6.0d)));
                            sb2.append(",");
                            sb2.append(Long.parseLong(strArrSplit[2]) - Long.parseLong(strArrSplit2[2]));
                        } catch (Exception unused) {
                        }
                    }
                    if (i11 != deque.size() - 1) {
                        sb2.append("|");
                    }
                    i11++;
                }
            } catch (Exception unused2) {
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0110 A[Catch: Exception -> 0x011b, TRY_LEAVE, TryCatch #1 {Exception -> 0x011b, blocks: (B:9:0x001a, B:10:0x0024, B:12:0x002a, B:15:0x0036, B:17:0x003d, B:29:0x0107, B:31:0x0110, B:19:0x0045), top: B:42:0x001a }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m12925c(Deque<String> deque) {
        int i11;
        int i12;
        int i13;
        if (deque == null || deque.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        String strPeekFirst = deque.peekFirst();
        if (strPeekFirst != null) {
            try {
                String[] strArrSplit = strPeekFirst.split(",");
                char c11 = 0;
                int i14 = 0;
                for (String str : deque) {
                    if (strArrSplit.length != 7) {
                        break;
                    }
                    String[] strArrSplit2 = str.split(",");
                    if (i14 == 0) {
                        sb2.append(strPeekFirst);
                    } else if (strArrSplit2.length != 7) {
                        i14++;
                    } else {
                        try {
                            sb2.append(Integer.parseInt(strArrSplit[c11]) - Integer.parseInt(strArrSplit2[c11]));
                            sb2.append(",");
                            sb2.append(Integer.parseInt(strArrSplit[1]) - Integer.parseInt(strArrSplit2[1]));
                            sb2.append(",");
                            sb2.append(new BigDecimal(strArrSplit[2]).subtract(new BigDecimal(strArrSplit2[2])));
                            sb2.append(",");
                            sb2.append(Long.parseLong(strArrSplit[3]) - Long.parseLong(strArrSplit2[3]));
                            sb2.append(",");
                            sb2.append(new BigDecimal(strArrSplit[4]).subtract(new BigDecimal(strArrSplit2[4])));
                            sb2.append(",");
                            double dDoubleValue = new BigDecimal(strArrSplit[5]).subtract(new BigDecimal(strArrSplit2[5])).doubleValue();
                            double dDoubleValue2 = new BigDecimal(strArrSplit[6]).subtract(new BigDecimal(strArrSplit2[6])).doubleValue();
                            i12 = 1;
                            try {
                                i11 = i14;
                                try {
                                    sb2.append((int) (dDoubleValue * Math.pow(10.0d, 6.0d)));
                                    sb2.append(",");
                                    sb2.append((int) (dDoubleValue2 * Math.pow(10.0d, 6.0d)));
                                } catch (Exception unused) {
                                }
                            } catch (Exception unused2) {
                                i11 = i14;
                            }
                        } catch (Exception unused3) {
                        }
                        i13 = i11;
                        if (i13 != deque.size() - i12) {
                            sb2.append("|");
                        }
                        i14 = i13 + 1;
                        c11 = 0;
                    }
                    i11 = i14;
                    i12 = 1;
                    i13 = i11;
                    if (i13 != deque.size() - i12) {
                    }
                    i14 = i13 + 1;
                    c11 = 0;
                }
            } catch (Exception unused4) {
            }
        }
        return sb2.toString();
    }

    /* renamed from: b */
    private void m12924b(String str, Deque<String> deque) {
        if (str == null || "".equals(str)) {
            return;
        }
        deque.addAll(Arrays.asList(new String(Base64.decode(str.getBytes(), 0)).split("\\|")));
    }

    /* renamed from: a */
    public void m12926a(Context context) {
        if (this.f10818a == null) {
            this.f10818a = C4693r.m13122a().m13125b(context);
        }
        SharedPreferences sharedPreferences = this.f10818a;
        if (sharedPreferences == null || this.f10819b) {
            return;
        }
        try {
            String string = sharedPreferences.getString("cl_pre", "");
            String string2 = this.f10818a.getString("wf_pre", "");
            String string3 = this.f10818a.getString("ll_pre", "");
            m12920a(string, this.f10820c);
            m12920a(string2, this.f10821d);
            m12924b(string3, this.f10822e);
        } catch (Exception unused) {
        }
        this.f10819b = true;
    }

    /* renamed from: a */
    public synchronized void m12927a(BDLocation bDLocation, String str, Location location) {
        Deque<String> deque;
        String str2;
        if (bDLocation != null) {
            if ("gcj02".equals(str)) {
                String networkLocationType = bDLocation.getNetworkLocationType();
                int locType = bDLocation.getLocType();
                if (locType == 61 || locType == 161) {
                    if (networkLocationType == null) {
                        networkLocationType = "null";
                    }
                    if (networkLocationType.contains("wf") && this.f10825h == 1) {
                        this.f10821d.offerFirst(bDLocation.getLongitude() + "," + bDLocation.getLatitude() + "," + C4806i.m13889c(bDLocation.getTime()));
                        deque = this.f10821d;
                        str2 = "wf";
                    } else {
                        if (!networkLocationType.contains("cl") || this.f10825h != 1) {
                            if (locType == 61 && this.f10826i == 1 && location != null) {
                                int radius = (int) bDLocation.getRadius();
                                DecimalFormat decimalFormat = new DecimalFormat("0.00");
                                DecimalFormat decimalFormat2 = new DecimalFormat("0.0");
                                DecimalFormat decimalFormat3 = new DecimalFormat("0.000000");
                                this.f10822e.offerFirst(bDLocation.getSatelliteNumber() + "," + radius + "," + decimalFormat.format(bDLocation.getAltitude()) + "," + C4806i.m13889c(bDLocation.getTime()) + "," + decimalFormat2.format(bDLocation.getSpeed()) + "," + decimalFormat3.format(location.getLongitude()) + "," + decimalFormat3.format(location.getLatitude()));
                                m12921a(this.f10822e);
                            }
                        }
                        this.f10820c.offerFirst(bDLocation.getLongitude() + "," + bDLocation.getLatitude() + "," + C4806i.m13889c(bDLocation.getTime()));
                        deque = this.f10820c;
                        str2 = "cl";
                    }
                    m12922a(deque, str2);
                }
            }
        }
    }

    /* renamed from: a */
    private void m12920a(String str, Deque<String> deque) {
        if (str == null || "".equals(str)) {
            return;
        }
        deque.addAll(Arrays.asList(new String(Base64.decode(str.getBytes(), 0)).split("\\|")));
    }

    /* renamed from: a */
    private void m12921a(Deque<String> deque) {
        if (deque == null || deque.isEmpty()) {
            return;
        }
        while (deque.size() > this.f10824g) {
            deque.pollLast();
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = deque.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            sb2.append(it.next());
            if (i11 != deque.size() - 1) {
                sb2.append("|");
            }
            i11++;
        }
        try {
            String str = new String(Base64.encode(sb2.toString().getBytes(), 0));
            SharedPreferences.Editor editorEdit = this.f10818a.edit();
            editorEdit.putString("ll_pre", str);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m12922a(Deque<String> deque, String str) {
        if (deque == null || deque.isEmpty()) {
            return;
        }
        while (deque.size() > this.f10823f) {
            deque.pollLast();
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = deque.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            sb2.append(it.next());
            if (i11 != deque.size() - 1) {
                sb2.append("|");
            }
            i11++;
        }
        try {
            String str2 = new String(Base64.encode(sb2.toString().getBytes(), 0));
            SharedPreferences.Editor editorEdit = this.f10818a.edit();
            editorEdit.putString(str + "_pre", str2);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }
}
