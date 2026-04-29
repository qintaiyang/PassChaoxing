package com.baidu.location.p102b;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.util.Base64;
import com.baidu.location.BDLocation;
import com.baidu.location.p110h.C4280i;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: com.baidu.location.b.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4153e {

    /* renamed from: a */
    private SharedPreferences f9091a = null;

    /* renamed from: b */
    private boolean f9092b = false;

    /* renamed from: c */
    private Deque<String> f9093c = new LinkedList();

    /* renamed from: d */
    private Deque<String> f9094d = new LinkedList();

    /* renamed from: e */
    private Deque<String> f9095e = new LinkedList();

    /* renamed from: f */
    private int f9096f = 5;

    /* renamed from: g */
    private int f9097g = 5;

    /* renamed from: h */
    private int f9098h = 1;

    /* renamed from: i */
    private int f9099i = 1;

    /* renamed from: com.baidu.location.b.e$a */
    public static class a {

        /* renamed from: a */
        private static C4153e f9100a = new C4153e();
    }

    /* renamed from: a */
    public static C4153e m9637a() {
        return a.f9100a;
    }

    /* renamed from: b */
    public String m9647b() {
        return m9638a(this.f9099i, this.f9098h);
    }

    /* renamed from: c */
    public synchronized String m9648c() {
        return m9638a(this.f9099i, this.f9098h);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m9638a(int i9, int i10) {
        String str;
        if (i9 == 1) {
            String strM9644c = m9644c(this.f9095e);
            if ("".equals(strM9644c)) {
                str = "";
            } else {
                str = "&ll_pre=" + strM9644c;
            }
        }
        if (i10 != 1) {
            return str;
        }
        String strM9642b = m9642b(this.f9093c);
        if (!"".equals(strM9642b)) {
            str = str + "&cl_pre=" + strM9642b;
        }
        String strM9642b2 = m9642b(this.f9094d);
        if ("".equals(strM9642b2)) {
            return str;
        }
        return str + "&wf_pre=" + strM9642b2;
    }

    /* renamed from: b */
    private String m9642b(Deque<String> deque) {
        if (deque == null || deque.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        String strPeekFirst = deque.peekFirst();
        if (strPeekFirst != null) {
            try {
                String[] strArrSplit = strPeekFirst.split(",");
                int i9 = 0;
                for (String str : deque) {
                    if (strArrSplit.length != 3) {
                        break;
                    }
                    String[] strArrSplit2 = str.split(",");
                    if (i9 == 0) {
                        sb.append(strPeekFirst);
                    } else if (strArrSplit2.length != 3) {
                        i9++;
                    } else {
                        try {
                            sb.append((int) ((Double.parseDouble(strArrSplit[0]) - Double.parseDouble(strArrSplit2[0])) * Math.pow(10.0d, 6.0d)));
                            sb.append(",");
                            sb.append((int) ((Double.parseDouble(strArrSplit[1]) - Double.parseDouble(strArrSplit2[1])) * Math.pow(10.0d, 6.0d)));
                            sb.append(",");
                            sb.append(Long.parseLong(strArrSplit[2]) - Long.parseLong(strArrSplit2[2]));
                        } catch (Exception unused) {
                        }
                    }
                    if (i9 != deque.size() - 1) {
                        sb.append("|");
                    }
                    i9++;
                }
            } catch (Exception unused2) {
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0110 A[Catch: Exception -> 0x011b, TRY_LEAVE, TryCatch #1 {Exception -> 0x011b, blocks: (B:9:0x001a, B:10:0x0024, B:12:0x002a, B:15:0x0036, B:17:0x003d, B:29:0x0107, B:31:0x0110, B:19:0x0045), top: B:42:0x001a }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m9644c(Deque<String> deque) {
        int i9;
        int i10;
        int i11;
        if (deque == null || deque.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        String strPeekFirst = deque.peekFirst();
        if (strPeekFirst != null) {
            try {
                String[] strArrSplit = strPeekFirst.split(",");
                char c10 = 0;
                int i12 = 0;
                for (String str : deque) {
                    if (strArrSplit.length != 7) {
                        break;
                    }
                    String[] strArrSplit2 = str.split(",");
                    if (i12 == 0) {
                        sb.append(strPeekFirst);
                    } else if (strArrSplit2.length != 7) {
                        i12++;
                    } else {
                        try {
                            sb.append(Integer.parseInt(strArrSplit[c10]) - Integer.parseInt(strArrSplit2[c10]));
                            sb.append(",");
                            sb.append(Integer.parseInt(strArrSplit[1]) - Integer.parseInt(strArrSplit2[1]));
                            sb.append(",");
                            sb.append(new BigDecimal(strArrSplit[2]).subtract(new BigDecimal(strArrSplit2[2])));
                            sb.append(",");
                            sb.append(Long.parseLong(strArrSplit[3]) - Long.parseLong(strArrSplit2[3]));
                            sb.append(",");
                            sb.append(new BigDecimal(strArrSplit[4]).subtract(new BigDecimal(strArrSplit2[4])));
                            sb.append(",");
                            double dDoubleValue = new BigDecimal(strArrSplit[5]).subtract(new BigDecimal(strArrSplit2[5])).doubleValue();
                            double dDoubleValue2 = new BigDecimal(strArrSplit[6]).subtract(new BigDecimal(strArrSplit2[6])).doubleValue();
                            i10 = 1;
                            try {
                                i9 = i12;
                                try {
                                    sb.append((int) (dDoubleValue * Math.pow(10.0d, 6.0d)));
                                    sb.append(",");
                                    sb.append((int) (dDoubleValue2 * Math.pow(10.0d, 6.0d)));
                                } catch (Exception unused) {
                                }
                            } catch (Exception unused2) {
                                i9 = i12;
                            }
                        } catch (Exception unused3) {
                        }
                        i11 = i9;
                        if (i11 != deque.size() - i10) {
                            sb.append("|");
                        }
                        i12 = i11 + 1;
                        c10 = 0;
                    }
                    i9 = i12;
                    i10 = 1;
                    i11 = i9;
                    if (i11 != deque.size() - i10) {
                    }
                    i12 = i11 + 1;
                    c10 = 0;
                }
            } catch (Exception unused4) {
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    private void m9643b(String str, Deque<String> deque) {
        if (str == null || "".equals(str)) {
            return;
        }
        deque.addAll(Arrays.asList(new String(Base64.decode(str.getBytes(), 0)).split("\\|")));
    }

    /* renamed from: a */
    public void m9645a(Context context) {
        if (this.f9091a == null) {
            this.f9091a = C4167r.m9841a().m9844b(context);
        }
        SharedPreferences sharedPreferences = this.f9091a;
        if (sharedPreferences == null || this.f9092b) {
            return;
        }
        try {
            String string = sharedPreferences.getString("cl_pre", "");
            String string2 = this.f9091a.getString("wf_pre", "");
            String string3 = this.f9091a.getString("ll_pre", "");
            m9639a(string, this.f9093c);
            m9639a(string2, this.f9094d);
            m9643b(string3, this.f9095e);
        } catch (Exception unused) {
        }
        this.f9092b = true;
    }

    /* renamed from: a */
    public synchronized void m9646a(BDLocation bDLocation, String str, Location location) {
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
                    if (networkLocationType.contains("wf") && this.f9098h == 1) {
                        this.f9094d.offerFirst(bDLocation.getLongitude() + "," + bDLocation.getLatitude() + "," + C4280i.m10608c(bDLocation.getTime()));
                        deque = this.f9094d;
                        str2 = "wf";
                    } else {
                        if (!networkLocationType.contains("cl") || this.f9098h != 1) {
                            if (locType == 61 && this.f9099i == 1 && location != null) {
                                int radius = (int) bDLocation.getRadius();
                                DecimalFormat decimalFormat = new DecimalFormat("0.00");
                                DecimalFormat decimalFormat2 = new DecimalFormat("0.0");
                                DecimalFormat decimalFormat3 = new DecimalFormat("0.000000");
                                this.f9095e.offerFirst(bDLocation.getSatelliteNumber() + "," + radius + "," + decimalFormat.format(bDLocation.getAltitude()) + "," + C4280i.m10608c(bDLocation.getTime()) + "," + decimalFormat2.format(bDLocation.getSpeed()) + "," + decimalFormat3.format(location.getLongitude()) + "," + decimalFormat3.format(location.getLatitude()));
                                m9640a(this.f9095e);
                            }
                        }
                        this.f9093c.offerFirst(bDLocation.getLongitude() + "," + bDLocation.getLatitude() + "," + C4280i.m10608c(bDLocation.getTime()));
                        deque = this.f9093c;
                        str2 = "cl";
                    }
                    m9641a(deque, str2);
                }
            }
        }
    }

    /* renamed from: a */
    private void m9639a(String str, Deque<String> deque) {
        if (str == null || "".equals(str)) {
            return;
        }
        deque.addAll(Arrays.asList(new String(Base64.decode(str.getBytes(), 0)).split("\\|")));
    }

    /* renamed from: a */
    private void m9640a(Deque<String> deque) {
        if (deque == null || deque.isEmpty()) {
            return;
        }
        while (deque.size() > this.f9097g) {
            deque.pollLast();
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = deque.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            sb.append(it.next());
            if (i9 != deque.size() - 1) {
                sb.append("|");
            }
            i9++;
        }
        try {
            String str = new String(Base64.encode(sb.toString().getBytes(), 0));
            SharedPreferences.Editor editorEdit = this.f9091a.edit();
            editorEdit.putString("ll_pre", str);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m9641a(Deque<String> deque, String str) {
        if (deque == null || deque.isEmpty()) {
            return;
        }
        while (deque.size() > this.f9096f) {
            deque.pollLast();
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = deque.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            sb.append(it.next());
            if (i9 != deque.size() - 1) {
                sb.append("|");
            }
            i9++;
        }
        try {
            String str2 = new String(Base64.encode(sb.toString().getBytes(), 0));
            SharedPreferences.Editor editorEdit = this.f9091a.edit();
            editorEdit.putString(str + "_pre", str2);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }
}
