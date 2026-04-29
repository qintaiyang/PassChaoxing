package com.chaoxing.mobile.opencourse.p241ui;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.video.document.VideoPlayRecordInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26119y;
import ht.C33694i;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.opencourse.ui.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20275c extends BaseAdapter {

    /* renamed from: g */
    public static final String f74782g = null;

    /* renamed from: b */
    public Context f74784b;

    /* renamed from: c */
    public boolean f74785c;

    /* renamed from: d */
    public c f74786d;

    /* renamed from: e */
    public TreeSet<Integer> f74787e;

    /* renamed from: a */
    public List<VideoPlayRecordInfo> f74783a = new ArrayList();

    /* renamed from: f */
    public C25836a f74788f = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.c$a */
    public class a extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ d f74789a;

        /* renamed from: b */
        public final /* synthetic */ String f74790b;

        public a(final d val$holder, final String val$path) {
            this.f74789a = val$holder;
            this.f74790b = val$path;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                this.f74789a.f74794a.setImageBitmap(loadedImage);
                C26119y.m106935m0(loadedImage, this.f74790b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.c$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f74792a;

        public b(final boolean val$isDeleteAll) {
            this.f74792a = val$isDeleteAll;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (this.f74792a) {
                C20275c.this.m80281c();
            } else {
                C20275c.this.m80280b();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.c$c */
    public interface c {
        /* renamed from: a */
        void mo80191a(int num);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.c$d */
    public class d {

        /* renamed from: a */
        public ImageView f74794a;

        /* renamed from: b */
        public TextView f74795b;

        /* renamed from: c */
        public TextView f74796c;

        /* renamed from: d */
        public TextView f74797d;

        /* renamed from: e */
        public CheckBox f74798e;

        public d() {
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: a */
    public void m80279a(VideoPlayRecordInfo recordInfo) {
        this.f74783a.add(recordInfo);
    }

    /* renamed from: b */
    public void m80280b() {
        TreeSet<Integer> treeSet = this.f74787e;
        if (treeSet == null || treeSet.size() <= 0) {
            return;
        }
        while (!this.f74787e.isEmpty()) {
            Integer numLast = this.f74787e.last();
            int iIntValue = numLast.intValue();
            C33694i.m136407g(this.f74784b).m136410c(this.f74783a.get(iIntValue).getSeriesId());
            this.f74783a.remove(iIntValue);
            this.f74787e.remove(numLast);
            notifyDataSetChanged();
        }
    }

    /* renamed from: c */
    public void m80281c() {
        if (this.f74783a.size() > 0) {
            C33694i.m136407g(this.f74784b).m136409b();
            this.f74783a.clear();
            notifyDataSetChanged();
        }
    }

    /* renamed from: d */
    public List<VideoPlayRecordInfo> m80282d() {
        return this.f74783a;
    }

    /* renamed from: e */
    public boolean m80283e() {
        return this.f74785c;
    }

    /* renamed from: f */
    public void m80284f(boolean editMode) {
        this.f74785c = editMode;
        if (editMode) {
            c cVar = this.f74786d;
            if (cVar != null) {
                cVar.mo80191a(-1);
            }
        } else {
            this.f74787e.clear();
        }
        notifyDataSetChanged();
    }

    /* renamed from: g */
    public void m80285g(int position) {
        if (this.f74787e.contains(Integer.valueOf(position))) {
            this.f74787e.remove(Integer.valueOf(position));
        } else {
            this.f74787e.add(Integer.valueOf(position));
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f74783a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f74783a.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) throws Resources.NotFoundException {
        View viewInflate;
        d dVar;
        if (convertView == null) {
            dVar = new d();
            viewInflate = LayoutInflater.from(this.f74784b).inflate(C8207R.layout.item_opencourse_record, (ViewGroup) null);
            dVar.f74794a = (ImageView) viewInflate.findViewById(C8207R.id.ivCover);
            dVar.f74795b = (TextView) viewInflate.findViewById(C8207R.id.tvTitle);
            dVar.f74796c = (TextView) viewInflate.findViewById(C8207R.id.tvName);
            dVar.f74797d = (TextView) viewInflate.findViewById(C8207R.id.tvTime);
            dVar.f74798e = (CheckBox) viewInflate.findViewById(C8207R.id.cbSelector);
            viewInflate.setTag(dVar);
        } else {
            viewInflate = convertView;
            dVar = (d) convertView.getTag();
        }
        m80287i(dVar, position);
        return viewInflate;
    }

    /* renamed from: h */
    public void m80286h(c selectedCallBack) {
        this.f74786d = selectedCallBack;
    }

    /* renamed from: i */
    public final void m80287i(final d holder, final int position) throws Resources.NotFoundException {
        if (this.f74783a.size() <= 0) {
            return;
        }
        VideoPlayRecordInfo videoPlayRecordInfo = this.f74783a.get(position);
        holder.f74795b.setText(videoPlayRecordInfo.getName());
        TextView textView = holder.f74796c;
        StringBuilder sb2 = new StringBuilder("第");
        sb2.append(videoPlayRecordInfo.getVideoEpisode() + 1);
        sb2.append("讲");
        sb2.append("   ");
        sb2.append(videoPlayRecordInfo.getVideoName());
        textView.setText(sb2);
        int playLength = videoPlayRecordInfo.getPlayLength() / 1000;
        holder.f74797d.setText(String.format(this.f74784b.getResources().getString(C8207R.string.video_played_time), Integer.valueOf(playLength / 60), Integer.valueOf(playLength % 60)));
        holder.f74794a.setTag(videoPlayRecordInfo.getVideoCover());
        String strM4697f = C3030c.m4697f(videoPlayRecordInfo.getVideoCover());
        Bitmap bitmapM105612q = this.f74788f.m105612q(strM4697f);
        if (bitmapM105612q != null) {
            holder.f74794a.setImageBitmap(bitmapM105612q);
        } else {
            this.f74788f.m105607l(videoPlayRecordInfo.getVideoCover(), new a(holder, strM4697f));
        }
        if (this.f74785c) {
            holder.f74798e.setVisibility(0);
        } else {
            holder.f74798e.setVisibility(8);
        }
        if (this.f74787e.contains(Integer.valueOf(position))) {
            holder.f74798e.setChecked(true);
        } else {
            holder.f74798e.setChecked(false);
        }
        c cVar = this.f74786d;
        if (cVar != null) {
            cVar.mo80191a(this.f74787e.size());
        }
    }

    /* renamed from: j */
    public void m80288j(final boolean isDeleteAll) {
        String string;
        if (isDeleteAll) {
            if (this.f74783a.size() <= 0) {
                return;
            } else {
                string = this.f74784b.getString(C8207R.string.sure_to_delete_all_records);
            }
        } else if (this.f74787e.size() <= 0) {
            return;
        } else {
            string = this.f74784b.getString(C8207R.string.sure_to_delete_record, Integer.valueOf(this.f74787e.size()));
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this.f74784b).setMessage(string).setPositiveButton(this.f74784b.getString(C8207R.string.yes), new b(isDeleteAll)).setNegativeButton(this.f74784b.getString(C8207R.string.f26860no), (DialogInterface.OnClickListener) null).create();
        alertDialogCreate.getWindow().setType(Build.VERSION.SDK_INT < 26 ? 2003 : 2038);
        alertDialogCreate.show();
        C6778g.m24682d().m24683a(alertDialogCreate);
    }

    public C20275c(Context context) {
        this.f74784b = context;
        if (this.f74787e == null) {
            this.f74787e = new TreeSet<>();
        }
    }
}
