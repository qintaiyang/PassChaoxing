package com.networkbench.agent.impl.util;

import android.content.Context;
import android.content.pm.PackageInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29692c {

    /* renamed from: a */
    private static final String f112188a = "NBSAgent.ContextProxy";

    /* renamed from: b */
    private Context f112189b;

    /* renamed from: c */
    private int f112190c = 0;

    /* renamed from: d */
    private String f112191d;

    /* renamed from: a */
    public String m119744a() {
        return this.f112191d;
    }

    /* renamed from: b */
    public int m119745b() {
        int i11 = this.f112190c;
        if (i11 == 0) {
            i11 = 0;
            try {
                PackageInfo packageInfo = this.f112189b.getPackageManager().getPackageInfo(this.f112189b.getPackageName(), 0);
                int i12 = packageInfo.versionCode;
                this.f112190c = i12;
                this.f112191d = packageInfo.versionName;
                return i12;
            } catch (Throwable th2) {
                Logger.error(f112188a, "error get version code", th2);
            }
        }
        return i11;
    }

    /* renamed from: c */
    public boolean m119746c() {
        return C29682ag.m119634c(this.f112189b);
    }

    /* renamed from: d */
    public boolean m119747d() {
        return C29682ag.m119624b(this.f112189b);
    }

    /* renamed from: e */
    public String m119748e() {
        String absolutePath = this.f112189b.getFilesDir().getAbsolutePath();
        Logger.debug(f112188a, "getFilesDirPath path:" + absolutePath);
        return absolutePath;
    }

    /* renamed from: f */
    public String m119749f() {
        String absolutePath = this.f112189b.getExternalFilesDir(null).getAbsolutePath();
        Logger.debug(f112188a, "getExternalFilesDirPath path:" + absolutePath);
        return absolutePath;
    }

    public C29692c(Context context) {
        this.f112189b = context;
    }
}
