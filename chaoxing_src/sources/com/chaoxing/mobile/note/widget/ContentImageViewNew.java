package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.media.ExifInterface;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.common.utils.CommonUtils;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8720g3;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.C17358m;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.util.C22802x;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import io.noties.markwon.image.C34306j;
import java.io.File;
import java.io.IOException;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ContentImageViewNew extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public NoteImage f68277a;

    /* renamed from: b */
    public ImageView f68278b;

    /* renamed from: c */
    public C17328d f68279c;

    /* renamed from: d */
    public boolean f68280d;

    /* renamed from: e */
    public int f68281e;

    /* renamed from: f */
    public int f68282f;

    /* renamed from: g */
    public View f68283g;

    /* renamed from: h */
    public View f68284h;

    /* renamed from: i */
    public TextView f68285i;

    /* renamed from: j */
    public Note f68286j;

    /* renamed from: k */
    public Handler f68287k;

    /* renamed from: l */
    public boolean f68288l;

    /* renamed from: m */
    public boolean f68289m;

    /* renamed from: n */
    public C8720g3.b f68290n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentImageViewNew$a */
    public class ViewOnLongClickListenerC18745a implements View.OnLongClickListener {
        public ViewOnLongClickListenerC18745a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ContentImageViewNew.this.f68279c != null) {
                boolean zMo67098q = ContentImageViewNew.this.f68279c.mo67098q(ContentImageViewNew.this.f68277a, ContentImageViewNew.this.f68281e);
                NBSActionInstrumentation.onLongClickEventExit();
                return zMo67098q;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentImageViewNew$b */
    public class ViewOnClickListenerC18746b implements View.OnClickListener {
        public ViewOnClickListenerC18746b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (ContentImageViewNew.this.f68279c != null) {
                ContentImageViewNew.this.f68279c.mo67097p(ContentImageViewNew.this.f68277a, ContentImageViewNew.this.f68281e);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentImageViewNew$c */
    public class ViewOnLongClickListenerC18747c implements View.OnLongClickListener {
        public ViewOnLongClickListenerC18747c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ContentImageViewNew.this.f68279c != null) {
                boolean zMo67100s = ContentImageViewNew.this.f68279c.mo67100s(ContentImageViewNew.this.f68277a, ContentImageViewNew.this.f68281e);
                NBSActionInstrumentation.onLongClickEventExit();
                return zMo67100s;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentImageViewNew$d */
    public class ViewOnClickListenerC18748d implements View.OnClickListener {
        public ViewOnClickListenerC18748d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ContentImageViewNew.this.f68284h.setClickable(false);
            ContentImageViewNew.this.f68285i.setText("0%");
            C8720g3.m33425f(ContentImageViewNew.this.getContext()).m33427d(new C17358m(ContentImageViewNew.this.f68286j.getCid(), ContentImageViewNew.this.f68277a));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ContentImageViewNew$e */
    public class C18749e implements C8720g3.b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.widget.ContentImageViewNew$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ C17358m val$noteUploadImage;
            final /* synthetic */ long val$total;
            final /* synthetic */ long val$upload;

            public a(final C17358m val$noteUploadImage, final long val$upload, final long val$total) {
                this.val$noteUploadImage = val$noteUploadImage;
                this.val$upload = val$upload;
                this.val$total = val$total;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (this.val$noteUploadImage.m67446b() == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (TextUtils.equals(this.val$noteUploadImage.m67445a(), ContentImageViewNew.this.f68286j.getCid()) && TextUtils.equals(this.val$noteUploadImage.m67446b().getLocalPath(), ContentImageViewNew.this.f68277a.getLocalPath())) {
                    ContentImageViewNew.this.f68284h.setClickable(false);
                    ContentImageViewNew.this.f68285i.setText(((this.val$upload * 100) / this.val$total) + C34306j.f129810a);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18749e() {
        }

        @Override // com.chaoxing.mobile.chat.manager.C8720g3.b
        /* renamed from: a */
        public void mo33434a(C17358m noteUploadImage, long upload, long total) {
            if (ContentImageViewNew.this.f68288l || !ContentImageViewNew.this.f68289m) {
                ContentImageViewNew.this.f68287k.post(new a(noteUploadImage, upload, total));
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8720g3.b
        /* renamed from: b */
        public void mo33435b(C17358m noteUploadImage) {
            if ((ContentImageViewNew.this.f68288l || !ContentImageViewNew.this.f68289m) && noteUploadImage.m67446b() != null && TextUtils.equals(noteUploadImage.m67445a(), ContentImageViewNew.this.f68286j.getCid()) && TextUtils.equals(noteUploadImage.m67446b().getLocalPath(), ContentImageViewNew.this.f68277a.getLocalPath())) {
                ContentImageViewNew.this.f68285i.setVisibility(0);
                ContentImageViewNew.this.f68284h.setClickable(true);
                ContentImageViewNew.this.f68285i.setText("上传失败，点击重新上传");
                C6518a.m23606k(ContentImageViewNew.this.getContext(), "图片过大，请裁剪后上传").m23623s();
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8720g3.b
        /* renamed from: c */
        public void mo33436c(C17358m noteUploadImage) {
            if ((ContentImageViewNew.this.f68288l || !ContentImageViewNew.this.f68289m) && noteUploadImage.m67446b() != null && TextUtils.equals(noteUploadImage.f62155a, ContentImageViewNew.this.f68286j.getCid()) && TextUtils.equals(noteUploadImage.m67446b().getLocalPath(), ContentImageViewNew.this.f68277a.getLocalPath())) {
                ContentImageViewNew.this.f68284h.setVisibility(8);
                ContentImageViewNew.this.f68284h.setClickable(false);
                ContentImageViewNew.this.f68277a = C40302u.m163653k(ContentImageViewNew.this.getContext()).m163666m(ContentImageViewNew.this.f68277a.getCode());
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8720g3.b
        /* renamed from: d */
        public void mo33437d(C17358m noteUploadImage) {
            if ((ContentImageViewNew.this.f68288l || !ContentImageViewNew.this.f68289m) && noteUploadImage.m67446b() != null && TextUtils.equals(noteUploadImage.f62155a, ContentImageViewNew.this.f68286j.getCid()) && TextUtils.equals(noteUploadImage.m67446b().getLocalPath(), ContentImageViewNew.this.f68277a.getLocalPath())) {
                ContentImageViewNew.this.f68285i.setVisibility(0);
                ContentImageViewNew.this.f68284h.setClickable(true);
                ContentImageViewNew.this.f68285i.setText("上传失败，点击重新上传");
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8720g3.b
        /* renamed from: e */
        public void mo33438e(C17358m noteUploadImage) {
            if ((ContentImageViewNew.this.f68288l || !ContentImageViewNew.this.f68289m) && noteUploadImage.m67446b() != null && C8720g3.m33425f(ContentImageViewNew.this.getContext()).m33430h(new C17358m(ContentImageViewNew.this.f68286j.getCid(), ContentImageViewNew.this.f68277a))) {
                if (!TextUtils.isEmpty(C40302u.m163653k(ContentImageViewNew.this.getContext()).m163666m(ContentImageViewNew.this.f68277a.getCode()).getImgUrl())) {
                    ContentImageViewNew.this.f68284h.setVisibility(8);
                    return;
                }
                ContentImageViewNew.this.f68284h.setClickable(false);
                ContentImageViewNew.this.f68285i.setText("0%");
                ContentImageViewNew.this.f68284h.setVisibility(0);
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8720g3.b
        /* renamed from: f */
        public void mo33439f(C17358m noteUploadImage) {
            if ((ContentImageViewNew.this.f68288l || !ContentImageViewNew.this.f68289m) && noteUploadImage.m67446b() != null && TextUtils.equals(noteUploadImage.f62155a, ContentImageViewNew.this.f68286j.getCid()) && TextUtils.equals(noteUploadImage.m67446b().getLocalPath(), ContentImageViewNew.this.f68277a.getLocalPath())) {
                ContentImageViewNew.this.f68284h.setClickable(true);
                ContentImageViewNew.this.f68285i.setText("上传失败，点击重新上传");
            }
        }
    }

    public ContentImageViewNew(Context context) {
        this(context, null);
    }

    /* renamed from: j */
    public static int m74056j(String path) {
        try {
            File file = new File(path);
            if (file.isFile() && file.exists()) {
                int attributeInt = new ExifInterface(path).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
                if (attributeInt == 3) {
                    return 180;
                }
                if (attributeInt == 6) {
                    return 90;
                }
                if (attributeInt == 8) {
                    return 270;
                }
            }
            return 0;
        } catch (IOException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    public ContentImageViewNew(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68280d = false;
        this.f68287k = new Handler();
        this.f68290n = new C18749e();
        this.f68282f = (int) (C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() - C6514d.m23592a(getContext(), 30.0f));
        m74058i();
    }

    public NoteImage getNoteImage() {
        return this.f68277a;
    }

    public int getPosition() {
        return this.f68281e;
    }

    /* renamed from: h */
    public final Point m74057h(String filePath) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(filePath, options);
        int iM74056j = m74056j(filePath);
        int i11 = options.outWidth;
        int i12 = options.outHeight;
        if (iM74056j == 90 || iM74056j == 270) {
            i11 = i12;
            i12 = i11;
        }
        return new Point(i11, i12);
    }

    /* renamed from: k */
    public final void m74059k() {
        this.f68278b.setOnLongClickListener(new ViewOnLongClickListenerC18745a());
        this.f68278b.setOnClickListener(new ViewOnClickListenerC18746b());
        setOnLongClickListener(new ViewOnLongClickListenerC18747c());
        this.f68284h.setOnClickListener(new ViewOnClickListenerC18748d());
        setOnClickListener(this);
    }

    public void setContentItemListener(C17328d contentItemListener) {
        this.f68279c = contentItemListener;
    }

    public void setEditMode(boolean editMode) {
        if (this.f68280d != editMode) {
            this.f68280d = editMode;
        }
    }

    public void setLocal(boolean local) {
        this.f68289m = local;
    }

    public void setNote(Note note) {
        this.f68286j = note;
    }

    public void setNoteImage(final NoteImage noteImg) {
        int i11;
        this.f68277a = noteImg;
        if (noteImg == null) {
            return;
        }
        m74059k();
        this.f68284h.setVisibility(8);
        this.f68278b.setClickable(true);
        this.f68278b.setBackgroundResource(C8207R.drawable.ic_default_image_bg);
        File file = !TextUtils.isEmpty(this.f68277a.getLocalPath()) ? new File(this.f68277a.getLocalPath()) : null;
        boolean z11 = false;
        if (file == null || !file.isFile()) {
            if (this.f68277a.getLitimg() == null) {
                this.f68278b.setClickable(false);
                this.f68278b.setImageBitmap(null);
                this.f68278b.setBackgroundResource(C8207R.drawable.ic_default_image_bg);
                ViewGroup.LayoutParams layoutParams = this.f68278b.getLayoutParams();
                layoutParams.height = C6515e.m23597b(C6515e.m23600e(getContext())).getHeight() / 3;
                layoutParams.width = this.f68282f;
                this.f68278b.setLayoutParams(layoutParams);
                return;
            }
            Point point = new Point(this.f68277a.getLitWidth(), this.f68277a.getLitHeight());
            ViewGroup.LayoutParams layoutParams2 = this.f68278b.getLayoutParams();
            int i12 = point.x;
            int i13 = this.f68282f;
            if (i12 >= i13 / 3) {
                if (i12 > i13) {
                    point.x = i13;
                }
                int iM91548m = (int) ((i13 / point.x) * point.y);
                if (iM91548m > C22802x.m91548m()) {
                    iM91548m = C22802x.m91548m();
                    z11 = true;
                }
                if (iM91548m == 0) {
                    iM91548m = 1;
                }
                if (z11) {
                    int i14 = (int) ((iM91548m / point.y) * point.x);
                    i11 = i14 != 0 ? i14 : 1;
                    point.x = i11;
                    point.y = iM91548m;
                    if (layoutParams2 == null) {
                        layoutParams2 = new ViewGroup.LayoutParams(i11, iM91548m);
                    } else {
                        layoutParams2.width = i11;
                        layoutParams2.height = iM91548m;
                    }
                } else {
                    point.y = iM91548m;
                    if (layoutParams2 == null) {
                        layoutParams2 = new ViewGroup.LayoutParams(-1, iM91548m);
                    } else {
                        layoutParams2.width = -1;
                        layoutParams2.height = iM91548m;
                    }
                }
            } else if (layoutParams2 == null) {
                layoutParams2 = new ViewGroup.LayoutParams(point.x, point.y);
            } else {
                layoutParams2.width = i12;
                layoutParams2.height = point.y;
            }
            this.f68278b.setLayoutParams(layoutParams2);
            ComponentCallbacks2C5403c.m17354E(getContext()).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(C8207R.drawable.ic_topic_image_border).mo18257A(C8207R.drawable.ic_default_image_bg).mo18337y(C8207R.drawable.ic_default_image_bg).mo18334w0(point.x, point.y).mo18261C()).mo17592t().load(this.f68277a.getLitimg()).m17547m1(this.f68278b);
            return;
        }
        if (TextUtils.isEmpty(noteImg.getImgUrl()) && !this.f68289m) {
            this.f68284h.setVisibility(0);
            if (C8720g3.m33425f(getContext()).m33430h(new C17358m(this.f68286j.getCid(), noteImg))) {
                if (TextUtils.isEmpty(C40302u.m163653k(getContext()).m163666m(this.f68277a.getCode()).getImgUrl())) {
                    this.f68284h.setClickable(false);
                    this.f68285i.setText("0%");
                } else {
                    this.f68284h.setVisibility(8);
                }
            } else if (TextUtils.isEmpty(C40302u.m163653k(getContext()).m163666m(this.f68277a.getCode()).getImgUrl())) {
                this.f68285i.setText("上传失败，点击重新上传");
                this.f68284h.setClickable(true);
            } else {
                this.f68284h.setVisibility(8);
            }
        }
        Point pointM74057h = m74057h(file.getPath());
        ViewGroup.LayoutParams layoutParams3 = this.f68278b.getLayoutParams();
        int i15 = pointM74057h.x;
        int i16 = this.f68282f;
        if (i15 >= i16 / 3) {
            if (i15 > i16) {
                pointM74057h.y = (int) ((i16 / i15) * pointM74057h.y);
                pointM74057h.x = i16;
            }
            int iM91548m2 = (int) ((i16 / pointM74057h.x) * pointM74057h.y);
            if (iM91548m2 > C22802x.m91548m()) {
                iM91548m2 = C22802x.m91548m();
                z11 = true;
            }
            if (iM91548m2 == 0) {
                iM91548m2 = 1;
            }
            if (z11) {
                int i17 = (int) ((iM91548m2 / pointM74057h.y) * pointM74057h.x);
                i11 = i17 != 0 ? i17 : 1;
                pointM74057h.x = i11;
                pointM74057h.y = iM91548m2;
                if (layoutParams3 == null) {
                    layoutParams3 = new ViewGroup.LayoutParams(i11, iM91548m2);
                } else {
                    layoutParams3.width = i11;
                    layoutParams3.height = iM91548m2;
                }
            } else {
                pointM74057h.y = iM91548m2;
                if (layoutParams3 == null) {
                    layoutParams3 = new ViewGroup.LayoutParams(-1, iM91548m2);
                } else {
                    layoutParams3.width = -1;
                    layoutParams3.height = iM91548m2;
                }
            }
        } else if (layoutParams3 == null) {
            layoutParams3 = new ViewGroup.LayoutParams(pointM74057h.x, pointM74057h.y);
        } else {
            layoutParams3.width = i15;
            layoutParams3.height = pointM74057h.y;
        }
        this.f68278b.setLayoutParams(layoutParams3);
        ComponentCallbacks2C5403c.m17354E(getContext()).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(C8207R.drawable.ic_topic_image_border).mo18337y(C8207R.drawable.ic_default_image_bg).mo18257A(C8207R.drawable.ic_default_image_bg).mo18334w0(pointM74057h.x, pointM74057h.y).mo18261C()).mo17592t().mo17506c(file).m17547m1(this.f68278b);
    }

    public void setPosition(int position) {
        this.f68281e = position;
    }

    /* renamed from: i */
    public final void m74058i() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_note_img_new, this);
        this.f68278b = (ImageView) findViewById(C8207R.id.ivImage);
        this.f68283g = findViewById(C8207R.id.rl_container);
        this.f68284h = findViewById(C8207R.id.ll_reload);
        this.f68285i = (TextView) findViewById(C8207R.id.tv_process);
        this.f68284h.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f68288l = true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (C33960f.m137134j(1000L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        C17328d c17328d = this.f68279c;
        if (c17328d != null) {
            c17328d.mo67090i(this.f68277a, this.f68281e);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f68288l = false;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (!this.f68289m) {
            if (visibility == 0) {
                C8720g3.m33425f(getContext()).m33428e(this.f68290n);
            } else {
                C8720g3.m33425f(getContext()).m33431j(this.f68290n);
            }
        }
    }
}
