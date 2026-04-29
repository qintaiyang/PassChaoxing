package com.meizu.p344g0;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.platform.PlatformMessageSender;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;
import com.meizu.p342f0.C28927a;
import com.meizu.p364q0.C29010b;
import com.meizu.p365r.C29015c;
import com.meizu.p366s.C29018a;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import p502d2.C32377b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.g0.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28940f extends AbstractC28937c<PushSwitchStatus> {

    /* renamed from: i */
    private String f108905i;

    /* renamed from: j */
    private int f108906j;

    /* renamed from: k */
    private boolean f108907k;

    /* renamed from: l */
    private final Map<String, Boolean> f108908l;

    public C28940f(Context context, C28927a c28927a, ScheduledExecutorService scheduledExecutorService) {
        this(context, null, null, null, c28927a, scheduledExecutorService);
    }

    /* renamed from: b */
    public void m115737b(int i11) {
        this.f108906j = i11;
    }

    /* renamed from: d */
    public void m115740d(String str) {
        this.f108905i = str;
    }

    public C28940f(Context context, C28927a c28927a, ScheduledExecutorService scheduledExecutorService, boolean z11) {
        this(context, c28927a, scheduledExecutorService);
        this.f108895g = z11;
    }

    /* renamed from: a */
    private C29015c<String> m115727a(PushSwitchStatus pushSwitchStatus) {
        boolean zM115735s;
        boolean zM115736t;
        boolean zM115735s2;
        int i11 = this.f108906j;
        if (i11 != 0) {
            if (i11 == 1) {
                pushSwitchStatus.setMessage("SWITCH_THROUGH_MESSAGE");
                if (m115736t() != this.f108907k || m115734p()) {
                    m115728a(true);
                    m115731e(this.f108907k);
                    return this.f108894f.m115632a(this.f108891c, this.f108892d, this.f108905i, this.f108906j, this.f108907k);
                }
                zM115735s2 = m115735s();
            } else if (i11 == 2) {
                pushSwitchStatus.setMessage("CHECK_PUSH");
                if (!m115732n() || !m115733o() || m115734p()) {
                    m115728a(true);
                    return this.f108894f.m115631a(this.f108891c, this.f108892d, this.f108905i);
                }
                zM115735s = m115735s();
            } else {
                if (i11 != 3) {
                    return null;
                }
                pushSwitchStatus.setMessage("SWITCH_ALL");
                if (m115735s() != this.f108907k || m115736t() != this.f108907k || m115734p()) {
                    m115728a(true);
                    m115729c(this.f108907k);
                    return this.f108894f.m115635a(this.f108891c, this.f108892d, this.f108905i, this.f108907k);
                }
                zM115735s2 = this.f108907k;
            }
            pushSwitchStatus.setSwitchNotificationMessage(zM115735s2);
            zM115736t = this.f108907k;
            pushSwitchStatus.setSwitchThroughMessage(zM115736t);
            return null;
        }
        pushSwitchStatus.setMessage("SWITCH_NOTIFICATION");
        if (m115735s() != this.f108907k || m115734p()) {
            m115728a(true);
            m115730d(this.f108907k);
            return this.f108894f.m115632a(this.f108891c, this.f108892d, this.f108905i, this.f108906j, this.f108907k);
        }
        zM115735s = this.f108907k;
        pushSwitchStatus.setSwitchNotificationMessage(zM115735s);
        zM115736t = m115736t();
        pushSwitchStatus.setSwitchThroughMessage(zM115736t);
        return null;
    }

    /* renamed from: c */
    private void m115729c(boolean z11) {
        C29010b.m116115a(this.f108890b, !TextUtils.isEmpty(this.f108893e) ? this.f108893e : this.f108890b.getPackageName(), z11);
        C29010b.m116121b(this.f108890b, !TextUtils.isEmpty(this.f108893e) ? this.f108893e : this.f108890b.getPackageName(), z11);
    }

    /* renamed from: d */
    private void m115730d(boolean z11) {
        C29010b.m116115a(this.f108890b, !TextUtils.isEmpty(this.f108893e) ? this.f108893e : this.f108890b.getPackageName(), z11);
    }

    /* renamed from: e */
    private void m115731e(boolean z11) {
        C29010b.m116121b(this.f108890b, !TextUtils.isEmpty(this.f108893e) ? this.f108893e : this.f108890b.getPackageName(), z11);
    }

    /* renamed from: n */
    private boolean m115732n() {
        return C29010b.m116139k(this.f108890b, !TextUtils.isEmpty(this.f108893e) ? this.f108893e : this.f108890b.getPackageName());
    }

    /* renamed from: o */
    private boolean m115733o() {
        return C29010b.m116140l(this.f108890b, !TextUtils.isEmpty(this.f108893e) ? this.f108893e : this.f108890b.getPackageName());
    }

    /* renamed from: p */
    private boolean m115734p() {
        Boolean bool = this.f108908l.get(this.f108893e + "_" + this.f108906j);
        boolean z11 = bool == null || bool.booleanValue();
        DebugLogger.m115483e("Strategy", "isSyncPushStatus " + this.f108893e + " switch type->" + this.f108906j + " flag->" + z11);
        return z11;
    }

    /* renamed from: s */
    private boolean m115735s() {
        return C29010b.m116127e(this.f108890b, !TextUtils.isEmpty(this.f108893e) ? this.f108893e : this.f108890b.getPackageName());
    }

    /* renamed from: t */
    private boolean m115736t() {
        return C29010b.m116138j(this.f108890b, !TextUtils.isEmpty(this.f108893e) ? this.f108893e : this.f108890b.getPackageName());
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: h */
    public Intent mo115689h() {
        Intent intent = new Intent();
        intent.putExtra("app_id", this.f108891c);
        intent.putExtra(C32377b.f125354h, this.f108892d);
        intent.putExtra("strategy_package_name", this.f108890b.getPackageName());
        intent.putExtra(PushConstants.REGISTER_STATUS_PUSH_ID, this.f108905i);
        intent.putExtra("strategy_type", mo115691j());
        intent.putExtra("strategy_child_type", this.f108906j);
        intent.putExtra("strategy_params", this.f108907k ? "1" : "0");
        return intent;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: j */
    public int mo115691j() {
        return 16;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public PushSwitchStatus mo115681a() {
        String str;
        PushSwitchStatus pushSwitchStatus = new PushSwitchStatus();
        pushSwitchStatus.setCode("20001");
        if (TextUtils.isEmpty(this.f108891c)) {
            str = "appId not empty";
        } else if (TextUtils.isEmpty(this.f108892d)) {
            str = "appKey not empty";
        } else {
            if (!TextUtils.isEmpty(this.f108905i)) {
                return pushSwitchStatus;
            }
            str = "pushId not empty";
        }
        pushSwitchStatus.setMessage(str);
        return pushSwitchStatus;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public PushSwitchStatus mo115685c() {
        int i11 = this.f108906j;
        if (i11 == 0) {
            m115730d(this.f108907k);
            return null;
        }
        if (i11 == 1) {
            m115731e(this.f108907k);
            return null;
        }
        if (i11 != 2 && i11 != 3) {
            return null;
        }
        m115729c(this.f108907k);
        return null;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public PushSwitchStatus mo115688e() {
        PushSwitchStatus pushSwitchStatus = new PushSwitchStatus();
        pushSwitchStatus.setPushId(this.f108905i);
        pushSwitchStatus.setCode(BasicPushStatus.SUCCESS_CODE);
        C29015c<String> c29015cM115727a = m115727a(pushSwitchStatus);
        if (c29015cM115727a != null) {
            if (c29015cM115727a.m116264c()) {
                PushSwitchStatus pushSwitchStatus2 = new PushSwitchStatus(c29015cM115727a.m116263b());
                DebugLogger.m115483e("Strategy", "network pushSwitchStatus " + pushSwitchStatus2);
                if (BasicPushStatus.SUCCESS_CODE.equals(pushSwitchStatus.getCode())) {
                    m115728a(false);
                    DebugLogger.m115483e("Strategy", "update local switch preference");
                    pushSwitchStatus.setSwitchNotificationMessage(pushSwitchStatus2.isSwitchNotificationMessage());
                    pushSwitchStatus.setSwitchThroughMessage(pushSwitchStatus2.isSwitchThroughMessage());
                    m115730d(pushSwitchStatus2.isSwitchNotificationMessage());
                    m115731e(pushSwitchStatus2.isSwitchThroughMessage());
                }
            } else {
                C29018a c29018aM116261a = c29015cM115727a.m116261a();
                if (c29018aM116261a.m116270c() != null) {
                    DebugLogger.m115483e("Strategy", "status code=" + c29018aM116261a.m116268b() + " data=" + c29018aM116261a.m116270c());
                }
                pushSwitchStatus.setCode(String.valueOf(c29018aM116261a.m116268b()));
                pushSwitchStatus.setMessage(c29018aM116261a.m116265a());
                DebugLogger.m115483e("Strategy", "pushSwitchStatus " + pushSwitchStatus);
            }
        }
        DebugLogger.m115483e("Strategy", "enableRpc " + this.f108895g);
        return pushSwitchStatus;
    }

    public C28940f(Context context, String str, String str2, C28927a c28927a, ScheduledExecutorService scheduledExecutorService) {
        super(context, str, str2, c28927a, scheduledExecutorService);
        this.f108906j = 0;
        this.f108908l = new HashMap();
    }

    /* renamed from: a */
    private void m115728a(boolean z11) {
        this.f108908l.put(this.f108893e + "_" + this.f108906j, Boolean.valueOf(z11));
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo115684b(PushSwitchStatus pushSwitchStatus) {
        PlatformMessageSender.m115512a(this.f108890b, !TextUtils.isEmpty(this.f108893e) ? this.f108893e : this.f108890b.getPackageName(), pushSwitchStatus);
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: d */
    public boolean mo115687d() {
        return (TextUtils.isEmpty(this.f108891c) || TextUtils.isEmpty(this.f108892d) || TextUtils.isEmpty(this.f108905i)) ? false : true;
    }

    public C28940f(Context context, String str, String str2, String str3, C28927a c28927a, ScheduledExecutorService scheduledExecutorService) {
        this(context, str, str2, c28927a, scheduledExecutorService);
        this.f108905i = str3;
    }

    /* renamed from: b */
    public void m115739b(boolean z11) {
        this.f108907k = z11;
    }
}
