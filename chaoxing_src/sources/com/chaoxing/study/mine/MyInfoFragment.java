package com.chaoxing.study.mine;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.transition.TransitionManager;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.CropConfig;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.group.Certificate;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.login.p231ui.UnitListActivity;
import com.chaoxing.mobile.login.personalInfo.UnitAccountData;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.personal.JobInfoSettingsActivity;
import com.chaoxing.mobile.personalinfo.dynamic.DynamicFragment;
import com.chaoxing.mobile.user.settings.PersonalCertificatesParams;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.account.InterfaceC24063d;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26119y;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.button.MaterialButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import jm.C35166f;
import jp.wasabeef.blurry.Blurry;
import p005a4.InterfaceC0070f;
import p010a9.C0111a;
import p011aa.C0117a;
import p1022vo.C40780g;
import p1144z3.AbstractC41853f;
import p1144z3.C41850c;
import tf.C40279a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MyInfoFragment extends BaseFragment {

    /* renamed from: U */
    public static final String f93665U = "guide_page_my_info";

    /* renamed from: V */
    public static final String f93666V = "edit_unit";

    /* renamed from: W */
    public static final int f93667W = 10;

    /* renamed from: X */
    public static final int f93668X = 3;

    /* renamed from: Y */
    public static final int f93669Y = 1080;

    /* renamed from: Z */
    public static final int f93670Z = 61408;

    /* renamed from: a0 */
    public static final int f93671a0 = 61409;

    /* renamed from: b0 */
    public static final int f93672b0 = 61410;

    /* renamed from: A */
    public TextView f93673A;

    /* renamed from: B */
    public View f93674B;

    /* renamed from: C */
    public TextView f93675C;

    /* renamed from: D */
    public CardView f93676D;

    /* renamed from: E */
    public View f93677E;

    /* renamed from: F */
    public TextView f93678F;

    /* renamed from: G */
    public View f93679G;

    /* renamed from: H */
    public TextView f93680H;

    /* renamed from: I */
    public View f93681I;

    /* renamed from: J */
    public TextView f93682J;

    /* renamed from: K */
    public ImageView f93683K;

    /* renamed from: L */
    public View f93684L;

    /* renamed from: M */
    public MyInfoViewModel f93685M;

    /* renamed from: O */
    public ActivityResultLauncher<Intent> f93687O;

    /* renamed from: P */
    public DynamicFragment f93688P;

    /* renamed from: T */
    public String f93692T;

    /* renamed from: e */
    public ImageView f93693e;

    /* renamed from: f */
    public AppBarLayout f93694f;

    /* renamed from: g */
    public CollapsingToolbarLayout f93695g;

    /* renamed from: h */
    public View f93696h;

    /* renamed from: i */
    public View f93697i;

    /* renamed from: j */
    public TextView f93698j;

    /* renamed from: k */
    public ActionView f93699k;

    /* renamed from: l */
    public View f93700l;

    /* renamed from: m */
    public ImageView f93701m;

    /* renamed from: n */
    public ImageView f93702n;

    /* renamed from: o */
    public TextView f93703o;

    /* renamed from: p */
    public ActionView f93704p;

    /* renamed from: q */
    public ActionView f93705q;

    /* renamed from: r */
    public ImageView f93706r;

    /* renamed from: s */
    public ImageView f93707s;

    /* renamed from: t */
    public TextView f93708t;

    /* renamed from: u */
    public ImageView f93709u;

    /* renamed from: v */
    public TextView f93710v;

    /* renamed from: w */
    public FlexboxLayout f93711w;

    /* renamed from: x */
    public View f93712x;

    /* renamed from: y */
    public TextView f93713y;

    /* renamed from: z */
    public View f93714z;

    /* renamed from: N */
    public final AtomicBoolean f93686N = new AtomicBoolean(true);

    /* renamed from: Q */
    public AppBarLayout.OnOffsetChangedListener f93689Q = new C24611k();

    /* renamed from: R */
    public final View.OnClickListener f93690R = new ViewOnClickListenerC24612l();

    /* renamed from: S */
    public final InterfaceC24057a f93691S = new C24613m();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoFragment$a */
    public class C24601a implements Observer<UserStatistic> {
        public C24601a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UserStatistic userStatistic) {
            MyInfoFragment.this.m100685ma();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoFragment$b */
    public class C24602b implements Observer<StatisticCount> {
        public C24602b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable StatisticCount statisticCount) {
            MyInfoFragment.this.m100687pa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoFragment$c */
    public class C24603c implements C40279a.h {

        /* renamed from: a */
        public final /* synthetic */ C40279a f93717a;

        public C24603c(final C40279a val$optionsWindow) {
            this.f93717a = val$optionsWindow;
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (Objects.equals(item, MyInfoFragment.this.getString(C8207R.string.personal_info_change_home_background))) {
                MyInfoFragment.this.m100676Ea(this.f93717a, 61409, 61410, 16, 10);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoFragment$d */
    public class C24604d implements C40279a.h {

        /* renamed from: a */
        public final /* synthetic */ int f93719a;

        /* renamed from: b */
        public final /* synthetic */ int f93720b;

        /* renamed from: c */
        public final /* synthetic */ int f93721c;

        /* renamed from: d */
        public final /* synthetic */ int f93722d;

        public C24604d(final int val$takePhotoRequestCode, final int val$aspectX, final int val$aspectY, final int val$choosePhotoRequestCode) {
            this.f93719a = val$takePhotoRequestCode;
            this.f93720b = val$aspectX;
            this.f93721c = val$aspectY;
            this.f93722d = val$choosePhotoRequestCode;
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (Objects.equals(item, MyInfoFragment.this.getString(C8207R.string.take_photo))) {
                MyInfoFragment.this.m100623Ga(this.f93719a, this.f93720b, this.f93721c);
            } else if (Objects.equals(item, MyInfoFragment.this.getString(C8207R.string.choose_local_image))) {
                MyInfoFragment.this.m100640W9(this.f93722d, this.f93720b, this.f93721c);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoFragment$e */
    public class C24605e extends C41850c {
        public C24605e(ImageView view) {
            super(view);
        }

        @Override // p1144z3.C41850c, p1144z3.AbstractC41857j
        /* renamed from: w */
        public void mo53587u(Bitmap bitmap) {
            super.mo53587u(bitmap);
            if (bitmap != null) {
                MyInfoFragment.this.m100658qa(bitmap);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoFragment$f */
    public class C24606f extends AbstractC41853f<MaterialButton, Drawable> {

        /* renamed from: h */
        public final /* synthetic */ MaterialButton f93725h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24606f(MaterialButton view, final MaterialButton val$btnCertificate) {
            super(view);
            this.f93725h = val$btnCertificate;
        }

        @Override // p1144z3.AbstractC41853f
        /* renamed from: l */
        public void mo5113l(@Nullable Drawable placeholder) {
            this.f93725h.setIcon(null);
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public void mo5112b(@NonNull Drawable resource, @Nullable InterfaceC0070f<? super Drawable> transition) {
            this.f93725h.setIcon(resource);
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoFragment$g */
    public class C24607g implements Observer<NoteBook> {
        public C24607g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable NoteBook noteBook) {
            C24703x.m101065i(MyInfoFragment.this, noteBook);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoFragment$h */
    public class C24608h implements Observer<UriFile> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.mine.MyInfoFragment$h$a */
        public class a implements Observer<Result<String>> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable Result<String> result) {
                MyInfoFragment.this.f93696h.setClickable(true);
                if (result.getResult() != 1 || C33960f.m137127c(result.getData())) {
                    C6518a.m23606k(MyInfoFragment.this.getContext(), result.getMessage()).m23623s();
                    MyInfoFragment.this.m100688ra(MyInfoFragment.this.f93685M.m100720n().getValue());
                } else {
                    String data = result.getData();
                    C24680a0.m101024b(MyInfoFragment.this.getContext(), AccountManager.m97946E().m97969F().getPuid(), data);
                    C6518a.m23606k(MyInfoFragment.this.getContext(), result.getMessage() != null ? result.getMessage() : "上传成功").m23623s();
                    ComponentCallbacks2C5403c.m17356G(MyInfoFragment.this).load(ImageUrlBuilder.m98169l(data).m98180k(1080).m98171b()).m17520C1();
                }
            }
        }

        public C24608h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            MyInfoFragment.this.f93685M.m100714F(uriFile).observe(MyInfoFragment.this, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoFragment$i */
    public class ViewOnApplyWindowInsetsListenerC24609i implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ int f93730a;

        /* renamed from: b */
        public final /* synthetic */ int f93731b;

        public ViewOnApplyWindowInsetsListenerC24609i(final int val$paddingBottom, final int val$paddingTop) {
            this.f93730a = val$paddingBottom;
            this.f93731b = val$paddingTop;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View v11, WindowInsets insets) {
            v11.setPadding(v11.getPaddingLeft(), v11.getPaddingTop(), v11.getPaddingRight(), this.f93730a + insets.getSystemWindowInsetBottom());
            MyInfoFragment.this.f93697i.setPadding(MyInfoFragment.this.f93697i.getPaddingLeft(), this.f93731b + insets.getSystemWindowInsetTop(), MyInfoFragment.this.f93697i.getPaddingRight(), MyInfoFragment.this.f93697i.getPaddingBottom());
            MyInfoFragment.this.f93697i.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight = MyInfoFragment.this.f93697i.getMeasuredHeight();
            MyInfoFragment.this.f93696h.setPadding(MyInfoFragment.this.f93696h.getPaddingLeft(), measuredHeight, MyInfoFragment.this.f93696h.getPaddingRight(), MyInfoFragment.this.f93696h.getPaddingBottom());
            MyInfoFragment.this.f93695g.setMinimumHeight(measuredHeight + (-((ViewGroup.MarginLayoutParams) MyInfoFragment.this.f93684L.getLayoutParams()).topMargin));
            return insets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoFragment$j */
    public class C24610j implements ActivityResultCallback<ActivityResult> {
        public C24610j() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(ActivityResult result) {
            Intent data;
            if (result.getResultCode() == -1 && (data = result.getData()) != null && data.getBooleanExtra("isRefresh", false)) {
                MyInfoFragment.this.f93685M.m100723q().postValue(null);
                MyInfoFragment.this.f93685M.m100713E().postValue(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoFragment$k */
    public class C24611k implements AppBarLayout.OnOffsetChangedListener {
        public C24611k() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
            if (MyInfoFragment.this.f93688P != null && MyInfoFragment.this.f93688P.isAdded()) {
                MyInfoFragment.this.f93688P.m80406s9();
            }
            float fAbs = Math.abs(verticalOffset) / (appBarLayout.getHeight() - MyInfoFragment.this.f93695g.getMinimumHeight());
            float f11 = 1.0f - fAbs;
            MyInfoFragment.this.f93698j.setAlpha(f11);
            MyInfoFragment.this.f93696h.setAlpha(f11);
            if (f11 == 0.0f) {
                MyInfoFragment.this.f93698j.setVisibility(4);
                MyInfoFragment.this.f93696h.setVisibility(4);
            } else {
                MyInfoFragment.this.f93698j.setVisibility(0);
                MyInfoFragment.this.f93696h.setVisibility(0);
            }
            MyInfoFragment.this.f93700l.setAlpha(fAbs);
            MyInfoFragment.this.f93703o.setAlpha(fAbs);
            if (fAbs == 0.0f) {
                MyInfoFragment.this.f93700l.setVisibility(4);
                MyInfoFragment.this.f93703o.setVisibility(4);
            } else {
                MyInfoFragment.this.f93700l.setVisibility(0);
                MyInfoFragment.this.f93703o.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.mine.MyInfoFragment$l */
    public class ViewOnClickListenerC24612l implements View.OnClickListener {
        public ViewOnClickListenerC24612l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            int id2 = v11.getId();
            if (id2 == C8207R.id.left_action) {
                MyInfoFragment.this.requireActivity().onBackPressed();
            } else if (id2 == C8207R.id.right_action) {
                MyInfoFragment.this.m100615Ba();
            } else if (id2 == C8207R.id.header_view) {
                MyInfoFragment.this.m100675Ca();
            } else if (id2 == C8207R.id.iv_avatar || id2 == C8207R.id.left_avatar) {
                MyInfoFragment.this.m100651la();
            } else if (id2 == C8207R.id.tv_me) {
                MyInfoFragment.this.m100641X9();
            } else if (id2 == C8207R.id.attention_view) {
                MyInfoFragment.this.m100677V9();
            } else if (id2 == C8207R.id.fans_view) {
                MyInfoFragment.this.m100679Z9();
            } else if (id2 != C8207R.id.great_view) {
                if (id2 == C8207R.id.unit_dept_view) {
                    MyInfoFragment.this.m100649ka();
                } else if (id2 == C8207R.id.jobPositionView) {
                    MyInfoFragment.this.m100684ja();
                } else if (id2 == C8207R.id.iv_write_note) {
                    MyInfoFragment.this.m100621Fa();
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoFragment$m */
    public class C24613m extends C24062c0 {
        public C24613m() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() throws NoSuchAlgorithmException {
            MyInfoFragment.this.m100673za();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoFragment$n */
    public class C24614n implements InterfaceC24063d {
        public C24614n() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24063d
        /* renamed from: a */
        public void mo89188a() {
            MyInfoFragment.this.m100654na();
            MyInfoFragment.this.m100674Aa();
            MyInfoFragment.this.m100664ua();
            MyInfoFragment.this.m100667wa();
            MyInfoFragment.this.m100662ta();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoFragment$o */
    public class C24615o implements Observer<UserProfile> {
        public C24615o() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UserProfile userProfile) throws NoSuchAlgorithmException {
            MyInfoFragment.this.m100689sa();
            MyInfoFragment.this.m100673za();
            MyInfoFragment.this.m100686oa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoFragment$p */
    public class C24616p implements Observer<UnitAccountData> {
        public C24616p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(UnitAccountData unitAccountData) throws NoSuchAlgorithmException {
            MyInfoFragment.this.m100673za();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoFragment$q */
    public class C24617q implements Observer<String> {
        public C24617q() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String homeBackgroundUrl) {
            if (MyInfoFragment.this.f93696h.isClickable()) {
                MyInfoFragment.this.m100688ra(homeBackgroundUrl);
            }
        }
    }

    /* renamed from: Da */
    private void m100618Da(int takePhotoRequestCode, int choosePhotoRequestCode, int aspectX, int aspectY) {
        m100676Ea(null, takePhotoRequestCode, choosePhotoRequestCode, aspectX, aspectY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fa */
    public void m100621Fa() {
        this.f93685M.m100725s(this).observe(this, new C24607g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ga */
    public void m100623Ga(int requestCode, int aspectX, int aspectY) {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        JCameraConfig.CutImageConfig cutImageConfig = new JCameraConfig.CutImageConfig();
        cutImageConfig.aspectX = aspectX;
        cutImageConfig.aspectY = aspectY;
        cutImageConfig.maxPx = 1080;
        c13697b.m52631f(cutImageConfig);
        c13697b.m52629d(1);
        c13697b.m52641p(257);
        JCameraActivity.m58701k6(this, c13697b.m52626a(), requestCode);
    }

    /* renamed from: ba */
    private Uri m100642ba(JCameraResult result) {
        List<Uri> imageUris;
        if (result == null || result.getOptMode() != 1 || (imageUris = result.getImageUris()) == null || imageUris.isEmpty()) {
            return null;
        }
        return imageUris.get(0);
    }

    /* renamed from: ea */
    public static MyInfoFragment m100644ea() {
        return new MyInfoFragment();
    }

    /* renamed from: fa */
    private void m100645fa() {
        this.f93685M.m100720n().observe(getViewLifecycleOwner(), new C24617q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ka */
    public void m100649ka() {
        this.f93687O.launch(new Intent(getContext(), (Class<?>) UnitListActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qa */
    public void m100658qa(Bitmap bitmap) {
        this.f93693e.setImageBitmap(bitmap);
        Blurry.with(getContext()).async().radius(10).sampling(3).from(bitmap).into(this.f93693e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ua */
    public void m100664ua() {
        this.f93708t.setText(this.f93685M.m100722p(false));
        this.f93703o.setText(this.f93685M.m100722p(true));
    }

    /* renamed from: ya */
    private void m100671ya() {
        this.f93698j.setText(this.f93685M.m100727u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: za */
    public void m100673za() throws NoSuchAlgorithmException {
        TransitionManager.beginDelayedTransition(this.f93676D);
        String strM100728v = this.f93685M.m100728v();
        this.f93678F.setText(strM100728v);
        this.f93677E.setVisibility(C33960f.m137127c(strM100728v) ? 8 : 0);
        m100625Ha();
        if (this.f93685M.m100723q().getValue() == null) {
            this.f93685M.m100709A();
        }
        if (this.f93685M.m100713E().getValue() == null) {
            this.f93685M.m100711C();
        }
    }

    /* renamed from: Aa */
    public final void m100674Aa() {
        if (this.f93685M.m100731y()) {
            this.f93707s.setImageResource(C8207R.drawable.certified_20);
            this.f93702n.setImageResource(C8207R.drawable.certified_20);
        } else {
            this.f93707s.setImageResource(C8207R.drawable.uncertified_20);
            this.f93702n.setImageResource(C8207R.drawable.uncertified_20);
        }
        this.f93702n.setVisibility(8);
    }

    /* renamed from: Ca */
    public final void m100675Ca() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BottomItem(getString(C8207R.string.personal_info_change_home_background)));
        C40279a c40279a = new C40279a();
        c40279a.m163557B(getActivity(), arrayList, "", false);
        c40279a.m163570t(false);
        c40279a.m163574x(new C24603c(c40279a));
        c40279a.m163556A(getView(), 17, 0, 0);
    }

    /* renamed from: Ea */
    public final void m100676Ea(C40279a optionsWindow, int takePhotoRequestCode, int choosePhotoRequestCode, int aspectX, int aspectY) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BottomItem(getString(C8207R.string.take_photo)));
        arrayList.add(new BottomItem(getString(C8207R.string.choose_local_image)));
        if (optionsWindow == null) {
            optionsWindow = new C40279a();
            optionsWindow.m163557B(getActivity(), arrayList, "", false);
        } else {
            optionsWindow.m163569s(arrayList);
            optionsWindow.m163570t(true);
        }
        optionsWindow.m163574x(new C24604d(takePhotoRequestCode, aspectX, aspectY, choosePhotoRequestCode));
    }

    /* renamed from: V9 */
    public final void m100677V9() {
        this.f93685M.m100712D();
        C24703x.m101061e(this);
    }

    /* renamed from: Y9 */
    public final void m100678Y9() {
        startActivityForResult(new Intent(getContext(), (Class<?>) MyInfoEditActivity.class), 61408);
    }

    /* renamed from: Z9 */
    public final void m100679Z9() {
        this.f93685M.m100712D();
        C24703x.m101062f(this);
    }

    /* renamed from: aa */
    public final void m100680aa() {
        if (this.f93711w.getFlexItemCount() < 2 || this.f93711w.getFlexLines().size() <= 1) {
            return;
        }
        FlexboxLayout flexboxLayout = this.f93711w;
        if (flexboxLayout.mo107406b(flexboxLayout.getFlexItemCount() - 1).getId() != C8207R.id.user_profile_certificate_more) {
            MaterialButton materialButton = (MaterialButton) LayoutInflater.from(requireContext()).inflate(C8207R.layout.view_certificate, (ViewGroup) this.f93711w, false);
            materialButton.setId(C8207R.id.user_profile_certificate_more);
            materialButton.setText(C8207R.string.personal_certificate_more);
            materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.mine.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MyInfoFragment.m100647j9(this.f93965a, view);
                }
            });
            this.f93711w.addView(materialButton);
            return;
        }
        int iM107531c = this.f93711w.getFlexLines().get(0).m107531c() > 1 ? 1 : 0;
        for (int i11 = 1; i11 < this.f93711w.getFlexLines().size(); i11++) {
            iM107531c += this.f93711w.getFlexLines().get(i11).m107531c();
        }
        FlexboxLayout flexboxLayout2 = this.f93711w;
        flexboxLayout2.removeViews(flexboxLayout2.getFlexItemCount() - iM107531c, iM107531c - 1);
    }

    /* renamed from: ca */
    public final void m100681ca() {
        this.f93685M.m100710B();
        C24703x.m101063g(this);
    }

    /* renamed from: ha */
    public final void m100682ha() {
        this.f93685M.m100726t().observe(getViewLifecycleOwner(), new C24602b());
    }

    /* renamed from: ia */
    public final void m100683ia() {
        this.f93685M.m100729w().observe(getViewLifecycleOwner(), new C24601a());
    }

    /* renamed from: ja */
    public final void m100684ja() {
        startActivity(new Intent(requireContext(), (Class<?>) JobInfoSettingsActivity.class));
    }

    /* renamed from: ma */
    public final void m100685ma() {
        if (!Objects.equals(this.f93685M.m100716j(), this.f93713y.getText().toString())) {
            this.f93713y.setText(this.f93685M.m100716j());
            C0111a.m559a(this.f93713y);
        }
        String strM100718l = this.f93685M.m100718l();
        if (Objects.equals(strM100718l, this.f93673A.getText().toString())) {
            return;
        }
        this.f93673A.setText(strM100718l);
        C0111a.m559a(this.f93673A);
    }

    /* renamed from: oa */
    public final void m100686oa() {
        this.f93711w.removeAllViews();
        UserProfile value = this.f93685M.m100723q().getValue();
        List<Certificate> certificates = value != null ? value.getCertificates() : null;
        if (certificates == null || certificates.isEmpty()) {
            return;
        }
        ArrayList<Certificate> arrayList = new ArrayList(certificates.subList(0, Math.min(certificates.size(), 3)));
        for (Certificate certificate : arrayList) {
            MaterialButton materialButton = (MaterialButton) LayoutInflater.from(requireContext()).inflate(C8207R.layout.view_certificate, (ViewGroup) this.f93711w, false);
            int iApplyDimension = (int) TypedValue.applyDimension(1, 12.0f, getResources().getDisplayMetrics());
            ComponentCallbacks2C5403c.m17355F(materialButton).mo17593u().load(certificate.getIcon()).mo18334w0(iApplyDimension, iApplyDimension).m17544j1(new C24606f(materialButton, materialButton));
            materialButton.setText(certificate.getCertificate());
            this.f93711w.addView(materialButton);
        }
        if (certificates.size() > arrayList.size()) {
            MaterialButton materialButton2 = (MaterialButton) LayoutInflater.from(requireContext()).inflate(C8207R.layout.view_certificate, (ViewGroup) this.f93711w, false);
            materialButton2.setId(C8207R.id.user_profile_certificate_more);
            materialButton2.setText(C8207R.string.personal_certificate_more);
            materialButton2.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.mine.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MyInfoFragment.m100653n9(this.f93963a, view);
                }
            });
            this.f93711w.addView(materialButton2);
        }
    }

    /* renamed from: pa */
    public final void m100687pa() {
        String strM100719m = this.f93685M.m100719m();
        if (Objects.equals(strM100719m, this.f93675C.getText().toString())) {
            return;
        }
        this.f93675C.setText(strM100719m);
        C0111a.m559a(this.f93675C);
    }

    /* renamed from: ra */
    public final void m100688ra(String homeBackgroundUrl) {
        if (homeBackgroundUrl != null) {
            if (homeBackgroundUrl.toLowerCase().startsWith("http")) {
                homeBackgroundUrl = ImageUrlBuilder.m98169l(homeBackgroundUrl).m98180k(1080).m98171b();
            }
            C26119y.m106940p(getContext(), homeBackgroundUrl, this.f93693e);
        } else {
            String pic = !AccountManager.m97946E().m98012c0() ? AccountManager.m97946E().m97969F().getPic() : null;
            if (C33960f.m137127c(pic)) {
                m100658qa(NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.ic_avatar_75dp));
            } else {
                ComponentCallbacks2C5403c.m17356G(this).mo17592t().load(ImageUrlBuilder.m98169l(pic).m98180k(1080).m98171b()).m17544j1(new C24605e(this.f93693e));
            }
        }
    }

    /* renamed from: sa */
    public final void m100689sa() {
        String strM100721o = this.f93685M.m100721o();
        this.f93680H.setText(strM100721o);
        this.f93679G.setVisibility(strM100721o != null ? 0 : 8);
    }

    /* renamed from: va */
    public final void m100690va() {
        String strM100724r = this.f93685M.m100724r();
        this.f93682J.setText(strM100724r);
        this.f93681I.setVisibility(C0117a.m582d(strM100724r) ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ba */
    public void m100615Ba() {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        UserProfile userProfile = new UserProfile();
        userProfile.setName(accountM97969F.getName());
        userProfile.setNick(accountM97969F.getNick());
        userProfile.setSex(accountM97969F.getSex());
        userProfile.setPic(accountM97969F.getPic());
        userProfile.setFid(accountM97969F.getFid());
        userProfile.setSchoolname(accountM97969F.getSchoolname());
        userProfile.setDept(accountM97969F.getDept());
        userProfile.setEmail(accountM97969F.getEmail());
        userProfile.setPhone(accountM97969F.getPhone());
        userProfile.setPuid(accountM97969F.getPuid());
        userProfile.setUid(accountM97969F.getUid());
        C40307a.m163716j().mo63301m(getContext(), userProfile);
    }

    /* renamed from: Ha */
    private void m100625Ha() {
        int i11 = -((int) TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics()));
        if (this.f93677E.getVisibility() == 8) {
            this.f93676D.setVisibility(8);
        } else {
            this.f93676D.setVisibility(0);
            this.f93676D.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight = this.f93676D.getMeasuredHeight();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f93676D.getLayoutParams();
            marginLayoutParams.topMargin = (-measuredHeight) / 2;
            this.f93676D.setLayoutParams(marginLayoutParams);
            i11 = marginLayoutParams.topMargin;
        }
        int iApplyDimension = (int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics());
        View view = this.f93696h;
        view.setPadding(view.getPaddingLeft(), this.f93696h.getPaddingTop(), this.f93696h.getPaddingRight(), iApplyDimension + (-i11));
    }

    /* renamed from: Ia */
    private void m100627Ia(Uri photoUri) {
        if (UriFile.isFileUri(photoUri)) {
            String path = photoUri.getPath();
            if (C33960f.m137127c(path) || !new File(path).exists()) {
                return;
            }
        }
        ComponentCallbacks2C5403c.m17356G(this).mo17592t().mo17509k(photoUri).m17547m1(this.f93693e);
        this.f93696h.setClickable(false);
        UriFile.factory().mo22841d().mo22828a(requireContext(), photoUri).observe(this, new C24608h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m100640W9(int requestCode, int aspectX, int aspectY) {
        AlbumSelector.m27593c().m27601d(0).m27604g(1).m27598a(CropConfig.create(true).setAspectRatioX(aspectX).setAspectRatioY(aspectY)).m27606i(AlbumSelector.UriMode.MEDIA).m27610m(this, requestCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m100641X9() {
        C24703x.m101060d(this);
    }

    /* renamed from: da */
    private void m100643da() throws NoSuchAlgorithmException {
        C35166f.m139710s();
        m100669xa();
        m100625Ha();
        m100646ga();
        m100645fa();
        m100683ia();
        m100682ha();
        m100671ya();
        m100654na();
        m100674Aa();
        m100664ua();
        m100667wa();
        m100662ta();
        m100673za();
        m100690va();
        AccountManager.m97946E().m98021l(this, this.f93691S);
        this.f93688P = DynamicFragment.m80399p9(DynamicFragment.Params.create(AccountManager.m97946E().m97969F().getPuid()));
        getChildFragmentManager().beginTransaction().replace(C8207R.id.list_view_layout, this.f93688P).commit();
    }

    /* renamed from: ga */
    private void m100646ga() {
        AccountManager.m97946E().m98023m(this, new C24614n());
        this.f93685M.m100723q().observe(getViewLifecycleOwner(), new C24615o());
        this.f93685M.m100713E().observe(getViewLifecycleOwner(), new C24616p());
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m100647j9(MyInfoFragment myInfoFragment, View view) {
        myInfoFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        myInfoFragment.startActivity(C40780g.m165652k().mo91060a(myInfoFragment.requireContext(), new PersonalCertificatesParams(AccountManager.m97946E().m97969F().getPuid())));
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: la */
    public void m100651la() {
        String pic = AccountManager.m97946E().m97969F().getPic();
        if (pic == null) {
            return;
        }
        C24703x.m101064h(this, ImageUrlBuilder.m98169l(pic).m98176g().m98171b());
    }

    /* renamed from: m9 */
    public static /* synthetic */ void m100652m9(MyInfoFragment myInfoFragment) {
        int height = myInfoFragment.getView().findViewById(C8207R.id.main).getHeight() - myInfoFragment.f93695g.getMinimumHeight();
        DynamicFragment dynamicFragment = myInfoFragment.f93688P;
        if (dynamicFragment != null) {
            dynamicFragment.m80405r9(height);
        }
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m100653n9(MyInfoFragment myInfoFragment, View view) {
        myInfoFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        myInfoFragment.startActivity(C40780g.m165652k().mo91060a(myInfoFragment.requireContext(), new PersonalCertificatesParams(AccountManager.m97946E().m97969F().getPuid())));
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: na */
    public void m100654na() {
        String pic = AccountManager.m97946E().m97969F().getPic();
        if (pic != null) {
            pic = ImageUrlBuilder.m98169l(pic).m98180k(1080).m98171b();
        }
        ComponentCallbacks2C5403c.m17355F(this.f93706r).load(pic).mo18336x0(C8207R.drawable.ic_avatar_75dp).m17547m1(this.f93706r);
        ComponentCallbacks2C5403c.m17355F(this.f93706r).load(pic).mo18336x0(C8207R.drawable.ic_avatar_75dp).m17547m1(this.f93701m);
        if (pic != null) {
            if (!pic.equals(this.f93692T) && this.f93685M.m100720n().getValue() == null) {
                this.f93685M.m100720n().setValue(null);
            }
            this.f93692T = pic;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ta */
    public void m100662ta() {
        String dept = AccountManager.m97946E().m97969F().getDept();
        TextView textView = this.f93710v;
        if (C33960f.m137129e(dept)) {
            dept = getString(C8207R.string.user_hint_biography);
        }
        textView.setText(dept);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wa */
    public void m100667wa() {
        int sex;
        if (AccountManager.m97946E().m98012c0()) {
            sex = -1;
        } else {
            sex = AccountManager.m97946E().m97969F().getSex();
        }
        if (sex == 1) {
            this.f93709u.setImageResource(C8207R.drawable.ic_sex_male);
            this.f93709u.setVisibility(0);
        } else if (AccountManager.m97946E().m97969F().getSex() == 0) {
            this.f93709u.setImageResource(C8207R.drawable.ic_sex_female);
            this.f93709u.setVisibility(0);
        } else {
            this.f93709u.setVisibility(8);
        }
    }

    /* renamed from: xa */
    private void m100669xa() {
        Window window = getActivity().getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.setNavigationBarColor(0);
        getView().setSystemUiVisibility(1808);
        int paddingTop = this.f93697i.getPaddingTop();
        getView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC24609i(getView().getPaddingBottom(), paddingTop));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri uri;
        Uri uriM100642ba;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 61408) {
            String strM101023a = C24680a0.m101023a(getContext(), AccountManager.m97946E().m97969F().getPuid());
            if (strM101023a != null && !strM101023a.equals(this.f93685M.m100720n().getValue())) {
                this.f93685M.m100720n().postValue(strM101023a);
                return;
            }
            return;
        }
        if (requestCode == 57569) {
            return;
        }
        if (requestCode == 61409) {
            if (resultCode == -1 && data != null && (uriM100642ba = m100642ba((JCameraResult) data.getParcelableExtra("data"))) != null) {
                m100627Ia(uriM100642ba);
                return;
            }
            return;
        }
        if (requestCode == 61410 && resultCode == -1 && data != null) {
            AlbumResult albumResultM27595e = AlbumSelector.m27595e(data);
            if (!albumResultM27595e.getSelectedList().isEmpty() && (uri = albumResultM27595e.getSelectedList().get(0)) != null) {
                m100627Ia(uri);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f93685M = (MyInfoViewModel) new ViewModelProvider(requireActivity()).get(MyInfoViewModel.class);
        this.f93687O = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new C24610j());
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_my_info, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m22178i9().post(new Runnable() { // from class: com.chaoxing.study.mine.k
            @Override // java.lang.Runnable
            public final void run() {
                MyInfoFragment.m100652m9(this.f93962a);
            }
        });
        if (!this.f93686N.compareAndSet(true, false) && this.f93685M.m100723q() != null) {
            this.f93685M.m100709A();
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) throws NoSuchAlgorithmException {
        super.onViewCreated(view, savedInstanceState);
        this.f93693e = (ImageView) view.findViewById(C8207R.id.iv_background);
        m100658qa(NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.ic_avatar_75dp));
        AppBarLayout appBarLayout = (AppBarLayout) view.findViewById(C8207R.id.app_bar);
        this.f93694f = appBarLayout;
        appBarLayout.addOnOffsetChangedListener(this.f93689Q);
        this.f93695g = (CollapsingToolbarLayout) view.findViewById(C8207R.id.collapsing_toolbar);
        View viewFindViewById = view.findViewById(C8207R.id.header_view);
        this.f93696h = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f93690R);
        this.f93697i = view.findViewById(C8207R.id.toolbar);
        this.f93698j = (TextView) view.findViewById(C8207R.id.tv_title);
        ActionView actionView = (ActionView) this.f93697i.findViewById(C8207R.id.left_action);
        this.f93699k = actionView;
        actionView.setOnClickListener(this.f93690R);
        View viewFindViewById2 = this.f93697i.findViewById(C8207R.id.left_avatar);
        this.f93700l = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.f93690R);
        this.f93701m = (ImageView) this.f93697i.findViewById(C8207R.id.left_iv_avatar);
        ImageView imageView = (ImageView) this.f93697i.findViewById(C8207R.id.leftIvCertified);
        this.f93702n = imageView;
        imageView.setVisibility(8);
        this.f93703o = (TextView) this.f93697i.findViewById(C8207R.id.left_tv_action_text);
        ActionView actionView2 = (ActionView) this.f93697i.findViewById(C8207R.id.right_action);
        this.f93704p = actionView2;
        actionView2.setActionIcon(C8207R.drawable.ic_share_white);
        this.f93704p.setVisibility(0);
        this.f93704p.setOnClickListener(this.f93690R);
        ActionView actionView3 = (ActionView) this.f93697i.findViewById(C8207R.id.right_action2);
        this.f93705q = actionView3;
        actionView3.setVisibility(8);
        ImageView imageView2 = (ImageView) view.findViewById(C8207R.id.iv_avatar);
        this.f93706r = imageView2;
        imageView2.setOnClickListener(this.f93690R);
        this.f93708t = (TextView) view.findViewById(C8207R.id.tv_name);
        this.f93709u = (ImageView) view.findViewById(C8207R.id.iv_sex);
        this.f93707s = (ImageView) view.findViewById(C8207R.id.ivCertified);
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_me);
        this.f93710v = textView;
        textView.setOnClickListener(this.f93690R);
        FlexboxLayout flexboxLayout = (FlexboxLayout) view.findViewById(C8207R.id.fbCertificates);
        this.f93711w = flexboxLayout;
        flexboxLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.chaoxing.study.mine.m
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                MyInfoFragment myInfoFragment = this.f93964a;
                myInfoFragment.f93711w.post(new Runnable() { // from class: com.chaoxing.study.mine.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        myInfoFragment.m100680aa();
                    }
                });
            }
        });
        View viewFindViewById3 = view.findViewById(C8207R.id.attention_view);
        this.f93712x = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this.f93690R);
        this.f93713y = (TextView) view.findViewById(C8207R.id.tv_attention);
        View viewFindViewById4 = view.findViewById(C8207R.id.fans_view);
        this.f93714z = viewFindViewById4;
        viewFindViewById4.setOnClickListener(this.f93690R);
        this.f93673A = (TextView) view.findViewById(C8207R.id.tv_fans);
        this.f93674B = view.findViewById(C8207R.id.great_view);
        this.f93675C = (TextView) view.findViewById(C8207R.id.tv_great);
        this.f93676D = (CardView) view.findViewById(C8207R.id.contact_view);
        View viewFindViewById5 = view.findViewById(C8207R.id.unit_dept_view);
        this.f93677E = viewFindViewById5;
        viewFindViewById5.setOnClickListener(this.f93690R);
        this.f93678F = (TextView) view.findViewById(C8207R.id.tv_unit_dept);
        View viewFindViewById6 = view.findViewById(C8207R.id.jobPositionView);
        this.f93679G = viewFindViewById6;
        viewFindViewById6.setVisibility(8);
        this.f93679G.setOnClickListener(this.f93690R);
        this.f93680H = (TextView) view.findViewById(C8207R.id.tvJobPosition);
        this.f93681I = view.findViewById(C8207R.id.phone_number_view);
        this.f93682J = (TextView) view.findViewById(C8207R.id.tv_phone_number);
        ImageView imageView3 = (ImageView) view.findViewById(C8207R.id.iv_write_note);
        this.f93683K = imageView3;
        imageView3.setOnClickListener(this.f93690R);
        this.f93684L = view.findViewById(C8207R.id.list_view_layout);
        m100643da();
    }
}
