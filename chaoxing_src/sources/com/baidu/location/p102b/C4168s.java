package com.baidu.location.p102b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import androidx.exifinterface.media.ExifInterface;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p179d1.InterfaceC5687r;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.baidu.location.b.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4168s {

    /* renamed from: a */
    private static final double[] f9331a = {1999.0d, 8.0d, 22.0d, 0.0d, 0.0d, 0.0d};

    /* renamed from: b */
    private HashMap<String, c> f9332b = new HashMap<>();

    /* renamed from: c */
    private HashMap<String, String> f9333c = new HashMap<>();

    /* renamed from: com.baidu.location.b.s$a */
    public static class a {

        /* renamed from: a */
        private static C4168s f9334a = new C4168s();
    }

    /* renamed from: com.baidu.location.b.s$b */
    public class b {

        /* renamed from: a */
        int f9335a = 0;

        /* renamed from: b */
        double f9336b = 0.0d;

        public b() {
        }
    }

    /* renamed from: com.baidu.location.b.s$c */
    public class c {

        /* renamed from: b */
        private boolean f9339b;

        /* renamed from: c */
        private boolean f9340c;

        /* renamed from: d */
        private long f9341d;

        /* renamed from: e */
        private int f9342e;

        /* renamed from: f */
        private int f9343f;

        /* renamed from: g */
        private ArrayList<String> f9344g;

        /* renamed from: h */
        private ArrayList<Integer> f9345h;

        /* renamed from: i */
        private int f9346i;

        /* renamed from: j */
        private double f9347j;

        /* renamed from: k */
        private double f9348k;

        /* renamed from: l */
        private double f9349l;

        /* renamed from: m */
        private int f9350m;

        /* renamed from: n */
        private int f9351n;

        /* renamed from: o */
        private b f9352o;

        /* renamed from: a */
        private b m9852a(int i9, double d10) {
            b bVarM9853a = m9853a(C4168s.f9331a);
            if (d10 < -1.0E9d || 1.0E9d < d10) {
                d10 = 0.0d;
            }
            int i10 = (int) d10;
            bVarM9853a.f9335a += (i9 * 604800) + i10;
            bVarM9853a.f9336b = d10 - i10;
            return bVarM9853a;
        }

        @TargetApi(24)
        /* renamed from: b */
        private String m9861b(GnssNavigationMessage gnssNavigationMessage) {
            StringBuilder sb = new StringBuilder();
            byte[] data = gnssNavigationMessage.getData();
            int length = data.length;
            for (int i9 = 0; i9 < length; i9++) {
                String strReplace = String.format("%8s", Integer.toBinaryString(data[i9] & 255)).replace(' ', '0');
                if (i9 % 4 == 0) {
                    strReplace = strReplace.substring(2, 8);
                }
                sb.append(strReplace);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public String m9864c() {
            StringBuilder sb = new StringBuilder();
            if (!this.f9340c) {
                return sb.toString();
            }
            if (this.f9343f == 1537) {
                m9866d();
            }
            sb.append(this.f9352o.f9335a);
            sb.append('|');
            boolean z9 = true;
            for (int i9 = 0; i9 < this.f9344g.size(); i9++) {
                if (z9) {
                    z9 = false;
                } else {
                    sb.append(',');
                }
                sb.append(this.f9344g.get(i9));
            }
            this.f9339b = true;
            return sb.toString();
        }

        /* renamed from: d */
        private void m9866d() {
            int i9;
            b bVarM9852a = m9852a(this.f9346i, this.f9347j);
            double d10 = ((r1.f9335a - bVarM9852a.f9335a) + m9852a(this.f9346i, this.f9348k).f9336b) - bVarM9852a.f9336b;
            if (d10 <= 302400.0d) {
                if (d10 < -302400.0d) {
                    i9 = this.f9346i + 1;
                }
                this.f9352o = m9852a(this.f9346i, this.f9349l);
                this.f9351n = this.f9346i + 1024;
            }
            i9 = this.f9346i - 1;
            this.f9346i = i9;
            this.f9352o = m9852a(this.f9346i, this.f9349l);
            this.f9351n = this.f9346i + 1024;
        }

        public c(int i9, int i10) {
            m9857a(i9, i10);
            this.f9346i = 0;
            this.f9347j = 0.0d;
            this.f9348k = 0.0d;
            this.f9349l = 0.0d;
            this.f9350m = 0;
            this.f9351n = 0;
            this.f9352o = C4168s.this.new b();
        }

        /* renamed from: a */
        private b m9853a(double[] dArr) {
            int[] iArr = {1, 32, 60, 91, InterfaceC5687r.f17552i0, InterfaceC5687r.f17486F0, InterfaceC5687r.f17553i1, 213, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, DefaultImageHeaderParser.f14428n, 305, 335};
            b bVar = C4168s.this.new b();
            int i9 = 0;
            int i10 = (int) dArr[0];
            int i11 = (int) dArr[1];
            int i12 = (int) dArr[2];
            if (i10 >= 1970 && 2099 >= i10 && i11 >= 1 && 12 >= i11) {
                int i13 = (((((i10 - 1970) * 365) + ((i10 - 1969) / 4)) + iArr[i11 - 1]) + i12) - 2;
                if (i10 % 4 == 0 && i11 >= 3) {
                    i9 = 1;
                }
                int iFloor = (int) Math.floor(dArr[5]);
                bVar.f9335a = ((i13 + i9) * 86400) + (((int) dArr[3]) * 3600) + (((int) dArr[4]) * 60) + iFloor;
                bVar.f9336b = dArr[5] - iFloor;
            }
            return bVar;
        }

        /* renamed from: b */
        private void m9862b(String str) {
            this.f9346i = Integer.parseInt(str.substring(96, 108), 2);
            this.f9347j = Long.parseLong(str.substring(108, 128), 2);
        }

        /* renamed from: c */
        private void m9865c(String str) {
            this.f9348k = Long.parseLong(str.substring(16, 30), 2) * 60.0d;
        }

        /* renamed from: d */
        private void m9867d(String str) {
            this.f9349l = Long.parseLong(str.substring(54, 68), 2) * 60;
        }

        /* renamed from: e */
        private void m9868e(String str) {
            this.f9350m = Integer.parseInt(str.substring(42, 46), 2);
        }

        @TargetApi(24)
        /* renamed from: a */
        private String m9854a(GnssNavigationMessage gnssNavigationMessage) {
            StringBuilder sb = new StringBuilder();
            for (byte b2 : gnssNavigationMessage.getData()) {
                sb.append(String.format("%8s", Integer.toBinaryString(b2 & 255)).replace(' ', '0'));
            }
            return sb.toString();
        }

        /* renamed from: b */
        private boolean m9863b() {
            if (this.f9345h == null) {
                return false;
            }
            for (int i9 = 0; i9 < this.f9345h.size(); i9++) {
                if (this.f9345h.get(i9).intValue() != i9) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: a */
        private void m9856a() {
            if (this.f9344g.size() != 0) {
                for (int i9 = 0; i9 < this.f9344g.size(); i9++) {
                    if (!this.f9344g.get(i9).contains("None")) {
                    }
                }
                this.f9340c = true;
                return;
            }
            this.f9340c = false;
        }

        /* renamed from: a */
        private void m9857a(int i9, int i10) {
            int i11 = this.f9343f;
            int i12 = 5;
            if (i11 != 257 && i11 != 769) {
                i12 = i11 != 1537 ? i11 != 1281 ? i11 != 1282 ? 0 : 10 : 3 : 6;
            }
            ArrayList<String> arrayList = this.f9344g;
            if (arrayList != null) {
                arrayList.clear();
            } else {
                this.f9344g = new ArrayList<>();
            }
            ArrayList<Integer> arrayList2 = this.f9345h;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                this.f9345h = new ArrayList<>();
            }
            for (int i13 = 0; i13 < i12; i13++) {
                this.f9344g.add("None");
            }
            this.f9342e = i9;
            this.f9343f = i10;
            this.f9339b = false;
            this.f9340c = false;
            this.f9341d = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @TargetApi(24)
        /* renamed from: a */
        public void m9858a(GnssNavigationMessage gnssNavigationMessage, long j9) throws NumberFormatException {
            int type = gnssNavigationMessage.getType();
            int svid = gnssNavigationMessage.getSvid();
            int submessageId = gnssNavigationMessage.getSubmessageId();
            byte[] data = gnssNavigationMessage.getData();
            if (j9 - this.f9341d > 1200 || this.f9339b || this.f9344g.size() == 0 || type != this.f9343f || svid != this.f9342e) {
                m9857a(svid, type);
            }
            if ((type == 1282 || type == 1281) && !m9863b()) {
                m9857a(svid, type);
            }
            if (this.f9344g.size() == 0) {
                return;
            }
            int i9 = this.f9343f;
            boolean z9 = true;
            int i10 = i9 == 1537 ? 0 : 1;
            if (i9 == 1282) {
                if (submessageId != 1) {
                    return;
                }
                m9868e(m9861b(gnssNavigationMessage));
                submessageId = this.f9350m;
            }
            int i11 = submessageId - i10;
            if (i11 >= this.f9344g.size()) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (byte b2 : data) {
                if (z9) {
                    z9 = false;
                } else {
                    sb.append(',');
                }
                sb.append((int) b2);
            }
            this.f9344g.set(i11, sb.toString());
            if (type == 1281 || type == 1282) {
                this.f9345h.add(Integer.valueOf(i11));
            }
            if (this.f9343f == 1537) {
                m9860a(m9854a(gnssNavigationMessage));
            }
            m9856a();
            this.f9341d = j9;
        }

        /* renamed from: a */
        private void m9860a(String str) throws NumberFormatException {
            StringBuilder sb;
            int i9;
            char cCharAt = str.charAt(0);
            char cCharAt2 = str.charAt(120);
            if (cCharAt == '1' && cCharAt2 == '0') {
                sb = new StringBuilder();
                sb.append(str.substring(2, 18));
                i9 = 234;
            } else {
                if (cCharAt != '0' || cCharAt2 != '1') {
                    return;
                }
                sb = new StringBuilder();
                sb.append(str.substring(2, 114));
                i9 = 138;
            }
            sb.append(str.substring(122, i9));
            String string = sb.toString();
            int i10 = Integer.parseInt(string.substring(0, 6), 2);
            if (i10 == 0) {
                m9862b(string);
            } else if (i10 == 1) {
                m9865c(string);
            } else if (i10 == 4) {
                m9867d(string);
            }
        }
    }

    /* renamed from: a */
    public static C4168s m9847a() {
        return a.f9334a;
    }

    @TargetApi(24)
    /* renamed from: a */
    public void m9849a(GnssNavigationMessage gnssNavigationMessage, long j9) throws NumberFormatException {
        HashMap<String, c> map;
        int svid = gnssNavigationMessage.getSvid();
        int type = gnssNavigationMessage.getType();
        String str = (type != 257 ? type != 769 ? type != 1537 ? type != 1281 ? type != 1282 ? "none" : "CT" : "CO" : ExifInterface.LONGITUDE_EAST : "R" : "G") + svid;
        if (str.contains("none") || (map = this.f9332b) == null) {
            return;
        }
        if (!map.containsKey(str)) {
            this.f9332b.put(str, new c(svid, type));
        }
        this.f9332b.get(str).m9858a(gnssNavigationMessage, j9);
    }

    /* renamed from: b */
    public ArrayList<String> m9850b() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (Map.Entry<String, c> entry : this.f9332b.entrySet()) {
            String key = entry.getKey();
            String strM9864c = entry.getValue().m9864c();
            if (strM9864c != null && strM9864c.length() != 0) {
                if (this.f9333c.containsKey(key)) {
                    if (strM9864c.substring(0, 100).equals(this.f9333c.get(key).substring(0, 100))) {
                    }
                } else {
                    this.f9333c.put(key, strM9864c);
                }
                arrayList.add(key + '|' + strM9864c);
            }
        }
        return arrayList;
    }
}
