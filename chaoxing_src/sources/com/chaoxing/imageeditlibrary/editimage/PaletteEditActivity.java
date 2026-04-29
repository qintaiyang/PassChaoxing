package com.chaoxing.imageeditlibrary.editimage;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.imageeditlibrary.BaseEditActivity;
import com.chaoxing.imageeditlibrary.C7489R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import tc.C40270a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PaletteEditActivity extends BaseEditActivity implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: C */
    public static final String f24027C = "MainActivity";

    /* renamed from: D */
    public static final String f24028D = "inputUrl";

    /* renamed from: E */
    public static final String f24029E = "outputUrl";

    /* renamed from: F */
    public static final int f24030F = 255;

    /* renamed from: G */
    public static final float f24031G = 50.0f;

    /* renamed from: A */
    public View f24032A;

    /* renamed from: B */
    public boolean f24033B = true;

    /* renamed from: a */
    public ImageView f24034a;

    /* renamed from: b */
    public AppCompatSeekBar f24035b;

    /* renamed from: c */
    public AppCompatSeekBar f24036c;

    /* renamed from: d */
    public AppCompatSeekBar f24037d;

    /* renamed from: e */
    public AppCompatSeekBar f24038e;

    /* renamed from: f */
    public Bitmap f24039f;

    /* renamed from: g */
    public TextView f24040g;

    /* renamed from: h */
    public TextView f24041h;

    /* renamed from: i */
    public TextView f24042i;

    /* renamed from: j */
    public String f24043j;

    /* renamed from: k */
    public File f24044k;

    /* renamed from: l */
    public View f24045l;

    /* renamed from: m */
    public View f24046m;

    /* renamed from: n */
    public View f24047n;

    /* renamed from: o */
    public ImageView f24048o;

    /* renamed from: p */
    public TextView f24049p;

    /* renamed from: q */
    public View f24050q;

    /* renamed from: r */
    public ImageView f24051r;

    /* renamed from: s */
    public View f24052s;

    /* renamed from: t */
    public ImageView f24053t;

    /* renamed from: u */
    public View f24054u;

    /* renamed from: v */
    public ImageView f24055v;

    /* renamed from: w */
    public ColorMatrixColorFilter f24056w;

    /* renamed from: x */
    public Animation f24057x;

    /* renamed from: y */
    public Animation f24058y;

    /* renamed from: z */
    public View f24059z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.PaletteEditActivity$c */
    public class AsyncTaskC7530c extends AsyncTask<Bitmap, Void, Boolean> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private AsyncTaskC7530c() {
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Boolean doInBackground(Bitmap[] bitmapArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolDoInBackground2 = doInBackground2(bitmapArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolDoInBackground2;
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public Boolean doInBackground2(Bitmap... bitmapArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (PaletteEditActivity.this.f24039f == null) {
                    Boolean bool = Boolean.FALSE;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return bool;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(PaletteEditActivity.this.f24039f.getWidth(), PaletteEditActivity.this.f24039f.getHeight(), Bitmap.Config.RGB_565);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint(1);
                paint.setColorFilter(PaletteEditActivity.this.f24056w);
                canvas.drawBitmap(PaletteEditActivity.this.f24039f, 0.0f, 0.0f, paint);
                boolean zM163505u = C40270a.m163505u(bitmapCreateBitmap, PaletteEditActivity.this.f24043j, 0, 70);
                bitmapCreateBitmap.recycle();
                Boolean boolValueOf = Boolean.valueOf(zM163505u);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return boolValueOf;
            } catch (Exception e11) {
                e11.printStackTrace();
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean bool) {
            if (!bool.booleanValue()) {
                C6518a.m23606k(PaletteEditActivity.this, "保存图片出现问题").m23623s();
            } else {
                PaletteEditActivity.this.m28161g5();
                PaletteEditActivity.this.finish();
            }
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            super.onPreExecute();
        }
    }

    /* renamed from: h5 */
    public final float m28162h5(int i11) {
        return i11 / 50.0f;
    }

    /* renamed from: i5 */
    public final float m28163i5(int i11) {
        return (i11 / 100.0f) + 0.5f;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.PaletteEditActivity$b */
    public class ViewOnClickListenerC7529b implements View.OnClickListener {
        public ViewOnClickListenerC7529b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 == C7489R.id.back_btn) {
                PaletteEditActivity.this.onBackPressed();
            } else if (id2 == C7489R.id.save_btn) {
                PaletteEditActivity.this.m28168v5();
            } else if (id2 == C7489R.id.ivLogo) {
                PaletteEditActivity.this.m28169w5();
            } else {
                PaletteEditActivity.this.m28170y5(view.getId());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    private void initData() {
        Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(this.f24044k.getAbsolutePath());
        this.f24039f = bitmapDecodeFile;
        this.f24034a.setImageBitmap(bitmapDecodeFile);
    }

    private void initView() {
        this.f24059z = findViewById(C7489R.id.llBottom);
        this.f24032A = findViewById(C7489R.id.titleBar);
        this.f24034a = (ImageView) findViewById(C7489R.id.ivLogo);
        this.f24035b = (AppCompatSeekBar) findViewById(C7489R.id.sbHum);
        this.f24036c = (AppCompatSeekBar) findViewById(C7489R.id.sbSatura);
        this.f24037d = (AppCompatSeekBar) findViewById(C7489R.id.sbLum);
        this.f24038e = (AppCompatSeekBar) findViewById(C7489R.id.sbDefinit);
        this.f24045l = findViewById(C7489R.id.back_btn);
        this.f24046m = findViewById(C7489R.id.save_btn);
        this.f24047n = findViewById(C7489R.id.llDefinit);
        this.f24048o = (ImageView) findViewById(C7489R.id.ivDefinit);
        this.f24049p = (TextView) findViewById(C7489R.id.tvDefinit);
        this.f24050q = findViewById(C7489R.id.llSatura);
        this.f24051r = (ImageView) findViewById(C7489R.id.ivSatura);
        this.f24041h = (TextView) findViewById(C7489R.id.tvSatura);
        this.f24052s = findViewById(C7489R.id.llLum);
        this.f24053t = (ImageView) findViewById(C7489R.id.ivLum);
        this.f24042i = (TextView) findViewById(C7489R.id.tvLum);
        this.f24054u = findViewById(C7489R.id.llHum);
        this.f24055v = (ImageView) findViewById(C7489R.id.ivHum);
        this.f24040g = (TextView) findViewById(C7489R.id.tvHum);
        m28170y5(this.f24052s.getId());
    }

    /* renamed from: s5 */
    private void m28157s5() {
        this.f24035b.setOnSeekBarChangeListener(this);
        this.f24036c.setOnSeekBarChangeListener(this);
        this.f24037d.setOnSeekBarChangeListener(this);
        this.f24038e.setOnSeekBarChangeListener(this);
        this.f24037d.setMax(200);
        this.f24037d.setProgress(100);
        this.f24054u.setOnClickListener(new ViewOnClickListenerC7529b());
        this.f24050q.setOnClickListener(new ViewOnClickListenerC7529b());
        this.f24052s.setOnClickListener(new ViewOnClickListenerC7529b());
        this.f24047n.setOnClickListener(new ViewOnClickListenerC7529b());
        this.f24045l.setOnClickListener(new ViewOnClickListenerC7529b());
        this.f24046m.setOnClickListener(new ViewOnClickListenerC7529b());
        this.f24034a.setOnClickListener(new ViewOnClickListenerC7529b());
    }

    /* renamed from: u5 */
    public static void m28159u5(Activity activity, Bundle bundle) {
        Intent intent = new Intent(activity, (Class<?>) PaletteEditActivity.class);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, 255);
    }

    /* renamed from: x5 */
    private void m28160x5(View view, int i11) {
        if (i11 == 8) {
            view.startAnimation(this.f24058y);
        } else {
            view.startAnimation(this.f24057x);
        }
    }

    /* renamed from: g5 */
    public final void m28161g5() {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putParcelable(f24029E, Uri.fromFile(new File(this.f24043j)));
        intent.putExtras(bundle);
        setResult(-1, intent);
    }

    /* renamed from: j5 */
    public final String m28164j5() {
        return System.currentTimeMillis() + ".png";
    }

    /* renamed from: l5 */
    public final float m28165l5(int i11) {
        return i11 - 100;
    }

    /* renamed from: n5 */
    public final void m28166n5(float f11, float f12, float f13) {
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
        this.f24056w = colorMatrixColorFilter;
        this.f24034a.setColorFilter(colorMatrixColorFilter);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
        float fM28162h5 = m28162h5(this.f24036c.getProgress());
        float fM28163i5 = m28163i5(this.f24035b.getProgress());
        float fM28165l5 = m28165l5(this.f24037d.getProgress());
        Log.i("MainActivity", "onProgressChanged: stature:" + fM28162h5 + "   humValue:" + fM28163i5 + "    lumValue:" + fM28165l5);
        m28166n5(fM28163i5, fM28162h5, fM28165l5);
    }

    /* renamed from: q5 */
    public final void m28167q5() {
        this.f24057x = AnimationUtils.loadAnimation(this, C7489R.anim.image_edit_anim_in);
        this.f24058y = AnimationUtils.loadAnimation(this, C7489R.anim.image_edit_anim_out);
    }

    /* renamed from: v5 */
    public final void m28168v5() {
        new AsyncTaskC7530c().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Bitmap[0]);
    }

    /* renamed from: w5 */
    public final void m28169w5() {
        if (this.f24033B) {
            this.f24059z.setVisibility(8);
            m28160x5(this.f24059z, 8);
            this.f24032A.setVisibility(8);
            m28160x5(this.f24032A, 8);
        } else {
            this.f24059z.setVisibility(0);
            m28160x5(this.f24059z, 0);
            this.f24032A.setVisibility(0);
            m28160x5(this.f24032A, 0);
        }
        this.f24033B = !this.f24033B;
    }

    /* renamed from: y5 */
    public final void m28170y5(int i11) {
        if (i11 == C7489R.id.llHum) {
            this.f24037d.setVisibility(8);
            this.f24036c.setVisibility(8);
            this.f24038e.setVisibility(8);
            this.f24035b.setVisibility(0);
            this.f24048o.setEnabled(false);
            this.f24055v.setEnabled(true);
            this.f24053t.setEnabled(false);
            this.f24051r.setEnabled(false);
            this.f24049p.setTextColor(-1);
            this.f24040g.setTextColor(Color.parseColor("#0099ff"));
            this.f24042i.setTextColor(-1);
            this.f24041h.setTextColor(-1);
            return;
        }
        if (i11 == C7489R.id.llLum) {
            this.f24036c.setVisibility(8);
            this.f24035b.setVisibility(8);
            this.f24038e.setVisibility(8);
            this.f24037d.setVisibility(0);
            this.f24048o.setEnabled(false);
            this.f24055v.setEnabled(false);
            this.f24053t.setEnabled(true);
            this.f24051r.setEnabled(false);
            this.f24049p.setTextColor(-1);
            this.f24040g.setTextColor(-1);
            this.f24042i.setTextColor(Color.parseColor("#0099ff"));
            this.f24041h.setTextColor(-1);
            return;
        }
        if (i11 == C7489R.id.llSatura) {
            this.f24035b.setVisibility(8);
            this.f24037d.setVisibility(8);
            this.f24038e.setVisibility(8);
            this.f24036c.setVisibility(0);
            this.f24048o.setEnabled(false);
            this.f24055v.setEnabled(false);
            this.f24053t.setEnabled(false);
            this.f24051r.setEnabled(true);
            this.f24049p.setTextColor(-1);
            this.f24040g.setTextColor(-1);
            this.f24042i.setTextColor(-1);
            this.f24041h.setTextColor(Color.parseColor("#0099ff"));
            return;
        }
        if (i11 == C7489R.id.llDefinit) {
            this.f24035b.setVisibility(8);
            this.f24037d.setVisibility(8);
            this.f24036c.setVisibility(8);
            this.f24038e.setVisibility(0);
            this.f24048o.setEnabled(true);
            this.f24055v.setEnabled(false);
            this.f24053t.setEnabled(false);
            this.f24051r.setEnabled(false);
            this.f24049p.setTextColor(Color.parseColor("#0099ff"));
            this.f24040g.setTextColor(-1);
            this.f24042i.setTextColor(-1);
            this.f24041h.setTextColor(-1);
        }
    }

    /* renamed from: t5 */
    private boolean m28158t5() {
        Uri uri;
        Bundle extras = getIntent().getExtras();
        if (extras == null || (uri = (Uri) extras.getParcelable(f24028D)) == null) {
            return false;
        }
        File file = new File(uri.getSchemeSpecificPart());
        this.f24044k = file;
        if (!file.exists()) {
            return false;
        }
        Uri uri2 = (Uri) extras.getParcelable(f24029E);
        if (uri2 != null) {
            this.f24043j = uri2.getSchemeSpecificPart();
        } else {
            this.f24043j = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator;
        }
        this.f24043j += m28164j5();
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C7489R.layout.image_edit_activity_palette);
        if (!m28158t5()) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        initView();
        m28157s5();
        initData();
        m28167q5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }
}
