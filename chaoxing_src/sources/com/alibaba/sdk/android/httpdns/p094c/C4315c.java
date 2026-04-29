package com.alibaba.sdk.android.httpdns.p094c;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.test.internal.runner.listener.InstrumentationResultPrinter;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p097f.C4326b;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4315c extends C4314b implements InterfaceC4316d {

    /* renamed from: a */
    private int f9064a;

    /* renamed from: a */
    private long f9065a;

    /* renamed from: a */
    private final C4326b f9066a;

    /* renamed from: b */
    private int f9067b;

    /* renamed from: c */
    private int f9068c;

    /* renamed from: d */
    private int f9069d;

    /* renamed from: a */
    public int m11370a() {
        int i11;
        int[] iArrM11366b = m11366b();
        return (iArrM11366b == null || (i11 = this.f9067b) >= iArrM11366b.length || i11 < 0) ? CommonUtil.getPort(-1, this.f9066a.m11441e()) : CommonUtil.getPort(iArrM11366b[i11], this.f9066a.m11441e());
    }

    /* renamed from: b */
    public int m11376b() {
        int i11;
        int[] iArrM11364a = m11364a();
        return (iArrM11364a == null || (i11 = this.f9069d) >= iArrM11364a.length || i11 < 0) ? CommonUtil.getPort(-1, this.f9066a.m11441e()) : CommonUtil.getPort(iArrM11364a[i11], this.f9066a.m11441e());
    }

    /* renamed from: c */
    public String m11381c() {
        int i11;
        String[] strArrM11365a = m11365a();
        if (strArrM11365a == null || (i11 = this.f9069d) >= strArrM11365a.length || i11 < 0) {
            return null;
        }
        return strArrM11365a[i11];
    }

    @Override // com.alibaba.sdk.android.httpdns.p094c.C4314b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        C4315c c4315c = (C4315c) obj;
        return this.f9064a == c4315c.f9064a && this.f9067b == c4315c.f9067b && this.f9068c == c4315c.f9068c && this.f9069d == c4315c.f9069d && this.f9065a == c4315c.f9065a && this.f9066a.equals(c4315c.f9066a);
    }

    @Override // com.alibaba.sdk.android.httpdns.p094c.InterfaceC4316d
    /* renamed from: a */
    public void mo11371a(SharedPreferences.Editor editor) {
        editor.putString("serverIps", CommonUtil.translateStringArray(m11367b()));
        editor.putString("ports", CommonUtil.translateIntArray(m11366b()));
        editor.putInt(InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT, this.f9067b);
        editor.putInt("last", this.f9064a);
        editor.putString("serverIpsIpv6", CommonUtil.translateStringArray(m11365a()));
        editor.putString("portsIpv6", CommonUtil.translateIntArray(m11364a()));
        editor.putInt("currentIpv6", this.f9069d);
        editor.putInt("lastIpv6", this.f9068c);
        editor.putLong("servers_last_updated_time", this.f9065a);
        editor.putString("server_region", m11359a());
    }

    /* renamed from: b */
    public String m11377b() {
        int i11;
        String[] strArrM11367b = m11367b();
        if (strArrM11367b == null || (i11 = this.f9067b) >= strArrM11367b.length || i11 < 0) {
            return null;
        }
        return strArrM11367b[i11];
    }

    /* renamed from: c */
    public boolean m11382c(String str, int i11) {
        return m11369d(str, i11);
    }

    public C4315c(C4326b c4326b, String[] strArr, int[] iArr, String[] strArr2, int[] iArr2) {
        super(strArr, iArr, strArr2, iArr2, c4326b.m11439d());
        this.f9064a = 0;
        this.f9067b = 0;
        this.f9065a = 0L;
        this.f9068c = 0;
        this.f9069d = 0;
        this.f9066a = c4326b;
    }

    /* renamed from: d */
    private boolean m11369d(String str, int i11) {
        String[] strArrM11367b = m11367b();
        int[] iArrM11366b = m11366b();
        if (strArrM11367b != null && str.equals(strArrM11367b[this.f9067b]) && (iArrM11366b == null || iArrM11366b[this.f9067b] == i11)) {
            int i12 = this.f9067b + 1;
            this.f9067b = i12;
            if (i12 >= strArrM11367b.length) {
                this.f9067b = 0;
            }
            if (this.f9067b == this.f9064a) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.sdk.android.httpdns.p094c.InterfaceC4316d
    /* renamed from: a */
    public void mo11372a(SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString("server_region", m11359a());
        if (CommonUtil.regionEquals(string, m11359a())) {
            if (HttpDnsLog.m11666a()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("restore service ip of ");
                sb2.append(TextUtils.isEmpty(string) ? "default" : string);
                HttpDnsLog.m11663a(sb2.toString());
            }
            m11362a(string, CommonUtil.parseStringArray(sharedPreferences.getString("serverIps", CommonUtil.translateStringArray(m11367b()))), CommonUtil.parsePorts(sharedPreferences.getString("ports", CommonUtil.translateIntArray(m11366b()))), CommonUtil.parseStringArray(sharedPreferences.getString("serverIpsIpv6", CommonUtil.translateStringArray(m11365a()))), CommonUtil.parsePorts(sharedPreferences.getString("portsIpv6", CommonUtil.translateIntArray(m11364a()))));
            this.f9065a = sharedPreferences.getLong("servers_last_updated_time", 0L);
        }
    }

    /* renamed from: b */
    public synchronized void m11378b(String[] strArr, int[] iArr) {
        String[] strArrM11365a = m11365a();
        int[] iArrM11364a = m11364a();
        if (strArrM11365a.length != strArr.length) {
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("abort rank server ip count changed, current ipv6s: " + Arrays.toString(strArrM11365a) + ", sorted ipv6s: " + Arrays.toString(strArr));
            }
            return;
        }
        for (int i11 = 0; i11 != strArr.length; i11++) {
            if (!m11368a(strArrM11365a, iArrM11364a, strArr[i11], iArr == null ? -1 : iArr[i11])) {
                if (HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11663a("abort rank server ip as changed, current ipv6s: " + Arrays.toString(strArrM11365a) + ", ports: " + Arrays.toString(iArrM11364a) + ", sorted ipv6s: " + Arrays.toString(strArr) + ", ports: " + Arrays.toString(iArr));
                }
                return;
            }
        }
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("update ranked server ipv6s: " + Arrays.toString(strArr) + ", ports: " + Arrays.toString(iArr));
        }
        if (m11363a(strArr, iArr)) {
            this.f9068c = 0;
            this.f9069d = 0;
        }
    }

    /* renamed from: e */
    public boolean m11383e(String str, int i11) {
        String[] strArrM11365a = m11365a();
        int[] iArrM11364a = m11364a();
        if (strArrM11365a != null && str.equals(strArrM11365a[this.f9069d]) && (iArrM11364a == null || iArrM11364a[this.f9069d] == i11)) {
            int i12 = this.f9069d + 1;
            this.f9069d = i12;
            if (i12 >= strArrM11365a.length) {
                this.f9069d = 0;
            }
            if (this.f9069d == this.f9068c) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.sdk.android.httpdns.p094c.C4314b
    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), this.f9066a, Integer.valueOf(this.f9064a), Integer.valueOf(this.f9067b), Integer.valueOf(this.f9068c), Integer.valueOf(this.f9069d), Long.valueOf(this.f9065a)});
    }

    /* renamed from: a */
    public synchronized void m11373a(String[] strArr, int[] iArr) {
        String[] strArrM11367b = m11367b();
        int[] iArrM11366b = m11366b();
        String strM11359a = m11359a();
        if (strArrM11367b.length != strArr.length) {
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("abort rank server ip count changed, current ips: " + Arrays.toString(strArrM11367b) + ", sorted ips: " + Arrays.toString(strArr));
            }
            return;
        }
        for (int i11 = 0; i11 != strArr.length; i11++) {
            if (!m11368a(strArrM11367b, iArrM11366b, strArr[i11], iArr == null ? -1 : iArr[i11])) {
                if (HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11663a("abort rank server ip as changed, current ips: " + Arrays.toString(strArrM11367b) + ", ports: " + Arrays.toString(iArrM11366b) + ", sorted ips: " + Arrays.toString(strArr) + ", ports: " + Arrays.toString(iArr));
                }
                return;
            }
        }
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("update ranked server ips: " + Arrays.toString(strArr) + ", ports: " + Arrays.toString(iArr));
        }
        if (m11361a(strM11359a, strArr, iArr)) {
            this.f9064a = 0;
            this.f9067b = 0;
        }
    }

    /* renamed from: b */
    public boolean m11379b(String str, int i11) {
        String[] strArrM11365a = m11365a();
        int[] iArrM11364a = m11364a();
        if (strArrM11365a == null || !strArrM11365a[this.f9069d].equals(str) || (iArrM11364a != null && iArrM11364a[this.f9069d] != i11)) {
            return false;
        }
        int i12 = this.f9068c;
        int i13 = this.f9069d;
        if (i12 == i13) {
            return true;
        }
        this.f9068c = i13;
        this.f9066a.m11420a();
        return true;
    }

    /* renamed from: a */
    public boolean m11374a() {
        return System.currentTimeMillis() - this.f9065a >= 86400000;
    }

    /* renamed from: b */
    public synchronized boolean m11380b(String str, String[] strArr, int[] iArr, String[] strArr2, int[] iArr2) {
        boolean zM11361a;
        boolean zM11363a;
        try {
            String strFixRegion = CommonUtil.fixRegion(str);
            if (strArr == null || strArr.length == 0) {
                strArr = this.f9066a.m11430b().m11367b();
                iArr = this.f9066a.m11430b().m11366b();
            }
            if (strArr2 == null || strArr2.length == 0) {
                strArr2 = this.f9066a.m11430b().m11365a();
                iArr2 = this.f9066a.m11430b().m11364a();
            }
            zM11361a = m11361a(strFixRegion, strArr, iArr);
            zM11363a = m11363a(strArr2, iArr2);
            if (zM11361a) {
                this.f9064a = 0;
                this.f9067b = 0;
            }
            if (zM11363a) {
                this.f9068c = 0;
                this.f9069d = 0;
            }
            if (!CommonUtil.isSameServer(strArr, iArr, this.f9066a.m11430b().m11367b(), this.f9066a.m11430b().m11366b()) || !CommonUtil.isSameServer(strArr2, iArr2, this.f9066a.m11430b().m11365a(), this.f9066a.m11430b().m11364a())) {
                this.f9065a = System.currentTimeMillis();
                this.f9066a.m11420a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return zM11361a || zM11363a;
    }

    /* renamed from: a */
    public boolean m11375a(String str, int i11) {
        String[] strArrM11367b = m11367b();
        int[] iArrM11366b = m11366b();
        if (strArrM11367b == null || !strArrM11367b[this.f9067b].equals(str) || (iArrM11366b != null && iArrM11366b[this.f9067b] != i11)) {
            return false;
        }
        int i12 = this.f9064a;
        int i13 = this.f9067b;
        if (i12 == i13) {
            return true;
        }
        this.f9064a = i13;
        this.f9066a.m11420a();
        return true;
    }

    /* renamed from: a */
    private boolean m11368a(String[] strArr, int[] iArr, String str, int i11) {
        if (strArr != null && strArr.length != 0) {
            for (int i12 = 0; i12 != strArr.length; i12++) {
                if (TextUtils.equals(strArr[i12], str)) {
                    if (iArr == null) {
                        return i11 <= 0;
                    }
                    if (i12 < iArr.length) {
                        if (iArr[i12] == i11) {
                            return true;
                        }
                    } else if (i11 <= 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
