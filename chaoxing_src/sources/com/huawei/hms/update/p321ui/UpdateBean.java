package com.huawei.hms.update.p321ui;

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class UpdateBean implements Serializable {

    /* renamed from: a */
    private boolean f105087a;

    /* renamed from: b */
    private boolean f105088b;

    /* renamed from: c */
    private String f105089c;

    /* renamed from: d */
    private int f105090d;

    /* renamed from: e */
    private String f105091e;

    /* renamed from: f */
    private String f105092f;

    /* renamed from: g */
    private ArrayList f105093g;

    /* renamed from: h */
    private boolean f105094h = true;

    public String getClientAppId() {
        return (String) m112547a(this.f105091e);
    }

    public String getClientAppName() {
        return (String) m112547a(this.f105092f);
    }

    public String getClientPackageName() {
        return (String) m112547a(this.f105089c);
    }

    public int getClientVersionCode() {
        return ((Integer) m112547a(Integer.valueOf(this.f105090d))).intValue();
    }

    public boolean getResolutionInstallHMS() {
        return this.f105088b;
    }

    public ArrayList getTypeList() {
        return (ArrayList) m112547a(this.f105093g);
    }

    public boolean isHmsOrApkUpgrade() {
        return ((Boolean) m112547a(Boolean.valueOf(this.f105087a))).booleanValue();
    }

    public boolean isNeedConfirm() {
        return ((Boolean) m112547a(Boolean.valueOf(this.f105094h))).booleanValue();
    }

    public void setClientAppId(String str) {
        this.f105091e = str;
    }

    public void setClientAppName(String str) {
        this.f105092f = str;
    }

    public void setClientPackageName(String str) {
        this.f105089c = str;
    }

    public void setClientVersionCode(int i11) {
        this.f105090d = i11;
    }

    public void setHmsOrApkUpgrade(boolean z11) {
        this.f105087a = z11;
    }

    public void setNeedConfirm(boolean z11) {
        this.f105094h = z11;
    }

    public void setResolutionInstallHMS(boolean z11) {
        this.f105088b = z11;
    }

    public void setTypeList(ArrayList arrayList) {
        this.f105093g = arrayList;
    }

    /* renamed from: a */
    private static <T> T m112547a(T t11) {
        return t11;
    }
}
