package com.chaoxing.android.cxfile.filepicker;

import android.content.ClipData;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.documentfile.provider.DocumentFile;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.CategoryAdapter;
import com.chaoxing.android.cxfile.filepicker.CategoryListFragment;
import com.chaoxing.android.cxfile.filepicker.PickByBottomSheetDialog;
import com.google.android.material.divider.MaterialDividerItemDecoration;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p601g9.C33287b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CategoryListFragment extends Fragment {

    /* renamed from: d */
    public FilePickerViewModel f19196d;

    /* renamed from: e */
    public ActivityResultLauncher<Intent> f19197e;

    /* renamed from: f */
    public Toolbar f19198f;

    /* renamed from: g */
    public TextView f19199g;

    /* renamed from: h */
    public List<C33287b> f19200h;

    /* renamed from: i */
    public CategoryAdapter f19201i;

    /* renamed from: j */
    public final View.OnClickListener f19202j = new ViewOnClickListenerC6246b();

    /* renamed from: k */
    public final PickByBottomSheetDialog.InterfaceC6266a f19203k = new C6247c();

    /* renamed from: l */
    public final CategoryAdapter.InterfaceC6243a f19204l = new C6248d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.CategoryListFragment$a */
    public class ViewOnApplyWindowInsetsListenerC6245a implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ Rect f19205a;

        /* renamed from: b */
        public final /* synthetic */ View f19206b;

        /* renamed from: c */
        public final /* synthetic */ Rect f19207c;

        public ViewOnApplyWindowInsetsListenerC6245a(Rect rect, View view, Rect rect2) {
            this.f19205a = rect;
            this.f19206b = view;
            this.f19207c = rect2;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsets onApplyWindowInsets(@NonNull View view, @NonNull WindowInsets windowInsets) {
            Rect rect = new Rect(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            Toolbar toolbar = CategoryListFragment.this.f19198f;
            Rect rect2 = this.f19205a;
            toolbar.setPadding(rect2.left, rect.top + rect2.top, rect2.right, rect2.bottom);
            View view2 = this.f19206b;
            Rect rect3 = this.f19207c;
            view2.setPadding(rect3.left + rect.left, rect3.top, rect3.right + rect.right, rect3.bottom);
            return windowInsets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.cxfile.filepicker.CategoryListFragment$b */
    public class ViewOnClickListenerC6246b implements View.OnClickListener {
        public ViewOnClickListenerC6246b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (view.getId() == C6273R.id.tvPickBy) {
                new PickByBottomSheetDialog(CategoryListFragment.this.requireContext(), C6273R.style.CxFilePicker_BottomSheetDialog).m22685g(0).m22684f(CategoryListFragment.this.f19203k).show();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.CategoryListFragment$c */
    public class C6247c implements PickByBottomSheetDialog.InterfaceC6266a {
        public C6247c() {
        }

        @Override // com.chaoxing.android.cxfile.filepicker.PickByBottomSheetDialog.InterfaceC6266a
        /* renamed from: a */
        public void mo22581a(int i11) throws Resources.NotFoundException {
            Navigation.findNavController(CategoryListFragment.this.f19199g).navigate(CategoryListFragmentDirections.m22583b());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.CategoryListFragment$d */
    public class C6248d implements CategoryAdapter.InterfaceC6243a {
        public C6248d() {
        }

        @Override // com.chaoxing.android.cxfile.filepicker.CategoryAdapter.InterfaceC6243a
        /* renamed from: a */
        public void mo22568a(RecyclerView.ViewHolder viewHolder, C33287b c33287b) throws Resources.NotFoundException {
            if (c33287b.f127747a == Category.DEVICE) {
                CategoryListFragment.this.m22580s9();
            } else {
                Navigation.findNavController(viewHolder.itemView).navigate(CategoryListFragmentDirections.m22582a(CategoryListFragment.this.getString(c33287b.f127749c), c33287b.f127747a));
            }
        }
    }

    /* renamed from: i9 */
    public static /* synthetic */ void m22569i9(CategoryListFragment categoryListFragment, List list) {
        for (int i11 = 0; i11 < categoryListFragment.f19200h.size(); i11++) {
            C33287b c33287b = categoryListFragment.f19200h.get(i11);
            Category category = c33287b.f127747a;
            if (category != Category.DEVICE) {
                int iM22662k = categoryListFragment.f19196d.m22662k(category);
                if (c33287b.m135070a() != iM22662k) {
                    c33287b.m135071b(iM22662k);
                    Bundle bundle = new Bundle();
                    bundle.putInt("fileCount", iM22662k);
                    categoryListFragment.f19201i.notifyItemChanged(i11, bundle);
                }
            }
        }
    }

    private void initView(View view) {
        Toolbar toolbar = (Toolbar) view.findViewById(C6273R.id.toolbar);
        this.f19198f = toolbar;
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: g9.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CategoryListFragment.m22571k9(this.f127757a, view2);
            }
        });
        TextView textView = (TextView) view.findViewById(C6273R.id.tvPickBy);
        this.f19199g = textView;
        textView.setOnClickListener(this.f19202j);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            this.f19199g.setVisibility(8);
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C6273R.id.rvCategories);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        MaterialDividerItemDecoration materialDividerItemDecoration = new MaterialDividerItemDecoration(requireContext(), 1);
        materialDividerItemDecoration.setDividerThickness(1);
        materialDividerItemDecoration.setDividerColor(-1315861);
        materialDividerItemDecoration.setLastItemDecorated(true);
        materialDividerItemDecoration.setDividerInsetStart((int) TypedValue.applyDimension(1, 65.0f, getResources().getDisplayMetrics()));
        recyclerView.addItemDecoration(materialDividerItemDecoration);
        ArrayList arrayList = new ArrayList();
        this.f19200h = arrayList;
        arrayList.add(new C33287b(Category.IMAGE, C6273R.mipmap.cxfile_picker_category_image_40, C6273R.string.cxfile_picker_category_image, 0));
        this.f19200h.add(new C33287b(Category.VIDEO, C6273R.mipmap.cxfile_picker_category_video_40, C6273R.string.cxfile_picker_category_video, 0));
        this.f19200h.add(new C33287b(Category.AUDIO, C6273R.mipmap.cxfile_picker_category_audio_40, C6273R.string.cxfile_picker_category_audio, 0));
        if (i11 < 29) {
            this.f19200h.add(new C33287b(Category.DOCUMENT, C6273R.mipmap.cxfile_picker_category_document_40, C6273R.string.cxfile_picker_category_document, 0));
            this.f19200h.add(new C33287b(Category.APK, C6273R.mipmap.cxfile_picker_category_apk_40, C6273R.string.cxfile_picker_category_apk, 0));
            this.f19200h.add(new C33287b(Category.ZIP, C6273R.mipmap.cxfile_picker_category_zip_40, C6273R.string.cxfile_picker_category_zip, 0));
        }
        this.f19200h.add(new C33287b(Category.DEVICE, C6273R.mipmap.cxfile_picker_devices_72, C6273R.string.cxfile_picker_category_device_file));
        CategoryAdapter categoryAdapter = new CategoryAdapter(this.f19200h);
        this.f19201i = categoryAdapter;
        categoryAdapter.m22567o(this.f19204l);
        recyclerView.setAdapter(this.f19201i);
    }

    /* renamed from: t9 */
    private void m22578t9() {
        this.f19197e = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: g9.c
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                CategoryListFragment.m22570j9(this.f127752a, (ActivityResult) obj);
            }
        });
    }

    /* renamed from: p9 */
    public final void m22579p9(View view) {
        view.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC6245a(new Rect(this.f19198f.getPaddingLeft(), this.f19198f.getPaddingTop(), this.f19198f.getPaddingRight(), this.f19198f.getPaddingBottom()), view, new Rect(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom())));
    }

    /* renamed from: s9 */
    public final void m22580s9() {
        PickOptions pickOptionsM22667p = this.f19196d.m22667p();
        String[] strArr = pickOptionsM22667p.mimeTypes;
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType((strArr == null || strArr.length != 1) ? "*/*" : strArr[0]);
        if (strArr != null && strArr.length > 0) {
            intent.putExtra("android.intent.extra.MIME_TYPES", strArr);
        }
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", pickOptionsM22667p.quantityLimit != 1);
        this.f19197e.launch(intent);
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m22570j9(CategoryListFragment categoryListFragment, ActivityResult activityResult) {
        DocumentFile documentFileFromSingleUri;
        categoryListFragment.getClass();
        if (activityResult.getResultCode() == -1) {
            ArrayList arrayList = new ArrayList();
            if (activityResult.getData() != null) {
                if (activityResult.getData().getData() != null) {
                    DocumentFile documentFileFromSingleUri2 = DocumentFile.fromSingleUri(categoryListFragment.requireContext(), activityResult.getData().getData());
                    if (documentFileFromSingleUri2 != null) {
                        categoryListFragment.requireContext().getContentResolver().takePersistableUriPermission(documentFileFromSingleUri2.getUri(), 1);
                        arrayList.add(CxFile.fromFile(documentFileFromSingleUri2));
                    }
                } else if (activityResult.getData().getClipData() != null) {
                    ClipData clipData = activityResult.getData().getClipData();
                    for (int i11 = 0; i11 < clipData.getItemCount(); i11++) {
                        ClipData.Item itemAt = clipData.getItemAt(i11);
                        if (itemAt != null && itemAt.getUri() != null && (documentFileFromSingleUri = DocumentFile.fromSingleUri(categoryListFragment.requireContext(), itemAt.getUri())) != null) {
                            categoryListFragment.requireContext().getContentResolver().takePersistableUriPermission(documentFileFromSingleUri.getUri(), 1);
                            arrayList.add(CxFile.fromFile(documentFileFromSingleUri));
                        }
                    }
                }
            }
            categoryListFragment.f19196d.m22654A(arrayList);
            new PickedFileListDialogFragment().show(categoryListFragment.getChildFragmentManager(), "PickedListDialogFragment");
        }
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m22571k9(CategoryListFragment categoryListFragment, View view) {
        categoryListFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        categoryListFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: q9 */
    private boolean m22576q9() {
        if (ContextCompat.checkSelfPermission(requireContext(), "android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        return false;
    }

    /* renamed from: r9 */
    private void m22577r9() {
        if (!m22576q9()) {
            return;
        }
        this.f19196d.m22674w().observe(getViewLifecycleOwner(), new Observer() { // from class: g9.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CategoryListFragment.m22569i9(this.f127754a, (List) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f19196d = (FilePickerViewModel) new ViewModelProvider(requireActivity()).get(FilePickerViewModel.class);
        m22578t9();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C6273R.layout.cxfile_picker_fragment_category_list, viewGroup, false);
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
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        initView(view);
        m22579p9(view);
        m22577r9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
