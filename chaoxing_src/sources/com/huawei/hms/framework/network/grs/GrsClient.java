package com.huawei.hms.framework.network.grs;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class GrsClient {
    private static final String EMPTY_STRING = "";
    private final C27367c grsClientGlobal;
    private int queryTimeout;

    public void ayncGetGrsUrl(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack) {
        C27367c c27367c = this.grsClientGlobal;
        if (c27367c == null) {
            iQueryUrlCallBack.onCallBackFail(-8);
        } else {
            c27367c.m109930a(str, str2, iQueryUrlCallBack, this.queryTimeout);
        }
    }

    public void ayncGetGrsUrls(String str, IQueryUrlsCallBack iQueryUrlsCallBack) {
        C27367c c27367c = this.grsClientGlobal;
        if (c27367c == null) {
            iQueryUrlsCallBack.onCallBackFail(-8);
        } else {
            c27367c.m109929a(str, iQueryUrlsCallBack, this.queryTimeout);
        }
    }

    public void clearSp() {
        C27367c c27367c = this.grsClientGlobal;
        if (c27367c == null) {
            return;
        }
        c27367c.m109928a();
    }

    public boolean forceExpire() {
        C27367c c27367c = this.grsClientGlobal;
        if (c27367c == null) {
            return false;
        }
        return c27367c.m109932b();
    }

    public String synGetGrsUrl(String str, String str2) {
        C27367c c27367c = this.grsClientGlobal;
        return c27367c == null ? "" : c27367c.m109926a(str, str2, this.queryTimeout);
    }

    public Map<String, String> synGetGrsUrls(String str) {
        C27367c c27367c = this.grsClientGlobal;
        return c27367c == null ? new HashMap() : c27367c.m109927a(str, this.queryTimeout);
    }

    public GrsClient(Context context, GrsBaseInfo grsBaseInfo) {
        if (context != null && grsBaseInfo != null) {
            this.grsClientGlobal = C27368d.m109933a(grsBaseInfo, context);
            this.queryTimeout = grsBaseInfo.getQueryTimeout();
            return;
        }
        throw new NullPointerException("invalid init params for context is null or GrsBaseInfo instance is null Object.");
    }
}
