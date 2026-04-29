package com.meizu.p344g0;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.platform.PlatformMessageSender;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.meizu.cloud.pushsdk.platform.message.RegisterStatus;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.meizu.p337d.C28907c;
import com.meizu.p340e0.C28921a;
import com.meizu.p342f0.C28927a;
import com.meizu.p364q0.C29010b;
import com.meizu.p365r.C29015c;
import com.meizu.p366s.C29018a;
import java.util.concurrent.ScheduledExecutorService;
import p502d2.C32377b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.g0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28936b extends AbstractC28937c<RegisterStatus> {
    public C28936b(Context context, C28927a c28927a, ScheduledExecutorService scheduledExecutorService) {
        this(context, null, null, c28927a, scheduledExecutorService);
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: j */
    public int mo115691j() {
        return 2;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public RegisterStatus mo115685c() {
        return null;
    }

    public C28936b(Context context, C28927a c28927a, ScheduledExecutorService scheduledExecutorService, boolean z11) {
        this(context, c28927a, scheduledExecutorService);
        this.f108895g = z11;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo115684b(RegisterStatus registerStatus) {
        PlatformMessageSender.m115513a(this.f108890b, !TextUtils.isEmpty(this.f108893e) ? this.f108893e : this.f108890b.getPackageName(), registerStatus);
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: d */
    public boolean mo115687d() {
        DebugLogger.m115483e("Strategy", "isBrandMeizu " + MzSystemUtils.isBrandMeizu(this.f108890b));
        return (TextUtils.isEmpty(this.f108891c) || TextUtils.isEmpty(this.f108892d)) ? false : true;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: h */
    public Intent mo115689h() {
        Intent intent = new Intent();
        intent.putExtra("app_id", this.f108891c);
        intent.putExtra(C32377b.f125354h, this.f108892d);
        intent.putExtra("strategy_package_name", this.f108890b.getPackageName());
        intent.putExtra("strategy_type", mo115691j());
        return intent;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public RegisterStatus mo115681a() {
        String str;
        RegisterStatus registerStatus = new RegisterStatus();
        registerStatus.setCode("20001");
        if (TextUtils.isEmpty(this.f108891c)) {
            str = "appId not empty";
        } else {
            if (!TextUtils.isEmpty(this.f108892d)) {
                return registerStatus;
            }
            str = "appKey not empty";
        }
        registerStatus.setMessage(str);
        return registerStatus;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public RegisterStatus mo115688e() {
        RegisterStatus registerStatus = new RegisterStatus();
        String strM116131g = C29010b.m116131g(this.f108890b, this.f108893e);
        int iM116133h = C29010b.m116133h(this.f108890b, this.f108893e);
        if (!m115694a(strM116131g, iM116133h)) {
            registerStatus.setCode(BasicPushStatus.SUCCESS_CODE);
            registerStatus.setMessage("already register PushId,don't register frequently");
            registerStatus.setPushId(strM116131g);
            registerStatus.setExpireTime((int) (iM116133h - (System.currentTimeMillis() / 1000)));
            return registerStatus;
        }
        C29010b.m116132g(this.f108890b, "", this.f108893e);
        String strM115554b = C28907c.m115554b(this.f108890b);
        String strM115553a = C28907c.m115553a(this.f108890b);
        if (TextUtils.isEmpty(strM115554b) && TextUtils.isEmpty(strM115553a)) {
            registerStatus.setCode("20000");
            registerStatus.setMessage("deviceId is empty");
            return registerStatus;
        }
        C29015c c29015cM115633a = this.f108894f.m115633a(this.f108891c, this.f108892d, strM115553a, strM115554b);
        if (c29015cM115633a.m116264c()) {
            RegisterStatus registerStatus2 = new RegisterStatus((String) c29015cM115633a.m116263b());
            DebugLogger.m115483e("Strategy", "registerStatus " + registerStatus2);
            if (!TextUtils.isEmpty(registerStatus2.getPushId())) {
                C29010b.m116132g(this.f108890b, registerStatus2.getPushId(), this.f108893e);
                C29010b.m116108a(this.f108890b, (int) ((System.currentTimeMillis() / 1000) + registerStatus2.getExpireTime()), this.f108893e);
            }
            return registerStatus2;
        }
        C29018a c29018aM116261a = c29015cM115633a.m116261a();
        if (c29018aM116261a.m116270c() != null) {
            DebugLogger.m115483e("Strategy", "status code=" + c29018aM116261a.m116268b() + " data=" + c29018aM116261a.m116270c());
        }
        registerStatus.setCode(String.valueOf(c29018aM116261a.m116268b()));
        registerStatus.setMessage(c29018aM116261a.m116265a());
        DebugLogger.m115483e("Strategy", "registerStatus " + registerStatus);
        return registerStatus;
    }

    public C28936b(Context context, String str, String str2, C28927a c28927a, ScheduledExecutorService scheduledExecutorService) {
        super(context, str, str2, c28927a, scheduledExecutorService);
    }

    /* renamed from: a */
    public boolean m115694a(String str, int i11) {
        String strM115553a = C28907c.m115553a(this.f108890b);
        boolean zM115692a = m115692a(strM115553a, str, i11);
        return zM115692a ? m115692a(strM115553a, C28921a.m115613a(str), i11) : zM115692a;
    }

    /* renamed from: a */
    private boolean m115692a(String str, String str2, int i11) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !str2.startsWith(str) || System.currentTimeMillis() / 1000 > ((long) i11);
    }
}
