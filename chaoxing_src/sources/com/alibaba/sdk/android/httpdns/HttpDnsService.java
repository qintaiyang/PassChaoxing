package com.alibaba.sdk.android.httpdns;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface HttpDnsService {
    void cleanHostCache(ArrayList<String> arrayList);

    @Deprecated
    HTTPDNSResult getAllByHostAsync(String str);

    @Deprecated
    HTTPDNSResult getHttpDnsResultForHostAsync(String str);

    @Deprecated
    HTTPDNSResult getHttpDnsResultForHostAsync(String str, RequestIpType requestIpType);

    @Deprecated
    HTTPDNSResult getHttpDnsResultForHostAsync(String str, RequestIpType requestIpType, Map<String, String> map, String str2);

    @Deprecated
    HTTPDNSResult getHttpDnsResultForHostAsync(String str, Map<String, String> map, String str2);

    void getHttpDnsResultForHostAsync(String str, RequestIpType requestIpType, HttpDnsCallback httpDnsCallback);

    void getHttpDnsResultForHostAsync(String str, RequestIpType requestIpType, Map<String, String> map, String str2, HttpDnsCallback httpDnsCallback);

    HTTPDNSResult getHttpDnsResultForHostSync(String str, RequestIpType requestIpType);

    HTTPDNSResult getHttpDnsResultForHostSync(String str, RequestIpType requestIpType, Map<String, String> map, String str2);

    HTTPDNSResult getHttpDnsResultForHostSyncNonBlocking(String str, RequestIpType requestIpType);

    HTTPDNSResult getHttpDnsResultForHostSyncNonBlocking(String str, RequestIpType requestIpType, Map<String, String> map, String str2);

    @Deprecated
    String getIPv4ForHostAsync(String str);

    @Deprecated
    String[] getIPv4ListForHostAsync(String str);

    @Deprecated
    String getIPv6ByHostAsync(String str);

    @Deprecated
    String getIPv6ForHostAsync(String str);

    @Deprecated
    String[] getIPv6ListForHostASync(String str);

    @Deprecated
    String[] getIPv6sByHostAsync(String str);

    @Deprecated
    String getIpByHostAsync(String str);

    @Deprecated
    HTTPDNSResult getIpsByHostAsync(String str, RequestIpType requestIpType);

    @Deprecated
    HTTPDNSResult getIpsByHostAsync(String str, RequestIpType requestIpType, Map<String, String> map, String str2);

    @Deprecated
    HTTPDNSResult getIpsByHostAsync(String str, Map<String, String> map, String str2);

    @Deprecated
    String[] getIpsByHostAsync(String str);

    String getSessionId();

    void setAuthCurrentTime(long j11);

    void setPreResolveHosts(List<String> list);

    void setPreResolveHosts(List<String> list, RequestIpType requestIpType);

    void setRegion(Region region);

    @Deprecated
    void setRegion(String str);
}
