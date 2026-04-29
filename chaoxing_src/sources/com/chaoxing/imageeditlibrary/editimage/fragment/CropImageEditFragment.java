package com.chaoxing.imageeditlibrary.editimage.fragment;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import be.C2947a;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.coper.CropImageOptions;
import com.chaoxing.imageeditlibrary.coper.CropImageView;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity.ViewOnClickListenerC7526o;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Objects;
import mc.InterfaceC37726a;
import mc.InterfaceC37728c;
import mc.InterfaceC37730e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CropImageEditFragment extends BaseEditFragment implements CropImageView.InterfaceC7499c, InterfaceC37728c {

    /* renamed from: p */
    public static final String f24094p = "CropImageActivity";

    /* renamed from: f */
    public CropImageView f24095f;

    /* renamed from: g */
    public CropImageOptions f24096g;

    /* renamed from: h */
    public TextView f24097h;

    /* renamed from: i */
    public View f24098i;

    /* renamed from: j */
    public View f24099j;

    /* renamed from: k */
    public TextView f24100k;

    /* renamed from: l */
    public Rect f24101l;

    /* renamed from: n */
    public int f24103n;

    /* renamed from: m */
    public boolean f24102m = false;

    /* renamed from: o */
    public CropImageView.InterfaceC7500d f24104o = new C7539b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.CropImageEditFragment$a */
    public class C7538a implements Observer<Bitmap> {
        public C7538a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Bitmap bitmap) {
            if (bitmap != null) {
                Bitmap bitmapCopy = CropImageEditFragment.this.f24103n == 1 ? Bitmap.createBitmap(bitmap).copy(Bitmap.Config.ARGB_8888, true) : Bitmap.createBitmap(bitmap).copy(Bitmap.Config.RGB_565, true);
                if (bitmapCopy == null) {
                    return;
                }
                CropImageEditFragment.this.f24095f.setImageBitmap(bitmapCopy);
                if (CropImageEditFragment.this.f24096g != null) {
                    if (CropImageEditFragment.this.f24096g.initialCropWindowRectangle != null) {
                        CropImageEditFragment.this.f24095f.setCropRect(CropImageEditFragment.this.f24096g.initialCropWindowRectangle);
                    }
                    if (CropImageEditFragment.this.f24096g.initialRotation > -1) {
                        CropImageEditFragment.this.f24095f.setRotatedDegrees(CropImageEditFragment.this.f24096g.initialRotation);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.CropImageEditFragment$b */
    public class C7539b implements CropImageView.InterfaceC7500d {
        public C7539b() {
        }

        @Override // com.chaoxing.imageeditlibrary.coper.CropImageView.InterfaceC7500d
        /* renamed from: a */
        public void mo27949a(Rect rect) {
            Log.i("CropImageActivity", "onCropOverlayMoved: left" + rect.left + " right:" + rect.right + " top:" + rect.top + " bottom:" + rect.bottom);
            Log.i("CropImageActivity", "imageRectf: left" + CropImageEditFragment.this.f24101l.left + " right:" + CropImageEditFragment.this.f24101l.right + " top:" + CropImageEditFragment.this.f24101l.top + " bottom:" + CropImageEditFragment.this.f24101l.bottom);
            CropImageEditFragment.this.m28221y9(CropImageEditFragment.this.f24095f.getCropRect());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.CropImageEditFragment$c */
    public class C7540c implements InterfaceC37726a {
        public C7540c() {
        }

        @Override // mc.InterfaceC37726a
        /* renamed from: b */
        public void mo28224b(Bitmap bitmap) {
            if (bitmap != null) {
                CropImageEditFragment.this.f24095f.setImageBitmap(CropImageEditFragment.this.f24103n == 1 ? Bitmap.createBitmap(bitmap).copy(Bitmap.Config.ARGB_8888, true) : Bitmap.createBitmap(bitmap).copy(Bitmap.Config.RGB_565, true));
                if (CropImageEditFragment.this.f24096g != null) {
                    if (CropImageEditFragment.this.f24096g.initialCropWindowRectangle != null) {
                        CropImageEditFragment.this.f24095f.setCropRect(CropImageEditFragment.this.f24096g.initialCropWindowRectangle);
                    }
                    if (CropImageEditFragment.this.f24096g.initialRotation > -1) {
                        CropImageEditFragment.this.f24095f.setRotatedDegrees(CropImageEditFragment.this.f24096g.initialRotation);
                    }
                }
            }
        }

        @Override // mc.InterfaceC37730e
        /* renamed from: a */
        public void mo28149a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.CropImageEditFragment$d */
    public class ViewOnClickListenerC7541d implements View.OnClickListener {
        public ViewOnClickListenerC7541d() {
        }

        public /* synthetic */ ViewOnClickListenerC7541d(CropImageEditFragment cropImageEditFragment, C7538a c7538a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 == C7489R.id.tvReset) {
                CropImageEditFragment.this.m28218u9();
            } else if (id2 == C7489R.id.tvRoote) {
                if (CropImageEditFragment.this.f24096g != null) {
                    CropImageEditFragment cropImageEditFragment = CropImageEditFragment.this;
                    cropImageEditFragment.m28222v9(cropImageEditFragment.f24096g.rotationDegrees);
                }
            } else if (id2 == C7489R.id.tvCancle) {
                CropImageEditFragment cropImageEditFragment2 = CropImageEditFragment.this;
                cropImageEditFragment2.f24092e.f24003z.m28178e(cropImageEditFragment2, 8);
            } else if (id2 == C7489R.id.tvCrop) {
                CropImageEditFragment.this.m28214q9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    private void initView(View view) {
        this.f24095f = (CropImageView) view.findViewById(C7489R.id.cropImageView);
        this.f24097h = (TextView) view.findViewById(C7489R.id.tvReset);
        this.f24098i = view.findViewById(C7489R.id.tvRoote);
        this.f24099j = view.findViewById(C7489R.id.tvCancle);
        this.f24100k = (TextView) view.findViewById(C7489R.id.tvCrop);
        m28220x9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q9 */
    public void m28214q9() {
        this.f24092e.m28123O5();
        CropImageView cropImageView = this.f24095f;
        CropImageOptions cropImageOptions = this.f24096g;
        cropImageView.m27960E(null, cropImageOptions.outputCompressFormat, cropImageOptions.outputCompressQuality, cropImageOptions.outputRequestWidth, cropImageOptions.outputRequestHeight, cropImageOptions.outputRequestSizeOptions);
    }

    /* renamed from: s9 */
    private void m28216s9() {
        C7538a c7538a = null;
        this.f24097h.setOnClickListener(new ViewOnClickListenerC7541d(this, c7538a));
        this.f24098i.setOnClickListener(new ViewOnClickListenerC7541d(this, c7538a));
        this.f24099j.setOnClickListener(new ViewOnClickListenerC7541d(this, c7538a));
        this.f24100k.setOnClickListener(new ViewOnClickListenerC7541d(this, c7538a));
        this.f24095f.setOnSetCropOverlayMovedListener(this.f24104o);
        this.f24095f.setOnCropImageCompleteListener(this);
        this.f24101l = new Rect();
    }

    /* renamed from: t9 */
    public static CropImageEditFragment m28217t9(EditImageActivity editImageActivity, int i11, CropImageOptions cropImageOptions) {
        CropImageEditFragment cropImageEditFragment = new CropImageEditFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("colorConfig", i11);
        bundle.putParcelable("CROP_IMAGE_EXTRA_OPTIONS", cropImageOptions);
        cropImageEditFragment.setArguments(bundle);
        cropImageEditFragment.f24092e = editImageActivity;
        return cropImageEditFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m28218u9() {
        this.f24095f.m27991z();
        m28220x9();
        this.f24102m = false;
    }

    /* renamed from: w9 */
    private void m28219w9() {
        this.f24097h.setEnabled(true);
        this.f24100k.setEnabled(true);
        this.f24097h.setTextColor(-1);
        this.f24100k.setTextColor(-1);
    }

    /* renamed from: x9 */
    private void m28220x9() {
        this.f24097h.setTextColor(Color.parseColor("#777777"));
        this.f24097h.setEnabled(false);
        this.f24100k.setTextColor(Color.parseColor("#777777"));
        this.f24100k.setEnabled(false);
    }

    @Override // com.chaoxing.imageeditlibrary.coper.CropImageView.InterfaceC7499c
    /* renamed from: B3 */
    public void mo27938B3(CropImageView cropImageView, CropImageView.C7498b c7498b) {
        if (c7498b != null && c7498b.getBitmap() != null) {
            this.f24092e.m28118H5(c7498b.getBitmap());
        }
        C2947a.m4223g(EditImageActivity.f23954Y).postValue(Boolean.TRUE);
        this.f24092e.f24003z.m28178e(this, 8);
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: I4 */
    public void mo28197I4(InterfaceC37730e interfaceC37730e) {
        if (interfaceC37730e != null) {
            interfaceC37730e.mo28149a();
        }
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: N */
    public void mo28199N() {
        EditImageActivity editImageActivity = this.f24092e;
        Objects.requireNonNull(editImageActivity);
        editImageActivity.new ViewOnClickListenerC7526o(Boolean.FALSE, new C7540c()).onClick(null);
    }

    /* renamed from: v9 */
    public void m28222v9(int i11) {
        this.f24095f.m27956A(-i11);
        if (this.f24095f.getRotatedDegrees() % 360 != 0 || this.f24102m) {
            m28219w9();
        } else {
            m28220x9();
        }
    }

    /* renamed from: r9 */
    private void m28215r9() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f24096g = (CropImageOptions) arguments.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
            this.f24103n = arguments.getInt("colorConfig", 0);
        }
        EditImageActivity editImageActivity = this.f24092e;
        if (editImageActivity != null) {
            editImageActivity.m28120J5().observe(getViewLifecycleOwner(), new C7538a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y9 */
    public void m28221y9(Rect rect) {
        m28219w9();
        this.f24102m = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        m28215r9();
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"NewApi"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C7489R.layout.image_edit_crop_image_fragment, viewGroup, false);
        initView(viewInflate);
        m28216s9();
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

    @Override // mc.InterfaceC37728c
    /* renamed from: J5 */
    public void mo28198J5() {
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: U7 */
    public void mo28200U7() {
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: i8 */
    public void mo28201i8() {
    }
}
