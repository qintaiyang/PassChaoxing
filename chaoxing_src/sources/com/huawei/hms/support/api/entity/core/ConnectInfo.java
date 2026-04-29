package com.huawei.hms.support.api.entity.core;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;
import com.huawei.hms.support.api.entity.auth.Scope;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ConnectInfo implements IMessageEntity {

    /* renamed from: a */
    @Packed
    private List<String> f105022a;

    /* renamed from: b */
    @Packed
    private List<Scope> f105023b;

    /* renamed from: c */
    @Packed
    private String f105024c;

    /* renamed from: d */
    @Packed
    private String f105025d;

    public ConnectInfo() {
    }

    public ConnectInfo(List<String> list, List<Scope> list2, String str, String str2) {
        this.f105022a = list;
        this.f105023b = list2;
        this.f105024c = str;
        this.f105025d = str2;
    }

    public List<String> getApiNameList() {
        return this.f105022a;
    }

    public String getFingerprint() {
        return this.f105024c;
    }

    public List<Scope> getScopeList() {
        return this.f105023b;
    }

    public String getSubAppID() {
        return this.f105025d;
    }

    public void setApiNameList(List<String> list) {
        this.f105022a = list;
    }

    public void setFingerprint(String str) {
        this.f105024c = str;
    }

    public void setScopeList(List<Scope> list) {
        this.f105023b = list;
    }

    public void setSubAppID(String str) {
        this.f105025d = str;
    }
}
