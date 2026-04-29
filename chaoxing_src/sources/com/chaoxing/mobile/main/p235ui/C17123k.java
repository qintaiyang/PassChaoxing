package com.chaoxing.mobile.main.p235ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.p295ui.AbstractC26085a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;
import p1135yv.C41778e;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.ui.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17123k extends AbstractC26085a<AppInfo> {

    /* renamed from: d */
    public C25836a f61113d;

    /* renamed from: e */
    public c f61114e;

    /* renamed from: f */
    public boolean f61115f;

    /* renamed from: g */
    public boolean f61116g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.k$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AppInfo f61117a;

        /* renamed from: b */
        public final /* synthetic */ int f61118b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.main.ui.k$a$a, reason: collision with other inner class name */
        public class RunnableC42112a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42112a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C17123k.this.f61116g = true;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final AppInfo val$appInfo, final int val$position) {
            this.f61117a = val$appInfo;
            this.f61118b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C17123k.this.f61116g) {
                C17123k.this.f61116g = false;
                v11.postDelayed(new RunnableC42112a(), 500L);
                if (C17123k.this.f61114e != null) {
                    C17123k.this.f61114e.mo66283y5(this.f61117a, this.f61118b);
                }
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.k$b */
    public class b extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f61120a;

        public b(final String val$coverPath) {
            this.f61120a = val$coverPath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            C26119y.m106935m0(loadedImage, this.f61120a);
            C17123k.this.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.k$c */
    public interface c {
        /* renamed from: y5 */
        void mo66283y5(AppInfo appInfo, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.k$d */
    public class d {

        /* renamed from: a */
        public View f61122a;

        /* renamed from: b */
        public ImageView f61123b;

        /* renamed from: c */
        public TextView f61124c;

        /* renamed from: d */
        public View f61125d;

        /* renamed from: e */
        public ImageButton f61126e;

        /* renamed from: f */
        public ImageView f61127f;

        public d() {
        }
    }

    /* renamed from: j */
    public void m66366j(d viewHolder, AppInfo appInfo) throws Resources.NotFoundException {
        m66362f(viewHolder, appInfo, 0);
        viewHolder.f61124c.setText(appInfo.getName());
        viewHolder.f61125d.setVisibility(8);
        viewHolder.f61126e.setVisibility(8);
        if (this.f61115f && appInfo.getFocus() == 0) {
            viewHolder.f61126e.setVisibility(0);
        } else {
            viewHolder.f61126e.setVisibility(8);
        }
    }

    /* renamed from: d */
    public void m66360d(int startPosition, int endPosition) {
        List<T> list = this.f100182b;
        list.add(endPosition, (AppInfo) list.remove(startPosition));
        notifyDataSetChanged();
    }

    /* renamed from: e */
    public boolean m66361e() {
        return this.f61115f;
    }

    /* renamed from: f */
    public final void m66362f(d viewHolder, AppInfo appInfo, int drawableId) throws Resources.NotFoundException {
        int i11 = C8207R.drawable.home_icon_default;
        if (drawableId <= 0) {
            drawableId = i11;
        }
        if (C26117w.m106867s(appInfo.getLogoUrl())) {
            viewHolder.f61123b.setImageResource(drawableId);
            return;
        }
        String strM4694c = C3030c.m4694c(appInfo.getLogoUrl());
        Bitmap bitmapM105612q = this.f61113d.m105612q(strM4694c);
        if (bitmapM105612q != null) {
            viewHolder.f61123b.setImageBitmap(bitmapM105612q);
            return;
        }
        viewHolder.f61123b.setImageResource(drawableId);
        int dimensionPixelSize = this.f100181a.getResources().getDimensionPixelSize(C8207R.dimen.home_image_size_width);
        int dimensionPixelSize2 = this.f100181a.getResources().getDimensionPixelSize(C8207R.dimen.home_image_size_height);
        this.f61113d.m105606k(appInfo.getLogoUrl().replace("{WIDTH}", "" + dimensionPixelSize).replace("{HEIGHT}", "" + dimensionPixelSize2), new C41778e(dimensionPixelSize, dimensionPixelSize2), null, new b(strM4694c), null);
    }

    /* renamed from: g */
    public void m66363g(d viewHolder, AppInfo appInfo) throws Resources.NotFoundException {
        viewHolder.f61123b.setVisibility(0);
        m66366j(viewHolder, appInfo);
    }

    @Override // com.fanzhou.p295ui.AbstractC26085a, android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) throws Resources.NotFoundException {
        d dVar;
        if (convertView == null) {
            convertView = this.f100183c.inflate(C8207R.layout.subscription_content_item, (ViewGroup) null);
            dVar = new d();
            dVar.f61122a = convertView.findViewById(C8207R.id.vContainer);
            dVar.f61123b = (ImageView) convertView.findViewById(C8207R.id.ivSubscriptionItemCover);
            dVar.f61124c = (TextView) convertView.findViewById(C8207R.id.tvSubscriptionItemTitle);
            dVar.f61125d = convertView.findViewById(C8207R.id.llSubscriptionAddNotice);
            dVar.f61126e = (ImageButton) convertView.findViewById(C8207R.id.ibtnSubscriptionDelete);
            dVar.f61127f = (ImageView) convertView.findViewById(C8207R.id.ivSubscriptionItemAdd);
            convertView.setTag(dVar);
        } else {
            dVar = (d) convertView.getTag();
        }
        AppInfo appInfo = (AppInfo) this.f100182b.get(position);
        if (appInfo == null) {
            dVar.f61123b.setVisibility(8);
            dVar.f61124c.setText("");
            dVar.f61124c.setBackgroundResource(0);
            dVar.f61125d.setVisibility(0);
            dVar.f61127f.setImageResource(C8207R.drawable.grid_add_icon);
            dVar.f61126e.setVisibility(8);
            if (this.f61115f) {
                convertView.setVisibility(4);
            } else {
                convertView.setVisibility(0);
            }
        } else {
            m66363g(dVar, appInfo);
        }
        dVar.f61126e.setOnClickListener(new a(appInfo, position));
        return convertView;
    }

    /* renamed from: h */
    public void m66364h(boolean editMode) {
        this.f61115f = editMode;
    }

    /* renamed from: i */
    public void m66365i(c onItemDeleteListener) {
        this.f61114e = onItemDeleteListener;
    }

    public C17123k(Context context, List<AppInfo> channelList) {
        super(context, channelList);
        this.f61113d = C25836a.m105597h();
        this.f61115f = false;
        this.f61116g = true;
    }
}
