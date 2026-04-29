package com.chaoxing.mobile.group.branch;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import ax.C2815a;
import com.bumptech.glide.C5414j;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.ComponentCallbacks2C5415k;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.C5576h;
import com.bumptech.glide.request.InterfaceC5575g;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.course.bean.TData;
import com.chaoxing.mobile.group.bean.CloudCoverBean;
import com.chaoxing.mobile.group.bean.ImageCloudItem;
import com.chaoxing.mobile.group.branch.ImageSelectedCoverAdapter;
import com.chaoxing.mobile.group.p230ui.C15916q;
import com.chaoxing.mobile.resource.p246ui.CreateSubjectActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.theartofdev.edmodo.cropper.CropImage;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p1063wv.C41243d;
import p1144z3.InterfaceC41863p;
import p584ft.C33147g;
import p624he.C33627c;
import p716kf.C35309e;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SelectCloudCoverActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: l */
    public static String f47701l = "https://lcyd.chaoxing.com/apis/file/getFileStatus?objectId=%s&puid=%s&_token=%s";

    /* renamed from: a */
    public CToolbar f47702a;

    /* renamed from: b */
    public ImageView f47703b;

    /* renamed from: c */
    public TextView f47704c;

    /* renamed from: d */
    public SwipeRecyclerView f47705d;

    /* renamed from: e */
    public ImageSelectedCoverAdapter f47706e;

    /* renamed from: g */
    public String f47708g;

    /* renamed from: h */
    public CloudCoverBean f47709h;

    /* renamed from: i */
    public View f47710i;

    /* renamed from: j */
    public ImageCloudItem f47711j;

    /* renamed from: f */
    public List<ImageCloudItem> f47707f = new ArrayList();

    /* renamed from: k */
    public CToolbar.InterfaceC8173c f47712k = new C13920b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.SelectCloudCoverActivity$a */
    public class C13919a implements ImageSelectedCoverAdapter.InterfaceC13859c {
        public C13919a() {
        }

        @Override // com.chaoxing.mobile.group.branch.ImageSelectedCoverAdapter.InterfaceC13859c
        /* renamed from: a */
        public int mo53336a() {
            return SelectCloudCoverActivity.this.f47707f.size();
        }

        @Override // com.chaoxing.mobile.group.branch.ImageSelectedCoverAdapter.InterfaceC13859c
        /* renamed from: b */
        public void mo53337b(int position, ImageCloudItem item) {
            item.setPosition(position);
            SelectCloudCoverActivity.this.f47706e.m53333p(position);
            item.isSelected();
            SelectCloudCoverActivity.this.f47711j = item;
            SelectCloudCoverActivity selectCloudCoverActivity = SelectCloudCoverActivity.this;
            selectCloudCoverActivity.m53625q5(item, selectCloudCoverActivity.f47703b);
            SelectCloudCoverActivity.this.f47706e.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.SelectCloudCoverActivity$b */
    public class C13920b implements CToolbar.InterfaceC8173c {
        public C13920b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == SelectCloudCoverActivity.this.f47702a.getLeftAction()) {
                SelectCloudCoverActivity.this.onBackPressed();
            } else {
                if (actionView != SelectCloudCoverActivity.this.f47702a.getRightAction() || C33147g.m134601b(500L)) {
                    return;
                }
                SelectCloudCoverActivity.this.m53621i5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.SelectCloudCoverActivity$c */
    public class C13921c implements InterfaceC40499d<TData<CloudObject>> {
        public C13921c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<CloudObject> data) {
            if (data == null || data.getResult() != 1) {
                String errorMsg = data != null ? data.getErrorMsg() : null;
                if (TextUtils.isEmpty(errorMsg)) {
                    C6518a.m23606k(SelectCloudCoverActivity.this, "暂无封面,请稍后再试").m23623s();
                } else {
                    C6518a.m23606k(SelectCloudCoverActivity.this, errorMsg).m23623s();
                }
                SelectCloudCoverActivity.this.f47710i.setVisibility(8);
                return;
            }
            CloudObject data2 = data.getData();
            if (data2 == null) {
                C6518a.m23606k(SelectCloudCoverActivity.this, "暂无封面,请稍后再试").m23623s();
                SelectCloudCoverActivity.this.f47710i.setVisibility(8);
                return;
            }
            String thumbnails = data2.getThumbnails();
            if (!TextUtils.isEmpty(thumbnails)) {
                SelectCloudCoverActivity.this.m53624n5(thumbnails.substring(0, thumbnails.length() - 1));
            } else {
                SelectCloudCoverActivity.this.f47710i.setVisibility(8);
                C6518a.m23606k(SelectCloudCoverActivity.this, "暂无封面,请稍后再试").m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            SelectCloudCoverActivity.this.f47710i.setVisibility(8);
            C6518a.m23606k(SelectCloudCoverActivity.this, "暂无封面,请稍后再试").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.SelectCloudCoverActivity$d */
    public class C13922d implements InterfaceC40498c<TData<CloudObject>> {

        /* renamed from: a */
        public final /* synthetic */ String f47716a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.branch.SelectCloudCoverActivity$d$a */
        public class a extends C2815a<TData<CloudObject>> {
            public a() {
            }
        }

        public C13922d(final String val$pObjctId) {
            this.f47716a = val$pObjctId;
        }

        /* renamed from: a */
        public TData<CloudObject> m53627a() {
            TData<CloudObject> tData;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String strM140625h = C35309e.m140620e().m140625h();
                String puid = AccountManager.m97946E().m97969F().getPuid();
                tData = (TData) C41243d.m166798a().m107936s(C33627c.m135959g(String.format(SelectCloudCoverActivity.f47701l, "" + this.f47716a, puid, strM140625h)), new a().m2969g());
            } catch (Exception e11) {
                e11.printStackTrace();
                SelectCloudCoverActivity.this.f47710i.setVisibility(8);
                tData = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tData;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<CloudObject> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<CloudObject> tDataM53627a = m53627a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM53627a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.SelectCloudCoverActivity$e */
    public class C13923e implements InterfaceC40499d<CloudCoverBean> {

        /* renamed from: a */
        public final /* synthetic */ String f47719a;

        public C13923e(final String val$url) {
            this.f47719a = val$url;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(CloudCoverBean data) {
            SelectCloudCoverActivity.this.f47710i.setVisibility(8);
            if (data == null) {
                C6518a.m23606k(SelectCloudCoverActivity.this, "暂无封面,请稍后再试").m23623s();
                SelectCloudCoverActivity.this.finish();
                return;
            }
            List<Integer> data2 = data.getData();
            String fileNameFormat = data.getFileNameFormat();
            String str = String.format("-orig/%s", fileNameFormat);
            String str2 = String.format("/%s", fileNameFormat);
            if (data2 == null || data2.isEmpty()) {
                return;
            }
            int i11 = 0;
            while (i11 < data2.size()) {
                ImageCloudItem imageCloudItem = new ImageCloudItem();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f47719a);
                StringBuilder sb3 = new StringBuilder();
                i11++;
                sb3.append(i11);
                sb3.append("");
                sb2.append(str.replace("$index", sb3.toString()));
                imageCloudItem.setImageUrl(sb2.toString());
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.f47719a);
                sb4.append(str2.replace("$index", i11 + ""));
                imageCloudItem.setThumbnails(sb4.toString());
                SelectCloudCoverActivity.this.f47707f.add(imageCloudItem);
            }
            if (SelectCloudCoverActivity.this.f47707f == null || SelectCloudCoverActivity.this.f47707f.isEmpty()) {
                return;
            }
            SelectCloudCoverActivity selectCloudCoverActivity = SelectCloudCoverActivity.this;
            selectCloudCoverActivity.m53625q5((ImageCloudItem) selectCloudCoverActivity.f47707f.get(0), SelectCloudCoverActivity.this.f47703b);
            SelectCloudCoverActivity.this.f47706e.notifyDataSetChanged();
            SelectCloudCoverActivity.this.f47704c.setVisibility(0);
            SelectCloudCoverActivity.this.f47702a.getRightAction().setVisibility(0);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            SelectCloudCoverActivity.this.f47710i.setVisibility(8);
            C6518a.m23606k(SelectCloudCoverActivity.this, "暂无封面,请稍后再试").m23623s();
            SelectCloudCoverActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.SelectCloudCoverActivity$f */
    public class C13924f implements InterfaceC40498c<CloudCoverBean> {

        /* renamed from: a */
        public final /* synthetic */ String f47721a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.branch.SelectCloudCoverActivity$f$a */
        public class a extends C2815a<CloudCoverBean> {
            public a() {
            }
        }

        public C13924f(final String val$url) {
            this.f47721a = val$url;
        }

        /* renamed from: a */
        public CloudCoverBean m53629a() {
            CloudCoverBean cloudCoverBean;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                cloudCoverBean = (CloudCoverBean) C41243d.m166798a().m107936s(C33627c.m135959g(this.f47721a + "-orig/info.json"), new a().m2969g());
            } catch (Exception e11) {
                e11.printStackTrace();
                cloudCoverBean = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return cloudCoverBean;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ CloudCoverBean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CloudCoverBean cloudCoverBeanM53629a = m53629a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return cloudCoverBeanM53629a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.SelectCloudCoverActivity$g */
    public class C13925g implements InterfaceC5575g<File> {
        public C13925g() {
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean mo18348a(File file, Object model, InterfaceC41863p<File> target, DataSource dataSource, boolean isFirstResource) {
            SelectCloudCoverActivity.this.f47710i.setVisibility(8);
            if (file == null || !file.isFile() || !file.exists()) {
                return false;
            }
            SelectCloudCoverActivity.this.f47711j.setImageUrl(file.getAbsolutePath());
            C15916q.m61437c(SelectCloudCoverActivity.this, Uri.fromFile(file).toString(), CreateSubjectActivity.f78513L, CreateSubjectActivity.f78514M, 1, 203);
            return false;
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: c */
        public boolean mo18349c(@Nullable GlideException e11, Object model, InterfaceC41863p<File> target, boolean isFirstResource) {
            SelectCloudCoverActivity.this.f47710i.setVisibility(8);
            C6518a.m23606k(SelectCloudCoverActivity.this, "下载失败,请点击重试").m23623s();
            return false;
        }
    }

    private void initData() {
        ImageSelectedCoverAdapter imageSelectedCoverAdapter = new ImageSelectedCoverAdapter(this, this.f47707f);
        this.f47706e = imageSelectedCoverAdapter;
        imageSelectedCoverAdapter.m53332o(new C13919a());
        this.f47705d.setAdapter(this.f47706e);
        CloudCoverBean cloudCoverBean = this.f47709h;
        if (cloudCoverBean == null) {
            C6518a.m23606k(this, "暂无封面,请稍后再试").m23623s();
            finish();
            return;
        }
        List<Integer> data = cloudCoverBean.getData();
        String fileNameFormat = this.f47709h.getFileNameFormat();
        String str = String.format("-orig/%s", fileNameFormat);
        String str2 = String.format("/%s", fileNameFormat);
        if (data == null || data.isEmpty()) {
            return;
        }
        int i11 = 0;
        while (i11 < data.size()) {
            ImageCloudItem imageCloudItem = new ImageCloudItem();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f47708g);
            StringBuilder sb3 = new StringBuilder();
            i11++;
            sb3.append(i11);
            sb3.append("");
            sb2.append(str.replace("$index", sb3.toString()));
            imageCloudItem.setImageUrl(sb2.toString());
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.f47708g);
            sb4.append(str2.replace("$index", i11 + ""));
            imageCloudItem.setThumbnails(sb4.toString());
            this.f47707f.add(imageCloudItem);
        }
        List<ImageCloudItem> list = this.f47707f;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f47711j = this.f47707f.get(0);
        m53625q5(this.f47707f.get(0), this.f47703b);
        this.f47706e.notifyDataSetChanged();
        this.f47704c.setVisibility(0);
        this.f47702a.getRightAction().setVisibility(0);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.top_bar);
        this.f47702a = cToolbar;
        cToolbar.setOnActionClickListener(this.f47712k);
        this.f47702a.getTitleView().setText(getString(C8207R.string.topic_learning_cloud_cover));
        this.f47702a.getRightAction().setText(getResources().getString(C8207R.string.login_regist_next));
        this.f47702a.getRightAction().setEnabled(true);
        this.f47702a.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        this.f47702a.getRightAction().setVisibility(8);
        TextView textView = (TextView) findViewById(C8207R.id.tv_textdesc);
        this.f47704c = textView;
        textView.setVisibility(8);
        View viewFindViewById = findViewById(C8207R.id.il_load);
        this.f47710i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_imageItem);
        this.f47703b = imageView;
        imageView.setOnClickListener(this);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_images);
        this.f47705d = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
    }

    /* renamed from: i5 */
    public final void m53621i5() {
        ImageCloudItem imageCloudItem = this.f47711j;
        if (imageCloudItem != null) {
            String imageUrl = imageCloudItem.getImageUrl();
            if (!TextUtils.isEmpty(imageUrl)) {
                if (imageUrl.startsWith("http") || imageUrl.startsWith("https")) {
                    m53623l5(imageUrl);
                } else {
                    C15916q.m61437c(this, Uri.fromFile(new File(imageUrl)).toString(), CreateSubjectActivity.f78513L, CreateSubjectActivity.f78514M, 1, 203);
                }
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: j5 */
    public void m53622j5(String pObjctId) {
        if (TextUtils.isEmpty(pObjctId)) {
            return;
        }
        this.f47710i.setVisibility(0);
        C40496a.m164886b().mo31222a(new C13922d(pObjctId)).mo31205b(new C13921c());
    }

    /* renamed from: l5 */
    public final void m53623l5(String url) {
        if (C26119y.m106919e0(this)) {
            return;
        }
        this.f47710i.setVisibility(0);
        ComponentCallbacks2C5415k componentCallbacks2C5415kM17357H = ComponentCallbacks2C5403c.m17357H(this);
        C5414j<File> c5414jMo17562A = componentCallbacks2C5415kM17357H.mo17562A();
        C5576h c5576h = new C5576h();
        c5576h.m18267F().mo17833b();
        componentCallbacks2C5415kM17357H.mo17582U(c5576h);
        c5414jMo17562A.load(url);
        c5414jMo17562A.mo17550o1(new C13925g());
        c5414jMo17562A.m17518A1();
    }

    /* renamed from: n5 */
    public void m53624n5(String url) {
        C40496a.m164886b().mo31222a(new C13924f(url)).mo31205b(new C13923e(url));
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 203 && data != null) {
            String schemeSpecificPart = CropImage.m123342c(data).getUri().getSchemeSpecificPart();
            if (!TextUtils.isEmpty(schemeSpecificPart)) {
                Intent intent = new Intent();
                intent.putExtra("cutImagePath", schemeSpecificPart);
                setResult(-1, intent);
                finish();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        v11.getId();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        C8163b.m31317j(getWindow(), -16777216, false);
        setContentView(C8207R.layout.activity_layout_select_cloudcover);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f47708g = extras.getString("thumbnails", "");
            this.f47709h = (CloudCoverBean) extras.getParcelable("cloudCoverBean");
        }
        initView();
        initData();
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

    /* renamed from: q5 */
    public final void m53625q5(ImageCloudItem item, ImageView imageView) {
        String imageUrl;
        String imageUrl2 = item.getImageUrl();
        if (!imageUrl2.startsWith("http://") && !imageUrl2.startsWith("https://")) {
            if (item.getImageUrl().startsWith("file://")) {
                imageUrl = item.getImageUrl();
            } else {
                imageUrl = "file://" + item.getImageUrl();
            }
            imageUrl2 = imageUrl;
        }
        C26119y.m106942q(this, imageUrl2, imageView, C8207R.drawable.bg_img_default);
        imageView.setVisibility(0);
    }
}
