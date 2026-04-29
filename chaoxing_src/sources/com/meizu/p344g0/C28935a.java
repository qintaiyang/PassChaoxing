package com.meizu.p344g0;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.meizu.p338d0.C28916b;
import com.meizu.p342f0.C28927a;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.g0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28935a extends AbstractC28937c {

    /* renamed from: i */
    private int[] f108886i;

    /* renamed from: j */
    private int f108887j;

    /* renamed from: k */
    private String f108888k;

    public C28935a(Context context, String str, String str2, C28927a c28927a, ScheduledExecutorService scheduledExecutorService) {
        super(context, str, str2, c28927a, scheduledExecutorService);
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: a */
    public BasicPushStatus mo115681a() {
        return null;
    }

    /* renamed from: b */
    public void m115683b(int i11) {
        this.f108887j = i11;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: c */
    public BasicPushStatus mo115685c() {
        return null;
    }

    /* renamed from: d */
    public void m115686d(String str) {
        this.f108888k = str;
    }

    public C28935a(Context context, ScheduledExecutorService scheduledExecutorService, boolean z11) {
        this(context, null, null, null, scheduledExecutorService);
        this.f108895g = z11;
    }

    /* renamed from: a */
    public void m115682a(int... iArr) {
        this.f108886i = iArr;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: b */
    public void mo115684b(BasicPushStatus basicPushStatus) {
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: d */
    public boolean mo115687d() {
        int[] iArr;
        int i11 = this.f108887j;
        return i11 == 0 || ((iArr = this.f108886i) != null && iArr.length > 0 && i11 == 1) || (i11 == 2 && !TextUtils.isEmpty(this.f108888k));
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: e */
    public BasicPushStatus mo115688e() {
        int i11 = this.f108887j;
        if (i11 == 0) {
            if (!MinSdkChecker.isSupportSetDrawableSmallIcon()) {
                DebugLogger.m115483e("Strategy", "android 6.0 blow so cancel all by context");
                C28916b.m115578a(this.f108890b);
            }
            C28916b.m115579a(this.f108890b, this.f108893e);
            return null;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                return null;
            }
            C28916b.m115581a(this.f108890b, this.f108893e, this.f108888k);
            return null;
        }
        int[] iArr = this.f108886i;
        if (iArr == null) {
            return null;
        }
        for (int i12 : iArr) {
            DebugLogger.m115483e("Strategy", "clear notifyId " + i12);
            C28916b.m115580a(this.f108890b, this.f108893e, i12);
        }
        return null;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: h */
    public Intent mo115689h() {
        Intent intent = new Intent();
        intent.putExtra("strategy_package_name", this.f108890b.getPackageName());
        intent.putExtra("strategy_type", mo115691j());
        intent.putExtra("strategy_child_type", this.f108887j);
        int i11 = this.f108887j;
        if (i11 == 2) {
            intent.putExtra("strategy_params", this.f108888k);
            return intent;
        }
        if (i11 == 1) {
            return null;
        }
        return intent;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: i */
    public Intent[] mo115690i() {
        int[] iArr = this.f108886i;
        if (iArr == null) {
            return null;
        }
        Intent[] intentArr = new Intent[iArr.length];
        for (int i11 = 0; i11 < this.f108886i.length; i11++) {
            DebugLogger.m115485i("Strategy", "send notifyId " + this.f108886i[i11] + " to PushManagerService");
            Intent intent = new Intent();
            intent.putExtra("strategy_package_name", this.f108890b.getPackageName());
            intent.putExtra("strategy_type", mo115691j());
            intent.putExtra("strategy_child_type", this.f108887j);
            intent.putExtra("strategy_params", "" + this.f108886i[i11]);
            intentArr[i11] = intent;
        }
        return intentArr;
    }

    @Override // com.meizu.p344g0.AbstractC28937c
    /* renamed from: j */
    public int mo115691j() {
        return 64;
    }
}
