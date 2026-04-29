package com.chaoxing.imageeditlibrary.editimage.contorl;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.chaoxing.imageeditlibrary.coper.CropImageOptions;
import com.chaoxing.imageeditlibrary.coper.CropImageView;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import com.chaoxing.imageeditlibrary.editimage.fragment.AddTextEditFragment;
import com.chaoxing.imageeditlibrary.editimage.fragment.CropImageEditFragment;
import com.chaoxing.imageeditlibrary.editimage.fragment.MainMenuFragment;
import com.chaoxing.imageeditlibrary.editimage.fragment.MosaicEditFragment;
import com.chaoxing.imageeditlibrary.editimage.fragment.PaintEditFragment;
import com.chaoxing.imageeditlibrary.editimage.fragment.PaletteEditFragment;
import com.chaoxing.imageeditlibrary.editimage.fragment.StirckerEditFragment;
import java.util.List;
import mc.InterfaceC37728c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SaveMode {

    /* renamed from: b */
    public static SaveMode f24061b = new SaveMode();

    /* renamed from: a */
    public EditMode f24062a = EditMode.NONE;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EditMode {
        NONE,
        MOSAIC,
        PAINT,
        STICKERS,
        TEXT,
        CROP,
        PALETTE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.contorl.SaveMode$b */
    public static class C7532b {

        /* renamed from: a */
        public final View f24064a;

        /* renamed from: b */
        public final View f24065b;

        /* renamed from: c */
        public final View f24066c;

        /* renamed from: d */
        public final View f24067d;

        /* renamed from: e */
        public StirckerEditFragment f24068e;

        /* renamed from: f */
        public PaletteEditFragment f24069f;

        /* renamed from: g */
        public CropImageEditFragment f24070g;

        /* renamed from: h */
        public AddTextEditFragment f24071h;

        /* renamed from: i */
        public PaintEditFragment f24072i;

        /* renamed from: j */
        public MosaicEditFragment f24073j;

        /* renamed from: k */
        public final FragmentManager f24074k;

        /* renamed from: l */
        public EditMode f24075l = EditMode.NONE;

        /* renamed from: a */
        public final CropImageOptions m28174a() {
            CropImageOptions cropImageOptions = new CropImageOptions();
            cropImageOptions.guidelines = CropImageView.Guidelines.ON;
            cropImageOptions.borderLineColor = -1;
            cropImageOptions.borderCornerColor = -1;
            cropImageOptions.borderCornerOffset = -5.0f;
            cropImageOptions.borderCornerThickness = 10.0f;
            cropImageOptions.initialCropWindowPaddingRatio = 0.0f;
            cropImageOptions.validate();
            return cropImageOptions;
        }

        /* renamed from: b */
        public InterfaceC37728c m28175b() {
            return (InterfaceC37728c) m28176c(this.f24075l);
        }

        /* renamed from: c */
        public Fragment m28176c(EditMode editMode) {
            switch (C7531a.f24063a[editMode.ordinal()]) {
                case 1:
                    return this.f24068e;
                case 2:
                    return this.f24071h;
                case 3:
                    return this.f24072i;
                case 4:
                    return this.f24073j;
                case 5:
                    return this.f24069f;
                case 6:
                    return this.f24070g;
                default:
                    return null;
            }
        }

        /* renamed from: d */
        public void m28177d(Fragment fragment) {
            List<Fragment> fragments = this.f24074k.getFragments();
            FragmentTransaction fragmentTransactionBeginTransaction = this.f24074k.beginTransaction();
            for (Fragment fragment2 : fragments) {
                if (fragment == null || fragment2 != fragment) {
                    if (!fragment2.isHidden() && !(fragment2 instanceof MainMenuFragment)) {
                        fragmentTransactionBeginTransaction.hide(fragment2);
                    }
                }
            }
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }

        /* renamed from: e */
        public void m28178e(Fragment fragment, int i11) {
            if (fragment instanceof AddTextEditFragment) {
                this.f24065b.setVisibility(i11);
                return;
            }
            if (fragment instanceof StirckerEditFragment) {
                this.f24064a.setVisibility(i11);
            } else if (fragment instanceof CropImageEditFragment) {
                this.f24067d.setVisibility(i11);
            } else {
                this.f24066c.setVisibility(i11);
            }
        }

        /* renamed from: f */
        public void m28179f(EditMode editMode) {
            this.f24075l = editMode;
            Fragment fragmentM28176c = m28176c(editMode);
            if (fragmentM28176c == null) {
                this.f24066c.setVisibility(8);
                this.f24065b.setVisibility(8);
                this.f24064a.setVisibility(8);
                this.f24067d.setVisibility(8);
                return;
            }
            m28177d(fragmentM28176c);
            if (fragmentM28176c instanceof AddTextEditFragment) {
                this.f24065b.setVisibility(0);
                this.f24064a.setVisibility(8);
                this.f24066c.setVisibility(8);
                this.f24067d.setVisibility(8);
            } else if (fragmentM28176c instanceof StirckerEditFragment) {
                this.f24064a.setVisibility(0);
                this.f24066c.setVisibility(8);
                this.f24065b.setVisibility(8);
                this.f24067d.setVisibility(8);
            } else if (fragmentM28176c instanceof CropImageEditFragment) {
                this.f24064a.setVisibility(8);
                this.f24066c.setVisibility(8);
                this.f24065b.setVisibility(8);
                this.f24067d.setVisibility(0);
            } else {
                this.f24066c.setVisibility(0);
                this.f24067d.setVisibility(8);
                this.f24064a.setVisibility(8);
                this.f24065b.setVisibility(8);
            }
            this.f24074k.beginTransaction().show(fragmentM28176c).commitAllowingStateLoss();
        }

        public C7532b(EditImageActivity editImageActivity, View view, View view2, View view3, View view4, int i11) {
            FragmentManager supportFragmentManager = editImageActivity.getSupportFragmentManager();
            this.f24074k = supportFragmentManager;
            this.f24064a = view;
            this.f24065b = view2;
            this.f24066c = view3;
            this.f24067d = view4;
            this.f24068e = StirckerEditFragment.m28271l9(editImageActivity, i11);
            this.f24071h = AddTextEditFragment.m28193z9(editImageActivity, i11);
            this.f24072i = PaintEditFragment.m28245m9(editImageActivity, i11);
            this.f24073j = MosaicEditFragment.m28240s9(editImageActivity, i11);
            this.f24069f = PaletteEditFragment.m28266x9(editImageActivity, i11);
            this.f24070g = CropImageEditFragment.m28217t9(editImageActivity, i11, m28174a());
            supportFragmentManager.beginTransaction().add(view2.getId(), this.f24071h).hide(this.f24071h).add(view.getId(), this.f24068e).hide(this.f24068e).add(view3.getId(), this.f24072i).hide(this.f24072i).add(view3.getId(), this.f24073j).hide(this.f24073j).add(view3.getId(), this.f24069f).hide(this.f24069f).add(view4.getId(), this.f24070g).hide(this.f24070g).commit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.contorl.SaveMode$a */
    public static /* synthetic */ class C7531a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24063a;

        static {
            int[] iArr = new int[EditMode.values().length];
            f24063a = iArr;
            try {
                iArr[EditMode.STICKERS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24063a[EditMode.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24063a[EditMode.PAINT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24063a[EditMode.MOSAIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24063a[EditMode.PALETTE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24063a[EditMode.CROP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f24063a[EditMode.NONE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: a */
    public static SaveMode m28171a() {
        return f24061b;
    }

    /* renamed from: b */
    public EditMode m28172b() {
        return this.f24062a;
    }

    /* renamed from: c */
    public void m28173c(EditMode editMode) {
        this.f24062a = editMode;
    }
}
