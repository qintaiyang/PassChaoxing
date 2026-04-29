package com.alibaba.sdk.android.httpdns.p061c;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.test.internal.runner.listener.InstrumentationResultPrinter;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p064f.C3800b;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import com.baidu.platform.comapi.map.MapController;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3789c extends C3788b implements InterfaceC3790d {

    /* renamed from: a */
    private int f7337a;

    /* renamed from: a */
    private long f7338a;

    /* renamed from: a */
    private final C3800b f7339a;

    /* renamed from: b */
    private int f7340b;

    /* renamed from: c */
    private int f7341c;

    /* renamed from: d */
    private int f7342d;

    /* renamed from: a */
    public int m8088a() {
        int i9;
        int[] iArrM8084b = m8084b();
        return (iArrM8084b == null || (i9 = this.f7340b) >= iArrM8084b.length || i9 < 0) ? CommonUtil.getPort(-1, this.f7339a.m8159e()) : CommonUtil.getPort(iArrM8084b[i9], this.f7339a.m8159e());
    }

    /* renamed from: b */
    public int m8094b() {
        int i9;
        int[] iArrM8082a = m8082a();
        return (iArrM8082a == null || (i9 = this.f7342d) >= iArrM8082a.length || i9 < 0) ? CommonUtil.getPort(-1, this.f7339a.m8159e()) : CommonUtil.getPort(iArrM8082a[i9], this.f7339a.m8159e());
    }

    /* renamed from: c */
    public String m8099c() {
        int i9;
        String[] strArrM8083a = m8083a();
        if (strArrM8083a == null || (i9 = this.f7342d) >= strArrM8083a.length || i9 < 0) {
            return null;
        }
        return strArrM8083a[i9];
    }

    @Override // com.alibaba.sdk.android.httpdns.p061c.C3788b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        C3789c c3789c = (C3789c) obj;
        return this.f7337a == c3789c.f7337a && this.f7340b == c3789c.f7340b && this.f7341c == c3789c.f7341c && this.f7342d == c3789c.f7342d && this.f7338a == c3789c.f7338a && this.f7339a.equals(c3789c.f7339a);
    }

    @Override // com.alibaba.sdk.android.httpdns.p061c.InterfaceC3790d
    /* renamed from: a */
    public void mo8089a(SharedPreferences.Editor editor) {
        editor.putString("serverIps", CommonUtil.translateStringArray(m8085b()));
        editor.putString("ports", CommonUtil.translateIntArray(m8084b()));
        editor.putInt(InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT, this.f7340b);
        editor.putInt("last", this.f7337a);
        editor.putString("serverIpsIpv6", CommonUtil.translateStringArray(m8083a()));
        editor.putString("portsIpv6", CommonUtil.translateIntArray(m8082a()));
        editor.putInt("currentIpv6", this.f7342d);
        editor.putInt("lastIpv6", this.f7341c);
        editor.putLong("servers_last_updated_time", this.f7338a);
        editor.putString("server_region", m8077a());
    }

    /* renamed from: b */
    public String m8095b() {
        int i9;
        String[] strArrM8085b = m8085b();
        if (strArrM8085b == null || (i9 = this.f7340b) >= strArrM8085b.length || i9 < 0) {
            return null;
        }
        return strArrM8085b[i9];
    }

    /* renamed from: c */
    public boolean m8100c(String str, int i9) {
        return m8087d(str, i9);
    }

    public C3789c(C3800b c3800b, String[] strArr, int[] iArr, String[] strArr2, int[] iArr2) {
        super(strArr, iArr, strArr2, iArr2, c3800b.m8157d());
        this.f7337a = 0;
        this.f7340b = 0;
        this.f7338a = 0L;
        this.f7341c = 0;
        this.f7342d = 0;
        this.f7339a = c3800b;
    }

    /* renamed from: d */
    private boolean m8087d(String str, int i9) {
        String[] strArrM8085b = m8085b();
        int[] iArrM8084b = m8084b();
        if (strArrM8085b != null && str.equals(strArrM8085b[this.f7340b]) && (iArrM8084b == null || iArrM8084b[this.f7340b] == i9)) {
            int i10 = this.f7340b + 1;
            this.f7340b = i10;
            if (i10 >= strArrM8085b.length) {
                this.f7340b = 0;
            }
            if (this.f7340b == this.f7337a) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.sdk.android.httpdns.p061c.InterfaceC3790d
    /* renamed from: a */
    public void mo8090a(SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString("server_region", m8077a());
        if (CommonUtil.regionEquals(string, m8077a())) {
            if (HttpDnsLog.m8384a()) {
                StringBuilder sb = new StringBuilder();
                sb.append("restore service ip of ");
                sb.append(TextUtils.isEmpty(string) ? MapController.DEFAULT_LAYER_TAG : string);
                HttpDnsLog.m8381a(sb.toString());
            }
            m8080a(string, CommonUtil.parseStringArray(sharedPreferences.getString("serverIps", CommonUtil.translateStringArray(m8085b()))), CommonUtil.parsePorts(sharedPreferences.getString("ports", CommonUtil.translateIntArray(m8084b()))), CommonUtil.parseStringArray(sharedPreferences.getString("serverIpsIpv6", CommonUtil.translateStringArray(m8083a()))), CommonUtil.parsePorts(sharedPreferences.getString("portsIpv6", CommonUtil.translateIntArray(m8082a()))));
            this.f7338a = sharedPreferences.getLong("servers_last_updated_time", 0L);
        }
    }

    /* renamed from: b */
    public synchronized void m8096b(String[] strArr, int[] iArr) {
        String[] strArrM8083a = m8083a();
        int[] iArrM8082a = m8082a();
        if (strArrM8083a.length != strArr.length) {
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("abort rank server ip count changed, current ipv6s: " + Arrays.toString(strArrM8083a) + ", sorted ipv6s: " + Arrays.toString(strArr));
            }
            return;
        }
        for (int i9 = 0; i9 != strArr.length; i9++) {
            if (!m8086a(strArrM8083a, iArrM8082a, strArr[i9], iArr == null ? -1 : iArr[i9])) {
                if (HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8381a("abort rank server ip as changed, current ipv6s: " + Arrays.toString(strArrM8083a) + ", ports: " + Arrays.toString(iArrM8082a) + ", sorted ipv6s: " + Arrays.toString(strArr) + ", ports: " + Arrays.toString(iArr));
                }
                return;
            }
        }
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("update ranked server ipv6s: " + Arrays.toString(strArr) + ", ports: " + Arrays.toString(iArr));
        }
        if (m8081a(strArr, iArr)) {
            this.f7341c = 0;
            this.f7342d = 0;
        }
    }

    /* renamed from: e */
    public boolean m8101e(String str, int i9) {
        String[] strArrM8083a = m8083a();
        int[] iArrM8082a = m8082a();
        if (strArrM8083a != null && str.equals(strArrM8083a[this.f7342d]) && (iArrM8082a == null || iArrM8082a[this.f7342d] == i9)) {
            int i10 = this.f7342d + 1;
            this.f7342d = i10;
            if (i10 >= strArrM8083a.length) {
                this.f7342d = 0;
            }
            if (this.f7342d == this.f7341c) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.sdk.android.httpdns.p061c.C3788b
    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), this.f7339a, Integer.valueOf(this.f7337a), Integer.valueOf(this.f7340b), Integer.valueOf(this.f7341c), Integer.valueOf(this.f7342d), Long.valueOf(this.f7338a)});
    }

    /* renamed from: a */
    public synchronized void m8091a(String[] strArr, int[] iArr) {
        String[] strArrM8085b = m8085b();
        int[] iArrM8084b = m8084b();
        String strM8077a = m8077a();
        if (strArrM8085b.length != strArr.length) {
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("abort rank server ip count changed, current ips: " + Arrays.toString(strArrM8085b) + ", sorted ips: " + Arrays.toString(strArr));
            }
            return;
        }
        for (int i9 = 0; i9 != strArr.length; i9++) {
            if (!m8086a(strArrM8085b, iArrM8084b, strArr[i9], iArr == null ? -1 : iArr[i9])) {
                if (HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8381a("abort rank server ip as changed, current ips: " + Arrays.toString(strArrM8085b) + ", ports: " + Arrays.toString(iArrM8084b) + ", sorted ips: " + Arrays.toString(strArr) + ", ports: " + Arrays.toString(iArr));
                }
                return;
            }
        }
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("update ranked server ips: " + Arrays.toString(strArr) + ", ports: " + Arrays.toString(iArr));
        }
        if (m8079a(strM8077a, strArr, iArr)) {
            this.f7337a = 0;
            this.f7340b = 0;
        }
    }

    /* renamed from: b */
    public boolean m8097b(String str, int i9) {
        String[] strArrM8083a = m8083a();
        int[] iArrM8082a = m8082a();
        if (strArrM8083a == null || !strArrM8083a[this.f7342d].equals(str) || (iArrM8082a != null && iArrM8082a[this.f7342d] != i9)) {
            return false;
        }
        int i10 = this.f7341c;
        int i11 = this.f7342d;
        if (i10 == i11) {
            return true;
        }
        this.f7341c = i11;
        this.f7339a.m8138a();
        return true;
    }

    /* renamed from: a */
    public boolean m8092a() {
        return System.currentTimeMillis() - this.f7338a >= 86400000;
    }

    /* renamed from: b */
    public synchronized boolean m8098b(String str, String[] strArr, int[] iArr, String[] strArr2, int[] iArr2) {
        boolean zM8079a;
        boolean zM8081a;
        try {
            String strFixRegion = CommonUtil.fixRegion(str);
            if (strArr == null || strArr.length == 0) {
                strArr = this.f7339a.m8148b().m8085b();
                iArr = this.f7339a.m8148b().m8084b();
            }
            if (strArr2 == null || strArr2.length == 0) {
                strArr2 = this.f7339a.m8148b().m8083a();
                iArr2 = this.f7339a.m8148b().m8082a();
            }
            zM8079a = m8079a(strFixRegion, strArr, iArr);
            zM8081a = m8081a(strArr2, iArr2);
            if (zM8079a) {
                this.f7337a = 0;
                this.f7340b = 0;
            }
            if (zM8081a) {
                this.f7341c = 0;
                this.f7342d = 0;
            }
            if (!CommonUtil.isSameServer(strArr, iArr, this.f7339a.m8148b().m8085b(), this.f7339a.m8148b().m8084b()) || !CommonUtil.isSameServer(strArr2, iArr2, this.f7339a.m8148b().m8083a(), this.f7339a.m8148b().m8082a())) {
                this.f7338a = System.currentTimeMillis();
                this.f7339a.m8138a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zM8079a || zM8081a;
    }

    /* renamed from: a */
    public boolean m8093a(String str, int i9) {
        String[] strArrM8085b = m8085b();
        int[] iArrM8084b = m8084b();
        if (strArrM8085b == null || !strArrM8085b[this.f7340b].equals(str) || (iArrM8084b != null && iArrM8084b[this.f7340b] != i9)) {
            return false;
        }
        int i10 = this.f7337a;
        int i11 = this.f7340b;
        if (i10 == i11) {
            return true;
        }
        this.f7337a = i11;
        this.f7339a.m8138a();
        return true;
    }

    /* renamed from: a */
    private boolean m8086a(String[] strArr, int[] iArr, String str, int i9) {
        if (strArr != null && strArr.length != 0) {
            for (int i10 = 0; i10 != strArr.length; i10++) {
                if (TextUtils.equals(strArr[i10], str)) {
                    if (iArr == null) {
                        return i9 <= 0;
                    }
                    if (i10 < iArr.length) {
                        if (iArr[i10] == i9) {
                            return true;
                        }
                    } else if (i9 <= 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
