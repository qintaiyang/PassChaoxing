package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.utils.C30965d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.statistics.idtracking.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30942i extends AbstractC30934a {

    /* renamed from: a */
    public static final String f119248a = C30761bd.m125244b().m125247b(C30761bd.f117873l);

    /* renamed from: b */
    public static final String f119249b = "key_umeng_sp_oaid";

    /* renamed from: c */
    public static final String f119250c = "key_umeng_sp_oaid_required_time";

    /* renamed from: d */
    private static final String f119251d = "oaid";

    /* renamed from: e */
    private Context f119252e;

    public C30942i(Context context) {
        super("oaid");
        this.f119252e = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC30934a
    /* renamed from: f */
    public String mo126253f() {
        if (!UMConfigure.shouldCollectOaid()) {
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>>*** OaidTracking.getId(): oaid开关已关闭。");
            return null;
        }
        if (FieldManager.allow(C30965d.f119407G)) {
            try {
                SharedPreferences sharedPreferences = this.f119252e.getSharedPreferences(f119248a, 0);
                if (sharedPreferences != null) {
                    return sharedPreferences.getString(f119249b, "");
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
