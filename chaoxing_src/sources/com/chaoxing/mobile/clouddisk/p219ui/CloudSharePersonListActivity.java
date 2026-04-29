package com.chaoxing.mobile.clouddisk.p219ui;

import ae.C0133a;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudUserAuthResponse;
import com.chaoxing.mobile.clouddisk.bean.SharePerson;
import com.chaoxing.mobile.clouddisk.bean.SharePersonListResponse;
import com.chaoxing.mobile.clouddisk.p219ui.SharePersonsAdapter;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment2;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2987b;
import p1063wv.C41243d;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudSharePersonListActivity extends BaseActivity {

    /* renamed from: w */
    public static final int f36063w = 153;

    /* renamed from: x */
    public static final int f36064x = 9;

    /* renamed from: y */
    public static final int f36065y = 20;

    /* renamed from: a */
    public CToolbar f36066a;

    /* renamed from: b */
    public SwipeRecyclerView f36067b;

    /* renamed from: c */
    public TextView f36068c;

    /* renamed from: d */
    public View f36069d;

    /* renamed from: e */
    public View f36070e;

    /* renamed from: f */
    public LoadMoreFooter f36071f;

    /* renamed from: i */
    public CloudDiskFile1 f36074i;

    /* renamed from: k */
    public SharePersonsAdapter f36076k;

    /* renamed from: l */
    public C21127j f36077l;

    /* renamed from: m */
    public int f36078m;

    /* renamed from: n */
    public MirrorConfig f36079n;

    /* renamed from: g */
    public int f36072g = 1;

    /* renamed from: h */
    public int f36073h = 0;

    /* renamed from: j */
    public List<ContactPersonInfo> f36075j = new ArrayList();

    /* renamed from: o */
    public CToolbar.InterfaceC8173c f36080o = new C10703n();

    /* renamed from: p */
    public SharePersonsAdapter.InterfaceC10724a f36081p = new C10704o();

    /* renamed from: q */
    public SwipeRecyclerView.InterfaceC32249g f36082q = new C10690a();

    /* renamed from: r */
    public InterfaceC37621c f36083r = new C10691b();

    /* renamed from: s */
    public InterfaceC37626h f36084s = new C10692c();

    /* renamed from: t */
    public InterfaceC37623e f36085t = new C10693d();

    /* renamed from: u */
    public Paint f36086u = new Paint();

    /* renamed from: v */
    public View.OnClickListener f36087v = new ViewOnClickListenerC10702m();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$a */
    public class C10690a implements SwipeRecyclerView.InterfaceC32249g {
        public C10690a() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            CloudSharePersonListActivity.this.f36071f.mo31684f();
            CloudSharePersonListActivity.this.m40797W5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$b */
    public class C10691b implements InterfaceC37621c {
        public C10691b() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            CloudSharePersonListActivity cloudSharePersonListActivity = CloudSharePersonListActivity.this;
            cloudSharePersonListActivity.m40835Z5((ContactPersonInfo) cloudSharePersonListActivity.f36075j.get(position));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$c */
    public class C10692c implements InterfaceC37626h {
        public C10692c() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) CloudSharePersonListActivity.this.f36075j.get(position);
            if (CloudSharePersonListActivity.this.f36078m == 0 || contactPersonInfo.getManager() == 2) {
                return;
            }
            if (CloudSharePersonListActivity.this.f36078m == 1) {
                if (contactPersonInfo.getManager() == 0) {
                    CloudSharePersonListActivity cloudSharePersonListActivity = CloudSharePersonListActivity.this;
                    swipeRightMenu.m154641a(cloudSharePersonListActivity.m40792J5(cloudSharePersonListActivity.getString(C25727R.string.common_delete), CloudSharePersonListActivity.this.getResources().getColor(C8207R.color.common_delete)));
                    return;
                }
                return;
            }
            if (CloudSharePersonListActivity.this.f36078m == 2) {
                if (contactPersonInfo.getManager() == 1) {
                    CloudSharePersonListActivity cloudSharePersonListActivity2 = CloudSharePersonListActivity.this;
                    swipeRightMenu.m154641a(cloudSharePersonListActivity2.m40792J5(cloudSharePersonListActivity2.getString(C8207R.string.cancel_manager), CloudSharePersonListActivity.this.getResources().getColor(C8207R.color.blue_3f9cfa)));
                } else {
                    CloudSharePersonListActivity cloudSharePersonListActivity3 = CloudSharePersonListActivity.this;
                    swipeRightMenu.m154641a(cloudSharePersonListActivity3.m40792J5(cloudSharePersonListActivity3.getString(C8207R.string.set_manager), CloudSharePersonListActivity.this.getResources().getColor(C8207R.color.blue_3f9cfa)));
                }
                CloudSharePersonListActivity cloudSharePersonListActivity4 = CloudSharePersonListActivity.this;
                swipeRightMenu.m154641a(cloudSharePersonListActivity4.m40792J5(cloudSharePersonListActivity4.getString(C25727R.string.common_delete), CloudSharePersonListActivity.this.getResources().getColor(C8207R.color.common_delete)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$d */
    public class C10693d implements InterfaceC37623e {
        public C10693d() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            if (CommonUtils.isFastClick()) {
                return;
            }
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) CloudSharePersonListActivity.this.f36075j.get(position);
            int iM154651c = menuBridge.m154651c();
            if (CloudSharePersonListActivity.this.f36078m != 2) {
                CloudSharePersonListActivity.this.m40837e6(contactPersonInfo);
            } else {
                int i11 = 1;
                if (iM154651c == 0) {
                    if (contactPersonInfo.getManager() == 1) {
                        i11 = 0;
                    }
                    contactPersonInfo.setManager(i11);
                    CloudSharePersonListActivity.this.m40836d6(contactPersonInfo);
                } else if (iM154651c == 1) {
                    CloudSharePersonListActivity.this.m40837e6(contactPersonInfo);
                }
            }
            menuBridge.m154649a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$e */
    public class C10694e implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f36092a;

        public C10694e(final ContactPersonInfo val$sharePerson) {
            this.f36092a = val$sharePerson;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudSharePersonListActivity.this.f36070e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudSharePersonListActivity.this.f36070e.setVisibility(8);
                if (apiResponse.f125855c != null) {
                    CloudSharePersonListActivity.this.m40838i6(this.f36092a);
                    C6518a.m23606k(CloudSharePersonListActivity.this, apiResponse.f125855c.getMsg()).m23623s();
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudSharePersonListActivity.this.f36070e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$f */
    public class C10695f implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f36094a;

        public C10695f(final ContactPersonInfo val$sharePerson) {
            this.f36094a = val$sharePerson;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                if (CloudSharePersonListActivity.this.f36072g == 1) {
                    CloudSharePersonListActivity.this.f36070e.setVisibility(0);
                    return;
                } else {
                    CloudSharePersonListActivity.this.f36070e.setVisibility(8);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                CloudSharePersonListActivity.this.f36070e.setVisibility(8);
                CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                if (cloudBaseResponse != null) {
                    CloudSharePersonListActivity.this.m40831T5(cloudBaseResponse, this.f36094a);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudSharePersonListActivity.this.f36070e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$g */
    public class C10696g extends AbstractC33340c<CloudBaseResponse> {
        public C10696g() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$h */
    public class C10697h implements Observer<C32518b<SharePersonListResponse>> {
        public C10697h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SharePersonListResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                if (CloudSharePersonListActivity.this.f36072g == 1) {
                    CloudSharePersonListActivity.this.f36070e.setVisibility(0);
                    return;
                } else {
                    CloudSharePersonListActivity.this.f36070e.setVisibility(8);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                CloudSharePersonListActivity.this.f36070e.setVisibility(8);
                SharePersonListResponse sharePersonListResponse = apiResponse.f125855c;
                if (sharePersonListResponse != null) {
                    CloudSharePersonListActivity.this.m40793R5(sharePersonListResponse);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudSharePersonListActivity.this.f36070e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$i */
    public class C10698i extends AbstractC33340c<SharePersonListResponse> {
        public C10698i() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public SharePersonListResponse mo879a(ResponseBody responseBody) throws IOException {
            return (SharePersonListResponse) C41243d.m166798a().m107935r(responseBody.string(), SharePersonListResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$j */
    public class C10699j implements Observer<C32518b<SharePersonListResponse>> {
        public C10699j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SharePersonListResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                if (CloudSharePersonListActivity.this.f36072g == 1) {
                    CloudSharePersonListActivity.this.f36070e.setVisibility(0);
                    return;
                } else {
                    CloudSharePersonListActivity.this.f36070e.setVisibility(8);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                CloudSharePersonListActivity.this.f36070e.setVisibility(8);
                SharePersonListResponse sharePersonListResponse = apiResponse.f125855c;
                if (sharePersonListResponse != null) {
                    CloudSharePersonListActivity.this.m40793R5(sharePersonListResponse);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudSharePersonListActivity.this.f36070e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$k */
    public class C10700k extends RecyclerView.OnScrollListener {
        public C10700k() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            CloudSharePersonListActivity.this.m40799Y5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$l */
    public class C10701l extends AbstractC33340c<SharePersonListResponse> {
        public C10701l() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public SharePersonListResponse mo879a(ResponseBody responseBody) throws IOException {
            return (SharePersonListResponse) C41243d.m166798a().m107935r(responseBody.string(), SharePersonListResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$m */
    public class ViewOnClickListenerC10702m implements View.OnClickListener {
        public ViewOnClickListenerC10702m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.reload_view) {
                CloudSharePersonListActivity.this.m40805c6();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$n */
    public class C10703n implements CToolbar.InterfaceC8173c {
        public C10703n() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == CloudSharePersonListActivity.this.f36066a.getLeftAction()) {
                CloudSharePersonListActivity.this.onBackPressed();
            } else if (actionView == CloudSharePersonListActivity.this.f36066a.getRightAction()) {
                CloudSharePersonListActivity.this.m40791F5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$o */
    public class C10704o implements SharePersonsAdapter.InterfaceC10724a {
        public C10704o() {
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.SharePersonsAdapter.InterfaceC10724a
        /* renamed from: a */
        public void mo40846a(ContactPersonInfo person) {
            CloudSharePersonListActivity.this.m40790E5(person.getPuid(), false);
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.SharePersonsAdapter.InterfaceC10724a
        /* renamed from: b */
        public void mo40847b(ContactPersonInfo person) {
            CloudSharePersonListActivity.this.m40790E5(person.getPuid(), true);
        }

        @Override // com.chaoxing.mobile.clouddisk.p219ui.SharePersonsAdapter.InterfaceC10724a
        /* renamed from: c */
        public UserFlower mo40848c(ContactPersonInfo person) {
            return CloudSharePersonListActivity.this.m40830P5(person);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$p */
    public class C10705p implements Observer<C32518b<CloudUserAuthResponse>> {
        public C10705p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudUserAuthResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudSharePersonListActivity.this.f36070e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudSharePersonListActivity.this.f36070e.setVisibility(8);
                CloudUserAuthResponse cloudUserAuthResponse = apiResponse.f125855c;
                if (cloudUserAuthResponse != null) {
                    CloudUserAuthResponse.Data data = cloudUserAuthResponse.getData();
                    if (data != null) {
                        CloudSharePersonListActivity.this.f36078m = data.getRole();
                    }
                    CloudSharePersonListActivity.this.m40803b6();
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudSharePersonListActivity.this.f36070e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$q */
    public class C10706q extends AbstractC33340c<CloudUserAuthResponse> {
        public C10706q() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudUserAuthResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudUserAuthResponse) C0133a.m637b(responseBody.string(), CloudUserAuthResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$r */
    public class DialogInterfaceOnClickListenerC10707r implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f36107a;

        public DialogInterfaceOnClickListenerC10707r(final CustomerDialog val$cd) {
            this.f36107a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f36107a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$s */
    public class DialogInterfaceOnClickListenerC10708s implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f36109a;

        public DialogInterfaceOnClickListenerC10708s(final ContactPersonInfo val$person) {
            this.f36109a = val$person;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CloudSharePersonListActivity.this.m40825H5(this.f36109a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$t */
    public class C10709t implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f36111a;

        public C10709t(final ArrayList val$tempPersons) {
            this.f36111a = val$tempPersons;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudSharePersonListActivity.this.f36070e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudSharePersonListActivity.this.f36070e.setVisibility(8);
                CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                if (cloudBaseResponse != null && cloudBaseResponse.getResult()) {
                    CloudSharePersonListActivity.m40788A5(CloudSharePersonListActivity.this, this.f36111a.size());
                    CloudSharePersonListActivity.this.f36075j.addAll(this.f36111a);
                    CloudSharePersonListActivity.this.f36076k.notifyDataSetChanged();
                    CloudSharePersonListActivity.this.m40801a6();
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudSharePersonListActivity.this.f36070e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudSharePersonListActivity$u */
    public class C10710u implements C21127j.b {
        public C10710u() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            CloudSharePersonListActivity.this.f36076k.notifyDataSetChanged();
        }
    }

    /* renamed from: A5 */
    public static /* synthetic */ int m40788A5(CloudSharePersonListActivity cloudSharePersonListActivity, int i11) {
        int i12 = cloudSharePersonListActivity.f36073h + i11;
        cloudSharePersonListActivity.f36073h = i12;
        return i12;
    }

    /* renamed from: C5 */
    private void m40789C5() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f36071f = loadMoreFooter;
        this.f36067b.m131409b(loadMoreFooter);
        this.f36067b.setLoadMoreView(this.f36071f);
        this.f36067b.setAutoLoadMore(true);
        this.f36071f.mo31679a(this.f36082q);
        this.f36067b.setLoadMoreListener(this.f36082q);
        this.f36071f.m31681c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E5 */
    public void m40790E5(String puid, boolean remove) {
        ValidateFriendActivity.m100023s5(this, 153, puid, remove);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J5 */
    public C37627i m40792J5(String menu, int backgroundColor) {
        this.f36086u.setTextSize(C6514d.m23595d(this, 16.0f));
        return new C37627i(this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f36086u.measureText(menu)) + C6514d.m23592a(this, 24.0f))).m154666o(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W5 */
    public void m40797W5() {
        int i11 = this.f36072g;
        CloudDiskFile1 cloudDiskFile1 = this.f36074i;
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36079n.getFid(), this.f36079n.getIsMirror(), this.f36079n.getMirrorConfig())).m135176k(new C10698i()).m135168c(C2987b.m4497r(this.f36079n.getFid(), this.f36079n.getIsMirror(), this.f36079n.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140530R0(AccountManager.m97946E().m97969F().getPuid(), (cloudDiskFile1 == null || cloudDiskFile1.getShareInfo() == null || this.f36074i.getShareInfo().getRw() == null) ? "" : this.f36074i.getShareInfo().getRw().getShareid(), i11, 20, 1).observe(this, new C10697h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y5 */
    public void m40799Y5() {
        if (this.f36071f.m31680b() || this.f36071f.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f36067b.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int footerCount = this.f36067b.getFooterCount();
        if ((this.f36067b.getAdapter().getItemCount() - footerCount) - this.f36067b.getHeaderCount() <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition <= 1) {
            this.f36071f.m31681c();
        } else {
            this.f36071f.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a6 */
    public void m40801a6() {
        if (this.f36075j.isEmpty()) {
            this.f36068c.setVisibility(0);
        } else {
            this.f36068c.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b6 */
    public void m40803b6() {
        if (this.f36078m == 0) {
            this.f36066a.getRightAction().setVisibility(8);
        } else {
            this.f36066a.getRightAction().setActionIcon(this.f36066a.getIconPlus());
            this.f36066a.getRightAction().setVisibility(0);
        }
    }

    /* renamed from: g6 */
    private List<ContactPersonInfo> m40809g6(List<SharePerson> list) {
        ArrayList arrayList = new ArrayList();
        for (SharePerson sharePerson : list) {
            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
            contactPersonInfo.setName(sharePerson.getUserInfo().getRealname());
            contactPersonInfo.setPic(sharePerson.getUserInfo().getPhoto());
            contactPersonInfo.setPuid(sharePerson.getUserInfo().getPuid());
            contactPersonInfo.setManager(sharePerson.getRole());
            arrayList.add(contactPersonInfo);
        }
        return arrayList;
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f36066a = cToolbar;
        cToolbar.getTitleView().setText(C8207R.string.share_person_list);
        this.f36066a.setOnActionClickListener(this.f36080o);
        this.f36068c = (TextView) findViewById(C8207R.id.tv_empty_tip);
        this.f36069d = findViewById(C8207R.id.reload_view);
        this.f36070e = findViewById(C8207R.id.loading_view);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_person);
        this.f36067b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        m40789C5();
        this.f36067b.setSwipeMenuCreator(this.f36084s);
        this.f36067b.setOnItemMenuClickListener(this.f36085t);
        this.f36067b.setOnItemClickListener(this.f36083r);
        SharePersonsAdapter sharePersonsAdapter = new SharePersonsAdapter(this, this.f36075j, 0);
        this.f36076k = sharePersonsAdapter;
        sharePersonsAdapter.m40903n(this.f36081p);
        this.f36067b.setAdapter(this.f36076k);
        this.f36067b.addOnScrollListener(new C10700k());
        m40803b6();
    }

    /* renamed from: G5 */
    public final void m40824G5(ArrayList<ContactPersonInfo> tempPersons) {
        CloudDiskFile1 cloudDiskFile1 = this.f36074i;
        if (cloudDiskFile1 == null || cloudDiskFile1.getShareInfo() == null) {
            return;
        }
        if (this.f36073h > 1000) {
            C6518a.m23606k(this, "共享成员数量不能超过1000人").m23623s();
        } else {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36079n.getFid(), this.f36079n.getIsMirror(), this.f36079n.getMirrorConfig())).m135168c(C2987b.m4497r(this.f36079n.getFid(), this.f36079n.getIsMirror(), this.f36079n.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140563f0(AccountManager.m97946E().m97969F().getPuid(), this.f36074i.getShareInfo().getShareid(), m40828L5(tempPersons)).observe(this, new C10709t(tempPersons));
        }
    }

    /* renamed from: H5 */
    public final void m40825H5(ContactPersonInfo sharePerson) {
        CloudDiskFile1 cloudDiskFile1 = this.f36074i;
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36079n.getFid(), this.f36079n.getIsMirror(), this.f36079n.getMirrorConfig())).m135176k(new C10696g()).m135168c(C2987b.m4497r(this.f36079n.getFid(), this.f36079n.getIsMirror(), this.f36079n.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140594p1(AccountManager.m97946E().m97969F().getPuid(), (cloudDiskFile1 == null || cloudDiskFile1.getShareInfo() == null || this.f36074i.getShareInfo().getRw() == null) ? "" : this.f36074i.getShareInfo().getRw().getShareid(), sharePerson.getPuid()).observe(this, new C10695f(sharePerson));
    }

    /* renamed from: I5 */
    public final String m40826I5(List<SharePerson> list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (i11 == list.size() - 1) {
                sb2.append(list.get(i11).getPuid() + "");
            } else {
                sb2.append(list.get(i11).getPuid() + ",");
            }
        }
        return sb2.toString();
    }

    /* renamed from: K5 */
    public final Object m40827K5(ContactPersonInfo contactPersonInfo) {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "update");
            jSONObject.put("userId", contactPersonInfo.getPuid());
            jSONObject.put("roleVal", contactPersonInfo.getManager());
            jSONArray.put(jSONObject);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONArray.toString();
    }

    /* renamed from: L5 */
    public final String m40828L5(ArrayList<ContactPersonInfo> tempPersons) {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<ContactPersonInfo> it = tempPersons.iterator();
            while (it.hasNext()) {
                ContactPersonInfo next = it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("userId", next.getPuid());
                jSONObject.put("roleVal", next.getManager());
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONArray.toString();
    }

    /* renamed from: O5 */
    public final List<String> m40829O5() {
        ArrayList arrayList = new ArrayList();
        Iterator<ContactPersonInfo> it = this.f36075j.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getPuid());
        }
        return arrayList;
    }

    /* renamed from: P5 */
    public final UserFlower m40830P5(ContactPersonInfo member) {
        if (this.f36077l == null) {
            return null;
        }
        return this.f36077l.m83497d(member.getPuid());
    }

    /* renamed from: U5 */
    public void m40832U5() {
        if (this.f36077l == null) {
            C21127j c21127j = new C21127j(this, getSupportLoaderManager());
            this.f36077l = c21127j;
            c21127j.m83501h(new C10710u());
        }
        ArrayList arrayList = new ArrayList();
        if (this.f36075j != null) {
            arrayList.addAll(m40829O5());
        }
    }

    /* renamed from: X5 */
    public final void m40834X5() {
        CloudDiskFile1 cloudDiskFile1 = this.f36074i;
        if (cloudDiskFile1 == null || cloudDiskFile1.getShareInfo() == null) {
            return;
        }
        ((InterfaceC35306b) C32535s.m132429a().m135176k(new C10706q()).m135166a(new C35308d(this.f36079n.getFid(), this.f36079n.getIsMirror(), this.f36079n.getMirrorConfig())).m135168c(C2987b.m4497r(this.f36079n.getFid(), this.f36079n.getIsMirror(), this.f36079n.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140588n1(AccountManager.m97946E().m97969F().getPuid(), this.f36074i.getShareInfo().getShareid()).observe(this, new C10705p());
    }

    /* renamed from: d6 */
    public final void m40836d6(ContactPersonInfo sharePerson) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("resid", this.f36074i.getResid());
        map.put("shareid", this.f36074i.getShareInfo().getShareid());
        map.put("puidRoleArray", m40827K5(sharePerson));
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36079n.getFid(), this.f36079n.getIsMirror(), this.f36079n.getMirrorConfig())).m135168c(C2987b.m4497r(this.f36079n.getFid(), this.f36079n.getIsMirror(), this.f36079n.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140582l1(map).observe(this, new C10694e(sharePerson));
    }

    /* renamed from: e6 */
    public final void m40837e6(final ContactPersonInfo person) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getString(C8207R.string.share_info_delte_memeber));
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC10707r(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_delete), new DialogInterfaceOnClickListenerC10708s(person));
        customerDialog.show();
    }

    /* renamed from: i6 */
    public final void m40838i6(ContactPersonInfo contactPersonInfo) {
        Iterator<ContactPersonInfo> it = this.f36075j.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ContactPersonInfo next = it.next();
            if (Objects.equals(contactPersonInfo.getPuid(), next.getPuid())) {
                next.setManager(contactPersonInfo.getManager());
                break;
            }
        }
        this.f36076k.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F5 */
    public void m40791F5() {
        Bundle extras = getIntent().getExtras();
        extras.putInt(C10883e.f36847c, C10883e.f36889x);
        extras.putString("from", "addGroupMember");
        extras.putInt(C10883e.f36843a, C10883e.f36863k);
        extras.putInt("newTeamDept", 2);
        extras.putInt("fromNote", 6);
        extras.putBoolean("showDeptList", true);
        extras.putString("pageTitle", "共享给");
        extras.putBoolean("showSearchHeader", true);
        extras.putBoolean("choiceModel", true);
        extras.putBoolean("onlyChoicePerson", true);
        C38006a.m156581c((ArrayList) this.f36075j);
        C8107h.m31049d(this, AllContactNewFragment2.class, extras, 9, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R5 */
    public void m40793R5(SharePersonListResponse result) {
        if (result.getResult()) {
            List<SharePerson> data = result.getData();
            List<ContactPersonInfo> listM40809g6 = m40809g6(data);
            this.f36073h = result.getTotalCount();
            if (this.f36072g == 1) {
                this.f36075j.clear();
            }
            if (data.size() < 20) {
                this.f36067b.m131417o(false, false);
                this.f36071f.mo31685g(false, false);
            } else {
                this.f36072g++;
                this.f36067b.m131417o(false, true);
                this.f36071f.mo31685g(false, true);
            }
            this.f36075j.addAll(listM40809g6);
            m40832U5();
            this.f36076k.notifyDataSetChanged();
            m40801a6();
            return;
        }
        C6518a.m23606k(this, result.getMsg()).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c6 */
    public void m40805c6() {
        m40797W5();
    }

    /* renamed from: T5 */
    public final void m40831T5(CloudBaseResponse data, ContactPersonInfo sharePerson) {
        if (data.getResult()) {
            Iterator<ContactPersonInfo> it = this.f36075j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (C26117w.m106852d(sharePerson.getPuid(), it.next().getPuid())) {
                    it.remove();
                    break;
                }
            }
            this.f36073h--;
            this.f36076k.notifyDataSetChanged();
        }
        m40801a6();
    }

    /* renamed from: V5 */
    public final void m40833V5(List<SharePerson> list) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f36079n.getFid(), this.f36079n.getIsMirror(), this.f36079n.getMirrorConfig())).m135176k(new C10701l()).m135168c("https://learn.chaoxing.com/").m160426g(InterfaceC35306b.class)).m140541X(m40826I5(list)).observe(this, new C10699j());
    }

    /* renamed from: Z5 */
    public final void m40835Z5(ContactPersonInfo sharePerson) {
        startActivity(C24702w.m101054a(this, sharePerson.getPuid()));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 153) {
            if (resultCode == -1) {
                this.f36076k.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 9 && resultCode == -1) {
            ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
            if (arrayList.isEmpty()) {
                ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
                for (ContactPersonInfo contactPersonInfo : this.f36075j) {
                    Iterator<ContactPersonInfo> it = arrayListM156580b.iterator();
                    while (it.hasNext()) {
                        if (Objects.equals(contactPersonInfo.getPuid(), it.next().getPuid())) {
                            it.remove();
                        }
                    }
                }
                arrayList.clear();
                arrayList.addAll(arrayListM156580b);
                m40824G5(arrayList);
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_cloud_share_person_list);
        this.f36074i = (CloudDiskFile1) getIntent().getParcelableExtra("folder");
        MirrorConfig mirrorConfig = (MirrorConfig) getIntent().getParcelableExtra("mirrorConfig");
        this.f36079n = mirrorConfig;
        if (mirrorConfig == null) {
            this.f36079n = new MirrorConfig(AccountManager.m97946E().m97969F().getFid(), 0, "");
        }
        this.f36078m = getIntent().getIntExtra("role", 0);
        if (this.f36074i == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        if (Objects.equals(AccountManager.m97946E().m97969F().getPuid(), this.f36074i.getPuid())) {
            this.f36078m = 2;
        }
        initView();
        SwipeRecyclerView.InterfaceC32249g interfaceC32249g = this.f36082q;
        if (interfaceC32249g != null) {
            interfaceC32249g.mo26576b();
        }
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
}
