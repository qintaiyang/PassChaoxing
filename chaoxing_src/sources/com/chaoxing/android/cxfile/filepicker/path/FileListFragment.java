package com.chaoxing.android.cxfile.filepicker.path;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ba.C2934b;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.C6273R;
import com.chaoxing.android.cxfile.filepicker.FilePickerViewModel;
import com.chaoxing.android.cxfile.filepicker.PickByBottomSheetDialog;
import com.chaoxing.android.cxfile.filepicker.path.FileAdapter;
import com.chaoxing.android.cxfile.filepicker.path.FileListFragment;
import com.chaoxing.android.cxfile.filepicker.path.FileListFragmentDirections;
import com.chaoxing.android.res.C6447R;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p619h9.C33609d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FileListFragment extends Fragment {

    /* renamed from: m */
    public static final String f19335m = "FileListFragment";

    /* renamed from: d */
    public FilePickerViewModel f19336d;

    /* renamed from: e */
    public String f19337e;

    /* renamed from: f */
    public Toolbar f19338f;

    /* renamed from: g */
    public TextView f19339g;

    /* renamed from: h */
    public TextView f19340h;

    /* renamed from: i */
    public FileAdapter f19341i;

    /* renamed from: j */
    public final View.OnClickListener f19342j = new ViewOnClickListenerC6282b();

    /* renamed from: k */
    public final PickByBottomSheetDialog.InterfaceC6266a f19343k = new C6283c();

    /* renamed from: l */
    public final FileAdapter.InterfaceC6278d f19344l = new C6284d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.path.FileListFragment$a */
    public class ViewOnApplyWindowInsetsListenerC6281a implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ Rect f19345a;

        /* renamed from: b */
        public final /* synthetic */ View f19346b;

        /* renamed from: c */
        public final /* synthetic */ Rect f19347c;

        public ViewOnApplyWindowInsetsListenerC6281a(Rect rect, View view, Rect rect2) {
            this.f19345a = rect;
            this.f19346b = view;
            this.f19347c = rect2;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsets onApplyWindowInsets(@NonNull View view, @NonNull WindowInsets windowInsets) {
            Rect rect = new Rect(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            Toolbar toolbar = FileListFragment.this.f19338f;
            Rect rect2 = this.f19345a;
            toolbar.setPadding(rect2.left, rect2.top + rect.top, rect2.right, rect2.bottom);
            View view2 = this.f19346b;
            Rect rect3 = this.f19347c;
            view2.setPadding(rect3.left + rect.left, rect3.top, rect3.right + rect.right, rect3.bottom);
            return windowInsets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.cxfile.filepicker.path.FileListFragment$b */
    public class ViewOnClickListenerC6282b implements View.OnClickListener {
        public ViewOnClickListenerC6282b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (view.getId() == C6273R.id.tvPickBy) {
                new PickByBottomSheetDialog(FileListFragment.this.requireContext(), C6273R.style.CxFilePicker_BottomSheetDialog).m22685g(1).m22684f(FileListFragment.this.f19343k).show();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.path.FileListFragment$c */
    public class C6283c implements PickByBottomSheetDialog.InterfaceC6266a {
        public C6283c() {
        }

        @Override // com.chaoxing.android.cxfile.filepicker.PickByBottomSheetDialog.InterfaceC6266a
        /* renamed from: a */
        public void mo22581a(int i11) throws Resources.NotFoundException {
            Navigation.findNavController(FileListFragment.this.f19339g).navigate(FileListFragmentDirections.m22751a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.path.FileListFragment$d */
    public class C6284d implements FileAdapter.InterfaceC6278d {
        public C6284d() {
        }

        @Override // com.chaoxing.android.cxfile.filepicker.path.FileAdapter.InterfaceC6278d
        /* renamed from: a */
        public void mo22729a(RecyclerView.ViewHolder viewHolder) {
            File file = FileListFragment.this.f19341i.m22722r(viewHolder.getAdapterPosition()).f128399a;
            try {
                if (file.isDirectory()) {
                    FileListFragmentDirections.PathFragmentFileListToPathFragmentFileList pathFragmentFileListToPathFragmentFileListM22752b = FileListFragmentDirections.m22752b();
                    pathFragmentFileListToPathFragmentFileListM22752b.m22754b(file.getAbsolutePath());
                    Navigation.findNavController(viewHolder.itemView).navigate(pathFragmentFileListToPathFragmentFileListM22752b);
                } else {
                    Intent intentM22676y = FileListFragment.this.f19336d.m22676y(FileListFragment.this.requireContext(), Uri.fromFile(file), file.getName());
                    if (intentM22676y != null) {
                        FileListFragment.this.startActivity(intentM22676y);
                    }
                }
            } catch (Exception e11) {
                C2934b.m4127k(FileListFragment.f19335m).m4157d("onItemClick: ", e11);
            }
        }

        @Override // com.chaoxing.android.cxfile.filepicker.path.FileAdapter.InterfaceC6278d
        /* renamed from: b */
        public void mo22730b(RecyclerView.ViewHolder viewHolder, boolean z11) {
            CxFile cxFileFromFile = CxFile.fromFile(FileListFragment.this.f19341i.m22722r(viewHolder.getAdapterPosition()).f128399a);
            if (!z11) {
                FileListFragment.this.f19336d.m22661H(cxFileFromFile);
                return;
            }
            Pair<Boolean, String> pairM22664m = FileListFragment.this.f19336d.m22664m(cxFileFromFile);
            if (((Boolean) pairM22664m.first).booleanValue()) {
                if (pairM22664m.second != null) {
                    Toast.makeText(FileListFragment.this.requireContext(), (CharSequence) pairM22664m.second, 0).show();
                    return;
                }
                return;
            }
            Pair<Boolean, String> pairM22665n = FileListFragment.this.f19336d.m22665n(cxFileFromFile);
            if (!((Boolean) pairM22665n.first).booleanValue()) {
                FileListFragment.this.f19336d.m22677z(cxFileFromFile);
            } else if (pairM22665n.second != null) {
                Toast.makeText(FileListFragment.this.requireContext(), (CharSequence) pairM22665n.second, 0).show();
            }
        }
    }

    private void initView(View view) {
        Toolbar toolbar = (Toolbar) view.findViewById(C6273R.id.toolbar);
        this.f19338f = toolbar;
        toolbar.setNavigationIcon(Navigation.findNavController(toolbar).getPreviousBackStackEntry() != null ? C6447R.mipmap.cx_ic_navigation_arrow_back_24dp : C6447R.mipmap.cx_ic_navigation_close_24dp);
        this.f19338f.setNavigationOnClickListener(new View.OnClickListener() { // from class: h9.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FileListFragment.m22731i9(this.f128401a, view2);
            }
        });
        TextView textView = (TextView) view.findViewById(C6273R.id.tvPickBy);
        this.f19339g = textView;
        textView.setOnClickListener(this.f19342j);
        if (Build.VERSION.SDK_INT >= 29) {
            this.f19339g.setVisibility(8);
        }
        this.f19340h = (TextView) view.findViewById(C6273R.id.tvPath);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C6273R.id.rvFiles);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        FileAdapter fileAdapter = new FileAdapter();
        this.f19341i = fileAdapter;
        fileAdapter.m22724t(this.f19344l);
        recyclerView.setAdapter(this.f19341i);
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m22732j9(FileListFragment fileListFragment, List list) {
        List<C33609d> listM22723s = fileListFragment.f19341i.m22723s();
        for (int i11 = 0; i11 < listM22723s.size(); i11++) {
            C33609d c33609d = listM22723s.get(i11);
            Iterator it = list.iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                if (Objects.equals(((CxFile) it.next()).uri().getPath(), c33609d.f128399a.getAbsolutePath())) {
                    z11 = true;
                }
            }
            if (z11 != c33609d.f128400b) {
                c33609d.f128400b = z11;
                Bundle bundle = new Bundle();
                bundle.putBoolean("picked", c33609d.f128400b);
                fileListFragment.f19341i.notifyItemChanged(i11, bundle);
            }
        }
    }

    /* renamed from: q9 */
    private void m22739q9(View view) {
        view.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC6281a(new Rect(this.f19338f.getPaddingLeft(), this.f19338f.getPaddingTop(), this.f19338f.getPaddingRight(), this.f19338f.getPaddingBottom()), view, new Rect(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom())));
    }

    /* renamed from: t9 */
    public final void m22742t9() {
        File fileM22668q = this.f19336d.m22668q(this.f19337e);
        String path = fileM22668q.getPath();
        if (path.startsWith("/storage/emulated/0")) {
            path = path.substring(19);
        }
        if (path.isEmpty()) {
            path = "/";
        }
        this.f19340h.setText(path);
        File[] fileArrListFiles = fileM22668q.listFiles();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    arrayList.add(new C33609d(file, this.f19336d.m22672u(file)));
                } else {
                    arrayList2.add(new C33609d(file, this.f19336d.m22672u(file)));
                }
            }
        }
        arrayList2.addAll(0, arrayList);
        this.f19341i.submitList(arrayList2);
    }

    /* renamed from: i9 */
    public static /* synthetic */ void m22731i9(FileListFragment fileListFragment, View view) {
        fileListFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        fileListFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: r9 */
    private boolean m22740r9() {
        if (ContextCompat.checkSelfPermission(requireContext(), "android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        return false;
    }

    /* renamed from: s9 */
    private void m22741s9() {
        if (!m22740r9()) {
            return;
        }
        m22742t9();
        this.f19336d.m22669r().observe(getViewLifecycleOwner(), new Observer() { // from class: h9.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FileListFragment.m22732j9(this.f128402a, (List) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f19336d = (FilePickerViewModel) new ViewModelProvider(requireActivity()).get(FilePickerViewModel.class);
        this.f19337e = FileListFragmentArgs.fromBundle(getArguments()).m22745c();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C6273R.layout.cxfile_picker_path_fragment_file_list, viewGroup, false);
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
        m22742t9();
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
        m22739q9(view);
        m22741s9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
