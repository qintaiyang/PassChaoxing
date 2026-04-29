package com.chaoxing.imageeditlibrary.editimage;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.core.content.ContextCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import be.C2947a;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.imageeditlibrary.BaseEditActivity;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.EditorParams;
import com.chaoxing.imageeditlibrary.coper.CropImage;
import com.chaoxing.imageeditlibrary.editimage.contorl.SaveMode;
import com.chaoxing.imageeditlibrary.editimage.fragment.MainMenuFragment;
import com.chaoxing.imageeditlibrary.editimage.view.BottomItem;
import com.chaoxing.imageeditlibrary.editimage.view.CustomPaintView;
import com.chaoxing.imageeditlibrary.editimage.view.PinchImageView;
import com.chaoxing.imageeditlibrary.editimage.view.StickerView;
import com.chaoxing.imageeditlibrary.editimage.view.TextStickerView;
import com.chaoxing.imageeditlibrary.editimage.view.mosaic.MosaicView;
import com.chaoxing.library.app.DialogC8106g;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mc.InterfaceC37726a;
import mc.InterfaceC37728c;
import mc.InterfaceC37729d;
import mc.InterfaceC37730e;
import p620ha.C33617e;
import p681jc.C35133c;
import p809oc.C38130d;
import tc.C40270a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class EditImageActivity extends BaseEditActivity {

    /* renamed from: C0 */
    public static final int f23948C0 = 1;

    /* renamed from: T */
    public static final String f23949T = "EditImageActivity";

    /* renamed from: U */
    public static final String f23950U = "params";

    /* renamed from: V */
    public static final String f23951V = "save_file_path";

    /* renamed from: W */
    public static final String f23952W = "image_is_edit";

    /* renamed from: X */
    public static final String f23953X = "resultType";

    /* renamed from: Y */
    public static final String f23954Y = "IMAGE_EDIT_CHANGE";

    /* renamed from: Z */
    public static final int f23955Z = 65280;

    /* renamed from: a0 */
    public static final int f23956a0 = 240;

    /* renamed from: b0 */
    public static final int f23957b0 = 241;

    /* renamed from: c0 */
    public static final int f23958c0 = 0;

    /* renamed from: C */
    public Bitmap f23961C;

    /* renamed from: E */
    public EditorParams f23963E;

    /* renamed from: F */
    public String f23964F;

    /* renamed from: H */
    public int f23966H;

    /* renamed from: I */
    public String f23967I;

    /* renamed from: J */
    public int f23968J;

    /* renamed from: K */
    public int f23969K;

    /* renamed from: a */
    public PinchImageView f23978a;

    /* renamed from: b */
    public View f23979b;

    /* renamed from: c */
    public ViewFlipper f23980c;

    /* renamed from: d */
    public View f23981d;

    /* renamed from: e */
    public TextView f23982e;

    /* renamed from: f */
    public View f23983f;

    /* renamed from: g */
    public View f23984g;

    /* renamed from: h */
    public View f23985h;

    /* renamed from: i */
    public View f23986i;

    /* renamed from: j */
    public View f23987j;

    /* renamed from: k */
    public View f23988k;

    /* renamed from: l */
    public View f23989l;

    /* renamed from: m */
    public StickerView f23990m;

    /* renamed from: n */
    public RelativeLayout f23991n;

    /* renamed from: o */
    public CustomPaintView f23992o;

    /* renamed from: p */
    public MosaicView f23993p;

    /* renamed from: q */
    public View f23994q;

    /* renamed from: r */
    public TextStickerView f23995r;

    /* renamed from: t */
    public Animation f23997t;

    /* renamed from: u */
    public Animation f23998u;

    /* renamed from: v */
    public MainMenuFragment f23999v;

    /* renamed from: x */
    public AsyncTaskC7525n f24001x;

    /* renamed from: y */
    public AsyncTaskC7527p f24002y;

    /* renamed from: z */
    public SaveMode.C7532b f24003z;

    /* renamed from: s */
    public List<TextStickerView> f23996s = new ArrayList();

    /* renamed from: w */
    public Handler f24000w = new Handler();

    /* renamed from: A */
    public int f23959A = 0;

    /* renamed from: B */
    public boolean f23960B = false;

    /* renamed from: D */
    public MediatorLiveData<Bitmap> f23962D = new MediatorLiveData<>();

    /* renamed from: G */
    public int f23965G = 0;

    /* renamed from: L */
    public Observer f23970L = new C7515d();

    /* renamed from: M */
    public MainMenuFragment.InterfaceC7543b f23971M = new C7520i();

    /* renamed from: N */
    public InterfaceC37729d f23972N = new C7521j();

    /* renamed from: O */
    public boolean f23973O = false;

    /* renamed from: P */
    public boolean f23974P = false;

    /* renamed from: Q */
    public InterfaceC37729d f23975Q = new C7522k();

    /* renamed from: R */
    public Handler f23976R = new HandlerC7523l();

    /* renamed from: S */
    public TextStickerView.InterfaceC7571a f23977S = new C7514c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$a */
    public class DialogInterfaceOnClickListenerC7512a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC7512a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.cancel();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$b */
    public class DialogInterfaceOnClickListenerC7513b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC7513b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            C35133c.m139302a();
            EditImageActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$c */
    public class C7514c implements TextStickerView.InterfaceC7571a {
        @Override // com.chaoxing.imageeditlibrary.editimage.view.TextStickerView.InterfaceC7571a
        public void onEditClick(View view) {
            TextStickerView textStickerView = (TextStickerView) view;
            if (EditImageActivity.this.f23995r != null && EditImageActivity.this.f23995r.equals(textStickerView)) {
                Bundle bundle = new Bundle();
                bundle.putString("inputText", textStickerView.getText());
                bundle.putInt("textColor", textStickerView.getTextColor());
                bundle.putInt("textBgColor", textStickerView.getTextBgColor());
                bundle.putInt("operationType", 1);
                AddTextEditActivity.m28088X4(EditImageActivity.this, bundle, 65280);
                return;
            }
            for (TextStickerView textStickerView2 : EditImageActivity.this.f23996s) {
                if (!textStickerView2.equals(textStickerView)) {
                    textStickerView2.setShowHelpBox(false);
                    view.invalidate();
                }
            }
            EditImageActivity.this.f23995r = textStickerView;
        }

        public C7514c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$d */
    public class C7515d implements Observer<Object> {
        public C7515d() {
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object obj) {
            EditImageActivity.this.m28136g6(((Boolean) obj).booleanValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$e */
    public class ViewOnClickListenerC7516e implements View.OnClickListener {
        public ViewOnClickListenerC7516e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditImageActivity.this.f23963E.getShowMenu() == 1) {
                EditImageActivity.this.m28134c6();
            } else {
                EditImageActivity.this.new ViewOnClickListenerC7526o(Boolean.TRUE, null).onClick(EditImageActivity.this.f23982e);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$f */
    public class ViewOnClickListenerC7517f implements View.OnClickListener {
        public ViewOnClickListenerC7517f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            EditImageActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$g */
    public class C7518g implements PinchImageView.InterfaceC7568g {
        public C7518g() {
        }

        @Override // com.chaoxing.imageeditlibrary.editimage.view.PinchImageView.InterfaceC7568g
        /* renamed from: a */
        public void mo28137a(PinchImageView pinchImageView) {
            EditImageActivity.this.m28121K5(pinchImageView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$h */
    public class C7519h implements C38130d.g {
        public C7519h() {
        }

        @Override // p809oc.C38130d.g
        /* renamed from: a */
        public void mo28138a(BottomItem bottomItem) {
            EditImageActivity.this.f23967I = bottomItem.getTitle();
            EditImageActivity.this.m28130Y5(0, true);
            EditImageActivity.this.new ViewOnClickListenerC7526o(Boolean.TRUE, null).onClick(EditImageActivity.this.f23982e);
        }

        @Override // p809oc.C38130d.g
        public void onCancel() {
            EditImageActivity.this.m28130Y5(0, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$i */
    public class C7520i implements MainMenuFragment.InterfaceC7543b {
        public C7520i() {
        }

        @Override // com.chaoxing.imageeditlibrary.editimage.fragment.MainMenuFragment.InterfaceC7543b
        /* renamed from: a */
        public void mo28139a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$j */
    public class C7521j implements InterfaceC37729d {

        /* renamed from: a */
        public boolean f24013a = false;

        /* renamed from: b */
        public boolean f24014b = true;

        public C7521j() {
        }

        @Override // mc.InterfaceC37729d
        /* renamed from: a */
        public void mo28140a() {
            Log.i(EditImageActivity.f23949T, "onTouchDown: ");
            this.f24013a = EditImageActivity.this.m28122L5() == 0;
        }

        @Override // mc.InterfaceC37729d
        /* renamed from: b */
        public void mo28141b() {
            Log.i(EditImageActivity.f23949T, "onTouchUp: ");
            if (this.f24013a) {
                EditImageActivity.this.m28130Y5(8, true);
            } else if (SaveMode.m28171a().m28172b() != SaveMode.EditMode.NONE) {
                EditImageActivity.this.m28130Y5(0, true);
            } else if (this.f24014b) {
                EditImageActivity.this.m28130Y5(8, false);
                this.f24014b = false;
            } else {
                EditImageActivity.this.m28130Y5(0, false);
                this.f24014b = true;
            }
            EditImageActivity.this.m28135e6();
        }

        @Override // mc.InterfaceC37729d
        /* renamed from: c */
        public void mo28142c() {
            Log.i(EditImageActivity.f23949T, "onTouchMove: ");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$k */
    public class C7522k implements InterfaceC37729d {

        /* renamed from: a */
        public boolean f24016a = true;

        public C7522k() {
        }

        @Override // mc.InterfaceC37729d
        /* renamed from: b */
        public void mo28141b() {
            EditImageActivity.this.f23974P = false;
            if (EditImageActivity.this.f23973O) {
                this.f24016a = true;
                EditImageActivity.this.m28129X5();
            } else if (this.f24016a) {
                EditImageActivity.this.m28130Y5(8, true);
                this.f24016a = false;
            } else {
                EditImageActivity.this.m28130Y5(0, true);
                this.f24016a = true;
                EditImageActivity.this.f23973O = false;
            }
            EditImageActivity.this.m28135e6();
        }

        @Override // mc.InterfaceC37729d
        /* renamed from: c */
        public void mo28142c() {
            EditImageActivity.this.f23974P = true;
            if (EditImageActivity.this.f23973O) {
                return;
            }
            EditImageActivity.this.f23973O = true;
            if (this.f24016a) {
                EditImageActivity.this.m28130Y5(8, true);
                EditImageActivity.this.m28123O5();
            }
        }

        @Override // mc.InterfaceC37729d
        /* renamed from: a */
        public void mo28140a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$l */
    public class HandlerC7523l extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC7523l() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Log.i(EditImageActivity.f23949T, "handleMessage: ");
            if (!EditImageActivity.this.f23974P) {
                EditImageActivity.this.m28130Y5(0, true);
                EditImageActivity.this.f23973O = false;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$m */
    public final class ViewOnClickListenerC7524m implements View.OnClickListener {
        public ViewOnClickListenerC7524m() {
        }

        public /* synthetic */ ViewOnClickListenerC7524m(EditImageActivity editImageActivity, C7515d c7515d) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            EditImageActivity.this.f24003z.m28175b().mo28197I4(null);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$n */
    public final class AsyncTaskC7525n extends AsyncTask<Uri, Void, Bitmap> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$n$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EditImageActivity editImageActivity = EditImageActivity.this;
                editImageActivity.m28121K5(editImageActivity.f23978a);
                EditImageActivity.this.f23999v.m28231o9();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        private AsyncTaskC7525n() {
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Bitmap doInBackground(Uri[] uriArr) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Bitmap bitmapDoInBackground2 = doInBackground2(uriArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bitmapDoInBackground2;
        }

        public /* synthetic */ AsyncTaskC7525n(EditImageActivity editImageActivity, C7515d c7515d) {
            this();
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public Bitmap doInBackground2(Uri... uriArr) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Bitmap bitmapM163498m = C40270a.m163498m(EditImageActivity.this.getApplicationContext(), uriArr[0], EditImageActivity.this.f23968J, EditImageActivity.this.f23969K, EditImageActivity.this.f23965G);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bitmapM163498m;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Bitmap bitmap) {
            super.onPostExecute((AsyncTaskC7525n) bitmap);
            Bitmap bitmap2 = EditImageActivity.this.f23961C;
            if (bitmap2 != null) {
                bitmap2.recycle();
                EditImageActivity.this.f23961C = null;
                System.gc();
            }
            EditImageActivity editImageActivity = EditImageActivity.this;
            editImageActivity.f23961C = bitmap;
            editImageActivity.f23962D.postValue(EditImageActivity.this.f23961C);
            EditImageActivity.this.f23978a.setImageBitmap(bitmap);
            EditImageActivity.this.f24000w.postDelayed(new a(), 300L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$o */
    public final class ViewOnClickListenerC7526o implements View.OnClickListener {

        /* renamed from: a */
        public final Boolean f24019a;

        /* renamed from: b */
        public final InterfaceC37730e f24020b;

        /* renamed from: c */
        public SaveMode.EditMode[] f24021c;

        /* renamed from: d */
        public int f24022d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$o$a */
        public class a implements InterfaceC37730e {

            /* renamed from: a */
            public final /* synthetic */ View f24024a;

            /* renamed from: b */
            public final /* synthetic */ boolean f24025b;

            public a(View view, boolean z11) {
                this.f24024a = view;
                this.f24025b = z11;
            }

            @Override // mc.InterfaceC37730e
            /* renamed from: a */
            public void mo28149a() {
                if (ViewOnClickListenerC7526o.this.f24022d < ViewOnClickListenerC7526o.this.f24021c.length) {
                    ViewOnClickListenerC7526o.this.m28148f(this.f24024a, this.f24025b);
                    return;
                }
                if (!ViewOnClickListenerC7526o.this.f24019a.booleanValue()) {
                    ViewOnClickListenerC7526o viewOnClickListenerC7526o = ViewOnClickListenerC7526o.this;
                    EditImageActivity.this.m28119I5(this.f24025b, viewOnClickListenerC7526o.f24020b);
                    return;
                }
                ViewOnClickListenerC7526o viewOnClickListenerC7526o2 = ViewOnClickListenerC7526o.this;
                EditImageActivity editImageActivity = EditImageActivity.this;
                if (editImageActivity.f23959A == 0) {
                    editImageActivity.m28125T5(false);
                } else {
                    editImageActivity.m28119I5(this.f24025b, viewOnClickListenerC7526o2.f24020b);
                }
            }
        }

        public ViewOnClickListenerC7526o(Boolean bool, InterfaceC37730e interfaceC37730e) {
            this.f24019a = bool;
            this.f24020b = interfaceC37730e;
        }

        /* renamed from: f */
        public final void m28148f(View view, boolean z11) {
            SaveMode.EditMode[] editModeArr = this.f24021c;
            int i11 = this.f24022d;
            SaveMode.EditMode editMode = editModeArr[i11];
            if (editMode != SaveMode.EditMode.NONE && (editMode != SaveMode.EditMode.CROP || this.f24020b == null)) {
                SaveMode.C7532b c7532b = EditImageActivity.this.f24003z;
                this.f24022d = i11 + 1;
                InterfaceC37728c interfaceC37728c = (InterfaceC37728c) c7532b.m28176c(editMode);
                if (interfaceC37728c != null) {
                    interfaceC37728c.mo28197I4(new a(view, z11));
                    return;
                }
                return;
            }
            int i12 = i11 + 1;
            this.f24022d = i12;
            if (i12 < editModeArr.length) {
                m28148f(view, z11);
                return;
            }
            if (!this.f24019a.booleanValue()) {
                EditImageActivity.this.m28119I5(z11, this.f24020b);
                return;
            }
            EditImageActivity editImageActivity = EditImageActivity.this;
            if (editImageActivity.f23959A == 0) {
                editImageActivity.m28125T5(false);
            } else {
                editImageActivity.m28119I5(z11, this.f24020b);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f24021c = SaveMode.EditMode.values();
            boolean z11 = false;
            this.f24022d = 0;
            if (view != null) {
                z11 = true;
            }
            m28148f(view, z11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.EditImageActivity$p */
    public final class AsyncTaskC7527p extends AsyncTask<Bitmap, Void, Boolean> {
        private InterfaceC37730e mListener;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private boolean shouldBack;

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Boolean doInBackground(Bitmap[] bitmapArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolDoInBackground2 = doInBackground2(bitmapArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolDoInBackground2;
        }

        public AsyncTaskC7527p(boolean z11) {
            this.shouldBack = z11;
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public Boolean doInBackground2(Bitmap... bitmapArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TextUtils.isEmpty(EditImageActivity.this.f23964F)) {
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            Bitmap bitmap = bitmapArr[0];
            EditImageActivity editImageActivity = EditImageActivity.this;
            Boolean boolValueOf = Boolean.valueOf(C40270a.m163505u(bitmap, editImageActivity.f23964F, editImageActivity.f23965G, EditImageActivity.this.f23966H));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // android.os.AsyncTask
        public void onCancelled() {
            super.onCancelled();
            EditImageActivity.this.f23989l.setVisibility(8);
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean bool) {
            super.onPostExecute((AsyncTaskC7527p) bool);
            if (EditImageActivity.this.isFinishing()) {
                return;
            }
            EditImageActivity.this.f23989l.setVisibility(8);
            InterfaceC37730e interfaceC37730e = this.mListener;
            if (interfaceC37730e != null) {
                interfaceC37730e.mo28149a();
            }
            if (!bool.booleanValue()) {
                if (EditImageActivity.this.isFinishing()) {
                    return;
                }
                C6518a.m23605j(EditImageActivity.this, C7489R.string.image_edit_save_error).m23623s();
            } else {
                EditImageActivity.this.m28128W5();
                if (this.shouldBack) {
                    EditImageActivity.this.m28125T5(false);
                }
            }
        }

        public void setLintener(InterfaceC37730e interfaceC37730e) {
            this.mListener = interfaceC37730e;
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            super.onPreExecute();
            EditImageActivity.this.f23989l.setVisibility(0);
        }

        @Override // android.os.AsyncTask
        public void onCancelled(Boolean bool) {
            super.onCancelled((AsyncTaskC7527p) bool);
            EditImageActivity.this.f23989l.setVisibility(8);
        }
    }

    /* renamed from: W5 */
    public void m28128W5() {
        this.f23960B = true;
    }

    /* renamed from: Z5 */
    public void m28131Z5(String str, int i11, int i12, int i13) {
        if (i13 != 0) {
            if (i13 == 1) {
                for (TextStickerView textStickerView : this.f23996s) {
                    if (this.f23995r.equals(textStickerView)) {
                        textStickerView.setTextColor(i11);
                        textStickerView.setTextBgColor(i12);
                        textStickerView.setText(str);
                        return;
                    }
                }
                return;
            }
            return;
        }
        for (TextStickerView textStickerView2 : this.f23996s) {
            if (textStickerView2.m28380k()) {
                textStickerView2.setShowHelpBox(false);
                textStickerView2.invalidate();
            }
        }
        TextStickerView textStickerView3 = new TextStickerView(this);
        textStickerView3.setTextColor(i11);
        textStickerView3.setTextBgColor(i12);
        textStickerView3.setText(str);
        textStickerView3.setIsOperation(true);
        textStickerView3.setOnViewTouthListener(this.f23972N);
        textStickerView3.setOnEditClickListener(this.f23977S);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        textStickerView3.setLayoutParams(layoutParams);
        this.f23991n.addView(textStickerView3);
        this.f23996s.add(textStickerView3);
        this.f23995r = textStickerView3;
        C2947a.m4223g(f23954Y).postValue(Boolean.TRUE);
        m28123O5();
    }

    private void init() {
        EditorParams editorParams = this.f23963E;
        if (editorParams == null || editorParams.getImageUri() == null) {
            C6518a.m23605j(this, C7489R.string.image_edit_no_choose).m23623s();
            finish();
        } else {
            this.f23997t = AnimationUtils.loadAnimation(this, C7489R.anim.image_edit_anim_in);
            this.f23998u = AnimationUtils.loadAnimation(this, C7489R.anim.image_edit_anim_out);
            m28124R5(this.f23963E.getImageUri());
        }
    }

    /* renamed from: E5 */
    public final void m28115E5() {
        C2947a.m4223g(f23954Y).observe(this, this.f23970L);
    }

    /* renamed from: F5 */
    public void m28116F5() {
        InterfaceC37728c interfaceC37728cM28175b = this.f24003z.m28175b();
        SaveMode.EditMode editModeM28172b = SaveMode.m28171a().m28172b();
        SaveMode.EditMode editMode = SaveMode.EditMode.NONE;
        if (editModeM28172b != editMode && interfaceC37728cM28175b != null) {
            interfaceC37728cM28175b.mo28198J5();
            SaveMode.m28171a().m28173c(editMode);
        }
        this.f24003z.m28179f(editMode);
    }

    /* renamed from: G5 */
    public boolean m28117G5() {
        return this.f23960B || this.f23959A == 0;
    }

    /* renamed from: H5 */
    public void m28118H5(Bitmap bitmap) {
        if (bitmap != null) {
            Bitmap bitmap2 = this.f23961C;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                this.f23961C.recycle();
            }
            this.f23961C = bitmap;
            this.f23978a.setImageBitmap(bitmap);
        }
    }

    /* renamed from: I5 */
    public void m28119I5(boolean z11, InterfaceC37730e interfaceC37730e) {
        if (this.f23959A <= 0) {
            return;
        }
        if (interfaceC37730e != null) {
            ((InterfaceC37726a) interfaceC37730e).mo28224b(this.f23961C);
            return;
        }
        AsyncTaskC7527p asyncTaskC7527p = this.f24002y;
        if (asyncTaskC7527p != null) {
            asyncTaskC7527p.cancel(true);
        }
        AsyncTaskC7527p asyncTaskC7527p2 = new AsyncTaskC7527p(z11);
        this.f24002y = asyncTaskC7527p2;
        asyncTaskC7527p2.setLintener(interfaceC37730e);
        this.f24002y.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, this.f23961C);
    }

    /* renamed from: J5 */
    public MediatorLiveData<Bitmap> m28120J5() {
        return this.f23962D;
    }

    /* renamed from: K5 */
    public final void m28121K5(PinchImageView pinchImageView) {
        if (pinchImageView == null || !pinchImageView.m28342y()) {
            return;
        }
        Matrix matrixM28341w = pinchImageView.m28341w(null);
        RectF rectFM28339u = pinchImageView.m28339u(null);
        this.f23992o.m28303i(matrixM28341w, rectFM28339u);
        this.f23993p.m28399f(matrixM28341w, rectFM28339u);
        Iterator<TextStickerView> it = this.f23996s.iterator();
        while (it.hasNext()) {
            it.next().m28383n(matrixM28341w, rectFM28339u);
        }
        this.f23990m.m28369e(matrixM28341w, rectFM28339u);
    }

    /* renamed from: L5 */
    public final int m28122L5() {
        return this.f23987j.getVisibility();
    }

    /* renamed from: O5 */
    public void m28123O5() {
        this.f23959A++;
        this.f23960B = false;
    }

    /* renamed from: R5 */
    public void m28124R5(Uri uri) {
        AsyncTaskC7525n asyncTaskC7525n = this.f24001x;
        if (asyncTaskC7525n != null) {
            asyncTaskC7525n.cancel(true);
        }
        AsyncTaskC7525n asyncTaskC7525n2 = new AsyncTaskC7525n(this, null);
        this.f24001x = asyncTaskC7525n2;
        asyncTaskC7525n2.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri);
    }

    /* renamed from: T5 */
    public void m28125T5(boolean z11) {
        EditorParams editorParams;
        File file = new File(this.f23964F);
        if (file.exists() && (editorParams = this.f23963E) != null && editorParams.isInsertGallery()) {
            C33617e.m135921p(this, Uri.fromFile(file));
        }
        Intent intent = new Intent();
        intent.putExtra(f23951V, this.f23964F);
        intent.putExtra(f23952W, this.f23959A > 0);
        intent.putExtra(f23953X, this.f23967I);
        setResult(-1, intent);
        boolean z12 = this.f23959A > 0;
        if (z11 || !C35133c.m139303b(this, this.f23964F, z12, this.f23967I)) {
            finish();
        }
    }

    /* renamed from: U5 */
    public void m28126U5() {
        this.f23959A--;
    }

    /* renamed from: V5 */
    public void m28127V5(SaveMode.EditMode editMode) {
        if (editMode == SaveMode.EditMode.CROP) {
            this.f23985h.setBackgroundColor(ContextCompat.getColor(this, C7489R.color.image_edit_black));
            this.f23994q.setBackgroundColor(ContextCompat.getColor(this, C7489R.color.image_edit_black));
        } else {
            this.f23985h.setBackgroundColor(ContextCompat.getColor(this, C7489R.color.image_edit_bottom_banner_bg));
            this.f23994q.setBackgroundColor(ContextCompat.getColor(this, C7489R.color.image_edit_color_af000000));
        }
    }

    /* renamed from: X5 */
    public final void m28129X5() {
        this.f23976R.removeMessages(0);
        this.f23976R.sendEmptyMessageDelayed(0, 600L);
    }

    /* renamed from: Y5 */
    public final void m28130Y5(int i11, boolean z11) {
        this.f23985h.setVisibility(i11);
        m28132a6(this.f23985h, i11);
        this.f23986i.setVisibility(i11);
        m28132a6(this.f23986i, i11);
        if (z11) {
            this.f23987j.setVisibility(i11);
            m28132a6(this.f23987j, i11);
        }
    }

    /* renamed from: a6 */
    public final void m28132a6(View view, int i11) {
        if (i11 == 8) {
            view.startAnimation(this.f23998u);
        } else {
            view.startAnimation(this.f23997t);
        }
    }

    /* renamed from: b6 */
    public final void m28133b6() {
        DialogC8106g dialogC8106g = new DialogC8106g(this);
        dialogC8106g.m31044y(C7489R.string.image_edit_exit_without_save).setCancelable(false);
        dialogC8106g.m31026K(C7489R.string.image_edit_confirm, new DialogInterfaceOnClickListenerC7513b()).m31021F(C7489R.string.image_edit_cancel, new DialogInterfaceOnClickListenerC7512a());
        dialogC8106g.show();
    }

    /* renamed from: c6 */
    public final void m28134c6() {
        m28130Y5(8, true);
        ArrayList arrayList = new ArrayList();
        if (this.f23963E.getMenuList() != null) {
            arrayList.addAll(this.f23963E.getMenuList());
        }
        C38130d c38130d = new C38130d();
        c38130d.m156974g(this, arrayList);
        c38130d.m156986s(new C7519h());
        c38130d.m156987t(this.f23985h);
    }

    /* renamed from: e6 */
    public final void m28135e6() {
        Iterator<TextStickerView> it = this.f23996s.iterator();
        while (it.hasNext()) {
            if (it.next().m28380k()) {
                return;
            }
        }
        this.f23995r = null;
    }

    /* renamed from: g6 */
    public final void m28136g6(boolean z11) {
        TextView textView = this.f23982e;
        if (textView != null) {
            if (z11) {
                textView.setEnabled(true);
                this.f23982e.setTextColor(ContextCompat.getColor(this, C7489R.color.image_edit_blue));
            } else {
                textView.setEnabled(false);
                this.f23982e.setTextColor(ContextCompat.getColor(this, C7489R.color.image_edit_gray_999999));
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        Boolean bool = Boolean.TRUE;
        if (SaveMode.m28171a().m28172b() == SaveMode.EditMode.TEXT && this.f24003z.m28175b() != null) {
            bool = Boolean.FALSE;
        }
        if (this.f23963E.isShowCancelDialog() && this.f23959A > 0) {
            m28133b6();
            return;
        }
        m28116F5();
        if (bool.booleanValue()) {
            C35133c.m139302a();
            if (this.f23963E.isShowCancelDialog() || !m28117G5()) {
                finish();
            } else {
                m28125T5(true);
            }
        }
    }

    /* renamed from: P5 */
    private void m28091P5() {
        EditorParams editorParams = (EditorParams) getIntent().getParcelableExtra("params");
        this.f23963E = editorParams;
        if (editorParams == null) {
            this.f23963E = new EditorParams();
        }
        this.f23964F = this.f23963E.getOutputPath();
        this.f23965G = this.f23963E.getOutputType();
        int compressQuality = this.f23963E.getCompressQuality();
        this.f23966H = compressQuality;
        if (compressQuality == 0) {
            this.f23966H = 80;
        }
    }

    /* renamed from: d6 */
    public static void m28097d6(Activity activity, int i11, String str, String str2, int i12) {
        if (TextUtils.isEmpty(str)) {
            C6518a.m23605j(activity, C7489R.string.image_edit_no_choose).m23623s();
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) EditImageActivity.class);
        intent.putExtra("file_path", str);
        intent.putExtra("extra_output", str2);
        intent.putExtra("showMenu", i11);
        activity.startActivityForResult(intent, i12);
    }

    private void initView() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f23968J = displayMetrics.widthPixels;
        this.f23969K = displayMetrics.heightPixels;
        View viewFindViewById = findViewById(C7489R.id.loading);
        this.f23989l = viewFindViewById;
        viewFindViewById.setVisibility(8);
        ViewFlipper viewFlipper = (ViewFlipper) findViewById(C7489R.id.banner_flipper);
        this.f23980c = viewFlipper;
        viewFlipper.setInAnimation(this, C7489R.anim.image_edit_in_bottom_to_top);
        this.f23980c.setOutAnimation(this, C7489R.anim.image_edit_out_bottom_to_top);
        this.f23984g = findViewById(C7489R.id.banner);
        this.f23994q = findViewById(C7489R.id.rl_fragment);
        View viewFindViewById2 = findViewById(C7489R.id.apply);
        this.f23981d = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC7524m(this, null));
        TextView textView = (TextView) findViewById(C7489R.id.save_btn);
        this.f23982e = textView;
        textView.setEnabled(false);
        this.f23982e.setTextColor(ContextCompat.getColor(this, C7489R.color.image_edit_gray_999999));
        this.f23982e.setOnClickListener(new ViewOnClickListenerC7516e());
        this.f23978a = (PinchImageView) findViewById(C7489R.id.main_image);
        View viewFindViewById3 = findViewById(C7489R.id.rootContainer);
        if (!TextUtils.isEmpty(this.f23963E.getBackgroundColor())) {
            try {
                viewFindViewById3.setBackgroundColor(Color.parseColor(this.f23963E.getBackgroundColor().replace("0x", "#")));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } else {
            viewFindViewById3.setBackgroundColor(Color.parseColor("#000000"));
        }
        View viewFindViewById4 = findViewById(C7489R.id.back_btn);
        this.f23979b = viewFindViewById4;
        viewFindViewById4.setOnClickListener(new ViewOnClickListenerC7517f());
        this.f23985h = findViewById(C7489R.id.titleBar);
        this.f23986i = findViewById(C7489R.id.flBottomView);
        this.f23978a.m28332n(new C7518g());
        this.f23990m = (StickerView) findViewById(C7489R.id.sticker_panel);
        this.f23991n = (RelativeLayout) findViewById(C7489R.id.rl_sticker_panel);
        this.f23992o = (CustomPaintView) findViewById(C7489R.id.custom_paint_view);
        MosaicView mosaicView = (MosaicView) findViewById(C7489R.id.mosaic_view);
        this.f23993p = mosaicView;
        mosaicView.setOnViewTouthListener(this.f23975Q);
        this.f23992o.setOnViewTouthListener(this.f23975Q);
        this.f23978a.setOnViewTouthListener(this.f23972N);
        View viewFindViewById5 = findViewById(C7489R.id.fl_edit_bottom_height);
        View viewFindViewById6 = findViewById(C7489R.id.fl_edit_bottom_full);
        this.f23987j = findViewById(C7489R.id.fl_edit_above_mainmenu);
        View viewFindViewById7 = findViewById(C7489R.id.fl_crop_view);
        this.f23988k = viewFindViewById7;
        this.f24003z = new SaveMode.C7532b(this, viewFindViewById5, viewFindViewById6, this.f23987j, viewFindViewById7, this.f23965G);
        this.f23983f = findViewById(C7489R.id.fl_main_menu);
        MainMenuFragment mainMenuFragmentM28225m9 = MainMenuFragment.m28225m9(this);
        this.f23999v = mainMenuFragmentM28225m9;
        mainMenuFragmentM28225m9.m28232p9(this.f23971M);
        getSupportFragmentManager().beginTransaction().add(C7489R.id.fl_main_menu, this.f23999v).show(this.f23999v).commit();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        Bundle extras;
        CropImage.ActivityResult activityResultM27861c;
        Uri uri;
        super.onActivityResult(i11, i12, intent);
        if (i11 == 65280) {
            if (intent != null && i12 == -1) {
                String stringExtra = intent.getStringExtra("text");
                int intExtra = intent.getIntExtra("textcolor", SupportMenu.CATEGORY_MASK);
                int intExtra2 = intent.getIntExtra("textBgColor", 0);
                int intExtra3 = intent.getIntExtra("operationType", 0);
                if (!TextUtils.isEmpty(stringExtra)) {
                    m28131Z5(stringExtra, intExtra, intExtra2, intExtra3);
                } else {
                    return;
                }
            }
            SaveMode.m28171a().m28173c(SaveMode.EditMode.NONE);
            return;
        }
        if (i11 == 203) {
            if (intent != null && i12 == -1 && (activityResultM27861c = CropImage.m27861c(intent)) != null && (uri = activityResultM27861c.getUri()) != null) {
                m28124R5(uri);
            }
            File file = new File(this.f23964F);
            if (file.exists()) {
                file.delete();
            }
            SaveMode.m28171a().m28173c(SaveMode.EditMode.NONE);
            return;
        }
        if (i11 == 255) {
            if (intent != null && i12 == -1 && (extras = intent.getExtras()) != null) {
                Uri uri2 = (Uri) extras.getParcelable(PaletteEditActivity.f24029E);
                if (uri2 != null) {
                    m28124R5(uri2);
                }
                File file2 = new File(this.f23964F);
                if (file2.exists()) {
                    file2.delete();
                }
            }
            SaveMode.m28171a().m28173c(SaveMode.EditMode.NONE);
            return;
        }
        if (i11 == 241 && i12 == -1) {
            finish();
            C35133c.m139302a();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C7489R.layout.image_edit_activity_image_edit);
        m28091P5();
        initView();
        init();
        m28115E5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AsyncTaskC7525n asyncTaskC7525n = this.f24001x;
        if (asyncTaskC7525n != null) {
            asyncTaskC7525n.cancel(true);
        }
        AsyncTaskC7527p asyncTaskC7527p = this.f24002y;
        if (asyncTaskC7527p != null) {
            asyncTaskC7527p.cancel(true);
        }
        C2947a.m4223g(f23954Y).removeObserver(this.f23970L);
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
}
