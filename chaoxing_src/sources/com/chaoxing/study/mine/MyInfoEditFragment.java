package com.chaoxing.study.mine;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.widget.ContentLoadingProgressBar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.CropConfig;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.login.p231ui.UnitListActivity;
import com.chaoxing.mobile.login.personalInfo.PersonDescriptionEditActivity;
import com.chaoxing.mobile.login.personalInfo.PersonNameEditActivity;
import com.chaoxing.mobile.login.personalInfo.PersonSexEditActivity;
import com.chaoxing.mobile.login.personalInfo.UnitAccountData;
import com.chaoxing.mobile.login.personalInfo.UnitItem;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24063d;
import com.chaoxing.study.account.InterfaceC24070g0;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.settings.AccountProfileActivity;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.taobao.accs.common.Constants;
import cu.C32300a;
import de.C32518b;
import ie.C33960f;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import jm.C35166f;
import p011aa.C0117a;
import p1156zg.C41939h;
import p983ub.C40492a;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MyInfoEditFragment extends BaseFragment {

    /* renamed from: A */
    public static final int f93605A = 1080;

    /* renamed from: B */
    public static final int f93606B = 61185;

    /* renamed from: C */
    public static final int f93607C = 61186;

    /* renamed from: D */
    public static final int f93608D = 61187;

    /* renamed from: E */
    public static final int f93609E = 61188;

    /* renamed from: F */
    public static final int f93610F = 61189;

    /* renamed from: G */
    public static final int f93611G = 61190;

    /* renamed from: x */
    public static final String f93612x = "guide_page_my_info_edit";

    /* renamed from: y */
    public static final String f93613y = "edit_unit";

    /* renamed from: z */
    public static final String f93614z = "https://passport2.chaoxing.com/v11/xxtDoAction?type=1";

    /* renamed from: e */
    public CToolbar f93615e;

    /* renamed from: f */
    public ImageView f93616f;

    /* renamed from: g */
    public ContentLoadingProgressBar f93617g;

    /* renamed from: h */
    public CardView f93618h;

    /* renamed from: i */
    public TextView f93619i;

    /* renamed from: j */
    public CardView f93620j;

    /* renamed from: k */
    public TextView f93621k;

    /* renamed from: l */
    public CardView f93622l;

    /* renamed from: m */
    public TextView f93623m;

    /* renamed from: n */
    public CardView f93624n;

    /* renamed from: o */
    public ImageView f93625o;

    /* renamed from: p */
    public ContentLoadingProgressBar f93626p;

    /* renamed from: q */
    public CardView f93627q;

    /* renamed from: r */
    public TextView f93628r;

    /* renamed from: s */
    public CardView f93629s;

    /* renamed from: t */
    public CardView f93630t;

    /* renamed from: u */
    public PersonalInfoEditViewModel f93631u;

    /* renamed from: v */
    public CToolbar.InterfaceC8173c f93632v = new C24594k();

    /* renamed from: w */
    public View.OnClickListener f93633w = new ViewOnClickListenerC24595l();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$a */
    public class C24584a implements Observer<String> {
        public C24584a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String homeBackgroundUrl) {
            MyInfoEditFragment.this.m100599ea();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$b */
    public class C24585b implements Observer<Pair<String, String>> {

        /* renamed from: a */
        public final /* synthetic */ C40279a f93635a;

        /* renamed from: b */
        public final /* synthetic */ List f93636b;

        public C24585b(final C40279a val$optionsWindow, final List val$items) {
            this.f93635a = val$optionsWindow;
            this.f93636b = val$items;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Pair<String, String> avatar) {
            PopupWindow popupWindowM163566p;
            MyInfoEditFragment.this.f93631u.m100750j().removeObserver(this);
            if (avatar == null || C0117a.m582d((CharSequence) avatar.first) || C0117a.m582d((CharSequence) avatar.second) || (popupWindowM163566p = this.f93635a.m163566p()) == null || !popupWindowM163566p.isShowing()) {
                return;
            }
            this.f93636b.add(2, new BottomItem(MyInfoEditFragment.this.getString(C8207R.string.personal_view_last_avatar)));
            this.f93635a.m163565o().clear();
            this.f93635a.m163565o().addAll(this.f93636b);
            this.f93635a.m163564n().notifyItemInserted(2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$c */
    public class C24586c implements C40279a.h {

        /* renamed from: a */
        public final /* synthetic */ int f93638a;

        /* renamed from: b */
        public final /* synthetic */ int f93639b;

        /* renamed from: c */
        public final /* synthetic */ int f93640c;

        /* renamed from: d */
        public final /* synthetic */ int f93641d;

        /* renamed from: e */
        public final /* synthetic */ Pair f93642e;

        public C24586c(final int val$takePhotoRequestCode, final int val$aspectX, final int val$aspectY, final int val$choosePhotoRequestCode, final Pair val$lastAvatar) {
            this.f93638a = val$takePhotoRequestCode;
            this.f93639b = val$aspectX;
            this.f93640c = val$aspectY;
            this.f93641d = val$choosePhotoRequestCode;
            this.f93642e = val$lastAvatar;
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (Objects.equals(item, MyInfoEditFragment.this.getString(C8207R.string.take_photo))) {
                MyInfoEditFragment.this.m100605ma(this.f93638a, this.f93639b, this.f93640c);
                return;
            }
            if (Objects.equals(item, MyInfoEditFragment.this.getString(C8207R.string.choose_local_image))) {
                MyInfoEditFragment.this.m100580F9(this.f93641d, this.f93639b, this.f93640c);
                return;
            }
            if (!Objects.equals(item, MyInfoEditFragment.this.getString(C8207R.string.personal_view_last_avatar))) {
                if (Objects.equals(item, MyInfoEditFragment.this.getString(C8207R.string.personal_view_avatar))) {
                    C24703x.m101064h(MyInfoEditFragment.this, AccountManager.m97946E().m97969F().getPic());
                }
            } else {
                Intent intent = new Intent(MyInfoEditFragment.this.requireContext(), (Class<?>) LastAvatarPreviewActivity.class);
                Pair pair = this.f93642e;
                intent.putExtra("lastAvatar", new String[]{(String) pair.first, (String) pair.second});
                MyInfoEditFragment.this.startActivityForResult(intent, 61190);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$d */
    public class DialogInterfaceOnClickListenerC24587d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC24587d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MyInfoEditFragment.this.m100606na();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$e */
    public class C24588e implements C40279a.h {

        /* renamed from: a */
        public final /* synthetic */ C40279a f93645a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$e$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                C32300a.m131644a().m131646b().mo4595a(MyInfoEditFragment.this.requireContext(), new WebLink().setUrl(MyInfoEditFragment.f93614z));
            }
        }

        public C24588e(final C40279a val$optionsWindow) {
            this.f93645a = val$optionsWindow;
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            this.f93645a.m163563m();
            if (Objects.equals(item, MyInfoEditFragment.this.getString(C8207R.string.personal_info_ccs))) {
                C6934g.m25647g().m25674q(MyInfoEditFragment.this.getActivity(), MyInfoEditFragment.this.getString(C8207R.string.persioninfo_CustomerService), 2, C40492a.m164689N1());
                return;
            }
            if (Objects.equals(item, MyInfoEditFragment.this.getString(C8207R.string.personal_info_not_my_name))) {
                DialogC8106g dialogC8106g = new DialogC8106g(MyInfoEditFragment.this.requireContext());
                dialogC8106g.m31039t(C8207R.string.personal_info_account_conf);
                dialogC8106g.m31044y(C8207R.string.personal_info_account_conf_message);
                dialogC8106g.setCancelable(false);
                dialogC8106g.m31021F(R.string.cancel, null);
                dialogC8106g.m31026K(C8207R.string.personal_info_unbind, new a());
                dialogC8106g.show();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$f */
    public class C24589f implements InterfaceC24110v {
        public C24589f() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            ArrayList arrayList = new ArrayList();
            UnitAccountData value = MyInfoEditFragment.this.f93631u.m100748h().getValue();
            if (value != null && value.getFids() != null) {
                arrayList.addAll(value.getFids());
            }
            Intent intent = new Intent(MyInfoEditFragment.this.getContext(), (Class<?>) UnitListActivity.class);
            intent.putExtra("unitList", arrayList);
            MyInfoEditFragment.this.startActivityForResult(intent, 61189);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$g */
    public class C24590g implements InterfaceC24070g0 {

        /* renamed from: a */
        public final /* synthetic */ Result f93649a;

        public C24590g(final Result val$result) {
            this.f93649a = val$result;
        }

        @Override // com.chaoxing.study.account.InterfaceC24070g0
        /* renamed from: a */
        public boolean mo65079a(Account account) {
            account.setPic((String) this.f93649a.getData());
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$h */
    public class C24591h implements Observer<UriFile> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$h$a */
        public class a implements Observer<Result<String>> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable Result<String> result) {
                String message;
                if (result.getResult() == 1 && !C33960f.m137127c(result.getData())) {
                    C24680a0.m101024b(MyInfoEditFragment.this.getContext(), AccountManager.m97946E().m97969F().getPuid(), result.getData());
                    Context context = MyInfoEditFragment.this.getContext();
                    if (result.getMessage() != null) {
                        message = result.getMessage();
                    } else {
                        message = "上传成功";
                    }
                    C6518a.m23606k(context, message).m23623s();
                    MyInfoEditFragment.this.m100598ca();
                    return;
                }
                C6518a.m23606k(MyInfoEditFragment.this.getContext(), result.getMessage()).m23623s();
                MyInfoEditFragment.this.m100599ea();
            }
        }

        public C24591h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            MyInfoEditFragment.this.f93631u.m100756p(uriFile).observe(MyInfoEditFragment.this, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$i */
    public class ViewOnApplyWindowInsetsListenerC24592i implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ int f93653a;

        public ViewOnApplyWindowInsetsListenerC24592i(final int val$paddingTop) {
            this.f93653a = val$paddingTop;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View v11, WindowInsets insets) {
            v11.setPadding(v11.getPaddingLeft(), this.f93653a + insets.getSystemWindowInsetTop(), v11.getPaddingRight(), v11.getPaddingBottom());
            return insets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$j */
    public class ViewOnApplyWindowInsetsListenerC24593j implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ int f93655a;

        public ViewOnApplyWindowInsetsListenerC24593j(final int val$paddingBottom) {
            this.f93655a = val$paddingBottom;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View v11, WindowInsets insets) {
            v11.setPadding(v11.getPaddingLeft(), v11.getPaddingTop(), v11.getPaddingRight(), this.f93655a + insets.getSystemWindowInsetBottom());
            return insets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$k */
    public class C24594k implements CToolbar.InterfaceC8173c {
        public C24594k() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == toolbar.getLeftAction()) {
                MyInfoEditFragment.this.getActivity().onBackPressed();
            } else if (view == toolbar.getRightAction()) {
                MyInfoEditFragment.this.m100596aa();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$l */
    public class ViewOnClickListenerC24595l implements View.OnClickListener {
        public ViewOnClickListenerC24595l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            int id2 = v11.getId();
            if (id2 == C8207R.id.iv_avatar) {
                MyInfoEditFragment.this.m100581G9();
                C35166f.m139694c();
            } else if (id2 == C8207R.id.cv_name) {
                MyInfoEditFragment.this.m100554J9();
            } else if (id2 == C8207R.id.cv_sex) {
                MyInfoEditFragment.this.m100586M9();
                C35166f.m139697f();
            } else if (id2 == C8207R.id.cv_me) {
                MyInfoEditFragment.this.m100583I9();
            } else if (id2 == C8207R.id.cv_home_background) {
                MyInfoEditFragment.this.m100582H9();
            } else if (id2 == C8207R.id.cv_binding_unit) {
                MyInfoEditFragment.this.m100597ba();
            } else if (id2 == C8207R.id.cv_account) {
                MyInfoEditFragment.this.m100595Z9();
                C35166f.m139698g();
            } else if (id2 == C8207R.id.cv_logout) {
                MyInfoEditFragment.this.m100603ka();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$m */
    public class DialogInterfaceOnClickListenerC24596m implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DialogC8106g f93659a;

        public DialogInterfaceOnClickListenerC24596m(final DialogC8106g val$cd) {
            this.f93659a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f93659a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$n */
    public class DialogInterfaceOnClickListenerC24597n implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC24597n() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            AccountManager.m97946E().m98044x0();
            MyInfoEditFragment.this.getActivity().finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$o */
    public class C24598o implements InterfaceC24063d {
        public C24598o() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24063d
        /* renamed from: a */
        public void mo89188a() {
            MyInfoEditFragment.this.m100559da();
            MyInfoEditFragment.this.m100560ga();
            MyInfoEditFragment.this.m100601ha();
            MyInfoEditFragment.this.m100600fa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$p */
    public class C24599p extends C24062c0 {
        public C24599p() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            MyInfoEditFragment.this.m100559da();
            MyInfoEditFragment.this.m100560ga();
            MyInfoEditFragment.this.m100601ha();
            MyInfoEditFragment.this.m100600fa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoEditFragment$q */
    public class C24600q implements Observer<UnitAccountData> {
        public C24600q() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UnitAccountData unitAccountData) {
            MyInfoEditFragment.this.m100602ja();
        }
    }

    /* renamed from: P9 */
    private Uri m100555P9(JCameraResult result) {
        List<Uri> imageUris;
        if (result == null || result.getOptMode() != 1 || (imageUris = result.getImageUris()) == null || imageUris.isEmpty()) {
            return null;
        }
        return imageUris.get(0);
    }

    /* renamed from: U9 */
    public static MyInfoEditFragment m100556U9() {
        return new MyInfoEditFragment();
    }

    /* renamed from: W9 */
    private void m100557W9() {
        this.f93631u.m100749i().observe(getViewLifecycleOwner(), new C24584a());
    }

    /* renamed from: H9 */
    public final void m100582H9() {
        m100604la(61187, 61188, 16, 10);
    }

    /* renamed from: K9 */
    public final void m100584K9() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BottomItem(getString(C8207R.string.personal_info_ccs)));
        arrayList.add(new BottomItem(getString(C8207R.string.personal_info_not_my_name)));
        C40279a c40279a = new C40279a();
        c40279a.m163557B(getActivity(), arrayList, getString(C8207R.string.personal_info_edit_name_prompt), false);
        c40279a.m163570t(false);
        c40279a.m163574x(new C24588e(c40279a));
        c40279a.m163556A(getView(), 17, 0, 0);
    }

    /* renamed from: L9 */
    public final void m100585L9() {
        DialogC8106g dialogC8106g = new DialogC8106g(requireContext());
        dialogC8106g.m31044y(C8207R.string.personal_info_edit_name_hint_once);
        dialogC8106g.setCancelable(false);
        dialogC8106g.m31021F(R.string.cancel, null);
        dialogC8106g.m31026K(C8207R.string.personal_info_to_edit, new DialogInterfaceOnClickListenerC24587d());
        dialogC8106g.show();
    }

    /* renamed from: M9 */
    public final void m100586M9() {
        Intent intent = new Intent(getContext(), (Class<?>) PersonSexEditActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(Constants.KEY_USER_ID, AccountManager.m97946E().m97969F());
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: N9 */
    public final UnitItem m100587N9() {
        List<UnitItem> fids;
        UnitAccountData value = this.f93631u.m100748h().getValue();
        if (value == null || (fids = value.getFids()) == null || fids.isEmpty()) {
            return null;
        }
        return fids.get(0);
    }

    /* renamed from: T9 */
    public final void m100592T9() {
        this.f93631u.m100753m().observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.study.mine.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MyInfoEditFragment.m100562j9((ResponseData) obj);
            }
        });
    }

    /* renamed from: Y9 */
    public final void m100594Y9() {
        this.f93631u.m100748h().observe(getViewLifecycleOwner(), new C24600q());
    }

    /* renamed from: Z9 */
    public final void m100595Z9() {
        startActivity(new Intent(getContext(), (Class<?>) AccountProfileActivity.class));
    }

    /* renamed from: aa */
    public final void m100596aa() {
        startActivity(new Intent(getContext(), (Class<?>) MyInfoActivity.class));
    }

    /* renamed from: ca */
    public final void m100598ca() {
        this.f93626p.setVisibility(8);
        this.f93624n.setClickable(true);
    }

    /* renamed from: ea */
    public final void m100599ea() {
        String value = this.f93631u.m100749i().getValue();
        if (value == null) {
            this.f93625o.setImageResource(0);
        } else {
            C26119y.m106940p(getContext(), value, this.f93625o);
        }
        m100598ca();
    }

    /* renamed from: ka */
    public final void m100603ka() {
        DialogC8106g dialogC8106g = new DialogC8106g(getContext());
        dialogC8106g.m31017B(getString(C8207R.string.settings_sign_out_tips));
        dialogC8106g.m31021F(C8207R.string.cancel, new DialogInterfaceOnClickListenerC24596m(dialogC8106g));
        dialogC8106g.m31026K(C8207R.string.settings_quit, new DialogInterfaceOnClickListenerC24597n());
        dialogC8106g.show();
    }

    /* renamed from: la */
    public final void m100604la(int takePhotoRequestCode, int choosePhotoRequestCode, int aspectX, int aspectY) {
        C40279a c40279a = new C40279a();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BottomItem(getString(C8207R.string.take_photo)));
        arrayList.add(new BottomItem(getString(C8207R.string.choose_local_image)));
        Pair<String, String> value = this.f93631u.m100750j().getValue();
        if (value == null || C0117a.m582d((CharSequence) value.first) || C0117a.m582d((CharSequence) value.second)) {
            this.f93631u.m100750j().observe(getViewLifecycleOwner(), new C24585b(c40279a, arrayList));
            m100592T9();
        } else {
            arrayList.add(new BottomItem(getString(C8207R.string.personal_view_last_avatar)));
        }
        arrayList.add(new BottomItem(getString(C8207R.string.personal_view_avatar)));
        c40279a.m163557B(getActivity(), arrayList, "", false);
        c40279a.m163574x(new C24586c(takePhotoRequestCode, aspectX, aspectY, choosePhotoRequestCode, value));
        c40279a.m163556A(getView(), 17, 0, 0);
    }

    /* renamed from: ma */
    public final void m100605ma(int requestCode, int aspectX, int aspectY) {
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

    /* renamed from: na */
    public final void m100606na() {
        Intent intent = new Intent(requireContext(), (Class<?>) PersonNameEditActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(Constants.KEY_USER_ID, AccountManager.m97946E().m97969F());
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J9 */
    public void m100554J9() {
        if (m100591S9()) {
            if (m100589Q9()) {
                m100585L9();
                return;
            } else if (m100590R9()) {
                m100584K9();
                return;
            } else {
                m100606na();
                return;
            }
        }
        if (m100589Q9()) {
            m100585L9();
        } else {
            m100584K9();
        }
    }

    /* renamed from: X9 */
    private void m100558X9() {
        AccountManager.m97946E().m98023m(this, new C24598o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: da */
    public void m100559da() {
        String strM98171b;
        if (!AccountManager.m97946E().m98012c0()) {
            strM98171b = AccountManager.m97946E().m97969F().getPic();
        } else {
            strM98171b = null;
        }
        if (strM98171b != null) {
            strM98171b = ImageUrlBuilder.m98169l(strM98171b).m98180k(120).m98171b();
        }
        ComponentCallbacks2C5403c.m17355F(this.f93616f).load(strM98171b).mo18336x0(C8207R.drawable.ic_avatar_75dp).m17547m1(this.f93616f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ga */
    public void m100560ga() {
        int i11;
        String name = AccountManager.m97946E().m97969F().getName();
        if (!Objects.equals(name, this.f93619i.getText().toString())) {
            if (this.f93619i.getText().length() > 0) {
                this.f93619i.setAlpha(0.0f);
                this.f93619i.animate().alpha(1.0f).setDuration(getResources().getInteger(R.integer.config_mediumAnimTime)).start();
            }
            this.f93619i.setText(name);
        }
        TextView textView = this.f93619i;
        if (m100590R9()) {
            i11 = -16737793;
        } else {
            i11 = -13421773;
        }
        textView.setTextColor(i11);
    }

    /* renamed from: ia */
    private void m100561ia() {
        Window window = getActivity().getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        getView().setSystemUiVisibility(10000);
        this.f93615e.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC24592i(this.f93615e.getPaddingTop()));
        getView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC24593j(getView().getPaddingBottom()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k9 */
    public static /* synthetic */ void m100563k9(MyInfoEditFragment myInfoEditFragment, C32518b c32518b) {
        myInfoEditFragment.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        myInfoEditFragment.f93616f.setClickable(true);
        myInfoEditFragment.f93617g.setVisibility(8);
        Result result = (Result) c32518b.f125855c;
        if (result != null) {
            if (result.getStatus() == 1) {
                AccountManager.m97946E().m98006X0(myInfoEditFragment.new C24590g(result));
                myInfoEditFragment.f93631u.m100746f();
                myInfoEditFragment.m100592T9();
                return;
            } else {
                C6518a.m23606k(myInfoEditFragment.getContext(), result.getMessage()).m23623s();
                myInfoEditFragment.m100559da();
                return;
            }
        }
        myInfoEditFragment.m100559da();
    }

    /* renamed from: pa */
    private void m100569pa(Uri photoUri) {
        if (UriFile.isFileUri(photoUri)) {
            String path = photoUri.getPath();
            if (C33960f.m137127c(path) || !new File(path).exists()) {
                return;
            }
        }
        ComponentCallbacks2C5403c.m17356G(this).mo17592t().mo17509k(photoUri).m17547m1(this.f93616f);
        this.f93624n.setClickable(false);
        this.f93626p.setVisibility(0);
        UriFile.factory().mo22841d().mo22828a(requireContext(), photoUri).observe(this, new C24591h());
    }

    /* renamed from: F9 */
    public final void m100580F9(int requestCode, int aspectX, int aspectY) {
        AlbumSelector.m27593c().m27601d(0).m27604g(1).m27598a(CropConfig.create(true).setSupportSettingSize(true).setAspectRatioX(aspectX).setAspectRatioY(aspectY)).m27606i(AlbumSelector.UriMode.MEDIA).m27610m(this, requestCode);
        C41939h.m169691c().m169698j();
    }

    /* renamed from: G9 */
    public final void m100581G9() {
        m100604la(61185, 61186, 1, 1);
    }

    /* renamed from: I9 */
    public final void m100583I9() {
        C35166f.m139695d();
        Intent intent = new Intent(getContext(), (Class<?>) PersonDescriptionEditActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(Constants.KEY_USER_ID, AccountManager.m97946E().m97969F());
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* renamed from: O9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final File m100588O9(Uri photoUri) throws IllegalArgumentException {
        String path;
        if (UriFile.isMediaUri(photoUri)) {
            String[] strArr = {"_data"};
            Cursor cursorQuery = getActivity().getContentResolver().query(photoUri, strArr, null, null, null);
            if (cursorQuery != null) {
                if (cursorQuery.moveToFirst()) {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(strArr[0]);
                    cursorQuery.moveToFirst();
                    path = cursorQuery.getString(columnIndexOrThrow);
                } else {
                    path = null;
                }
                cursorQuery.close();
            } else {
                path = null;
            }
        } else if (UriFile.isFileUri(photoUri)) {
            path = photoUri.getPath();
        }
        if (path == null || C33960f.m137127c(path)) {
            return null;
        }
        return new File(path);
    }

    /* renamed from: Q9 */
    public final boolean m100589Q9() {
        String name = AccountManager.m97946E().m97969F().getName();
        if (m100590R9()) {
            if (Objects.equals(name, "匿名用户") || Objects.equals(name, "未认证用户")) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: R9 */
    public final boolean m100590R9() {
        int isCertify = AccountManager.m97946E().m97969F().getIsCertify();
        if (isCertify == 1 || isCertify == 4) {
            return true;
        }
        return false;
    }

    /* renamed from: S9 */
    public final boolean m100591S9() {
        return Objects.equals(AccountManager.m97946E().m97969F().getFid(), "0");
    }

    /* renamed from: V9 */
    public final void m100593V9() {
        AccountManager.m97946E().m98021l(this, new C24599p());
    }

    /* renamed from: ba */
    public final void m100597ba() {
        AccountManager.m97946E().m98008Y0(this, new C24589f());
    }

    /* renamed from: fa */
    public final void m100600fa() {
        String dept = AccountManager.m97946E().m97969F().getDept();
        if (!Objects.equals(dept, this.f93623m.getText().toString())) {
            if (this.f93623m.getText().length() > 0) {
                this.f93623m.setAlpha(0.0f);
                this.f93623m.animate().alpha(1.0f).setDuration(getResources().getInteger(R.integer.config_mediumAnimTime)).start();
            }
            this.f93623m.setText(dept);
        }
    }

    /* renamed from: ha */
    public final void m100601ha() {
        int sex;
        String string;
        if (AccountManager.m97946E().m98012c0()) {
            sex = -1;
        } else {
            sex = AccountManager.m97946E().m97969F().getSex();
        }
        if (sex == 1) {
            string = getString(C8207R.string.personal_info_male);
        } else if (sex == 0) {
            string = getString(C8207R.string.personal_info_female);
        } else {
            string = "";
        }
        if (!Objects.equals(string, this.f93621k.getText().toString())) {
            if (this.f93621k.getText().length() > 0) {
                this.f93621k.setAlpha(0.0f);
                this.f93621k.animate().alpha(1.0f).setDuration(getResources().getInteger(R.integer.config_mediumAnimTime)).start();
            }
            this.f93621k.setText(string);
        }
    }

    /* renamed from: ja */
    public final void m100602ja() {
        int i11;
        UnitItem unitItemM100587N9 = m100587N9();
        TextView textView = this.f93628r;
        if (unitItemM100587N9 != null) {
            i11 = C8207R.string.personal_info_unit_bound;
        } else {
            i11 = C8207R.string.settings_none;
        }
        textView.setText(i11);
    }

    /* renamed from: oa */
    public final void m100607oa(Uri photoUri) throws IllegalArgumentException {
        File fileM100588O9 = m100588O9(photoUri);
        if (fileM100588O9 != null && fileM100588O9.isFile() && fileM100588O9.exists()) {
            ComponentCallbacks2C5403c.m17356G(this).mo17592t().mo17509k(photoUri).m17547m1(this.f93616f);
            this.f93616f.setClickable(false);
            this.f93617g.setVisibility(0);
            this.f93631u.m100755o(photoUri).observe(this, new Observer() { // from class: com.chaoxing.study.mine.i
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    MyInfoEditFragment.m100563k9(this.f93961a, (C32518b) obj);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) throws NoSuchAlgorithmException {
        super.onActivityCreated(savedInstanceState);
        m100561ia();
        this.f93631u = (PersonalInfoEditViewModel) new ViewModelProvider(this).get(PersonalInfoEditViewModel.class);
        m100558X9();
        m100593V9();
        m100594Y9();
        m100559da();
        m100560ga();
        m100601ha();
        m100600fa();
        m100599ea();
        m100557W9();
        this.f93631u.m100751k();
        AccountManager.m97946E().m97960A(false);
        m100592T9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws NoSuchAlgorithmException, IllegalArgumentException {
        Uri uri;
        Uri uriM100555P9;
        Uri uri2;
        Uri uriM100555P92;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 61185) {
            if (resultCode == -1 && data != null && (uriM100555P92 = m100555P9((JCameraResult) data.getParcelableExtra("data"))) != null) {
                m100607oa(uriM100555P92);
                return;
            }
            return;
        }
        if (requestCode == 61186) {
            if (resultCode == -1 && data != null) {
                AlbumResult albumResultM27595e = AlbumSelector.m27595e(data);
                if (!albumResultM27595e.getSelectedList().isEmpty() && (uri2 = albumResultM27595e.getSelectedList().get(0)) != null) {
                    m100607oa(uri2);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 61187) {
            if (resultCode == -1 && data != null && (uriM100555P9 = m100555P9((JCameraResult) data.getParcelableExtra("data"))) != null) {
                m100569pa(uriM100555P9);
                return;
            }
            return;
        }
        if (requestCode == 61188) {
            if (resultCode == -1 && data != null) {
                AlbumResult albumResultM27595e2 = AlbumSelector.m27595e(data);
                if (!albumResultM27595e2.getSelectedList().isEmpty() && (uri = albumResultM27595e2.getSelectedList().get(0)) != null) {
                    m100569pa(uri);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 61189) {
            if (resultCode == -1 && data != null && data.getExtras().getBoolean("isRefresh")) {
                this.f93631u.m100751k();
                return;
            }
            return;
        }
        if (requestCode == 61190 && resultCode == -1) {
            this.f93631u.m100746f();
            m100592T9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_my_info_edit, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f93615e = cToolbar;
        cToolbar.setTitle(C8207R.string.personal_info_edit_info);
        ActionView rightAction = this.f93615e.getRightAction();
        rightAction.setText(C8207R.string.personal_info_homepage);
        rightAction.setTextColor(-16147969);
        rightAction.setVisibility(0);
        this.f93615e.setOnActionClickListener(this.f93632v);
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.iv_avatar);
        this.f93616f = imageView;
        imageView.setOnClickListener(this.f93633w);
        ContentLoadingProgressBar contentLoadingProgressBar = (ContentLoadingProgressBar) view.findViewById(C8207R.id.pb_loading_avatar);
        this.f93617g = contentLoadingProgressBar;
        contentLoadingProgressBar.setVisibility(8);
        CardView cardView = (CardView) view.findViewById(C8207R.id.cv_name);
        this.f93618h = cardView;
        cardView.setOnClickListener(this.f93633w);
        this.f93619i = (TextView) view.findViewById(C8207R.id.tv_name);
        CardView cardView2 = (CardView) view.findViewById(C8207R.id.cv_sex);
        this.f93620j = cardView2;
        cardView2.setOnClickListener(this.f93633w);
        this.f93621k = (TextView) view.findViewById(C8207R.id.tv_sex);
        CardView cardView3 = (CardView) view.findViewById(C8207R.id.cv_me);
        this.f93622l = cardView3;
        cardView3.setOnClickListener(this.f93633w);
        this.f93623m = (TextView) view.findViewById(C8207R.id.tv_me);
        CardView cardView4 = (CardView) view.findViewById(C8207R.id.cv_home_background);
        this.f93624n = cardView4;
        cardView4.setOnClickListener(this.f93633w);
        this.f93624n.setVisibility(8);
        this.f93625o = (ImageView) view.findViewById(C8207R.id.iv_home_background);
        ContentLoadingProgressBar contentLoadingProgressBar2 = (ContentLoadingProgressBar) view.findViewById(C8207R.id.pb_loading_home_background);
        this.f93626p = contentLoadingProgressBar2;
        contentLoadingProgressBar2.setVisibility(8);
        CardView cardView5 = (CardView) view.findViewById(C8207R.id.cv_binding_unit);
        this.f93627q = cardView5;
        cardView5.setOnClickListener(this.f93633w);
        this.f93628r = (TextView) view.findViewById(C8207R.id.tv_unit);
        CardView cardView6 = (CardView) view.findViewById(C8207R.id.cv_account);
        this.f93629s = cardView6;
        cardView6.setOnClickListener(this.f93633w);
        CardView cardView7 = (CardView) view.findViewById(C8207R.id.cv_logout);
        this.f93630t = cardView7;
        cardView7.setOnClickListener(this.f93633w);
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m100562j9(ResponseData responseData) {
    }
}
