package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NetworkSettingActivity extends BaseActivity {
    /* renamed from: W4 */
    private void m62642W4() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24878u(C8207R.string.common_dialog_title);
        customerDialog.m24883z(C8207R.string.ic_network_tip);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.pcenter_contents_cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.q1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                NetworkSettingActivity.m62640T4(this.f58337a, dialogInterface, i11);
            }
        });
        customerDialog.m24867L(C8207R.string.course_teacher_student_setting, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.r1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                NetworkSettingActivity.m62641U4(this.f58340a, dialogInterface, i11);
            }
        });
        customerDialog.show();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m62640T4(NetworkSettingActivity networkSettingActivity, DialogInterface dialogInterface, int i11) {
        networkSettingActivity.getClass();
        dialogInterface.dismiss();
        networkSettingActivity.finish();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m62641U4(NetworkSettingActivity networkSettingActivity, DialogInterface dialogInterface, int i11) {
        networkSettingActivity.getClass();
        dialogInterface.dismiss();
        networkSettingActivity.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
        networkSettingActivity.finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_screen_network_error);
        m62642W4();
    }
}
