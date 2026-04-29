package com.meizu.p344g0;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.platform.PlatformMessageSender;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus;
import com.meizu.p342f0.C28927a;
import com.meizu.p365r.C29015c;
import com.meizu.p366s.C29018a;
import java.util.concurrent.ScheduledExecutorService;
import p502d2.C32377b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.g0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28939e extends AbstractC28937c<SubTagsStatus> {

    /* renamed from: i */
    private String f108902i;

    /* renamed from: j */
    private int f108903j;

    /* renamed from: k */
    private String f108904k;

    public C28939e(Context context, C28927a c28927a, ScheduledExecutorService scheduledExecutorService) {
        this(context, null, null, null, c28927a, scheduledExecutorService);
    }

    /* renamed from: b */
    public void m115721b(int i11) {
        this.f108903j = i11;
    }

    /* renamed from: d */
    public void m115722d(String str) {
        this.f108902i = str;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: j */
    public int mo115691j() {
        return 4;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public SubTagsStatus mo115685c() {
        return null;
    }

    public C28939e(Context context, C28927a c28927a, ScheduledExecutorService scheduledExecutorService, boolean z11) {
        this(context, c28927a, scheduledExecutorService);
        this.f108895g = z11;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo115684b(SubTagsStatus subTagsStatus) {
        PlatformMessageSender.m115515a(this.f108890b, !TextUtils.isEmpty(this.f108893e) ? this.f108893e : this.f108890b.getPackageName(), subTagsStatus);
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: d */
    public boolean mo115687d() {
        return (TextUtils.isEmpty(this.f108891c) || TextUtils.isEmpty(this.f108892d) || TextUtils.isEmpty(this.f108902i)) ? false : true;
    }

    /* renamed from: e */
    public void m115723e(String str) {
        this.f108904k = str;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: h */
    public Intent mo115689h() {
        Intent intent = new Intent();
        intent.putExtra("app_id", this.f108891c);
        intent.putExtra(C32377b.f125354h, this.f108892d);
        intent.putExtra("strategy_package_name", this.f108890b.getPackageName());
        intent.putExtra(PushConstants.REGISTER_STATUS_PUSH_ID, this.f108902i);
        intent.putExtra("strategy_type", mo115691j());
        intent.putExtra("strategy_child_type", this.f108903j);
        intent.putExtra("strategy_params", this.f108904k);
        return intent;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public SubTagsStatus mo115681a() {
        String str;
        SubTagsStatus subTagsStatus = new SubTagsStatus();
        subTagsStatus.setCode("20001");
        if (TextUtils.isEmpty(this.f108891c)) {
            str = "appId not empty";
        } else if (TextUtils.isEmpty(this.f108892d)) {
            str = "appKey not empty";
        } else {
            if (!TextUtils.isEmpty(this.f108902i)) {
                return subTagsStatus;
            }
            str = "pushId not empty";
        }
        subTagsStatus.setMessage(str);
        return subTagsStatus;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public SubTagsStatus mo115688e() {
        StringBuilder sb2;
        String str;
        SubTagsStatus subTagsStatus = new SubTagsStatus();
        int i11 = this.f108903j;
        C29015c c29015cM115636b = i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? null : this.f108894f.m115636b(this.f108891c, this.f108892d, this.f108902i) : this.f108894f.m115638c(this.f108891c, this.f108892d, this.f108902i) : this.f108894f.m115642f(this.f108891c, this.f108892d, this.f108902i, this.f108904k) : this.f108894f.m115639c(this.f108891c, this.f108892d, this.f108902i, this.f108904k);
        if (c29015cM115636b == null) {
            DebugLogger.m115483e("Strategy", "network anResponse is null");
            return null;
        }
        if (c29015cM115636b.m116264c()) {
            subTagsStatus = new SubTagsStatus((String) c29015cM115636b.m116263b());
            sb2 = new StringBuilder();
            str = "network subTagsStatus ";
        } else {
            C29018a c29018aM116261a = c29015cM115636b.m116261a();
            if (c29018aM116261a.m116270c() != null) {
                DebugLogger.m115483e("Strategy", "status code=" + c29018aM116261a.m116268b() + " data=" + c29018aM116261a.m116270c());
            }
            subTagsStatus.setCode(String.valueOf(c29018aM116261a.m116268b()));
            subTagsStatus.setMessage(c29018aM116261a.m116265a());
            sb2 = new StringBuilder();
            str = "subTagsStatus ";
        }
        sb2.append(str);
        sb2.append(subTagsStatus);
        DebugLogger.m115483e("Strategy", sb2.toString());
        return subTagsStatus;
    }

    public C28939e(Context context, String str, String str2, C28927a c28927a, ScheduledExecutorService scheduledExecutorService) {
        super(context, str, str2, c28927a, scheduledExecutorService);
        this.f108903j = 3;
    }

    public C28939e(Context context, String str, String str2, String str3, C28927a c28927a, ScheduledExecutorService scheduledExecutorService) {
        this(context, str, str2, c28927a, scheduledExecutorService);
        this.f108902i = str3;
    }
}
