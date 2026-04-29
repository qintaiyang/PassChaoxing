package com.chaoxing.imageeditlibrary.editimage.fragment;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import com.chaoxing.imageeditlibrary.editimage.contorl.SaveMode;
import com.chaoxing.imageeditlibrary.editimage.task.AbstractAsyncTaskC7553a;
import com.chaoxing.imageeditlibrary.editimage.view.StickerView;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import mc.InterfaceC37728c;
import mc.InterfaceC37730e;
import nc.C37903b;
import p809oc.C38133g;
import sc.C40043b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StirckerEditFragment extends BaseEditFragment implements InterfaceC37728c {

    /* renamed from: k */
    public static final String f24168k = "com.chaoxing.imageeditlibrary.editimage.fragment.StirckerEditFragment";

    /* renamed from: l */
    public static final String f24169l = "stickers";

    /* renamed from: f */
    public View f24170f;

    /* renamed from: g */
    public StickerView f24171g;

    /* renamed from: h */
    public List<C37903b> f24172h = new ArrayList();

    /* renamed from: i */
    public AsyncTaskC7552a f24173i;

    /* renamed from: j */
    public int f24174j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.StirckerEditFragment$a */
    public final class AsyncTaskC7552a extends AbstractAsyncTaskC7553a {
        public AsyncTaskC7552a(EditImageActivity editImageActivity, InterfaceC37730e interfaceC37730e) {
            super(editImageActivity, interfaceC37730e, StirckerEditFragment.this.f24174j);
        }

        @Override // com.chaoxing.imageeditlibrary.editimage.task.AbstractAsyncTaskC7553a
        public void handleImage(Canvas canvas, Matrix matrix) {
            Matrix matrix2;
            LinkedHashMap<Integer, C38133g> bank = StirckerEditFragment.this.f24171g.getBank();
            Iterator<Integer> it = bank.keySet().iterator();
            while (it.hasNext()) {
                C38133g c38133g = bank.get(it.next());
                c38133g.f140827h.postConcat(matrix);
                Bitmap bitmap = c38133g.f140820a;
                if (bitmap != null && (matrix2 = c38133g.f140827h) != null) {
                    canvas.drawBitmap(bitmap, matrix2, null);
                }
            }
        }

        @Override // com.chaoxing.imageeditlibrary.editimage.task.AbstractAsyncTaskC7553a
        public void onPostResult(Bitmap bitmap) {
            StirckerEditFragment.this.f24171g.m28368c();
            StirckerEditFragment.this.f24092e.m28118H5(bitmap);
        }
    }

    /* renamed from: l9 */
    public static StirckerEditFragment m28271l9(EditImageActivity editImageActivity, int i11) {
        StirckerEditFragment stirckerEditFragment = new StirckerEditFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("colorConfig", i11);
        stirckerEditFragment.setArguments(bundle);
        stirckerEditFragment.f24092e = editImageActivity;
        stirckerEditFragment.f24171g = editImageActivity.f23990m;
        return stirckerEditFragment;
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: I4 */
    public void mo28197I4(InterfaceC37730e interfaceC37730e) {
        AsyncTaskC7552a asyncTaskC7552a = this.f24173i;
        if (asyncTaskC7552a != null) {
            asyncTaskC7552a.cancel(true);
        }
        AsyncTaskC7552a asyncTaskC7552a2 = new AsyncTaskC7552a((EditImageActivity) getActivity(), interfaceC37730e);
        this.f24173i = asyncTaskC7552a2;
        asyncTaskC7552a2.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, this.f24092e.f23961C);
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: N */
    public void mo28199N() {
        this.f24171g.setIsOperation(true);
        C40043b.m162773a().m162774b(this, 240);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        int intExtra;
        if (i11 == 240) {
            if (i12 == -1 && intent != null && (intExtra = intent.getIntExtra("rid", -1)) != -1) {
                m28272m9(intExtra);
            }
            SaveMode.m28171a().m28173c(SaveMode.EditMode.NONE);
        }
    }

    /* renamed from: m9 */
    public void m28272m9(int i11) {
        this.f24171g.m28367a(NBSBitmapFactoryInstrumentation.decodeResource(getResources(), i11));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        this.f24170f = layoutInflater.inflate(C7489R.layout.image_edit_fragment_edit_image_sticker_type, (ViewGroup) null);
        if (getArguments() != null) {
            this.f24174j = getArguments().getInt("colorConfig", 0);
        }
        View view = this.f24170f;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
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
