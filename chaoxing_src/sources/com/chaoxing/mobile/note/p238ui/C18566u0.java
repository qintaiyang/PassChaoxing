package com.chaoxing.mobile.note.p238ui;

import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.media.ExifInterface;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.common.utils.CommonUtils;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chad.library.adapter.base.BaseViewHolder;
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
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.noties.markwon.image.C34306j;
import java.io.File;
import java.io.IOException;
import p1099xu.AbstractC41484a;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.ui.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18566u0 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: c */
    public C17328d f67260c;

    /* renamed from: d */
    public int f67261d;

    /* renamed from: e */
    public Note f67262e;

    /* renamed from: f */
    public Handler f67263f = new Handler();

    /* renamed from: g */
    public boolean f67264g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.u0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteImage f67265a;

        /* renamed from: b */
        public final /* synthetic */ int f67266b;

        public a(final NoteImage val$noteImg, final int val$i) {
            this.f67265a = val$noteImg;
            this.f67266b = val$i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (C18566u0.this.f67260c != null) {
                C18566u0.this.f67260c.mo67097p(this.f67265a, this.f67266b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.u0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ View f67268a;

        /* renamed from: b */
        public final /* synthetic */ TextView f67269b;

        /* renamed from: c */
        public final /* synthetic */ NoteImage f67270c;

        public b(final View val$ll_reload, final TextView val$tv_process, final NoteImage val$noteImg) {
            this.f67268a = val$ll_reload;
            this.f67269b = val$tv_process;
            this.f67270c = val$noteImg;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f67268a.setClickable(false);
            this.f67269b.setText("0%");
            C8720g3.m33425f(C18566u0.this.f150820a).m33427d(new C17358m(C18566u0.this.f67262e.getCid(), this.f67270c));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.u0$c */
    public class c implements C8720g3.b {

        /* renamed from: a */
        public BaseViewHolder f67272a;

        /* renamed from: b */
        public NoteImage f67273b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.u0$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ View val$ll_reload;
            final /* synthetic */ C17358m val$noteUploadImage;
            final /* synthetic */ long val$total;
            final /* synthetic */ TextView val$tv_process;
            final /* synthetic */ long val$upload;

            public a(final C17358m val$noteUploadImage, final View val$ll_reload, final TextView val$tv_process, final long val$upload, final long val$total) {
                this.val$noteUploadImage = val$noteUploadImage;
                this.val$ll_reload = val$ll_reload;
                this.val$tv_process = val$tv_process;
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
                if (TextUtils.equals(this.val$noteUploadImage.m67445a(), C18566u0.this.f67262e.getCid()) && TextUtils.equals(this.val$noteUploadImage.m67446b().getLocalPath(), c.this.f67273b.getLocalPath())) {
                    this.val$ll_reload.setClickable(false);
                    this.val$tv_process.setText(((this.val$upload * 100) / this.val$total) + C34306j.f129810a);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c(BaseViewHolder baseViewHolder, NoteImage noteImage) {
            this.f67272a = baseViewHolder;
            this.f67273b = noteImage;
        }

        @Override // com.chaoxing.mobile.chat.manager.C8720g3.b
        /* renamed from: a */
        public void mo33434a(C17358m noteUploadImage, long upload, long total) {
            if (C18566u0.this.f67264g) {
                return;
            }
            C18566u0.this.f67263f.post(new a(noteUploadImage, this.f67272a.m18688t(C8207R.id.ll_reload), (TextView) this.f67272a.m18688t(C8207R.id.tv_process), upload, total));
        }

        @Override // com.chaoxing.mobile.chat.manager.C8720g3.b
        /* renamed from: b */
        public void mo33435b(C17358m noteUploadImage) {
            if (C18566u0.this.f67264g || noteUploadImage.m67446b() == null) {
                return;
            }
            View viewM18688t = this.f67272a.m18688t(C8207R.id.ll_reload);
            TextView textView = (TextView) this.f67272a.m18688t(C8207R.id.tv_process);
            if (TextUtils.equals(noteUploadImage.m67445a(), C18566u0.this.f67262e.getCid()) && TextUtils.equals(noteUploadImage.m67446b().getLocalPath(), this.f67273b.getLocalPath())) {
                textView.setVisibility(0);
                viewM18688t.setClickable(true);
                textView.setText("上传失败，点击重新上传");
                C6518a.m23606k(C18566u0.this.f150820a, "图片过大，请裁剪后上传").m23623s();
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8720g3.b
        /* renamed from: c */
        public void mo33436c(C17358m noteUploadImage) {
            if (C18566u0.this.f67264g || noteUploadImage.m67446b() == null) {
                return;
            }
            View viewM18688t = this.f67272a.m18688t(C8207R.id.ll_reload);
            if (TextUtils.equals(noteUploadImage.f62155a, C18566u0.this.f67262e.getCid()) && TextUtils.equals(noteUploadImage.m67446b().getLocalPath(), this.f67273b.getLocalPath())) {
                viewM18688t.setVisibility(8);
                viewM18688t.setClickable(false);
                this.f67273b = C40302u.m163653k(C18566u0.this.f150820a).m163666m(this.f67273b.getCode());
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8720g3.b
        /* renamed from: d */
        public void mo33437d(C17358m noteUploadImage) {
            if (C18566u0.this.f67264g || noteUploadImage.m67446b() == null) {
                return;
            }
            View viewM18688t = this.f67272a.m18688t(C8207R.id.ll_reload);
            TextView textView = (TextView) this.f67272a.m18688t(C8207R.id.tv_process);
            if (TextUtils.equals(noteUploadImage.f62155a, C18566u0.this.f67262e.getCid()) && TextUtils.equals(noteUploadImage.m67446b().getLocalPath(), this.f67273b.getLocalPath())) {
                textView.setVisibility(0);
                viewM18688t.setClickable(true);
                textView.setText("上传失败，点击重新上传");
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8720g3.b
        /* renamed from: e */
        public void mo33438e(C17358m noteUploadImage) {
            if (C18566u0.this.f67264g || noteUploadImage.m67446b() == null) {
                return;
            }
            this.f67272a.m18688t(C8207R.id.rl_container);
            View viewM18688t = this.f67272a.m18688t(C8207R.id.ll_reload);
            TextView textView = (TextView) this.f67272a.m18688t(C8207R.id.tv_process);
            if (C8720g3.m33425f(C18566u0.this.f150820a).m33430h(new C17358m(C18566u0.this.f67262e.getCid(), this.f67273b))) {
                if (!TextUtils.isEmpty(C40302u.m163653k(C18566u0.this.f150820a).m163666m(this.f67273b.getCode()).getImgUrl())) {
                    viewM18688t.setVisibility(8);
                    return;
                }
                viewM18688t.setClickable(false);
                textView.setText("0%");
                viewM18688t.setVisibility(0);
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8720g3.b
        /* renamed from: f */
        public void mo33439f(C17358m noteUploadImage) {
            if (C18566u0.this.f67264g || noteUploadImage.m67446b() == null) {
                return;
            }
            View viewM18688t = this.f67272a.m18688t(C8207R.id.ll_reload);
            TextView textView = (TextView) this.f67272a.m18688t(C8207R.id.tv_process);
            if (TextUtils.equals(noteUploadImage.f62155a, C18566u0.this.f67262e.getCid()) && TextUtils.equals(noteUploadImage.m67446b().getLocalPath(), this.f67273b.getLocalPath())) {
                viewM18688t.setClickable(true);
                textView.setText("上传失败，点击重新上传");
            }
        }
    }

    /* renamed from: k */
    public static int m72971k(String path) {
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

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.item_note_img_new;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 200;
    }

    /* renamed from: i */
    public final Point m72972i(String filePath) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(filePath, options);
        int iM72971k = m72971k(filePath);
        int i11 = options.outWidth;
        int i12 = options.outHeight;
        if (iM72971k == 90 || iM72971k == 270) {
            i11 = i12;
            i12 = i11;
        }
        return new Point(i11, i12);
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) {
        this.f67261d = (int) (C6515e.m23597b(C6515e.m23600e(this.f150820a)).getWidth() - C6514d.m23592a(this.f150820a, 30.0f));
        m72977o((NoteImage) parcelable, baseViewHolder, i11);
    }

    /* renamed from: l */
    public void m72974l(C17328d contentItemListener) {
        this.f67260c = contentItemListener;
    }

    /* renamed from: m */
    public void m72975m(boolean local) {
        this.f67264g = local;
    }

    /* renamed from: n */
    public void m72976n(Note note) {
        this.f67262e = note;
    }

    /* renamed from: o */
    public void m72977o(final NoteImage noteImg, BaseViewHolder baseViewHolder, int i11) {
        int i12;
        if (noteImg == null) {
            return;
        }
        ImageView imageView = (ImageView) baseViewHolder.m18688t(C8207R.id.ivImage);
        View viewM18688t = baseViewHolder.m18688t(C8207R.id.rl_container);
        View viewM18688t2 = baseViewHolder.m18688t(C8207R.id.ll_reload);
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tv_process);
        viewM18688t2.setVisibility(8);
        c cVar = new c(baseViewHolder, noteImg);
        if (!this.f67264g) {
            if (viewM18688t.getVisibility() == 0) {
                C8720g3.m33425f(this.f150820a).m33428e(cVar);
            } else {
                C8720g3.m33425f(this.f150820a).m33431j(cVar);
            }
        }
        imageView.setOnClickListener(new a(noteImg, i11));
        viewM18688t2.setOnClickListener(new b(viewM18688t2, textView, noteImg));
        viewM18688t2.setVisibility(8);
        imageView.setClickable(true);
        imageView.setBackgroundResource(C8207R.drawable.ic_default_image_bg);
        File file = !TextUtils.isEmpty(noteImg.getLocalPath()) ? new File(noteImg.getLocalPath()) : null;
        boolean z11 = false;
        if (file == null || !file.isFile()) {
            if (noteImg.getLitimg() == null) {
                imageView.setClickable(false);
                imageView.setImageBitmap(null);
                imageView.setBackgroundResource(C8207R.drawable.ic_default_image_bg);
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.height = C6515e.m23597b(C6515e.m23600e(this.f150820a)).getHeight() / 3;
                layoutParams.width = this.f67261d;
                imageView.setLayoutParams(layoutParams);
                return;
            }
            Point point = new Point(noteImg.getLitWidth(), noteImg.getLitHeight());
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            int i13 = point.x;
            int i14 = this.f67261d;
            if (i13 >= i14 / 3) {
                if (i13 > i14) {
                    point.x = i14;
                }
                int iM91548m = (int) ((i14 / point.x) * point.y);
                if (iM91548m > C22802x.m91548m()) {
                    iM91548m = C22802x.m91548m();
                    z11 = true;
                }
                if (iM91548m == 0) {
                    iM91548m = 1;
                }
                if (z11) {
                    int i15 = (int) ((iM91548m / point.y) * point.x);
                    i12 = i15 != 0 ? i15 : 1;
                    point.x = i12;
                    point.y = iM91548m;
                    if (layoutParams2 == null) {
                        layoutParams2 = new ViewGroup.LayoutParams(i12, iM91548m);
                    } else {
                        layoutParams2.width = i12;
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
                layoutParams2.width = i13;
                layoutParams2.height = point.y;
            }
            imageView.setLayoutParams(layoutParams2);
            ComponentCallbacks2C5403c.m17354E(this.f150820a).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(C8207R.drawable.ic_topic_image_border).mo18257A(C8207R.drawable.ic_default_image_bg).mo18337y(C8207R.drawable.ic_default_image_bg).mo18334w0(point.x, point.y).mo18261C()).mo17592t().load(ImageUrlBuilder.m98169l(noteImg.getLitimg()).m98175f(noteImg.getWidth(), noteImg.getHeight(), 1080).m98171b()).m17547m1(imageView);
            return;
        }
        if (TextUtils.isEmpty(noteImg.getImgUrl()) && !this.f67264g) {
            viewM18688t2.setVisibility(0);
            if (C8720g3.m33425f(this.f150820a).m33430h(new C17358m(this.f67262e.getCid(), noteImg))) {
                if (TextUtils.isEmpty(C40302u.m163653k(this.f150820a).m163666m(noteImg.getCode()).getImgUrl())) {
                    viewM18688t2.setClickable(false);
                    textView.setText("0%");
                } else {
                    viewM18688t2.setVisibility(8);
                }
            } else if (TextUtils.isEmpty(C40302u.m163653k(this.f150820a).m163666m(noteImg.getCode()).getImgUrl())) {
                textView.setText("上传失败，点击重新上传");
                viewM18688t2.setClickable(true);
            } else {
                viewM18688t2.setVisibility(8);
            }
        }
        Point pointM72972i = m72972i(file.getPath());
        ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
        int i16 = pointM72972i.x;
        int i17 = this.f67261d;
        if (i16 >= i17 / 3) {
            if (i16 > i17) {
                pointM72972i.y = (int) ((i17 / i16) * pointM72972i.y);
                pointM72972i.x = i17;
            }
            int iM91548m2 = (int) ((i17 / pointM72972i.x) * pointM72972i.y);
            if (iM91548m2 > C22802x.m91548m()) {
                iM91548m2 = C22802x.m91548m();
                z11 = true;
            }
            if (iM91548m2 == 0) {
                iM91548m2 = 1;
            }
            if (z11) {
                int i18 = (int) ((iM91548m2 / pointM72972i.y) * pointM72972i.x);
                i12 = i18 != 0 ? i18 : 1;
                pointM72972i.x = i12;
                pointM72972i.y = iM91548m2;
                if (layoutParams3 == null) {
                    layoutParams3 = new ViewGroup.LayoutParams(i12, iM91548m2);
                } else {
                    layoutParams3.width = i12;
                    layoutParams3.height = iM91548m2;
                }
            } else {
                pointM72972i.y = iM91548m2;
                if (layoutParams3 == null) {
                    layoutParams3 = new ViewGroup.LayoutParams(-1, iM91548m2);
                } else {
                    layoutParams3.width = -1;
                    layoutParams3.height = iM91548m2;
                }
            }
        } else if (layoutParams3 == null) {
            layoutParams3 = new ViewGroup.LayoutParams(pointM72972i.x, pointM72972i.y);
        } else {
            layoutParams3.width = i16;
            layoutParams3.height = pointM72972i.y;
        }
        imageView.setLayoutParams(layoutParams3);
        ComponentCallbacks2C5403c.m17354E(this.f150820a).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(C8207R.drawable.ic_topic_image_border).mo18337y(C8207R.drawable.ic_default_image_bg).mo18257A(C8207R.drawable.ic_default_image_bg).mo18334w0(pointM72972i.x, pointM72972i.y).mo18261C()).mo17592t().mo17506c(file).m17547m1(imageView);
    }
}
