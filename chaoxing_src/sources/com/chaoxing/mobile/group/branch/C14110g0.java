package com.chaoxing.mobile.group.branch;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.bean.VideoCollectionData;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.branch.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14110g0 extends BaseAdapter {

    /* renamed from: k */
    public static final int f48423k = 1;

    /* renamed from: l */
    public static int f48424l = -1;

    /* renamed from: b */
    public Context f48426b;

    /* renamed from: c */
    public List<VideoCollectionData> f48427c;

    /* renamed from: d */
    public List<DynamicDataInfo> f48428d;

    /* renamed from: e */
    public c f48429e;

    /* renamed from: f */
    public b f48430f;

    /* renamed from: g */
    public C16694s1 f48431g;

    /* renamed from: h */
    public d f48432h;

    /* renamed from: i */
    public int f48433i;

    /* renamed from: a */
    public int f48425a = -1;

    /* renamed from: j */
    public boolean f48434j = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.g0$a */
    public class a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ VideoCollectionData f48435a;

        public a(final VideoCollectionData val$item) {
            this.f48435a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
            C14110g0.this.f48430f.mo54157b1(compoundButton, this.f48435a, checked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.g0$b */
    public interface b {
        /* renamed from: b1 */
        void mo54157b1(CompoundButton compoundButton, VideoCollectionData item, boolean checked);

        /* renamed from: q1 */
        boolean mo54158q1(VideoCollectionData item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.g0$c */
    public interface c {
        /* renamed from: a */
        void m54243a(VideoCollectionData group);

        /* renamed from: b */
        void m54244b(VideoCollectionData group);

        /* renamed from: c */
        void m54245c(VideoCollectionData group);

        /* renamed from: d */
        void m54246d(VideoCollectionData group);

        /* renamed from: e */
        void m54247e(VideoCollectionData group);

        /* renamed from: f */
        void m54248f(VideoCollectionData folder);

        /* renamed from: g */
        void m54249g(VideoCollectionData folder);

        /* renamed from: h */
        void m54250h(VideoCollectionData parent);

        /* renamed from: i */
        void m54251i(VideoCollectionData group);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.g0$d */
    public interface d {
        /* renamed from: a */
        void m54252a();

        boolean isLoading();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.g0$e */
    public static class e {

        /* renamed from: a */
        public View f48437a;

        /* renamed from: b */
        public LinearLayout f48438b;

        /* renamed from: c */
        public CheckBox f48439c;

        /* renamed from: d */
        public RelativeLayout f48440d;

        /* renamed from: e */
        public ImageView f48441e;

        /* renamed from: f */
        public TextView f48442f;

        /* renamed from: g */
        public TextView f48443g;

        /* renamed from: h */
        public TextView f48444h;

        public e(View convertView) {
            this.f48437a = convertView;
            this.f48438b = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            this.f48439c = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            this.f48440d = (RelativeLayout) convertView.findViewById(C8207R.id.rl_avatar);
            this.f48441e = (ImageView) convertView.findViewById(C8207R.id.video_cover);
            this.f48442f = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f48443g = (TextView) convertView.findViewById(C8207R.id.tv_time);
            this.f48444h = (TextView) convertView.findViewById(C8207R.id.tv_see_num);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: b */
    public int m54231b() {
        return this.f48425a;
    }

    /* renamed from: c */
    public int m54232c() {
        return this.f48433i;
    }

    /* renamed from: e */
    public void m54234e(List<VideoCollectionData> list) {
        this.f48427c.clear();
        this.f48427c = list;
        notifyDataSetChanged();
    }

    /* renamed from: g */
    public void m54236g(int editMode) {
        this.f48425a = editMode;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f48427c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f48427c.get(position);
    }

    /* renamed from: h */
    public void m54237h(int FROM_SOURCE) {
        this.f48433i = FROM_SOURCE;
    }

    /* renamed from: i */
    public void m54238i(C16694s1 liveHelper) {
        this.f48431g = liveHelper;
    }

    /* renamed from: j */
    public void m54239j(b onCheckedChangeListener) {
        this.f48430f = onCheckedChangeListener;
    }

    /* renamed from: k */
    public void m54240k(c onOptionsClickedListener) {
        this.f48429e = onOptionsClickedListener;
    }

    /* renamed from: l */
    public void m54241l(d recommendGroupCallback) {
        this.f48432h = recommendGroupCallback;
    }

    /* renamed from: m */
    public void m54242m(boolean show) {
        this.f48434j = show;
    }

    public C14110g0(Context context, List<VideoCollectionData> videoCollectionlist) {
        this.f48426b = context;
        this.f48427c = videoCollectionlist;
        if (videoCollectionlist == null) {
            this.f48427c = new ArrayList();
        }
    }

    /* renamed from: d */
    public final void m54233d(ImageView ivAvatar, String avatarUrl, int placeholder) {
        C26119y.m106942q(ivAvatar.getContext(), ImageUrlBuilder.m98169l(avatarUrl).m98180k(120).m98171b(), ivAvatar, placeholder);
    }

    /* renamed from: f */
    public final void m54235f(e holder, final VideoCollectionData item) {
        String coverUrl = null;
        holder.f48439c.setOnCheckedChangeListener(null);
        holder.f48439c.setChecked(this.f48430f.mo54158q1(item));
        holder.f48439c.setOnCheckedChangeListener(new a(item));
        if (item.getCoverUrl() != null) {
            coverUrl = item.getCoverUrl();
        }
        m54233d(holder.f48441e, coverUrl, C25727R.drawable.ic_group_head_item);
        holder.f48442f.setText(item.getTitle());
        holder.f48444h.setText(item.getVideoCount());
        holder.f48443g.setText(DateUtils.getDateTimeStr(item.getUpdateTime()));
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        e eVar;
        VideoCollectionData videoCollectionData = (VideoCollectionData) getItem(position);
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f48426b).inflate(C8207R.layout.item_group_video, parent, false);
            eVar = new e(convertView);
            convertView.setTag(eVar);
        } else {
            eVar = (e) convertView.getTag();
        }
        eVar.f48439c.setId(position);
        m54235f(eVar, videoCollectionData);
        return convertView;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        C6335d.m22919d().mo22905d("notifyDataSetChanged", "-------------notifyDataSetChanged");
        super.notifyDataSetChanged();
    }
}
