package com.chaoxing.imageeditlibrary.editimage.fragment;

import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.coper.CropImage;
import com.chaoxing.imageeditlibrary.coper.CropImageView;
import com.chaoxing.imageeditlibrary.editimage.AddTextEditActivity;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import com.chaoxing.imageeditlibrary.editimage.PaletteEditActivity;
import com.chaoxing.imageeditlibrary.editimage.contorl.SaveMode;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import mc.InterfaceC37728c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MainMenuFragment extends Fragment implements View.OnClickListener {

    /* renamed from: d */
    public View f24109d;

    /* renamed from: e */
    public EditImageActivity f24110e;

    /* renamed from: f */
    public View f24111f;

    /* renamed from: g */
    public View f24112g;

    /* renamed from: h */
    public View f24113h;

    /* renamed from: i */
    public View f24114i;

    /* renamed from: j */
    public View f24115j;

    /* renamed from: k */
    public View f24116k;

    /* renamed from: l */
    public InterfaceC7543b f24117l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.MainMenuFragment$b */
    public interface InterfaceC7543b {
        /* renamed from: a */
        void mo28139a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.MainMenuFragment$a */
    public static /* synthetic */ class C7542a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24118a;

        static {
            int[] iArr = new int[SaveMode.EditMode.values().length];
            f24118a = iArr;
            try {
                iArr[SaveMode.EditMode.PAINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24118a[SaveMode.EditMode.MOSAIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24118a[SaveMode.EditMode.STICKERS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24118a[SaveMode.EditMode.CROP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24118a[SaveMode.EditMode.TEXT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24118a[SaveMode.EditMode.PALETTE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: m9 */
    public static MainMenuFragment m28225m9(EditImageActivity editImageActivity) {
        MainMenuFragment mainMenuFragment = new MainMenuFragment();
        mainMenuFragment.f24110e = editImageActivity;
        SaveMode.m28171a().m28173c(SaveMode.EditMode.NONE);
        return mainMenuFragment;
    }

    /* renamed from: n9 */
    private void m28226n9(SaveMode.EditMode editMode) {
        this.f24110e.m28127V5(editMode);
    }

    /* renamed from: i9 */
    public final View m28227i9(SaveMode.EditMode editMode) {
        switch (C7542a.f24118a[editMode.ordinal()]) {
            case 1:
                return this.f24114i;
            case 2:
                return this.f24115j;
            case 3:
                return this.f24111f;
            case 4:
                return this.f24112g;
            case 5:
                return this.f24113h;
            case 6:
                return this.f24116k;
            default:
                return null;
        }
    }

    /* renamed from: j9 */
    public final SaveMode.EditMode m28228j9(View view) {
        return view == this.f24111f ? SaveMode.EditMode.STICKERS : view == this.f24116k ? SaveMode.EditMode.PALETTE : view == this.f24112g ? SaveMode.EditMode.CROP : view == this.f24113h ? SaveMode.EditMode.TEXT : view == this.f24114i ? SaveMode.EditMode.PAINT : view == this.f24115j ? SaveMode.EditMode.MOSAIC : SaveMode.EditMode.NONE;
    }

    /* renamed from: k9 */
    public final void m28229k9() {
        CropImage.m27860b(Uri.fromFile(new File(this.f24110e.f23964F))).m27924w(CropImageView.Guidelines.ON).m27916o(-1).m27912k(-1).m27914m(-5.0f).m27915n(10.0f).m27927z(0.0f).m27888K(Uri.fromFile(new File(Environment.getExternalStorageDirectory().getAbsoluteFile().toString() + "/testCrop/"))).m27896S(this.f24110e);
    }

    /* renamed from: l9 */
    public final void m28230l9() {
        File file = new File(this.f24110e.f23964F);
        File file2 = new File(Environment.getExternalStorageDirectory().getAbsoluteFile().toString() + "/testCrop/");
        Bundle bundle = new Bundle();
        bundle.putParcelable(PaletteEditActivity.f24028D, Uri.fromFile(file));
        bundle.putParcelable(PaletteEditActivity.f24029E, Uri.fromFile(file2));
        PaletteEditActivity.m28159u5(this.f24110e, bundle);
    }

    /* renamed from: o9 */
    public void m28231o9() {
        View view = this.f24114i;
        if (view == null) {
            return;
        }
        onClick(view);
    }

    /* renamed from: p9 */
    public void m28232p9(InterfaceC7543b interfaceC7543b) {
        this.f24117l = interfaceC7543b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f24111f.setOnClickListener(this);
        this.f24116k.setOnClickListener(this);
        this.f24112g.setOnClickListener(this);
        this.f24113h.setOnClickListener(this);
        this.f24114i.setOnClickListener(this);
        this.f24115j.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        SaveMode.EditMode editModeM28172b = SaveMode.m28171a().m28172b();
        SaveMode.EditMode editModeM28228j9 = m28228j9(view);
        if (editModeM28172b == editModeM28228j9) {
            editModeM28228j9 = SaveMode.EditMode.NONE;
        }
        SaveMode.EditMode editMode = SaveMode.EditMode.PAINT;
        if (editModeM28172b == editMode || editModeM28172b == SaveMode.EditMode.MOSAIC || editModeM28172b == SaveMode.EditMode.PALETTE || editModeM28172b == SaveMode.EditMode.CROP) {
            m28227i9(editModeM28172b).setSelected(false);
        }
        if (editModeM28228j9 == editMode || editModeM28228j9 == SaveMode.EditMode.MOSAIC || editModeM28228j9 == SaveMode.EditMode.PALETTE || editModeM28228j9 == SaveMode.EditMode.CROP) {
            m28227i9(editModeM28228j9).setSelected(true);
        }
        m28226n9(editModeM28228j9);
        if (editModeM28228j9 == SaveMode.EditMode.NONE) {
            this.f24110e.m28116F5();
        } else {
            InterfaceC7543b interfaceC7543b = this.f24117l;
            if (interfaceC7543b != null) {
                interfaceC7543b.mo28139a();
            }
            InterfaceC37728c interfaceC37728cM28175b = this.f24110e.f24003z.m28175b();
            if (interfaceC37728cM28175b != null) {
                interfaceC37728cM28175b.mo28198J5();
            }
            SaveMode.m28171a().m28173c(editModeM28228j9);
            EditImageActivity editImageActivity = this.f24110e;
            editImageActivity.f23978a.setImageBitmap(editImageActivity.f23961C);
            if (editModeM28228j9 == SaveMode.EditMode.TEXT) {
                AddTextEditActivity.m28087W4(this.f24110e, 65280);
                SaveMode.C7532b c7532b = this.f24110e.f24003z;
                c7532b.m28177d(c7532b.m28176c(editModeM28228j9));
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            this.f24110e.f24003z.m28179f(editModeM28228j9);
            this.f24110e.f24003z.m28175b().mo28199N();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C7489R.layout.image_edit_fragment_edit_image_main_menu, (ViewGroup) null);
        this.f24109d = viewInflate;
        this.f24111f = viewInflate.findViewById(C7489R.id.btn_stickers);
        this.f24112g = this.f24109d.findViewById(C7489R.id.btn_crop);
        this.f24116k = this.f24109d.findViewById(C7489R.id.btn_Palette);
        this.f24113h = this.f24109d.findViewById(C7489R.id.btn_text);
        this.f24114i = this.f24109d.findViewById(C7489R.id.btn_paint);
        this.f24115j = this.f24109d.findViewById(C7489R.id.btn_mosaic);
        View view = this.f24109d;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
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
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
