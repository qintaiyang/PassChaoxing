package com.huawei.hms.common.internal;

import android.app.Activity;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.entity.auth.Scope;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ClientSettings {

    /* renamed from: a */
    private String f102814a;

    /* renamed from: b */
    private String f102815b;

    /* renamed from: c */
    private List<Scope> f102816c;

    /* renamed from: d */
    private String f102817d;

    /* renamed from: e */
    private List<String> f102818e;

    /* renamed from: f */
    private String f102819f;

    /* renamed from: g */
    private SubAppInfo f102820g;

    /* renamed from: h */
    private WeakReference<Activity> f102821h;

    /* renamed from: i */
    private boolean f102822i;

    /* renamed from: j */
    private String f102823j;

    /* renamed from: k */
    private boolean f102824k;

    public ClientSettings(String str, String str2, List<Scope> list, String str3, List<String> list2) {
        this.f102814a = str;
        this.f102815b = str2;
        this.f102816c = list;
        this.f102817d = str3;
        this.f102818e = list2;
    }

    public List<String> getApiName() {
        return this.f102818e;
    }

    public String getAppID() {
        return this.f102817d;
    }

    public String getClientClassName() {
        return this.f102815b;
    }

    public String getClientPackageName() {
        return this.f102814a;
    }

    public Activity getCpActivity() {
        WeakReference<Activity> weakReference = this.f102821h;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public String getCpID() {
        return this.f102819f;
    }

    public String getInnerHmsPkg() {
        return this.f102823j;
    }

    public List<Scope> getScopes() {
        return this.f102816c;
    }

    public SubAppInfo getSubAppID() {
        return this.f102820g;
    }

    public boolean isHasActivity() {
        return this.f102822i;
    }

    public boolean isUseInnerHms() {
        return this.f102824k;
    }

    public void setApiName(List<String> list) {
        this.f102818e = list;
    }

    public void setAppID(String str) {
        this.f102817d = str;
    }

    public void setClientClassName(String str) {
        this.f102815b = str;
    }

    public void setClientPackageName(String str) {
        this.f102814a = str;
    }

    public void setCpActivity(Activity activity) {
        this.f102821h = new WeakReference<>(activity);
        this.f102822i = true;
    }

    public void setCpID(String str) {
        this.f102819f = str;
    }

    public void setInnerHmsPkg(String str) {
        this.f102823j = str;
    }

    public void setScopes(List<Scope> list) {
        this.f102816c = list;
    }

    public void setSubAppId(SubAppInfo subAppInfo) {
        this.f102820g = subAppInfo;
    }

    public void setUseInnerHms(boolean z11) {
        this.f102824k = z11;
    }

    public ClientSettings(String str, String str2, List<Scope> list, String str3, List<String> list2, SubAppInfo subAppInfo) {
        this(str, str2, list, str3, list2);
        this.f102820g = subAppInfo;
    }
}
