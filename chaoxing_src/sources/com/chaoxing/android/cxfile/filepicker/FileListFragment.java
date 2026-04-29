package com.chaoxing.android.cxfile.filepicker;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ba.C2934b;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FileAdapter;
import com.chaoxing.android.cxfile.filepicker.FileListFragment;
import com.google.android.material.divider.MaterialDividerItemDecoration;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p601g9.C33299h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FileListFragment extends Fragment {

    /* renamed from: j */
    public static final String f19226j = "FileListFragment";

    /* renamed from: d */
    public FilePickerViewModel f19227d;

    /* renamed from: e */
    public String f19228e;

    /* renamed from: f */
    public Category f19229f;

    /* renamed from: g */
    public Toolbar f19230g;

    /* renamed from: h */
    public FileAdapter f19231h;

    /* renamed from: i */
    public final FileAdapter.InterfaceC6253d f19232i = new C6255b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.FileListFragment$a */
    public class ViewOnApplyWindowInsetsListenerC6254a implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ Rect f19233a;

        /* renamed from: b */
        public final /* synthetic */ View f19234b;

        /* renamed from: c */
        public final /* synthetic */ Rect f19235c;

        public ViewOnApplyWindowInsetsListenerC6254a(Rect rect, View view, Rect rect2) {
            this.f19233a = rect;
            this.f19234b = view;
            this.f19235c = rect2;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsets onApplyWindowInsets(@NonNull View view, @NonNull WindowInsets windowInsets) {
            Rect rect = new Rect(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            Toolbar toolbar = FileListFragment.this.f19230g;
            Rect rect2 = this.f19233a;
            toolbar.setPadding(rect2.left, rect2.top + rect.top, rect2.right, rect2.bottom);
            View view2 = this.f19234b;
            Rect rect3 = this.f19235c;
            view2.setPadding(rect3.left + rect.left, rect3.top, rect3.right + rect.right, rect3.bottom);
            return windowInsets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.FileListFragment$b */
    public class C6255b implements FileAdapter.InterfaceC6253d {
        public C6255b() {
        }

        @Override // com.chaoxing.android.cxfile.filepicker.FileAdapter.InterfaceC6253d
        /* renamed from: a */
        public void mo22601a(RecyclerView.ViewHolder viewHolder) {
            CxFile cxFile = FileListFragment.this.f19231h.m22593q(viewHolder.getAdapterPosition()).f127767a;
            try {
                Intent intentM22676y = FileListFragment.this.f19227d.m22676y(FileListFragment.this.requireContext(), cxFile.uri(), cxFile.name());
                if (intentM22676y != null) {
                    FileListFragment.this.startActivity(intentM22676y);
                }
            } catch (Exception e11) {
                C2934b.m4127k(FileListFragment.f19226j).m4157d("onItemClick: ", e11);
            }
        }

        @Override // com.chaoxing.android.cxfile.filepicker.FileAdapter.InterfaceC6253d
        /* renamed from: b */
        public void mo22602b(RecyclerView.ViewHolder viewHolder, boolean z11) {
            CxFile cxFile = FileListFragment.this.f19231h.m22593q(viewHolder.getAdapterPosition()).f127767a;
            if (!z11) {
                FileListFragment.this.f19227d.m22661H(cxFile);
                return;
            }
            Pair<Boolean, String> pairM22664m = FileListFragment.this.f19227d.m22664m(cxFile);
            if (((Boolean) pairM22664m.first).booleanValue()) {
                if (pairM22664m.second != null) {
                    Toast.makeText(FileListFragment.this.requireContext(), (CharSequence) pairM22664m.second, 0).show();
                    return;
                }
                return;
            }
            Pair<Boolean, String> pairM22665n = FileListFragment.this.f19227d.m22665n(cxFile);
            if (!((Boolean) pairM22665n.first).booleanValue()) {
                FileListFragment.this.f19227d.m22677z(cxFile);
            } else if (pairM22665n.second != null) {
                Toast.makeText(FileListFragment.this.requireContext(), (CharSequence) pairM22665n.second, 0).show();
            }
        }
    }

    private void initView(View view) {
        Toolbar toolbar = (Toolbar) view.findViewById(C6273R.id.toolbar);
        this.f19230g = toolbar;
        toolbar.setTitle(this.f19228e);
        this.f19230g.setNavigationOnClickListener(new View.OnClickListener() { // from class: g9.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FileListFragment.m22605k9(this.f127774a, view2);
            }
        });
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C6273R.id.rvFiles);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setHasFixedSize(true);
        MaterialDividerItemDecoration materialDividerItemDecoration = new MaterialDividerItemDecoration(requireContext(), 1);
        materialDividerItemDecoration.setDividerThickness(1);
        materialDividerItemDecoration.setDividerColor(-1315861);
        materialDividerItemDecoration.setLastItemDecorated(false);
        materialDividerItemDecoration.setDividerInsetStart((int) TypedValue.applyDimension(1, 97.0f, getResources().getDisplayMetrics()));
        recyclerView.addItemDecoration(materialDividerItemDecoration);
        FileAdapter fileAdapter = new FileAdapter();
        this.f19231h = fileAdapter;
        fileAdapter.m22598v(this.f19232i);
        recyclerView.setAdapter(this.f19231h);
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m22606l9(FileListFragment fileListFragment, List list) {
        List<C33299h> listM22594r = fileListFragment.f19231h.m22594r();
        for (int i11 = 0; i11 < listM22594r.size(); i11++) {
            C33299h c33299h = listM22594r.get(i11);
            Iterator it = list.iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                if (Objects.equals(((CxFile) it.next()).uri(), c33299h.f127767a.uri())) {
                    z11 = true;
                }
            }
            if (z11 != c33299h.f127768b) {
                c33299h.f127768b = z11;
                Bundle bundle = new Bundle();
                bundle.putBoolean("picked", c33299h.f127768b);
                fileListFragment.f19231h.notifyItemChanged(i11, bundle);
            }
        }
    }

    /* renamed from: q9 */
    private void m22611q9(View view) {
        view.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC6254a(new Rect(this.f19230g.getPaddingLeft(), this.f19230g.getPaddingTop(), this.f19230g.getPaddingRight(), this.f19230g.getPaddingBottom()), view, new Rect(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom())));
    }

    /* renamed from: s9 */
    public final void m22613s9() {
        this.f19227d.m22663l(this.f19229f).observe(getViewLifecycleOwner(), new Observer() { // from class: g9.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FileListFragment.m22604j9(this.f127775a, (List) obj);
            }
        });
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m22604j9(FileListFragment fileListFragment, List list) {
        fileListFragment.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CxFile cxFile = (CxFile) it.next();
            arrayList.add(new C33299h(cxFile, fileListFragment.f19227d.m22671t(cxFile)));
        }
        fileListFragment.f19231h.submitList(arrayList);
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m22605k9(FileListFragment fileListFragment, View view) {
        fileListFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        fileListFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: r9 */
    private void m22612r9() {
        requireView().postDelayed(new Runnable() { // from class: g9.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f127772a.m22613s9();
            }
        }, 330L);
        this.f19227d.m22669r().observe(getViewLifecycleOwner(), new Observer() { // from class: g9.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FileListFragment.m22606l9(this.f127773a, (List) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f19227d = (FilePickerViewModel) new ViewModelProvider(requireActivity()).get(FilePickerViewModel.class);
        this.f19228e = FileListFragmentArgs.fromBundle(getArguments()).m22617d();
        this.f19229f = FileListFragmentArgs.fromBundle(getArguments()).m22616c();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C6273R.layout.cxfile_picker_fragment_file_list, viewGroup, false);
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
        m22611q9(view);
        m22612r9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
