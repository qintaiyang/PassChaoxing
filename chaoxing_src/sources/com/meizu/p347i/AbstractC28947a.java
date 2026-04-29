package com.meizu.p347i;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.SparseArray;
import com.meizu.cloud.pushinternal.C28884R;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.meizu.p331a.C28870b;
import com.meizu.p336c0.C28883a;
import com.meizu.p337d.C28907c;
import com.meizu.p338d0.C28916b;
import com.meizu.p342f0.C28928b;
import com.meizu.p345h.AbstractC28942a;
import com.meizu.p345h.C28945d;
import com.meizu.p345h.InterfaceC28944c;
import com.meizu.p349j.C28956a;
import com.meizu.p355m.C28976e;
import com.meizu.p363q.C29008a;
import com.meizu.p364q0.C29010b;
import com.meizu.p364q0.C29011c;
import com.meizu.p373z.InterfaceC29057c;
import me.C37737b;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.i.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC28947a<T> implements InterfaceC28944c {

    /* renamed from: a */
    private AbstractC28942a f108912a;

    /* renamed from: b */
    private Context f108913b;

    /* renamed from: c */
    private SparseArray<String> f108914c;

    /* renamed from: a */
    private String m115760a(int i11) {
        return this.f108914c.get(i11);
    }

    /* renamed from: d */
    private String m115763d() {
        String strM115783e = null;
        for (int i11 = 0; i11 < 2; i11++) {
            strM115783e = m115783e();
            if (!TextUtils.isEmpty(strM115783e)) {
                return strM115783e;
            }
        }
        return strM115783e;
    }

    /* renamed from: a */
    public abstract void mo115768a(T t11, InterfaceC29057c interfaceC29057c);

    /* renamed from: b */
    public AbstractC28942a m115772b() {
        return this.f108912a;
    }

    /* renamed from: c */
    public long m115776c(Intent intent) {
        long longExtra = intent.getLongExtra(PushConstants.MZ_PUSH_DELAYED_REPORT_MILLIS, 0L);
        DebugLogger.m115485i("AbstractMessageHandler", "receive push delayedReportMillis from pushservice " + longExtra);
        return longExtra;
    }

    /* renamed from: e */
    public InterfaceC29057c mo115782e(T t11) {
        return null;
    }

    /* renamed from: f */
    public int mo115785f(T t11) {
        return 0;
    }

    /* renamed from: f */
    public abstract T mo115786f(Intent intent);

    /* renamed from: g */
    public String m115787g(Intent intent) {
        String stringExtra = intent.getStringExtra(PushConstants.EXTRA_APP_PUSH_SERVICE_DEFAULT_PACKAGE_NAME);
        return TextUtils.isEmpty(stringExtra) ? m115777c().getPackageName() : stringExtra;
    }

    /* renamed from: a */
    public String m115764a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("launcher");
            return (!jSONObject.has("pkg") || TextUtils.isEmpty(jSONObject.getString("pkg"))) ? "" : jSONObject.getString("pkg");
        } catch (Exception unused) {
            DebugLogger.m115483e("AbstractMessageHandler", "parse desk top json error");
            return "";
        }
    }

    /* renamed from: b */
    public void m115773b(MessageV3 messageV3) {
        C28883a c28883aM115474b = C28883a.m115474b(messageV3);
        if (c28883aM115474b != null) {
            DebugLogger.m115485i("AbstractMessageHandler", "delete notifyKey " + c28883aM115474b.m115478b() + " notifyId " + c28883aM115474b.m115476a());
            if (TextUtils.isEmpty(c28883aM115474b.m115478b())) {
                C28916b.m115584b(m115777c(), messageV3.getUploadDataPackageName(), c28883aM115474b.m115476a());
            } else {
                C28916b.m115581a(m115777c(), messageV3.getUploadDataPackageName(), c28883aM115474b.m115478b());
            }
        }
    }

    /* renamed from: c */
    public Context m115777c() {
        return this.f108913b;
    }

    /* renamed from: d */
    public String m115780d(Intent intent) {
        String stringExtra = intent != null ? intent.getStringExtra(PushConstants.MZ_PUSH_MESSAGE_STATISTICS_IMEI_KEY) : null;
        if (!TextUtils.isEmpty(stringExtra)) {
            return stringExtra;
        }
        String strM115553a = C28907c.m115553a(m115777c());
        DebugLogger.m115483e("AbstractMessageHandler", "force get deviceId " + strM115553a);
        return strM115553a;
    }

    /* renamed from: e */
    public String m115783e() {
        return new C28976e.a((String) C29008a.m116101a(PushConstants.GET_PUBLIC_KEY).m116224a().m116184d().m116263b()).m115974a();
    }

    /* renamed from: g */
    public void mo115788g(T t11) {
    }

    /* renamed from: h */
    public String m115789h(Intent intent) {
        String stringExtra = intent.getStringExtra(PushConstants.EXTRA_APP_PUSH_TASK_TIMES_TAMP);
        DebugLogger.m115485i("AbstractMessageHandler", "receive push timestamp from pushservice " + stringExtra);
        return TextUtils.isEmpty(stringExtra) ? String.valueOf(System.currentTimeMillis() / 1000) : stringExtra;
    }

    /* renamed from: i */
    public String m115790i(Intent intent) {
        return intent.getStringExtra(PushConstants.EXTRA_APP_PUSH_SEQ_ID);
    }

    /* renamed from: j */
    public String m115791j(Intent intent) {
        return intent.getStringExtra(PushConstants.EXTRA_APP_PUSH_TASK_ID);
    }

    /* renamed from: k */
    public boolean m115792k(Intent intent) {
        boolean booleanExtra = intent.getBooleanExtra(PushConstants.MZ_PUSH_WHITE_LIST, false);
        DebugLogger.m115485i("AbstractMessageHandler", "receive push whiteList from pushservice " + booleanExtra);
        return booleanExtra;
    }

    public AbstractC28947a(Context context, AbstractC28942a abstractC28942a) {
        if (context != null) {
            this.f108913b = context.getApplicationContext();
            this.f108912a = abstractC28942a;
            SparseArray<String> sparseArray = new SparseArray<>();
            this.f108914c = sparseArray;
            sparseArray.put(2, "MESSAGE_TYPE_PUSH_SERVICE_V2");
            this.f108914c.put(4, "MESSAGE_TYPE_PUSH_SERVICE_V3");
            this.f108914c.put(16, "MESSAGE_TYPE_REGISTER");
            this.f108914c.put(32, "MESSAGE_TYPE_UNREGISTER");
            this.f108914c.put(8, "MESSAGE_TYPE_THROUGH");
            this.f108914c.put(64, "MESSAGE_TYPE_NOTIFICATION_CLICK");
            this.f108914c.put(128, "MESSAGE_TYPE_NOTIFICATION_DELETE");
            this.f108914c.put(256, "MESSAGE_TYPE_PUSH_SWITCH_STATUS");
            this.f108914c.put(512, "MESSAGE_TYPE_PUSH_REGISTER_STATUS");
            this.f108914c.put(2048, "MESSAGE_TYPE_PUSH_SUBTAGS_STATUS");
            this.f108914c.put(1024, "MESSAGE_TYPE_PUSH_UNREGISTER_STATUS");
            this.f108914c.put(4096, "MESSAGE_TYPE_PUSH_SUBALIAS_STATUS");
            this.f108914c.put(8192, "MESSAGE_TYPE_SCHEDULE_NOTIFICATION");
            this.f108914c.put(16384, "MESSAGE_TYPE_RECEIVE_NOTIFY_MESSAGE");
            this.f108914c.put(32768, "MESSAGE_TYPE_NOTIFICATION_STATE");
            this.f108914c.put(65536, "MESSAGE_TYPE_UPLOAD_FILE_LOG");
            this.f108914c.put(131072, "MESSAGE_TYPE_NOTIFICATION_ARRIVED");
            this.f108914c.put(262144, "MESSAGE_TYPE_NOTIFICATION_WITHDRAW");
            this.f108914c.put(524288, "MESSAGE_TYPE_BRIGHT_NOTIFICATION");
            this.f108914c.put(1048576, "MESSAGE_TYPE_NOTIFICATION_CLOSE");
            return;
        }
        throw new IllegalArgumentException("Context must not be null.");
    }

    /* renamed from: a */
    public void m115765a(Context context, MessageV3 messageV3) {
        C28956a c28956aM115406a;
        C28883a c28883aM115474b;
        if (messageV3.getAdvertisementOption() == null || TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdPackage()) || (c28956aM115406a = C28870b.m115401a(context).m115406a()) == null || (c28883aM115474b = C28883a.m115474b(messageV3)) == null) {
            return;
        }
        c28956aM115406a.m115816a(c28883aM115474b.m115476a());
    }

    /* renamed from: b */
    public boolean mo115774b(T t11) {
        return true;
    }

    /* renamed from: c */
    public void m115778c(MessageV3 messageV3) {
        if (messageV3 == null || messageV3.getAdvertisementOption() == null || TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdPackage())) {
            if (!MinSdkChecker.isSupportSetDrawableSmallIcon()) {
                m115772b().mo115420b(m115777c(), MzPushMessage.fromMessageV3(messageV3));
                return;
            }
            if (m115761a(m115777c(), messageV3.getUploadDataPackageName())) {
                DebugLogger.m115485i("AbstractMessageHandler", "send notification arrived message to " + messageV3.getUploadDataPackageName());
                Intent intent = new Intent();
                if (MinSdkChecker.isSupportTransmitMessageValue(this.f108913b, messageV3.getUploadDataPackageName())) {
                    intent.putExtra(PushConstants.MZ_MESSAGE_VALUE, C28945d.m115752a(messageV3));
                } else {
                    intent.putExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE, messageV3);
                }
                intent.putExtra("method", PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_ARRIVED);
                MzSystemUtils.sendMessageFromBroadcast(m115777c(), intent, PushConstants.MZ_PUSH_ON_MESSAGE_ACTION, messageV3.getUploadDataPackageName());
            }
        }
    }

    /* renamed from: d */
    public void mo115781d(T t11) {
    }

    /* renamed from: e */
    public String m115784e(Intent intent) {
        return intent.getStringExtra("method");
    }

    /* renamed from: a */
    public void m115766a(MessageV3 messageV3) {
        if (!MinSdkChecker.isSupportSetDrawableSmallIcon()) {
            m115773b(messageV3);
            return;
        }
        C28883a c28883aM115474b = C28883a.m115474b(messageV3);
        if (c28883aM115474b != null) {
            DebugLogger.m115483e("AbstractMessageHandler", "delete notifyId " + c28883aM115474b.m115476a() + " notifyKey " + c28883aM115474b.m115478b());
            if (TextUtils.isEmpty(c28883aM115474b.m115478b())) {
                C28928b.m115643a(m115777c()).m115652a(messageV3.getUploadDataPackageName(), c28883aM115474b.m115476a());
            } else {
                C28928b.m115643a(m115777c()).m115646a(messageV3.getUploadDataPackageName(), c28883aM115474b.m115478b());
            }
        }
    }

    /* renamed from: b */
    public boolean m115775b(String str) {
        try {
            return m115777c().getPackageName().equals(new JSONObject(str).getString(C37737b.f139172f));
        } catch (Exception unused) {
            DebugLogger.m115483e("AbstractMessageHandler", "parse notification error");
            return false;
        }
    }

    /* renamed from: c */
    public void mo115779c(T t11) {
    }

    /* renamed from: a */
    public void mo115767a(T t11) {
    }

    /* renamed from: a */
    public boolean m115769a(int i11, String str) {
        boolean zM116138j;
        if (i11 == 0) {
            zM116138j = C29010b.m116127e(m115777c(), str);
        } else {
            zM116138j = true;
            if (i11 == 1) {
                zM116138j = C29010b.m116138j(m115777c(), str);
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(i11 == 0 ? " canNotificationMessage " : " canThroughMessage ");
        sb2.append(zM116138j);
        DebugLogger.m115485i("AbstractMessageHandler", sb2.toString());
        return zM116138j;
    }

    /* renamed from: a */
    public static boolean m115761a(Context context, String str) {
        try {
            return ((Boolean) Class.forName("com.meizu.cloud.utils.ProcessUtils").getDeclaredMethod("isRunningProcess", Context.class, String.class).invoke(null, context, str)).booleanValue();
        } catch (Exception e11) {
            DebugLogger.m115483e("AbstractMessageHandler", "getDeviceId error " + e11.getMessage());
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3 A[ADDED_TO_REGION] */
    @Override // com.meizu.p345h.InterfaceC28944c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo115749a(Intent intent) {
        String str;
        String str2;
        boolean z11 = false;
        if (!mo115750b(intent)) {
            return false;
        }
        DebugLogger.m115485i("AbstractMessageHandler", "current message Type " + m115760a(mo115748a()));
        T tMo115786f = mo115786f(intent);
        if (!mo115771a((AbstractC28947a<T>) tMo115786f, m115784e(intent))) {
            DebugLogger.m115483e("AbstractMessageHandler", "invalid push message");
            return false;
        }
        DebugLogger.m115485i("AbstractMessageHandler", "current Handler message " + tMo115786f);
        mo115781d((AbstractC28947a<T>) tMo115786f);
        int iMo115785f = mo115785f((AbstractC28947a<T>) tMo115786f);
        boolean z12 = true;
        if (iMo115785f != 0) {
            if (iMo115785f != 1) {
                if (iMo115785f != 2) {
                    if (iMo115785f == 3) {
                        DebugLogger.m115485i("AbstractMessageHandler", "schedule notification");
                        mo115788g((AbstractC28947a<T>) tMo115786f);
                    } else {
                        if (iMo115785f != 4) {
                            str2 = iMo115785f == 5 ? "ad cannot show message" : "expire notification, don't show message";
                            z12 = false;
                            boolean zMo115774b = mo115774b((AbstractC28947a<T>) tMo115786f);
                            DebugLogger.m115485i("AbstractMessageHandler", "can send message " + zMo115774b);
                            if (z11 && z12 && zMo115774b) {
                                mo115768a((AbstractC28947a<T>) tMo115786f, mo115782e((AbstractC28947a<T>) tMo115786f));
                                mo115779c((AbstractC28947a<T>) tMo115786f);
                                DebugLogger.m115485i("AbstractMessageHandler", "send message end ");
                            }
                            return z11;
                        }
                        DebugLogger.m115485i("AbstractMessageHandler", "bright notification");
                        mo115767a((AbstractC28947a<T>) tMo115786f);
                    }
                    z11 = true;
                    z12 = false;
                    boolean zMo115774b2 = mo115774b((AbstractC28947a<T>) tMo115786f);
                    DebugLogger.m115485i("AbstractMessageHandler", "can send message " + zMo115774b2);
                    if (z11) {
                        mo115768a((AbstractC28947a<T>) tMo115786f, mo115782e((AbstractC28947a<T>) tMo115786f));
                        mo115779c((AbstractC28947a<T>) tMo115786f);
                        DebugLogger.m115485i("AbstractMessageHandler", "send message end ");
                    }
                    return z11;
                }
                str = "notification on time ,show message";
            }
            DebugLogger.m115485i("AbstractMessageHandler", str2);
            z12 = false;
            boolean zMo115774b22 = mo115774b((AbstractC28947a<T>) tMo115786f);
            DebugLogger.m115485i("AbstractMessageHandler", "can send message " + zMo115774b22);
            if (z11) {
            }
            return z11;
        }
        str = "schedule send message off, send message directly";
        DebugLogger.m115485i("AbstractMessageHandler", str);
        z11 = true;
        boolean zMo115774b222 = mo115774b((AbstractC28947a<T>) tMo115786f);
        DebugLogger.m115485i("AbstractMessageHandler", "can send message " + zMo115774b222);
        if (z11) {
        }
        return z11;
    }

    /* renamed from: a */
    public final boolean m115770a(MessageV3 messageV3, String str) {
        String str2;
        String strM115960a = C28976e.m115960a(messageV3);
        if (TextUtils.isEmpty(strM115960a)) {
            str2 = "message does not contain signature field";
        } else {
            String strM116129f = C29010b.m116129f(m115777c(), messageV3.getPackageName());
            DebugLogger.m115485i("AbstractMessageHandler", "local public key is: " + strM116129f);
            if (TextUtils.isEmpty(strM116129f)) {
                strM116129f = this.f108913b.getString(C28884R.string.security_public_key);
                DebugLogger.m115485i("AbstractMessageHandler", "resources public key is: " + strM116129f);
            }
            if (m115762a(strM116129f, messageV3, strM115960a)) {
                DebugLogger.m115485i("AbstractMessageHandler", "security check passed");
                return true;
            }
            String strM115763d = m115763d();
            DebugLogger.m115485i("AbstractMessageHandler", "network request public key: " + strM115763d);
            if (m115762a(strM115763d, messageV3, strM115960a)) {
                C29010b.m116130f(m115777c(), messageV3.getPackageName(), strM115763d);
                DebugLogger.m115485i("AbstractMessageHandler", "security check passed");
                return true;
            }
            str2 = "security check fail";
        }
        DebugLogger.m115483e("AbstractMessageHandler", str2);
        return false;
    }

    /* renamed from: a */
    public boolean mo115771a(T t11, String str) {
        return true;
    }

    /* renamed from: a */
    private boolean m115762a(String str, MessageV3 messageV3, String str2) {
        if (TextUtils.isEmpty(str)) {
            DebugLogger.m115483e("AbstractMessageHandler", "security check fail, public key is null");
            return false;
        }
        String strM116141a = C29011c.m116141a(str, str2);
        DebugLogger.m115485i("AbstractMessageHandler", "decrypt sign: " + strM116141a);
        boolean zM115961a = C28976e.m115961a(strM116141a, messageV3);
        DebugLogger.m115485i("AbstractMessageHandler", "check public key result: " + zM115961a);
        return zM115961a;
    }
}
