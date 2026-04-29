package com.baidu.location.p135b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import androidx.exifinterface.media.ExifInterface;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import io.noties.markwon.ext.latex.C34207e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.joda.time.DateTimeConstants;
import p501d1.InterfaceC32369r;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.baidu.location.b.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4694s {

    /* renamed from: a */
    private static final double[] f11058a = {1999.0d, 8.0d, 22.0d, 0.0d, 0.0d, 0.0d};

    /* renamed from: b */
    private HashMap<String, c> f11059b = new HashMap<>();

    /* renamed from: c */
    private HashMap<String, String> f11060c = new HashMap<>();

    /* renamed from: com.baidu.location.b.s$a */
    public static class a {

        /* renamed from: a */
        private static C4694s f11061a = new C4694s();
    }

    /* renamed from: com.baidu.location.b.s$b */
    public class b {

        /* renamed from: a */
        int f11062a = 0;

        /* renamed from: b */
        double f11063b = 0.0d;

        public b() {
        }
    }

    /* renamed from: com.baidu.location.b.s$c */
    public class c {

        /* renamed from: b */
        private boolean f11066b;

        /* renamed from: c */
        private boolean f11067c;

        /* renamed from: d */
        private long f11068d;

        /* renamed from: e */
        private int f11069e;

        /* renamed from: f */
        private int f11070f;

        /* renamed from: g */
        private ArrayList<String> f11071g;

        /* renamed from: h */
        private ArrayList<Integer> f11072h;

        /* renamed from: i */
        private int f11073i;

        /* renamed from: j */
        private double f11074j;

        /* renamed from: k */
        private double f11075k;

        /* renamed from: l */
        private double f11076l;

        /* renamed from: m */
        private int f11077m;

        /* renamed from: n */
        private int f11078n;

        /* renamed from: o */
        private b f11079o;

        /* renamed from: a */
        private b m13133a(int i11, double d11) {
            b bVarM13134a = m13134a(C4694s.f11058a);
            if (d11 < -1.0E9d || 1.0E9d < d11) {
                d11 = 0.0d;
            }
            int i12 = (int) d11;
            bVarM13134a.f11062a += (i11 * DateTimeConstants.SECONDS_PER_WEEK) + i12;
            bVarM13134a.f11063b = d11 - i12;
            return bVarM13134a;
        }

        @TargetApi(24)
        /* renamed from: b */
        private String m13142b(GnssNavigationMessage gnssNavigationMessage) {
            StringBuilder sb2 = new StringBuilder();
            byte[] data = gnssNavigationMessage.getData();
            int length = data.length;
            for (int i11 = 0; i11 < length; i11++) {
                String strReplace = String.format("%8s", Integer.toBinaryString(data[i11] & 255)).replace(C34207e.f129636e, '0');
                if (i11 % 4 == 0) {
                    strReplace = strReplace.substring(2, 8);
                }
                sb2.append(strReplace);
            }
            return sb2.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public String m13145c() {
            StringBuilder sb2 = new StringBuilder();
            if (!this.f11067c) {
                return sb2.toString();
            }
            if (this.f11070f == 1537) {
                m13147d();
            }
            sb2.append(this.f11079o.f11062a);
            sb2.append('|');
            boolean z11 = true;
            for (int i11 = 0; i11 < this.f11071g.size(); i11++) {
                if (z11) {
                    z11 = false;
                } else {
                    sb2.append(',');
                }
                sb2.append(this.f11071g.get(i11));
            }
            this.f11066b = true;
            return sb2.toString();
        }

        /* renamed from: d */
        private void m13147d() {
            int i11;
            b bVarM13133a = m13133a(this.f11073i, this.f11074j);
            double d11 = ((r1.f11062a - bVarM13133a.f11062a) + m13133a(this.f11073i, this.f11075k).f11063b) - bVarM13133a.f11063b;
            if (d11 <= 302400.0d) {
                if (d11 < -302400.0d) {
                    i11 = this.f11073i + 1;
                }
                this.f11079o = m13133a(this.f11073i, this.f11076l);
                this.f11078n = this.f11073i + 1024;
            }
            i11 = this.f11073i - 1;
            this.f11073i = i11;
            this.f11079o = m13133a(this.f11073i, this.f11076l);
            this.f11078n = this.f11073i + 1024;
        }

        public c(int i11, int i12) {
            m13138a(i11, i12);
            this.f11073i = 0;
            this.f11074j = 0.0d;
            this.f11075k = 0.0d;
            this.f11076l = 0.0d;
            this.f11077m = 0;
            this.f11078n = 0;
            this.f11079o = C4694s.this.new b();
        }

        /* renamed from: a */
        private b m13134a(double[] dArr) {
            int[] iArr = {1, 32, 60, 91, 121, 152, InterfaceC32369r.f125210i1, 213, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, DefaultImageHeaderParser.f16155n, 305, 335};
            b bVar = C4694s.this.new b();
            int i11 = 0;
            int i12 = (int) dArr[0];
            int i13 = (int) dArr[1];
            int i14 = (int) dArr[2];
            if (i12 >= 1970 && 2099 >= i12 && i13 >= 1 && 12 >= i13) {
                int i15 = (((((i12 - 1970) * 365) + ((i12 - 1969) / 4)) + iArr[i13 - 1]) + i14) - 2;
                if (i12 % 4 == 0 && i13 >= 3) {
                    i11 = 1;
                }
                int iFloor = (int) Math.floor(dArr[5]);
                bVar.f11062a = ((i15 + i11) * 86400) + (((int) dArr[3]) * 3600) + (((int) dArr[4]) * 60) + iFloor;
                bVar.f11063b = dArr[5] - iFloor;
            }
            return bVar;
        }

        /* renamed from: b */
        private void m13143b(String str) {
            this.f11073i = Integer.parseInt(str.substring(96, 108), 2);
            this.f11074j = Long.parseLong(str.substring(108, 128), 2);
        }

        /* renamed from: c */
        private void m13146c(String str) {
            this.f11075k = Long.parseLong(str.substring(16, 30), 2) * 60.0d;
        }

        /* renamed from: d */
        private void m13148d(String str) {
            this.f11076l = Long.parseLong(str.substring(54, 68), 2) * 60;
        }

        /* renamed from: e */
        private void m13149e(String str) {
            this.f11077m = Integer.parseInt(str.substring(42, 46), 2);
        }

        @TargetApi(24)
        /* renamed from: a */
        private String m13135a(GnssNavigationMessage gnssNavigationMessage) {
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : gnssNavigationMessage.getData()) {
                sb2.append(String.format("%8s", Integer.toBinaryString(b11 & 255)).replace(C34207e.f129636e, '0'));
            }
            return sb2.toString();
        }

        /* renamed from: b */
        private boolean m13144b() {
            if (this.f11072h == null) {
                return false;
            }
            for (int i11 = 0; i11 < this.f11072h.size(); i11++) {
                if (this.f11072h.get(i11).intValue() != i11) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: a */
        private void m13137a() {
            if (this.f11071g.size() != 0) {
                for (int i11 = 0; i11 < this.f11071g.size(); i11++) {
                    if (!this.f11071g.get(i11).contains("None")) {
                    }
                }
                this.f11067c = true;
                return;
            }
            this.f11067c = false;
        }

        /* renamed from: a */
        private void m13138a(int i11, int i12) {
            int i13 = this.f11070f;
            int i14 = 5;
            if (i13 != 257 && i13 != 769) {
                i14 = i13 != 1537 ? i13 != 1281 ? i13 != 1282 ? 0 : 10 : 3 : 6;
            }
            ArrayList<String> arrayList = this.f11071g;
            if (arrayList != null) {
                arrayList.clear();
            } else {
                this.f11071g = new ArrayList<>();
            }
            ArrayList<Integer> arrayList2 = this.f11072h;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                this.f11072h = new ArrayList<>();
            }
            for (int i15 = 0; i15 < i14; i15++) {
                this.f11071g.add("None");
            }
            this.f11069e = i11;
            this.f11070f = i12;
            this.f11066b = false;
            this.f11067c = false;
            this.f11068d = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @TargetApi(24)
        /* renamed from: a */
        public void m13139a(GnssNavigationMessage gnssNavigationMessage, long j11) throws NumberFormatException {
            int type = gnssNavigationMessage.getType();
            int svid = gnssNavigationMessage.getSvid();
            int submessageId = gnssNavigationMessage.getSubmessageId();
            byte[] data = gnssNavigationMessage.getData();
            if (j11 - this.f11068d > 1200 || this.f11066b || this.f11071g.size() == 0 || type != this.f11070f || svid != this.f11069e) {
                m13138a(svid, type);
            }
            if ((type == 1282 || type == 1281) && !m13144b()) {
                m13138a(svid, type);
            }
            if (this.f11071g.size() == 0) {
                return;
            }
            int i11 = this.f11070f;
            boolean z11 = true;
            int i12 = i11 == 1537 ? 0 : 1;
            if (i11 == 1282) {
                if (submessageId != 1) {
                    return;
                }
                m13149e(m13142b(gnssNavigationMessage));
                submessageId = this.f11077m;
            }
            int i13 = submessageId - i12;
            if (i13 >= this.f11071g.size()) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : data) {
                if (z11) {
                    z11 = false;
                } else {
                    sb2.append(',');
                }
                sb2.append((int) b11);
            }
            this.f11071g.set(i13, sb2.toString());
            if (type == 1281 || type == 1282) {
                this.f11072h.add(Integer.valueOf(i13));
            }
            if (this.f11070f == 1537) {
                m13141a(m13135a(gnssNavigationMessage));
            }
            m13137a();
            this.f11068d = j11;
        }

        /* renamed from: a */
        private void m13141a(String str) throws NumberFormatException {
            StringBuilder sb2;
            int i11;
            char cCharAt = str.charAt(0);
            char cCharAt2 = str.charAt(120);
            if (cCharAt == '1' && cCharAt2 == '0') {
                sb2 = new StringBuilder();
                sb2.append(str.substring(2, 18));
                i11 = 234;
            } else {
                if (cCharAt != '0' || cCharAt2 != '1') {
                    return;
                }
                sb2 = new StringBuilder();
                sb2.append(str.substring(2, 114));
                i11 = 138;
            }
            sb2.append(str.substring(122, i11));
            String string = sb2.toString();
            int i12 = Integer.parseInt(string.substring(0, 6), 2);
            if (i12 == 0) {
                m13143b(string);
            } else if (i12 == 1) {
                m13146c(string);
            } else if (i12 == 4) {
                m13148d(string);
            }
        }
    }

    /* renamed from: a */
    public static C4694s m13128a() {
        return a.f11061a;
    }

    @TargetApi(24)
    /* renamed from: a */
    public void m13130a(GnssNavigationMessage gnssNavigationMessage, long j11) throws NumberFormatException {
        HashMap<String, c> map;
        int svid = gnssNavigationMessage.getSvid();
        int type = gnssNavigationMessage.getType();
        String str = (type != 257 ? type != 769 ? type != 1537 ? type != 1281 ? type != 1282 ? "none" : "CT" : "CO" : ExifInterface.LONGITUDE_EAST : "R" : "G") + svid;
        if (str.contains("none") || (map = this.f11059b) == null) {
            return;
        }
        if (!map.containsKey(str)) {
            this.f11059b.put(str, new c(svid, type));
        }
        this.f11059b.get(str).m13139a(gnssNavigationMessage, j11);
    }

    /* renamed from: b */
    public ArrayList<String> m13131b() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (Map.Entry<String, c> entry : this.f11059b.entrySet()) {
            String key = entry.getKey();
            String strM13145c = entry.getValue().m13145c();
            if (strM13145c != null && strM13145c.length() != 0) {
                if (this.f11060c.containsKey(key)) {
                    if (strM13145c.substring(0, 100).equals(this.f11060c.get(key).substring(0, 100))) {
                    }
                } else {
                    this.f11060c.put(key, strM13145c);
                }
                arrayList.add(key + '|' + strM13145c);
            }
        }
        return arrayList;
    }
}
