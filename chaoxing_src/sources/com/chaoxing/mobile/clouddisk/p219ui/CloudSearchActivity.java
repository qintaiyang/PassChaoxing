package com.chaoxing.mobile.clouddisk.p219ui;

import ae.C0133a;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.data.DataSelector;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchActivity;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudFolderShareResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.clouddisk.bean.FolderShare;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.ResponseBody;
import p047bk.C2987b;
import p1063wv.C41243d;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudSearchActivity extends BaseSearchActivity {

    /* renamed from: q */
    public CloudListHubFragment f36051q;

    /* renamed from: r */
    public int f36052r;

    /* renamed from: s */
    public int f36053s;

    /* renamed from: t */
    public int f36054t;

    /* renamed from: u */
    public DataSelector<Object> f36055u;

    /* renamed from: v */
    public MirrorConfig f36056v;

    /* renamed from: w */
    public View.OnClickListener f36057w = new ViewOnClickListenerC10687c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSearchActivity$a */
    public class C10685a implements Observer<DataSelector<Object>> {
        public C10685a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable DataSelector<Object> selector) {
            CloudSearchActivity.this.m40783x5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSearchActivity$b */
    public class C10686b implements DataSelector.InterfaceC8157b {
        public C10686b() {
        }

        @Override // com.chaoxing.library.data.DataSelector.InterfaceC8157b
        /* renamed from: a */
        public void mo31286a() {
            CloudSearchActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSearchActivity$c */
    public class ViewOnClickListenerC10687c implements View.OnClickListener {
        public ViewOnClickListenerC10687c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.equals(CloudSearchActivity.this.f26996g)) {
                List listM31277j = CloudSearchActivity.this.f36055u.m31277j();
                if (listM31277j.isEmpty()) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : listM31277j) {
                    if (obj instanceof CloudDiskFile1) {
                        CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) obj;
                        if (!cloudDiskFile1.isIsfile()) {
                            arrayList.add(cloudDiskFile1);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    CloudSearchActivity.this.m40784y5(listM31277j);
                } else {
                    CloudSearchActivity.this.m40782w5(arrayList);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSearchActivity$d */
    public class C10688d implements Observer<C32518b<CloudFolderShareResponse>> {
        public C10688d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudFolderShareResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudFolderShareResponse cloudFolderShareResponse = apiResponse.f125855c;
                    if (cloudFolderShareResponse != null && cloudFolderShareResponse.getResult()) {
                        FolderShare data = apiResponse.f125855c.getData();
                        if (CloudSearchActivity.this.f36053s == 1) {
                            List listM31277j = CloudSearchActivity.this.f36055u.m31277j();
                            for (Object obj : listM31277j) {
                                if (obj instanceof CloudDiskFile1) {
                                    CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) obj;
                                    if (!cloudDiskFile1.isIsfile()) {
                                        cloudDiskFile1.setShareInfo(data);
                                    }
                                }
                            }
                            CloudSearchActivity.this.m40784y5(listM31277j);
                            return;
                        }
                        return;
                    }
                    C6518a.m23606k(CloudSearchActivity.this, apiResponse.f125855c.getMsg()).m23623s();
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSearchActivity$e */
    public class C10689e extends AbstractC33340c<CloudFolderShareResponse> {
        public C10689e() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudFolderShareResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudFolderShareResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudFolderShareResponse.class);
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: e5 */
    public Fragment mo26016e5() {
        if (this.f36051q == null) {
            Bundle extras = getIntent().getExtras();
            extras.putInt("comeFrom", CloudFragment.f35799k1);
            this.f36051q = CloudListHubFragment.m40739s9(extras);
        }
        return this.f36051q;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: g5 */
    public void mo26017g5(String keyword) {
        CloudListHubFragment cloudListHubFragment = this.f36051q;
        if (cloudListHubFragment == null || !cloudListHubFragment.isAdded()) {
            return;
        }
        this.f36051q.m40740N8(keyword);
    }

    /* renamed from: v5 */
    public final String m40781v5(List<CloudDiskFile1> list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            CloudDiskFile1 cloudDiskFile1 = list.get(i11);
            if (!cloudDiskFile1.isIsfile()) {
                if (i11 == list.size() - 1) {
                    sb2.append(cloudDiskFile1.getResid() + "");
                } else {
                    sb2.append(cloudDiskFile1.getResid() + ",");
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: x5 */
    public void m40783x5() {
        if (this.f36053s == 0) {
            this.f26996g.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.icon_group_add, 0, 0, 0);
            this.f26996g.setVisibility(8);
            this.f26996g.setOnClickListener(this.f36057w);
            return;
        }
        this.f26996g.setVisibility(0);
        if (this.f36051q == null || this.f36055u.m31276i() <= 0) {
            this.f26996g.setText(C7649b.f24733I);
            this.f26996g.setTextColor(getResources().getColor(C8207R.color.normal_gray));
        } else {
            this.f26996g.setText("确定(" + this.f36055u.m31276i() + ")");
            this.f26996g.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
        }
        this.f26996g.setOnClickListener(this.f36057w);
    }

    /* renamed from: y5 */
    public final void m40784y5(List<Object> lists) {
        new ArrayList().addAll(lists);
        List<Object> listM31277j = this.f36055u.m31277j();
        ArrayList arrayList = new ArrayList();
        if (this.f36055u.m31278k() instanceof CloudSelectRules) {
            if (((CloudSelectRules) this.f36055u.m31278k()).getNeedOriginalData() == 1) {
                arrayList.addAll(listM31277j);
            } else {
                for (Object obj : listM31277j) {
                    if (obj instanceof CloudDiskFile1) {
                        CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) obj;
                        if (C10355f0.m39491l0(cloudDiskFile1)) {
                            arrayList.add((Resource) C0133a.m637b(cloudDiskFile1.getExtinfo(), Resource.class));
                        } else {
                            arrayList.add(obj);
                        }
                    } else if (obj instanceof Resource) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        this.f36055u.m31274f();
        this.f36055u.m31271c(arrayList, null);
        DataSelector.m31246M(this.f36055u);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        m31673i5(false);
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f36053s = extras.getInt("editMode", 0);
            this.f36052r = extras.getInt("comeFrom", 0);
            this.f36054t = extras.getInt(CloudFragment.f35806r1, CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal());
            MirrorConfig mirrorConfig = (MirrorConfig) extras.getParcelable("mirrorConfig");
            this.f36056v = mirrorConfig;
            if (mirrorConfig == null) {
                this.f36056v = new MirrorConfig(AccountManager.m97946E().m97969F().getFid(), 0, "");
            }
        }
        if (this.f36053s == 1 && this.f36052r == 20497) {
            this.f26996g.setVisibility(0);
            DataSelector<Object> dataSelectorM31252l = DataSelector.m31252l(getIntent(), Object.class);
            this.f36055u = dataSelectorM31252l;
            DataSelector.m31256q(dataSelectorM31252l, this, new C10685a());
            DataSelector.m31255p(this, this.f36055u, new C10686b());
        } else {
            this.f26996g.setVisibility(8);
        }
        m40783x5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: w5 */
    public final void m40782w5(List<CloudDiskFile1> list) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36056v.getFid(), this.f36056v.getIsMirror(), this.f36056v.getMirrorConfig())).m135176k(new C10689e()).m135168c(C2987b.m4497r(this.f36056v.getFid(), this.f36056v.getIsMirror(), this.f36056v.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140557d0(AccountManager.m97946E().m97969F().getPuid(), m40781v5(list), "SHARE_APP", "VT_FOREVER", "USER_PAN").observe(this, new C10688d());
    }
}
