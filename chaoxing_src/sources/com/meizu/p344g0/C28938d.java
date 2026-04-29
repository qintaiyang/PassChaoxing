package com.meizu.p344g0;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.platform.PlatformMessageSender;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.meizu.cloud.pushsdk.platform.message.SubAliasStatus;
import com.meizu.p342f0.C28927a;
import com.meizu.p364q0.C29010b;
import com.meizu.p365r.C29015c;
import com.meizu.p366s.C29018a;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import p502d2.C32377b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.g0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28938d extends AbstractC28937c<SubAliasStatus> {

    /* renamed from: i */
    private String f108898i;

    /* renamed from: j */
    private int f108899j;

    /* renamed from: k */
    private String f108900k;

    /* renamed from: l */
    private final Map<String, Boolean> f108901l;

    public C28938d(Context context, C28927a c28927a, ScheduledExecutorService scheduledExecutorService) {
        this(context, null, null, null, c28927a, scheduledExecutorService);
    }

    /* renamed from: b */
    public void m115714b(int i11) {
        this.f108899j = i11;
    }

    /* renamed from: d */
    public void m115715d(String str) {
        this.f108900k = str;
    }

    public C28938d(Context context, C28927a c28927a, ScheduledExecutorService scheduledExecutorService, boolean z11) {
        this(context, c28927a, scheduledExecutorService);
        this.f108895g = z11;
    }

    /* renamed from: n */
    private boolean m115711n() {
        Boolean bool = this.f108901l.get(this.f108893e + "_" + this.f108899j);
        return bool == null || bool.booleanValue();
    }

    /* renamed from: o */
    private String m115712o() {
        return C29010b.m116107a(this.f108890b, !TextUtils.isEmpty(this.f108893e) ? this.f108893e : this.f108890b.getPackageName());
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo115684b(SubAliasStatus subAliasStatus) {
        PlatformMessageSender.m115514a(this.f108890b, !TextUtils.isEmpty(this.f108893e) ? this.f108893e : this.f108890b.getPackageName(), subAliasStatus);
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: d */
    public boolean mo115687d() {
        return (TextUtils.isEmpty(this.f108891c) || TextUtils.isEmpty(this.f108892d) || TextUtils.isEmpty(this.f108898i)) ? false : true;
    }

    /* renamed from: e */
    public void m115716e(String str) {
        this.f108898i = str;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: h */
    public Intent mo115689h() {
        if (this.f108899j == 2) {
            return null;
        }
        Intent intent = new Intent();
        intent.putExtra("app_id", this.f108891c);
        intent.putExtra(C32377b.f125354h, this.f108892d);
        intent.putExtra("strategy_package_name", this.f108890b.getPackageName());
        intent.putExtra(PushConstants.REGISTER_STATUS_PUSH_ID, this.f108898i);
        intent.putExtra("strategy_type", mo115691j());
        intent.putExtra("strategy_child_type", this.f108899j);
        intent.putExtra("strategy_params", this.f108900k);
        return intent;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: j */
    public int mo115691j() {
        return 8;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public SubAliasStatus mo115681a() {
        String str;
        SubAliasStatus subAliasStatus = new SubAliasStatus();
        subAliasStatus.setCode("20001");
        if (TextUtils.isEmpty(this.f108891c)) {
            str = "appId not empty";
        } else if (TextUtils.isEmpty(this.f108892d)) {
            str = "appKey not empty";
        } else {
            if (!TextUtils.isEmpty(this.f108898i)) {
                return subAliasStatus;
            }
            str = "pushId not empty";
        }
        subAliasStatus.setMessage(str);
        return subAliasStatus;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public SubAliasStatus mo115685c() {
        if (this.f108899j != 2) {
            return null;
        }
        SubAliasStatus subAliasStatus = new SubAliasStatus();
        subAliasStatus.setCode(BasicPushStatus.SUCCESS_CODE);
        subAliasStatus.setPushId(this.f108898i);
        subAliasStatus.setAlias(m115712o());
        subAliasStatus.setMessage("check alias success");
        return subAliasStatus;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SubAliasStatus mo115688e() {
        C29015c c29015cM115637b;
        SubAliasStatus subAliasStatus = new SubAliasStatus();
        subAliasStatus.setPushId(this.f108898i);
        String str = "";
        subAliasStatus.setMessage("");
        int i11 = this.f108899j;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    subAliasStatus.setAlias(m115712o());
                    subAliasStatus.setCode(BasicPushStatus.SUCCESS_CODE);
                }
            } else {
                if (!TextUtils.isEmpty(m115712o()) || m115711n()) {
                    m115710a(true);
                    c29015cM115637b = this.f108894f.m115641e(this.f108891c, this.f108892d, this.f108898i, this.f108900k);
                    if (c29015cM115637b != null) {
                        if (c29015cM115637b.m116264c()) {
                            SubAliasStatus subAliasStatus2 = new SubAliasStatus((String) c29015cM115637b.m116263b());
                            DebugLogger.m115483e("Strategy", "network subAliasStatus " + subAliasStatus2);
                            if (BasicPushStatus.SUCCESS_CODE.equals(subAliasStatus2.getCode())) {
                                m115710a(false);
                            }
                            return subAliasStatus2;
                        }
                        C29018a c29018aM116261a = c29015cM115637b.m116261a();
                        if (c29018aM116261a.m116270c() != null) {
                            DebugLogger.m115483e("Strategy", "status code=" + c29018aM116261a.m116268b() + " data=" + c29018aM116261a.m116270c());
                        }
                        subAliasStatus.setCode(String.valueOf(c29018aM116261a.m116268b()));
                        subAliasStatus.setMessage(c29018aM116261a.m116265a());
                        DebugLogger.m115483e("Strategy", "subAliasStatus " + subAliasStatus);
                    }
                    return subAliasStatus;
                }
                subAliasStatus.setCode(BasicPushStatus.SUCCESS_CODE);
                subAliasStatus.setAlias(str);
            }
        } else {
            if (!this.f108900k.equals(m115712o()) || m115711n()) {
                m115710a(true);
                c29015cM115637b = this.f108894f.m115637b(this.f108891c, this.f108892d, this.f108898i, this.f108900k);
                if (c29015cM115637b != null) {
                }
                return subAliasStatus;
            }
            subAliasStatus.setCode(BasicPushStatus.SUCCESS_CODE);
            str = this.f108900k;
            subAliasStatus.setAlias(str);
        }
        c29015cM115637b = null;
        if (c29015cM115637b != null) {
        }
        return subAliasStatus;
    }

    public C28938d(Context context, String str, String str2, C28927a c28927a, ScheduledExecutorService scheduledExecutorService) {
        super(context, str, str2, c28927a, scheduledExecutorService);
        this.f108901l = new HashMap();
    }

    /* renamed from: a */
    private void m115710a(boolean z11) {
        this.f108901l.put(this.f108893e + "_" + this.f108899j, Boolean.valueOf(z11));
    }

    public C28938d(Context context, String str, String str2, String str3, C28927a c28927a, ScheduledExecutorService scheduledExecutorService) {
        this(context, str, str2, c28927a, scheduledExecutorService);
        this.f108898i = str3;
    }
}
