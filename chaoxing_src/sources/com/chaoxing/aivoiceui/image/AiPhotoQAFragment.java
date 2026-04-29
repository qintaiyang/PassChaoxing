package com.chaoxing.aivoiceui.image;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.image.AiPhotoQAFragment;
import com.chaoxing.aivoiceui.image.camera.AspectRatio;
import com.chaoxing.aivoiceui.image.camera.C5970g;
import com.chaoxing.aivoiceui.image.camera.CameraView;
import com.chaoxing.aivoiceui.image.crop.AiCameraOverlay;
import com.chaoxing.aivoiceui.image.viewmodel.AiPhotoQAViewModel;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.view.AiCustomerDialog;
import com.hyphenate.util.ImageUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p507d7.C32422i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiPhotoQAFragment extends AiBaseFragment implements View.OnClickListener {

    /* renamed from: p */
    public static final int f17494p = 4096;

    /* renamed from: q */
    public static final int f17495q = 4097;

    /* renamed from: r */
    public static final int f17496r = 8192;

    /* renamed from: e */
    public ImageView f17497e;

    /* renamed from: f */
    public CameraView f17498f;

    /* renamed from: g */
    public AiCameraOverlay f17499g;

    /* renamed from: h */
    public ImageView f17500h;

    /* renamed from: i */
    public ImageView f17501i;

    /* renamed from: j */
    public View f17502j;

    /* renamed from: k */
    public boolean f17503k;

    /* renamed from: l */
    public int f17504l;

    /* renamed from: m */
    public AiPhotoQAViewModel f17505m;

    /* renamed from: n */
    public final C32422i f17506n = new C32422i();

    /* renamed from: o */
    public final CameraView.AbstractC5960b f17507o = new C5955a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.AiPhotoQAFragment$a */
    public class C5955a extends CameraView.AbstractC5960b {
        public C5955a() {
        }

        @Override // com.chaoxing.aivoiceui.image.camera.CameraView.AbstractC5960b
        /* renamed from: e */
        public void mo20318e(CameraView cameraView, byte[] bArr) {
            AiPhotoQAFragment.this.m20311C9(bArr);
        }

        @Override // com.chaoxing.aivoiceui.image.camera.CameraView.AbstractC5960b
        /* renamed from: g */
        public void mo20319g(int i11) {
            if (i11 == 180) {
                i11 = 0;
            }
            if (AiPhotoQAFragment.this.f17504l != i11) {
                AiPhotoQAFragment.this.m20315I9(i11);
                AiPhotoQAFragment.this.f17504l = i11;
            }
        }

        @Override // com.chaoxing.aivoiceui.image.camera.CameraView.AbstractC5960b
        /* renamed from: b */
        public void mo20317b(Exception exc) {
            super.mo20317b(exc);
        }
    }

    /* renamed from: A9 */
    public static Fragment m20297A9() {
        return new AiPhotoQAFragment();
    }

    /* renamed from: H9 */
    private void m20299H9() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        startActivityForResult(intent, 8192);
    }

    /* renamed from: J9 */
    private void m20300J9() {
        this.f17498f.m20343h();
    }

    /* renamed from: r9 */
    public static /* synthetic */ void m20302r9(AiPhotoQAFragment aiPhotoQAFragment, boolean z11, DialogInterface dialogInterface, int i11) {
        if (z11) {
            aiPhotoQAFragment.m20312D9();
        } else {
            aiPhotoQAFragment.requestPermissions(new String[]{"android.permission.CAMERA"}, 4096);
        }
    }

    /* renamed from: z9 */
    private void m20309z9() {
        this.f17506n.m132063g(this.f17497e, this.f17501i, this.f17502j, this.f17499g);
        int iM18810a = (int) C5659d.m18810a(getContext(), 30.0f);
        int iM18810a2 = (int) C5659d.m18810a(getContext(), 180.0f);
        int iM18810a3 = (int) C5659d.m18810a(getContext(), 6.0f);
        this.f17499g.setBgColor(855638016);
        this.f17499g.m20446b(iM18810a, iM18810a2, iM18810a3);
    }

    /* renamed from: B9 */
    public final void m20310B9(Intent intent) {
        this.f17505m.m20505h(intent).observe(this, new Observer() { // from class: d7.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiPhotoQAFragment.m20301q9(this.f125438a, (List) obj);
            }
        });
    }

    /* renamed from: C9 */
    public final void m20311C9(byte[] bArr) {
        this.f17505m.m20507j(bArr).observe(this, new Observer() { // from class: d7.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiPhotoQAFragment.m20303s9(this.f125439a, (AiAgentImage) obj);
            }
        });
    }

    /* renamed from: D9 */
    public final void m20312D9() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", getContext().getPackageName(), null));
        startActivityForResult(intent, 4097);
    }

    /* renamed from: E9 */
    public final void m20313E9(boolean z11) {
        if (shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
            m20314F9(z11);
        } else {
            requestPermissions(new String[]{"android.permission.CAMERA"}, 4096);
        }
    }

    /* renamed from: F9 */
    public final void m20314F9(final boolean z11) {
        AiCustomerDialog aiCustomerDialog = new AiCustomerDialog(getContext());
        aiCustomerDialog.m22086v(getString(C5947R.string.cxai_permission_prompt));
        aiCustomerDialog.m22090z(C5947R.string.cxai_permission_camera_content);
        aiCustomerDialog.m22070L(C5947R.string.cxai_permission_to_set, new DialogInterface.OnClickListener() { // from class: d7.j
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                AiPhotoQAFragment.m20302r9(this.f125435a, z11, dialogInterface, i11);
            }
        });
        aiCustomerDialog.m22065G(C5947R.string.cxai_permission_cancel, new DialogInterface.OnClickListener() { // from class: d7.k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f125437a.getActivity().onBackPressed();
            }
        }).setCancelable(false);
        aiCustomerDialog.show();
    }

    /* renamed from: I9 */
    public final void m20315I9(int i11) {
        int i12 = (360 - this.f17504l) % 360;
        if (i12 > 180) {
            i12 -= 360;
        }
        int i13 = (360 - i11) % 360;
        if (i13 > 180) {
            i13 -= 360;
        }
        this.f17506n.m132065i(i12, i13);
        int i14 = this.f17504l;
        int i15 = (i14 == 0 || i14 == 180) ? 1 : 0;
        int i16 = i11 != 0 ? 0 : 1;
        if (i15 != i16) {
            this.f17506n.m132066j(i16);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f17497e = (ImageView) view.findViewById(C5947R.id.iv_close);
        this.f17498f = (CameraView) view.findViewById(C5947R.id.camera_view);
        this.f17499g = (AiCameraOverlay) view.findViewById(C5947R.id.camera_overlay);
        this.f17500h = (ImageView) view.findViewById(C5947R.id.iv_take_photo);
        this.f17501i = (ImageView) view.findViewById(C5947R.id.iv_album);
        this.f17502j = view.findViewById(C5947R.id.cl_desc_container);
        this.f17498f.setFacing(0);
        this.f17498f.setAspectRatio(AspectRatio.m20333of(4, 3));
        this.f17498f.setPreviewSize(new C5970g(1920, 1440));
        this.f17498f.setPictureAutoRotate(true);
        this.f17498f.setPictureSize(new C5970g(1280, ImageUtils.SCALE_IMAGE_HEIGHT));
        this.f17497e.setOnClickListener(this);
        this.f17500h.setOnClickListener(this);
        this.f17501i.setOnClickListener(this);
        this.f17498f.m20337b(this.f17507o);
        m20309z9();
    }

    /* renamed from: G9 */
    private void m20298G9() {
        if (m20316y9()) {
            this.f17498f.m20342g();
        } else if (!this.f17503k) {
            this.f17503k = true;
            m20313E9(false);
        }
    }

    /* renamed from: q9 */
    public static /* synthetic */ void m20301q9(AiPhotoQAFragment aiPhotoQAFragment, List list) {
        aiPhotoQAFragment.getClass();
        if (list != null && !list.isEmpty()) {
            AiAgentImage aiAgentImageM18930d = ((AiAnalysisFile) list.get(0)).m18930d();
            if (aiPhotoQAFragment.getActivity() instanceof AiPhotoQAActivity) {
                ((AiPhotoQAActivity) aiPhotoQAFragment.getActivity()).m20296T4(aiAgentImageM18930d, 0);
            }
        }
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m20303s9(AiPhotoQAFragment aiPhotoQAFragment, AiAgentImage aiAgentImage) {
        if (aiPhotoQAFragment.getActivity() instanceof AiPhotoQAActivity) {
            ((AiPhotoQAActivity) aiPhotoQAFragment.getActivity()).m20296T4(aiAgentImage, aiPhotoQAFragment.f17504l);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 4097) {
            if (!m20316y9()) {
                m20313E9(false);
            }
        } else if (i11 == 8192) {
            m20310B9(intent);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f17497e) {
            if (getActivity() != null && !getActivity().isFinishing()) {
                getActivity().onBackPressed();
            }
        } else if (view == this.f17500h) {
            this.f17498f.m20344i();
        } else if (view == this.f17501i) {
            m20299H9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f17505m = (AiPhotoQAViewModel) new ViewModelProvider(this).get(AiPhotoQAViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_fragment_photo_qa, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m20300J9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        if (i11 == 4096 && !m20316y9()) {
            m20313E9(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m20298G9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: y9 */
    public final boolean m20316y9() {
        if (ContextCompat.checkSelfPermission(getContext(), "android.permission.CAMERA") == 0) {
            return true;
        }
        return false;
    }
}
