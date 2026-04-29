package com.hyphenate.push.platform.normal;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.hyphenate.chat.EMChatService;
import com.hyphenate.chat.EMJobService;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.push.EMPushType;
import com.hyphenate.push.PushListener;
import com.hyphenate.push.platform.AbstractC28164a;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.Utils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hyphenate.push.platform.normal.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28170a extends AbstractC28164a {

    /* renamed from: c */
    private static final String f105844c = "EMNormalPush";

    /* renamed from: d */
    private static final int f105845d = 11;

    /* renamed from: e */
    private static final int f105846e = 60000;

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: a */
    public String mo113200a(EMPushConfig eMPushConfig) {
        return null;
    }

    @TargetApi(21)
    /* renamed from: c */
    public static void m113206c(Context context) {
        EMLog.m113211e(f105844c, "cancelJob");
        if (Utils.isSdk21()) {
            String str = Build.MANUFACTURER;
            if ((str.toUpperCase().equals("OPPO") || str.toUpperCase().equals("VIVO")) && Build.VERSION.SDK_INT <= 22) {
                return;
            }
            try {
                ((JobScheduler) context.getSystemService("jobscheduler")).cancel(11);
                context.stopService(new Intent(context, (Class<?>) EMJobService.class));
            } catch (Exception e11) {
                EMLog.m113211e(f105844c, e11.getMessage());
            }
        }
    }

    @TargetApi(21)
    /* renamed from: d */
    public static void m113207d(Context context) {
        EMLog.m113211e(f105844c, "scheduleJob");
        int i11 = Build.VERSION.SDK_INT;
        String str = Build.MANUFACTURER;
        if ((str.toUpperCase().equals("OPPO") || str.toUpperCase().equals("VIVO")) && i11 <= 22) {
            return;
        }
        try {
            context.startService(new Intent(context, (Class<?>) EMJobService.class));
            JobInfo.Builder builder = new JobInfo.Builder(11, new ComponentName(context, (Class<?>) EMJobService.class));
            builder.setPeriodic(60000L);
            builder.setRequiredNetworkType(1);
            builder.setPersisted(true);
            ((JobScheduler) context.getSystemService("jobscheduler")).schedule(builder.build());
        } catch (Exception e11) {
            EMLog.m113211e(f105844c, e11.getMessage());
        }
    }

    /* renamed from: e */
    public static void m113208e(Context context) {
        EMLog.m113211e(f105844c, "startChatService");
        try {
            context.startService(new Intent(context, (Class<?>) EMChatService.class));
        } catch (Exception e11) {
            EMLog.m113211e(f105844c, e11.getMessage());
        }
    }

    /* renamed from: f */
    public static void m113209f(Context context) {
        EMLog.m113211e(f105844c, "stopChatService");
        try {
            context.stopService(new Intent(context, (Class<?>) EMChatService.class));
        } catch (Exception e11) {
            EMLog.m113211e(f105844c, e11.getMessage());
        }
    }

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: a */
    public void mo113202a(Context context, EMPushConfig eMPushConfig, PushListener pushListener) {
        m113208e(context);
        m113207d(context);
    }

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: b */
    public EMPushType mo113203b() {
        return EMPushType.NORMAL;
    }

    @Override // com.hyphenate.push.platform.AbstractC28164a
    /* renamed from: a */
    public void mo113201a(Context context) {
        m113209f(context);
        m113206c(context);
    }
}
