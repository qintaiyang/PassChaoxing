package com.chaoxing.android.cxfile.filepicker;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.PickedFileAdapter;
import com.chaoxing.android.cxfile.filepicker.PickedFileListDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.button.MaterialButton;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p601g9.C33300h0;
import p601g9.C33302i0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PickedFileListDialogFragment extends BottomSheetDialogFragment {

    /* renamed from: o */
    public static final String f19304o = "PickedFileListDialogFragment";

    /* renamed from: d */
    public FilePickerViewModel f19305d;

    /* renamed from: e */
    public View f19306e;

    /* renamed from: f */
    public MaterialButton f19307f;

    /* renamed from: g */
    public TextView f19308g;

    /* renamed from: h */
    public MaterialButton f19309h;

    /* renamed from: i */
    public RecyclerView f19310i;

    /* renamed from: j */
    public TextView f19311j;

    /* renamed from: k */
    public PickedFileAdapter f19312k;

    /* renamed from: l */
    public InterfaceC6272c f19313l;

    /* renamed from: m */
    public final View.OnClickListener f19314m = new ViewOnClickListenerC6270a();

    /* renamed from: n */
    public final PickedFileAdapter.InterfaceC6269a f19315n = new C6271b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.cxfile.filepicker.PickedFileListDialogFragment$a */
    public class ViewOnClickListenerC6270a implements View.OnClickListener {
        public ViewOnClickListenerC6270a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 == C6273R.id.btnArrow) {
                PickedFileListDialogFragment.this.dismiss();
            } else if (id2 == C6273R.id.btnDone) {
                int i11 = PickedFileListDialogFragment.this.f19305d.m22667p().quantityLimit;
                if (i11 > 0 && PickedFileListDialogFragment.this.f19305d.m22670s().size() > i11) {
                    Toast.makeText(PickedFileListDialogFragment.this.requireContext(), PickedFileListDialogFragment.this.getString(C6273R.string.cxfile_picker_prompt_picked_more_than_maximum, Integer.valueOf(i11)), 0).show();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                PickedFileListDialogFragment.this.f19305d.m22658E(PickedFileListDialogFragment.this.requireActivity());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.PickedFileListDialogFragment$b */
    public class C6271b implements PickedFileAdapter.InterfaceC6269a {
        public C6271b() {
        }

        @Override // com.chaoxing.android.cxfile.filepicker.PickedFileAdapter.InterfaceC6269a
        /* renamed from: a */
        public void mo22704a(RecyclerView.ViewHolder viewHolder) {
            try {
                CxFile cxFile = PickedFileListDialogFragment.this.f19312k.m22698q(viewHolder.getAdapterPosition()).f127769a;
                Intent intentM22676y = PickedFileListDialogFragment.this.f19305d.m22676y(PickedFileListDialogFragment.this.requireContext(), cxFile.uri(), cxFile.name());
                if (intentM22676y != null) {
                    PickedFileListDialogFragment.this.startActivity(intentM22676y);
                }
            } catch (Exception e11) {
                Log.e(PickedFileListDialogFragment.f19304o, "onItemClick: ", e11);
            }
        }

        @Override // com.chaoxing.android.cxfile.filepicker.PickedFileAdapter.InterfaceC6269a
        /* renamed from: b */
        public void mo22705b(RecyclerView.ViewHolder viewHolder) {
            PickedFileListDialogFragment.this.f19305d.m22661H(PickedFileListDialogFragment.this.f19312k.m22698q(viewHolder.getAdapterPosition()).f127769a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.PickedFileListDialogFragment$c */
    public interface InterfaceC6272c {
        void onDismiss();
    }

    /* renamed from: m9 */
    private void m22710m9() {
        this.f19305d.m22669r().observe(getViewLifecycleOwner(), new Observer() { // from class: g9.g0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PickedFileListDialogFragment.m22706i9(this.f127766a, (List) obj);
            }
        });
    }

    /* renamed from: n9 */
    private void m22711n9() {
        this.f19309h.setEnabled(!this.f19305d.m22670s().isEmpty());
    }

    /* renamed from: p9 */
    private void m22712p9() {
        int size = this.f19305d.m22670s().size();
        if (size > 0) {
            this.f19308g.setText(getString(C6273R.string.cxfile_picker_title_picked_count, Integer.valueOf(size)));
        } else {
            this.f19308g.setText((CharSequence) null);
        }
    }

    /* renamed from: o9 */
    public void m22713o9(InterfaceC6272c interfaceC6272c) {
        this.f19313l = interfaceC6272c;
    }

    /* renamed from: i9 */
    public static /* synthetic */ void m22706i9(PickedFileListDialogFragment pickedFileListDialogFragment, List list) {
        int i11;
        pickedFileListDialogFragment.m22712p9();
        pickedFileListDialogFragment.m22711n9();
        TextView textView = pickedFileListDialogFragment.f19311j;
        if (list.isEmpty()) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        textView.setVisibility(i11);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CxFile cxFile = (CxFile) it.next();
            Pair<Boolean, String> pairM22664m = pickedFileListDialogFragment.f19305d.m22664m(cxFile);
            arrayList.add(new C33300h0(cxFile, ((Boolean) pairM22664m.first).booleanValue(), (String) pairM22664m.second));
        }
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new PickedFileAdapter.DiffUtilCallback(pickedFileListDialogFragment.f19312k.m22699r(), arrayList));
        pickedFileListDialogFragment.f19312k.m22703v(arrayList);
        diffResultCalculateDiff.dispatchUpdatesTo(pickedFileListDialogFragment.f19312k);
    }

    private void initView(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = Math.max((C33302i0.m135072a(requireActivity().getWindowManager()).getHeight() * 2) / 3, (int) TypedValue.applyDimension(1, 120.0f, getResources().getDisplayMetrics()));
        view.setLayoutParams(layoutParams);
        this.f19306e = view.findViewById(C6273R.id.pickBar);
        MaterialButton materialButton = (MaterialButton) view.findViewById(C6273R.id.btnArrow);
        this.f19307f = materialButton;
        materialButton.setOnClickListener(this.f19314m);
        this.f19308g = (TextView) view.findViewById(C6273R.id.tvTitle);
        m22712p9();
        MaterialButton materialButton2 = (MaterialButton) view.findViewById(C6273R.id.btnDone);
        this.f19309h = materialButton2;
        materialButton2.setOnClickListener(this.f19314m);
        m22711n9();
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C6273R.id.rvFileList);
        this.f19310i = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        PickedFileAdapter pickedFileAdapter = new PickedFileAdapter();
        this.f19312k = pickedFileAdapter;
        pickedFileAdapter.m22702u(this.f19315n);
        this.f19310i.setAdapter(this.f19312k);
        TextView textView = (TextView) view.findViewById(C6273R.id.tvEmpty);
        this.f19311j = textView;
        textView.setVisibility(8);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, C6273R.style.CxFilePicker_BottomSheetDialog);
        this.f19305d = (FilePickerViewModel) new ViewModelProvider(requireActivity()).get(FilePickerViewModel.class);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.onCreateDialog(bundle);
        bottomSheetDialog.getBehavior().setPeekHeight(Math.max((C33302i0.m135072a(requireActivity().getWindowManager()).getHeight() * 2) / 3, (int) TypedValue.applyDimension(1, 120.0f, getResources().getDisplayMetrics())));
        bottomSheetDialog.getBehavior().setState(3);
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C6273R.layout.cxfile_picker_dialog_fragment_picked_file_list, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        InterfaceC6272c interfaceC6272c = this.f19313l;
        if (interfaceC6272c != null) {
            interfaceC6272c.onDismiss();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.Fragment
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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        initView(view);
        m22710m9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
