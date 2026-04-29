package com.meizu.p344g0;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.platform.PlatformMessageSender;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.meizu.cloud.pushsdk.platform.message.UnRegisterStatus;
import com.meizu.p337d.C28907c;
import com.meizu.p342f0.C28927a;
import com.meizu.p364q0.C29010b;
import com.meizu.p365r.C29015c;
import com.meizu.p366s.C29018a;
import java.util.concurrent.ScheduledExecutorService;
import p502d2.C32377b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.g0.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28941g extends AbstractC28937c<UnRegisterStatus> {
    public C28941g(Context context, C28927a c28927a, ScheduledExecutorService scheduledExecutorService) {
        this(context, null, null, c28927a, scheduledExecutorService);
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public UnRegisterStatus mo115685c() {
        return null;
    }

    public C28941g(Context context, C28927a c28927a, ScheduledExecutorService scheduledExecutorService, boolean z11) {
        this(context, c28927a, scheduledExecutorService);
        this.f108895g = z11;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo115684b(UnRegisterStatus unRegisterStatus) {
        PlatformMessageSender.m115516a(this.f108890b, !TextUtils.isEmpty(this.f108893e) ? this.f108893e : this.f108890b.getPackageName(), unRegisterStatus);
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: d */
    public boolean mo115687d() {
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
    /* renamed from: j */
    public int mo115691j() {
        return 32;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public UnRegisterStatus mo115681a() {
        String str;
        UnRegisterStatus unRegisterStatus = new UnRegisterStatus();
        unRegisterStatus.setCode("20001");
        if (TextUtils.isEmpty(this.f108891c)) {
            str = "appId not empty";
        } else {
            if (!TextUtils.isEmpty(this.f108892d)) {
                return unRegisterStatus;
            }
            str = "appKey not empty";
        }
        unRegisterStatus.setMessage(str);
        return unRegisterStatus;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public UnRegisterStatus mo115688e() {
        UnRegisterStatus unRegisterStatus = new UnRegisterStatus();
        if (TextUtils.isEmpty(C29010b.m116131g(this.f108890b, this.f108893e))) {
            unRegisterStatus.setCode(BasicPushStatus.SUCCESS_CODE);
            unRegisterStatus.setMessage("already unRegister PushId,don't unRegister frequently");
            unRegisterStatus.setIsUnRegisterSuccess(true);
            return unRegisterStatus;
        }
        String strM115554b = C28907c.m115554b(this.f108890b);
        String strM115553a = C28907c.m115553a(this.f108890b);
        if (TextUtils.isEmpty(strM115554b) && TextUtils.isEmpty(strM115553a)) {
            unRegisterStatus.setCode("20000");
            unRegisterStatus.setMessage("deviceId is empty");
            return unRegisterStatus;
        }
        C29015c c29015cM115640d = this.f108894f.m115640d(this.f108891c, this.f108892d, strM115553a, strM115554b);
        if (c29015cM115640d.m116264c()) {
            UnRegisterStatus unRegisterStatus2 = new UnRegisterStatus((String) c29015cM115640d.m116263b());
            DebugLogger.m115483e("Strategy", "network unRegisterStatus " + unRegisterStatus2);
            if (BasicPushStatus.SUCCESS_CODE.equals(unRegisterStatus2.getCode())) {
                C29010b.m116132g(this.f108890b, "", this.f108893e);
            }
            return unRegisterStatus2;
        }
        C29018a c29018aM116261a = c29015cM115640d.m116261a();
        if (c29018aM116261a.m116270c() != null) {
            DebugLogger.m115483e("Strategy", "status code=" + c29018aM116261a.m116268b() + " data=" + c29018aM116261a.m116270c());
        }
        unRegisterStatus.setCode(String.valueOf(c29018aM116261a.m116268b()));
        unRegisterStatus.setMessage(c29018aM116261a.m116265a());
        DebugLogger.m115483e("Strategy", "unRegisterStatus " + unRegisterStatus);
        return unRegisterStatus;
    }

    public C28941g(Context context, String str, String str2, C28927a c28927a, ScheduledExecutorService scheduledExecutorService) {
        super(context, str, str2, c28927a, scheduledExecutorService);
    }
}
