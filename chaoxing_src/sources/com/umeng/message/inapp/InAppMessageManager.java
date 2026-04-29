package com.umeng.message.inapp;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.message.common.UPLog;
import com.umeng.message.entity.UInAppMessage;
import com.umeng.message.proguard.AbstractC31173m8;
import com.umeng.message.proguard.AbstractC31273v9;
import com.umeng.message.proguard.AbstractC31303y6;
import com.umeng.message.proguard.C31023av;
import com.umeng.message.proguard.C31029b0;
import com.umeng.message.proguard.C31040bb;
import com.umeng.message.proguard.C31286x0;
import com.umeng.message.proguard.RunnableC31000a8;
import com.umeng.message.proguard.RunnableC31026ay;
import com.umeng.message.proguard.RunnableC31039ba;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class InAppMessageManager {

    /* renamed from: e */
    public static boolean f119621e = false;

    /* renamed from: f */
    public static InAppMessageManager f119622f = null;

    /* renamed from: g */
    public static int f119623g = 1800000;

    /* renamed from: a */
    public final Context f119624a;

    /* renamed from: b */
    public String f119625b;

    /* renamed from: d */
    public final C31286x0 f119627d = new C31286x0("in_app");

    /* renamed from: c */
    public UInAppHandler f119626c = new UmengInAppClickHandler();

    /* renamed from: a */
    public final void m126638a(String str) {
        AbstractC31173m8.m126779a(new RunnableC31000a8(this, "KEY_CARD_TS_" + str, System.currentTimeMillis() + ""));
    }

    public static InAppMessageManager getInstance(Context context) {
        if (f119622f == null) {
            synchronized (InAppMessageManager.class) {
                try {
                    if (f119622f == null) {
                        f119622f = new InAppMessageManager(context);
                    }
                } finally {
                }
            }
        }
        return f119622f;
    }

    public UInAppHandler getInAppHandler() {
        return this.f119626c;
    }

    public void setInAppHandler(UInAppHandler uInAppHandler) {
        this.f119626c = uInAppHandler;
    }

    public void setInAppMsgDebugMode(boolean z11) {
        f119621e = z11;
    }

    public void setMainActivityPath(String str) {
        this.f119625b = str;
    }

    public void setPlainTextSize(int i11, int i12, int i13) {
        if (i11 <= 0 || i12 <= 0 || i13 <= 0) {
            UMLog.mutlInfo("InAppMessageManager", 0, "纯文本字体大小不能小于0");
            return;
        }
        AbstractC31173m8.m126779a(new RunnableC31000a8(this, "KEY_PLAIN_TEXT_SIZE", i11 + "," + i12 + "," + i13));
    }

    public InAppMessageManager(Context context) {
        this.f119624a = context.getApplicationContext();
    }

    /* renamed from: a */
    public final void m126637a(UInAppMessage uInAppMessage, String str) {
        if (uInAppMessage == null) {
            AbstractC31173m8.m126779a(new RunnableC31000a8(this, "KEY_LAST_CARD_ID_" + str, ""));
        } else if (uInAppMessage.getRaw() != null) {
            AbstractC31173m8.m126779a(new RunnableC31000a8(this, "KEY_LAST_CARD_ID_" + str, uInAppMessage.getRaw().toString()));
        }
    }

    public void showCardMessage(Activity activity, String str, IUmengInAppMsgCloseCallback iUmengInAppMsgCloseCallback) {
        JSONArray jSONArray;
        if (AbstractC31273v9.m126868b()) {
            UPLog.m126627i("InAppMessageManager", "showCardMessage failed, silent mode!");
            return;
        }
        C31023av c31023av = new C31023av(activity, str, iUmengInAppMsgCloseCallback);
        if (TextUtils.isEmpty(str.trim())) {
            UMLog.mutlInfo("com.umeng.message.proguard.av", 0, "插屏消息的标签不能为空");
            return;
        }
        if (!UMUtils.getAppVersionCode(activity).equals(C31286x0.m126871a(getInstance(activity).f119627d.m126875a("KEY_LAST_VERSION_CODE"), ""))) {
            InAppMessageManager inAppMessageManager = getInstance(activity);
            inAppMessageManager.getClass();
            AbstractC31173m8.m126779a(new RunnableC31000a8(inAppMessageManager, "KEY_CARD_LABEL_LIST", ""));
        }
        InAppMessageManager inAppMessageManager2 = getInstance(activity);
        String appVersionCode = UMUtils.getAppVersionCode(activity);
        inAppMessageManager2.getClass();
        AbstractC31173m8.m126779a(new RunnableC31000a8(inAppMessageManager2, "KEY_LAST_VERSION_CODE", appVersionCode));
        String strM126871a = C31286x0.m126871a(getInstance(activity).f119627d.m126875a("KEY_CARD_LABEL_LIST"), "");
        if (!TextUtils.isEmpty(strM126871a)) {
            try {
                jSONArray = new JSONArray(strM126871a);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray == null) {
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(str);
            InAppMessageManager inAppMessageManager3 = getInstance(c31023av.f119749a);
            String string = jSONArray2.toString();
            inAppMessageManager3.getClass();
            AbstractC31173m8.m126779a(new RunnableC31000a8(inAppMessageManager3, "KEY_CARD_LABEL_LIST", string));
        } else {
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                try {
                    if (jSONArray.getString(i11).equals(str)) {
                        break;
                    }
                } catch (JSONException e12) {
                    e12.printStackTrace();
                }
            }
            if (jSONArray.length() < 10) {
                jSONArray.put(str);
                InAppMessageManager inAppMessageManager4 = getInstance(c31023av.f119749a);
                String string2 = jSONArray.toString();
                inAppMessageManager4.getClass();
                AbstractC31173m8.m126779a(new RunnableC31000a8(inAppMessageManager4, "KEY_CARD_LABEL_LIST", string2));
            } else {
                UMLog.mutlInfo("com.umeng.message.proguard.av", 0, "插屏消息的最大标签数为 10");
                return;
            }
        }
        if (f119621e) {
            C31040bb c31040bbM126673a = C31040bb.m126673a(c31023av.f119749a);
            String str2 = c31023av.f119750b;
            c31040bbM126673a.getClass();
            if (AbstractC31273v9.m126868b()) {
                UPLog.m126627i("UmengInAppMessageTracker", "getCardMsg failed, silent mode!");
                return;
            }
            if (C31040bb.f119801b) {
                UMLog.mutlInfo("UmengInAppMessageTracker", 2, "sendInAppCacheLog已经在队列里，忽略该请求");
            } else {
                C31040bb.f119801b = true;
                UMLog.mutlInfo("UmengInAppMessageTracker", 2, "sendInAppCacheLog开始");
                AbstractC31173m8.m126779a(new RunnableC31039ba(c31040bbM126673a));
            }
            AbstractC31173m8.m126779a(new RunnableC31026ay(c31040bbM126673a, str2, c31023av));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InAppMessageManager inAppMessageManager5 = getInstance(c31023av.f119749a);
        String str3 = c31023av.f119750b;
        inAppMessageManager5.getClass();
        if (jCurrentTimeMillis - Long.parseLong(C31286x0.m126871a(inAppMessageManager5.f119627d.m126875a("KEY_CARD_TS_" + str3), "0")) > f119623g) {
            C31040bb c31040bbM126673a2 = C31040bb.m126673a(c31023av.f119749a);
            String str4 = c31023av.f119750b;
            c31040bbM126673a2.getClass();
            if (AbstractC31273v9.m126868b()) {
                UPLog.m126627i("UmengInAppMessageTracker", "getCardMsg failed, silent mode!");
                return;
            }
            if (C31040bb.f119801b) {
                UMLog.mutlInfo("UmengInAppMessageTracker", 2, "sendInAppCacheLog已经在队列里，忽略该请求");
            } else {
                C31040bb.f119801b = true;
                UMLog.mutlInfo("UmengInAppMessageTracker", 2, "sendInAppCacheLog开始");
                AbstractC31173m8.m126779a(new RunnableC31039ba(c31040bbM126673a2));
            }
            AbstractC31173m8.m126779a(new RunnableC31026ay(c31040bbM126673a2, str4, c31023av));
            return;
        }
        c31023av.m126664b(null);
    }

    /* renamed from: a */
    public static boolean m126634a(UInAppMessage uInAppMessage) {
        try {
            return System.currentTimeMillis() < new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).parse(uInAppMessage.expire_time).getTime();
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public final ArrayList m126635a() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.f119624a.getContentResolver().query(AbstractC31303y6.m126905c(this.f119624a), null, null, null, null);
                for (boolean zMoveToFirst = cursorQuery != null ? cursorQuery.moveToFirst() : false; zMoveToFirst; zMoveToFirst = cursorQuery.moveToNext()) {
                    arrayList.add(new C31029b0(cursorQuery));
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return arrayList;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    /* renamed from: a */
    public final void m126636a(int i11, String str) {
        if (i11 == 0) {
            AbstractC31173m8.m126779a(new RunnableC31000a8(this, str, "0"));
        }
        if (i11 == 1) {
            AbstractC31173m8.m126779a(new RunnableC31000a8(this, str, (Integer.parseInt(C31286x0.m126871a(this.f119627d.m126875a(str), "0")) + 1) + ""));
        }
    }
}
