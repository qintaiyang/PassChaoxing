package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.content.DialogInterface;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroomfeitu.bean.PushParams;
import ga.C33328b;
import java.util.ArrayList;
import java.util.List;
import p20.C38875b;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class StudentShowActivity extends BaseActivity {

    /* renamed from: d */
    public static final String f57923d = "push_params";

    /* renamed from: e */
    public static final int f57924e = 16439;

    /* renamed from: f */
    public static final int f57925f = 1002;

    /* renamed from: g */
    public static final int f57926g = 1;

    /* renamed from: a */
    public int f57927a;

    /* renamed from: b */
    public Intent f57928b;

    /* renamed from: c */
    public PushParams f57929c;

    /* renamed from: W4 */
    private void m62663W4() {
        MediaProjectionManager mediaProjectionManager;
        if (this.f57927a == 0 && this.f57928b == null && (mediaProjectionManager = (MediaProjectionManager) getApplicationContext().getSystemService("media_projection")) != null) {
            startActivityForResult(mediaProjectionManager.createScreenCaptureIntent(), 1002);
        }
    }

    /* renamed from: X4 */
    private void m62664X4() {
        final ArrayList arrayList = new ArrayList(2);
        new C38876c(this).m158744r("android.permission.CAMERA", "android.permission.RECORD_AUDIO").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.y1
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                StudentShowActivity.m62661T4(this.f58391a, arrayList, (C38875b) obj);
            }
        });
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m62661T4(StudentShowActivity studentShowActivity, List list, C38875b c38875b) {
        studentShowActivity.getClass();
        list.add(Boolean.valueOf(c38875b.f141759b));
        if (list.size() == 2) {
            if (((Boolean) list.get(0)).booleanValue() && ((Boolean) list.get(1)).booleanValue()) {
                if (studentShowActivity.f57927a == 0 && studentShowActivity.f57928b == null) {
                    studentShowActivity.m62663W4();
                }
            } else {
                if ("android.permission.RECORD_AUDIO".equals(c38875b.f141758a)) {
                    C6518a.m23605j(studentShowActivity, C8207R.string.public_permission_record_audio).m23623s();
                }
                if ("android.permission.CAMERA".equals(c38875b.f141758a)) {
                    C6518a.m23605j(studentShowActivity, C8207R.string.public_permission_camera).m23623s();
                }
            }
            list.clear();
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m62662U4(StudentShowActivity studentShowActivity, DialogInterface dialogInterface, int i11) {
        studentShowActivity.getClass();
        studentShowActivity.startActivity(C33328b.m135102b(studentShowActivity));
    }

    /* renamed from: a5 */
    private void m62665a5() {
        if (C33328b.m135101a(this)) {
            C16233c2.m62796c(this).m62801h(this, this.f57928b, this.f57927a, this.f57929c);
        } else {
            new AlertDialog.Builder(this).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.z1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    StudentShowActivity.m62662U4(this.f58395a, dialogInterface, i11);
                }
            }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, (DialogInterface.OnClickListener) null).setCancelable(false).show();
        }
        finish();
    }

    private void init() {
        this.f57929c = (PushParams) getIntent().getParcelableExtra("push_params");
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1002) {
            if (resultCode == -1) {
                this.f57927a = resultCode;
                this.f57928b = data;
                m62665a5();
            } else {
                this.f57927a = -1;
                this.f57928b = null;
                finish();
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_launch_live);
        C8121c.m31110c(this).m31129n(false);
        init();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f57928b = null;
        this.f57927a = 0;
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m62664X4();
    }
}
