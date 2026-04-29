package com.taobao.accs.antibrush;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.C30202g;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AntiBrush {
    private static final String ANTI_ATTACK_ACTION = "mtopsdk.mtop.antiattack.checkcode.validate.activity_action";
    private static final String ANTI_ATTACK_RESULT_ACTION = "mtopsdk.extra.antiattack.result.notify.action";
    public static final int STATUS_BRUSH = 419;
    private static final String TAG = "AntiBrush";
    private static String mHost;
    private static volatile boolean mIsInCheckCodeActivity;
    private static ScheduledFuture<?> mTimeoutTask;
    private BroadcastReceiver mAntiAttackReceiver = null;
    private Context mContext;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class AntiReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                try {
                    String stringExtra = intent.getStringExtra("Result");
                    ALog.m122467e(AntiBrush.TAG, "anti onReceive result: " + stringExtra, new Object[0]);
                    AntiBrush.onResult(GlobalClientInfo.getContext(), stringExtra.equalsIgnoreCase("success"));
                } catch (Exception e11) {
                    ALog.m122466e(AntiBrush.TAG, "anti onReceive", e11, new Object[0]);
                    AntiBrush.onResult(GlobalClientInfo.getContext(), false);
                }
            } catch (Throwable th2) {
                AntiBrush.onResult(GlobalClientInfo.getContext(), false);
                throw th2;
            }
        }
    }

    public static void onResult(Context context, boolean z11) {
        mIsInCheckCodeActivity = false;
        Intent intent = new Intent(Constants.ACTION_RECEIVE);
        intent.setPackage(context.getPackageName());
        intent.putExtra("command", 104);
        intent.putExtra(Constants.KEY_ANTI_BRUSH_RET, z11);
        C30202g.m122326a().m122337b(context, intent);
        ScheduledFuture<?> scheduledFuture = mTimeoutTask;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            mTimeoutTask = null;
        }
        String str = mHost;
        if (str != null) {
            UtilityImpl.m122495b(context, C30177b.m122194a(str));
        }
    }

    private void handleAntiBrush(String str) {
        if (mIsInCheckCodeActivity) {
            ALog.m122467e(TAG, "handleAntiBrush return", "mIsInCheckCodeActivity", Boolean.valueOf(mIsInCheckCodeActivity));
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setAction(ANTI_ATTACK_ACTION);
            intent.setPackage(this.mContext.getPackageName());
            intent.setFlags(268435456);
            intent.putExtra("Location", str);
            ALog.m122467e(TAG, "handleAntiBrush:", new Object[0]);
            this.mContext.startActivity(intent);
            mIsInCheckCodeActivity = true;
            if (this.mAntiAttackReceiver == null) {
                this.mAntiAttackReceiver = new AntiReceiver();
            }
            if (Build.VERSION.SDK_INT >= 33) {
                this.mContext.registerReceiver(this.mAntiAttackReceiver, new IntentFilter(ANTI_ATTACK_RESULT_ACTION), 4);
            } else {
                this.mContext.registerReceiver(this.mAntiAttackReceiver, new IntentFilter(ANTI_ATTACK_RESULT_ACTION));
            }
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "handleAntiBrush", th2, new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean checkAntiBrush(URL url, Map<Integer, String> map) {
        boolean z11;
        if (map != null) {
            try {
                if (UtilityImpl.m122488a()) {
                    String str = map.get(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_STATUS.ordinal()));
                    if ((TextUtils.isEmpty(str) ? 0 : Integer.valueOf(str).intValue()) == 419) {
                        String str2 = map.get(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_LOCATION.ordinal()));
                        if (TextUtils.isEmpty(str2)) {
                            z11 = false;
                        } else {
                            ALog.m122467e(TAG, "start anti bursh location:" + str2, new Object[0]);
                            handleAntiBrush(str2);
                            ScheduledFuture<?> scheduledFuture = mTimeoutTask;
                            String host = null;
                            z11 = true;
                            if (scheduledFuture != null) {
                                scheduledFuture.cancel(true);
                                mTimeoutTask = null;
                            }
                            mTimeoutTask = ThreadPoolExecutorFactory.schedule(new RunnableC30176a(this), 60000L, TimeUnit.MILLISECONDS);
                            if (url != null) {
                                host = url.getHost();
                            }
                            mHost = host;
                        }
                        try {
                            if (TextUtils.isEmpty(GlobalClientInfo.f114809c) || !TextUtils.isEmpty(C30177b.m122194a(mHost))) {
                                return z11;
                            }
                            ALog.m122467e(TAG, "cookie invalid, clear", new Object[0]);
                            UtilityImpl.m122519n(this.mContext);
                            return z11;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                z11 = false;
            }
        }
        ALog.m122466e(TAG, "checkAntiBrush error", th, new Object[0]);
        return z11;
    }

    public AntiBrush(Context context) {
        this.mContext = context.getApplicationContext();
    }
}
