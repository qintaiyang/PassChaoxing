package com.chaoxing.mobile.attention.p216ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attention.model.SharedData;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.attention.ui.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8497c extends BaseAdapter {

    /* renamed from: f */
    public static final int f27784f = 74;

    /* renamed from: g */
    public static final int f27785g = 84;

    /* renamed from: b */
    public Context f27787b;

    /* renamed from: c */
    public List<SharedData> f27788c;

    /* renamed from: e */
    public d f27790e;

    /* renamed from: a */
    public int f27786a = C8207R.layout.shareddata_list_item;

    /* renamed from: d */
    public C25836a f27789d = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.ui.c$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ SharedData f27791a;

        public a(final SharedData val$sharedData) {
            this.f27791a = val$sharedData;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C8497c.this.f27790e != null) {
                C8497c.this.f27790e.mo32172a(this.f27791a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.ui.c$b */
    public class b extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ boolean f27793a;

        /* renamed from: b */
        public final /* synthetic */ String f27794b;

        public b(final boolean val$isLocalExit1, final String val$localImgPath) {
            this.f27793a = val$isLocalExit1;
            this.f27794b = val$localImgPath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage == null || this.f27793a) {
                return;
            }
            C26119y.m106935m0(loadedImage, this.f27794b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.ui.c$c */
    public class c {

        /* renamed from: a */
        public ImageView f27796a;

        /* renamed from: b */
        public TextView f27797b;

        /* renamed from: c */
        public TextView f27798c;

        /* renamed from: d */
        public TextView f27799d;

        /* renamed from: e */
        public TextView f27800e;

        /* renamed from: f */
        public TextView f27801f;

        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.ui.c$d */
    public interface d {
        /* renamed from: a */
        void mo32172a(SharedData sharedData);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: c */
    public final String m32196c(long time) {
        String string = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
        int i11 = Calendar.getInstance().get(1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        sb2.append(i11);
        return string.startsWith(sb2.toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : string;
    }

    /* renamed from: d */
    public final void m32197d(final ImageView ivImage, String url) {
        boolean z11;
        ivImage.setImageResource(C25727R.drawable.ic_chaoxing_default);
        if (C26117w.m106865q(url)) {
            return;
        }
        String strM4697f = C3030c.m4697f(url);
        File file = new File(strM4697f);
        if (file.exists()) {
            url = Uri.fromFile(file).toString();
            z11 = true;
        } else {
            z11 = false;
        }
        this.f27789d.m105600d(url, ivImage, null, new b(z11, strM4697f), null);
    }

    /* renamed from: e */
    public void m32198e(d onDataClickListener) {
        this.f27790e = onDataClickListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f27788c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f27788c.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        c cVar;
        if (convertView == null) {
            cVar = new c();
            viewInflate = LayoutInflater.from(this.f27787b).inflate(this.f27786a, (ViewGroup) null);
            cVar.f27796a = (ImageView) viewInflate.findViewById(C8207R.id.ivData);
            cVar.f27797b = (TextView) viewInflate.findViewById(C8207R.id.tvUserName);
            cVar.f27798c = (TextView) viewInflate.findViewById(C8207R.id.tvOpera);
            cVar.f27799d = (TextView) viewInflate.findViewById(C8207R.id.tvTime);
            cVar.f27801f = (TextView) viewInflate.findViewById(C8207R.id.tvDataTitle);
            viewInflate.setTag(cVar);
        } else {
            viewInflate = convertView;
            cVar = (c) convertView.getTag();
        }
        SharedData sharedData = this.f27788c.get(position);
        m32197d(cVar.f27796a, sharedData.getCover());
        cVar.f27797b.setText(sharedData.getUname());
        cVar.f27798c.setText(sharedData.getActionStr());
        cVar.f27799d.setText(m32196c(sharedData.getInsertTime()));
        cVar.f27801f.setText(sharedData.getTitle());
        cVar.f27797b.setOnClickListener(new a(sharedData));
        return viewInflate;
    }

    public C8497c(Context context, List<SharedData> sharedDataList) {
        this.f27787b = context;
        this.f27788c = sharedDataList;
    }

    /* renamed from: b */
    public final Bitmap m32195b(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#d9d9d9"));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2.0f);
        canvas.drawRect(canvas.getClipBounds(), paint);
        return bitmapCreateBitmap;
    }
}
