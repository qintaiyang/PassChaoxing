package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.EnumC32041gk;
import com.xiaomi.push.service.C32154ah;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.mipush.sdk.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31847e implements AbstractPushManager {

    /* renamed from: a */
    private static volatile C31847e f121821a;

    /* renamed from: a */
    private Context f121822a;

    /* renamed from: a */
    private PushConfiguration f121823a;

    /* renamed from: a */
    private boolean f121825a = false;

    /* renamed from: a */
    private Map<EnumC31846d, AbstractPushManager> f121824a = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.mipush.sdk.e$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a */
        static final /* synthetic */ int[] f121827a;

        static {
            int[] iArr = new int[EnumC31846d.values().length];
            f121827a = iArr;
            try {
                iArr[EnumC31846d.ASSEMBLE_PUSH_HUAWEI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f121827a[EnumC31846d.ASSEMBLE_PUSH_FCM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f121827a[EnumC31846d.ASSEMBLE_PUSH_COS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f121827a[EnumC31846d.ASSEMBLE_PUSH_FTOS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0013, code lost:
    
        if (r3 != 4) goto L27;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m128407b(EnumC31846d enumC31846d) {
        int i11 = AnonymousClass2.f121827a[enumC31846d.ordinal()];
        boolean openCOSPush = false;
        if (i11 == 1) {
            PushConfiguration pushConfiguration = this.f121823a;
            if (pushConfiguration != null) {
                return pushConfiguration.getOpenHmsPush();
            }
        } else {
            if (i11 != 2) {
                if (i11 == 3) {
                    PushConfiguration pushConfiguration2 = this.f121823a;
                    if (pushConfiguration2 != null) {
                        openCOSPush = pushConfiguration2.getOpenCOSPush();
                    }
                }
                PushConfiguration pushConfiguration3 = this.f121823a;
                return pushConfiguration3 != null ? pushConfiguration3.getOpenFTOSPush() : openCOSPush;
            }
            PushConfiguration pushConfiguration4 = this.f121823a;
            if (pushConfiguration4 != null) {
                return pushConfiguration4.getOpenFCMPush();
            }
        }
        return false;
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void register() {
        AbstractC31818b.m128227a("ASSEMBLE_PUSH : assemble push register");
        if (this.f121824a.size() <= 0) {
            m128399a();
        }
        if (this.f121824a.size() > 0) {
            for (AbstractPushManager abstractPushManager : this.f121824a.values()) {
                if (abstractPushManager != null) {
                    abstractPushManager.register();
                }
            }
            C31848f.m128416a(this.f121822a);
        }
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void unregister() {
        AbstractC31818b.m128227a("ASSEMBLE_PUSH : assemble push unregister");
        for (AbstractPushManager abstractPushManager : this.f121824a.values()) {
            if (abstractPushManager != null) {
                abstractPushManager.unregister();
            }
        }
        this.f121824a.clear();
    }

    private C31847e(Context context) {
        this.f121822a = context.getApplicationContext();
    }

    /* renamed from: a */
    public static C31847e m128398a(Context context) {
        if (f121821a == null) {
            synchronized (C31847e.class) {
                try {
                    if (f121821a == null) {
                        f121821a = new C31847e(context);
                    }
                } finally {
                }
            }
        }
        return f121821a;
    }

    /* renamed from: a */
    public void m128403a(PushConfiguration pushConfiguration) {
        this.f121823a = pushConfiguration;
        this.f121825a = C32154ah.m130805a(this.f121822a).m130817a(EnumC32041gk.AggregatePushSwitch.m129895a(), true);
        if (this.f121823a.getOpenHmsPush() || this.f121823a.getOpenFCMPush() || this.f121823a.getOpenCOSPush() || this.f121823a.getOpenFTOSPush()) {
            C32154ah.m130805a(this.f121822a).m130814a(new C32154ah.a(101, "assemblePush") { // from class: com.xiaomi.mipush.sdk.e.1
                @Override // com.xiaomi.push.service.C32154ah.a
                public void onCallback() {
                    boolean zM130817a = C32154ah.m130805a(C31847e.this.f121822a).m130817a(EnumC32041gk.AggregatePushSwitch.m129895a(), true);
                    if (C31847e.this.f121825a != zM130817a) {
                        C31847e.this.f121825a = zM130817a;
                        C31848f.m128428b(C31847e.this.f121822a);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m128405a(EnumC31846d enumC31846d, AbstractPushManager abstractPushManager) {
        if (abstractPushManager != null) {
            if (this.f121824a.containsKey(enumC31846d)) {
                this.f121824a.remove(enumC31846d);
            }
            this.f121824a.put(enumC31846d, abstractPushManager);
        }
    }

    /* renamed from: a */
    public void m128404a(EnumC31846d enumC31846d) {
        this.f121824a.remove(enumC31846d);
    }

    /* renamed from: a */
    public boolean m128406a(EnumC31846d enumC31846d) {
        return this.f121824a.containsKey(enumC31846d);
    }

    /* renamed from: a */
    public AbstractPushManager m128402a(EnumC31846d enumC31846d) {
        return this.f121824a.get(enumC31846d);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a7  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m128399a() {
        AbstractPushManager abstractPushManagerM128402a;
        AbstractPushManager abstractPushManagerM128402a2;
        AbstractPushManager abstractPushManagerM128402a3;
        AbstractPushManager abstractPushManagerM128402a4;
        PushConfiguration pushConfiguration = this.f121823a;
        if (pushConfiguration != null) {
            if (pushConfiguration.getOpenHmsPush()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("ASSEMBLE_PUSH : ");
                sb2.append(" HW user switch : " + this.f121823a.getOpenHmsPush() + " HW online switch : " + C31848f.m128423a(this.f121822a, EnumC31846d.ASSEMBLE_PUSH_HUAWEI) + " HW isSupport : " + C31850h.m128440a(this.f121822a));
                AbstractC31818b.m128227a(sb2.toString());
            }
            if (this.f121823a.getOpenHmsPush()) {
                Context context = this.f121822a;
                EnumC31846d enumC31846d = EnumC31846d.ASSEMBLE_PUSH_HUAWEI;
                if (C31848f.m128423a(context, enumC31846d) && C31850h.m128440a(this.f121822a)) {
                    if (!m128406a(enumC31846d)) {
                        m128405a(enumC31846d, C31861s.m128481a(this.f121822a, enumC31846d));
                    }
                    AbstractC31818b.m128239c("hw manager add to list");
                } else {
                    EnumC31846d enumC31846d2 = EnumC31846d.ASSEMBLE_PUSH_HUAWEI;
                    if (m128406a(enumC31846d2) && (abstractPushManagerM128402a = m128402a(enumC31846d2)) != null) {
                        m128404a(enumC31846d2);
                        abstractPushManagerM128402a.unregister();
                    }
                }
            }
            if (this.f121823a.getOpenFCMPush()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("ASSEMBLE_PUSH : ");
                sb3.append(" FCM user switch : " + this.f121823a.getOpenFCMPush() + " FCM online switch : " + C31848f.m128423a(this.f121822a, EnumC31846d.ASSEMBLE_PUSH_FCM) + " FCM isSupport : " + C31850h.m128441b(this.f121822a));
                AbstractC31818b.m128227a(sb3.toString());
            }
            if (this.f121823a.getOpenFCMPush()) {
                Context context2 = this.f121822a;
                EnumC31846d enumC31846d3 = EnumC31846d.ASSEMBLE_PUSH_FCM;
                if (C31848f.m128423a(context2, enumC31846d3) && C31850h.m128441b(this.f121822a)) {
                    if (!m128406a(enumC31846d3)) {
                        m128405a(enumC31846d3, C31861s.m128481a(this.f121822a, enumC31846d3));
                    }
                    AbstractC31818b.m128239c("fcm manager add to list");
                } else {
                    EnumC31846d enumC31846d4 = EnumC31846d.ASSEMBLE_PUSH_FCM;
                    if (m128406a(enumC31846d4) && (abstractPushManagerM128402a2 = m128402a(enumC31846d4)) != null) {
                        m128404a(enumC31846d4);
                        abstractPushManagerM128402a2.unregister();
                    }
                }
            }
            if (this.f121823a.getOpenCOSPush()) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("ASSEMBLE_PUSH : ");
                sb4.append(" COS user switch : " + this.f121823a.getOpenCOSPush() + " COS online switch : " + C31848f.m128423a(this.f121822a, EnumC31846d.ASSEMBLE_PUSH_COS) + " COS isSupport : " + C31850h.m128442c(this.f121822a));
                AbstractC31818b.m128227a(sb4.toString());
            }
            if (this.f121823a.getOpenCOSPush()) {
                Context context3 = this.f121822a;
                EnumC31846d enumC31846d5 = EnumC31846d.ASSEMBLE_PUSH_COS;
                if (C31848f.m128423a(context3, enumC31846d5) && C31850h.m128442c(this.f121822a)) {
                    m128405a(enumC31846d5, C31861s.m128481a(this.f121822a, enumC31846d5));
                } else {
                    EnumC31846d enumC31846d6 = EnumC31846d.ASSEMBLE_PUSH_COS;
                    if (m128406a(enumC31846d6) && (abstractPushManagerM128402a3 = m128402a(enumC31846d6)) != null) {
                        m128404a(enumC31846d6);
                        abstractPushManagerM128402a3.unregister();
                    }
                }
            }
            if (this.f121823a.getOpenFTOSPush()) {
                Context context4 = this.f121822a;
                EnumC31846d enumC31846d7 = EnumC31846d.ASSEMBLE_PUSH_FTOS;
                if (C31848f.m128423a(context4, enumC31846d7) && C31850h.m128443d(this.f121822a)) {
                    m128405a(enumC31846d7, C31861s.m128481a(this.f121822a, enumC31846d7));
                    return;
                }
            }
            EnumC31846d enumC31846d8 = EnumC31846d.ASSEMBLE_PUSH_FTOS;
            if (!m128406a(enumC31846d8) || (abstractPushManagerM128402a4 = m128402a(enumC31846d8)) == null) {
                return;
            }
            m128404a(enumC31846d8);
            abstractPushManagerM128402a4.unregister();
        }
    }
}
