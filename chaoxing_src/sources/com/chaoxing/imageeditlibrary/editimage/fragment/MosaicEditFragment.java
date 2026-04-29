package com.chaoxing.imageeditlibrary.editimage.fragment;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import com.chaoxing.imageeditlibrary.editimage.task.AbstractAsyncTaskC7553a;
import com.chaoxing.imageeditlibrary.editimage.view.mosaic.MosaicUtil;
import com.chaoxing.imageeditlibrary.editimage.view.mosaic.MosaicView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import mc.InterfaceC37728c;
import mc.InterfaceC37730e;
import tc.C40272c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MosaicEditFragment extends BaseEditFragment implements View.OnClickListener, InterfaceC37728c {

    /* renamed from: f */
    public MosaicView f24119f;

    /* renamed from: g */
    public AsyncTaskC7546c f24120g;

    /* renamed from: h */
    public View f24121h;

    /* renamed from: i */
    public View f24122i;

    /* renamed from: j */
    public View f24123j;

    /* renamed from: k */
    public View f24124k;

    /* renamed from: l */
    public View f24125l;

    /* renamed from: m */
    public HashMap<MosaicUtil.Effect, Bitmap> f24126m;

    /* renamed from: n */
    public MosaicUtil f24127n;

    /* renamed from: o */
    public int f24128o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.MosaicEditFragment$a */
    public class RunnableC7544a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.MosaicEditFragment$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ MosaicUtil.Effect val$mosaicEffect;

            public a(MosaicUtil.Effect effect) {
                this.val$mosaicEffect = effect;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MosaicEditFragment.this.m28241p9(this.val$mosaicEffect);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC7544a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Bitmap bitmapM28390e = MosaicEditFragment.this.f24127n.m28390e(MosaicEditFragment.this.f24092e.f23961C);
            Bitmap bitmapM28389d = MosaicEditFragment.this.f24127n.m28389d(MosaicEditFragment.this.f24092e.f23961C);
            MosaicEditFragment.this.f24126m = new HashMap();
            MosaicEditFragment.this.f24126m.put(MosaicUtil.Effect.MOSAIC, bitmapM28390e);
            MosaicEditFragment.this.f24126m.put(MosaicUtil.Effect.BLUR, bitmapM28389d);
            MosaicEditFragment.this.f24119f.setMosaicResource(MosaicEditFragment.this.f24126m);
            MosaicEditFragment.this.f24119f.setMosaicBrushWidth(20);
            MosaicEditFragment.this.f24119f.post(new a(MosaicEditFragment.this.f24119f.getMosaicEffect()));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.MosaicEditFragment$c */
    public final class AsyncTaskC7546c extends AbstractAsyncTaskC7553a {
        public AsyncTaskC7546c(EditImageActivity editImageActivity, InterfaceC37730e interfaceC37730e) {
            super(editImageActivity, interfaceC37730e, MosaicEditFragment.this.f24128o);
        }

        @Override // com.chaoxing.imageeditlibrary.editimage.task.AbstractAsyncTaskC7553a
        public void onPostResult(Bitmap bitmap) {
            MosaicEditFragment.this.f24119f.m28398e();
            MosaicEditFragment.this.f24092e.m28118H5(bitmap);
        }

        @Override // com.chaoxing.imageeditlibrary.editimage.task.AbstractAsyncTaskC7553a
        public void handleImage(Canvas canvas, Matrix matrix) {
            canvas.save();
            if (MosaicEditFragment.this.f24119f.getMosaicBit() != null && MosaicEditFragment.this.f24119f.getImageRect() != null) {
                canvas.setMatrix(matrix);
                canvas.drawBitmap(MosaicEditFragment.this.f24119f.getMosaicBit(), (Rect) null, MosaicEditFragment.this.f24119f.getImageRect(), (Paint) null);
            }
            canvas.restore();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.MosaicEditFragment$b */
    public static /* synthetic */ class C7545b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24129a;

        static {
            int[] iArr = new int[MosaicUtil.Effect.values().length];
            f24129a = iArr;
            try {
                iArr[MosaicUtil.Effect.MOSAIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24129a[MosaicUtil.Effect.BLUR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24129a[MosaicUtil.Effect.FLOWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: r9 */
    private void m28239r9() {
        this.f24127n.m28387b(this.f24092e.f23961C.getWidth(), this.f24092e.f23961C.getHeight());
        this.f24119f.setMosaicBackgroundResource(this.f24092e.f23961C);
        new Thread(new RunnableC7544a()).start();
    }

    /* renamed from: s9 */
    public static MosaicEditFragment m28240s9(EditImageActivity editImageActivity, int i11) {
        MosaicEditFragment mosaicEditFragment = new MosaicEditFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("colorConfig", i11);
        mosaicEditFragment.setArguments(bundle);
        mosaicEditFragment.f24092e = editImageActivity;
        mosaicEditFragment.f24119f = editImageActivity.f23993p;
        return mosaicEditFragment;
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: I4 */
    public void mo28197I4(InterfaceC37730e interfaceC37730e) {
        AsyncTaskC7546c asyncTaskC7546c = this.f24120g;
        if (asyncTaskC7546c != null && !asyncTaskC7546c.isCancelled()) {
            this.f24120g.cancel(true);
        }
        AsyncTaskC7546c asyncTaskC7546c2 = new AsyncTaskC7546c(this.f24092e, interfaceC37730e);
        this.f24120g = asyncTaskC7546c2;
        asyncTaskC7546c2.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, this.f24092e.f23961C);
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: J5 */
    public void mo28198J5() {
        this.f24092e.f23978a.setVisibility(0);
        this.f24119f.setIsOperation(false);
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: N */
    public void mo28199N() {
        this.f24119f.setIsOperation(true);
        m28239r9();
    }

    /* renamed from: p9 */
    public final void m28241p9(MosaicUtil.Effect effect) {
        int i11 = C7545b.f24129a[effect.ordinal()];
        View childAt = ((ViewGroup) (i11 != 1 ? i11 != 2 ? i11 != 3 ? null : this.f24123j : this.f24122i : this.f24121h)).getChildAt(0);
        View view = this.f24125l;
        if (view != null) {
            view.setSelected(false);
        }
        childAt.setSelected(true);
        this.f24125l = childAt;
    }

    /* renamed from: q9 */
    public final boolean m28242q9(MosaicUtil.Effect effect) {
        return this.f24126m.containsKey(effect) && this.f24126m.get(effect) != null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f24121h.setOnClickListener(this);
        this.f24122i.setOnClickListener(this);
        this.f24123j.setOnClickListener(this);
        this.f24124k.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        Bitmap bitmap = this.f24092e.f23961C;
        int id2 = view.getId();
        if (id2 == C7489R.id.action_base) {
            MosaicUtil.Effect effect = MosaicUtil.Effect.MOSAIC;
            if (m28242q9(effect)) {
                this.f24126m.put(effect, this.f24127n.m28390e(this.f24092e.f23961C));
                this.f24119f.setMosaicResource(this.f24126m);
            }
            this.f24119f.setMosaicEffect(effect);
            m28241p9(effect);
        } else if (id2 == C7489R.id.action_ground_glass) {
            MosaicUtil.Effect effect2 = MosaicUtil.Effect.BLUR;
            if (m28242q9(effect2)) {
                this.f24126m.put(effect2, this.f24127n.m28389d(this.f24092e.f23961C));
                this.f24119f.setMosaicResource(this.f24126m);
            }
            this.f24119f.setMosaicEffect(effect2);
            m28241p9(effect2);
        } else if (id2 == C7489R.id.action_flower) {
            MosaicUtil.Effect effect3 = MosaicUtil.Effect.FLOWER;
            if (m28242q9(effect3)) {
                this.f24126m.put(effect3, C40272c.m163514b(NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C7489R.drawable.image_edit_hi4), bitmap.getWidth(), bitmap.getHeight()));
                this.f24119f.setMosaicResource(this.f24126m);
            }
            this.f24119f.setMosaicEffect(effect3);
            m28241p9(effect3);
        } else if (id2 == C7489R.id.paint_revoke) {
            if (this.f24119f.m28396c()) {
                this.f24092e.m28126U5();
            }
            this.f24119f.m28400g();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f24127n = MosaicUtil.m28385h();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C7489R.layout.image_edit_fragment_mosaic, viewGroup, false);
        this.f24121h = viewInflate.findViewById(C7489R.id.action_base);
        this.f24122i = viewInflate.findViewById(C7489R.id.action_ground_glass);
        this.f24123j = viewInflate.findViewById(C7489R.id.action_flower);
        this.f24124k = viewInflate.findViewById(C7489R.id.paint_revoke);
        if (getArguments() != null) {
            this.f24128o = getArguments().getInt("colorConfig", 0);
        }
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
    /* renamed from: U7 */
    public void mo28200U7() {
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: i8 */
    public void mo28201i8() {
    }
}
