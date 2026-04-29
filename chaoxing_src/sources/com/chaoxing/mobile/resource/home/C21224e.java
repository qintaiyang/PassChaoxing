package com.chaoxing.mobile.resource.home;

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
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.p295ui.AbstractC26085a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import java.util.List;
import p1135yv.C41778e;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.home.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21224e extends AbstractC26085a<Resource> {

    /* renamed from: d */
    public boolean f78017d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.e$a */
    public class a extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f78018a;

        public a(final String val$coverPath) {
            this.f78018a = val$coverPath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            C26119y.m106935m0(loadedImage, this.f78018a);
            C21224e.this.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.e$b */
    public class b {

        /* renamed from: a */
        public ImageView f78020a;

        /* renamed from: b */
        public TextView f78021b;

        /* renamed from: c */
        public ImageButton f78022c;

        public b() {
        }
    }

    /* renamed from: a */
    public void m83797a(int startPosition, int endPosition) {
        List<T> list = this.f100182b;
        list.add(endPosition, (Resource) list.remove(startPosition));
        notifyDataSetChanged();
    }

    /* renamed from: b */
    public boolean m83798b() {
        return this.f78017d;
    }

    /* renamed from: c */
    public final void m83799c(b viewHolder, AppInfo appInfo, int drawableId) throws Resources.NotFoundException {
        int i11 = C8207R.drawable.home_icon_default;
        if (drawableId <= 0) {
            drawableId = i11;
        }
        if (C26117w.m106867s(appInfo.getLogoUrl())) {
            viewHolder.f78020a.setImageResource(drawableId);
            return;
        }
        String strM4694c = C3030c.m4694c(appInfo.getLogoUrl());
        Bitmap bitmapM105612q = C25836a.m105597h().m105612q(strM4694c);
        if (bitmapM105612q != null) {
            viewHolder.f78020a.setImageBitmap(bitmapM105612q);
            return;
        }
        viewHolder.f78020a.setImageResource(drawableId);
        int dimensionPixelSize = this.f100181a.getResources().getDimensionPixelSize(C8207R.dimen.home_unit_image_width);
        int dimensionPixelSize2 = this.f100181a.getResources().getDimensionPixelSize(C8207R.dimen.home_unit_image_height);
        C25836a.m105597h().m105606k(appInfo.getLogoUrl().replace("{WIDTH}", "" + dimensionPixelSize).replace("{HEIGHT}", "" + dimensionPixelSize2), new C41778e(dimensionPixelSize, dimensionPixelSize2), null, new a(strM4694c), null);
    }

    /* renamed from: d */
    public void m83800d(boolean editMode) {
        this.f78017d = editMode;
    }

    @Override // com.fanzhou.p295ui.AbstractC26085a, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) throws Resources.NotFoundException {
        b bVar;
        if (convertView == null) {
            convertView = this.f100183c.inflate(C8207R.layout.subscription_unit_item, (ViewGroup) null);
            bVar = new b();
            bVar.f78020a = (ImageView) convertView.findViewById(C8207R.id.ivSubscriptionItemCover);
            bVar.f78021b = (TextView) convertView.findViewById(C8207R.id.tvSubscriptionItemTitle);
            bVar.f78022c = (ImageButton) convertView.findViewById(C8207R.id.ibtnSubscriptionDelete);
            convertView.setTag(bVar);
        } else {
            bVar = (b) convertView.getTag();
        }
        Resource resource = (Resource) this.f100182b.get(position);
        if (resource != null) {
            Object objM82675A = ResourceClassBridge.m82675A(resource);
            if (objM82675A instanceof AppInfo) {
                AppInfo appInfo = (AppInfo) objM82675A;
                m83799c(bVar, appInfo, 0);
                bVar.f78021b.setText(appInfo.getName());
                if (this.f78017d && appInfo.getFocus() == 0) {
                    bVar.f78022c.setVisibility(0);
                    return convertView;
                }
                bVar.f78022c.setVisibility(8);
            }
        }
        return convertView;
    }

    public C21224e(Context context, List<Resource> dataList) {
        super(context, dataList);
        this.f78017d = false;
    }
}
