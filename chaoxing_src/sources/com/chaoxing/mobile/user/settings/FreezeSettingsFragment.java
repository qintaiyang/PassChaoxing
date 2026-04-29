package com.chaoxing.mobile.user.settings;

import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.user.settings.FreezeSettingsFragment;
import com.google.android.material.radiobutton.MaterialRadioButton;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p678j9.C35109t;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FreezeSettingsFragment extends Fragment {

    /* renamed from: i */
    public static final int f83991i = 65281;

    /* renamed from: d */
    public FreezeSettingsViewModel f83992d;

    /* renamed from: e */
    public ActivityResultLauncher<Intent> f83993e;

    /* renamed from: f */
    public Toolbar f83994f;

    /* renamed from: g */
    public HorizontalScrollView f83995g;

    /* renamed from: h */
    public LinearLayout f83996h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.settings.FreezeSettingsFragment$a */
    public class C22735a implements TextWatcher {
        public C22735a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String strTrim = s11.toString().trim();
            if (!Objects.equals(strTrim, FreezeSettingsFragment.this.f83992d.f84003d.getValue())) {
                FreezeSettingsFragment.this.f83992d.f84003d.setValue(strTrim);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.settings.FreezeSettingsFragment$b */
    public class C22736b implements C40279a.h {
        public C22736b() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (Objects.equals(FreezeSettingsFragment.this.getResources().getString(C8207R.string.choose_camera), item)) {
                FreezeSettingsFragment.this.m91091J9();
            } else if (Objects.equals(FreezeSettingsFragment.this.getResources().getString(C8207R.string.choose_pick), item)) {
                FreezeSettingsFragment.this.m91113E9();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* renamed from: D9 */
    private void m91088D9() {
        this.f83993e = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: yo.k
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                this.f151314a.m91112C9((ActivityResult) obj);
            }
        });
    }

    /* renamed from: F9 */
    private void m91089F9() {
        final Rect rect = new Rect(this.f83994f.getPaddingStart(), this.f83994f.getPaddingTop(), this.f83994f.getPaddingEnd(), this.f83994f.getPaddingBottom());
        final Rect rect2 = new Rect(requireView().getPaddingStart(), requireView().getPaddingTop(), requireView().getPaddingEnd(), requireView().getPaddingBottom());
        ViewCompat.setOnApplyWindowInsetsListener(requireView(), new OnApplyWindowInsetsListener() { // from class: yo.j
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return FreezeSettingsFragment.m91103t9(this.f151309a, rect, rect2, view, windowInsetsCompat);
            }
        });
    }

    /* renamed from: I9 */
    private void m91090I9() {
        this.f83992d.f84005f.setValue(Boolean.TRUE);
        this.f83992d.m91130m().observe(getViewLifecycleOwner(), new Observer() { // from class: yo.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FreezeSettingsFragment.m91098o9(this.f151322a, (C35109t) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J9 */
    public void m91091J9() {
        int iM91126i = this.f83992d.m91126i();
        List<Uri> value = this.f83992d.f84002c.getValue();
        Objects.requireNonNull(value);
        int size = iM91126i - value.size();
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(size);
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52640o("正在语音通话，请稍后再试");
        }
        c13697b.m52641p(257);
        this.f83993e.launch(JCameraActivity.m58703m6(requireContext(), c13697b.m52626a()));
    }

    /* renamed from: i9 */
    public static /* synthetic */ void m91092i9(final FreezeSettingsFragment freezeSettingsFragment, List list) {
        freezeSettingsFragment.f83996h.removeAllViews();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Uri uri = (Uri) it.next();
            View viewInflate = LayoutInflater.from(freezeSettingsFragment.requireContext()).inflate(C8207R.layout.item_freeze_image, (ViewGroup) freezeSettingsFragment.f83996h, false);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewInflate.getLayoutParams();
            marginLayoutParams.rightMargin = (int) TypedValue.applyDimension(1, 8.0f, freezeSettingsFragment.getResources().getDisplayMetrics());
            viewInflate.setLayoutParams(marginLayoutParams);
            freezeSettingsFragment.f83996h.addView(viewInflate);
            ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.ivImage);
            ComponentCallbacks2C5403c.m17355F(imageView).mo17509k(uri).m17547m1(imageView);
            ((Button) viewInflate.findViewById(C8207R.id.btnDelete)).setOnClickListener(new View.OnClickListener() { // from class: yo.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FreezeSettingsFragment.m91095l9(this.f151296a, uri, view);
                }
            });
        }
        View viewInflate2 = LayoutInflater.from(freezeSettingsFragment.requireContext()).inflate(C8207R.layout.item_freeze_image, (ViewGroup) freezeSettingsFragment.f83996h, false);
        freezeSettingsFragment.f83996h.addView(viewInflate2);
        ImageView imageView2 = (ImageView) viewInflate2.findViewById(C8207R.id.ivImage);
        imageView2.setBackgroundResource(C8207R.drawable.bg_circle_border_ffe5e5e5);
        imageView2.setImageResource(C8207R.drawable.topic_img_add);
        ((Button) viewInflate2.findViewById(C8207R.id.btnDelete)).setVisibility(8);
        viewInflate2.setOnClickListener(new View.OnClickListener() { // from class: yo.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FreezeSettingsFragment.m91096m9(this.f151300a, view);
            }
        });
    }

    /* renamed from: o9 */
    public static /* synthetic */ void m91098o9(FreezeSettingsFragment freezeSettingsFragment, C35109t c35109t) {
        freezeSettingsFragment.f83992d.f84005f.setValue(Boolean.FALSE);
        if (!c35109t.isSuccessful()) {
            C6518a.m23605j(freezeSettingsFragment.requireContext(), C8207R.string.cx_submit_failed).m23623s();
        } else if (((ResponseData) c35109t.m139286g()).status == 1) {
            freezeSettingsFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        } else {
            C6518a.m23606k(freezeSettingsFragment.requireContext(), ((ResponseData) c35109t.m139286g()).message != null ? ((ResponseData) c35109t.m139286g()).message : freezeSettingsFragment.getString(C8207R.string.cx_submit_failed)).m23623s();
        }
    }

    /* renamed from: z9 */
    public static FreezeSettingsFragment m91109z9(FreezeSettingsParams params) {
        FreezeSettingsFragment freezeSettingsFragment = new FreezeSettingsFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", params);
        freezeSettingsFragment.setArguments(bundle);
        return freezeSettingsFragment;
    }

    /* renamed from: A9 */
    public final void m91110A9() {
        this.f83992d.f84002c.observe(getViewLifecycleOwner(), new Observer() { // from class: yo.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FreezeSettingsFragment.m91092i9(this.f151275a, (List) obj);
            }
        });
        this.f83992d.f84004e.observe(getViewLifecycleOwner(), new Observer() { // from class: yo.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f151289a.m91114G9();
            }
        });
        this.f83992d.f84005f.observe(getViewLifecycleOwner(), new Observer() { // from class: yo.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f151293a.m91114G9();
            }
        });
    }

    /* renamed from: E9 */
    public final void m91113E9() {
        List<Uri> value = this.f83992d.f84002c.getValue();
        Objects.requireNonNull(value);
        AlbumSelector.m27593c().m27601d(0).m27604g(this.f83992d.m91126i()).m27603f(new ArrayList(value)).m27606i(AlbumSelector.UriMode.MEDIA).m27610m(this, 65281);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    /* renamed from: G9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m91114G9() {
        boolean z11;
        this.f83994f.getMenu().clear();
        if (this.f83992d.f84004e.getValue() == Boolean.TRUE) {
            Boolean value = this.f83992d.f84005f.getValue();
            Objects.requireNonNull(value);
            z11 = !value.booleanValue();
        }
        SpannableString spannableString = new SpannableString(getResources().getString(C8207R.string.cx_submit));
        spannableString.setSpan(new ForegroundColorSpan(z11 ? -16737793 : -6710887), 0, spannableString.length(), 0);
        MenuItem menuItemAdd = this.f83994f.getMenu().add(0, C8207R.id.cx_menu_item1, 0, spannableString);
        menuItemAdd.setShowAsAction(2);
        menuItemAdd.setEnabled(z11);
    }

    /* renamed from: H9 */
    public final void m91115H9() {
        int iM91126i = this.f83992d.m91126i();
        List<Uri> value = this.f83992d.f84002c.getValue();
        Objects.requireNonNull(value);
        if (value.size() >= iM91126i) {
            C6518a.m23605j(requireContext(), C8207R.string.user_images_has_reached_the_limit).m23623s();
            return;
        }
        C40279a c40279a = new C40279a();
        ArrayList arrayList = new ArrayList();
        arrayList.add(getResources().getString(C8207R.string.choose_camera));
        arrayList.add(getResources().getString(C8207R.string.choose_pick));
        c40279a.m163559i(requireContext(), arrayList);
        c40279a.m163574x(new C22736b());
        c40279a.m163576z(requireView());
    }

    /* renamed from: k9 */
    public static /* synthetic */ boolean m91094k9(FreezeSettingsFragment freezeSettingsFragment, MenuItem menuItem) {
        freezeSettingsFragment.getClass();
        if (menuItem.getItemId() == C8207R.id.cx_menu_item1) {
            freezeSettingsFragment.m91090I9();
            return true;
        }
        return false;
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m91095l9(FreezeSettingsFragment freezeSettingsFragment, Uri uri, View view) {
        freezeSettingsFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        freezeSettingsFragment.f83992d.m91128k(uri);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: m9 */
    public static /* synthetic */ void m91096m9(FreezeSettingsFragment freezeSettingsFragment, View view) {
        freezeSettingsFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        freezeSettingsFragment.m91115H9();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: q9 */
    public static /* synthetic */ void m91100q9(FreezeSettingsFragment freezeSettingsFragment, RadioGroup radioGroup, int i11) {
        freezeSettingsFragment.getClass();
        freezeSettingsFragment.f83992d.f84001b.setValue(Integer.valueOf(radioGroup.indexOfChild((RadioButton) radioGroup.findViewById(i11))));
    }

    /* renamed from: r9 */
    public static /* synthetic */ void m91101r9(FreezeSettingsFragment freezeSettingsFragment, View view) {
        freezeSettingsFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        freezeSettingsFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: t9 */
    public static /* synthetic */ WindowInsetsCompat m91103t9(FreezeSettingsFragment freezeSettingsFragment, Rect rect, Rect rect2, View view, WindowInsetsCompat windowInsetsCompat) {
        freezeSettingsFragment.getClass();
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Insets insets2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.displayCutout());
        freezeSettingsFragment.f83994f.setPadding(rect.left, rect.top + insets.f152649top, rect.right, rect.bottom);
        freezeSettingsFragment.requireView().setPadding(rect2.left + insets2.left, rect2.top, rect2.right + insets2.right, rect2.bottom + insets.bottom);
        return windowInsetsCompat;
    }

    /* renamed from: y9 */
    private void m91108y9() {
        m91110A9();
    }

    /* renamed from: B9 */
    public final void m91111B9(Intent data) {
        List<Uri> selectedList = AlbumSelector.m27595e(data).getSelectedList();
        if (selectedList != null) {
            this.f83992d.m91122e((Uri[]) selectedList.toArray(new Uri[0]));
            this.f83995g.post(new Runnable() { // from class: yo.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f151303a.f83995g.fullScroll(66);
                }
            });
        }
    }

    /* renamed from: C9 */
    public final void m91112C9(ActivityResult result) {
        JCameraResult jCameraResult;
        Intent data = result.getData();
        if (data != null) {
            jCameraResult = (JCameraResult) data.getParcelableExtra("data");
        } else {
            jCameraResult = null;
        }
        if (jCameraResult != null && jCameraResult.getOptMode() == 1) {
            List<Uri> imageUris = jCameraResult.getImageUris();
            if (imageUris == null || imageUris.isEmpty()) {
                imageUris = jCameraResult.getMediaUris();
            }
            if (imageUris != null) {
                this.f83992d.m91122e((Uri[]) imageUris.toArray(new Uri[0]));
                this.f83995g.post(new Runnable() { // from class: yo.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f151318a.f83995g.fullScroll(66);
                    }
                });
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        m91111B9(data);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FreezeSettingsParams freezeSettingsParams = (FreezeSettingsParams) requireArguments().getParcelable("params");
        Objects.requireNonNull(freezeSettingsParams);
        FreezeSettingsViewModel freezeSettingsViewModel = (FreezeSettingsViewModel) new ViewModelProvider(this).get(FreezeSettingsViewModel.class);
        this.f83992d = freezeSettingsViewModel;
        freezeSettingsViewModel.m91129l(freezeSettingsParams);
        m91088D9();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_freeze_settings, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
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

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Toolbar toolbar = (Toolbar) view.findViewById(C8207R.id.toolbar);
        this.f83994f = toolbar;
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: yo.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FreezeSettingsFragment.m91101r9(this.f151278a, view2);
            }
        });
        this.f83994f.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: yo.c
            @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return FreezeSettingsFragment.m91094k9(this.f151281a, menuItem);
            }
        });
        RadioGroup radioGroup = (RadioGroup) view.findViewById(C8207R.id.rgFreezeTypes);
        String[] strArrM91125h = this.f83992d.m91125h(requireContext());
        Integer value = this.f83992d.f84001b.getValue();
        Objects.requireNonNull(value);
        int iIntValue = value.intValue();
        int i11 = 0;
        while (true) {
            boolean z11 = true;
            if (i11 >= strArrM91125h.length) {
                break;
            }
            MaterialRadioButton materialRadioButton = new MaterialRadioButton(requireContext());
            materialRadioButton.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            int iApplyDimension = (int) TypedValue.applyDimension(1, 12.0f, getResources().getDisplayMetrics());
            materialRadioButton.setPadding(0, iApplyDimension, 0, iApplyDimension);
            materialRadioButton.setButtonDrawable(C8207R.drawable.selector_radio_button_check_mark);
            materialRadioButton.setLayoutDirection(1);
            materialRadioButton.setTextSize(16.0f);
            materialRadioButton.setTextColor(-13421773);
            materialRadioButton.setText(strArrM91125h[i11]);
            if (i11 != iIntValue) {
                z11 = false;
            }
            materialRadioButton.setChecked(z11);
            radioGroup.addView(materialRadioButton);
            i11++;
        }
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: yo.d
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i12) {
                FreezeSettingsFragment.m91100q9(this.f151284a, radioGroup2, i12);
            }
        });
        TextView textView = (TextView) view.findViewById(C8207R.id.tvPickImage);
        String string = getString(C8207R.string.user_upload_report_image);
        String string2 = getString(C8207R.string.user_upload_report_image_required);
        SpannableString spannableString = new SpannableString(string + string2);
        spannableString.setSpan(new ForegroundColorSpan(-6710887), string.length(), spannableString.length(), 33);
        int iIndexOf = string2.indexOf(42);
        if (iIndexOf != -1) {
            spannableString.setSpan(new ForegroundColorSpan(SupportMenu.CATEGORY_MASK), string.length() + iIndexOf, string.length() + iIndexOf + 1, 33);
        }
        textView.setText(spannableString);
        this.f83995g = (HorizontalScrollView) view.findViewById(C8207R.id.hsvImages);
        this.f83996h = (LinearLayout) view.findViewById(C8207R.id.imageViews);
        ((TextView) view.findViewById(C8207R.id.etText)).addTextChangedListener(new C22735a());
        m91089F9();
        m91108y9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
