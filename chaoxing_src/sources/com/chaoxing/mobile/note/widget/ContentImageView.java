package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.media.ExifInterface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.util.C22802x;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ContentImageView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public NoteImage f68268a;

    /* renamed from: b */
    public ImageView f68269b;

    /* renamed from: c */
    public C17328d f68270c;

    /* renamed from: d */
    public boolean f68271d;

    /* renamed from: e */
    public int f68272e;

    /* renamed from: f */
    public int f68273f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentImageView$a */
    public class ViewOnLongClickListenerC18742a implements View.OnLongClickListener {
        public ViewOnLongClickListenerC18742a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ContentImageView.this.f68270c != null) {
                boolean zMo67098q = ContentImageView.this.f68270c.mo67098q(ContentImageView.this.f68268a, ContentImageView.this.f68272e);
                NBSActionInstrumentation.onLongClickEventExit();
                return zMo67098q;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentImageView$b */
    public class ViewOnClickListenerC18743b implements View.OnClickListener {
        public ViewOnClickListenerC18743b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33960f.m137134j(1000L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (ContentImageView.this.f68270c != null) {
                ContentImageView.this.f68270c.mo67097p(ContentImageView.this.f68268a, ContentImageView.this.f68272e);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentImageView$c */
    public class ViewOnLongClickListenerC18744c implements View.OnLongClickListener {
        public ViewOnLongClickListenerC18744c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ContentImageView.this.f68270c != null) {
                boolean zMo67100s = ContentImageView.this.f68270c.mo67100s(ContentImageView.this.f68268a, ContentImageView.this.f68272e);
                NBSActionInstrumentation.onLongClickEventExit();
                return zMo67100s;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    public ContentImageView(Context context) {
        this(context, null);
    }

    /* renamed from: g */
    public static int m74044g(String path) {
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

    /* renamed from: h */
    public final int m74048h(int inSampleSize, int width, int maxWidth) {
        int i11 = width / inSampleSize;
        return i11 < maxWidth ? i11 : m74048h(inSampleSize * 2, i11, maxWidth);
    }

    public ContentImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68271d = false;
        this.f68273f = (int) (C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() - C6514d.m23592a(getContext(), 30.0f));
        m74047f();
    }

    /* renamed from: d */
    public final Point m74045d(int width, int height) {
        Point point = new Point();
        int i11 = this.f68273f;
        if (width > i11) {
            int iM74048h = m74048h(2, width, i11);
            point.x = iM74048h;
            int i12 = this.f68273f;
            if (iM74048h < i12 / 3) {
                int i13 = iM74048h * 2;
                point.x = i13;
                if (i13 > i12) {
                    point.x = i12;
                }
            }
            point.y = (int) ((point.x / width) * height);
        } else {
            point.x = width;
            point.y = height;
        }
        if (point.y > C22802x.m91548m()) {
            int iM91548m = C22802x.m91548m();
            point.y = iM91548m;
            point.x = (width * iM91548m) / height;
        }
        if (point.y == 0) {
            point.y = 1;
        }
        return point;
    }

    /* renamed from: e */
    public final Point m74046e(String filePath) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(filePath, options);
        int iM74044g = m74044g(filePath);
        int i11 = options.outWidth;
        int i12 = options.outHeight;
        if (iM74044g == 90 || iM74044g == 270) {
            i11 = i12;
            i12 = i11;
        }
        return m74045d(i11, i12);
    }

    public NoteImage getNoteImage() {
        return this.f68268a;
    }

    public int getPosition() {
        return this.f68272e;
    }

    public void setContentItemListener(C17328d contentItemListener) {
        this.f68270c = contentItemListener;
    }

    public void setEditMode(boolean editMode) {
        if (this.f68271d != editMode) {
            this.f68271d = editMode;
        }
    }

    public void setNoteImage(final NoteImage noteImg) {
        int i11;
        this.f68268a = noteImg;
        if (noteImg == null) {
            return;
        }
        this.f68269b.setClickable(true);
        this.f68269b.setBackgroundResource(C8207R.drawable.ic_default_image_bg);
        File file = !TextUtils.isEmpty(this.f68268a.getLocalPath()) ? new File(this.f68268a.getLocalPath()) : null;
        boolean z11 = false;
        if (file != null && file.isFile()) {
            Point pointM74046e = m74046e(file.getPath());
            ViewGroup.LayoutParams layoutParams = this.f68269b.getLayoutParams();
            int i12 = pointM74046e.x;
            int i13 = this.f68273f;
            if (i12 >= i13 / 3) {
                int iM91548m = (int) ((i13 / i12) * pointM74046e.y);
                if (iM91548m > C22802x.m91548m()) {
                    iM91548m = C22802x.m91548m();
                    z11 = true;
                }
                if (iM91548m == 0) {
                    iM91548m = 1;
                }
                if (z11) {
                    int i14 = (int) ((iM91548m / pointM74046e.y) * pointM74046e.x);
                    i11 = i14 != 0 ? i14 : 1;
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(i11, iM91548m);
                    } else {
                        layoutParams.width = i11;
                        layoutParams.height = iM91548m;
                    }
                } else if (layoutParams == null) {
                    layoutParams = new ViewGroup.LayoutParams(-1, iM91548m);
                } else {
                    layoutParams.width = -1;
                    layoutParams.height = iM91548m;
                }
            } else if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(pointM74046e.x, pointM74046e.y);
            } else {
                layoutParams.width = i12;
                layoutParams.height = pointM74046e.y;
            }
            this.f68269b.setLayoutParams(layoutParams);
            ComponentCallbacks2C5403c.m17354E(getContext()).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(C8207R.drawable.ic_topic_image_border).mo18337y(C8207R.drawable.ic_default_image_bg).mo18257A(C8207R.drawable.ic_default_image_bg).mo18334w0(pointM74046e.x, pointM74046e.y).mo18261C()).mo17592t().mo17506c(file).m17547m1(this.f68269b);
            return;
        }
        this.f68269b.setClickable(false);
        if (this.f68268a.getLitimg() == null) {
            this.f68269b.setBackgroundResource(C8207R.drawable.ic_default_image_bg);
            ViewGroup.LayoutParams layoutParams2 = this.f68269b.getLayoutParams();
            layoutParams2.height = C6515e.m23597b(C6515e.m23600e(getContext())).getHeight() / 3;
            layoutParams2.width = this.f68273f;
            this.f68269b.setLayoutParams(layoutParams2);
            return;
        }
        Point pointM74045d = m74045d(this.f68268a.getLitWidth(), this.f68268a.getLitHeight());
        ViewGroup.LayoutParams layoutParams3 = this.f68269b.getLayoutParams();
        int i15 = pointM74045d.x;
        int i16 = this.f68273f;
        if (i15 >= i16 / 3) {
            int iM91548m2 = (int) ((i16 / i15) * pointM74045d.y);
            if (iM91548m2 > C22802x.m91548m()) {
                iM91548m2 = C22802x.m91548m();
                z11 = true;
            }
            if (iM91548m2 == 0) {
                iM91548m2 = 1;
            }
            if (z11) {
                int i17 = (int) ((iM91548m2 / pointM74045d.y) * pointM74045d.x);
                i11 = i17 != 0 ? i17 : 1;
                if (layoutParams3 == null) {
                    layoutParams3 = new ViewGroup.LayoutParams(i11, iM91548m2);
                } else {
                    layoutParams3.width = i11;
                    layoutParams3.height = iM91548m2;
                }
            } else if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-1, iM91548m2);
            } else {
                layoutParams3.width = -1;
                layoutParams3.height = iM91548m2;
            }
        } else if (layoutParams3 == null) {
            layoutParams3 = new ViewGroup.LayoutParams(pointM74045d.x, pointM74045d.y);
        } else {
            layoutParams3.width = i15;
            layoutParams3.height = pointM74045d.y;
        }
        this.f68269b.setLayoutParams(layoutParams3);
        ComponentCallbacks2C5403c.m17354E(getContext()).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(C8207R.drawable.ic_topic_image_border).mo18257A(C8207R.drawable.ic_default_image_bg).mo18337y(C8207R.drawable.ic_default_image_bg).mo18334w0(pointM74045d.x, pointM74045d.y).mo18261C()).mo17592t().load(this.f68268a.getLitimg()).m17547m1(this.f68269b);
    }

    public void setPosition(int position) {
        this.f68272e = position;
    }

    /* renamed from: f */
    public final void m74047f() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_note_img, this);
        ImageView imageView = (ImageView) findViewById(C8207R.id.ivImage);
        this.f68269b = imageView;
        imageView.setOnLongClickListener(new ViewOnLongClickListenerC18742a());
        this.f68269b.setOnClickListener(new ViewOnClickListenerC18743b());
        setOnLongClickListener(new ViewOnLongClickListenerC18744c());
        setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (C33960f.m137134j(1000L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        C17328d c17328d = this.f68270c;
        if (c17328d != null) {
            c17328d.mo67090i(this.f68268a, this.f68272e);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
