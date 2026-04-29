package com.chaoxing.mobile.office;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public abstract class PunchBaseActivity extends BaseActivity {
    /* renamed from: T4 */
    public abstract int mo78003T4();

    /* renamed from: U4 */
    public abstract void mo78004U4();

    /* renamed from: W4 */
    public abstract void mo78005W4();

    /* renamed from: X4 */
    public abstract void mo78006X4(Bundle savedInstanceState);

    public abstract void initData();

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C8121c.m31110c(this).m31129n(true);
        setContentView(mo78003T4());
        mo78006X4(savedInstanceState);
    }
}
