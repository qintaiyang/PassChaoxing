package com.chaoxing.mobile.group.branch;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.common.FooterViewHolder;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.ResVideo;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.ListFooter;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ResourceAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f47474a;

    /* renamed from: b */
    public LayoutInflater f47475b;

    /* renamed from: c */
    public final List<Resource> f47476c;

    /* renamed from: d */
    public int f47477d;

    /* renamed from: e */
    public int f47478e;

    /* renamed from: f */
    public InterfaceC13865f f47479f;

    /* renamed from: g */
    public List<View> f47480g = new ArrayList();

    /* renamed from: h */
    public String f47481h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        FOLDER,
        RESOURCE,
        FOOTER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceAdapter$a */
    public class ViewOnClickListenerC13860a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f47482a;

        public ViewOnClickListenerC13860a(final Resource val$resource) {
            this.f47482a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResourceAdapter.this.f47479f.mo53364a(this.f47482a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceAdapter$b */
    public class ViewOnClickListenerC13861b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f47484a;

        public ViewOnClickListenerC13861b(final Resource val$resource) {
            this.f47484a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResourceAdapter.this.f47479f.mo53364a(this.f47484a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceAdapter$c */
    public class ViewOnClickListenerC13862c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f47486a;

        public ViewOnClickListenerC13862c(final Resource val$resource) {
            this.f47486a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (CommonUtils.isFastClick(300L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (ResourceAdapter.this.f47479f != null) {
                ResourceAdapter.this.f47479f.mo53365f(this.f47486a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceAdapter$d */
    public class ViewOnClickListenerC13863d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f47488a;

        public ViewOnClickListenerC13863d(final Resource val$resource) {
            this.f47488a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (CommonUtils.isFastClick(300L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (ResourceAdapter.this.f47479f != null) {
                ResourceAdapter.this.f47479f.mo53366p(this.f47488a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceAdapter$f */
    public interface InterfaceC13865f {
        /* renamed from: a */
        void mo53364a(Resource resource);

        /* renamed from: f */
        void mo53365f(Resource resource);

        /* renamed from: p */
        void mo53366p(Resource resource);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceAdapter$e */
    public static class C13864e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final View f47490a;

        /* renamed from: b */
        public ImageView f47491b;

        /* renamed from: c */
        public TextView f47492c;

        /* renamed from: d */
        public TextView f47493d;

        public C13864e(View view) {
            super(view);
            this.f47490a = view;
            this.f47491b = (ImageView) view.findViewById(C8207R.id.iv_icon);
            this.f47492c = (TextView) view.findViewById(C8207R.id.tv_name);
            this.f47493d = (TextView) view.findViewById(C8207R.id.tv_tag_top_sign);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceAdapter$g */
    public static class C13866g extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final View f47494a;

        /* renamed from: b */
        public ImageView f47495b;

        /* renamed from: c */
        public RoundedImageView f47496c;

        /* renamed from: d */
        public TextView f47497d;

        /* renamed from: e */
        public TextView f47498e;

        /* renamed from: f */
        public TextView f47499f;

        /* renamed from: g */
        public ImageButton f47500g;

        /* renamed from: h */
        public TextView f47501h;

        public C13866g(View view) {
            super(view);
            this.f47494a = view;
            this.f47496c = (RoundedImageView) view.findViewById(C8207R.id.iv_icon);
            this.f47497d = (TextView) view.findViewById(C8207R.id.tv_title);
            this.f47498e = (TextView) view.findViewById(C8207R.id.tv_tag);
            this.f47499f = (TextView) view.findViewById(C8207R.id.tv_content);
            this.f47500g = (ImageButton) view.findViewById(C8207R.id.btn_subscribe);
            this.f47495b = (ImageView) view.findViewById(C8207R.id.iv_play);
            this.f47501h = (TextView) view.findViewById(C8207R.id.tv_tag_top_sign);
        }
    }

    /* renamed from: A */
    public void m53343A(InterfaceC13865f onItemOperateListener) {
        this.f47479f = onItemOperateListener;
    }

    /* renamed from: B */
    public final void m53344B(C13866g holder, Resource resource, Region region) {
        C26119y.m106942q(this.f47474a, ImageUrlBuilder.m98169l(region.getAppLogo()).m98180k(120).m98171b(), holder.f47496c, C25727R.drawable.ic_chaoxing_default);
        holder.f47497d.setVisibility(0);
        m53350H(region.getName(), holder);
        if (C26117w.m106852d(region.getCreatorId(), AccountManager.m97946E().m97969F().getPuid())) {
            holder.f47498e.setVisibility(0);
        }
    }

    /* renamed from: I */
    public final void m53351I(C13866g holder, Resource resource, YunPan yunPan) {
        int iM39444F = C10355f0.m39444F(this.f47474a, yunPan);
        String thumbnail = yunPan.getThumbnail();
        String strM39434A = "";
        if ((C10355f0.m39467Z(yunPan) || C10355f0.m39515x0(yunPan)) && !C26117w.m106865q(thumbnail)) {
            strM39434A = C10355f0.m39434A(thumbnail, 100, 100, 50);
        }
        C26119y.m106942q(this.f47474a, strM39434A, holder.f47496c, iM39444F);
        if (C10355f0.m39515x0(yunPan)) {
            holder.f47495b.setVisibility(0);
        } else {
            holder.f47495b.setVisibility(8);
        }
        holder.f47497d.setVisibility(0);
        m53350H(yunPan.getName(), holder);
    }

    /* renamed from: J */
    public void m53352J(String mSegWords) {
        this.f47481h = mSegWords;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Resource> list = this.f47476c;
        if (list == null) {
            return 0;
        }
        return list.size() + this.f47480g.size();
    }

    /* renamed from: o */
    public void m53353o(View footer) {
        this.f47480g.add(footer);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return viewType == ViewType.FOLDER.ordinal() ? new C13864e(this.f47475b.inflate(C8207R.layout.item_group_root_resource_folder, parent, false)) : viewType == ViewType.RESOURCE.ordinal() ? new C13866g(this.f47475b.inflate(C8207R.layout.item_group_resource_2, parent, false)) : new FooterViewHolder(this.f47480g.get(0));
    }

    /* renamed from: q */
    public List<View> m53354q() {
        return this.f47480g;
    }

    /* renamed from: r */
    public String m53355r(Resource resource) {
        if ((!"100000020".equals(resource.getCataid()) && !"100000021".equals(resource.getCataid())) || C26117w.m106867s(resource.getContent())) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(resource.getContent()).optJSONArray("imgs");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                return jSONArrayOptJSONArray.optString(0);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return null;
    }

    /* renamed from: w */
    public final void m53360w(C13866g holder, Resource resource, Clazz clazz) {
        m53350H(clazz.course.name, holder);
        holder.f47497d.setVisibility(0);
        String str = clazz.course.teacherfactor;
        if (!C26117w.m106867s(str)) {
            holder.f47499f.setText(str);
            holder.f47499f.setVisibility(0);
        }
        C26119y.m106942q(this.f47474a, ImageUrlBuilder.m98169l(clazz.course.imageurl).m98180k(120).m98171b(), holder.f47496c, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: x */
    public final void m53361x(C13866g holder, Resource resource, Course course) {
        m53350H(course.name, holder);
        holder.f47497d.setVisibility(0);
        holder.f47499f.setText(course.teacherfactor);
        holder.f47499f.setVisibility(0);
        if (C26117w.m106852d(course.createrid, AccountManager.m97946E().m97969F().getPuid())) {
            holder.f47498e.setVisibility(0);
        }
        C26119y.m106942q(this.f47474a, ImageUrlBuilder.m98169l(course.imageurl).m98180k(120).m98171b(), holder.f47496c, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: y */
    public void m53362y(int fromType) {
        this.f47478e = fromType;
    }

    /* renamed from: z */
    public void m53363z(int isShowFavorite) {
        this.f47477d = isShowFavorite;
    }

    public ResourceAdapter(Context context, List<Resource> resourceList) {
        this.f47474a = context;
        this.f47475b = LayoutInflater.from(context);
        this.f47476c = resourceList;
    }

    /* renamed from: p */
    private int m53342p(AppInfo app) {
        if (C26117w.m106852d(app.getAppId(), "tushu")) {
            return C8207R.drawable.home_icon_bookshelf;
        }
        if (C26117w.m106852d(app.getAppId(), this.f47474a.getString(C8207R.string.site_id_res_book_mark))) {
            return C8207R.drawable.ic_resource_bookmark;
        }
        if (C26117w.m106852d(app.getAppId(), this.f47474a.getString(C8207R.string.site_id_res_course))) {
            return C8207R.drawable.ic_resource_course;
        }
        if (C26117w.m106852d(app.getAppId(), this.f47474a.getString(C8207R.string.site_id_res_cloud))) {
            return C8207R.drawable.ic_resource_cloud;
        }
        if (C26117w.m106852d(app.getAppId(), this.f47474a.getString(C8207R.string.site_id_res_down))) {
            return C8207R.drawable.img_downloadcenter;
        }
        if (!C26117w.m106852d(app.getCataId(), "0") && !C26117w.m106852d(app.getCataId(), "100000009") && !C26117w.m106852d(app.getCataId(), "100000003")) {
            return -1;
        }
        return C8207R.drawable.home_icon_default;
    }

    /* renamed from: C */
    public final void m53345C(C13866g holder, Resource resource, ResNote resNote) {
        m53355r(resource);
        C26119y.m106942q(this.f47474a, "", holder.f47496c, C8207R.drawable.ic_resource_note_40dp);
        m53350H(resNote.getTitle(), holder);
        holder.f47497d.setVisibility(0);
    }

    /* renamed from: D */
    public final void m53346D(C13866g holder, Resource resource, ResTopic resTopic) {
        m53355r(resource);
        C26119y.m106942q(this.f47474a, "", holder.f47496c, C25727R.drawable.ic_resource_topic_40dp);
        m53350H(resTopic.getTitle(), holder);
        holder.f47497d.setVisibility(0);
    }

    /* renamed from: E */
    public final void m53347E(C13866g holder, Resource resource, ResVideo video) {
        m53350H(video.getTitle(), holder);
        holder.f47497d.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
        holder.f47497d.setVisibility(0);
        holder.f47499f.setText(video.getCreator());
        holder.f47499f.setVisibility(0);
        C26119y.m106942q(this.f47474a, ImageUrlBuilder.m98169l(video.getImgUrl()).m98180k(120).m98171b(), holder.f47496c, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: F */
    public final void m53348F(C13866g holder, Resource resource, ResWeb resWeb) {
        m53350H(resWeb.getResTitle(), holder);
        holder.f47497d.setVisibility(0);
        SourceConfig sourceConfig = resWeb.getSourceConfig();
        String str = "";
        if (sourceConfig != null) {
            if (C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000001")) {
                if (!C26117w.m106865q(sourceConfig.getAuthor())) {
                    str = "" + sourceConfig.getAuthor();
                }
                if (!C26117w.m106865q(sourceConfig.getMagname())) {
                    if (!C26117w.m106865q(str)) {
                        str = str + C3734b.f7400h;
                    }
                    str = str + sourceConfig.getMagname();
                }
            } else if (C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000006")) {
                if (!C26117w.m106865q(sourceConfig.getAuthor())) {
                    str = "" + sourceConfig.getAuthor() + C3734b.f7400h;
                }
                if (!C26117w.m106865q(sourceConfig.getMagname())) {
                    str = str + sourceConfig.getMagname() + ",";
                }
                if (!C26117w.m106865q(sourceConfig.getYear())) {
                    str = str + sourceConfig.getYear();
                }
                if (!C26117w.m106865q(sourceConfig.getIssue())) {
                    str = str + "(" + sourceConfig.getIssue() + ")";
                }
                if (!C26117w.m106865q(sourceConfig.getPage())) {
                    if (!C26117w.m106865q(str)) {
                        str = str + Constants.COLON_SEPARATOR;
                    }
                    str = str + sourceConfig.getPage() + C3734b.f7400h;
                }
            }
        }
        if (!C26117w.m106865q(str)) {
            holder.f47499f.setText(str);
            holder.f47499f.setVisibility(0);
        }
        C26119y.m106942q(this.f47474a, ImageUrlBuilder.m98169l(resWeb.getResLogo()).m98180k(120).m98171b(), holder.f47496c, C8207R.drawable.ic_resource_web_link);
    }

    /* renamed from: G */
    public final void m53349G(C13866g holder, Resource resource, FolderInfo folder) {
        m53350H(folder.getFolderName(), holder);
        holder.f47497d.setVisibility(0);
        if (C26117w.m106852d(resource.getCataid(), "100000014")) {
            C26119y.m106942q(this.f47474a, ImageUrlBuilder.m98169l(folder.getLogopath()).m98180k(120).m98171b(), holder.f47496c, C25727R.drawable.ic_chaoxing_default);
        }
    }

    /* renamed from: H */
    public final void m53350H(String content, C13866g holder) {
        String str = "";
        if (!TextUtils.isEmpty(content)) {
            if (content != null) {
                str = content;
            }
            SpannableString spannableString = new SpannableString(str);
            if (!TextUtils.isEmpty(this.f47481h) && content.contains(this.f47481h)) {
                m53357t(content, this.f47481h, spannableString);
            }
            holder.f47497d.setText(spannableString);
            return;
        }
        holder.f47497d.setText("");
    }

    public Object getItem(int position) {
        if (position == getItemCount() - 1) {
            return this.f47480g.get(position - this.f47476c.size());
        }
        return this.f47476c.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (position == getItemCount() - 1) {
            return ViewType.FOOTER.ordinal();
        }
        if (C26117w.m106852d(this.f47476c.get(position).getCataid(), "100000017")) {
            return ViewType.FOLDER.ordinal();
        }
        return ViewType.RESOURCE.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        int i11;
        NBSActionInstrumentation.setRowTagForList(holder, position);
        int i12 = 0;
        if (holder instanceof C13864e) {
            C13864e c13864e = (C13864e) holder;
            Resource resource = this.f47476c.get(position);
            c13864e.f47492c.setText(C21081a0.m83141a(resource).getFolderName());
            c13864e.f47490a.setOnClickListener(new ViewOnClickListenerC13860a(resource));
            TextView textView = c13864e.f47493d;
            if (resource.getTopsign() == 0) {
                i12 = 8;
            }
            textView.setVisibility(i12);
            return;
        }
        if (holder instanceof C13866g) {
            C13866g c13866g = (C13866g) holder;
            Resource resource2 = this.f47476c.get(position);
            c13866g.f47494a.setOnClickListener(new ViewOnClickListenerC13861b(resource2));
            TextView textView2 = c13866g.f47501h;
            if (resource2.getTopsign() == 0) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            textView2.setVisibility(i11);
            if (m53356s(resource2, AccountManager.m97946E().m97969F())) {
                c13866g.f47500g.setVisibility(8);
            } else {
                c13866g.f47500g.setVisibility(0);
                if (!resource2.isFavoriteStatus()) {
                    c13866g.f47500g.setBackgroundResource(C8207R.drawable.channel_btn_add_save_on);
                    c13866g.f47500g.setOnClickListener(new ViewOnClickListenerC13862c(resource2));
                } else {
                    c13866g.f47500g.setBackgroundResource(C8207R.drawable.channel_btn_add_save_off);
                    c13866g.f47500g.setOnClickListener(new ViewOnClickListenerC13863d(resource2));
                }
            }
            c13866g.f47497d.setVisibility(8);
            c13866g.f47499f.setVisibility(8);
            c13866g.f47498e.setVisibility(8);
            c13866g.f47495b.setVisibility(8);
            Object objM82675A = ResourceClassBridge.m82675A(resource2);
            if (objM82675A instanceof AppInfo) {
                m53358u(c13866g, resource2, (AppInfo) objM82675A);
                return;
            }
            if (objM82675A instanceof RssChannelInfo) {
                m53359v(c13866g, resource2, (RssChannelInfo) objM82675A);
                return;
            }
            if (objM82675A instanceof Clazz) {
                m53360w(c13866g, resource2, (Clazz) objM82675A);
                return;
            }
            if (objM82675A instanceof Course) {
                m53361x(c13866g, resource2, (Course) objM82675A);
                return;
            }
            if (objM82675A instanceof FolderInfo) {
                m53349G(c13866g, resource2, (FolderInfo) objM82675A);
                return;
            }
            if (objM82675A instanceof ResVideo) {
                m53347E(c13866g, resource2, (ResVideo) objM82675A);
                return;
            }
            if (objM82675A instanceof ResWeb) {
                m53348F(c13866g, resource2, (ResWeb) objM82675A);
                return;
            }
            if (objM82675A instanceof Region) {
                m53344B(c13866g, resource2, (Region) objM82675A);
                return;
            }
            if (objM82675A instanceof YunPan) {
                m53351I(c13866g, resource2, (YunPan) objM82675A);
                return;
            } else if (objM82675A instanceof ResTopic) {
                m53346D(c13866g, resource2, (ResTopic) objM82675A);
                return;
            } else {
                if (objM82675A instanceof ResNote) {
                    m53345C(c13866g, resource2, (ResNote) objM82675A);
                    return;
                }
                return;
            }
        }
        if (holder instanceof FooterViewHolder) {
            Object item = getItem(position);
            if (item instanceof ListFooter) {
                ((ListFooter) item).m107024j();
            }
        }
    }

    /* renamed from: s */
    public final boolean m53356s(Resource resource, Account user) {
        JSONObject jSONObjectOptJSONObject;
        if (!resource.getCataid().equals("100000001")) {
            return false;
        }
        try {
            jSONObjectOptJSONObject = new JSONObject(resource.getContent()).optJSONObject("otherConfig");
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        if (jSONObjectOptJSONObject == null) {
            return false;
        }
        if (!user.getPuid().equals(jSONObjectOptJSONObject.optString("authorPuid"))) {
            return false;
        }
        return true;
    }

    /* renamed from: t */
    public final void m53357t(String content, String segWord, SpannableString span) {
        int iIndexOf = content.indexOf(segWord);
        while (iIndexOf != -1) {
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor(WheelView.f45509w));
            int length = segWord.length() + iIndexOf;
            span.setSpan(foregroundColorSpan, iIndexOf, length, 18);
            iIndexOf = content.indexOf(segWord, length);
        }
    }

    /* renamed from: u */
    public final void m53358u(C13866g holder, final Resource resource, AppInfo app) {
        if (!C26117w.m106867s(app.getName())) {
            m53350H(app.getName(), holder);
            holder.f47497d.setVisibility(0);
        }
        if (C26117w.m106852d(app.getCataId(), "100000001")) {
            String author = app.getAuthor();
            if (!C26117w.m106867s(author)) {
                holder.f47499f.setText(author);
                holder.f47499f.setVisibility(0);
            }
            if (C26117w.m106852d(ResourceClassBridge.m82686e(resource.getContent()), AccountManager.m97946E().m97969F().getPuid())) {
                holder.f47498e.setVisibility(0);
            }
        } else if (C26117w.m106852d(app.getCataId(), "100000006")) {
            String unit = app.getUnit();
            if (!C26117w.m106867s(unit)) {
                holder.f47499f.setText(unit);
                holder.f47499f.setVisibility(0);
            }
        }
        C26119y.m106942q(this.f47474a, ImageUrlBuilder.m98169l(app.getLogoUrl()).m98180k(120).m98171b(), holder.f47496c, m53342p(app));
    }

    /* renamed from: v */
    public final void m53359v(C13866g holder, Resource resource, RssChannelInfo channel) {
        m53350H(channel.getChannel(), holder);
        holder.f47497d.setVisibility(0);
        String logoUrl = channel.getLogoUrl();
        if (C26117w.m106865q(logoUrl)) {
            logoUrl = channel.getImgUrl();
        }
        String strM98171b = ImageUrlBuilder.m98169l(logoUrl).m98180k(120).m98171b();
        if (C26117w.m106852d(resource.getCataid(), "100000011")) {
            holder.f47497d.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f47499f.setText(channel.getVideoOwner());
            holder.f47499f.setVisibility(0);
            C26119y.m106942q(this.f47474a, strM98171b, holder.f47496c, C25727R.drawable.ic_chaoxing_default);
            return;
        }
        if (C26117w.m106852d(resource.getCataid(), "100000012")) {
            holder.f47497d.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f47499f.setText("共" + channel.getEpisode() + "集");
            holder.f47499f.setVisibility(0);
            C26119y.m106942q(this.f47474a, strM98171b, holder.f47496c, C8207R.drawable.iv_audio_nomal);
            return;
        }
        C26119y.m106942q(this.f47474a, strM98171b, holder.f47496c, C25727R.drawable.ic_chaoxing_default);
    }
}
