package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.utils.C30965d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.statistics.idtracking.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30936c extends AbstractC30934a {

    /* renamed from: a */
    public static final String f119224a = C30761bd.m125244b().m125247b(C30761bd.f117873l);

    /* renamed from: b */
    public static final String f119225b = "key_umeng_sp_honor_oaid";

    /* renamed from: c */
    private static final String f119226c = "honor_oaid";

    /* renamed from: d */
    private Context f119227d;

    public C30936c(Context context) {
        super(f119226c);
        this.f119227d = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC30934a
    /* renamed from: f */
    public String mo126253f() {
        if (!UMConfigure.shouldCollectOaid()) {
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>>*** HonorOaidTracker.getId(): oaid开关已关闭。");
            return null;
        }
        if (FieldManager.allow(C30965d.f119407G)) {
            try {
                SharedPreferences sharedPreferences = this.f119227d.getSharedPreferences(f119224a, 0);
                if (sharedPreferences != null) {
                    return sharedPreferences.getString(f119225b, "");
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
