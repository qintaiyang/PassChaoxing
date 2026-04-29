package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.clouddisk.C10355f0;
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
import com.fanzhou.widget.CircleImageView;
import com.fanzhou.widget.ViewSwipeListItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupResourceAdapter extends BaseAdapter {

    /* renamed from: a */
    public EditMode f52680a = EditMode.NONE;

    /* renamed from: b */
    public Context f52681b;

    /* renamed from: c */
    public List<Resource> f52682c;

    /* renamed from: d */
    public LayoutInflater f52683d;

    /* renamed from: e */
    public InterfaceC15115n f52684e;

    /* renamed from: f */
    public InterfaceC15117p f52685f;

    /* renamed from: g */
    public InterfaceC15116o f52686g;

    /* renamed from: h */
    public int f52687h;

    /* renamed from: i */
    public int f52688i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EditMode {
        NONE,
        EDIT,
        MOVE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        RESOURCE,
        FOLDER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceAdapter$a */
    public class ViewOnClickListenerC15102a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f52689a;

        public ViewOnClickListenerC15102a(final Resource val$resource) {
            this.f52689a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceAdapter.this.f52685f.mo58446b(this.f52689a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceAdapter$b */
    public class ViewOnClickListenerC15103b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f52691a;

        public ViewOnClickListenerC15103b(final Resource val$resource) {
            this.f52691a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceAdapter.this.f52685f.mo58447k(this.f52691a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceAdapter$c */
    public class ViewOnClickListenerC15104c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f52693a;

        public ViewOnClickListenerC15104c(final Resource val$resource) {
            this.f52693a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            GroupResourceAdapter.this.f52685f.mo58449m(this.f52693a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceAdapter$d */
    public class C15105d implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f52695a;

        public C15105d(final Resource val$resource) {
            this.f52695a = val$resource;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
            if (checked) {
                GroupResourceAdapter.this.f52686g.mo52404b(checked, this.f52695a);
            } else {
                GroupResourceAdapter.this.f52686g.mo52404b(checked, this.f52695a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceAdapter$e */
    public class ViewOnClickListenerC15106e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f52697a;

        public ViewOnClickListenerC15106e(final Resource val$resource) {
            this.f52697a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceAdapter.this.f52684e.mo52407q(this.f52697a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceAdapter$f */
    public class C15107f implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f52699a;

        public C15107f(final Resource val$resource) {
            this.f52699a = val$resource;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
            if (checked) {
                GroupResourceAdapter.this.f52686g.mo52404b(checked, this.f52699a);
            } else {
                GroupResourceAdapter.this.f52686g.mo52404b(checked, this.f52699a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceAdapter$g */
    public class ViewOnClickListenerC15108g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f52701a;

        public ViewOnClickListenerC15108g(final Resource val$resource) {
            this.f52701a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (CommonUtils.isFastClick(300L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (GroupResourceAdapter.this.f52684e != null) {
                GroupResourceAdapter.this.f52684e.mo52405f(this.f52701a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceAdapter$h */
    public class ViewOnClickListenerC15109h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f52703a;

        public ViewOnClickListenerC15109h(final Resource val$resource) {
            this.f52703a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (CommonUtils.isFastClick(300L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (GroupResourceAdapter.this.f52684e != null) {
                GroupResourceAdapter.this.f52684e.mo52406p(this.f52703a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceAdapter$i */
    public class ViewOnClickListenerC15110i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f52705a;

        public ViewOnClickListenerC15110i(final Resource val$resource) {
            this.f52705a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceAdapter.this.f52685f.mo58446b(this.f52705a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceAdapter$j */
    public class ViewOnClickListenerC15111j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f52707a;

        public ViewOnClickListenerC15111j(final Resource val$resource) {
            this.f52707a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceAdapter.this.f52685f.mo58447k(this.f52707a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceAdapter$k */
    public class ViewOnClickListenerC15112k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f52709a;

        public ViewOnClickListenerC15112k(final Resource val$resource) {
            this.f52709a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupResourceAdapter.this.f52685f.mo58448l(this.f52709a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceAdapter$l */
    public class ViewOnClickListenerC15113l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f52711a;

        public ViewOnClickListenerC15113l(final Resource val$resource) {
            this.f52711a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            GroupResourceAdapter.this.f52685f.mo58449m(this.f52711a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceAdapter$m */
    public static class C15114m {

        /* renamed from: a */
        public LinearLayout f52713a;

        /* renamed from: b */
        public CheckBox f52714b;

        /* renamed from: c */
        public ImageView f52715c;

        /* renamed from: d */
        public TextView f52716d;

        /* renamed from: e */
        public TextView f52717e;

        /* renamed from: f */
        public LinearLayout f52718f;

        /* renamed from: g */
        public TextView f52719g;

        /* renamed from: h */
        public TextView f52720h;

        /* renamed from: i */
        public TextView f52721i;

        /* renamed from: j */
        public TextView f52722j;

        /* renamed from: k */
        public ImageButton f52723k;

        /* renamed from: l */
        public ImageView f52724l;

        /* renamed from: m */
        public TextView f52725m;

        /* renamed from: n */
        public RelativeLayout f52726n;

        /* renamed from: o */
        public View f52727o;

        /* renamed from: p */
        public View f52728p;

        /* renamed from: q */
        public TextView f52729q;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceAdapter$n */
    public interface InterfaceC15115n {
        /* renamed from: f */
        void mo52405f(Resource resource);

        /* renamed from: p */
        void mo52406p(Resource resource);

        /* renamed from: q */
        void mo52407q(Resource resource);

        /* renamed from: r */
        boolean mo52408r(Resource resource);

        /* renamed from: s */
        boolean mo52409s(Resource resource);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceAdapter$o */
    public interface InterfaceC15116o {
        /* renamed from: a */
        boolean mo52403a(Resource resource);

        /* renamed from: b */
        void mo52404b(boolean selected, Resource resource);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceAdapter$p */
    public interface InterfaceC15117p {
        /* renamed from: a */
        boolean mo58445a(Resource resource);

        /* renamed from: b */
        void mo58446b(Resource resource);

        /* renamed from: k */
        void mo58447k(Resource resource);

        /* renamed from: l */
        void mo58448l(Resource resource);

        /* renamed from: m */
        void mo58449m(Resource resource);

        /* renamed from: n */
        boolean mo58450n(Resource resource);

        /* renamed from: o */
        boolean mo58451o(Resource resource);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupResourceAdapter$q */
    public static class C15118q {

        /* renamed from: a */
        public ImageView f52730a;

        /* renamed from: b */
        public LinearLayout f52731b;

        /* renamed from: c */
        public CheckBox f52732c;

        /* renamed from: d */
        public CircleImageView f52733d;

        /* renamed from: e */
        public TextView f52734e;

        /* renamed from: f */
        public TextView f52735f;

        /* renamed from: g */
        public TextView f52736g;

        /* renamed from: h */
        public LinearLayout f52737h;

        /* renamed from: i */
        public TextView f52738i;

        /* renamed from: j */
        public TextView f52739j;

        /* renamed from: k */
        public TextView f52740k;

        /* renamed from: l */
        public ImageButton f52741l;

        /* renamed from: m */
        public ImageView f52742m;

        /* renamed from: n */
        public View f52743n;

        /* renamed from: o */
        public View f52744o;

        /* renamed from: p */
        public TextView f52745p;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: p */
    public final void m58478p(C15114m holder) {
        holder.f52718f.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f52718f.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f52713a.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        holder.f52713a.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: y */
    public final void m58487y(C15118q holder) {
        holder.f52737h.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f52737h.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f52731b.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        holder.f52731b.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: A */
    public final void m58459A(C15118q holder, Resource resource, ResVideo video) {
        holder.f52734e.setText(video.getTitle());
        holder.f52734e.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
        holder.f52734e.setVisibility(0);
        holder.f52736g.setText(video.getCreator());
        holder.f52736g.setVisibility(0);
        C26119y.m106942q(this.f52681b, ImageUrlBuilder.m98169l(video.getImgUrl()).m98180k(120).m98171b(), holder.f52733d, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: B */
    public final void m58460B(C15118q holder, Resource resource, ResWeb resWeb) {
        holder.f52734e.setText(resWeb.getResTitle());
        holder.f52734e.setVisibility(0);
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
            holder.f52736g.setText(str);
            holder.f52736g.setVisibility(0);
        }
        C26119y.m106942q(this.f52681b, ImageUrlBuilder.m98169l(resWeb.getResLogo()).m98180k(120).m98171b(), holder.f52733d, C8207R.drawable.ic_resource_web_link);
    }

    /* renamed from: C */
    public final void m58461C(View convertView, C15118q holder, final Resource resource) {
        if (this.f52685f == null) {
            holder.f52739j.setVisibility(8);
            holder.f52738i.setVisibility(8);
            holder.f52740k.setVisibility(8);
            m58463E(convertView, false);
            m58487y(holder);
            return;
        }
        if (resource.getTopsign() == 0) {
            holder.f52740k.setText(C8207R.string.common_stick);
        } else {
            holder.f52740k.setText(C8207R.string.common_cancel_stick);
        }
        holder.f52740k.setBackgroundResource(C8207R.color.color_commen_edit);
        holder.f52740k.setOnClickListener(new ViewOnClickListenerC15102a(resource));
        holder.f52740k.setVisibility(0);
        if (this.f52685f.mo58445a(resource) || this.f52685f.mo58450n(resource)) {
            if (this.f52685f.mo58445a(resource)) {
                holder.f52739j.setText(C8207R.string.move_resource);
                holder.f52739j.setBackgroundResource(C8207R.color.color_commen_move);
                holder.f52739j.setOnClickListener(new ViewOnClickListenerC15103b(resource));
                holder.f52739j.setVisibility(0);
            } else {
                holder.f52739j.setVisibility(8);
            }
            if (this.f52685f.mo58450n(resource)) {
                holder.f52738i.setText(this.f52681b.getString(C8207R.string.grouplist_Delete));
                holder.f52738i.setBackgroundResource(C8207R.color.color_commen_del);
                holder.f52738i.setOnClickListener(new ViewOnClickListenerC15104c(resource));
                holder.f52738i.setVisibility(0);
            } else {
                holder.f52738i.setVisibility(8);
            }
            m58463E(convertView, true);
        } else {
            holder.f52739j.setVisibility(8);
            holder.f52738i.setVisibility(8);
            m58463E(convertView, false);
        }
        m58487y(holder);
    }

    /* renamed from: D */
    public final void m58462D(C15118q holder, final Resource resource) {
        holder.f52732c.setOnCheckedChangeListener(null);
        EditMode editMode = this.f52680a;
        EditMode editMode2 = EditMode.EDIT;
        if (editMode.equals(editMode2)) {
            holder.f52732c.setChecked(this.f52686g.mo52403a(resource));
            holder.f52732c.setOnCheckedChangeListener(new C15107f(resource));
            holder.f52732c.setVisibility(0);
            holder.f52743n.setVisibility(0);
            holder.f52744o.setVisibility(8);
        } else {
            holder.f52732c.setVisibility(8);
            holder.f52743n.setVisibility(8);
            holder.f52744o.setVisibility(0);
        }
        holder.f52734e.setVisibility(8);
        holder.f52736g.setVisibility(8);
        holder.f52735f.setVisibility(8);
        holder.f52741l.setVisibility(8);
        Object objM82675A = ResourceClassBridge.m82675A(resource);
        if (objM82675A instanceof AppInfo) {
            m58472j(holder, resource, (AppInfo) objM82675A);
        } else if (objM82675A instanceof RssChannelInfo) {
            m58473k(holder, resource, (RssChannelInfo) objM82675A);
        } else if (objM82675A instanceof Clazz) {
            m58474l(holder, resource, (Clazz) objM82675A);
        } else if (objM82675A instanceof Course) {
            m58475m(holder, resource, (Course) objM82675A);
        } else if (objM82675A instanceof FolderInfo) {
            m58464F(holder, resource, (FolderInfo) objM82675A);
        } else if (objM82675A instanceof ResVideo) {
            m58459A(holder, resource, (ResVideo) objM82675A);
        } else if (objM82675A instanceof ResWeb) {
            m58460B(holder, resource, (ResWeb) objM82675A);
        } else if (objM82675A instanceof Region) {
            m58485w(holder, resource, (Region) objM82675A);
        } else if (objM82675A instanceof YunPan) {
            m58465G(holder, resource, (YunPan) objM82675A);
        } else if (objM82675A instanceof ResTopic) {
            m58488z(holder, resource, (ResTopic) objM82675A);
        } else if (objM82675A instanceof ResNote) {
            m58486x(holder, resource, (ResNote) objM82675A);
        }
        holder.f52745p.setVisibility(resource.getTopsign() == 0 ? 8 : 0);
        if (!this.f52680a.equals(EditMode.NONE) || m58470h(resource, AccountManager.m97946E().m97969F())) {
            holder.f52741l.setVisibility(8);
        } else {
            if (resource.isFavoriteStatus()) {
                holder.f52741l.setBackgroundResource(C8207R.drawable.channel_btn_add_save_off);
                holder.f52741l.setOnClickListener(new ViewOnClickListenerC15109h(resource));
            } else {
                holder.f52741l.setBackgroundResource(C8207R.drawable.channel_btn_add_save_on);
                holder.f52741l.setOnClickListener(new ViewOnClickListenerC15108g(resource));
            }
            holder.f52741l.setVisibility(0);
        }
        if (this.f52680a.equals(editMode2)) {
            holder.f52742m.setVisibility(0);
        } else if (this.f52680a.equals(EditMode.MOVE)) {
            holder.f52742m.setVisibility(8);
        } else {
            holder.f52742m.setVisibility(8);
        }
    }

    /* renamed from: E */
    public final void m58463E(View view, boolean b11) {
        if (ViewSwipeListItem.class.isInstance(view)) {
            ((ViewSwipeListItem) view).setSlideable(b11);
        }
    }

    /* renamed from: F */
    public final void m58464F(C15118q holder, Resource resource, FolderInfo folder) {
        holder.f52734e.setText(folder.getFolderName());
        holder.f52734e.setVisibility(0);
        if (C26117w.m106852d(resource.getCataid(), "100000014")) {
            C26119y.m106942q(this.f52681b, ImageUrlBuilder.m98169l(folder.getLogopath()).m98180k(120).m98171b(), holder.f52733d, C25727R.drawable.ic_chaoxing_default);
        }
    }

    /* renamed from: G */
    public final void m58465G(C15118q holder, Resource resource, YunPan yunPan) {
        int iM39444F = C10355f0.m39444F(this.f52681b, yunPan);
        String thumbnail = yunPan.getThumbnail();
        String strM39434A = "";
        if ((C10355f0.m39467Z(yunPan) || C10355f0.m39515x0(yunPan)) && !C26117w.m106865q(thumbnail)) {
            strM39434A = C10355f0.m39434A(thumbnail, 100, 100, 50);
        }
        C26119y.m106942q(this.f52681b, strM39434A, holder.f52733d, iM39444F);
        if (C10355f0.m39515x0(yunPan)) {
            holder.f52730a.setVisibility(0);
        } else {
            holder.f52730a.setVisibility(8);
        }
        holder.f52734e.setText(yunPan.getName());
        holder.f52734e.setVisibility(0);
    }

    /* renamed from: e */
    public final View m58467e(int position, View convertView) {
        C15114m c15114m;
        if (convertView == null) {
            convertView = this.f52683d.inflate(C8207R.layout.item_group_sub_resource_folder, (ViewGroup) null);
            c15114m = new C15114m();
            c15114m.f52713a = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            c15114m.f52714b = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            c15114m.f52715c = (ImageView) convertView.findViewById(C8207R.id.iv_icon);
            c15114m.f52716d = (TextView) convertView.findViewById(C8207R.id.tv_name);
            c15114m.f52718f = (LinearLayout) convertView.findViewById(C8207R.id.ll_options);
            c15114m.f52721i = (TextView) convertView.findViewById(C8207R.id.tv_option);
            c15114m.f52722j = (TextView) convertView.findViewById(C8207R.id.tv_option1);
            c15114m.f52720h = (TextView) convertView.findViewById(C8207R.id.tv_option2);
            c15114m.f52719g = (TextView) convertView.findViewById(C8207R.id.tv_option3);
            c15114m.f52723k = (ImageButton) convertView.findViewById(C8207R.id.btn_subscribe);
            c15114m.f52724l = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
            c15114m.f52725m = (TextView) convertView.findViewById(C8207R.id.tv_enter);
            c15114m.f52726n = (RelativeLayout) convertView.findViewById(C8207R.id.icon);
            c15114m.f52727o = convertView.findViewById(C8207R.id.cb_devider);
            c15114m.f52728p = convertView.findViewById(C8207R.id.devider);
            c15114m.f52729q = (TextView) convertView.findViewById(C8207R.id.tv_tag_top_sign);
            c15114m.f52717e = (TextView) convertView.findViewById(C8207R.id.ic_right_arrow);
            convertView.setTag(c15114m);
        } else {
            c15114m = (C15114m) convertView.getTag();
        }
        Resource item = getItem(position);
        m58479q(c15114m, item);
        m58477o(convertView, c15114m, item);
        return convertView;
    }

    @Override // android.widget.Adapter
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Resource getItem(int position) {
        return this.f52682c.get(position);
    }

    /* renamed from: g */
    public final View m58469g(int position, View convertView) {
        C15118q c15118q;
        if (convertView == null) {
            convertView = this.f52683d.inflate(C8207R.layout.item_group_resource, (ViewGroup) null);
            c15118q = new C15118q();
            c15118q.f52731b = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            c15118q.f52732c = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            c15118q.f52733d = (CircleImageView) convertView.findViewById(C8207R.id.iv_icon);
            c15118q.f52734e = (TextView) convertView.findViewById(C8207R.id.tv_title);
            c15118q.f52735f = (TextView) convertView.findViewById(C8207R.id.tv_tag);
            c15118q.f52736g = (TextView) convertView.findViewById(C8207R.id.tv_content);
            c15118q.f52737h = (LinearLayout) convertView.findViewById(C8207R.id.ll_options);
            c15118q.f52739j = (TextView) convertView.findViewById(C8207R.id.tv_option);
            c15118q.f52740k = (TextView) convertView.findViewById(C8207R.id.tv_option1);
            c15118q.f52738i = (TextView) convertView.findViewById(C8207R.id.tv_option2);
            c15118q.f52741l = (ImageButton) convertView.findViewById(C8207R.id.btn_subscribe);
            c15118q.f52742m = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
            c15118q.f52743n = convertView.findViewById(C8207R.id.cb_devider);
            c15118q.f52744o = convertView.findViewById(C8207R.id.devider);
            c15118q.f52730a = (ImageView) convertView.findViewById(C8207R.id.iv_play);
            c15118q.f52745p = (TextView) convertView.findViewById(C8207R.id.tv_tag_top_sign);
            convertView.setTag(c15118q);
        } else {
            c15118q = (C15118q) convertView.getTag();
        }
        Resource item = getItem(position);
        m58462D(c15118q, item);
        m58461C(convertView, c15118q, item);
        return convertView;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f52682c.size();
    }

    /* renamed from: l */
    public final void m58474l(C15118q holder, Resource resource, Clazz clazz) {
        holder.f52734e.setText(clazz.course.name);
        holder.f52734e.setVisibility(0);
        String str = clazz.course.teacherfactor;
        if (!C26117w.m106867s(str)) {
            holder.f52736g.setText(str);
            holder.f52736g.setVisibility(0);
        }
        C26119y.m106942q(this.f52681b, ImageUrlBuilder.m98169l(clazz.course.imageurl).m98180k(120).m98171b(), holder.f52733d, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: m */
    public final void m58475m(C15118q holder, Resource resource, Course course) {
        holder.f52734e.setText(course.name);
        holder.f52734e.setVisibility(0);
        holder.f52736g.setText(course.teacherfactor);
        holder.f52736g.setVisibility(0);
        if (C26117w.m106852d(course.createrid, AccountManager.m97946E().m97969F().getPuid())) {
            holder.f52735f.setVisibility(0);
        }
        C26119y.m106942q(this.f52681b, ImageUrlBuilder.m98169l(course.imageurl).m98180k(120).m98171b(), holder.f52733d, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: n */
    public void m58476n(EditMode editMode) {
        this.f52680a = editMode;
    }

    /* renamed from: o */
    public final void m58477o(View convertView, C15114m holder, final Resource resource) {
        if (this.f52685f == null) {
            holder.f52721i.setVisibility(8);
            holder.f52722j.setVisibility(8);
            holder.f52720h.setVisibility(8);
            holder.f52719g.setVisibility(8);
            m58463E(convertView, false);
            m58478p(holder);
            return;
        }
        if (resource.getTopsign() == 0) {
            holder.f52722j.setText(C8207R.string.common_stick);
        } else {
            holder.f52722j.setText(C8207R.string.common_cancel_stick);
        }
        holder.f52722j.setBackgroundResource(C8207R.color.color_commen_edit);
        holder.f52722j.setOnClickListener(new ViewOnClickListenerC15110i(resource));
        holder.f52722j.setVisibility(0);
        if (this.f52685f.mo58445a(resource) || this.f52685f.mo58451o(resource) || this.f52685f.mo58450n(resource)) {
            if (this.f52685f.mo58445a(resource)) {
                holder.f52721i.setText(C8207R.string.move_resource);
                holder.f52721i.setBackgroundResource(C8207R.color.color_commen_move);
                holder.f52721i.setOnClickListener(new ViewOnClickListenerC15111j(resource));
                holder.f52721i.setVisibility(0);
            } else {
                holder.f52721i.setVisibility(8);
            }
            if (this.f52685f.mo58451o(resource)) {
                holder.f52720h.setText(C8207R.string.common_rename);
                holder.f52720h.setBackgroundResource(C8207R.color.color_commen_stick);
                holder.f52720h.setOnClickListener(new ViewOnClickListenerC15112k(resource));
                holder.f52720h.setVisibility(0);
            } else {
                holder.f52720h.setVisibility(8);
            }
            if (this.f52685f.mo58450n(resource)) {
                holder.f52719g.setText(this.f52681b.getString(C8207R.string.grouplist_Delete));
                holder.f52719g.setBackgroundResource(C8207R.color.color_commen_del);
                holder.f52719g.setOnClickListener(new ViewOnClickListenerC15113l(resource));
                holder.f52719g.setVisibility(0);
            } else {
                holder.f52719g.setVisibility(8);
            }
            m58463E(convertView, true);
        } else {
            holder.f52721i.setVisibility(8);
            holder.f52720h.setVisibility(8);
            holder.f52719g.setVisibility(8);
            m58463E(convertView, false);
        }
        m58478p(holder);
    }

    /* renamed from: r */
    public void m58480r(int fromType) {
        this.f52688i = fromType;
    }

    /* renamed from: s */
    public void m58481s(int isShowFavorite) {
        this.f52687h = isShowFavorite;
    }

    /* renamed from: t */
    public void m58482t(InterfaceC15115n onItemOptionListener) {
        this.f52684e = onItemOptionListener;
    }

    /* renamed from: u */
    public void m58483u(InterfaceC15116o onItemSelectedListener) {
        this.f52686g = onItemSelectedListener;
    }

    /* renamed from: v */
    public void m58484v(InterfaceC15117p onOptionsClickedListener) {
        this.f52685f = onOptionsClickedListener;
    }

    /* renamed from: w */
    public final void m58485w(C15118q holder, Resource resource, Region region) {
        C26119y.m106942q(this.f52681b, ImageUrlBuilder.m98169l(region.getAppLogo()).m98180k(120).m98171b(), holder.f52733d, C25727R.drawable.ic_chaoxing_default);
        holder.f52734e.setVisibility(0);
        holder.f52734e.setText(region.getName());
        if (C26117w.m106852d(region.getCreatorId(), AccountManager.m97946E().m97969F().getPuid())) {
            holder.f52735f.setVisibility(0);
        }
    }

    /* renamed from: x */
    public final void m58486x(C15118q holder, Resource resource, ResNote resNote) {
        holder.f52733d.setImageResource(C8207R.drawable.ic_resource_note_40dp);
        holder.f52734e.setText(resNote.getTitle());
        holder.f52734e.setVisibility(0);
    }

    /* renamed from: z */
    public final void m58488z(C15118q holder, Resource resource, ResTopic resTopic) {
        holder.f52733d.setImageResource(C25727R.drawable.ic_resource_topic_40dp);
        holder.f52734e.setText(resTopic.getTitle());
        holder.f52734e.setVisibility(0);
    }

    public GroupResourceAdapter(Context context, List<Resource> resourceList) {
        this.f52681b = context;
        this.f52682c = resourceList;
        this.f52683d = LayoutInflater.from(context);
    }

    /* renamed from: d */
    public final int m58466d(AppInfo app) {
        if (C26117w.m106852d(app.getAppId(), "tushu")) {
            return C8207R.drawable.home_icon_bookshelf;
        }
        if (C26117w.m106852d(app.getAppId(), this.f52681b.getString(C8207R.string.site_id_res_book_mark))) {
            return C8207R.drawable.ic_resource_bookmark;
        }
        if (C26117w.m106852d(app.getAppId(), this.f52681b.getString(C8207R.string.site_id_res_course))) {
            return C8207R.drawable.ic_resource_course;
        }
        if (C26117w.m106852d(app.getAppId(), this.f52681b.getString(C8207R.string.site_id_res_cloud))) {
            return C8207R.drawable.ic_resource_cloud;
        }
        if (C26117w.m106852d(app.getAppId(), this.f52681b.getString(C8207R.string.site_id_res_down))) {
            return C8207R.drawable.img_downloadcenter;
        }
        if (!C26117w.m106852d(app.getCataId(), "0") && !C26117w.m106852d(app.getCataId(), "100000009") && !C26117w.m106852d(app.getCataId(), "100000003")) {
            return -1;
        }
        return C8207R.drawable.home_icon_default;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        if (C26117w.m106852d(getItem(position).getCataid(), "100000017")) {
            return ItemType.FOLDER.ordinal();
        }
        return ItemType.RESOURCE.ordinal();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (getItemViewType(position) == ItemType.FOLDER.ordinal()) {
            return m58467e(position, convertView);
        }
        return m58469g(position, convertView);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ItemType.values().length;
    }

    /* renamed from: h */
    public final boolean m58470h(Resource resource, Account user) {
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

    /* renamed from: i */
    public void m58471i(View parent, int position) {
        if (getItemViewType(position) == ItemType.FOLDER.ordinal()) {
            ((CheckBox) parent.findViewById(C8207R.id.cb_selector)).setChecked(!r3.isChecked());
        } else if (getItemViewType(position) == ItemType.RESOURCE.ordinal()) {
            ((CheckBox) parent.findViewById(C8207R.id.cb_selector)).setChecked(!r3.isChecked());
        }
    }

    /* renamed from: j */
    public final void m58472j(C15118q holder, final Resource resource, AppInfo app) {
        if (!C26117w.m106867s(app.getName())) {
            holder.f52734e.setText(app.getName());
            holder.f52734e.setVisibility(0);
        }
        if (C26117w.m106852d(app.getCataId(), "100000001")) {
            String author = app.getAuthor();
            if (!C26117w.m106867s(author)) {
                holder.f52736g.setText(author);
                holder.f52736g.setVisibility(0);
            }
            if (C26117w.m106852d(ResourceClassBridge.m82686e(resource.getContent()), AccountManager.m97946E().m97969F().getPuid())) {
                holder.f52735f.setVisibility(0);
            }
        } else if (C26117w.m106852d(app.getCataId(), "100000006")) {
            String unit = app.getUnit();
            if (!C26117w.m106867s(unit)) {
                holder.f52736g.setText(unit);
                holder.f52736g.setVisibility(0);
            }
        }
        C26119y.m106942q(this.f52681b, ImageUrlBuilder.m98169l(app.getLogoUrl()).m98180k(120).m98171b(), holder.f52733d, m58466d(app));
    }

    /* renamed from: k */
    public final void m58473k(C15118q holder, Resource resource, RssChannelInfo channel) {
        holder.f52734e.setText(channel.getChannel());
        holder.f52734e.setVisibility(0);
        String logoUrl = channel.getLogoUrl();
        if (C26117w.m106865q(logoUrl)) {
            logoUrl = channel.getImgUrl();
        }
        String strM98171b = ImageUrlBuilder.m98169l(logoUrl).m98180k(120).m98171b();
        if (C26117w.m106852d(resource.getCataid(), "100000011")) {
            holder.f52734e.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f52736g.setText(channel.getVideoOwner());
            holder.f52736g.setVisibility(0);
            C26119y.m106942q(this.f52681b, strM98171b, holder.f52733d, C25727R.drawable.ic_chaoxing_default);
            return;
        }
        if (C26117w.m106852d(resource.getCataid(), "100000012")) {
            holder.f52734e.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f52736g.setText("共" + channel.getEpisode() + "集");
            holder.f52736g.setVisibility(0);
            C26119y.m106942q(this.f52681b, strM98171b, holder.f52733d, C8207R.drawable.iv_audio_nomal);
            return;
        }
        C26119y.m106942q(this.f52681b, strM98171b, holder.f52733d, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: q */
    public final void m58479q(C15114m holder, final Resource resource) {
        int i11;
        FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(resource);
        holder.f52714b.setOnCheckedChangeListener(null);
        holder.f52714b.setOnCheckedChangeListener(null);
        EditMode editMode = this.f52680a;
        EditMode editMode2 = EditMode.EDIT;
        if (editMode.equals(editMode2)) {
            holder.f52714b.setChecked(this.f52686g.mo52403a(resource));
            holder.f52714b.setOnCheckedChangeListener(new C15105d(resource));
            holder.f52714b.setVisibility(0);
            holder.f52727o.setVisibility(0);
            holder.f52728p.setVisibility(8);
            holder.f52717e.setVisibility(8);
            if (folderInfoM82692k.getCfid() == -1) {
                holder.f52714b.setVisibility(4);
                holder.f52714b.setOnCheckedChangeListener(null);
            }
        } else {
            holder.f52714b.setVisibility(8);
            holder.f52727o.setVisibility(8);
            holder.f52728p.setVisibility(0);
            holder.f52717e.setVisibility(0);
            if (folderInfoM82692k.getCfid() == -1) {
                holder.f52726n.setVisibility(8);
            } else {
                holder.f52726n.setVisibility(0);
            }
        }
        TextView textView = holder.f52729q;
        if (resource.getTopsign() == 0) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        textView.setVisibility(i11);
        holder.f52716d.setText(folderInfoM82692k.getFolderName());
        if (this.f52680a.equals(editMode2)) {
            holder.f52717e.setVisibility(8);
            holder.f52724l.setVisibility(0);
            holder.f52725m.setVisibility(8);
            if (folderInfoM82692k.getCfid() == -1) {
                holder.f52726n.setVisibility(8);
                return;
            } else {
                holder.f52726n.setVisibility(0);
                return;
            }
        }
        if (this.f52680a.equals(EditMode.MOVE)) {
            holder.f52717e.setVisibility(8);
            holder.f52724l.setVisibility(8);
            holder.f52729q.setVisibility(8);
            holder.f52725m.setOnClickListener(new ViewOnClickListenerC15106e(resource));
            if (this.f52684e.mo52409s(resource)) {
                holder.f52716d.setTextColor(Color.parseColor("#333333"));
            } else {
                holder.f52716d.setTextColor(Color.parseColor("#999999"));
            }
            if (this.f52684e.mo52408r(resource)) {
                holder.f52725m.setVisibility(0);
                return;
            } else {
                holder.f52725m.setVisibility(8);
                return;
            }
        }
        holder.f52724l.setVisibility(8);
        holder.f52725m.setVisibility(8);
    }
}
