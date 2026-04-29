package com.chaoxing.imageeditlibrary.editimage.fragment;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.internal.view.SupportMenu;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import com.chaoxing.imageeditlibrary.editimage.task.AbstractAsyncTaskC7553a;
import com.chaoxing.imageeditlibrary.editimage.view.CustomPaintView;
import com.chaoxing.imageeditlibrary.editimage.view.MainColorSelectorView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import mc.InterfaceC37728c;
import mc.InterfaceC37730e;
import tc.C40271b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PaintEditFragment extends BaseEditFragment implements View.OnClickListener, InterfaceC37728c {

    /* renamed from: f */
    public CustomPaintView f24130f;

    /* renamed from: g */
    public ImageView f24131g;

    /* renamed from: h */
    public AsyncTaskC7548b f24132h;

    /* renamed from: i */
    public MainColorSelectorView f24133i;

    /* renamed from: j */
    public int f24134j;

    /* renamed from: k */
    public MainColorSelectorView.InterfaceC7561c f24135k = new C7547a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.PaintEditFragment$a */
    public class C7547a implements MainColorSelectorView.InterfaceC7561c {
        public C7547a() {
        }

        @Override // com.chaoxing.imageeditlibrary.editimage.view.MainColorSelectorView.InterfaceC7561c
        /* renamed from: a */
        public void mo28248a(int i11) {
            PaintEditFragment.this.m28247n9(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.PaintEditFragment$b */
    public final class AsyncTaskC7548b extends AbstractAsyncTaskC7553a {
        public AsyncTaskC7548b(EditImageActivity editImageActivity, InterfaceC37730e interfaceC37730e) {
            super(editImageActivity, interfaceC37730e, PaintEditFragment.this.f24134j);
        }

        @Override // com.chaoxing.imageeditlibrary.editimage.task.AbstractAsyncTaskC7553a
        public void handleImage(Canvas canvas, Matrix matrix) {
            Bitmap paintBit;
            float[] fArr = new float[9];
            matrix.getValues(fArr);
            int i11 = (int) fArr[2];
            int i12 = (int) fArr[5];
            canvas.save();
            canvas.translate(i11 - 0.5f, i12);
            try {
                if (PaintEditFragment.this.f24130f.getPaintBit() != null && (paintBit = PaintEditFragment.this.f24130f.getPaintBit()) != null && !paintBit.isRecycled()) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(paintBit, 0, 0, paintBit.getWidth(), paintBit.getHeight(), matrix, false);
                    canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, (Paint) null);
                    bitmapCreateBitmap.recycle();
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            canvas.restore();
        }

        @Override // com.chaoxing.imageeditlibrary.editimage.task.AbstractAsyncTaskC7553a
        public void onPostResult(Bitmap bitmap) {
            PaintEditFragment.this.f24130f.m28301g();
            PaintEditFragment.this.f24092e.m28118H5(bitmap);
        }
    }

    /* renamed from: m9 */
    public static PaintEditFragment m28245m9(EditImageActivity editImageActivity, int i11) {
        PaintEditFragment paintEditFragment = new PaintEditFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("colorConfig", i11);
        paintEditFragment.setArguments(bundle);
        paintEditFragment.f24092e = editImageActivity;
        paintEditFragment.f24130f = editImageActivity.f23992o;
        return paintEditFragment;
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: I4 */
    public void mo28197I4(InterfaceC37730e interfaceC37730e) {
        AsyncTaskC7548b asyncTaskC7548b = this.f24132h;
        if (asyncTaskC7548b != null && !asyncTaskC7548b.isCancelled()) {
            this.f24132h.cancel(true);
        }
        AsyncTaskC7548b asyncTaskC7548b2 = new AsyncTaskC7548b(this.f24092e, interfaceC37730e);
        this.f24132h = asyncTaskC7548b2;
        asyncTaskC7548b2.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, this.f24092e.f23961C);
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: J5 */
    public void mo28198J5() {
        this.f24092e.f23978a.setVisibility(0);
        this.f24130f.setIsOperation(false);
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: N */
    public void mo28199N() {
        this.f24130f.setIsOperation(true);
    }

    /* renamed from: l9 */
    public final void m28246l9() {
        CustomPaintView customPaintView;
        EditImageActivity editImageActivity = this.f24092e;
        if (editImageActivity == null || (customPaintView = editImageActivity.f23992o) == null) {
            if (editImageActivity != null) {
                editImageActivity.finish();
            }
        } else {
            this.f24130f = customPaintView;
            customPaintView.setWidth(C40271b.m163509b(editImageActivity, 3.0f));
            this.f24130f.setColor(SupportMenu.CATEGORY_MASK);
        }
    }

    /* renamed from: n9 */
    public void m28247n9(int i11) {
        this.f24130f.setColor(i11);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f24131g.setOnClickListener(this);
        m28246l9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f24131g) {
            if (this.f24130f.m28299e()) {
                this.f24092e.m28126U5();
            }
            this.f24130f.m28304j();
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
        View viewInflate = layoutInflater.inflate(C7489R.layout.image_edit_fragment_edit_paint, (ViewGroup) null);
        this.f24131g = (ImageView) viewInflate.findViewById(C7489R.id.paint_revoke);
        MainColorSelectorView mainColorSelectorView = (MainColorSelectorView) viewInflate.findViewById(C7489R.id.colorSelectorView);
        this.f24133i = mainColorSelectorView;
        mainColorSelectorView.setOnColorSelector(this.f24135k);
        if (getArguments() != null) {
            this.f24134j = getArguments().getInt("colorConfig", 0);
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        AsyncTaskC7548b asyncTaskC7548b = this.f24132h;
        if (asyncTaskC7548b != null && !asyncTaskC7548b.isCancelled()) {
            this.f24132h.cancel(true);
        }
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
    /* renamed from: U7 */
    public void mo28200U7() {
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: i8 */
    public void mo28201i8() {
    }
}
