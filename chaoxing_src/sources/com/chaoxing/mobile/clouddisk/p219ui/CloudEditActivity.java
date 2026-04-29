package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10382r;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudCreateFolderResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudCreateShareResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.SharePerson;
import com.chaoxing.mobile.clouddisk.bean.SharePersonListResponse;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.clouddisk.view.CloudCreateFolderHeader;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment2;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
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
public class CloudEditActivity extends BaseActivity {

    /* renamed from: A */
    public static final int f35623A = 1;

    /* renamed from: B */
    public static final int f35624B = 38805;

    /* renamed from: C */
    public static final int f35625C = 38806;

    /* renamed from: D */
    public static final int f35626D = 38807;

    /* renamed from: E */
    public static final int f35627E = 20;

    /* renamed from: z */
    public static final int f35628z = 0;

    /* renamed from: a */
    public CToolbar f35629a;

    /* renamed from: b */
    public CloudCreateFolderHeader f35630b;

    /* renamed from: c */
    public SwipeRecyclerView f35631c;

    /* renamed from: d */
    public InputMethodManager f35632d;

    /* renamed from: e */
    public View f35633e;

    /* renamed from: f */
    public int f35634f;

    /* renamed from: g */
    public CloudDiskFile1 f35635g;

    /* renamed from: h */
    public CloudDiskFile1 f35636h;

    /* renamed from: j */
    public SharePersonsAdapter f35638j;

    /* renamed from: o */
    public String f35643o;

    /* renamed from: p */
    public LoadMoreFooter f35644p;

    /* renamed from: s */
    public MirrorConfig f35647s;

    /* renamed from: i */
    public int f35637i = CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal();

    /* renamed from: k */
    public List<ContactPersonInfo> f35639k = new ArrayList();

    /* renamed from: l */
    public List<ContactPersonInfo> f35640l = new ArrayList();

    /* renamed from: m */
    public int f35641m = f35624B;

    /* renamed from: n */
    public int f35642n = f35624B;

    /* renamed from: q */
    public int f35645q = 1;

    /* renamed from: r */
    public int f35646r = 0;

    /* renamed from: t */
    public SwipeRecyclerView.InterfaceC32249g f35648t = new C10556k();

    /* renamed from: u */
    public CToolbar.InterfaceC8173c f35649u = new C10568w();

    /* renamed from: v */
    public InterfaceC37623e f35650v = new C10569x();

    /* renamed from: w */
    public InterfaceC37626h f35651w = new C10570y();

    /* renamed from: x */
    public Paint f35652x = new Paint();

    /* renamed from: y */
    public CloudCreateFolderHeader.InterfaceC10822c f35653y = new C10571z();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$a */
    public class C10544a implements Observer<C32518b<CloudCreateFolderResponse>> {
        public C10544a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudCreateFolderResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudEditActivity.this.f35633e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
                CloudEditActivity.this.m40257P5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$a0 */
    public class C10545a0 implements Observer<C32518b<CloudCreateFolderResponse>> {
        public C10545a0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudCreateFolderResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudEditActivity.this.f35633e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
                CloudEditActivity.this.m40257P5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$b */
    public class C10546b extends AbstractC33340c<CloudCreateFolderResponse> {
        public C10546b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudCreateFolderResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudCreateFolderResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudCreateFolderResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$b0 */
    public class C10547b0 extends AbstractC33340c<CloudCreateFolderResponse> {
        public C10547b0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudCreateFolderResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudCreateFolderResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudCreateFolderResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$c */
    public class C10548c implements Observer<C32518b<CloudCreateFolderResponse>> {
        public C10548c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudCreateFolderResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudEditActivity.this.f35633e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
                CloudEditActivity.this.m40257P5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$d */
    public class C10549d extends AbstractC33340c<CloudCreateFolderResponse> {
        public C10549d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudCreateFolderResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudCreateFolderResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudCreateFolderResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$e */
    public class C10550e implements Observer<C32518b<CloudCreateFolderResponse>> {
        public C10550e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudCreateFolderResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudEditActivity.this.f35633e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
                CloudEditActivity.this.m40259T5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$f */
    public class C10551f extends AbstractC33340c<CloudCreateFolderResponse> {
        public C10551f() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudCreateFolderResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudCreateFolderResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudCreateFolderResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$g */
    public class C10552g implements Observer<C32518b<CloudCreateFolderResponse>> {
        public C10552g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudCreateFolderResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudEditActivity.this.f35633e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
                CloudEditActivity.this.m40259T5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$h */
    public class C10553h extends AbstractC33340c<CloudCreateFolderResponse> {
        public C10553h() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudCreateFolderResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudCreateFolderResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudCreateFolderResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$i */
    public class C10554i implements Observer<C32518b<CloudCreateFolderResponse>> {
        public C10554i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudCreateFolderResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudEditActivity.this.f35633e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
                CloudEditActivity.this.m40259T5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$j */
    public class C10555j extends AbstractC33340c<CloudCreateFolderResponse> {
        public C10555j() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudCreateFolderResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudCreateFolderResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudCreateFolderResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$k */
    public class C10556k implements SwipeRecyclerView.InterfaceC32249g {
        public C10556k() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            CloudEditActivity.this.f35644p.mo31684f();
            CloudEditActivity.this.m40264a6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$l */
    public class C10557l implements Observer<C32518b<CloudCreateFolderResponse>> {
        public C10557l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudCreateFolderResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudEditActivity.this.f35633e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
                CloudEditActivity.this.m40257P5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$m */
    public class C10558m extends AbstractC33340c<CloudCreateFolderResponse> {
        public C10558m() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudCreateFolderResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudCreateFolderResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudCreateFolderResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$n */
    public class C10559n implements Observer<C32518b<CloudCreateFolderResponse>> {

        /* renamed from: a */
        public final /* synthetic */ String f35669a;

        public C10559n(final String val$finalName) {
            this.f35669a = val$finalName;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudCreateFolderResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudEditActivity.this.f35633e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
                CloudEditActivity.this.m40261V5(apiResponse.f125855c, this.f35669a);
            } else if (apiResponse.m132373d()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$o */
    public class C10560o extends AbstractC33340c<CloudCreateFolderResponse> {
        public C10560o() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudCreateFolderResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudCreateFolderResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudCreateFolderResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$p */
    public class C10561p implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35672a;

        public C10561p(final CloudDiskFile1 val$cloudDiskFile) {
            this.f35672a = val$cloudDiskFile;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudEditActivity.this.f35633e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
                CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                if (cloudBaseResponse != null && cloudBaseResponse.getResult()) {
                    CloudEditActivity.this.m40263X5(this.f35672a);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$q */
    public class C10562q extends AbstractC33340c<CloudBaseResponse> {
        public C10562q() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$r */
    public class C10563r implements Observer<C32518b<CloudCreateShareResponse>> {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35675a;

        public C10563r(final CloudDiskFile1 val$cloudDiskFile) {
            this.f35675a = val$cloudDiskFile;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudCreateShareResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudEditActivity.this.f35633e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
                CloudCreateShareResponse cloudCreateShareResponse = apiResponse.f125855c;
                if (cloudCreateShareResponse != null && cloudCreateShareResponse.getResult()) {
                    CloudEditActivity.this.m40258R5(this.f35675a, apiResponse.f125855c);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$s */
    public class C10564s extends AbstractC33340c<CloudCreateShareResponse> {
        public C10564s() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudCreateShareResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudCreateShareResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudCreateShareResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$t */
    public class C10565t implements Observer<C32518b<CloudBaseResponse>> {
        public C10565t() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudEditActivity.this.f35633e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
                CloudBaseResponse cloudBaseResponse = apiResponse.f125855c;
                if (cloudBaseResponse != null) {
                    if (cloudBaseResponse.getResult()) {
                        CloudEditActivity.this.m40260U5();
                        return;
                    } else {
                        C6518a.m23606k(CloudEditActivity.this, "添加共享人失败，请重试").m23623s();
                        return;
                    }
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$u */
    public class C10566u implements Observer<C32518b<SharePersonListResponse>> {
        public C10566u() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SharePersonListResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                if (CloudEditActivity.this.f35645q == 1) {
                    CloudEditActivity.this.f35633e.setVisibility(0);
                    return;
                } else {
                    CloudEditActivity.this.f35633e.setVisibility(8);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
                SharePersonListResponse sharePersonListResponse = apiResponse.f125855c;
                if (sharePersonListResponse != null) {
                    CloudEditActivity.this.m40262W5(sharePersonListResponse);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudEditActivity.this.f35633e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$v */
    public class C10567v extends AbstractC33340c<SharePersonListResponse> {
        public C10567v() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public SharePersonListResponse mo879a(ResponseBody responseBody) throws IOException {
            return (SharePersonListResponse) C41243d.m166798a().m107935r(responseBody.string(), SharePersonListResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$w */
    public class C10568w implements CToolbar.InterfaceC8173c {
        public C10568w() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == CloudEditActivity.this.f35629a.getLeftAction()) {
                CloudEditActivity.this.m40224Y5();
                CloudEditActivity.this.onBackPressed();
            } else if (actionView == CloudEditActivity.this.f35629a.getRightAction()) {
                CloudEditActivity.this.m40236k6();
                MobclickAgent.onEvent(CloudEditActivity.this, "createFolder");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$x */
    public class C10569x implements InterfaceC37623e {
        public C10569x() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            if (CommonUtils.isFastClick()) {
                return;
            }
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) CloudEditActivity.this.f35639k.get(position);
            int iM154651c = menuBridge.m154651c();
            int i11 = 1;
            if (iM154651c == 0) {
                if (contactPersonInfo.getManager() == 1) {
                    i11 = 0;
                }
                contactPersonInfo.setManager(i11);
                if (contactPersonInfo.getType() == 10) {
                    contactPersonInfo.setCata(10);
                } else if (contactPersonInfo.getType() == 11) {
                    contactPersonInfo.setCata(11);
                }
                CloudEditActivity.this.m40271m6(contactPersonInfo);
            } else if (iM154651c == 1) {
                if (contactPersonInfo.getType() == 10) {
                    contactPersonInfo.setCata(12);
                    CloudEditActivity.this.m40271m6(contactPersonInfo);
                }
                CloudEditActivity.this.f35639k.remove(contactPersonInfo);
                CloudEditActivity.m40222W4(CloudEditActivity.this, 1);
            }
            menuBridge.m154649a();
            CloudEditActivity.this.f35638j.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$y */
    public class C10570y implements InterfaceC37626h {
        public C10570y() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) CloudEditActivity.this.f35639k.get(position);
            if (Objects.equals(contactPersonInfo.getPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                return;
            }
            if (contactPersonInfo.getManager() == 1) {
                CloudEditActivity cloudEditActivity = CloudEditActivity.this;
                swipeRightMenu.m154641a(cloudEditActivity.m40219K5(cloudEditActivity.getString(C8207R.string.cancel_manager), CloudEditActivity.this.getResources().getColor(C8207R.color.blue_3f9cfa)));
            } else {
                CloudEditActivity cloudEditActivity2 = CloudEditActivity.this;
                swipeRightMenu.m154641a(cloudEditActivity2.m40219K5(cloudEditActivity2.getString(C8207R.string.set_manager), CloudEditActivity.this.getResources().getColor(C8207R.color.blue_3f9cfa)));
            }
            CloudEditActivity cloudEditActivity3 = CloudEditActivity.this;
            swipeRightMenu.m154641a(cloudEditActivity3.m40219K5(cloudEditActivity3.getString(C25727R.string.common_delete), CloudEditActivity.this.getResources().getColor(C8207R.color.common_delete)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudEditActivity$z */
    public class C10571z implements CloudCreateFolderHeader.InterfaceC10822c {
        public C10571z() {
        }

        @Override // com.chaoxing.mobile.clouddisk.view.CloudCreateFolderHeader.InterfaceC10822c
        /* renamed from: a */
        public void mo40296a() {
            CloudEditActivity.this.f35630b.setPublicChecked(C8207R.id.rb_share);
            CloudEditActivity.this.f35641m = CloudEditActivity.f35625C;
        }

        @Override // com.chaoxing.mobile.clouddisk.view.CloudCreateFolderHeader.InterfaceC10822c
        /* renamed from: b */
        public void mo40297b() {
            CloudEditActivity.this.f35630b.setPublicChecked(C8207R.id.rb_private);
            CloudEditActivity.this.f35641m = CloudEditActivity.f35624B;
        }

        @Override // com.chaoxing.mobile.clouddisk.view.CloudCreateFolderHeader.InterfaceC10822c
        /* renamed from: c */
        public void mo40298c() {
            CloudEditActivity.this.f35630b.setEditContent("");
        }

        @Override // com.chaoxing.mobile.clouddisk.view.CloudCreateFolderHeader.InterfaceC10822c
        /* renamed from: d */
        public void mo40299d() {
            if (CloudEditActivity.this.f35641m == 38806) {
                CloudEditActivity.this.m40248C5();
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.view.CloudCreateFolderHeader.InterfaceC10822c
        /* renamed from: e */
        public void mo40300e() {
            CloudEditActivity.this.m40232g6();
        }
    }

    /* renamed from: X5 */
    public final void m40263X5(CloudDiskFile1 cloudDiskFile) {
        cloudDiskFile.setIsempty(true);
        cloudDiskFile.setShareInfo(null);
        C10382r c10382r = new C10382r();
        c10382r.m39592c(this.f35635g);
        EventBus.getDefault().post(c10382r);
        Intent intent = new Intent();
        intent.putExtra("editItem", cloudDiskFile);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: A5 */
    private void m40218A5() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f35644p = loadMoreFooter;
        this.f35631c.m131409b(loadMoreFooter);
        this.f35631c.setLoadMoreView(this.f35644p);
        this.f35631c.setAutoLoadMore(true);
        this.f35644p.mo31679a(this.f35648t);
        this.f35631c.setLoadMoreListener(this.f35648t);
        this.f35644p.m31681c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K5 */
    public C37627i m40219K5(String menu, int backgroundColor) {
        this.f35652x.setTextSize(C6514d.m23595d(this, 16.0f));
        return new C37627i(this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f35652x.measureText(menu)) + C6514d.m23592a(this, 24.0f))).m154666o(-1);
    }

    /* renamed from: W4 */
    public static /* synthetic */ int m40222W4(CloudEditActivity cloudEditActivity, int i11) {
        int i12 = cloudEditActivity.f35646r - i11;
        cloudEditActivity.f35646r = i12;
        return i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y5 */
    public void m40224Y5() {
        this.f35632d.hideSoftInputFromWindow(this.f35630b.getWindowToken(), 0);
    }

    /* renamed from: Z5 */
    private boolean m40225Z5() {
        return this.f35637i != CloudFragment.CLOUD_TYPE.TYPE_UNIT_CLOUD.ordinal();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g6 */
    public void m40232g6() {
        this.f35629a.getRightAction().setText(C8207R.string.save);
        if (this.f35630b.getEditContent().length() > 0) {
            this.f35629a.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
            this.f35629a.getRightAction().setVisibility(0);
        } else {
            this.f35629a.getRightAction().setTextColor(Color.parseColor("#999999"));
            this.f35629a.getRightAction().setVisibility(0);
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.f152666top);
        this.f35629a = cToolbar;
        cToolbar.setOnActionClickListener(this.f35649u);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f35633e = viewFindViewById;
        viewFindViewById.setVisibility(8);
        CloudCreateFolderHeader cloudCreateFolderHeader = new CloudCreateFolderHeader(this);
        this.f35630b = cloudCreateFolderHeader;
        cloudCreateFolderHeader.setOnOptionListener(this.f35653y);
        this.f35631c = (SwipeRecyclerView) findViewById(C8207R.id.rv_person);
        m40218A5();
        this.f35631c.m131410c(this.f35630b);
        this.f35631c.setLayoutManager(new LinearLayoutManager(this));
        this.f35631c.setSwipeMenuCreator(this.f35651w);
        this.f35631c.setOnItemMenuClickListener(this.f35650v);
        SharePersonsAdapter sharePersonsAdapter = new SharePersonsAdapter(this, this.f35639k, 1);
        this.f35638j = sharePersonsAdapter;
        this.f35631c.setAdapter(sharePersonsAdapter);
        if (this.f35634f == 0) {
            this.f35629a.getTitleView().setText(getResources().getString(C8207R.string.create_folder));
            if (m40225Z5()) {
                this.f35630b.setPublicVisibility(0);
                this.f35630b.setPublicChecked(C8207R.id.rb_private);
            } else {
                this.f35630b.setPublicVisibility(8);
            }
        } else {
            if (!m40225Z5()) {
                this.f35630b.setPublicVisibility(8);
            } else if (C10355f0.m39499p0(this.f35635g) && !this.f35635g.isIsfile()) {
                SwipeRecyclerView.InterfaceC32249g interfaceC32249g = this.f35648t;
                if (interfaceC32249g != null) {
                    interfaceC32249g.mo26576b();
                }
                this.f35630b.setPublicVisibility(0);
                this.f35630b.setPublicChecked(C8207R.id.rb_share);
                this.f35642n = f35625C;
                this.f35641m = f35625C;
            } else if (this.f35635g == null || !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f35635g.getPuid()) || this.f35635g.isIsfile()) {
                this.f35630b.setPublicVisibility(8);
            } else {
                this.f35630b.setPublicVisibility(0);
                this.f35630b.setPublicChecked(C8207R.id.rb_private);
                this.f35642n = f35624B;
                this.f35641m = f35624B;
            }
            this.f35629a.getTitleView().setText(getResources().getString(C8207R.string.topic_rename_folder));
        }
        m40269i6();
        m40232g6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k6 */
    public void m40236k6() {
        String editContent = this.f35630b.getEditContent();
        if (C6782k.m24737l(editContent)) {
            C6518a.m23606k(this, "请输入内容").m23623s();
        } else if (m40225Z5()) {
            m40251G5(editContent);
        } else {
            m40254J5(editContent);
        }
    }

    /* renamed from: E5 */
    public final void m40249E5() {
        if (this.f35646r > 1000) {
            C6518a.m23606k(this, "共享成员数量不能超过1000人").m23623s();
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("resid", this.f35635g.getResid());
        map.put("shareid", this.f35635g.getShareInfo().getShareid());
        map.put("name", this.f35635g.getName());
        map.put("puidRoleArray", m40255L5());
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m135168c(C2987b.m4497r(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140582l1(map).observe(this, new C10565t());
    }

    /* renamed from: F5 */
    public final void m40250F5() {
        if (this.f35641m == 38806) {
            m40270j6(this.f35635g);
        } else {
            m40265b6(this.f35635g);
        }
    }

    /* renamed from: H5 */
    public final void m40252H5(String name) throws UnsupportedEncodingException {
        if (C10355f0.m39501q0(this.f35636h)) {
            InterfaceC35306b interfaceC35306b = (InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m135176k(new C10546b()).m135168c(C2987b.m4497r(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m160426g(InterfaceC35306b.class);
            String puid = AccountManager.m97946E().m97969F().getPuid();
            CloudDiskFile1 cloudDiskFile1 = this.f35636h;
            interfaceC35306b.m140516K0(puid, name, cloudDiskFile1 != null ? cloudDiskFile1.getResid() : "0", this.f35636h.getShareInfo().getRw().getShareid()).observe(this, new C10544a());
            return;
        }
        InterfaceC35306b interfaceC35306b2 = (InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m135176k(new C10549d()).m135168c(C2987b.m4497r(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m160426g(InterfaceC35306b.class);
        String puid2 = AccountManager.m97946E().m97969F().getPuid();
        CloudDiskFile1 cloudDiskFile12 = this.f35636h;
        interfaceC35306b2.m140561e1(puid2, name, cloudDiskFile12 != null ? cloudDiskFile12.getResid() : "0").observe(this, new C10548c());
    }

    /* renamed from: L5 */
    public final String m40255L5() {
        JSONArray jSONArray = new JSONArray();
        try {
            for (ContactPersonInfo contactPersonInfo : this.f35640l) {
                JSONObject jSONObject = new JSONObject();
                if (contactPersonInfo.getCata() == 10) {
                    jSONObject.put("type", "update");
                } else if (contactPersonInfo.getCata() == 11) {
                    jSONObject.put("type", LessonOnlineManager.f37117C2);
                } else if (contactPersonInfo.getCata() == 12) {
                    jSONObject.put("type", "delete");
                }
                jSONObject.put("userId", contactPersonInfo.getPuid());
                jSONObject.put("roleVal", contactPersonInfo.getManager());
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONArray.toString();
    }

    /* renamed from: O5 */
    public final String m40256O5() {
        JSONArray jSONArray = new JSONArray();
        try {
            for (ContactPersonInfo contactPersonInfo : this.f35639k) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("userId", contactPersonInfo.getPuid());
                jSONObject.put("roleVal", contactPersonInfo.getManager());
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONArray.length() > 0 ? jSONArray.toString() : "";
    }

    /* renamed from: U5 */
    public final void m40260U5() {
        C10382r c10382r = new C10382r();
        this.f35635g.setIsempty(true);
        c10382r.m39592c(this.f35635g);
        EventBus.getDefault().post(c10382r);
        Intent intent = new Intent();
        intent.putExtra("editItem", this.f35635g);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: a6 */
    public final void m40264a6() {
        int i11 = this.f35645q;
        CloudDiskFile1 cloudDiskFile1 = this.f35635g;
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m135176k(new C10567v()).m135168c(C2987b.m4497r(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140530R0(AccountManager.m97946E().m97969F().getPuid(), (cloudDiskFile1 == null || cloudDiskFile1.getShareInfo() == null || this.f35635g.getShareInfo().getRw() == null) ? "" : this.f35635g.getShareInfo().getRw().getShareid(), i11, 20, 1).observe(this, new C10566u());
    }

    /* renamed from: c6 */
    public final void m40266c6(String name) throws Exception {
        if (C10355f0.m39501q0(this.f35636h) || C10355f0.m39501q0(this.f35635g)) {
            m40268e6(name);
        } else {
            m40267d6(name);
        }
    }

    /* renamed from: e6 */
    public final void m40268e6(String name) throws Exception {
        String resid;
        String shareid;
        if (this.f35635g.isIsfile()) {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m135176k(new C10551f()).m135168c(C2987b.m4497r(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140538V0(AccountManager.m97946E().m97969F().getPuid(), name, this.f35635g.getResid(), this.f35636h.getShareInfo().getRw().getShareid()).observe(this, new C10550e());
            return;
        }
        if (this.f35636h == null) {
            resid = this.f35635g.getShareInfo().getRw().getResid();
            shareid = this.f35635g.getShareInfo().getRw().getShareid();
        } else {
            resid = this.f35635g.getResid();
            shareid = this.f35636h.getShareInfo().getRw().getShareid();
        }
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m135176k(new C10553h()).m135168c(C2987b.m4497r(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140538V0(AccountManager.m97946E().m97969F().getPuid(), name, resid, shareid).observe(this, new C10552g());
    }

    /* renamed from: i6 */
    public final void m40269i6() {
        String name;
        if (this.f35634f == 0) {
            this.f35630b.setEditHint(getResources().getString(C8207R.string.rename_cloud_folder));
            return;
        }
        if (!this.f35635g.isIsfile()) {
            this.f35630b.setEditContent(this.f35635g.getName());
            this.f35630b.setEditHint(getResources().getString(C8207R.string.rename_cloud_folder));
            return;
        }
        if (C10355f0.m39458Q(this.f35635g)) {
            name = this.f35635g.getName();
        } else {
            name = this.f35635g.getName();
            int iLastIndexOf = name.lastIndexOf(C3734b.f7400h);
            if (iLastIndexOf != -1) {
                name = name.substring(0, iLastIndexOf);
            }
        }
        this.f35630b.setEditContent(name);
        this.f35630b.setEditHint(getResources().getString(C8207R.string.rename_cloud_file));
    }

    /* renamed from: m6 */
    public final void m40271m6(ContactPersonInfo info) {
        Iterator<ContactPersonInfo> it = this.f35640l.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (Objects.equals(info.getPuid(), it.next().getPuid())) {
                it.remove();
                break;
            }
        }
        this.f35640l.add(info);
    }

    /* renamed from: n6 */
    public final List<ContactPersonInfo> m40272n6(List<SharePerson> list) {
        ArrayList arrayList = new ArrayList();
        for (SharePerson sharePerson : list) {
            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
            contactPersonInfo.setName(sharePerson.getUserInfo().getRealname());
            contactPersonInfo.setPic(sharePerson.getUserInfo().getPhoto());
            contactPersonInfo.setPuid(sharePerson.getUserInfo().getPuid());
            contactPersonInfo.setType(10);
            contactPersonInfo.setManager(sharePerson.getRole());
            arrayList.add(contactPersonInfo);
        }
        return arrayList;
    }

    /* renamed from: C5 */
    public final void m40248C5() {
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
        C8107h.m31049d(this, AllContactNewFragment2.class, extras, f35626D, false);
    }

    /* renamed from: G5 */
    public final void m40251G5(final String editName) {
        int iLastIndexOf;
        m40224Y5();
        try {
            if (this.f35634f == 0) {
                if (this.f35641m == 38805) {
                    m40252H5(editName);
                    return;
                } else {
                    m40253I5(editName);
                    return;
                }
            }
            String name = this.f35635g.getName();
            CloudDiskFile1 cloudDiskFile1 = this.f35635g;
            if (cloudDiskFile1 != null && !cloudDiskFile1.isIsfile() && Objects.equals(name, editName) && this.f35642n == this.f35641m && this.f35640l.isEmpty()) {
                finish();
                return;
            }
            CloudDiskFile1 cloudDiskFile12 = this.f35635g;
            if (cloudDiskFile12 != null && !cloudDiskFile12.isIsfile() && !Objects.equals(name, editName)) {
                m40266c6(editName);
                return;
            }
            CloudDiskFile1 cloudDiskFile13 = this.f35635g;
            if (cloudDiskFile13 != null && !cloudDiskFile13.isIsfile() && this.f35642n != this.f35641m) {
                m40250F5();
                return;
            }
            CloudDiskFile1 cloudDiskFile14 = this.f35635g;
            if (cloudDiskFile14 != null && !cloudDiskFile14.isIsfile() && !this.f35640l.isEmpty()) {
                m40249E5();
                return;
            }
            if (this.f35635g.isIsfile()) {
                if (!C10355f0.m39458Q(this.f35635g) && (iLastIndexOf = name.lastIndexOf(C3734b.f7400h)) != -1) {
                    editName = editName + name.substring(iLastIndexOf, name.length());
                }
                m40266c6(editName);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: I5 */
    public final void m40253I5(String name) throws UnsupportedEncodingException {
        String resid;
        InterfaceC35306b interfaceC35306b = (InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m135176k(new C10547b0()).m135168c(C2987b.m4497r(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m160426g(InterfaceC35306b.class);
        String puid = AccountManager.m97946E().m97969F().getPuid();
        CloudDiskFile1 cloudDiskFile1 = this.f35636h;
        if (cloudDiskFile1 == null) {
            resid = "0";
        } else {
            resid = cloudDiskFile1.getResid();
        }
        interfaceC35306b.m140587n0(puid, name, resid, "SHARE_FOLDER_RW", "VT_FOREVER", m40256O5()).observe(this, new C10545a0());
    }

    /* renamed from: J5 */
    public final void m40254J5(final String editName) {
        int iLastIndexOf;
        m40224Y5();
        this.f35633e.setVisibility(0);
        String resid = "0";
        if (this.f35634f == 0) {
            InterfaceC35306b interfaceC35306b = (InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m135176k(new C10558m()).m135168c(C2987b.m4497r(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m160426g(InterfaceC35306b.class);
            String puid = AccountManager.m97946E().m97969F().getPuid();
            CloudDiskFile1 cloudDiskFile1 = this.f35636h;
            if (cloudDiskFile1 != null) {
                resid = cloudDiskFile1.getResid();
            }
            interfaceC35306b.m140581l0(puid, editName, resid, this.f35643o).observe(this, new C10557l());
            return;
        }
        String name = this.f35635g.getName();
        if (this.f35635g.isIsfile() && !C10355f0.m39458Q(this.f35635g) && (iLastIndexOf = name.lastIndexOf(C3734b.f7400h)) != -1) {
            editName = editName + name.substring(iLastIndexOf, name.length());
        }
        InterfaceC35306b interfaceC35306b2 = (InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m135176k(new C10560o()).m135168c(C2987b.m4497r(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m160426g(InterfaceC35306b.class);
        String puid2 = AccountManager.m97946E().m97969F().getPuid();
        CloudDiskFile1 cloudDiskFile12 = this.f35635g;
        if (cloudDiskFile12 != null) {
            resid = cloudDiskFile12.getResid();
        }
        interfaceC35306b2.m140574j(puid2, editName, resid, this.f35643o).observe(this, new C10559n(editName));
    }

    /* renamed from: P5 */
    public final void m40257P5(CloudCreateFolderResponse data) {
        if (data.getResult()) {
            C10382r c10382r = new C10382r();
            c10382r.m39592c(this.f35635g);
            EventBus.getDefault().post(c10382r);
            Intent intent = new Intent();
            CloudDiskFile1 data2 = data.getData();
            data2.setIsempty(true);
            intent.putExtra("editItem", data2);
            setResult(-1, intent);
            finish();
            return;
        }
        C6518a.m23606k(this, data.getMsg()).m23623s();
    }

    /* renamed from: R5 */
    public final void m40258R5(CloudDiskFile1 cloudDiskFile, CloudCreateShareResponse data) {
        if (data.getResult()) {
            if (data.getData() != null) {
                if (!this.f35635g.isIsfile() && !this.f35640l.isEmpty()) {
                    this.f35635g.setShareInfo(data.getData());
                    m40249E5();
                    return;
                } else {
                    m40260U5();
                    return;
                }
            }
            C6518a.m23606k(this, "修改共享范围失败，请重试").m23623s();
            return;
        }
        C6518a.m23606k(this, "修改共享范围失败，请重试").m23623s();
    }

    /* renamed from: T5 */
    public final void m40259T5(CloudCreateFolderResponse data) {
        if (data.getResult()) {
            this.f35635g.setName(data.getData().getName());
            if ((C10355f0.m39499p0(this.f35635g) && this.f35642n != this.f35641m) || (this.f35635g != null && C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f35635g.getPuid()) && this.f35642n != this.f35641m)) {
                m40250F5();
                return;
            } else if (!this.f35635g.isIsfile() && !this.f35640l.isEmpty()) {
                m40249E5();
                return;
            } else {
                m40260U5();
                return;
            }
        }
        C6518a.m23606k(this, data.getMsg()).m23623s();
    }

    /* renamed from: V5 */
    public final void m40261V5(CloudCreateFolderResponse data, String name) {
        if (data.getResult()) {
            this.f35635g.setIsempty(true);
            this.f35635g.setName(name);
            C10382r c10382r = new C10382r();
            c10382r.m39592c(this.f35635g);
            EventBus.getDefault().post(c10382r);
            Intent intent = new Intent();
            intent.putExtra("editItem", this.f35635g);
            setResult(-1, intent);
            finish();
            return;
        }
        C6518a.m23606k(this, data.getMsg()).m23623s();
    }

    /* renamed from: W5 */
    public final void m40262W5(SharePersonListResponse result) {
        if (result.getResult()) {
            List<SharePerson> data = result.getData();
            this.f35646r = result.getTotalCount();
            if (this.f35645q == 1) {
                this.f35639k.clear();
            }
            List<ContactPersonInfo> listM40272n6 = m40272n6(data);
            if (data.size() < 20) {
                this.f35631c.m131417o(false, false);
                this.f35644p.mo31685g(false, false);
            } else {
                this.f35645q++;
                this.f35631c.m131417o(false, true);
                this.f35644p.mo31685g(false, true);
            }
            this.f35639k.addAll(listM40272n6);
            this.f35638j.notifyDataSetChanged();
            return;
        }
        C6518a.m23606k(this, result.getMsg()).m23623s();
    }

    /* renamed from: b6 */
    public final void m40265b6(CloudDiskFile1 cloudDiskFile) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m135176k(new C10562q()).m135168c(C2987b.m4497r(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140543Y(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile.getShareInfo().getShareid()).observe(this, new C10561p(cloudDiskFile));
    }

    /* renamed from: d6 */
    public final void m40267d6(String name) throws Exception {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m135176k(new C10555j()).m135168c(C2987b.m4497r(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140529R(AccountManager.m97946E().m97969F().getPuid(), name, this.f35635g.getResid()).observe(this, new C10554i());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: j6 */
    public final void m40270j6(CloudDiskFile1 cloudDiskFile) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m135176k(new C10564s()).m135168c(C2987b.m4497r(this.f35647s.getFid(), this.f35647s.getIsMirror(), this.f35647s.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140597r(AccountManager.m97946E().m97969F().getPuid(), cloudDiskFile.getResid(), "SHARE_FOLDER_RW", "VT_FOREVER").observe(this, new C10563r(cloudDiskFile));
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 38807 && resultCode == -1) {
            ArrayList arrayList = new ArrayList();
            if (arrayList.isEmpty()) {
                ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
                Iterator<ContactPersonInfo> it = arrayListM156580b.iterator();
                while (it.hasNext()) {
                    ContactPersonInfo next = it.next();
                    Iterator<ContactPersonInfo> it2 = this.f35639k.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (Objects.equals(next.getPuid(), it2.next().getPuid())) {
                                it.remove();
                                break;
                            }
                        }
                    }
                    next.setType(11);
                    next.setCata(11);
                    m40271m6(next);
                }
                arrayList.clear();
                arrayList.addAll(arrayListM156580b);
                this.f35639k.addAll(arrayList);
                this.f35646r += arrayList.size();
                this.f35638j.notifyDataSetChanged();
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_cloud_create_folder);
        Intent intent = getIntent();
        if (intent != null) {
            this.f35634f = intent.getIntExtra("mode", 0);
            this.f35635g = (CloudDiskFile1) intent.getParcelableExtra("editItem");
            this.f35636h = (CloudDiskFile1) intent.getParcelableExtra("folder");
            this.f35643o = intent.getStringExtra("fid");
            MirrorConfig mirrorConfig = (MirrorConfig) intent.getParcelableExtra("mirrorConfig");
            this.f35647s = mirrorConfig;
            if (mirrorConfig == null) {
                this.f35647s = new MirrorConfig(AccountManager.m97946E().m97969F().getFid(), 0, "");
            }
            this.f35637i = intent.getIntExtra(CloudFragment.f35806r1, CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal());
        }
        initView();
        this.f35632d = (InputMethodManager) getApplicationContext().getSystemService("input_method");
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
