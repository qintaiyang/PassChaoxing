package com.alibaba.sdk.android.httpdns.impl;

import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.HttpDnsCallback;
import com.alibaba.sdk.android.httpdns.HttpDnsService;
import com.alibaba.sdk.android.httpdns.Region;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.SyncService;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p107p.C4396a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ErrorImpl implements HttpDnsService, SyncService {
    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostAsync(String str) {
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostSync(String str, RequestIpType requestIpType) {
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostSyncNonBlocking(String str, RequestIpType requestIpType) {
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String getIPv4ForHostAsync(String str) {
        return null;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String[] getIPv4ListForHostAsync(String str) {
        return new String[0];
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String getIPv6ForHostAsync(String str) {
        return null;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String[] getIPv6ListForHostASync(String str) {
        return new String[0];
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getIpsByHostAsync(String str, RequestIpType requestIpType) {
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String getSessionId() {
        return null;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setPreResolveHosts(List<String> list) {
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setRegion(Region region) {
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getAllByHostAsync(String str) {
        HttpDnsLog.m11670d("init error");
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.SyncService
    public HTTPDNSResult getByHost(String str, RequestIpType requestIpType) {
        HttpDnsLog.m11670d("init error");
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostAsync(String str, RequestIpType requestIpType) {
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostSync(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostSyncNonBlocking(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String getIPv6ByHostAsync(String str) {
        HttpDnsLog.m11670d("init error");
        return null;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String[] getIPv6sByHostAsync(String str) {
        HttpDnsLog.m11670d("init error");
        return new String[0];
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String getIpByHostAsync(String str) {
        HttpDnsLog.m11670d("init error");
        return null;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getIpsByHostAsync(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        HttpDnsLog.m11670d("init error");
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setPreResolveHosts(List<String> list, RequestIpType requestIpType) {
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setRegion(String str) {
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostAsync(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getIpsByHostAsync(String str, Map<String, String> map, String str2) {
        HttpDnsLog.m11670d("init error");
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostAsync(String str, Map<String, String> map, String str2) {
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String[] getIpsByHostAsync(String str) {
        HttpDnsLog.m11670d("init error");
        return new String[0];
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void getHttpDnsResultForHostAsync(String str, RequestIpType requestIpType, HttpDnsCallback httpDnsCallback) {
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void getHttpDnsResultForHostAsync(String str, RequestIpType requestIpType, Map<String, String> map, String str2, HttpDnsCallback httpDnsCallback) {
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void cleanHostCache(ArrayList<String> arrayList) {
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setAuthCurrentTime(long j11) {
    }
}
