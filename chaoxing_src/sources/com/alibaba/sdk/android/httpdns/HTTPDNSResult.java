package com.alibaba.sdk.android.httpdns;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.p093b.C4311a;
import com.alibaba.sdk.android.httpdns.p107p.C4396a;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HTTPDNSResult {
    String extra;
    boolean fromDB;
    boolean fromLocalDns;
    String host;
    String[] ips;
    String[] ipv6s;
    long queryTime;
    int ttl;

    public HTTPDNSResult(String str) {
        this.host = str;
        String[] strArr = C4396a.f9422a;
        this.ips = strArr;
        this.ipv6s = strArr;
        this.extra = "";
        this.queryTime = 0L;
        this.ttl = 0;
        this.fromDB = false;
        this.fromLocalDns = false;
    }

    public void update(C4311a c4311a) {
        if (c4311a.m11346c().equals(this.host)) {
            if (c4311a.m11339b() == RequestIpType.v4.ordinal()) {
                this.ips = c4311a.m11338a();
            } else if (c4311a.m11339b() == RequestIpType.v6.ordinal()) {
                this.ipv6s = c4311a.m11338a();
            }
            this.extra = TextUtils.isEmpty(c4311a.m11341b()) ? "" : c4311a.m11341b();
            this.queryTime = c4311a.m11340b();
            this.ttl = c4311a.m11329a();
            this.fromDB = c4311a.m11345b();
        }
    }

    public HTTPDNSResult(String str, String[] strArr, String[] strArr2, String str2, boolean z11, boolean z12) {
        this.host = str;
        this.ips = strArr;
        this.ipv6s = strArr2;
        this.extra = str2;
        this.queryTime = System.currentTimeMillis();
        this.ttl = 60;
        this.fromDB = z12;
        this.fromLocalDns = false;
    }

    public static HTTPDNSResult empty(String str) {
        return new HTTPDNSResult(str, new String[0], new String[0], "", false, false);
    }

    public String getExtras() {
        return this.extra;
    }

    public String getHost() {
        return this.host;
    }

    public String[] getIps() {
        return this.ips;
    }

    public String[] getIpv6s() {
        return this.ipv6s;
    }

    public int getTtl() {
        return this.ttl;
    }

    public boolean isExpired() {
        return !this.fromLocalDns && Math.abs(System.currentTimeMillis() - this.queryTime) > ((long) this.ttl) * 1000;
    }

    public boolean isFromDB() {
        return this.fromDB;
    }

    public boolean isFromLocalDns() {
        return this.fromLocalDns;
    }

    public String toString() {
        return "host:" + this.host + ", ips:" + Arrays.toString(this.ips) + ", ipv6s:" + Arrays.toString(this.ipv6s) + ", extras:" + this.extra + ", expired:" + isExpired() + ", fromDB:" + this.fromDB + ", from Local Dns:" + this.fromLocalDns;
    }

    public void update(List<C4311a> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM11341b = null;
        int iM11329a = Integer.MAX_VALUE;
        boolean zM11345b = false;
        for (C4311a c4311a : list) {
            if (c4311a.m11346c().equals(this.host)) {
                if (c4311a.m11339b() == RequestIpType.v4.ordinal()) {
                    this.ips = c4311a.m11338a();
                } else if (c4311a.m11339b() == RequestIpType.v6.ordinal()) {
                    this.ipv6s = c4311a.m11338a();
                }
                if (c4311a.m11341b() != null && !c4311a.m11341b().isEmpty()) {
                    strM11341b = c4311a.m11341b();
                }
                if (jCurrentTimeMillis > c4311a.m11340b()) {
                    jCurrentTimeMillis = c4311a.m11340b();
                }
                if (iM11329a > c4311a.m11329a()) {
                    iM11329a = c4311a.m11329a();
                }
                zM11345b |= c4311a.m11345b();
            }
        }
        if (TextUtils.isEmpty(strM11341b)) {
            strM11341b = "";
        }
        this.extra = strM11341b;
        this.queryTime = jCurrentTimeMillis;
        this.ttl = iM11329a;
        this.fromDB = zM11345b;
    }

    public HTTPDNSResult(String str, String[] strArr, String[] strArr2, String str2, boolean z11, boolean z12, boolean z13) {
        this(str, strArr, strArr2, str2, z11, z12);
        this.fromLocalDns = z13;
    }
}
