package com.chaoxing.imageeditlibrary.editimage.fragment;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSeekBar;
import be.C2947a;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mc.InterfaceC37728c;
import mc.InterfaceC37730e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PaletteEditFragment extends BaseEditFragment implements SeekBar.OnSeekBarChangeListener, InterfaceC37728c {

    /* renamed from: G */
    public static final String f24137G = "MainActivity";

    /* renamed from: H */
    public static final int f24138H = 255;

    /* renamed from: I */
    public static final float f24139I = 50.0f;

    /* renamed from: A */
    public Animation f24140A;

    /* renamed from: B */
    public Animation f24141B;

    /* renamed from: C */
    public View f24142C;

    /* renamed from: D */
    public ImageView f24143D;

    /* renamed from: E */
    public int f24144E;

    /* renamed from: F */
    public boolean f24145F = true;

    /* renamed from: f */
    public AppCompatSeekBar f24146f;

    /* renamed from: g */
    public AppCompatSeekBar f24147g;

    /* renamed from: h */
    public AppCompatSeekBar f24148h;

    /* renamed from: i */
    public AppCompatSeekBar f24149i;

    /* renamed from: j */
    public TextView f24150j;

    /* renamed from: k */
    public TextView f24151k;

    /* renamed from: l */
    public TextView f24152l;

    /* renamed from: m */
    public View f24153m;

    /* renamed from: n */
    public ImageView f24154n;

    /* renamed from: o */
    public TextView f24155o;

    /* renamed from: p */
    public View f24156p;

    /* renamed from: q */
    public ImageView f24157q;

    /* renamed from: r */
    public View f24158r;

    /* renamed from: s */
    public ImageView f24159s;

    /* renamed from: t */
    public View f24160t;

    /* renamed from: u */
    public ImageView f24161u;

    /* renamed from: v */
    public ColorMatrixColorFilter f24162v;

    /* renamed from: w */
    public List<ColorMatrixColorFilter> f24163w;

    /* renamed from: x */
    public int f24164x;

    /* renamed from: y */
    public int f24165y;

    /* renamed from: z */
    public int f24166z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.PaletteEditFragment$c */
    public class AsyncTaskC7551c extends AsyncTask<Bitmap, Void, Bitmap> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private InterfaceC37730e saveCompletedInte;

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Bitmap doInBackground(Bitmap[] bitmapArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Bitmap bitmapDoInBackground2 = doInBackground2(bitmapArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bitmapDoInBackground2;
        }

        public AsyncTaskC7551c(InterfaceC37730e interfaceC37730e) {
            this.saveCompletedInte = interfaceC37730e;
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public Bitmap doInBackground2(Bitmap... bitmapArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                PaletteEditFragment paletteEditFragment = PaletteEditFragment.this;
                if (paletteEditFragment.f24092e.f23961C == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                Bitmap bitmapCopy = paletteEditFragment.f24144E == 1 ? Bitmap.createBitmap(PaletteEditFragment.this.f24092e.f23961C).copy(Bitmap.Config.ARGB_8888, true) : Bitmap.createBitmap(PaletteEditFragment.this.f24092e.f23961C).copy(Bitmap.Config.RGB_565, true);
                Canvas canvas = new Canvas(bitmapCopy);
                Paint paint = new Paint(1);
                paint.setColorFilter(PaletteEditFragment.this.f24162v);
                canvas.drawBitmap(bitmapCopy, 0.0f, 0.0f, paint);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bitmapCopy;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Bitmap bitmap) {
            if (bitmap == null) {
                C6518a.m23606k(PaletteEditFragment.this.getContext(), "保存图片出现问题").m23623s();
                return;
            }
            PaletteEditFragment.this.f24092e.m28118H5(bitmap);
            InterfaceC37730e interfaceC37730e = this.saveCompletedInte;
            if (interfaceC37730e != null) {
                interfaceC37730e.mo28149a();
            }
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            super.onPreExecute();
        }
    }

    /* renamed from: o9 */
    private float m28257o9(int i11) {
        return i11 / 50.0f;
    }

    /* renamed from: p9 */
    private float m28258p9(int i11) {
        return (i11 / 100.0f) + 0.5f;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.PaletteEditFragment$b */
    public class ViewOnClickListenerC7550b implements View.OnClickListener {
        public ViewOnClickListenerC7550b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 == C7489R.id.ivLogo) {
                PaletteEditFragment.this.m28249A9();
            } else if (id2 == C7489R.id.revoke) {
                PaletteEditFragment.this.m28268z9();
            } else {
                PaletteEditFragment.this.m28251C9(view.getId());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A9 */
    public void m28249A9() {
        if (this.f24145F) {
            this.f24142C.setVisibility(8);
            m28250B9(this.f24142C, 8);
        } else {
            this.f24142C.setVisibility(0);
            m28250B9(this.f24142C, 0);
        }
        this.f24145F = !this.f24145F;
    }

    /* renamed from: B9 */
    private void m28250B9(View view, int i11) {
        if (i11 == 8) {
            view.startAnimation(this.f24141B);
        } else {
            view.startAnimation(this.f24140A);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C9 */
    public void m28251C9(int i11) {
        if (i11 == C7489R.id.llHum) {
            this.f24148h.setVisibility(8);
            this.f24147g.setVisibility(8);
            this.f24149i.setVisibility(8);
            this.f24146f.setVisibility(0);
            this.f24154n.setEnabled(false);
            this.f24161u.setEnabled(true);
            this.f24159s.setEnabled(false);
            this.f24157q.setEnabled(false);
            this.f24155o.setTextColor(-1);
            this.f24150j.setTextColor(Color.parseColor("#0099ff"));
            this.f24152l.setTextColor(-1);
            this.f24151k.setTextColor(-1);
            return;
        }
        if (i11 == C7489R.id.llLum) {
            this.f24147g.setVisibility(8);
            this.f24146f.setVisibility(8);
            this.f24149i.setVisibility(8);
            this.f24148h.setVisibility(0);
            this.f24154n.setEnabled(false);
            this.f24161u.setEnabled(false);
            this.f24159s.setEnabled(true);
            this.f24157q.setEnabled(false);
            this.f24155o.setTextColor(-1);
            this.f24150j.setTextColor(-1);
            this.f24152l.setTextColor(Color.parseColor("#0099ff"));
            this.f24151k.setTextColor(-1);
            return;
        }
        if (i11 == C7489R.id.llSatura) {
            this.f24146f.setVisibility(8);
            this.f24148h.setVisibility(8);
            this.f24149i.setVisibility(8);
            this.f24147g.setVisibility(0);
            this.f24154n.setEnabled(false);
            this.f24161u.setEnabled(false);
            this.f24159s.setEnabled(false);
            this.f24157q.setEnabled(true);
            this.f24155o.setTextColor(-1);
            this.f24150j.setTextColor(-1);
            this.f24152l.setTextColor(-1);
            this.f24151k.setTextColor(Color.parseColor("#0099ff"));
            return;
        }
        if (i11 == C7489R.id.llDefinit) {
            this.f24146f.setVisibility(8);
            this.f24148h.setVisibility(8);
            this.f24147g.setVisibility(8);
            this.f24149i.setVisibility(0);
            this.f24154n.setEnabled(true);
            this.f24161u.setEnabled(false);
            this.f24159s.setEnabled(false);
            this.f24157q.setEnabled(false);
            this.f24155o.setTextColor(Color.parseColor("#0099ff"));
            this.f24150j.setTextColor(-1);
            this.f24152l.setTextColor(-1);
            this.f24151k.setTextColor(-1);
        }
    }

    private void initView(View view) {
        this.f24142C = view.findViewById(C7489R.id.llBottom);
        this.f24146f = (AppCompatSeekBar) view.findViewById(C7489R.id.sbHum);
        this.f24147g = (AppCompatSeekBar) view.findViewById(C7489R.id.sbSatura);
        this.f24148h = (AppCompatSeekBar) view.findViewById(C7489R.id.sbLum);
        this.f24149i = (AppCompatSeekBar) view.findViewById(C7489R.id.sbDefinit);
        this.f24153m = view.findViewById(C7489R.id.llDefinit);
        this.f24154n = (ImageView) view.findViewById(C7489R.id.ivDefinit);
        this.f24155o = (TextView) view.findViewById(C7489R.id.tvDefinit);
        this.f24156p = view.findViewById(C7489R.id.llSatura);
        this.f24157q = (ImageView) view.findViewById(C7489R.id.ivSatura);
        this.f24151k = (TextView) view.findViewById(C7489R.id.tvSatura);
        this.f24158r = view.findViewById(C7489R.id.llLum);
        this.f24159s = (ImageView) view.findViewById(C7489R.id.ivLum);
        this.f24152l = (TextView) view.findViewById(C7489R.id.tvLum);
        this.f24160t = view.findViewById(C7489R.id.llHum);
        this.f24161u = (ImageView) view.findViewById(C7489R.id.ivHum);
        this.f24150j = (TextView) view.findViewById(C7489R.id.tvHum);
        this.f24143D = (ImageView) view.findViewById(C7489R.id.revoke);
        m28251C9(this.f24158r.getId());
    }

    /* renamed from: q9 */
    private String m28259q9() {
        return System.currentTimeMillis() + ".png";
    }

    /* renamed from: r9 */
    private float m28260r9(int i11) {
        return i11 - 100;
    }

    /* renamed from: s9 */
    private void m28261s9(float f11, float f12, float f13) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.set(new float[]{1.0f, 0.0f, 0.0f, 0.0f, f13, 0.0f, 1.0f, 0.0f, 0.0f, f13, 0.0f, 0.0f, 1.0f, 0.0f, f13, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        ColorMatrix colorMatrix2 = new ColorMatrix();
        colorMatrix2.setScale(f11, f11, f11, 1.0f);
        ColorMatrix colorMatrix3 = new ColorMatrix();
        colorMatrix3.setSaturation(f12);
        ColorMatrix colorMatrix4 = new ColorMatrix();
        colorMatrix4.postConcat(colorMatrix);
        colorMatrix4.postConcat(colorMatrix3);
        colorMatrix4.postConcat(colorMatrix2);
        String str = "";
        for (float f14 : colorMatrix4.getArray()) {
            str = str + f14 + ",";
        }
        ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix4);
        this.f24162v = colorMatrixColorFilter;
        this.f24092e.f23978a.setColorFilter(colorMatrixColorFilter);
    }

    /* renamed from: u9 */
    private void m28263u9() {
        this.f24163w = new ArrayList();
    }

    /* renamed from: v9 */
    private void m28264v9() {
        this.f24146f.setOnSeekBarChangeListener(this);
        this.f24147g.setOnSeekBarChangeListener(this);
        this.f24148h.setOnSeekBarChangeListener(this);
        this.f24149i.setOnSeekBarChangeListener(this);
        this.f24148h.setMax(200);
        this.f24148h.setProgress(100);
        this.f24160t.setOnClickListener(new ViewOnClickListenerC7550b());
        this.f24156p.setOnClickListener(new ViewOnClickListenerC7550b());
        this.f24158r.setOnClickListener(new ViewOnClickListenerC7550b());
        this.f24153m.setOnClickListener(new ViewOnClickListenerC7550b());
        this.f24143D.setOnClickListener(new ViewOnClickListenerC7550b());
    }

    /* renamed from: w9 */
    public static void m28265w9(Activity activity, Bundle bundle) {
        Intent intent = new Intent(activity, (Class<?>) PaletteEditFragment.class);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, 255);
    }

    /* renamed from: x9 */
    public static PaletteEditFragment m28266x9(EditImageActivity editImageActivity, int i11) {
        PaletteEditFragment paletteEditFragment = new PaletteEditFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("colorConfig", i11);
        paletteEditFragment.setArguments(bundle);
        paletteEditFragment.f24092e = editImageActivity;
        return paletteEditFragment;
    }

    @Override // mc.InterfaceC37728c
    /* renamed from: I4 */
    public void mo28197I4(InterfaceC37730e interfaceC37730e) {
        new AsyncTaskC7551c(interfaceC37730e).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Bitmap[0]);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
        float fM28257o9 = m28257o9(this.f24147g.getProgress());
        float fM28258p9 = m28258p9(this.f24146f.getProgress());
        float fM28260r9 = m28260r9(this.f24148h.getProgress());
        Log.i("MainActivity", "onProgressChanged: stature:" + fM28257o9 + "   humValue:" + fM28258p9 + "    lumValue:" + fM28260r9);
        m28261s9(fM28258p9, fM28257o9, fM28260r9);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        if (seekBar == this.f24147g) {
            this.f24164x = seekBar.getProgress();
        } else if (seekBar == this.f24148h) {
            this.f24166z = seekBar.getProgress();
        } else if (seekBar == this.f24146f) {
            this.f24165y = seekBar.getProgress();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        this.f24163w.add(this.f24162v);
        this.f24092e.m28123O5();
        C2947a.m4223g(EditImageActivity.f23954Y).postValue(Boolean.TRUE);
    }

    /* renamed from: y9 */
    public final void m28267y9() {
        if (this.f24147g.getVisibility() == 0) {
            this.f24147g.setProgress(this.f24164x);
        } else if (this.f24146f.getVisibility() == 0) {
            this.f24146f.setProgress(this.f24165y);
        } else if (this.f24148h.getVisibility() == 0) {
            this.f24148h.setProgress(this.f24166z);
        }
    }

    /* renamed from: z9 */
    public final void m28268z9() {
        List<ColorMatrixColorFilter> list = this.f24163w;
        if (list == null || list.isEmpty()) {
            C2947a.m4223g(EditImageActivity.f23954Y).postValue(Boolean.FALSE);
            return;
        }
        this.f24092e.m28126U5();
        this.f24163w.remove(r0.size() - 1);
        if (this.f24163w.isEmpty()) {
            C2947a.m4223g(EditImageActivity.f23954Y).postValue(Boolean.FALSE);
        }
        this.f24092e.f23978a.clearColorFilter();
        m28267y9();
        Iterator<ColorMatrixColorFilter> it = this.f24163w.iterator();
        while (it.hasNext()) {
            this.f24092e.f23978a.setColorFilter(it.next());
        }
    }

    /* renamed from: t9 */
    private void m28262t9() {
        this.f24140A = AnimationUtils.loadAnimation(getContext(), C7489R.anim.image_edit_anim_in);
        this.f24141B = AnimationUtils.loadAnimation(getContext(), C7489R.anim.image_edit_anim_out);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C7489R.layout.image_edit_fragment_palette, viewGroup, false);
        if (getArguments() != null) {
            this.f24144E = getArguments().getInt("colorConfig", 0);
        }
        initView(viewInflate);
        m28263u9();
        m28264v9();
        m28262t9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f24163w.clear();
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
    /* renamed from: N */
    public void mo28199N() {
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
