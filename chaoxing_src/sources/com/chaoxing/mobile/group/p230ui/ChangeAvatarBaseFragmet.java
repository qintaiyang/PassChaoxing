package com.chaoxing.mobile.group.p230ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import bw.C3029b;
import com.alibaba.android.arouter.launcher.C3731a;
import com.bumptech.glide.C5414j;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.ComponentCallbacks2C5415k;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.C5576h;
import com.bumptech.glide.request.InterfaceC5575g;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.CropConfig;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.theartofdev.edmodo.cropper.CropImage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p1144z3.InterfaceC41863p;
import p1156zg.C41939h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ChangeAvatarBaseFragmet extends BaseFragment {

    /* renamed from: l */
    public static final int f50666l = 61412;

    /* renamed from: m */
    public static final int f50667m = 61413;

    /* renamed from: n */
    public static final int f50668n = 61414;

    /* renamed from: o */
    public static final int f50669o = 1024;

    /* renamed from: p */
    public static final int f50670p = 180;

    /* renamed from: q */
    public static final int f50671q = 1;

    /* renamed from: r */
    public static final int f50672r = 1;

    /* renamed from: e */
    public File f50673e;

    /* renamed from: i */
    public Activity f50677i;

    /* renamed from: j */
    public int f50678j;

    /* renamed from: f */
    public int f50674f = 1;

    /* renamed from: g */
    public int f50675g = 1;

    /* renamed from: h */
    public boolean f50676h = true;

    /* renamed from: k */
    public Observer<List<Object>> f50679k = new C14630g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ChangeAvatarBaseFragmet$a */
    public class ViewOnClickListenerC14624a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f50680a;

        public ViewOnClickListenerC14624a(final PopupWindow val$pw) {
            this.f50680a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f50680a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ChangeAvatarBaseFragmet$b */
    public class ViewOnClickListenerC14625b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f50682a;

        public ViewOnClickListenerC14625b(final PopupWindow val$pw) {
            this.f50682a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f50682a.dismiss();
            ChangeAvatarBaseFragmet.this.m56486v9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ChangeAvatarBaseFragmet$c */
    public class ViewOnClickListenerC14626c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f50684a;

        public ViewOnClickListenerC14626c(final PopupWindow val$pw) {
            this.f50684a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f50684a.dismiss();
            ChangeAvatarBaseFragmet.this.m56484r9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ChangeAvatarBaseFragmet$d */
    public class ViewOnClickListenerC14627d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f50686a;

        public ViewOnClickListenerC14627d(final PopupWindow val$pw) {
            this.f50686a = val$pw;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f50686a.dismiss();
            ChangeAvatarBaseFragmet changeAvatarBaseFragmet = ChangeAvatarBaseFragmet.this;
            Activity activity = changeAvatarBaseFragmet.f50677i;
            changeAvatarBaseFragmet.m56487o9(activity, (LifecycleOwner) activity, changeAvatarBaseFragmet.f50679k);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ChangeAvatarBaseFragmet$e */
    public class ViewOnClickListenerC14628e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f50688a;

        /* renamed from: b */
        public final /* synthetic */ String f50689b;

        public ViewOnClickListenerC14628e(final PopupWindow val$pw, final String val$oldAvatarUrl) {
            this.f50688a = val$pw;
            this.f50689b = val$oldAvatarUrl;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f50688a.dismiss();
            ChangeAvatarBaseFragmet.this.m56490x9(this.f50689b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ChangeAvatarBaseFragmet$f */
    public class ViewOnClickListenerC14629f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f50691a;

        public ViewOnClickListenerC14629f(final PopupWindow val$pw) {
            this.f50691a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f50691a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ChangeAvatarBaseFragmet$g */
    public class C14630g implements Observer<List<Object>> {
        public C14630g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> objects) {
            if (objects == null || objects.isEmpty()) {
                return;
            }
            Object obj = objects.get(0);
            if (obj instanceof CloudDiskFile1) {
                String filepath = ((CloudDiskFile1) obj).getFilepath();
                if (TextUtils.isEmpty(filepath)) {
                    return;
                }
                ChangeAvatarBaseFragmet.this.m56485u9(Uri.fromFile(new File(filepath)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ChangeAvatarBaseFragmet$h */
    public class C14631h implements InterfaceC5575g<File> {
        public C14631h() {
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean mo18348a(File file, Object model, InterfaceC41863p<File> target, DataSource dataSource, boolean isFirstResource) {
            if (file == null || !file.isFile() || !file.exists()) {
                return false;
            }
            Activity activity = ChangeAvatarBaseFragmet.this.f50677i;
            String string = Uri.fromFile(file).toString();
            ChangeAvatarBaseFragmet changeAvatarBaseFragmet = ChangeAvatarBaseFragmet.this;
            C15916q.m61437c(activity, string, changeAvatarBaseFragmet.f50674f, changeAvatarBaseFragmet.f50675g, 1, 203);
            return false;
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: c */
        public boolean mo18349c(@Nullable GlideException e11, Object model, InterfaceC41863p<File> target, boolean isFirstResource) {
            C6518a.m23606k(ChangeAvatarBaseFragmet.this.f50677i, "下载失败,请点击重试").m23623s();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r9 */
    public void m56484r9() {
        AlbumSelector.m27593c().m27601d(2).m27604g(1).m27598a(CropConfig.create(true).setAspectRatioX(this.f50674f).setAspectRatioY(this.f50675g).setSupportSettingSize(true)).m27605h(true).m27610m(this, 61413);
        C41939h.m169691c().m169698j();
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: q9 */
    private void m56483q9(String url) {
        if (C26119y.m106919e0(this.f50677i)) {
            return;
        }
        ComponentCallbacks2C5415k componentCallbacks2C5415kM17352C = ComponentCallbacks2C5403c.m17352C(this.f50677i);
        C5414j<File> c5414jMo17562A = componentCallbacks2C5415kM17352C.mo17562A();
        C5576h c5576h = new C5576h();
        c5576h.m18267F().mo17833b();
        componentCallbacks2C5415kM17352C.mo17582U(c5576h);
        c5414jMo17562A.load(url);
        c5414jMo17562A.mo17550o1(new C14631h());
        c5414jMo17562A.m17518A1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m56485u9(Uri uri) {
        if (uri != null) {
            mo53564w9(uri);
        } else {
            Activity activity = this.f50677i;
            C6518a.m23606k(activity, activity.getString(C8207R.string.message_upload_group_photo_error)).m23623s();
        }
    }

    /* renamed from: o9 */
    public void m56487o9(Context context, LifecycleOwner owner, Observer observer) {
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setFolderEnable(1);
        cloudSelectRules.setTitleClickAble(1);
        cloudSelectRules.setMaxCount(1);
        cloudSelectRules.setSupportExp(new ArrayList());
        cloudSelectRules.setSubscribeSupportExp(new ArrayList());
        cloudSelectRules.setFilterType(CloudFragment.Category.image.name());
        cloudSelectRules.setCutImage(1);
        cloudSelectRules.setAspectX(this.f50674f);
        cloudSelectRules.setAspectY(this.f50675g);
        cloudSelectRules.setSupportFitScreenWidth(true);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39766k(context, cloudSelectRules).observe(owner, observer);
    }

    /* renamed from: s9 */
    public void m56488s9(int isShowType) {
        this.f50678j = isShowType;
    }

    /* renamed from: t9 */
    public void m56489t9(final String oldAvatarUrl) {
        View viewInflate = LayoutInflater.from(this.f50677i).inflate(C8207R.layout.pw_group_avatar_options, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#33000000")));
        popupWindow.setOutsideTouchable(false);
        popupWindow.setAnimationStyle(C25727R.style.popup_window);
        viewInflate.findViewById(C8207R.id.viewContainer).setOnClickListener(new ViewOnClickListenerC14624a(popupWindow));
        popupWindow.showAtLocation(getView().findViewById(C8207R.id.parentView), 17, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
        ((TextView) viewInflate.findViewById(C8207R.id.btnTakePhoto)).setOnClickListener(new ViewOnClickListenerC14625b(popupWindow));
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.btnSelectImage);
        textView.setText(getString(C8207R.string.choose_pick));
        textView.setOnClickListener(new ViewOnClickListenerC14626c(popupWindow));
        View viewFindViewById = viewInflate.findViewById(C8207R.id.llSelectCloudImage);
        if (this.f50678j == 1) {
            viewFindViewById.setVisibility(0);
            viewFindViewById.setOnClickListener(new ViewOnClickListenerC14627d(popupWindow));
        } else {
            viewFindViewById.setVisibility(8);
        }
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llPreview);
        if (C26117w.m106867s(oldAvatarUrl)) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            ((TextView) linearLayout.findViewById(C8207R.id.btnPreview)).setOnClickListener(new ViewOnClickListenerC14628e(popupWindow, oldAvatarUrl));
        }
        ((TextView) viewInflate.findViewById(C8207R.id.btnCancel)).setOnClickListener(new ViewOnClickListenerC14629f(popupWindow));
    }

    /* renamed from: x9 */
    public final void m56490x9(String oldAvatar) {
        if (oldAvatar == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(oldAvatar);
        TopicImageViewerActivity.m60132C5(this.f50677i, arrayList, 0);
    }

    /* renamed from: p9 */
    private String m56482p9() {
        File fileM4686e = C3029b.m4691j().m4686e("images");
        if (!fileM4686e.exists()) {
            fileM4686e.mkdirs();
        }
        return fileM4686e.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v9 */
    public void m56486v9() {
        if (m56482p9() == null) {
            C6518a.m23605j(this.f50677i, C8207R.string.msg_no_sdcard).m23623s();
            return;
        }
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        JCameraConfig.CutImageConfig cutImageConfig = new JCameraConfig.CutImageConfig();
        cutImageConfig.aspectX = this.f50674f;
        cutImageConfig.aspectY = this.f50675g;
        cutImageConfig.maxPx = 1024;
        cutImageConfig.fitScreenWidth = 1;
        c13697b.m52631f(cutImageConfig);
        c13697b.m52629d(1);
        c13697b.m52641p(257);
        JCameraActivity.m58700j6(getActivity(), c13697b.m52626a(), 61412);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        CropImage.ActivityResult activityResultM123342c;
        AlbumResult albumResultM27595e;
        JCameraResult jCameraResult;
        List<Uri> imageUris;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 61412) {
            if (resultCode == -1 && data != null && (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) != null && jCameraResult.getOptMode() == 1 && (imageUris = jCameraResult.getImageUris()) != null && !imageUris.isEmpty()) {
                m56485u9(imageUris.get(0));
                return;
            }
            return;
        }
        if (requestCode == 61413) {
            if (resultCode == -1 && data != null && (albumResultM27595e = AlbumSelector.m27595e(data)) != null && albumResultM27595e.getSelectedList() != null) {
                m56485u9(albumResultM27595e.getSelectedList().get(0));
                return;
            }
            return;
        }
        if (requestCode == 203 && resultCode == -1 && data != null && (activityResultM123342c = CropImage.m123342c(data)) != null) {
            m56485u9(activityResultM123342c.getUri());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f50677i = activity;
    }

    /* renamed from: w9 */
    public void mo53564w9(Uri uri) {
    }
}
