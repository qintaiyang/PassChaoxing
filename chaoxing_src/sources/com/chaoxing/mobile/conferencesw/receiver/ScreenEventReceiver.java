package com.chaoxing.mobile.conferencesw.receiver;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.bean.MeetingBean;
import com.heytap.mcssdk.constant.C27107a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ScreenEventReceiver extends BroadcastReceiver {

    /* renamed from: b */
    public static final int f38490b = 900000;

    /* renamed from: c */
    public static final String f38491c = "screen_pref";

    /* renamed from: d */
    public static final String f38492d = "sleep_time";

    /* renamed from: e */
    public static final String f38493e = "unlocked";

    /* renamed from: a */
    public Handler f38494a = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public final long m43539c(Context context) {
        return context.getSharedPreferences(f38491c, 0).getLong(f38492d, 0L);
    }

    /* renamed from: f */
    public final void m43541f(Context context, long time) {
        context.getSharedPreferences(f38491c, 0).edit().putLong(f38492d, time).apply();
    }

    /* renamed from: g */
    public final void m43542g(Context context, boolean unlocked) {
        context.getSharedPreferences(f38491c, 0).edit().putBoolean(f38493e, unlocked).apply();
    }

    /* renamed from: i */
    public final boolean m43544i(Context context) {
        return context.getSharedPreferences(f38491c, 0).getBoolean(f38493e, true);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            if (!m43544i(context)) {
                C6335d.m22919d().m23008u().mo22905d("ScreenEventReceiver", "忽略息屏事件（未解锁过）");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            m43541f(context, jCurrentTimeMillis);
            m43542g(context, false);
            C6335d.m22919d().m23008u().mo22905d("ScreenEventReceiver", "息屏，记录时间：" + jCurrentTimeMillis);
            return;
        }
        if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - m43539c(context);
            C6335d.m22919d().m23008u().mo22905d("ScreenEventReceiver", "屏幕解锁，距离上次息屏：" + (jCurrentTimeMillis2 / 1000) + " 秒");
            if (jCurrentTimeMillis2 >= C27107a.f102060h) {
                this.f38494a.postDelayed(new Runnable() { // from class: ag.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f443a.m43543h(context);
                    }
                }, 200L);
            }
            m43542g(context, true);
        }
    }

    /* renamed from: d */
    public static boolean m43538d(Context context) {
        return !C8104e.m30969l().m30985s();
    }

    /* renamed from: e */
    public boolean m43540e() {
        MeetingBean meetingBeanM42159o4 = LessonOnlineManager.m41729V3().m42159o4();
        if (meetingBeanM42159o4 == null) {
            return false;
        }
        int i11 = meetingBeanM42159o4.type;
        if (i11 != 5 && i11 != 8) {
            return false;
        }
        return true;
    }

    /* renamed from: h */
    public final void m43543h(Context context) {
        C6335d.m22919d().m23008u().m23008u().mo22905d("ScreenEventReceiver", "提示：你的应用已休眠超过设定时间");
        if (!m43540e()) {
            C6335d.m22919d().m23008u().mo22905d("ScreenEventReceiver", "isScreenSharing false,return");
            return;
        }
        if (context != null && context.getApplicationContext() != null) {
            if (m43538d(context)) {
                Activity activityM30980n = C8104e.m30969l().m30980n();
                if (activityM30980n != null && !activityM30980n.isDestroyed() && !activityM30980n.isFinishing()) {
                    C6335d.m22919d().m23008u().mo22905d("ScreenEventReceiver", "应用在前台，显示对话框");
                    DialogC8106g dialogC8106g = new DialogC8106g(activityM30980n);
                    dialogC8106g.m31040u("提示");
                    dialogC8106g.m31017B("由于设备锁屏导致投屏异常关闭，已退出上次展示");
                    dialogC8106g.setCancelable(false);
                    dialogC8106g.m31028M(C7649b.f24733I, new DialogInterface.OnClickListener() { // from class: ag.b
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i11) {
                            dialogInterface.dismiss();
                        }
                    });
                    dialogC8106g.show();
                } else {
                    C6335d.m22919d().m23008u().mo22905d("ScreenEventReceiver", "应用在前台，没拿到activity,show toast");
                    Toast.makeText(context.getApplicationContext(), "由于设备锁屏导致投屏异常关闭，已退出上次展示", 1).show();
                }
            } else {
                C6335d.m22919d().m23008u().mo22905d("ScreenEventReceiver", "应用在后台，仅提示Toast");
                Toast.makeText(context.getApplicationContext(), "由于设备锁屏导致投屏异常关闭，已退出上次展示", 1).show();
            }
        }
        LessonOnlineManager.m41729V3().m42025Z2();
    }
}
