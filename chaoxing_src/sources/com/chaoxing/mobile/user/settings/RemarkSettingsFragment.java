package com.chaoxing.mobile.user.settings;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.util.TypedValueCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.user.bean.FollowStatus;
import com.chaoxing.mobile.user.settings.RemarkSettingsFragment;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.p267ui.PersonGroupFragment;
import com.google.android.material.button.MaterialButton;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import p678j9.C35109t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RemarkSettingsFragment extends Fragment {

    /* renamed from: d */
    public RemarkSettingsViewModel f84021d;

    /* renamed from: e */
    public Toolbar f84022e;

    /* renamed from: f */
    public View f84023f;

    /* renamed from: g */
    public EditText f84024g;

    /* renamed from: h */
    public ImageButton f84025h;

    /* renamed from: i */
    public EditText f84026i;

    /* renamed from: j */
    public ConstraintLayout f84027j;

    /* renamed from: k */
    public Flow f84028k;

    /* renamed from: l */
    public ConstraintLayout f84029l;

    /* renamed from: m */
    public Flow f84030m;

    /* renamed from: n */
    public final View.OnClickListener f84031n = new ViewOnClickListenerC22742a();

    /* renamed from: o */
    public final TextWatcher f84032o = new C22743b();

    /* renamed from: p */
    public final TextWatcher f84033p = new C22744c();

    /* renamed from: q */
    public final TextView.OnEditorActionListener f84034q = new C22745d();

    /* renamed from: r */
    public final View.OnKeyListener f84035r = new ViewOnKeyListenerC22746e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.user.settings.RemarkSettingsFragment$a */
    public class ViewOnClickListenerC22742a implements View.OnClickListener {
        public ViewOnClickListenerC22742a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnClear) {
                RemarkSettingsFragment.this.f84024g.setText("");
            } else if (id2 == C8207R.id.btnManageGroup) {
                Bundle bundle = new Bundle();
                bundle.putString("title", RemarkSettingsFragment.this.getString(C8207R.string.pcenter_message_my_Persongroup));
                C8107h.m31046a(RemarkSettingsFragment.this.requireActivity(), PersonGroupFragment.class, bundle);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.settings.RemarkSettingsFragment$b */
    public class C22743b implements TextWatcher {
        public C22743b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            RemarkSettingsFragment.this.f84025h.setVisibility(s11.length() > 0 ? 0 : 8);
            String strTrim = s11.toString().trim();
            if (Objects.equals(strTrim, RemarkSettingsFragment.this.f84021d.f84048h.getValue())) {
                return;
            }
            RemarkSettingsFragment.this.f84021d.f84048h.setValue(strTrim);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.settings.RemarkSettingsFragment$c */
    public class C22744c implements TextWatcher {
        public C22744c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String strTrim = s11.toString().trim();
            if (!Objects.equals(strTrim, RemarkSettingsFragment.this.f84021d.f84050j.getValue())) {
                RemarkSettingsFragment.this.f84021d.f84050j.setValue(strTrim);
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
    /* renamed from: com.chaoxing.mobile.user.settings.RemarkSettingsFragment$d */
    public class C22745d implements TextView.OnEditorActionListener {
        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (actionId == 6) {
                String strTrim = v11.getText().toString().trim();
                if (!strTrim.isEmpty()) {
                    if (RemarkSettingsFragment.this.f84021d.m91202o(strTrim)) {
                        C6518a.m23605j(RemarkSettingsFragment.this.requireContext(), C8207R.string.user_toast_group_already_exists).m23623s();
                        return false;
                    }
                    RemarkSettingsFragment.this.f84021d.m91198k(strTrim);
                    v11.setText("");
                    return true;
                }
            }
            return false;
        }

        public C22745d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.settings.RemarkSettingsFragment$e */
    public class ViewOnKeyListenerC22746e implements View.OnKeyListener {
        public ViewOnKeyListenerC22746e() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View v11, int keyCode, KeyEvent event) {
            if (keyCode != 67 || event.getAction() != 0 || !RemarkSettingsFragment.this.f84026i.getText().toString().isEmpty()) {
                return false;
            }
            RemarkSettingsFragment.this.f84021d.m91210w(null);
            return true;
        }
    }

    /* renamed from: G9 */
    private void m91155G9() {
        this.f84021d.m91207t();
        this.f84021d.m91208u();
        this.f84021d.m91205r();
        this.f84021d.m91206s();
    }

    /* renamed from: H9 */
    public static RemarkSettingsFragment m91156H9(RemarkSettingsParams params) {
        RemarkSettingsFragment remarkSettingsFragment = new RemarkSettingsFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", params);
        remarkSettingsFragment.setArguments(bundle);
        return remarkSettingsFragment;
    }

    /* renamed from: J9 */
    private void m91157J9() {
        this.f84021d.f84052l.setValue(Boolean.TRUE);
        if (this.f84021d.f84043c.getValue() != null) {
            m91161Q9();
        } else {
            this.f84021d.m91209v().observe(getViewLifecycleOwner(), new Observer() { // from class: yo.g0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    RemarkSettingsFragment.m91176w9(this.f151298a, (C35109t) obj);
                }
            });
        }
    }

    /* renamed from: N9 */
    private void m91158N9() {
        final Rect rect = new Rect(this.f84022e.getPaddingStart(), this.f84022e.getPaddingTop(), this.f84022e.getPaddingEnd(), this.f84022e.getPaddingBottom());
        final Rect rect2 = new Rect(requireView().getPaddingStart(), requireView().getPaddingTop(), requireView().getPaddingEnd(), requireView().getPaddingBottom());
        ViewCompat.setOnApplyWindowInsetsListener(requireView(), new OnApplyWindowInsetsListener() { // from class: yo.i0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return RemarkSettingsFragment.m91171r9(this.f151304a, rect, rect2, view, windowInsetsCompat);
            }
        });
    }

    /* renamed from: O9 */
    private void m91159O9() {
        this.f84022e.setTitle(this.f84021d.m91201n() ? C8207R.string.personal_info_settings_remark : C8207R.string.personal_info_settings_group);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    /* renamed from: P9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m91160P9() {
        boolean z11;
        this.f84022e.getMenu().clear();
        if (this.f84021d.f84051k.getValue() == Boolean.TRUE) {
            Boolean value = this.f84021d.f84052l.getValue();
            Objects.requireNonNull(value);
            z11 = !value.booleanValue();
        }
        SpannableString spannableString = new SpannableString(getResources().getString(C8207R.string.commen_Save));
        spannableString.setSpan(new ForegroundColorSpan(z11 ? -16737793 : -6710887), 0, spannableString.length(), 0);
        MenuItem menuItemAdd = this.f84022e.getMenu().add(0, C8207R.id.cx_menu_item1, 0, spannableString);
        menuItemAdd.setShowAsAction(2);
        menuItemAdd.setEnabled(z11);
    }

    /* renamed from: Q9 */
    private void m91161Q9() {
        this.f84021d.m91211x().observe(getViewLifecycleOwner(), new Observer() { // from class: yo.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RemarkSettingsFragment.m91174u9(this.f151294a, (C35109t) obj);
            }
        });
    }

    /* renamed from: q9 */
    public static /* synthetic */ void m91170q9(RemarkSettingsFragment remarkSettingsFragment) {
        if (remarkSettingsFragment.f84026i.isFocused()) {
            return;
        }
        remarkSettingsFragment.f84024g.requestFocus();
        ((InputMethodManager) remarkSettingsFragment.requireContext().getSystemService("input_method")).showSoftInput(remarkSettingsFragment.f84024g, 1);
    }

    /* renamed from: t9 */
    public static /* synthetic */ void m91173t9(RemarkSettingsFragment remarkSettingsFragment, String str) {
        if (remarkSettingsFragment.f84024g.getText().length() == 0) {
            remarkSettingsFragment.f84024g.setText(str);
            EditText editText = remarkSettingsFragment.f84024g;
            editText.setSelection(editText.length());
        }
    }

    /* renamed from: u9 */
    public static /* synthetic */ void m91174u9(RemarkSettingsFragment remarkSettingsFragment, C35109t c35109t) {
        remarkSettingsFragment.f84021d.f84052l.setValue(Boolean.FALSE);
        if (c35109t.isSuccessful()) {
            if (((ResponseData) c35109t.m139286g()).status == 1) {
                remarkSettingsFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
            } else {
                C6518a.m23606k(remarkSettingsFragment.requireContext(), ((ResponseData) c35109t.m139286g()).message).m23623s();
            }
        }
    }

    /* renamed from: E9 */
    public final int m91180E9(ConstraintLayout layout, Flow flow) {
        HashSet hashSet = new HashSet();
        for (int i11 : flow.getReferencedIds()) {
            View viewById = layout.getViewById(i11);
            if (viewById != null) {
                hashSet.add(Integer.valueOf(viewById.getTop()));
            }
        }
        return hashSet.size();
    }

    /* renamed from: I9 */
    public final void m91181I9() {
        this.f84021d.f84044d.observe(getViewLifecycleOwner(), new Observer() { // from class: yo.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RemarkSettingsFragment.m91167n9(this.f151374a, (FollowStatus) obj);
            }
        });
        this.f84021d.f84045e.observe(getViewLifecycleOwner(), new Observer() { // from class: yo.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RemarkSettingsFragment.m91173t9(this.f151276a, (String) obj);
            }
        });
        this.f84021d.f84049i.observe(getViewLifecycleOwner(), new Observer() { // from class: yo.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RemarkSettingsFragment.m91166m9(this.f151279a, (List) obj);
            }
        });
        this.f84021d.f84047g.observe(getViewLifecycleOwner(), new Observer() { // from class: yo.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f151282a.m91183L9();
            }
        });
        this.f84021d.f84051k.observe(getViewLifecycleOwner(), new Observer() { // from class: yo.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f151285a.m91160P9();
            }
        });
        this.f84021d.f84052l.observe(getViewLifecycleOwner(), new Observer() { // from class: yo.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f151290a.m91160P9();
            }
        });
    }

    /* renamed from: K9 */
    public final void m91182K9() {
        int childCount = this.f84027j.getChildCount();
        if (childCount > 1) {
            this.f84027j.removeViews(1, childCount - 1);
        }
        List<PersonGroup> value = this.f84021d.f84049i.getValue();
        Objects.requireNonNull(value);
        List<PersonGroup> list = value;
        int[] iArr = new int[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            final PersonGroup personGroup = list.get(i11);
            MaterialButton materialButton = (MaterialButton) LayoutInflater.from(requireContext()).inflate(C8207R.layout.item_remark_group, (ViewGroup) this.f84027j, false);
            materialButton.setId(View.generateViewId());
            materialButton.setText(personGroup.getName());
            materialButton.setTextColor(-1);
            materialButton.setIcon(ResourcesCompat.getDrawable(getResources(), C8207R.drawable.user_mark_del, null));
            materialButton.setIconTint(ColorStateList.valueOf(-1));
            materialButton.setBackgroundTintList(ColorStateList.valueOf(-16737793));
            materialButton.setOnClickListener(new View.OnClickListener() { // from class: yo.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RemarkSettingsFragment.m91172s9(this.f151363a, personGroup, view);
                }
            });
            this.f84027j.addView(materialButton);
            iArr[i11] = materialButton.getId();
        }
        this.f84028k.setReferencedIds(iArr);
    }

    /* renamed from: L9 */
    public final void m91183L9() {
        int childCount = this.f84029l.getChildCount();
        if (childCount > 1) {
            this.f84029l.removeViews(1, childCount - 1);
        }
        List<PersonGroup> value = this.f84021d.f84047g.getValue();
        Objects.requireNonNull(value);
        List<PersonGroup> list = value;
        int[] iArr = new int[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            final PersonGroup personGroup = list.get(i11);
            boolean zM91202o = this.f84021d.m91202o(personGroup.getName());
            MaterialButton materialButton = (MaterialButton) LayoutInflater.from(requireContext()).inflate(C8207R.layout.item_remark_group, (ViewGroup) this.f84029l, false);
            materialButton.setId(View.generateViewId());
            materialButton.setText(personGroup.getName());
            materialButton.setTextColor(zM91202o ? -1 : -10066330);
            materialButton.setBackgroundTintList(ColorStateList.valueOf(zM91202o ? -16737793 : -1));
            if (zM91202o) {
                materialButton.setOnClickListener(new View.OnClickListener() { // from class: yo.k0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RemarkSettingsFragment.m91165l9(this.f151315a, personGroup, view);
                    }
                });
            } else {
                materialButton.setOnClickListener(new View.OnClickListener() { // from class: yo.l0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RemarkSettingsFragment.m91179z9(this.f151319a, personGroup, view);
                    }
                });
            }
            this.f84029l.addView(materialButton);
            iArr[i11] = materialButton.getId();
        }
        this.f84030m.setReferencedIds(iArr);
    }

    /* renamed from: M9 */
    public final void m91184M9() {
        int childCount = this.f84027j.getChildCount();
        boolean z11 = false;
        int right = childCount > 1 ? this.f84027j.getChildAt(childCount - 1).getRight() : 0;
        if (childCount > 1 && ((this.f84027j.getWidth() - this.f84027j.getPaddingStart()) - this.f84027j.getPaddingEnd()) - right < TypedValueCompat.dpToPx(120.0f, getResources().getDisplayMetrics())) {
            z11 = true;
        }
        int iDpToPx = (int) TypedValueCompat.dpToPx(8.0f, getResources().getDisplayMetrics());
        int paddingStart = (childCount == 1 || z11 || right == 0) ? this.f84027j.getPaddingStart() : right + iDpToPx;
        int iM91180E9 = m91180E9(this.f84027j, this.f84028k);
        if (z11) {
            iM91180E9++;
        }
        this.f84026i.setPadding(paddingStart, iM91180E9 <= 1 ? this.f84027j.getPaddingTop() : z11 ? (this.f84027j.getHeight() - this.f84027j.getPaddingBottom()) + iDpToPx : (this.f84027j.getHeight() - this.f84027j.getPaddingBottom()) - ((int) TypedValueCompat.dpToPx(21.7f, getResources().getDisplayMetrics())), (int) TypedValueCompat.dpToPx(16.0f, getResources().getDisplayMetrics()), (int) TypedValueCompat.dpToPx(8.0f, getResources().getDisplayMetrics()));
    }

    /* renamed from: F9 */
    private void m91154F9() {
        m91181I9();
    }

    /* renamed from: i9 */
    public static /* synthetic */ void m91162i9(RemarkSettingsFragment remarkSettingsFragment, View view) {
        remarkSettingsFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        remarkSettingsFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: k9 */
    public static /* synthetic */ boolean m91164k9(RemarkSettingsFragment remarkSettingsFragment, MenuItem menuItem) {
        remarkSettingsFragment.getClass();
        if (menuItem.getItemId() == C8207R.id.cx_menu_item1) {
            remarkSettingsFragment.m91157J9();
            return true;
        }
        return false;
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m91165l9(RemarkSettingsFragment remarkSettingsFragment, PersonGroup personGroup, View view) {
        remarkSettingsFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        remarkSettingsFragment.f84021d.m91210w(personGroup.getName());
        if (!remarkSettingsFragment.f84026i.hasFocus()) {
            remarkSettingsFragment.f84026i.requestFocus();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: m9 */
    public static /* synthetic */ void m91166m9(RemarkSettingsFragment remarkSettingsFragment, List list) {
        remarkSettingsFragment.m91182K9();
        remarkSettingsFragment.m91183L9();
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m91167n9(final RemarkSettingsFragment remarkSettingsFragment, FollowStatus followStatus) {
        remarkSettingsFragment.m91159O9();
        if (remarkSettingsFragment.f84021d.m91201n()) {
            remarkSettingsFragment.f84023f.setVisibility(0);
            remarkSettingsFragment.f84024g.post(new Runnable() { // from class: yo.h0
                @Override // java.lang.Runnable
                public final void run() {
                    RemarkSettingsFragment.m91170q9(this.f151301a);
                }
            });
        } else {
            remarkSettingsFragment.f84023f.setVisibility(8);
        }
    }

    /* renamed from: r9 */
    public static /* synthetic */ WindowInsetsCompat m91171r9(RemarkSettingsFragment remarkSettingsFragment, Rect rect, Rect rect2, View view, WindowInsetsCompat windowInsetsCompat) {
        remarkSettingsFragment.getClass();
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Insets insets2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.displayCutout());
        remarkSettingsFragment.f84022e.setPadding(rect.left, rect.top + insets.f152649top, rect.right, rect.bottom);
        remarkSettingsFragment.requireView().setPadding(rect2.left + insets2.left, rect2.top, rect2.right + insets2.right, rect2.bottom + insets.bottom);
        return windowInsetsCompat;
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m91172s9(RemarkSettingsFragment remarkSettingsFragment, PersonGroup personGroup, View view) {
        remarkSettingsFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        remarkSettingsFragment.f84021d.m91210w(personGroup.getName());
        if (!remarkSettingsFragment.f84026i.hasFocus()) {
            remarkSettingsFragment.f84026i.requestFocus();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: v9 */
    public static /* synthetic */ void m91175v9(RemarkSettingsFragment remarkSettingsFragment, View view) {
        remarkSettingsFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        ((InputMethodManager) remarkSettingsFragment.requireContext().getSystemService("input_method")).hideSoftInputFromWindow(remarkSettingsFragment.requireView().getWindowToken(), 0);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: w9 */
    public static /* synthetic */ void m91176w9(RemarkSettingsFragment remarkSettingsFragment, C35109t c35109t) {
        remarkSettingsFragment.getClass();
        if (c35109t.isSuccessful()) {
            if (((ResponseData) c35109t.m139286g()).status == 1) {
                remarkSettingsFragment.m91161Q9();
            } else {
                C6518a.m23606k(remarkSettingsFragment.requireContext(), ((ResponseData) c35109t.m139286g()).message).m23623s();
            }
        }
    }

    /* renamed from: z9 */
    public static /* synthetic */ void m91179z9(RemarkSettingsFragment remarkSettingsFragment, PersonGroup personGroup, View view) {
        remarkSettingsFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        remarkSettingsFragment.f84021d.m91198k(personGroup.getName());
        if (!remarkSettingsFragment.f84026i.hasFocus()) {
            remarkSettingsFragment.f84026i.requestFocus();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RemarkSettingsParams remarkSettingsParams = (RemarkSettingsParams) requireArguments().getParcelable("params");
        RemarkSettingsViewModel remarkSettingsViewModel = (RemarkSettingsViewModel) new ViewModelProvider(this).get(RemarkSettingsViewModel.class);
        this.f84021d = remarkSettingsViewModel;
        remarkSettingsViewModel.m91212y(remarkSettingsParams);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_remark_settings, container, false);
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
        m91155G9();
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
        this.f84022e = toolbar;
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: yo.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RemarkSettingsFragment.m91162i9(this.f151323a, view2);
            }
        });
        this.f84022e.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: yo.n0
            @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return RemarkSettingsFragment.m91164k9(this.f151325a, menuItem);
            }
        });
        view.findViewById(C8207R.id.contentLayout).setOnClickListener(new View.OnClickListener() { // from class: yo.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RemarkSettingsFragment.m91175v9(this.f151328a, view2);
            }
        });
        View viewFindViewById = view.findViewById(C8207R.id.remarkLayout);
        this.f84023f = viewFindViewById;
        viewFindViewById.setVisibility(8);
        EditText editText = (EditText) view.findViewById(C8207R.id.etRemark);
        this.f84024g = editText;
        editText.addTextChangedListener(this.f84032o);
        ImageButton imageButton = (ImageButton) view.findViewById(C8207R.id.btnClear);
        this.f84025h = imageButton;
        imageButton.setOnClickListener(this.f84031n);
        EditText editText2 = (EditText) view.findViewById(C8207R.id.etGroup);
        this.f84026i = editText2;
        editText2.addTextChangedListener(this.f84033p);
        this.f84026i.setOnEditorActionListener(this.f84034q);
        this.f84026i.setOnKeyListener(this.f84035r);
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(C8207R.id.addedGroupsLayout);
        this.f84027j = constraintLayout;
        this.f84028k = (Flow) constraintLayout.findViewById(C8207R.id.addedGroupsFlow);
        this.f84027j.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: yo.y
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                RemarkSettingsFragment remarkSettingsFragment = this.f151366a;
                remarkSettingsFragment.f84027j.post(new Runnable() { // from class: yo.j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f151312a.m91184M9();
                    }
                });
            }
        });
        ((Button) view.findViewById(C8207R.id.btnManageGroup)).setOnClickListener(this.f84031n);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(C8207R.id.allGroupsLayout);
        this.f84029l = constraintLayout2;
        this.f84030m = (Flow) constraintLayout2.findViewById(C8207R.id.allGroupsFlow);
        m91158N9();
        m91154F9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
