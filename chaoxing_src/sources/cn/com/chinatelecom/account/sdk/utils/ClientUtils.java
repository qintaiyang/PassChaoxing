package cn.com.chinatelecom.account.sdk.utils;

import android.app.ActivityManager;
import android.content.Context;
import cn.com.chinatelecom.account.api.p068a.C3229d;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ClientUtils {
    public static boolean isAT(Context context, String str) {
        byte[] bArr = {InterfaceC3877j.a.f7856s0, 100, ISO7816.INS_CHANGE_REF_DATA, InterfaceC3877j.a.f7856s0, 101, 103, ISO7816.INS_CHANGE_REF_DATA, InterfaceC3877j.a.f7856s0, 98, ISO7816.SW1_63, 100, 107, InterfaceC3877j.a.f7794C0, 111, 102, 111, InterfaceC3877j.a.f7856s0, 101, 103, ISO7816.INS_CHANGE_REF_DATA, 107, InterfaceC3877j.a.f7856s0, InterfaceC3877j.a.f7856s0, 101, Byte.MAX_VALUE, 100, InterfaceC3877j.a.f7794C0, ISO7816.INS_CHANGE_REF_DATA, InterfaceC3877j.a.f7866x0, 110, ASN1.TAG_ApplTemplate, ISO7816.INS_CHANGE_REF_DATA, Byte.MAX_VALUE, ISO7816.SW1_63, ISO7816.INS_CHANGE_REF_DATA, InterfaceC3877j.a.f7836i0, ISO7816.SW1_63, 100, ISO7816.SW1_63, 75, Byte.MAX_VALUE, InterfaceC3877j.a.f7794C0, 98, 75, InterfaceC3877j.a.f7856s0, InterfaceC3877j.a.f7794C0, ISO7816.SW1_63, InterfaceC3877j.a.f7790A0, ISO7816.SW1_63, InterfaceC3877j.a.f7794C0, 115};
        byte[] bArr2 = {InterfaceC3877j.a.f7856s0, 100, ISO7816.INS_CHANGE_REF_DATA, InterfaceC3877j.a.f7856s0, 101, 103, ISO7816.INS_CHANGE_REF_DATA, InterfaceC3877j.a.f7856s0, 98, ISO7816.SW1_63, 100, 107, InterfaceC3877j.a.f7794C0, 111, 102, 111, InterfaceC3877j.a.f7856s0, 101, 103, ISO7816.INS_CHANGE_REF_DATA, 107, InterfaceC3877j.a.f7856s0, InterfaceC3877j.a.f7856s0, 101, Byte.MAX_VALUE, 100, InterfaceC3877j.a.f7794C0, ISO7816.INS_CHANGE_REF_DATA, 104, ISO7816.SW1_63, 101, 103, 111, InterfaceC3877j.a.f7794C0, InterfaceC3877j.a.f7864w0, ISO7816.SW1_63, InterfaceC3877j.a.f7856s0, InterfaceC3877j.a.f7866x0, ISO7816.INS_CHANGE_REF_DATA, Byte.MAX_VALUE, ISO7816.SW1_63, ISO7816.INS_CHANGE_REF_DATA, InterfaceC3877j.a.f7838j0, ISO7816.SW1_63, 101, 103, 75, Byte.MAX_VALUE, InterfaceC3877j.a.f7794C0, 98, 75, InterfaceC3877j.a.f7856s0, InterfaceC3877j.a.f7794C0, ISO7816.SW1_63, InterfaceC3877j.a.f7790A0, ISO7816.SW1_63, InterfaceC3877j.a.f7794C0, 115};
        try {
            String className = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1).get(0).topActivity.getClassName();
            if (!className.equals(str) && !className.equals(C3229d.m5688a(bArr))) {
                if (!className.equals(C3229d.m5688a(bArr2))) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }
}
