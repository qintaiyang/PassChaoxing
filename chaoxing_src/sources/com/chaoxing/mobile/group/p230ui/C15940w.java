package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.GroupMember;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.fanzhou.widget.ViewSwipeListItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1135yv.C41774a;
import p1135yv.C41778e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15940w extends BaseAdapter {

    /* renamed from: h */
    public static final int f56727h = C8207R.layout.group_admin_list_item;

    /* renamed from: a */
    public Context f56728a;

    /* renamed from: b */
    public List<GroupMember> f56729b;

    /* renamed from: d */
    public C41778e f56731d;

    /* renamed from: e */
    public C41774a f56732e;

    /* renamed from: f */
    public d f56733f;

    /* renamed from: c */
    public C25836a f56730c = C25836a.m105597h();

    /* renamed from: g */
    public boolean f56734g = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.w$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15940w.this.f56733f != null) {
                C15940w.this.f56733f.mo59201b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.w$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f56736a;

        public b(final int val$position) {
            this.f56736a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15940w.this.f56733f != null) {
                C15940w.this.f56733f.mo59200a(this.f56736a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.w$c */
    public class c {

        /* renamed from: a */
        public View f56738a;

        /* renamed from: b */
        public View f56739b;

        /* renamed from: c */
        public ImageView f56740c;

        /* renamed from: d */
        public TextView f56741d;

        /* renamed from: e */
        public TextView f56742e;

        /* renamed from: f */
        public TextView f56743f;

        /* renamed from: g */
        public ImageView f56744g;

        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.w$d */
    public interface d {
        /* renamed from: a */
        void mo59200a(int position);

        /* renamed from: b */
        void mo59201b();
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: b */
    public final void m61573b(final ImageView ivImage, String url) {
        C26119y.m106942q(this.f56728a, url, ivImage, C25727R.drawable.icon_user_head_portrait);
    }

    /* renamed from: c */
    public void m61574c(boolean isCanSlidLeft) {
        this.f56734g = isCanSlidLeft;
    }

    /* renamed from: d */
    public void m61575d(d listener) {
        this.f56733f = listener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f56729b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f56729b.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        c cVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f56728a).inflate(f56727h, (ViewGroup) null);
            cVar = new c();
            cVar.f56738a = convertView.findViewById(C8207R.id.itemContainer);
            cVar.f56739b = convertView.findViewById(C8207R.id.rlAddAdmin);
            cVar.f56740c = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar);
            cVar.f56741d = (TextView) convertView.findViewById(C8207R.id.tvAdminName);
            cVar.f56742e = (TextView) convertView.findViewById(C8207R.id.tvAdminTag);
            cVar.f56744g = (ImageView) convertView.findViewById(C8207R.id.ivAddAdmin);
            cVar.f56743f = (TextView) convertView.findViewById(C8207R.id.tvDelete);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        GroupMember groupMember = this.f56729b.get(position);
        if (groupMember == null) {
            cVar.f56738a.setVisibility(8);
            cVar.f56739b.setVisibility(0);
            cVar.f56739b.setOnClickListener(new a());
        } else {
            cVar.f56738a.setVisibility(0);
            cVar.f56739b.setVisibility(8);
            m61573b(cVar.f56740c, groupMember.getPic());
            cVar.f56741d.setText(groupMember.getName());
            if (groupMember.getManager() == 5) {
                cVar.f56742e.setBackgroundResource(C8207R.drawable.bg_circular_bead_ff0099ff);
                cVar.f56742e.setText("创建者");
                cVar.f56742e.setVisibility(0);
            } else if (groupMember.getManager() == 1) {
                cVar.f56742e.setBackgroundResource(C8207R.drawable.bg_circular_bead_ffecab2e);
                cVar.f56742e.setText(this.f56728a.getString(C8207R.string.validate_group_wfwmang));
                cVar.f56742e.setVisibility(0);
            }
            cVar.f56743f.setOnClickListener(new b(position));
        }
        if (!this.f56734g) {
            ((ViewSwipeListItem) convertView).setSlideable(false);
            return convertView;
        }
        if (groupMember.getManager() == 5) {
            ((ViewSwipeListItem) convertView).setSlideable(false);
            return convertView;
        }
        ((ViewSwipeListItem) convertView).setSlideable(true);
        return convertView;
    }

    public C15940w(Context mContext, List<GroupMember> adminList) {
        this.f56728a = mContext;
        this.f56729b = adminList;
        this.f56731d = new C41778e(mContext.getResources().getInteger(C8207R.integer.avatar_width), mContext.getResources().getInteger(C8207R.integer.avatar_height));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        this.f56732e = new C41774a.b().m169018m(true).m169019n(false).m169020o(options).m169017l();
    }
}
