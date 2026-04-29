package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.GroupCategory;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import java.io.File;
import java.util.List;
import p1135yv.InterfaceC41779f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15944x extends BaseAdapter {

    /* renamed from: a */
    public Context f56750a;

    /* renamed from: b */
    public C25836a f56751b = C25836a.m105597h();

    /* renamed from: c */
    public List<GroupCategory> f56752c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.x$a */
    public class a implements InterfaceC41779f {

        /* renamed from: a */
        public final /* synthetic */ CircleImageView f56753a;

        /* renamed from: b */
        public final /* synthetic */ String f56754b;

        public a(final CircleImageView val$categoryLogo, final String val$finalPath) {
            this.f56753a = val$categoryLogo;
            this.f56754b = val$finalPath;
        }

        @Override // p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            C15944x.this.m61578c(this.f56753a, loadedImage, "icon_logo_category", C8207R.drawable.app_list_default);
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f56754b);
            }
        }

        @Override // p1135yv.InterfaceC41779f
        public void onFailed(String imageUri, View view, LoadingException loadingException) {
            C15944x.this.m61578c(this.f56753a, null, "icon_logo_category", C8207R.drawable.app_list_default);
        }

        @Override // p1135yv.InterfaceC41779f
        public void onCancelled(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onStarted(String imageUri, View view) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.x$b */
    public class b {

        /* renamed from: a */
        public TextView f56756a;

        /* renamed from: b */
        public ImageView f56757b;

        /* renamed from: c */
        public CircleImageView f56758c;

        /* renamed from: d */
        public View f56759d;

        public b() {
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: b */
    public final void m61577b(GroupCategory category, final CircleImageView categoryLogo) throws Resources.NotFoundException {
        this.f56750a.getResources().getDimensionPixelSize(C8207R.dimen.home_image_size_width);
        this.f56750a.getResources().getDimensionPixelSize(C8207R.dimen.home_image_size_height);
        String logo = category.getLogo();
        String strM4694c = C3030c.m4694c(category.getLogo());
        if (!C26117w.m106865q(strM4694c) && new File(strM4694c).exists()) {
            m61578c(categoryLogo, this.f56751b.m105612q(strM4694c), "icon_logo_category", C8207R.drawable.app_list_default);
        }
        if (C26117w.m106865q(strM4694c) || new File(strM4694c).exists()) {
            return;
        }
        this.f56751b.m105607l(logo, new a(categoryLogo, strM4694c));
    }

    /* renamed from: c */
    public final void m61578c(CircleImageView view, Bitmap bmp, String name, int channelDefaultIcon) {
        if (bmp != null) {
            view.setImageBitmap(bmp);
        } else {
            view.setImageResource(channelDefaultIcon);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f56752c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f56752c.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) throws Resources.NotFoundException {
        View viewInflate;
        b bVar;
        if (convertView == null) {
            bVar = new b();
            viewInflate = LayoutInflater.from(this.f56750a).inflate(C8207R.layout.group_category_item, (ViewGroup) null);
            bVar.f56756a = (TextView) viewInflate.findViewById(C8207R.id.tvCategoryName);
            bVar.f56758c = (CircleImageView) viewInflate.findViewById(C8207R.id.ivCategoryLogo);
            bVar.f56759d = viewInflate.findViewById(C8207R.id.list_line_category);
            viewInflate.setTag(bVar);
        } else {
            viewInflate = convertView;
            bVar = (b) convertView.getTag();
        }
        GroupCategory groupCategory = this.f56752c.get(position);
        bVar.f56758c.setVisibility(0);
        bVar.f56759d.setVisibility(0);
        bVar.f56756a.setText(groupCategory.getName());
        m61577b(groupCategory, bVar.f56758c);
        return viewInflate;
    }

    public C15944x(Context mContext, List<GroupCategory> resources) {
        this.f56750a = mContext;
        this.f56752c = resources;
    }
}
