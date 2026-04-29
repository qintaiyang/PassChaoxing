package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupCategory;
import com.chaoxing.mobile.group.LastTopic;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.chaoxing.mobile.group.widget.GroupFolder;
import com.chaoxing.mobile.group.widget.GroupHead;
import com.fanzhou.document.SpeechInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.fanzhou.widget.ViewSwipeListItem;
import com.huawei.hms.framework.common.ExceptionCode;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p1135yv.InterfaceC41779f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18559s extends BaseAdapter {

    /* renamed from: a */
    public final int f67083a;

    /* renamed from: b */
    public final int f67084b;

    /* renamed from: c */
    public final int f67085c;

    /* renamed from: d */
    public final int f67086d;

    /* renamed from: e */
    public final int f67087e;

    /* renamed from: f */
    public final int f67088f;

    /* renamed from: g */
    public final int f67089g;

    /* renamed from: h */
    public final int f67090h;

    /* renamed from: i */
    public List<Group> f67091i;

    /* renamed from: j */
    public List<Group> f67092j;

    /* renamed from: k */
    public List<GroupFolder> f67093k;

    /* renamed from: l */
    public Context f67094l;

    /* renamed from: m */
    public g f67095m;

    /* renamed from: n */
    public f f67096n;

    /* renamed from: o */
    public boolean f67097o;

    /* renamed from: p */
    public boolean f67098p;

    /* renamed from: q */
    public ArrayList<C18508f> f67099q;

    /* renamed from: r */
    public C25836a f67100r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f67101a;

        /* renamed from: b */
        public final /* synthetic */ Group f67102b;

        public a(final int val$position, final Group val$info) {
            this.f67101a = val$position;
            this.f67102b = val$info;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C18559s.this.f67096n != null) {
                C18559s.this.f67096n.m72891a(this.f67101a, this.f67102b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f67104a;

        public b(final int val$position) {
            this.f67104a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18559s.this.f67096n != null) {
                f fVar = C18559s.this.f67096n;
                int i11 = this.f67104a;
                fVar.m72895e(i11, C18559s.this.getItem(i11));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f67106a;

        public c(final int val$position) {
            this.f67106a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18559s.this.f67096n != null) {
                f fVar = C18559s.this.f67096n;
                int i11 = this.f67106a;
                fVar.m72893c(i11, C18559s.this.getItem(i11));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f67108a;

        public d(final int val$position) {
            this.f67108a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18559s.this.f67096n != null) {
                f fVar = C18559s.this.f67096n;
                int i11 = this.f67108a;
                fVar.m72894d(i11, C18559s.this.getItem(i11));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.s$e */
    public class e implements InterfaceC41779f {

        /* renamed from: a */
        public final /* synthetic */ CircleImageView f67110a;

        /* renamed from: b */
        public final /* synthetic */ String f67111b;

        public e(final CircleImageView val$categoryLogo, final String val$finalPath) {
            this.f67110a = val$categoryLogo;
            this.f67111b = val$finalPath;
        }

        @Override // p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            C18559s.this.m72889y(this.f67110a, loadedImage, "icon_logo_category", C8207R.drawable.app_list_default);
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f67111b);
            }
        }

        @Override // p1135yv.InterfaceC41779f
        public void onFailed(String imageUri, View view, LoadingException loadingException) {
            C18559s.this.m72889y(this.f67110a, null, "icon_logo_category", C8207R.drawable.app_list_default);
        }

        @Override // p1135yv.InterfaceC41779f
        public void onCancelled(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onStarted(String imageUri, View view) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.s$f */
    public interface f {
        /* renamed from: a */
        void m72891a(int position, Group item);

        /* renamed from: b */
        void m72892b(Group item, boolean isSub);

        /* renamed from: c */
        void m72893c(int position, Object item);

        /* renamed from: d */
        void m72894d(int position, Object item);

        /* renamed from: e */
        void m72895e(int position, Object item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.s$g */
    public interface g {
        /* renamed from: y */
        void m72896y(Group groupInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.s$h */
    public class h {

        /* renamed from: a */
        public TextView f67113a;

        /* renamed from: b */
        public ImageView f67114b;

        /* renamed from: c */
        public CircleImageView f67115c;

        /* renamed from: d */
        public View f67116d;

        /* renamed from: e */
        public View f67117e;

        /* renamed from: f */
        public TextView f67118f;

        public h(View convertView) {
            this.f67113a = (TextView) convertView.findViewById(C8207R.id.tvCategoryName);
            this.f67115c = (CircleImageView) convertView.findViewById(C8207R.id.ivCategoryLogo);
            this.f67116d = convertView.findViewById(C8207R.id.list_line_category);
            this.f67117e = convertView.findViewById(C8207R.id.llMainContent);
            this.f67118f = (TextView) convertView.findViewById(C8207R.id.tvTag);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.s$i */
    public static class i {

        /* renamed from: a */
        public final ImageView f67120a;

        /* renamed from: b */
        public final ImageView f67121b;

        /* renamed from: c */
        public LinearLayout f67122c;

        /* renamed from: d */
        public RelativeLayout f67123d;

        /* renamed from: e */
        public RelativeLayout f67124e;

        /* renamed from: f */
        public RelativeLayout f67125f;

        /* renamed from: g */
        public TextView f67126g;

        /* renamed from: h */
        public FrameLayout f67127h;

        /* renamed from: i */
        public GroupAvatar f67128i;

        /* renamed from: j */
        public TextView f67129j;

        /* renamed from: k */
        public TextView f67130k;

        /* renamed from: l */
        public TextView f67131l;

        /* renamed from: m */
        public Button f67132m;

        /* renamed from: n */
        public TextView f67133n;

        /* renamed from: o */
        public ImageView f67134o;

        /* renamed from: p */
        public TextView f67135p;

        /* renamed from: q */
        public TextView f67136q;

        /* renamed from: r */
        public TextView f67137r;

        /* renamed from: s */
        public TextView f67138s;

        /* renamed from: t */
        public GroupHead f67139t;

        /* renamed from: u */
        public TextView f67140u;

        /* renamed from: v */
        public TextView f67141v;

        /* renamed from: w */
        public Button f67142w;

        /* renamed from: x */
        public ImageView f67143x;

        public i(View convertView) {
            this.f67122c = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            this.f67123d = (RelativeLayout) convertView.findViewById(C8207R.id.rlMyGroup);
            this.f67124e = (RelativeLayout) convertView.findViewById(C8207R.id.rlRecommend);
            this.f67125f = (RelativeLayout) convertView.findViewById(C8207R.id.rlFolder);
            this.f67126g = (TextView) convertView.findViewById(C8207R.id.tvCategory);
            this.f67128i = (GroupAvatar) convertView.findViewById(C8207R.id.iv_icon);
            this.f67129j = (TextView) convertView.findViewById(C8207R.id.tvName);
            this.f67130k = (TextView) convertView.findViewById(C8207R.id.tvContent);
            this.f67131l = (TextView) convertView.findViewById(C8207R.id.tvFolderName);
            this.f67132m = (Button) convertView.findViewById(C8207R.id.btnCount);
            this.f67133n = (TextView) convertView.findViewById(C8207R.id.tvTime);
            this.f67134o = (ImageView) convertView.findViewById(C8207R.id.ivFolderLogo);
            this.f67137r = (TextView) convertView.findViewById(C8207R.id.tvDelete);
            this.f67136q = (TextView) convertView.findViewById(C8207R.id.tvMove);
            this.f67135p = (TextView) convertView.findViewById(C8207R.id.tvStick);
            this.f67138s = (TextView) convertView.findViewById(C8207R.id.tvTag);
            this.f67139t = (GroupHead) convertView.findViewById(C8207R.id.viewRecommendAvatar);
            this.f67140u = (TextView) convertView.findViewById(C8207R.id.tvGroupName);
            this.f67141v = (TextView) convertView.findViewById(C8207R.id.tvOverview);
            this.f67142w = (Button) convertView.findViewById(C8207R.id.btnJoinGroup);
            this.f67143x = (ImageView) convertView.findViewById(C8207R.id.ibtnAdd);
            this.f67120a = (ImageView) convertView.findViewById(C8207R.id.red_circle);
            this.f67121b = (ImageView) convertView.findViewById(C8207R.id.red_circle_head);
        }
    }

    public C18559s(ArrayList<Group> dirGroups, Context context) {
        this(new ArrayList(), dirGroups, new ArrayList(), context);
        this.f67098p = true;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: A */
    public void m72865A(g listener) {
        this.f67095m = listener;
    }

    /* renamed from: c */
    public final String m72867c(String value) {
        try {
            return URLDecoder.decode(value + "", "UTF-8");
        } catch (Exception e11) {
            e11.printStackTrace();
            return value;
        }
    }

    /* renamed from: d */
    public final String m72868d(int count) {
        if (count < 1000) {
            return count + "";
        }
        if (count < 10000) {
            return (count / 1000) + "k";
        }
        if (count < 10000000) {
            return (count / 10000) + SpeechInfo.WORD;
        }
        return (count / ExceptionCode.CRASH_EXCEPTION) + "kw";
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f67099q.size() + this.f67092j.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return position < this.f67099q.size() ? this.f67099q.get(position).m72640b() == null ? this.f67099q.get(position).m72641c() : this.f67099q.get(position).m72640b() : this.f67092j.get(position - this.f67099q.size());
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        return position < this.f67099q.size() ? 0 : 1;
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        i iVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f67094l).inflate(C8207R.layout.item_group_in_note, (ViewGroup) null);
            iVar = new i(convertView);
            convertView.setTag(iVar);
        } else {
            iVar = (i) convertView.getTag();
        }
        int itemViewType = getItemViewType(position);
        if (itemViewType != 0) {
            if (itemViewType == 1) {
                m72876l(position - this.f67099q.size(), convertView, iVar);
            }
            return convertView;
        }
        C18508f c18508f = this.f67099q.get(position);
        iVar.f67133n.setVisibility(8);
        iVar.f67143x.setVisibility(8);
        if (c18508f.m72640b() == null) {
            m72874j(position, convertView, iVar);
        } else {
            m72875k(position, convertView, iVar);
        }
        m72883s(position, iVar);
        return convertView;
    }

    /* renamed from: j */
    public final void m72874j(int position, View convertView, i vHolder) {
        GroupFolder groupFolderM72641c = this.f67099q.get(position).m72641c();
        ((ViewSwipeListItem) convertView).setSlideable(this.f67097o);
        vHolder.f67123d.setVisibility(8);
        vHolder.f67124e.setVisibility(8);
        vHolder.f67126g.setVisibility(8);
        vHolder.f67125f.setVisibility(0);
        vHolder.f67131l.setText(groupFolderM72641c.getName());
        vHolder.f67132m.setVisibility(8);
        m72877m(vHolder);
        if (groupFolderM72641c.getUnReadMsgCount() > 0) {
            vHolder.f67120a.setVisibility(0);
        } else {
            vHolder.f67120a.setVisibility(8);
        }
    }

    /* renamed from: k */
    public final void m72875k(final int position, View convertView, i vHolder) {
        Group groupM72640b = this.f67099q.get(position).m72640b();
        ((ViewSwipeListItem) convertView).setSlideable(this.f67097o);
        vHolder.f67125f.setVisibility(8);
        vHolder.f67126g.setVisibility(8);
        vHolder.f67124e.setVisibility(8);
        vHolder.f67126g.setText("");
        vHolder.f67123d.setVisibility(0);
        if (groupM72640b != null) {
            m72879o(vHolder, groupM72640b);
            vHolder.f67132m.setVisibility(0);
            vHolder.f67132m.setText(groupM72640b.getTopic_Count() + "");
            vHolder.f67130k.setText("共享给" + groupM72640b.getMem_count() + "人");
            vHolder.f67129j.setText(groupM72640b.getName());
            m72881q(vHolder, groupM72640b);
            vHolder.f67128i.setImageResource(C8207R.drawable.ic_folder_share_to);
            m72866B(vHolder, groupM72640b);
            if (groupM72640b.getLogo_img() == null) {
                vHolder.f67128i.setImage(groupM72640b.getPhotoList());
            } else {
                vHolder.f67128i.setImage(groupM72640b.getLogo_img().getLitimg());
            }
        }
    }

    /* renamed from: l */
    public final void m72876l(final int position, View convertView, i vHolder) {
        vHolder.f67125f.setVisibility(8);
        vHolder.f67123d.setVisibility(8);
        ((ViewSwipeListItem) convertView).setSlideable(false);
        Group group = this.f67092j.get(position);
        if (group.getSource() == -1) {
            vHolder.f67124e.setVisibility(8);
            vHolder.f67126g.setVisibility(0);
            vHolder.f67126g.setText(group.getName());
            return;
        }
        if (group.getSource() == 1) {
            vHolder.f67126g.setVisibility(8);
            vHolder.f67126g.setText("");
            vHolder.f67124e.setVisibility(0);
            if (group.getLogo_img() == null) {
                vHolder.f67139t.setPhotoList(group.getPhotoList());
            } else {
                vHolder.f67139t.setUrl(group.getLogo_img().getLitimg());
            }
            vHolder.f67140u.setText(group.getName());
            vHolder.f67141v.setText(group.getCreateRealName() + ", " + group.getMem_count() + "人 " + group.getTopic_Count() + "话题");
            vHolder.f67142w.setTextColor(Color.parseColor("#FF0099FF"));
            if (group.getJoinState() == 1) {
                vHolder.f67142w.setText("");
                vHolder.f67142w.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.group_state_joined, 0, 0, 0);
                vHolder.f67142w.setOnClickListener(null);
                return;
            }
            vHolder.f67142w.setText("");
            if (group.getIsCheck() == 1 && group.getCheck() == 0) {
                vHolder.f67142w.setText("等待验证");
                vHolder.f67142w.setTextColor(Color.parseColor("#FF666666"));
                vHolder.f67142w.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            } else {
                vHolder.f67142w.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.group_state_unjoin, 0, 0, 0);
            }
            vHolder.f67142w.setOnClickListener(new a(position, group));
        }
    }

    /* renamed from: m */
    public final void m72877m(i vHolder) {
        vHolder.f67135p.setVisibility(8);
        vHolder.f67136q.setText("编辑");
        vHolder.f67136q.setVisibility(0);
        TextView textView = vHolder.f67136q;
        int i11 = this.f67084b;
        textView.setPadding(i11, 0, i11, 0);
        int i12 = (this.f67084b * 2) + (this.f67083a * 2);
        vHolder.f67137r.setText("删除");
        vHolder.f67137r.setVisibility(0);
        TextView textView2 = vHolder.f67137r;
        int i13 = this.f67084b;
        textView2.setPadding(i13, 0, i13, 0);
        int i14 = i12 + (this.f67084b * 2) + (this.f67083a * 2);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vHolder.f67122c.getLayoutParams();
        marginLayoutParams.rightMargin = -i14;
        vHolder.f67122c.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: n */
    public void m72878n() {
        this.f67099q.clear();
        for (GroupFolder groupFolder : this.f67093k) {
            this.f67099q.add(new C18508f(groupFolder.getSort(), null, groupFolder));
        }
        for (Group group : this.f67091i) {
            this.f67099q.add(new C18508f(group.getSort().intValue(), group, null));
        }
        Collections.sort(this.f67099q);
    }

    /* renamed from: o */
    public final void m72879o(i vHolder, Group info) {
        int i11;
        if (this.f67095m != null) {
            return;
        }
        if (info.getGroupAuth() == null || info.getGroupAuth().getQuit() != 1) {
            vHolder.f67137r.setVisibility(8);
            i11 = 0;
        } else {
            if (info.getGroupAuth() == null || info.getGroupAuth().getDismiss() != 1) {
                vHolder.f67137r.setText("退出");
            } else {
                vHolder.f67137r.setText("解散");
            }
            i11 = (this.f67084b * 2) + (this.f67083a * 2);
            vHolder.f67137r.setVisibility(0);
        }
        vHolder.f67135p.setVisibility(8);
        if (m72880p()) {
            vHolder.f67136q.setVisibility(0);
            vHolder.f67136q.setText(this.f67094l.getString(C8207R.string.common_move));
            TextView textView = vHolder.f67136q;
            int i12 = this.f67084b;
            textView.setPadding(i12, 0, i12, 0);
            i11 += (this.f67084b * 2) + (this.f67083a * 2);
        } else {
            vHolder.f67136q.setVisibility(8);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vHolder.f67122c.getLayoutParams();
        marginLayoutParams.rightMargin = -i11;
        vHolder.f67122c.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: p */
    public final boolean m72880p() {
        return this.f67098p || this.f67093k.size() > 0;
    }

    /* renamed from: q */
    public void m72881q(i vHolder, final Group info) {
        if (this.f67095m != null) {
            vHolder.f67121b.setVisibility(8);
        } else if (info.getGroupUnReadMsgCount() > 0) {
            vHolder.f67121b.setVisibility(0);
        } else {
            vHolder.f67121b.setVisibility(8);
        }
    }

    /* renamed from: r */
    public final void m72882r(GroupCategory category, final CircleImageView categoryLogo) throws Resources.NotFoundException {
        this.f67094l.getResources().getDimensionPixelSize(C8207R.dimen.home_image_size_width);
        this.f67094l.getResources().getDimensionPixelSize(C8207R.dimen.home_image_size_height);
        String logo = category.getLogo();
        String strM4694c = C3030c.m4694c(category.getLogo());
        if (!C26117w.m106865q(strM4694c) && new File(strM4694c).exists()) {
            m72889y(categoryLogo, this.f67100r.m105612q(strM4694c), "icon_logo_category", C8207R.drawable.app_list_default);
        }
        if (C26117w.m106865q(strM4694c) || new File(strM4694c).exists()) {
            return;
        }
        this.f67100r.m105607l(logo, new e(categoryLogo, strM4694c));
    }

    /* renamed from: s */
    public final void m72883s(final int position, i vHolder) {
        TextView textView = vHolder.f67137r;
        if (textView != null) {
            textView.setOnClickListener(new b(position));
        }
        vHolder.f67135p.setOnClickListener(new c(position));
        vHolder.f67136q.setOnClickListener(new d(position));
    }

    /* renamed from: t */
    public void m72884t(boolean isCanSlidLeft) {
        this.f67097o = isCanSlidLeft;
    }

    /* renamed from: u */
    public void m72885u(i vHolder, Group info) {
        vHolder.f67130k.setVisibility(0);
        if (this.f67095m == null) {
            m72886v(vHolder, info);
        } else {
            m72888x(vHolder, info);
        }
    }

    /* renamed from: w */
    public final void m72887w(GroupCategory category, h viewHolder) throws Resources.NotFoundException {
        viewHolder.f67118f.setVisibility(8);
        viewHolder.f67117e.setVisibility(8);
        if (category.getTag() == -1) {
            viewHolder.f67118f.setVisibility(0);
            viewHolder.f67118f.setText(category.getName());
            return;
        }
        viewHolder.f67117e.setVisibility(0);
        viewHolder.f67115c.setVisibility(0);
        viewHolder.f67116d.setVisibility(0);
        viewHolder.f67113a.setText(category.getName());
        m72882r(category, viewHolder.f67115c);
    }

    /* renamed from: x */
    public final void m72888x(i vHolder, Group info) {
        StringBuilder sb2 = new StringBuilder(20);
        if (!C26117w.m106867s(info.getCreateRealName())) {
            sb2.append(info.getCreateRealName() + "，");
        }
        sb2.append(m72868d(info.getMem_count()));
        sb2.append("人\t\t");
        sb2.append(m72868d(info.getTopic_Count()));
        sb2.append("话题");
        vHolder.f67130k.setText(sb2.toString());
    }

    /* renamed from: y */
    public final void m72889y(CircleImageView view, Bitmap bmp, String name, int channelDefaultIcon) {
        if (bmp != null) {
            view.setImageBitmap(bmp);
        } else {
            view.setImageResource(channelDefaultIcon);
        }
    }

    /* renamed from: z */
    public void m72890z(f itemListener) {
        this.f67096n = itemListener;
    }

    public C18559s(List<GroupFolder> groupFolders, List<Group> groups, List<Group> recommend, Context mContext) {
        this.f67086d = 0;
        this.f67087e = 1;
        this.f67088f = 2;
        this.f67089g = 0;
        this.f67090h = 1;
        this.f67097o = true;
        this.f67099q = new ArrayList<>();
        this.f67100r = C25836a.m105597h();
        this.f67093k = groupFolders;
        this.f67091i = groups;
        this.f67092j = recommend;
        this.f67094l = mContext;
        this.f67098p = false;
        this.f67083a = (int) C6514d.m23595d(mContext, 16.0f);
        this.f67084b = (int) C6514d.m23592a(mContext, 18.0f);
        this.f67085c = (int) C6514d.m23592a(mContext, 12.0f);
        m72878n();
    }

    /* renamed from: B */
    public final void m72866B(i vHolder, Group info) {
        if (info.getFolderId() > 0) {
            vHolder.f67138s.setVisibility(8);
        } else {
            if (info.getTop() == 1) {
                return;
            }
            vHolder.f67138s.setVisibility(8);
        }
    }

    /* renamed from: e */
    public final long m72869e() {
        return m72870f() * 24;
    }

    /* renamed from: f */
    public final long m72870f() {
        return m72871g() * 60;
    }

    /* renamed from: g */
    public final long m72871g() {
        return 60000L;
    }

    /* renamed from: h */
    public final String m72872h(Group info) {
        LastTopic lastTopic = info.getLastTopic();
        if (lastTopic.getTopicTitle() == null) {
            if (lastTopic.getTopicContent() == null) {
                return "";
            }
            return lastTopic.getTopicContent();
        }
        return lastTopic.getTopicTitle();
    }

    /* renamed from: i */
    public final long m72873i() {
        return m72869e() * 2;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int position) {
        if ((getItem(position) instanceof Group) && ((Group) getItem(position)).getSource() == -1) {
            return false;
        }
        return super.isEnabled(position);
    }

    /* renamed from: v */
    public final void m72886v(i vHolder, Group info) {
        String str;
        String topicContent;
        LastTopic lastTopic = info.getLastTopic();
        if (lastTopic == null || C26117w.m106867s(lastTopic.getCreaterName())) {
            str = "";
        } else {
            str = "" + lastTopic.getCreaterName() + "：";
        }
        if (lastTopic == null) {
            topicContent = "";
        } else if (!C26117w.m106867s(lastTopic.getTopicTitle())) {
            topicContent = lastTopic.getTopicTitle();
        } else if (!C26117w.m106867s(lastTopic.getTopicContent())) {
            topicContent = lastTopic.getTopicContent();
        } else {
            topicContent = "[图片]";
        }
        if (!C26117w.m106867s(topicContent)) {
            vHolder.f67130k.setText(str + topicContent);
        } else {
            vHolder.f67130k.setText("");
        }
        if (info.getTop() == 1) {
            return;
        }
        vHolder.f67138s.setVisibility(8);
    }
}
