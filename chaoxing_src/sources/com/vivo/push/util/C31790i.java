package com.vivo.push.util;

import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.NotifyArriveCallbackByUser;
import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31790i extends AbstractC31783b {

    /* renamed from: e */
    private int f121661e = 0;

    /* renamed from: b */
    private Intent m128099b(Context context, InsideNotificationItem insideNotificationItem, NotifyArriveCallbackByUser notifyArriveCallbackByUser) {
        String packageName;
        Intent intentM128097a;
        int iM128094a;
        try {
            packageName = context.getPackageName();
        } catch (Exception e11) {
            C31802u.m128134a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient parsing error : " + e11.getMessage());
            this.f121661e = 2159;
        }
        if (insideNotificationItem != null && !TextUtils.isEmpty(packageName)) {
            C31802u.m128151d("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient getSkipType ：：" + insideNotificationItem.getSkipType());
            int skipType = insideNotificationItem.getSkipType();
            if (skipType != 1) {
                if (skipType == 2) {
                    String skipContent = insideNotificationItem.getSkipContent();
                    if (!TextUtils.isEmpty(skipContent)) {
                        String lowerCase = skipContent.toLowerCase();
                        if (lowerCase.startsWith("http://") || lowerCase.startsWith("https://")) {
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(skipContent));
                            intent.setFlags(268435456);
                            m128095a(intent, insideNotificationItem.getParams());
                            C31802u.m128151d("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient url urlAddr ::".concat(String.valueOf(skipContent)));
                            intentM128097a = intent;
                        }
                    }
                    C31802u.m128150c(context, " 跳转参数不合法，打开网页地址不符合要求 通知未展示 2157");
                    C31802u.m128134a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient url not legal");
                    this.f121661e = 2157;
                    intentM128097a = null;
                } else if (skipType == 3) {
                    String skipContent2 = insideNotificationItem.getSkipContent();
                    C31802u.m128151d("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient ：：" + insideNotificationItem.getSkipContent());
                    if (notifyArriveCallbackByUser.getIntent() != null) {
                        C31802u.m128151d("AndroidTwelveNotifyClickIntentParam", "notifyArriveCallbackByUser.getIntent()   not null  ");
                        try {
                            intentM128097a = notifyArriveCallbackByUser.getIntent();
                            intentM128097a.setSelector(null);
                            intentM128097a.setFlags(335544320);
                            m128100b(intentM128097a, insideNotificationItem.getParams());
                            iM128094a = m128094a(intentM128097a, packageName);
                        } catch (Exception e12) {
                            C31802u.m128135a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient open activity error : ".concat(String.valueOf(skipContent2)), e12);
                            this.f121661e = IjkMediaMeta.FF_PROFILE_H264_HIGH_10_INTRA;
                        }
                        if (iM128094a > 0) {
                            this.f121661e = iM128094a;
                            intentM128097a = null;
                        }
                    } else {
                        C31802u.m128151d("AndroidTwelveNotifyClickIntentParam", "notifyArriveCallbackByUser.getIntent()   is null 根据skipcontent生成跳转参数 ");
                        intentM128097a = m128096a(skipContent2, packageName, insideNotificationItem, context);
                    }
                } else if (skipType != 4) {
                    C31802u.m128134a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient skip type error : intent null");
                    this.f121661e = 2159;
                    intentM128097a = null;
                } else {
                    String skipContent3 = insideNotificationItem.getSkipContent();
                    C31802u.m128151d("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient ：：" + insideNotificationItem.getSkipContent());
                    intentM128097a = m128096a(skipContent3, packageName, insideNotificationItem, context);
                }
                return null;
            }
            intentM128097a = m128097a(insideNotificationItem.getParams(), packageName, context);
            if (intentM128097a == null) {
                C31802u.m128134a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient skip type error : " + insideNotificationItem.getSkipType());
                return null;
            }
            intentM128097a.putExtra("vivo_push_messageId", m128075b());
            intentM128097a.putExtra("command_type", "reflect_receiver");
            AbstractC31783b.m128070a(intentM128097a, context);
            this.f121661e = 0;
            return intentM128097a;
        }
        C31802u.m128134a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient notify == null");
        this.f121661e = 2159;
        return null;
    }

    @Override // com.vivo.push.util.AbstractC31783b
    /* renamed from: a */
    public final int mo128071a() {
        return this.f121661e;
    }

    @Override // com.vivo.push.util.AbstractC31783b
    /* renamed from: a */
    public final Intent mo128073a(Context context, InsideNotificationItem insideNotificationItem, NotifyArriveCallbackByUser notifyArriveCallbackByUser) {
        return m128099b(context, insideNotificationItem, notifyArriveCallbackByUser);
    }

    @Override // com.vivo.push.util.AbstractC31783b
    /* renamed from: a */
    public final PendingIntent mo128072a(Context context, Intent intent) {
        return PendingIntent.getActivity(context, (int) SystemClock.uptimeMillis(), intent, 201326592);
    }

    /* renamed from: a */
    private Intent m128096a(String str, String str2, InsideNotificationItem insideNotificationItem, Context context) throws URISyntaxException {
        try {
            Intent uri = Intent.parseUri(str, 1);
            uri.setSelector(null);
            uri.setPackage(str2);
            uri.setFlags(335544320);
            m128095a(uri, insideNotificationItem.getParams());
            int iM128094a = m128094a(uri, str2);
            if (iM128094a <= 0) {
                return uri;
            }
            this.f121661e = iM128094a;
            C31802u.m128150c(context, " 落地页未找到，通知不展示：  " + this.f121661e);
            return null;
        } catch (Exception e11) {
            C31802u.m128135a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient open activity error : ".concat(String.valueOf(str)), e11);
            this.f121661e = IjkMediaMeta.FF_PROFILE_H264_HIGH_10_INTRA;
            return null;
        }
    }

    /* renamed from: a */
    private static Intent m128097a(Map<String, String> map, String str, Context context) throws SecurityException {
        Intent intent = new Intent();
        intent.setPackage(str);
        try {
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(50);
            if (runningTasks != null) {
                Iterator<ActivityManager.RunningTaskInfo> it = runningTasks.iterator();
                while (it.hasNext()) {
                    ComponentName componentName = it.next().topActivity;
                    if (componentName.getPackageName().equals(str)) {
                        C31802u.m128151d("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient topClassName=" + componentName.getClassName());
                        intent.setComponent(componentName);
                        intent.setFlags(335544320);
                        m128095a(intent, map);
                        return intent;
                    }
                }
            }
        } catch (Exception e11) {
            C31802u.m128135a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient ActivityManager", e11);
        }
        try {
            intent = context.getPackageManager().getLaunchIntentForPackage(str);
            if (intent == null) {
                C31802u.m128134a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient LaunchIntent is null");
            } else {
                intent.setFlags(335544320);
                m128095a(intent, map);
            }
        } catch (Exception e12) {
            C31802u.m128134a("AndroidTwelveNotifyClickIntentParam", "sendFakeNoticeToClient LaunchIntent Exception" + e12.getMessage());
        }
        return intent;
    }

    /* renamed from: a */
    private static Intent m128095a(Intent intent, Map<String, String> map) {
        if (map != null && map.entrySet() != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && entry.getKey() != null) {
                    intent.putExtra(entry.getKey(), entry.getValue());
                }
            }
        }
        return intent;
    }

    /* renamed from: a */
    private int m128094a(Intent intent, String str) {
        int iM128093a = m128093a(intent);
        C31802u.m128151d("AndroidTwelveNotifyClickIntentParam", "checkSkipContentParameterLegal canfindactivity code : ".concat(String.valueOf(iM128093a)));
        if (iM128093a != 0) {
            return iM128093a;
        }
        int iM128098b = m128098b(intent, str);
        C31802u.m128151d("AndroidTwelveNotifyClickIntentParam", "checkSkipContentParameterLegal packagefit code : ".concat(String.valueOf(iM128098b)));
        if (iM128098b != 0) {
            return iM128098b;
        }
        return 0;
    }

    /* renamed from: a */
    private int m128093a(Intent intent) {
        if (intent.resolveActivityInfo(this.f121647c.getPackageManager(), 65536) != null) {
            return 0;
        }
        C31802u.m128134a("AndroidTwelveNotifyClickIntentParam", "activity is null  ");
        C31802u.m128150c(this.f121647c, " 跳转参数对应的Activity找不到 通知不展示   2162");
        return 2162;
    }

    /* renamed from: b */
    private static Intent m128100b(Intent intent, Map<String, String> map) {
        if (map != null && map.entrySet() != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && entry.getKey() != null && !intent.hasExtra(entry.getKey())) {
                    intent.putExtra(entry.getKey(), entry.getValue());
                }
            }
        }
        return intent;
    }

    /* renamed from: b */
    private int m128098b(Intent intent, String str) {
        if (intent != null && !TextUtils.isEmpty(str)) {
            try {
                String packageName = intent.getComponent() != null ? intent.getComponent().getPackageName() : intent.getPackage();
                if (TextUtils.isEmpty(packageName) || TextUtils.equals(str, packageName)) {
                    return 0;
                }
                C31802u.m128151d("AndroidTwelveNotifyClickIntentParam", "activity component error : local pkgName is " + str + "; but remote pkgName is " + packageName);
                C31802u.m128139a(this.f121647c, " 跳转参数对应的包名不是当前应用包名    local pkgName is " + str + "; but remote pkgName is " + packageName + " code =2813");
                return 2813;
            } catch (Exception e11) {
                C31802u.m128134a("AndroidTwelveNotifyClickIntentParam", "checkSkipContentPackage open activity error :  error " + e11.getMessage());
                return IjkMediaMeta.FF_PROFILE_H264_HIGH_10_INTRA;
            }
        }
        StringBuilder sb2 = new StringBuilder("checkSkipContentPackageFit intent = : ");
        Object obj = intent;
        if (intent == null) {
            obj = "";
        }
        sb2.append(obj);
        sb2.append(" mPkgName = ");
        sb2.append(str);
        C31802u.m128134a("AndroidTwelveNotifyClickIntentParam", sb2.toString());
        return IjkMediaMeta.FF_PROFILE_H264_HIGH_10_INTRA;
    }
}
