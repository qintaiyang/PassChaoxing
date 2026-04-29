package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.C27107a;
import com.huawei.hms.support.api.entity.auth.AuthCode;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.PushMessageHandler;
import com.xiaomi.push.C31897bb;
import com.xiaomi.push.C31909bn;
import com.xiaomi.push.C31941cs;
import com.xiaomi.push.C31968ds;
import com.xiaomi.push.C31969dt;
import com.xiaomi.push.C32030g;
import com.xiaomi.push.C32048gr;
import com.xiaomi.push.C32049gs;
import com.xiaomi.push.C32052gv;
import com.xiaomi.push.C32053gw;
import com.xiaomi.push.C32058ha;
import com.xiaomi.push.C32059hb;
import com.xiaomi.push.C32060hc;
import com.xiaomi.push.C32061hd;
import com.xiaomi.push.C32062he;
import com.xiaomi.push.C32064hg;
import com.xiaomi.push.C32066hi;
import com.xiaomi.push.C32068hk;
import com.xiaomi.push.C32070hm;
import com.xiaomi.push.C32072ho;
import com.xiaomi.push.C32073hp;
import com.xiaomi.push.C32078hu;
import com.xiaomi.push.C32103p;
import com.xiaomi.push.EnumC31980ed;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.EnumC32046gp;
import com.xiaomi.push.EnumC32050gt;
import com.xiaomi.push.InterfaceC32074hq;
import com.xiaomi.push.service.AbstractC32160an;
import com.xiaomi.push.service.C32153ag;
import com.xiaomi.push.service.C32154ah;
import com.xiaomi.push.service.C32155ai;
import com.xiaomi.push.service.C32167au;
import com.xiaomi.push.service.C32187g;
import com.xiaomi.push.service.C32211x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TimeZone;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.mipush.sdk.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31862t {

    /* renamed from: a */
    private static C31862t f121860a;

    /* renamed from: a */
    private static Object f121861a = new Object();

    /* renamed from: a */
    private static Queue<String> f121862a;

    /* renamed from: a */
    private Context f121863a;

    /* renamed from: a */
    public static C31862t m128486a(Context context) {
        if (f121860a == null) {
            f121860a = new C31862t(context);
        }
        return f121860a;
    }

    /* renamed from: b */
    private void m128496b(C32053gw c32053gw) {
        AbstractC31818b.m128239c("ASSEMBLE_PUSH : " + c32053gw.toString());
        String strM130064a = c32053gw.m130064a();
        Map<String, String> mapM130065a = c32053gw.m130065a();
        if (mapM130065a != null) {
            String str = mapM130065a.get(Constants.ASSEMBLE_PUSH_REG_INFO);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (str.contains("brand:" + EnumC31859q.FCM.name())) {
                AbstractC31818b.m128227a("ASSEMBLE_PUSH : receive fcm token sync ack");
                Context context = this.f121863a;
                EnumC31846d enumC31846d = EnumC31846d.ASSEMBLE_PUSH_FCM;
                C31848f.m128429b(context, enumC31846d, str);
                m128493a(strM130064a, c32053gw.f123347a, enumC31846d);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("brand:");
            EnumC31859q enumC31859q = EnumC31859q.HUAWEI;
            sb2.append(enumC31859q.name());
            if (!str.contains(sb2.toString())) {
                if (!str.contains("channel:" + enumC31859q.name())) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("brand:");
                    EnumC31859q enumC31859q2 = EnumC31859q.OPPO;
                    sb3.append(enumC31859q2.name());
                    if (!str.contains(sb3.toString())) {
                        if (!str.contains("channel:" + enumC31859q2.name())) {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append("brand:");
                            EnumC31859q enumC31859q3 = EnumC31859q.VIVO;
                            sb4.append(enumC31859q3.name());
                            if (!str.contains(sb4.toString())) {
                                if (!str.contains("channel:" + enumC31859q3.name())) {
                                    return;
                                }
                            }
                            AbstractC31818b.m128227a("ASSEMBLE_PUSH : receive FTOS token sync ack");
                            Context context2 = this.f121863a;
                            EnumC31846d enumC31846d2 = EnumC31846d.ASSEMBLE_PUSH_FTOS;
                            C31848f.m128429b(context2, enumC31846d2, str);
                            m128493a(strM130064a, c32053gw.f123347a, enumC31846d2);
                            return;
                        }
                    }
                    AbstractC31818b.m128227a("ASSEMBLE_PUSH : receive COS token sync ack");
                    Context context3 = this.f121863a;
                    EnumC31846d enumC31846d3 = EnumC31846d.ASSEMBLE_PUSH_COS;
                    C31848f.m128429b(context3, enumC31846d3, str);
                    m128493a(strM130064a, c32053gw.f123347a, enumC31846d3);
                    return;
                }
            }
            AbstractC31818b.m128227a("ASSEMBLE_PUSH : receive hw token sync ack");
            Context context4 = this.f121863a;
            EnumC31846d enumC31846d4 = EnumC31846d.ASSEMBLE_PUSH_HUAWEI;
            C31848f.m128429b(context4, enumC31846d4, str);
            m128493a(strM130064a, c32053gw.f123347a, enumC31846d4);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.mipush.sdk.t$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f121864a;

        static {
            int[] iArr = new int[EnumC32036gf.values().length];
            f121864a = iArr;
            try {
                iArr[EnumC32036gf.SendMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f121864a[EnumC32036gf.Registration.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f121864a[EnumC32036gf.UnRegistration.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f121864a[EnumC32036gf.Subscription.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f121864a[EnumC32036gf.UnSubscription.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f121864a[EnumC32036gf.Command.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f121864a[EnumC32036gf.Notification.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private C31862t(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f121863a = applicationContext;
        if (applicationContext == null) {
            this.f121863a = context;
        }
    }

    /* renamed from: a */
    public PushMessageHandler.InterfaceC31842a m128499a(Intent intent) {
        String action = intent.getAction();
        AbstractC31818b.m128227a("receive an intent from server, action=" + action);
        String stringExtra = intent.getStringExtra("mrt");
        if (stringExtra == null) {
            stringExtra = Long.toString(System.currentTimeMillis());
        }
        String stringExtra2 = intent.getStringExtra("messageId");
        int intExtra = intent.getIntExtra("eventMessageType", -1);
        if ("com.xiaomi.mipush.RECEIVE_MESSAGE".equals(action)) {
            byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
            boolean booleanExtra = intent.getBooleanExtra("mipush_notified", false);
            if (byteArrayExtra == null) {
                AbstractC31818b.m128241d("receiving an empty message, drop");
                C31969dt.m129410a(this.f121863a).m129414a(this.f121863a.getPackageName(), intent, "12");
                return null;
            }
            C32059hb c32059hb = new C32059hb();
            try {
                C32073hp.m130447a(c32059hb, byteArrayExtra);
                C31844b c31844bM128356a = C31844b.m128356a(this.f121863a);
                C32049gs c32049gsM130145a = c32059hb.m130145a();
                EnumC32036gf enumC32036gfM130144a = c32059hb.m130144a();
                EnumC32036gf enumC32036gf = EnumC32036gf.SendMessage;
                if (enumC32036gfM130144a == enumC32036gf && c32049gsM130145a != null && !c31844bM128356a.m128380e() && !booleanExtra) {
                    c32049gsM130145a.m129980a("mrt", stringExtra);
                    c32049gsM130145a.m129980a("mat", Long.toString(System.currentTimeMillis()));
                    if (!m128495a(c32059hb)) {
                        m128497b(c32059hb);
                    } else {
                        AbstractC31818b.m128236b("this is a mina's message, ack later");
                        c32049gsM130145a.m129980a(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS, String.valueOf(c32049gsM130145a.m129972a()));
                        c32049gsM130145a.m129980a(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS, String.valueOf((int) C32073hp.m130444a(this.f121863a, c32059hb)));
                    }
                }
                if (c32059hb.m130144a() == enumC32036gf && !c32059hb.m130162b()) {
                    if (C32211x.m131215a(c32059hb)) {
                        AbstractC31818b.m128227a(String.format("drop an un-encrypted wake-up messages. %1$s, %2$s", c32059hb.m130160b(), c32049gsM130145a != null ? c32049gsM130145a.m129977a() : ""));
                        C31969dt.m129410a(this.f121863a).m129414a(this.f121863a.getPackageName(), intent, String.format("13: %1$s", c32059hb.m130160b()));
                    } else {
                        AbstractC31818b.m128227a(String.format("drop an un-encrypted messages. %1$s, %2$s", c32059hb.m130160b(), c32049gsM130145a != null ? c32049gsM130145a.m129977a() : ""));
                        C31969dt.m129410a(this.f121863a).m129414a(this.f121863a.getPackageName(), intent, String.format("14: %1$s", c32059hb.m130160b()));
                    }
                    C31852j.m128448a(this.f121863a, c32059hb, booleanExtra);
                    return null;
                }
                if (c32059hb.m130144a() == enumC32036gf && c32059hb.m130162b() && C32211x.m131215a(c32059hb) && (!booleanExtra || c32049gsM130145a == null || c32049gsM130145a.m129978a() == null || !c32049gsM130145a.m129978a().containsKey("notify_effect"))) {
                    AbstractC31818b.m128227a(String.format("drop a wake-up messages which not has 'notify_effect' attr. %1$s, %2$s", c32059hb.m130160b(), c32049gsM130145a != null ? c32049gsM130145a.m129977a() : ""));
                    C31969dt.m129410a(this.f121863a).m129414a(this.f121863a.getPackageName(), intent, String.format("25: %1$s", c32059hb.m130160b()));
                    C31852j.m128450b(this.f121863a, c32059hb, booleanExtra);
                    return null;
                }
                if (!c31844bM128356a.m128376c() && c32059hb.f123421a != EnumC32036gf.Registration) {
                    if (C32211x.m131215a(c32059hb)) {
                        return m128484a(c32059hb, booleanExtra, byteArrayExtra, stringExtra2, intExtra, intent);
                    }
                    C31852j.m128453e(this.f121863a, c32059hb, booleanExtra);
                    boolean zM128378d = c31844bM128356a.m128378d();
                    AbstractC31818b.m128241d("receive message without registration. need re-register!registered?" + zM128378d);
                    C31969dt.m129410a(this.f121863a).m129414a(this.f121863a.getPackageName(), intent, "15");
                    if (zM128378d) {
                        m128487a();
                    }
                } else if (c31844bM128356a.m128376c() && c31844bM128356a.m128382f()) {
                    if (c32059hb.f123421a == EnumC32036gf.UnRegistration) {
                        if (c32059hb.m130162b()) {
                            c31844bM128356a.m128361a();
                            MiPushClient.clearExtras(this.f121863a);
                            PushMessageHandler.m128334a();
                        } else {
                            AbstractC31818b.m128241d("receiving an un-encrypt unregistration message");
                        }
                    } else {
                        C31852j.m128453e(this.f121863a, c32059hb, booleanExtra);
                        MiPushClient.unregisterPush(this.f121863a);
                    }
                } else {
                    return m128484a(c32059hb, booleanExtra, byteArrayExtra, stringExtra2, intExtra, intent);
                }
            } catch (C32078hu e11) {
                C31969dt.m129410a(this.f121863a).m129414a(this.f121863a.getPackageName(), intent, com.tencent.connect.common.Constants.VIA_REPORT_TYPE_START_WAP);
                AbstractC31818b.m128231a(e11);
            } catch (Exception e12) {
                C31969dt.m129410a(this.f121863a).m129414a(this.f121863a.getPackageName(), intent, com.tencent.connect.common.Constants.VIA_REPORT_TYPE_START_GROUP);
                AbstractC31818b.m128231a(e12);
            }
        } else {
            if ("com.xiaomi.mipush.ERROR".equals(action)) {
                MiPushCommandMessage miPushCommandMessage = new MiPushCommandMessage();
                C32059hb c32059hb2 = new C32059hb();
                try {
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                    if (byteArrayExtra2 != null) {
                        C32073hp.m130447a(c32059hb2, byteArrayExtra2);
                    }
                } catch (C32078hu unused) {
                }
                miPushCommandMessage.setCommand(String.valueOf(c32059hb2.m130144a()));
                miPushCommandMessage.setResultCode(intent.getIntExtra("mipush_error_code", 0));
                miPushCommandMessage.setReason(intent.getStringExtra("mipush_error_msg"));
                AbstractC31818b.m128241d("receive a error message. code = " + intent.getIntExtra("mipush_error_code", 0) + ", msg= " + intent.getStringExtra("mipush_error_msg"));
                return miPushCommandMessage;
            }
            if ("com.xiaomi.mipush.MESSAGE_ARRIVED".equals(action)) {
                byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
                if (byteArrayExtra3 == null) {
                    AbstractC31818b.m128241d("message arrived: receiving an empty message, drop");
                    return null;
                }
                C32059hb c32059hb3 = new C32059hb();
                try {
                    C32073hp.m130447a(c32059hb3, byteArrayExtra3);
                    C31844b c31844bM128356a2 = C31844b.m128356a(this.f121863a);
                    if (C32211x.m131215a(c32059hb3)) {
                        AbstractC31818b.m128241d("message arrived: receive ignore reg message, ignore!");
                    } else if (!c31844bM128356a2.m128376c()) {
                        AbstractC31818b.m128241d("message arrived: receive message without registration. need unregister or re-register!");
                    } else if (c31844bM128356a2.m128376c() && c31844bM128356a2.m128382f()) {
                        AbstractC31818b.m128241d("message arrived: app info is invalidated");
                    } else {
                        return m128485a(c32059hb3, byteArrayExtra3);
                    }
                } catch (Exception e13) {
                    AbstractC31818b.m128241d("fail to deal with arrived message. " + e13);
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    private void m128497b(C32059hb c32059hb) {
        C32049gs c32049gsM130145a = c32059hb.m130145a();
        if (c32049gsM130145a != null) {
            c32049gsM130145a = C32167au.m130893a(c32049gsM130145a.m129973a());
        }
        C32052gv c32052gv = new C32052gv();
        c32052gv.m130034b(c32059hb.m130152a());
        c32052gv.m130028a(c32049gsM130145a.m129977a());
        c32052gv.m130027a(c32049gsM130145a.m129972a());
        if (!TextUtils.isEmpty(c32049gsM130145a.m129987b())) {
            c32052gv.m130037c(c32049gsM130145a.m129987b());
        }
        c32052gv.m130029a(C32073hp.m130444a(this.f121863a, c32059hb));
        C31863u.m128507a(this.f121863a).m128541a((C31863u) c32052gv, EnumC32036gf.AckMessage, false, c32049gsM130145a);
    }

    /* renamed from: b */
    private void m128498b(C32062he c32062he) {
        Map<String, String> mapM130188a = c32062he.m130188a();
        if (mapM130188a == null) {
            AbstractC31818b.m128227a("detect failed because null");
            return;
        }
        String str = (String) C32153ag.m130787a(mapM130188a, "pkgList", (Object) null);
        if (TextUtils.isEmpty(str)) {
            AbstractC31818b.m128227a("detect failed because empty");
            return;
        }
        Map<String, String> mapM129813a = C32030g.m129813a(this.f121863a, str);
        if (mapM129813a != null) {
            String str2 = mapM129813a.get("alive");
            String str3 = mapM129813a.get("notAlive");
            if (!TextUtils.isEmpty(str2)) {
                C32062he c32062he2 = new C32062he();
                c32062he2.m130182a(c32062he.m130187a());
                c32062he2.m130195b(c32062he.m130196b());
                c32062he2.m130203d(c32062he.m130204d());
                c32062he2.m130199c(EnumC32046gp.DetectAppAliveResult.f123192a);
                HashMap map = new HashMap();
                c32062he2.f123457a = map;
                map.put("alive", str2);
                if (Boolean.parseBoolean((String) C32153ag.m130787a(mapM130188a, "reportNotAliveApp", "false")) && !TextUtils.isEmpty(str3)) {
                    c32062he2.f123457a.put("notAlive", str3);
                }
                C31863u.m128507a(this.f121863a).m128541a((C31863u) c32062he2, EnumC32036gf.Notification, false, (C32049gs) null);
                return;
            }
            AbstractC31818b.m128236b("detect failed because no alive process");
            return;
        }
        AbstractC31818b.m128227a("detect failed because get status illegal");
    }

    /* renamed from: a */
    private PushMessageHandler.InterfaceC31842a m128485a(C32059hb c32059hb, byte[] bArr) {
        String str = null;
        try {
            InterfaceC32074hq interfaceC32074hqM128478a = C31860r.m128478a(this.f121863a, c32059hb);
            if (interfaceC32074hqM128478a == null) {
                AbstractC31818b.m128241d("message arrived: receiving an un-recognized message. " + c32059hb.f123421a);
                return null;
            }
            EnumC32036gf enumC32036gfM130144a = c32059hb.m130144a();
            AbstractC31818b.m128227a("message arrived: processing an arrived message, action=" + enumC32036gfM130144a);
            if (AnonymousClass1.f121864a[enumC32036gfM130144a.ordinal()] != 1) {
                return null;
            }
            if (!c32059hb.m130162b()) {
                AbstractC31818b.m128241d("message arrived: receiving an un-encrypt message(SendMessage).");
                return null;
            }
            C32066hi c32066hi = (C32066hi) interfaceC32074hqM128478a;
            C32048gr c32048grM130319a = c32066hi.m130319a();
            if (c32048grM130319a == null) {
                AbstractC31818b.m128241d("message arrived: receive an empty message without push content, drop it");
                return null;
            }
            C32049gs c32049gs = c32059hb.f123422a;
            if (c32049gs != null && c32049gs.m129978a() != null) {
                str = c32059hb.f123422a.f123265a.get("jobkey");
            }
            MiPushMessage miPushMessageGenerateMessage = PushMessageHelper.generateMessage(c32066hi, c32059hb.m130145a(), false);
            miPushMessageGenerateMessage.setArrivedMessage(true);
            AbstractC31818b.m128227a("message arrived: receive a message, msgid=" + c32048grM130319a.m129943a() + ", jobkey=" + str);
            return miPushMessageGenerateMessage;
        } catch (C31854l e11) {
            AbstractC31818b.m128231a(e11);
            AbstractC31818b.m128241d("message arrived: receive a message but decrypt failed. report when click.");
            return null;
        } catch (C32078hu e12) {
            AbstractC31818b.m128231a(e12);
            AbstractC31818b.m128241d("message arrived: receive a message which action string is not valid. is the reg expired?");
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3, types: [com.xiaomi.mipush.sdk.PushMessageHandler$a] */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* renamed from: a */
    private PushMessageHandler.InterfaceC31842a m128484a(C32059hb c32059hb, boolean z11, byte[] bArr, String str, int i11, Intent intent) throws PackageManager.NameNotFoundException, NumberFormatException {
        ?? r18;
        char c11;
        char c12;
        MiPushMessage miPushMessage;
        C32049gs c32049gs;
        ArrayList arrayList = null;
        try {
            InterfaceC32074hq interfaceC32074hqM128478a = C31860r.m128478a(this.f121863a, c32059hb);
            if (interfaceC32074hqM128478a == null) {
                AbstractC31818b.m128241d("receiving an un-recognized message. " + c32059hb.f123421a);
                C31969dt.m129410a(this.f121863a).m129418b(this.f121863a.getPackageName(), C31968ds.m129403a(i11), str, "18");
                C31852j.m128451c(this.f121863a, c32059hb, z11);
                return null;
            }
            EnumC32036gf enumC32036gfM130144a = c32059hb.m130144a();
            AbstractC31818b.m128230a("processing a message, action=", enumC32036gfM130144a, ", hasNotified=", Boolean.valueOf(z11));
            switch (AnonymousClass1.f121864a[enumC32036gfM130144a.ordinal()]) {
                case 1:
                    if (!c32059hb.m130162b()) {
                        AbstractC31818b.m128241d("receiving an un-encrypt message(SendMessage).");
                        return null;
                    }
                    if (C31844b.m128356a(this.f121863a).m128380e() && !z11) {
                        AbstractC31818b.m128227a("receive a message in pause state. drop it");
                        C31969dt.m129410a(this.f121863a).m129417a(this.f121863a.getPackageName(), C31968ds.m129403a(i11), str, "12");
                        return null;
                    }
                    C32066hi c32066hi = (C32066hi) interfaceC32074hqM128478a;
                    C32048gr c32048grM130319a = c32066hi.m130319a();
                    if (c32048grM130319a == null) {
                        AbstractC31818b.m128241d("receive an empty message without push content, drop it");
                        C31969dt.m129410a(this.f121863a).m129418b(this.f121863a.getPackageName(), C31968ds.m129403a(i11), str, "22");
                        C31852j.m128452d(this.f121863a, c32059hb, z11);
                        return null;
                    }
                    int intExtra = intent.getIntExtra("notification_click_button", 0);
                    if (!z11) {
                        r18 = 0;
                        c11 = 3;
                        c12 = 0;
                    } else if (C32211x.m131215a(c32059hb)) {
                        r18 = 0;
                        c11 = 3;
                        c12 = 0;
                        MiPushClient.reportIgnoreRegMessageClicked(this.f121863a, c32048grM130319a.m129943a(), c32059hb.m130145a(), c32059hb.f123428b, c32048grM130319a.m129948b());
                    } else {
                        r18 = 0;
                        c11 = 3;
                        c12 = 0;
                        if (c32059hb.m130145a() != null) {
                            c32049gs = new C32049gs(c32059hb.m130145a());
                        } else {
                            c32049gs = new C32049gs();
                        }
                        if (c32049gs.m129978a() == null) {
                            c32049gs.m129976a(new HashMap());
                        }
                        c32049gs.m129978a().put("notification_click_button", String.valueOf(intExtra));
                        MiPushClient.reportMessageClicked(this.f121863a, c32048grM130319a.m129943a(), c32049gs, c32048grM130319a.m129948b());
                    }
                    if (!z11) {
                        if (!TextUtils.isEmpty(c32066hi.m130329d()) && MiPushClient.aliasSetTime(this.f121863a, c32066hi.m130329d()) < 0) {
                            MiPushClient.addAlias(this.f121863a, c32066hi.m130329d());
                        } else if (!TextUtils.isEmpty(c32066hi.m130327c()) && MiPushClient.topicSubscribedTime(this.f121863a, c32066hi.m130327c()) < 0) {
                            MiPushClient.addTopic(this.f121863a, c32066hi.m130327c());
                        }
                    }
                    C32049gs c32049gs2 = c32059hb.f123422a;
                    String strM129943a = (c32049gs2 == null || c32049gs2.m129978a() == null) ? r18 : c32059hb.f123422a.f123265a.get("jobkey");
                    String str2 = strM129943a;
                    if (TextUtils.isEmpty(strM129943a)) {
                        strM129943a = c32048grM130319a.m129943a();
                    }
                    if (!z11 && m128494a(this.f121863a, strM129943a)) {
                        AbstractC31818b.m128227a("drop a duplicate message, key=" + strM129943a);
                        C31969dt.m129410a(this.f121863a).m129419c(this.f121863a.getPackageName(), C31968ds.m129403a(i11), str, "2:" + strM129943a);
                        miPushMessage = r18;
                    } else {
                        MiPushMessage miPushMessageGenerateMessage = PushMessageHelper.generateMessage(c32066hi, c32059hb.m130145a(), z11);
                        if (miPushMessageGenerateMessage.getPassThrough() == 0 && !z11 && C32211x.m131217a(miPushMessageGenerateMessage.getExtra())) {
                            C32211x.m131197a(this.f121863a, c32059hb, bArr);
                            return r18;
                        }
                        String strM131200a = C32211x.m131200a(miPushMessageGenerateMessage.getExtra(), intExtra);
                        String strM129943a2 = c32048grM130319a.m129943a();
                        Integer numValueOf = Integer.valueOf(intExtra);
                        Boolean boolValueOf = Boolean.valueOf(z11);
                        Object[] objArr = new Object[9];
                        objArr[c12] = strM129943a2;
                        objArr[1] = ", jobkey=";
                        objArr[2] = strM129943a;
                        objArr[c11] = ", btn=";
                        objArr[4] = numValueOf;
                        objArr[5] = ", typeId=";
                        objArr[6] = strM131200a;
                        objArr[7] = ", hasNotified=";
                        objArr[8] = boolValueOf;
                        AbstractC31818b.m128230a("receive a message, msgid=", objArr);
                        if (z11 && miPushMessageGenerateMessage.getExtra() != null && !TextUtils.isEmpty(strM131200a)) {
                            Map<String, String> extra = miPushMessageGenerateMessage.getExtra();
                            if (intExtra != 0 && c32059hb.m130145a() != null) {
                                C31863u.m128507a(this.f121863a).m128532a(c32059hb.m130145a().m129992c(), intExtra);
                            }
                            if (C32211x.m131215a(c32059hb)) {
                                Intent intentM128483a = m128483a(this.f121863a, c32059hb.f123428b, extra, intExtra);
                                intentM128483a.putExtra("eventMessageType", i11);
                                intentM128483a.putExtra("messageId", str);
                                intentM128483a.putExtra("jobkey", str2);
                                String strM129951c = c32048grM130319a.m129951c();
                                if (!TextUtils.isEmpty(strM129951c)) {
                                    intentM128483a.putExtra(ConfigurationName.PING_PAYLOAD, strM129951c);
                                }
                                this.f121863a.startActivity(intentM128483a);
                                C31852j.m128447a(this.f121863a, c32059hb);
                                C31969dt.m129410a(this.f121863a).m129416a(this.f121863a.getPackageName(), C31968ds.m129403a(i11), str, 3006, strM131200a);
                                AbstractC31818b.m128228a("PushMessageProcessor", "start business activity succ");
                            } else {
                                Context context = this.f121863a;
                                Intent intentM128483a2 = m128483a(context, context.getPackageName(), extra, intExtra);
                                if (intentM128483a2 != null) {
                                    if (!strM131200a.equals(AbstractC32160an.f124024c)) {
                                        intentM128483a2.putExtra(PushMessageHelper.KEY_MESSAGE, miPushMessageGenerateMessage);
                                        intentM128483a2.putExtra("eventMessageType", i11);
                                        intentM128483a2.putExtra("messageId", str);
                                        intentM128483a2.putExtra("jobkey", str2);
                                    }
                                    this.f121863a.startActivity(intentM128483a2);
                                    C31852j.m128447a(this.f121863a, c32059hb);
                                    AbstractC31818b.m128228a("PushMessageProcessor", "start activity succ");
                                    C31969dt.m129410a(this.f121863a).m129416a(this.f121863a.getPackageName(), C31968ds.m129403a(i11), str, 1006, strM131200a);
                                    if (strM131200a.equals(AbstractC32160an.f124024c)) {
                                        C31969dt.m129410a(this.f121863a).m129417a(this.f121863a.getPackageName(), C31968ds.m129403a(i11), str, "13");
                                    }
                                } else {
                                    AbstractC31818b.m128242d("PushMessageProcessor", "missing target intent for message: " + c32048grM130319a.m129943a() + ", typeId=" + strM131200a);
                                }
                            }
                            AbstractC31818b.m128228a("PushMessageProcessor", "pre-def msg process done.");
                            return r18;
                        }
                        miPushMessage = miPushMessageGenerateMessage;
                    }
                    if (c32059hb.m130145a() == null && !z11) {
                        m128492a(c32066hi, c32059hb);
                    }
                    return miPushMessage;
                case 2:
                    C32064hg c32064hg = (C32064hg) interfaceC32074hqM128478a;
                    String str3 = C31844b.m128356a(this.f121863a).f121801a;
                    if (!TextUtils.isEmpty(str3) && TextUtils.equals(str3, c32064hg.m130275a())) {
                        long jM128529a = C31863u.m128507a(this.f121863a).m128529a();
                        if (jM128529a > 0 && SystemClock.elapsedRealtime() - jM128529a > C27107a.f102060h) {
                            AbstractC31818b.m128227a("The received registration result has expired.");
                            C31969dt.m129410a(this.f121863a).m129418b(this.f121863a.getPackageName(), C31968ds.m129403a(i11), str, com.tencent.connect.common.Constants.VIA_REPORT_TYPE_CHAT_VIDEO);
                            return null;
                        }
                        C31844b.m128356a(this.f121863a).f121801a = null;
                        if (c32064hg.f123550a == 0) {
                            C31844b.m128356a(this.f121863a).m128373b(c32064hg.f123562e, c32064hg.f123563f, c32064hg.f123569l);
                            FCMPushHelper.persistIfXmsfSupDecrypt(this.f121863a);
                            C31969dt.m129410a(this.f121863a).m129416a(this.f121863a.getPackageName(), C31968ds.m129403a(i11), str, AuthCode.StatusCode.PERMISSION_EXPIRED, "1");
                        } else {
                            C31969dt.m129410a(this.f121863a).m129416a(this.f121863a.getPackageName(), C31968ds.m129403a(i11), str, AuthCode.StatusCode.PERMISSION_EXPIRED, "2");
                        }
                        if (!TextUtils.isEmpty(c32064hg.f123562e)) {
                            arrayList = new ArrayList();
                            arrayList.add(c32064hg.f123562e);
                        }
                        MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(EnumC31980ed.COMMAND_REGISTER.f122505a, arrayList, c32064hg.f123550a, c32064hg.f123561d, null, c32064hg.m130276a());
                        C31863u.m128507a(this.f121863a).m128557d();
                        return miPushCommandMessageGenerateCommandMessage;
                    }
                    AbstractC31818b.m128227a("bad Registration result:");
                    C31969dt.m129410a(this.f121863a).m129418b(this.f121863a.getPackageName(), C31968ds.m129403a(i11), str, "21");
                    return null;
                case 3:
                    if (!c32059hb.m130162b()) {
                        AbstractC31818b.m128241d("receiving an un-encrypt message(UnRegistration).");
                        return null;
                    }
                    if (((C32070hm) interfaceC32074hqM128478a).f123685a == 0) {
                        C31844b.m128356a(this.f121863a).m128361a();
                        MiPushClient.clearExtras(this.f121863a);
                    }
                    PushMessageHandler.m128334a();
                    return null;
                case 4:
                    C32068hk c32068hk = (C32068hk) interfaceC32074hqM128478a;
                    if (c32068hk.f123639a == 0) {
                        MiPushClient.addTopic(this.f121863a, c32068hk.m130363b());
                    }
                    if (!TextUtils.isEmpty(c32068hk.m130363b())) {
                        arrayList = new ArrayList();
                        arrayList.add(c32068hk.m130363b());
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("resp-cmd:");
                    EnumC31980ed enumC31980ed = EnumC31980ed.COMMAND_SUBSCRIBE_TOPIC;
                    sb2.append(enumC31980ed);
                    sb2.append(", ");
                    sb2.append(c32068hk.m130358a());
                    AbstractC31818b.m128243e(sb2.toString());
                    return PushMessageHelper.generateCommandMessage(enumC31980ed.f122505a, arrayList, c32068hk.f123639a, c32068hk.f123645d, c32068hk.m130365c(), null);
                case 5:
                    C32072ho c32072ho = (C32072ho) interfaceC32074hqM128478a;
                    if (c32072ho.f123722a == 0) {
                        MiPushClient.removeTopic(this.f121863a, c32072ho.m130433b());
                    }
                    if (!TextUtils.isEmpty(c32072ho.m130433b())) {
                        arrayList = new ArrayList();
                        arrayList.add(c32072ho.m130433b());
                    }
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("resp-cmd:");
                    EnumC31980ed enumC31980ed2 = EnumC31980ed.COMMAND_UNSUBSCRIBE_TOPIC;
                    sb3.append(enumC31980ed2);
                    sb3.append(", ");
                    sb3.append(c32072ho.m130428a());
                    AbstractC31818b.m128243e(sb3.toString());
                    return PushMessageHelper.generateCommandMessage(enumC31980ed2.f122505a, arrayList, c32072ho.f123722a, c32072ho.f123728d, c32072ho.m130435c(), null);
                case 6:
                    C31941cs.m129063a(this.f121863a.getPackageName(), this.f121863a, interfaceC32074hqM128478a, EnumC32036gf.Command, bArr.length);
                    C32058ha c32058ha = (C32058ha) interfaceC32074hqM128478a;
                    String strM130131b = c32058ha.m130131b();
                    List<String> listM130126a = c32058ha.m130126a();
                    if (c32058ha.f123401a == 0) {
                        if (TextUtils.equals(strM130131b, EnumC31980ed.COMMAND_SET_ACCEPT_TIME.f122505a) && listM130126a != null && listM130126a.size() > 1) {
                            MiPushClient.addAcceptTime(this.f121863a, listM130126a.get(0), listM130126a.get(1));
                            if ("00:00".equals(listM130126a.get(0)) && "00:00".equals(listM130126a.get(1))) {
                                C31844b.m128356a(this.f121863a).m128366a(true);
                            } else {
                                C31844b.m128356a(this.f121863a).m128366a(false);
                            }
                            listM130126a = m128500a(TimeZone.getTimeZone("GMT+08"), TimeZone.getDefault(), listM130126a);
                        } else if (TextUtils.equals(strM130131b, EnumC31980ed.COMMAND_SET_ALIAS.f122505a) && listM130126a != null && listM130126a.size() > 0) {
                            MiPushClient.addAlias(this.f121863a, listM130126a.get(0));
                        } else if (TextUtils.equals(strM130131b, EnumC31980ed.COMMAND_UNSET_ALIAS.f122505a) && listM130126a != null && listM130126a.size() > 0) {
                            MiPushClient.removeAlias(this.f121863a, listM130126a.get(0));
                        } else if (TextUtils.equals(strM130131b, EnumC31980ed.COMMAND_SET_ACCOUNT.f122505a) && listM130126a != null && listM130126a.size() > 0) {
                            MiPushClient.addAccount(this.f121863a, listM130126a.get(0));
                        } else if (TextUtils.equals(strM130131b, EnumC31980ed.COMMAND_UNSET_ACCOUNT.f122505a) && listM130126a != null && listM130126a.size() > 0) {
                            MiPushClient.removeAccount(this.f121863a, listM130126a.get(0));
                        } else if (TextUtils.equals(strM130131b, EnumC31980ed.COMMAND_CHK_VDEVID.f122505a)) {
                            return null;
                        }
                    }
                    List<String> list = listM130126a;
                    AbstractC31818b.m128243e("resp-cmd:" + strM130131b + ", " + c32058ha.m130125a());
                    return PushMessageHelper.generateCommandMessage(strM130131b, list, c32058ha.f123401a, c32058ha.f123409d, c32058ha.m130134c(), null);
                case 7:
                    C31941cs.m129063a(this.f121863a.getPackageName(), this.f121863a, interfaceC32074hqM128478a, EnumC32036gf.Notification, bArr.length);
                    if (interfaceC32074hqM128478a instanceof C32053gw) {
                        C32053gw c32053gw = (C32053gw) interfaceC32074hqM128478a;
                        String strM130064a = c32053gw.m130064a();
                        AbstractC31818b.m128243e("resp-type:" + c32053gw.m130071b() + ", code:" + c32053gw.f123347a + ", " + strM130064a);
                        if (EnumC32046gp.DisablePushMessage.f123192a.equalsIgnoreCase(c32053gw.f123354d)) {
                            if (c32053gw.f123347a == 0) {
                                synchronized (C31858p.class) {
                                    try {
                                        if (C31858p.m128467a(this.f121863a).m128472a(strM130064a)) {
                                            C31858p.m128467a(this.f121863a).m128474c(strM130064a);
                                            C31858p c31858pM128467a = C31858p.m128467a(this.f121863a);
                                            EnumC31864v enumC31864v = EnumC31864v.DISABLE_PUSH;
                                            if ("syncing".equals(c31858pM128467a.m128469a(enumC31864v))) {
                                                C31858p.m128467a(this.f121863a).m128470a(enumC31864v, "synced");
                                                MiPushClient.clearNotification(this.f121863a);
                                                MiPushClient.clearLocalNotificationType(this.f121863a);
                                                PushMessageHandler.m128334a();
                                                C31863u.m128507a(this.f121863a).m128553b();
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            } else if ("syncing".equals(C31858p.m128467a(this.f121863a).m128469a(EnumC31864v.DISABLE_PUSH))) {
                                synchronized (C31858p.class) {
                                    try {
                                        if (C31858p.m128467a(this.f121863a).m128472a(strM130064a)) {
                                            if (C31858p.m128467a(this.f121863a).m128468a(strM130064a) < 10) {
                                                C31858p.m128467a(this.f121863a).m128473b(strM130064a);
                                                C31863u.m128507a(this.f121863a).m128550a(true, strM130064a);
                                            } else {
                                                C31858p.m128467a(this.f121863a).m128474c(strM130064a);
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            } else {
                                C31858p.m128467a(this.f121863a).m128474c(strM130064a);
                            }
                        } else if (EnumC32046gp.EnablePushMessage.f123192a.equalsIgnoreCase(c32053gw.f123354d)) {
                            if (c32053gw.f123347a == 0) {
                                synchronized (C31858p.class) {
                                    try {
                                        if (C31858p.m128467a(this.f121863a).m128472a(strM130064a)) {
                                            C31858p.m128467a(this.f121863a).m128474c(strM130064a);
                                            C31858p c31858pM128467a2 = C31858p.m128467a(this.f121863a);
                                            EnumC31864v enumC31864v2 = EnumC31864v.ENABLE_PUSH;
                                            if ("syncing".equals(c31858pM128467a2.m128469a(enumC31864v2))) {
                                                C31858p.m128467a(this.f121863a).m128470a(enumC31864v2, "synced");
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            } else if ("syncing".equals(C31858p.m128467a(this.f121863a).m128469a(EnumC31864v.ENABLE_PUSH))) {
                                synchronized (C31858p.class) {
                                    try {
                                        if (C31858p.m128467a(this.f121863a).m128472a(strM130064a)) {
                                            if (C31858p.m128467a(this.f121863a).m128468a(strM130064a) < 10) {
                                                C31858p.m128467a(this.f121863a).m128473b(strM130064a);
                                                C31863u.m128507a(this.f121863a).m128550a(false, strM130064a);
                                            } else {
                                                C31858p.m128467a(this.f121863a).m128474c(strM130064a);
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            } else {
                                C31858p.m128467a(this.f121863a).m128474c(strM130064a);
                            }
                        } else if (EnumC32046gp.ThirdPartyRegUpdate.f123192a.equalsIgnoreCase(c32053gw.f123354d)) {
                            m128496b(c32053gw);
                        } else if (EnumC32046gp.UploadTinyData.f123192a.equalsIgnoreCase(c32053gw.f123354d)) {
                            m128489a(c32053gw);
                        }
                    } else if (interfaceC32074hqM128478a instanceof C32062he) {
                        C32062he c32062he = (C32062he) interfaceC32074hqM128478a;
                        if ("registration id expired".equalsIgnoreCase(c32062he.f123462d)) {
                            List<String> allAlias = MiPushClient.getAllAlias(this.f121863a);
                            List<String> allTopic = MiPushClient.getAllTopic(this.f121863a);
                            List<String> allUserAccount = MiPushClient.getAllUserAccount(this.f121863a);
                            String acceptTime = MiPushClient.getAcceptTime(this.f121863a);
                            AbstractC31818b.m128243e("resp-type:" + c32062he.f123462d + ", " + c32062he.m130187a());
                            MiPushClient.reInitialize(this.f121863a, EnumC32050gt.RegIdExpired);
                            for (String str4 : allAlias) {
                                MiPushClient.removeAlias(this.f121863a, str4);
                                MiPushClient.setAlias(this.f121863a, str4, null);
                            }
                            for (String str5 : allTopic) {
                                MiPushClient.removeTopic(this.f121863a, str5);
                                MiPushClient.subscribe(this.f121863a, str5, null);
                            }
                            for (String str6 : allUserAccount) {
                                MiPushClient.removeAccount(this.f121863a, str6);
                                MiPushClient.setUserAccount(this.f121863a, str6, null);
                            }
                            String[] strArrSplit = acceptTime.split(",");
                            if (strArrSplit.length == 2) {
                                MiPushClient.removeAcceptTime(this.f121863a);
                                MiPushClient.addAcceptTime(this.f121863a, strArrSplit[0], strArrSplit[1]);
                            }
                        } else if (EnumC32046gp.ClientInfoUpdateOk.f123192a.equalsIgnoreCase(c32062he.f123462d)) {
                            if (c32062he.m130188a() != null && c32062he.m130188a().containsKey("app_version")) {
                                C31844b.m128356a(this.f121863a).m128363a(c32062he.m130188a().get("app_version"));
                            }
                        } else {
                            try {
                                if (EnumC32046gp.NormalClientConfigUpdate.f123192a.equalsIgnoreCase(c32062he.f123462d)) {
                                    C32061hd c32061hd = new C32061hd();
                                    C32073hp.m130447a(c32061hd, c32062he.m130194a());
                                    C32155ai.m130822a(C32154ah.m130805a(this.f121863a), c32061hd);
                                } else if (EnumC32046gp.CustomClientConfigUpdate.f123192a.equalsIgnoreCase(c32062he.f123462d)) {
                                    C32060hc c32060hc = new C32060hc();
                                    C32073hp.m130447a(c32060hc, c32062he.m130194a());
                                    C32155ai.m130821a(C32154ah.m130805a(this.f121863a), c32060hc);
                                } else if (EnumC32046gp.SyncInfoResult.f123192a.equalsIgnoreCase(c32062he.f123462d)) {
                                    C31865w.m128562a(this.f121863a, c32062he);
                                } else if (EnumC32046gp.ForceSync.f123192a.equalsIgnoreCase(c32062he.f123462d)) {
                                    AbstractC31818b.m128227a("receive force sync notification");
                                    C31865w.m128563a(this.f121863a, false);
                                } else if (EnumC32046gp.CancelPushMessage.f123192a.equals(c32062he.f123462d)) {
                                    AbstractC31818b.m128243e("resp-type:" + c32062he.f123462d + ", " + c32062he.m130187a());
                                    if (c32062he.m130188a() != null) {
                                        int i12 = -2;
                                        if (c32062he.m130188a().containsKey(AbstractC32160an.f124020Q)) {
                                            String str7 = c32062he.m130188a().get(AbstractC32160an.f124020Q);
                                            if (!TextUtils.isEmpty(str7)) {
                                                try {
                                                    i12 = Integer.parseInt(str7);
                                                } catch (NumberFormatException e11) {
                                                    e11.printStackTrace();
                                                }
                                            }
                                        }
                                        if (i12 >= -1) {
                                            MiPushClient.clearNotification(this.f121863a, i12);
                                        } else {
                                            String str8 = "";
                                            String str9 = "";
                                            if (c32062he.m130188a().containsKey(AbstractC32160an.f124018O)) {
                                                str8 = c32062he.m130188a().get(AbstractC32160an.f124018O);
                                            }
                                            if (c32062he.m130188a().containsKey(AbstractC32160an.f124019P)) {
                                                str9 = c32062he.m130188a().get(AbstractC32160an.f124019P);
                                            }
                                            MiPushClient.clearNotification(this.f121863a, str8, str9);
                                        }
                                    }
                                    m128491a(c32062he);
                                } else if (EnumC32046gp.HybridRegisterResult.f123192a.equals(c32062he.f123462d)) {
                                    try {
                                        C32064hg c32064hg2 = new C32064hg();
                                        C32073hp.m130447a(c32064hg2, c32062he.m130194a());
                                        MiPushClient4Hybrid.onReceiveRegisterResult(this.f121863a, c32064hg2);
                                    } catch (C32078hu e12) {
                                        AbstractC31818b.m128231a(e12);
                                    }
                                } else if (EnumC32046gp.HybridUnregisterResult.f123192a.equals(c32062he.f123462d)) {
                                    try {
                                        C32070hm c32070hm = new C32070hm();
                                        C32073hp.m130447a(c32070hm, c32062he.m130194a());
                                        MiPushClient4Hybrid.onReceiveUnregisterResult(this.f121863a, c32070hm);
                                    } catch (C32078hu e13) {
                                        AbstractC31818b.m128231a(e13);
                                    }
                                } else if (!EnumC32046gp.PushLogUpload.f123192a.equals(c32062he.f123462d)) {
                                    if (EnumC32046gp.DetectAppAlive.f123192a.equals(c32062he.f123462d)) {
                                        AbstractC31818b.m128236b("receive detect msg");
                                        m128498b(c32062he);
                                    } else if (C32187g.m130983a(c32062he)) {
                                        AbstractC31818b.m128236b("receive notification handle by cpra");
                                    }
                                }
                            } catch (C32078hu unused) {
                            }
                        }
                    }
                    return null;
                default:
                    return null;
            }
        } catch (C31854l e14) {
            AbstractC31818b.m128231a(e14);
            m128490a(c32059hb);
            C31969dt.m129410a(this.f121863a).m129418b(this.f121863a.getPackageName(), C31968ds.m129403a(i11), str, com.tencent.connect.common.Constants.VIA_ACT_TYPE_NINETEEN);
            C31852j.m128451c(this.f121863a, c32059hb, z11);
            return null;
        } catch (C32078hu e15) {
            AbstractC31818b.m128231a(e15);
            AbstractC31818b.m128241d("receive a message which action string is not valid. is the reg expired?");
            C31969dt.m129410a(this.f121863a).m129418b(this.f121863a.getPackageName(), C31968ds.m129403a(i11), str, "20");
            C31852j.m128451c(this.f121863a, c32059hb, z11);
            return null;
        }
    }

    /* renamed from: a */
    private void m128493a(String str, long j11, EnumC31846d enumC31846d) {
        EnumC31864v enumC31864vM128435a = C31849g.m128435a(enumC31846d);
        if (enumC31864vM128435a == null) {
            return;
        }
        if (j11 == 0) {
            synchronized (C31858p.class) {
                try {
                    if (C31858p.m128467a(this.f121863a).m128472a(str)) {
                        C31858p.m128467a(this.f121863a).m128474c(str);
                        if ("syncing".equals(C31858p.m128467a(this.f121863a).m128469a(enumC31864vM128435a))) {
                            C31858p.m128467a(this.f121863a).m128470a(enumC31864vM128435a, "synced");
                        }
                    }
                } finally {
                }
            }
            return;
        }
        if ("syncing".equals(C31858p.m128467a(this.f121863a).m128469a(enumC31864vM128435a))) {
            synchronized (C31858p.class) {
                try {
                    if (C31858p.m128467a(this.f121863a).m128472a(str)) {
                        if (C31858p.m128467a(this.f121863a).m128468a(str) < 10) {
                            C31858p.m128467a(this.f121863a).m128473b(str);
                            C31863u.m128507a(this.f121863a).m128547a(str, enumC31864vM128435a, enumC31846d, "retry");
                        } else {
                            C31858p.m128467a(this.f121863a).m128474c(str);
                        }
                    }
                } finally {
                }
            }
            return;
        }
        C31858p.m128467a(this.f121863a).m128474c(str);
    }

    /* renamed from: a */
    private void m128489a(C32053gw c32053gw) {
        String strM130064a = c32053gw.m130064a();
        AbstractC31818b.m128236b("receive ack " + strM130064a);
        Map<String, String> mapM130065a = c32053gw.m130065a();
        if (mapM130065a != null) {
            String str = mapM130065a.get("real_source");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            AbstractC31818b.m128236b("receive ack : messageId = " + strM130064a + "  realSource = " + str);
            C31909bn.m128813a(this.f121863a).m128824a(strM130064a, str, Boolean.valueOf(c32053gw.f123347a == 0));
        }
    }

    /* renamed from: a */
    public List<String> m128500a(TimeZone timeZone, TimeZone timeZone2, List<String> list) throws NumberFormatException {
        if (timeZone.equals(timeZone2)) {
            return list;
        }
        long rawOffset = ((timeZone.getRawOffset() - timeZone2.getRawOffset()) / 1000) / 60;
        long j11 = ((((Long.parseLong(list.get(0).split(Constants.COLON_SEPARATOR)[0]) * 60) + Long.parseLong(list.get(0).split(Constants.COLON_SEPARATOR)[1])) - rawOffset) + 1440) % 1440;
        long j12 = ((((Long.parseLong(list.get(1).split(Constants.COLON_SEPARATOR)[0]) * 60) + Long.parseLong(list.get(1).split(Constants.COLON_SEPARATOR)[1])) - rawOffset) + 1440) % 1440;
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j11 / 60), Long.valueOf(j11 % 60)));
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j12 / 60), Long.valueOf(j12 % 60)));
        return arrayList;
    }

    /* renamed from: a */
    private void m128487a() {
        SharedPreferences sharedPreferences = this.f121863a.getSharedPreferences("mipush_extra", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - sharedPreferences.getLong(Constants.SP_KEY_LAST_REINITIALIZE, 0L)) > 1800000) {
            MiPushClient.reInitialize(this.f121863a, EnumC32050gt.PackageUnregistered);
            sharedPreferences.edit().putLong(Constants.SP_KEY_LAST_REINITIALIZE, jCurrentTimeMillis).commit();
        }
    }

    /* renamed from: a */
    private void m128490a(C32059hb c32059hb) {
        AbstractC31818b.m128227a("receive a message but decrypt failed. report now.");
        C32062he c32062he = new C32062he(c32059hb.m130145a().f123263a, false);
        c32062he.m130199c(EnumC32046gp.DecryptMessageFail.f123192a);
        c32062he.m130195b(c32059hb.m130152a());
        c32062he.m130203d(c32059hb.f123428b);
        HashMap map = new HashMap();
        c32062he.f123457a = map;
        map.put("regid", MiPushClient.getRegId(this.f121863a));
        C31863u.m128507a(this.f121863a).m128541a((C31863u) c32062he, EnumC32036gf.Notification, false, (C32049gs) null);
    }

    /* renamed from: a */
    private void m128492a(C32066hi c32066hi, C32059hb c32059hb) {
        C32049gs c32049gsM130145a = c32059hb.m130145a();
        if (c32049gsM130145a != null) {
            c32049gsM130145a = C32167au.m130893a(c32049gsM130145a.m129973a());
        }
        C32052gv c32052gv = new C32052gv();
        c32052gv.m130034b(c32066hi.m130325b());
        c32052gv.m130028a(c32066hi.m130320a());
        c32052gv.m130027a(c32066hi.m130319a().m129942a());
        if (!TextUtils.isEmpty(c32066hi.m130327c())) {
            c32052gv.m130037c(c32066hi.m130327c());
        }
        if (!TextUtils.isEmpty(c32066hi.m130329d())) {
            c32052gv.m130040d(c32066hi.m130329d());
        }
        c32052gv.m130029a(C32073hp.m130444a(this.f121863a, c32059hb));
        C31863u.m128507a(this.f121863a).m128539a((C31863u) c32052gv, EnumC32036gf.AckMessage, c32049gsM130145a);
    }

    /* renamed from: a */
    private void m128491a(C32062he c32062he) {
        C32053gw c32053gw = new C32053gw();
        c32053gw.m130073c(EnumC32046gp.CancelPushMessageACK.f123192a);
        c32053gw.m130063a(c32062he.m130187a());
        c32053gw.m130062a(c32062he.m130181a());
        c32053gw.m130070b(c32062he.m130196b());
        c32053gw.m130077e(c32062he.m130204d());
        c32053gw.m130061a(0L);
        c32053gw.m130075d("success clear push message.");
        C31863u.m128507a(this.f121863a).m128545a(c32053gw, EnumC32036gf.Notification, false, true, null, false, this.f121863a.getPackageName(), C31844b.m128356a(this.f121863a).m128360a(), false);
    }

    /* renamed from: a */
    private static boolean m128494a(Context context, String str) {
        synchronized (f121861a) {
            try {
                C31844b.m128356a(context);
                SharedPreferences sharedPreferencesM128355a = C31844b.m128355a(context);
                if (f121862a == null) {
                    String[] strArrSplit = sharedPreferencesM128355a.getString("pref_msg_ids", "").split(",");
                    f121862a = new LinkedList();
                    for (String str2 : strArrSplit) {
                        f121862a.add(str2);
                    }
                }
                if (f121862a.contains(str)) {
                    return true;
                }
                f121862a.add(str);
                if (f121862a.size() > 25) {
                    f121862a.poll();
                }
                String strM128762a = C31897bb.m128762a(f121862a, ",");
                SharedPreferences.Editor editorEdit = sharedPreferencesM128355a.edit();
                editorEdit.putString("pref_msg_ids", strM128762a);
                C32103p.m130592a(editorEdit);
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m128488a(Context context, String str) {
        synchronized (f121861a) {
            f121862a.remove(str);
            C31844b.m128356a(context);
            SharedPreferences sharedPreferencesM128355a = C31844b.m128355a(context);
            String strM128762a = C31897bb.m128762a(f121862a, ",");
            SharedPreferences.Editor editorEdit = sharedPreferencesM128355a.edit();
            editorEdit.putString("pref_msg_ids", strM128762a);
            C32103p.m130592a(editorEdit);
        }
    }

    /* renamed from: a */
    public static Intent m128483a(Context context, String str, Map<String, String> map, int i11) {
        return C32211x.m131221b(context, str, map, i11);
    }

    /* renamed from: a */
    private boolean m128495a(C32059hb c32059hb) {
        Map<String, String> mapM129978a = c32059hb.m130145a() == null ? null : c32059hb.m130145a().m129978a();
        if (mapM129978a == null) {
            return false;
        }
        String str = mapM129978a.get(Constants.EXTRA_KEY_PUSH_SERVER_ACTION);
        return TextUtils.equals(str, Constants.EXTRA_VALUE_HYBRID_MESSAGE) || TextUtils.equals(str, Constants.EXTRA_VALUE_PLATFORM_MESSAGE);
    }
}
