package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.MissionStatusBean;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import java.io.File;
import java.util.List;
import p1135yv.C41774a;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.v2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9977v2 extends BaseAdapter {

    /* renamed from: a */
    public List<MissionStatusBean.MissionItem> f33349a;

    /* renamed from: b */
    public Context f33350b;

    /* renamed from: c */
    public int f33351c = C25727R.drawable.ic_chaoxing_default;

    /* renamed from: d */
    public int f33352d;

    /* renamed from: e */
    public int f33353e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.v2$a */
    public class a extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ boolean f33354a;

        /* renamed from: b */
        public final /* synthetic */ String f33355b;

        public a(final boolean val$isLocalExit, final String val$localImgPath) {
            this.f33354a = val$isLocalExit;
            this.f33355b = val$localImgPath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage == null || this.f33354a) {
                return;
            }
            C26119y.m106935m0(loadedImage, this.f33355b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.v2$b */
    public class b {

        /* renamed from: a */
        public ImageView f33357a;

        /* renamed from: b */
        public TextView f33358b;

        /* renamed from: c */
        public TextView f33359c;

        /* renamed from: d */
        public TextView f33360d;

        /* renamed from: e */
        public TextView f33361e;

        /* renamed from: f */
        public TextView f33362f;

        public b(View rootView) {
            this.f33357a = (ImageView) rootView.findViewById(C8207R.id.img_icon);
            this.f33358b = (TextView) rootView.findViewById(C8207R.id.tvTitle);
            this.f33359c = (TextView) rootView.findViewById(C8207R.id.tvFrom);
            this.f33360d = (TextView) rootView.findViewById(C8207R.id.tvTag);
            this.f33361e = (TextView) rootView.findViewById(C8207R.id.tvTime);
            this.f33362f = (TextView) rootView.findViewById(C8207R.id.tv_mission_tip);
        }
    }

    /* renamed from: a */
    public final void m38095a(b holder) {
        holder.f33361e.setVisibility(8);
    }

    /* renamed from: b */
    public final void m38096b(final ImageView ivLogo, String url) {
        boolean z11;
        ivLogo.setImageResource(this.f33351c);
        if (C26117w.m106867s(url)) {
            return;
        }
        String strReplace = url.replace("{WIDTH}", "" + this.f33352d).replace("{HEIGHT}", "" + this.f33353e);
        String strM4697f = C3030c.m4697f(strReplace);
        File file = new File(strM4697f);
        if (file.exists()) {
            strReplace = Uri.fromFile(file).toString();
            z11 = true;
        } else {
            z11 = false;
        }
        String str = strReplace;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        C25836a.m105597h().m105600d(str, ivLogo, new C41774a.b().m169020o(options).m169018m(true).m169017l(), new a(z11, strM4697f), null);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<MissionStatusBean.MissionItem> list = this.f33349a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f33349a.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        b bVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f33350b).inflate(C8207R.layout.item_coursemission, (ViewGroup) null);
            bVar = new b(convertView);
            convertView.setTag(bVar);
        } else {
            bVar = (b) convertView.getTag();
        }
        if (bVar == null) {
            return convertView;
        }
        MissionStatusBean.MissionItem missionItem = this.f33349a.get(position);
        m38096b(bVar.f33357a, missionItem.getPicUrl());
        bVar.f33358b.setText(missionItem.getNameOne());
        bVar.f33359c.setText(missionItem.getNameTwo());
        bVar.f33360d.setText(missionItem.getNameThree());
        bVar.f33362f.setVisibility(missionItem.getIsLook() == 1 ? 8 : 0);
        return convertView;
    }

    public C9977v2(Context context, List<MissionStatusBean.MissionItem> items) {
        this.f33349a = items;
        this.f33350b = context;
        this.f33352d = context.getResources().getDimensionPixelSize(C8207R.dimen.downloadcenter_itemicon_width);
        this.f33353e = context.getResources().getDimensionPixelSize(C8207R.dimen.downloadcenter_itemicon_height);
    }

    /* renamed from: c */
    public void m38097c(int position, ListView listView) {
        View childAt;
        b bVar;
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int lastVisiblePosition = listView.getLastVisiblePosition();
        if (position >= firstVisiblePosition && position <= lastVisiblePosition && (childAt = listView.getChildAt(position - firstVisiblePosition)) != null && (bVar = (b) childAt.getTag()) != null) {
            bVar.f33362f.setVisibility(8);
        }
    }
}
