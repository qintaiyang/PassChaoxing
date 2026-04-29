package com.chaoxing.mobile.clouddisk.p219ui;

import ae.C0133a;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.ExcellentCourse;
import com.chaoxing.library.util.TimeFormatter;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.ResLive;
import com.chaoxing.mobile.resource.ResMicroCourse;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResNotice;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.ResVideo;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: r */
    public static final int f35953r = 0;

    /* renamed from: s */
    public static final int f35954s = 1;

    /* renamed from: t */
    public static final int f35955t = 0;

    /* renamed from: u */
    public static final int f35956u = 1;

    /* renamed from: v */
    public static final int f35957v = 0;

    /* renamed from: w */
    public static final int f35958w = 1;

    /* renamed from: x */
    public static final int f35959x = 2;

    /* renamed from: a */
    public Context f35960a;

    /* renamed from: b */
    public LayoutInflater f35961b;

    /* renamed from: c */
    public List<CloudDiskFile1> f35962c;

    /* renamed from: d */
    public int f35963d;

    /* renamed from: e */
    public InterfaceC10676h f35964e;

    /* renamed from: f */
    public int f35965f;

    /* renamed from: g */
    public String f35966g;

    /* renamed from: k */
    public int f35970k;

    /* renamed from: m */
    public CloudDiskFile1 f35972m;

    /* renamed from: n */
    public int f35973n;

    /* renamed from: o */
    public boolean f35974o;

    /* renamed from: h */
    public List<String> f35967h = new ArrayList();

    /* renamed from: i */
    public List<String> f35968i = new ArrayList();

    /* renamed from: j */
    public Map<String, Object> f35969j = new HashMap();

    /* renamed from: l */
    public boolean f35971l = false;

    /* renamed from: p */
    public int f35975p = 0;

    /* renamed from: q */
    public boolean f35976q = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudListAdapter$a */
    public class C10669a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35977a;

        public C10669a(final CloudDiskFile1 val$item) {
            this.f35977a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CloudListAdapter.this.f35964e.mo39984b(isChecked, this.f35977a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudListAdapter$b */
    public class C10670b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35979a;

        public C10670b(final CloudDiskFile1 val$item) {
            this.f35979a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CloudListAdapter.this.f35964e.mo39984b(isChecked, this.f35979a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudListAdapter$c */
    public class ViewOnClickListenerC10671c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35981a;

        public ViewOnClickListenerC10671c(final CloudDiskFile1 val$item) {
            this.f35981a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CloudListAdapter.this.f35964e != null) {
                CloudListAdapter.this.f35964e.mo39985c(this.f35981a.getParentFolder());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudListAdapter$d */
    public class C10672d implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f35983a;

        public C10672d(final CloudDiskFile1 val$item) {
            this.f35983a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CloudListAdapter.this.f35964e.mo39984b(isChecked, this.f35983a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudListAdapter$e */
    public class C10673e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f35985a;

        /* renamed from: b */
        public ImageView f35986b;

        /* renamed from: c */
        public View f35987c;

        /* renamed from: d */
        public TextView f35988d;

        /* renamed from: e */
        public CheckBox f35989e;

        /* renamed from: f */
        public TextView f35990f;

        /* renamed from: g */
        public TextView f35991g;

        /* renamed from: h */
        public TextView f35992h;

        /* renamed from: i */
        public TextView f35993i;

        public C10673e(View itemView) {
            super(itemView);
            this.f35987c = itemView;
            this.f35985a = (RoundedImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f35986b = (ImageView) this.f35987c.findViewById(C8207R.id.iv_play);
            this.f35988d = (TextView) this.f35987c.findViewById(C8207R.id.tv_name);
            this.f35989e = (CheckBox) this.f35987c.findViewById(C8207R.id.cb_selector);
            this.f35990f = (TextView) this.f35987c.findViewById(C8207R.id.tv_size);
            this.f35991g = (TextView) this.f35987c.findViewById(C8207R.id.tv_duration);
            this.f35992h = (TextView) this.f35987c.findViewById(C8207R.id.tv_folder);
            this.f35993i = (TextView) this.f35987c.findViewById(C8207R.id.tv_tag_top_sign);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudListAdapter$f */
    public class C10674f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f35995a;

        /* renamed from: b */
        public ImageView f35996b;

        /* renamed from: c */
        public TextView f35997c;

        /* renamed from: d */
        public TextView f35998d;

        /* renamed from: e */
        public CheckBox f35999e;

        /* renamed from: f */
        public TextView f36000f;

        /* renamed from: g */
        public TextView f36001g;

        /* renamed from: h */
        public View f36002h;

        /* renamed from: i */
        public View f36003i;

        public C10674f(View itemView) {
            super(itemView);
            this.f35995a = itemView;
            this.f35996b = (ImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f35997c = (TextView) this.f35995a.findViewById(C8207R.id.tv_name);
            this.f35998d = (TextView) this.f35995a.findViewById(C8207R.id.tv_count);
            this.f35999e = (CheckBox) this.f35995a.findViewById(C8207R.id.cb_selector);
            this.f36000f = (TextView) this.f35995a.findViewById(C8207R.id.tv_subtitle);
            this.f36001g = (TextView) this.f35995a.findViewById(C8207R.id.tv_tag_top_sign);
            this.f36002h = this.f35995a.findViewById(C8207R.id.divier1);
            this.f36003i = this.f35995a.findViewById(C8207R.id.divier2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudListAdapter$g */
    public class C10675g extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f36005a;

        /* renamed from: b */
        public RoundedImageView f36006b;

        /* renamed from: c */
        public TextView f36007c;

        /* renamed from: d */
        public TextView f36008d;

        /* renamed from: e */
        public RoundedImageView f36009e;

        public C10675g(View itemView) {
            super(itemView);
            this.f36009e = (RoundedImageView) itemView.findViewById(C8207R.id.logo);
            this.f36005a = (RoundedImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f36006b = (RoundedImageView) itemView.findViewById(C8207R.id.iv_preview);
            this.f36007c = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f36008d = (TextView) itemView.findViewById(C8207R.id.tv_tag_top_sign);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudListAdapter$h */
    public interface InterfaceC10676h {
        /* renamed from: a */
        boolean mo39983a(CloudDiskFile1 item);

        /* renamed from: b */
        void mo39984b(boolean select, CloudDiskFile1 item);

        /* renamed from: c */
        void mo39985c(CloudDiskFile1 item);
    }

    /* renamed from: W */
    public final void m40701W(C10675g holder, Resource resource, ExcellentCourse course) {
        m40721p(holder, -1, course.getImageurl());
    }

    /* renamed from: X */
    public final void m40702X(C10675g holder, Resource resource, ResMicroCourse microCourse) {
        m40721p(holder, -1, microCourse.getCover());
    }

    /* renamed from: Z */
    public final void m40704Z(C10675g holder, Resource resource, ResNotice resNotice) {
        m40721p(holder, -1, resNotice.getLogo());
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudListAdapter$i */
    public static class C10677i extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f36011a;

        /* renamed from: b */
        public RoundedImageView f36012b;

        /* renamed from: c */
        public TextView f36013c;

        /* renamed from: d */
        public View f36014d;

        /* renamed from: e */
        public TextView f36015e;

        /* renamed from: f */
        public TextView f36016f;

        /* renamed from: g */
        public TextView f36017g;

        /* renamed from: h */
        public View f36018h;

        /* renamed from: i */
        public View f36019i;

        /* renamed from: j */
        public TextView f36020j;

        /* renamed from: k */
        public TextView f36021k;

        /* renamed from: l */
        public CheckBox f36022l;

        public C10677i(View itemView) {
            super(itemView);
            this.f36011a = itemView;
            this.f36012b = (RoundedImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f36013c = (TextView) this.f36011a.findViewById(C8207R.id.tv_title);
            this.f36014d = this.f36011a.findViewById(C8207R.id.tags);
            this.f36015e = (TextView) this.f36011a.findViewById(C8207R.id.tv_tag_self);
            this.f36016f = (TextView) this.f36011a.findViewById(C8207R.id.tv_tag_top_sign);
            this.f36017g = (TextView) this.f36011a.findViewById(C8207R.id.tv_content);
            this.f36018h = this.f36011a.findViewById(C8207R.id.rl_content);
            this.f36019i = this.f36011a.findViewById(C8207R.id.side_content);
            this.f36020j = (TextView) this.f36011a.findViewById(C8207R.id.tv_related);
            this.f36021k = (TextView) this.f36011a.findViewById(C8207R.id.tv_folder);
            this.f36022l = (CheckBox) this.f36011a.findViewById(C8207R.id.cb_selector);
        }
    }

    /* renamed from: x */
    private SpannableString m40671x(String text, String lightText, SpannableString span) {
        if (text == null) {
            text = "";
        }
        if (!C26117w.m106865q(lightText)) {
            ArrayList<Integer> arrayList = new ArrayList();
            m40673z(text, lightText, 0, arrayList);
            for (Integer num : arrayList) {
                span.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), num.intValue(), num.intValue() + lightText.length(), 33);
            }
        }
        return span;
    }

    /* renamed from: y */
    private void m40672y(ImageView ivIcon, int iconID) {
        ComponentCallbacks2C5403c.m17354E(this.f35960a).mo17512p(Integer.valueOf(iconID)).m17547m1(ivIcon);
    }

    /* renamed from: z */
    private static List<Integer> m40673z(String text, String key, int fromIndex, List<Integer> result) {
        String upperCase = key.replaceAll(" ", "").toUpperCase();
        String upperCase2 = text.toUpperCase();
        int iIndexOf = upperCase2.indexOf(upperCase, fromIndex);
        if (iIndexOf >= 0) {
            result.add(Integer.valueOf(iIndexOf));
        }
        return (iIndexOf < 0 || iIndexOf == text.length() + (-1)) ? result : m40673z(upperCase2, upperCase, iIndexOf + 1, result);
    }

    /* renamed from: A */
    public void m40674A(int actionMode) {
        this.f35975p = actionMode;
    }

    /* renamed from: A0 */
    public void m40675A0(List<String> supportList) {
        this.f35967h = supportList;
    }

    /* renamed from: B0 */
    public final void m40677B0(C10673e holder, CloudDiskFile1 item) {
        int iM39442E = C10355f0.m39442E(this.f35960a, item);
        String thumbnail = item.getThumbnail();
        String strM39434A = "";
        if ((C10355f0.m39466Y(item) || C10355f0.m39513w0(item)) && !C26117w.m106865q(thumbnail)) {
            strM39434A = C10355f0.m39434A(thumbnail, 100, 100, 50);
        }
        if (C10355f0.m39513w0(item)) {
            holder.f35986b.setVisibility(0);
        } else {
            holder.f35986b.setVisibility(8);
        }
        C26119y.m106944r(this.f35960a, strM39434A, holder.f35985a, iM39442E, iM39442E);
    }

    /* renamed from: C */
    public void m40678C(List<String> cataidSupportList) {
        this.f35968i = cataidSupportList;
    }

    /* renamed from: C0 */
    public void m40679C0(boolean isSuperAdmin) {
        this.f35971l = isSuperAdmin;
    }

    /* renamed from: D0 */
    public final void m40681D0(C10677i holder, Resource resource, YunPan yunPan) {
        int iM39444F = C10355f0.m39444F(this.f35960a, yunPan);
        String thumbnail = yunPan.getThumbnail();
        String strM39434A = "";
        if ((C10355f0.m39467Z(yunPan) || C10355f0.m39515x0(yunPan)) && !C26117w.m106865q(thumbnail)) {
            strM39434A = C10355f0.m39434A(thumbnail, 100, 100, 50);
        }
        C26119y.m106942q(this.f35960a, strM39434A, holder.f36012b, iM39444F);
        holder.f36013c.setVisibility(0);
    }

    /* renamed from: E */
    public void m40682E(int chooseSuKe) {
        this.f35973n = chooseSuKe;
    }

    /* renamed from: E0 */
    public final boolean m40683E0(CloudDiskFile1 item) {
        return Objects.equals(CloudDiskFile1.FOLDER_TYPE.RES_TYPE_YUNPAN_SHARED_RWFOLDER.name(), item.getRestype());
    }

    /* renamed from: F */
    public final void m40684F(C10677i holder, Resource resource, Clazz clazz) {
        String str = clazz.course.teacherfactor;
        if (C26117w.m106867s(str)) {
            holder.f36018h.setVisibility(8);
        } else {
            holder.f36017g.setText(str);
            holder.f36018h.setVisibility(0);
        }
        C26119y.m106942q(this.f35960a, ImageUrlBuilder.m98169l(clazz.course.imageurl).m98180k(120).m98171b(), holder.f36012b, C25727R.drawable.ic_resource_default);
    }

    /* renamed from: G */
    public final void m40685G(C10673e holder, final CloudDiskFile1 item) {
        holder.f35989e.setOnCheckedChangeListener(null);
        if (this.f35963d == 1) {
            holder.f35989e.setVisibility(0);
            InterfaceC10676h interfaceC10676h = this.f35964e;
            if (interfaceC10676h != null) {
                boolean zMo39983a = interfaceC10676h.mo39983a(item);
                if (m40723q(item)) {
                    holder.f35989e.setEnabled(true);
                    holder.f35989e.setChecked(zMo39983a);
                    holder.f35989e.setButtonDrawable(C25727R.drawable.checkbox_group_member);
                    holder.f35989e.setOnCheckedChangeListener(new C10670b(item));
                } else {
                    holder.f35989e.setEnabled(false);
                    holder.f35989e.setChecked(false);
                    holder.f35989e.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
                    holder.f35989e.setOnCheckedChangeListener(null);
                }
            }
            if (this.f35976q) {
                holder.f35989e.setVisibility(8);
            } else {
                holder.f35989e.setVisibility(0);
            }
        } else {
            holder.f35989e.setVisibility(8);
        }
        if (item.getTopsort() == 0) {
            holder.f35993i.setVisibility(8);
        } else {
            holder.f35993i.setVisibility(0);
        }
        holder.f35988d.setText(item.getName());
        holder.f35990f.setVisibility(8);
        try {
            String strM91434a = C26117w.m106852d(item.getFiletype(), CloudDiskFile1.RES_TYPE.SPEED_CLASS.name()) ? C22785o0.m91434a(Long.parseLong(item.getUploadDate())) : C10849w.m41364a(Double.parseDouble(item.getSize()));
            if (C26117w.m106865q(strM91434a)) {
                holder.f35990f.setVisibility(8);
            } else {
                holder.f35990f.setText(strM91434a);
                holder.f35990f.setVisibility(0);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        m40692N(holder, item);
        m40736x0(holder, item);
        m40677B0(holder, item);
    }

    /* renamed from: H */
    public final void m40686H(C10674f holder, final CloudDiskFile1 item) {
        holder.f35999e.setOnCheckedChangeListener(null);
        if (this.f35963d == 1) {
            if (C26117w.m106852d("-1000", item.getResid()) || CloudFragment.f35803o1.equals(item.getResid())) {
                holder.f35999e.setVisibility(8);
            } else if (m40719o(item)) {
                holder.f35999e.setVisibility(0);
                InterfaceC10676h interfaceC10676h = this.f35964e;
                if (interfaceC10676h != null) {
                    boolean zMo39983a = interfaceC10676h.mo39983a(item);
                    holder.f35999e.setEnabled(true);
                    holder.f35999e.setChecked(zMo39983a);
                    holder.f35999e.setButtonDrawable(C25727R.drawable.checkbox_group_member);
                    holder.f35999e.setOnCheckedChangeListener(new C10672d(item));
                }
            } else {
                holder.f35999e.setVisibility(0);
                holder.f35999e.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
            }
            if (this.f35976q) {
                holder.f35999e.setVisibility(8);
            } else {
                holder.f35999e.setVisibility(0);
            }
        } else {
            holder.f35999e.setVisibility(8);
        }
        if (item.getTopsort() == 0) {
            holder.f36001g.setVisibility(8);
        } else {
            holder.f36001g.setVisibility(0);
        }
        holder.f35997c.setText(item.getName());
        if (this.f35965f == 20497) {
            SpannableString spannableString = new SpannableString(item.getName());
            if (!C26117w.m106865q(this.f35966g) && item.getName().contains(this.f35966g)) {
                holder.f35997c.setText(m40671x(item.getName(), this.f35966g, spannableString));
            }
        }
        holder.f36000f.setVisibility(8);
        holder.f36003i.setVisibility(8);
        holder.f36002h.setVisibility(8);
        if (CloudFragment.f35803o1.equals(item.getResid())) {
            holder.f35996b.setImageResource(C8207R.drawable.ic_my_subscrip);
            return;
        }
        if (C10355f0.m39473c0(item)) {
            holder.f35996b.setImageResource(C25727R.drawable.ic_cloud_other_share_folder);
            holder.f36003i.setVisibility(0);
            holder.f36002h.setVisibility(8);
            return;
        }
        if (!m40683E0(item)) {
            holder.f35996b.setImageResource(C25727R.drawable.ic_folder_private);
            return;
        }
        if (item.getShareInfo() == null || !C33960f.m137137m(item.getShareInfo().getOwner())) {
            return;
        }
        if (Objects.equals(item.getShareInfo().getOwner(), AccountManager.m97946E().m97969F().getPuid())) {
            if (item.getShareInfo().getRw() != null && !C26117w.m106867s(item.getShareInfo().getRw().getInviteCode())) {
                holder.f36000f.setText(this.f35960a.getResources().getString(C8207R.string.invite_code) + item.getShareInfo().getRw().getInviteCode());
                holder.f36000f.setVisibility(0);
            }
            holder.f35996b.setImageResource(C25727R.drawable.ic_cloud_share_folder);
            return;
        }
        holder.f35996b.setImageResource(C25727R.drawable.ic_folder_private);
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) this.f35969j.get(item.getShareInfo().getOwner());
        if (contactPersonInfo == null || !C33960f.m137137m(contactPersonInfo.getName())) {
            holder.f36000f.setVisibility(8);
            return;
        }
        holder.f36000f.setText(this.f35960a.getResources().getString(C8207R.string.cloud_folder_share_tip1) + contactPersonInfo.getName() + this.f35960a.getResources().getString(C8207R.string.cloud_folder_share_tip2));
        holder.f36000f.setVisibility(0);
    }

    /* renamed from: I */
    public final void m40687I(C10675g holder, CloudDiskFile1 item) {
        holder.f36006b.setVisibility(8);
        holder.f36009e.setVisibility(8);
        holder.f36005a.setVisibility(8);
        holder.f36007c.setText(item.getName());
        if (item.getTopsort() == 0) {
            holder.f36008d.setVisibility(8);
        } else {
            holder.f36008d.setVisibility(0);
        }
        int iM39442E = C10355f0.m39442E(this.f35960a, item);
        String thumbnail = item.getThumbnail();
        holder.f36009e.setImageResource(iM39442E);
        holder.f36009e.setVisibility(0);
        String strM39434A = C26117w.m106865q(thumbnail) ? "" : C10355f0.m39434A(thumbnail, (int) C6514d.m23592a(this.f35960a, 157.0f), (int) C6514d.m23592a(this.f35960a, 85.0f), 50);
        if (C33960f.m137137m(strM39434A)) {
            holder.f36006b.setVisibility(0);
            holder.f36005a.setVisibility(8);
            C26119y.m106942q(this.f35960a, strM39434A, holder.f36006b, iM39442E);
        } else {
            holder.f36005a.setImageResource(iM39442E);
            holder.f36006b.setVisibility(8);
            holder.f36005a.setVisibility(0);
        }
    }

    /* renamed from: J */
    public final void m40688J(C10675g holder, CloudDiskFile1 item) {
        holder.f36007c.setText(item.getName());
        holder.f36006b.setVisibility(8);
        holder.f36009e.setVisibility(8);
        if (item.getTopsort() == 0) {
            holder.f36008d.setVisibility(8);
        } else {
            holder.f36008d.setVisibility(0);
        }
        if (CloudFragment.f35803o1.equals(item.getResid())) {
            holder.f36005a.setImageResource(C8207R.drawable.ic_my_subscrip);
            return;
        }
        if (C10355f0.m39473c0(item)) {
            holder.f36005a.setImageResource(C25727R.drawable.ic_cloud_other_share_folder);
            return;
        }
        if (!m40683E0(item)) {
            holder.f36005a.setImageResource(C25727R.drawable.ic_folder_private);
            return;
        }
        if (item.getShareInfo() == null || !C33960f.m137137m(item.getShareInfo().getOwner())) {
            return;
        }
        if (Objects.equals(item.getShareInfo().getOwner(), AccountManager.m97946E().m97969F().getPuid())) {
            holder.f36005a.setImageResource(C25727R.drawable.ic_cloud_share_folder);
        } else {
            holder.f36005a.setImageResource(C25727R.drawable.ic_folder_private);
        }
    }

    /* renamed from: M */
    public final void m40691M(C10677i holder, Resource resource, Course course) {
        holder.f36017g.setText(course.teacherfactor);
        holder.f36018h.setVisibility(0);
        if (C26117w.m106852d(course.createrid, AccountManager.m97946E().m97969F().getPuid())) {
            holder.f36015e.setVisibility(0);
        }
        C26119y.m106942q(this.f35960a, ImageUrlBuilder.m98169l(course.imageurl).m98180k(120).m98171b(), holder.f36012b, C25727R.drawable.ic_resource_default);
    }

    /* renamed from: N */
    public final void m40692N(C10673e holder, CloudDiskFile1 item) {
        holder.f35991g.setVisibility(8);
        if ((C10355f0.m39513w0(item) || C10355f0.m39455N(item)) && item.getDuration() > 0) {
            holder.f35991g.setText(TimeFormatter.m31327f(item.getDuration() * 1000, TimeFormatter.Format.TT, 2));
            holder.f35991g.setVisibility(0);
        }
    }

    /* renamed from: O */
    public void m40693O(int editMode) {
        this.f35963d = editMode;
    }

    /* renamed from: P */
    public final void m40694P(C10677i holder, Resource resource, ExcellentCourse course) {
        C26119y.m106942q(this.f35960a, course.getImageurl(), holder.f36012b, C25727R.drawable.ic_resource_default);
        holder.f36017g.setText(course.getTeacherfactor());
        holder.f36018h.setVisibility(0);
    }

    /* renamed from: Q */
    public void m40695Q(int folderSelectAble) {
        this.f35970k = folderSelectAble;
    }

    /* renamed from: R */
    public void m40696R(int comeFrom) {
        this.f35965f = comeFrom;
    }

    /* renamed from: U */
    public final void m40699U(C10675g holder, Resource resource, Clazz clazz) {
        m40721p(holder, -1, ImageUrlBuilder.m98169l(clazz.course.imageurl).m98180k(120).m98171b());
    }

    /* renamed from: V */
    public final void m40700V(C10675g holder, Resource resource, Course course) {
        m40721p(holder, -1, ImageUrlBuilder.m98169l(course.imageurl).m98180k(120).m98171b());
    }

    /* renamed from: Y */
    public final void m40703Y(C10675g holder, Resource resource, NoteBook notebook) {
        m40721p(holder, C8207R.drawable.ic_resource_note_folder, "");
    }

    /* renamed from: b0 */
    public final void m40706b0(C10675g holder, Resource resource, ResLive resLive) {
        m40721p(holder, C8207R.drawable.ic_resource_live, "");
    }

    /* renamed from: c0 */
    public final void m40707c0(C10675g holder, Resource resource, ResNote resNote) {
        m40721p(holder, C8207R.drawable.ic_resource_note_40dp, "");
    }

    /* renamed from: d0 */
    public final void m40708d0(C10675g holder, Resource resource, ResTopic resTopic) {
        m40721p(holder, C25727R.drawable.ic_resource_topic_40dp, "");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f35962c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        CloudDiskFile1 cloudDiskFile1 = this.f35962c.get(position);
        if (cloudDiskFile1.isIsfile()) {
            return C10355f0.m39491l0(cloudDiskFile1) ? 2 : 1;
        }
        return 0;
    }

    /* renamed from: h0 */
    public final void m40712h0(C10675g holder, Resource resource, YunPan yunPan) {
        int iM39444F = C10355f0.m39444F(this.f35960a, yunPan);
        String thumbnail = yunPan.getThumbnail();
        String strM39434A = "";
        if ((C10355f0.m39467Z(yunPan) || C10355f0.m39515x0(yunPan)) && !C26117w.m106865q(thumbnail)) {
            strM39434A = C10355f0.m39434A(thumbnail, 100, 100, 50);
        }
        if (!C33960f.m137137m(strM39434A)) {
            m40721p(holder, iM39444F, strM39434A);
            return;
        }
        C26119y.m106942q(this.f35960a, strM39434A, holder.f36006b, C8207R.drawable.resource_logo_default);
        holder.f36006b.setVisibility(0);
        holder.f36005a.setVisibility(8);
    }

    /* renamed from: i0 */
    public void m40713i0(String keyword) {
        this.f35966g = keyword;
    }

    /* renamed from: j0 */
    public final void m40714j0(C10677i holder, Resource resource, ResMicroCourse microCourse) {
        C26119y.m106942q(this.f35960a, microCourse.getCover(), holder.f36012b, C25727R.drawable.ic_resource_default);
        try {
            if (microCourse.getInsertTime() <= 0) {
                holder.f36018h.setVisibility(8);
                return;
            }
            holder.f36017g.setText(C22785o0.m91435b(microCourse.getInsertTime()));
            holder.f36018h.setVisibility(0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: k0 */
    public void m40715k0(boolean needOriginalData) {
        this.f35974o = needOriginalData;
    }

    /* renamed from: l0 */
    public final void m40716l0(C10677i holder, Resource resource, NoteBook notebook) {
        m40672y(holder.f36012b, C8207R.drawable.ic_resource_note_folder);
        if (notebook.getOpenedState() == 1 || notebook.getOpenedState() == 2) {
            holder.f36017g.setText("部分共享");
        } else if (notebook.getOpenedState() == 3) {
            holder.f36017g.setText("公开");
        } else {
            holder.f36017g.setText("私有");
        }
        holder.f36018h.setVisibility(0);
    }

    /* renamed from: m0 */
    public final void m40717m0(C10677i holder, Resource resource, ResNotice resNotice) {
        C26119y.m106942q(this.f35960a, resNotice.getLogo(), holder.f36012b, C25727R.drawable.ic_resource_default);
        if (C33960f.m137127c(resNotice.getTitle()) && resNotice.getSourceType() != 0) {
            resNotice.getSourceType();
        }
        holder.f36017g.setText(resNotice.getCreaterName());
        holder.f36018h.setVisibility(0);
    }

    /* renamed from: n0 */
    public void m40718n0(InterfaceC10676h onItemOperationCallbacks) {
        this.f35964e = onItemOperationCallbacks;
    }

    /* renamed from: o */
    public final boolean m40719o(CloudDiskFile1 item) {
        return this.f35970k == 0 && C10355f0.m39461T(item);
    }

    /* renamed from: o0 */
    public void m40720o0(Map<String, Object> mOwnerMap) {
        this.f35969j = mOwnerMap;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return this.f35975p == 0 ? viewType == 0 ? new C10674f(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_cloud_folder, parent, false)) : viewType == 2 ? new C10677i(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_cloud_resource, parent, false)) : new C10673e(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_cloud_file, parent, false)) : new C10675g(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_cloud_grid, parent, false));
    }

    /* renamed from: p */
    public final void m40721p(C10675g holder, int defaultIcon, String url) {
        if (defaultIcon <= 0 && !C33960f.m137127c(url)) {
            C26119y.m106942q(this.f35960a, ImageUrlBuilder.m98169l(url).m98180k((int) C6514d.m23592a(this.f35960a, 157.0f)).m98174e((int) C6514d.m23592a(this.f35960a, 85.0f)).m98171b(), holder.f36006b, C25727R.drawable.ic_resource_default);
            holder.f36006b.setVisibility(0);
            holder.f36005a.setVisibility(8);
            return;
        }
        if (defaultIcon == -1) {
            defaultIcon = C25727R.drawable.ic_resource_default;
        }
        holder.f36005a.setImageResource(defaultIcon);
        holder.f36006b.setVisibility(8);
        holder.f36005a.setVisibility(0);
    }

    /* renamed from: p0 */
    public void m40722p0(CloudDiskFile1 parentFolder) {
        this.f35972m = parentFolder;
    }

    /* renamed from: q0 */
    public final void m40724q0(C10677i holder, Resource resource, Region region) {
        C26119y.m106942q(this.f35960a, ImageUrlBuilder.m98169l(region.getAppLogo()).m98180k(120).m98171b(), holder.f36012b, C25727R.drawable.ic_resource_default);
        if (C26117w.m106852d(region.getCreatorId(), AccountManager.m97946E().m97969F().getPuid())) {
            holder.f36015e.setVisibility(0);
        }
    }

    /* renamed from: r */
    public final boolean m40725r(String expName) {
        if (this.f35967h.isEmpty()) {
            return true;
        }
        Iterator<String> it = this.f35967h.iterator();
        while (it.hasNext()) {
            if (C26117w.m106853e(expName, it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: r0 */
    public final void m40726r0(C10677i holder, Resource resource, ResLive resLive) {
        m40672y(holder.f36012b, C8207R.drawable.ic_resource_live);
        C26117w.m106867s(resLive.getTitle());
        String subTitle = resLive.getSubTitle();
        if (C26117w.m106867s(subTitle)) {
            holder.f36018h.setVisibility(8);
        } else {
            holder.f36017g.setText(subTitle);
            holder.f36018h.setVisibility(0);
        }
    }

    /* renamed from: s */
    public final boolean m40727s(Resource resource) {
        if (!this.f35968i.isEmpty()) {
            Iterator<String> it = this.f35968i.iterator();
            while (it.hasNext()) {
                if (C26117w.m106852d(resource.getCataid(), it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: s0 */
    public final void m40728s0(C10677i holder, Resource resource, ResNote resNote) {
        m40672y(holder.f36012b, C8207R.drawable.ic_resource_note_40dp);
        if (C26117w.m106867s(resNote.getCreaterName())) {
            holder.f36018h.setVisibility(8);
        } else {
            holder.f36017g.setText(resNote.getCreaterName());
            holder.f36018h.setVisibility(0);
        }
    }

    /* renamed from: t */
    public int m40729t() {
        return this.f35975p;
    }

    /* renamed from: t0 */
    public final void m40730t0(C10677i holder, Resource resource, ResTopic resTopic) {
        m40672y(holder.f36012b, C25727R.drawable.ic_resource_topic_40dp);
        if (C26117w.m106867s(resTopic.getCreaterName())) {
            holder.f36018h.setVisibility(8);
        } else {
            holder.f36017g.setText(resTopic.getCreaterName());
            holder.f36018h.setVisibility(0);
        }
    }

    /* renamed from: u0 */
    public final void m40731u0(C10677i holder, Resource resource, ResVideo video) {
        holder.f36013c.setText(video.getTitle());
        holder.f36013c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
        holder.f36013c.setVisibility(0);
        holder.f36017g.setText(video.getCreator());
        holder.f36017g.setVisibility(0);
        C26119y.m106942q(this.f35960a, ImageUrlBuilder.m98169l(video.getImgUrl()).m98180k(120).m98171b(), holder.f36012b, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: v */
    public CloudDiskFile1 m40732v(int position) {
        return this.f35962c.get(position);
    }

    /* renamed from: w */
    public Map<String, Object> m40734w() {
        return this.f35969j;
    }

    /* renamed from: x0 */
    public final void m40736x0(C10673e holder, final CloudDiskFile1 item) {
        if (this.f35965f != 20497) {
            holder.f35992h.setVisibility(8);
            return;
        }
        holder.f35992h.setVisibility(0);
        if (item.getParentFolder() != null) {
            holder.f35992h.setText(item.getParentFolder().getName());
            if (C26117w.m106852d("根目录", item.getParentFolder().getName())) {
                holder.f35992h.setTextColor(this.f35960a.getResources().getColor(C8207R.color.gray_999999));
                holder.f35992h.setOnClickListener(null);
            } else {
                holder.f35992h.setTextColor(this.f35960a.getResources().getColor(C8207R.color.blue_0099ff));
                holder.f35992h.setOnClickListener(new ViewOnClickListenerC10671c(item));
            }
        }
        SpannableString spannableString = new SpannableString(item.getName());
        if (C26117w.m106865q(this.f35966g) || !item.getName().contains(this.f35966g)) {
            return;
        }
        holder.f35988d.setText(m40671x(item.getName(), this.f35966g, spannableString));
    }

    /* renamed from: y0 */
    public void m40737y0(boolean singleChoose) {
        this.f35976q = singleChoose;
    }

    public CloudListAdapter(Context context, List<CloudDiskFile1> mList) {
        this.f35960a = context;
        this.f35962c = mList;
        this.f35961b = LayoutInflater.from(context);
    }

    /* renamed from: u */
    private int m40670u(AppInfo app) {
        if (C26117w.m106852d(app.getAppId(), "tushu")) {
            return C8207R.drawable.home_icon_bookshelf;
        }
        if (C26117w.m106852d(app.getAppId(), this.f35960a.getString(C8207R.string.site_id_res_book_mark))) {
            return C8207R.drawable.ic_resource_bookmark;
        }
        if (C26117w.m106852d(app.getAppId(), this.f35960a.getString(C8207R.string.site_id_res_course))) {
            return C8207R.drawable.ic_resource_course;
        }
        if (C26117w.m106852d(app.getAppId(), this.f35960a.getString(C8207R.string.site_id_res_cloud))) {
            return C8207R.drawable.ic_resource_cloud;
        }
        if (C26117w.m106852d(app.getAppId(), this.f35960a.getString(C8207R.string.site_id_res_down))) {
            return C8207R.drawable.img_downloadcenter;
        }
        if (!C26117w.m106852d(app.getCataId(), "0") && !C26117w.m106852d(app.getCataId(), "100000009") && !C26117w.m106852d(app.getCataId(), "100000003")) {
            return -1;
        }
        return C8207R.drawable.home_icon_default;
    }

    /* renamed from: B */
    public final void m40676B(C10677i holder, final Resource resource, AppInfo app) {
        C26119y.m106942q(this.f35960a, ImageUrlBuilder.m98169l(app.getLogoUrl()).m98180k(120).m98171b(), holder.f36012b, m40670u(app));
        if (C26117w.m106852d(app.getCataId(), "100000001")) {
            String author = app.getAuthor();
            if (!C26117w.m106867s(author)) {
                holder.f36017g.setText(author);
                holder.f36018h.setVisibility(0);
            } else {
                holder.f36018h.setVisibility(8);
            }
            if (app.getOtherConfigs() != null && C26117w.m106852d(app.getOtherConfigs().m31654a(), AccountManager.m97946E().m97969F().getPuid())) {
                holder.f36015e.setVisibility(0);
                return;
            }
            return;
        }
        if (C26117w.m106852d(app.getCataId(), "100000006")) {
            String unit = app.getUnit();
            if (!C26117w.m106867s(unit)) {
                holder.f36017g.setText(unit);
                holder.f36018h.setVisibility(0);
            } else {
                holder.f36018h.setVisibility(8);
            }
        }
    }

    /* renamed from: D */
    public final void m40680D(C10677i holder, Resource resource, RssChannelInfo channel) {
        String logoUrl = channel.getLogoUrl();
        if (C26117w.m106865q(logoUrl)) {
            logoUrl = channel.getImgUrl();
        }
        String strM98171b = ImageUrlBuilder.m98169l(logoUrl).m98180k(120).m98171b();
        if (C26117w.m106852d(resource.getCataid(), "100000011")) {
            holder.f36013c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f36017g.setText(channel.getVideoOwner());
            holder.f36018h.setVisibility(0);
            C26119y.m106942q(this.f35960a, strM98171b, holder.f36012b, C25727R.drawable.ic_resource_default);
            return;
        }
        if (C26117w.m106852d(resource.getCataid(), "100000012")) {
            holder.f36013c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f36017g.setText("共" + channel.getEpisode() + "集");
            holder.f36018h.setVisibility(0);
            C26119y.m106942q(this.f35960a, strM98171b, holder.f36012b, C8207R.drawable.iv_audio_nomal);
            return;
        }
        C26119y.m106942q(this.f35960a, strM98171b, holder.f36012b, C25727R.drawable.ic_resource_default);
    }

    /* renamed from: K */
    public final void m40689K(C10675g holder, CloudDiskFile1 item) {
        if (C26117w.m106867s(item.getExtinfo())) {
            return;
        }
        holder.f36009e.setVisibility(8);
        holder.f36007c.setText(item.getName());
        holder.f36007c.setVisibility(0);
        if (item.getTopsort() == 0) {
            holder.f36008d.setVisibility(8);
        } else {
            holder.f36008d.setVisibility(0);
        }
        Resource resource = (Resource) C0133a.m637b(item.getExtinfo(), Resource.class);
        Object contents = resource.getContents();
        if (contents instanceof AppInfo) {
            m40697S(holder, resource, (AppInfo) contents);
            return;
        }
        if (contents instanceof RssChannelInfo) {
            m40698T(holder, resource, (RssChannelInfo) contents);
            return;
        }
        if (contents instanceof Clazz) {
            m40699U(holder, resource, (Clazz) contents);
            return;
        }
        if (contents instanceof Course) {
            m40700V(holder, resource, (Course) contents);
            return;
        }
        if (contents instanceof FolderInfo) {
            m40711g0(holder, resource, (FolderInfo) contents);
            return;
        }
        if (contents instanceof ResVideo) {
            m40709e0(holder, resource, (ResVideo) contents);
            return;
        }
        if (contents instanceof ResWeb) {
            m40710f0(holder, resource, (ResWeb) contents);
            return;
        }
        if (contents instanceof Region) {
            m40705a0(holder, resource, (Region) contents);
            return;
        }
        if (contents instanceof YunPan) {
            m40712h0(holder, resource, (YunPan) contents);
            return;
        }
        if (contents instanceof ResTopic) {
            m40708d0(holder, resource, (ResTopic) contents);
            return;
        }
        if (contents instanceof ResNote) {
            m40707c0(holder, resource, (ResNote) contents);
            return;
        }
        if (contents instanceof NoteBook) {
            m40703Y(holder, resource, (NoteBook) contents);
            return;
        }
        if (contents instanceof ResMicroCourse) {
            m40702X(holder, resource, (ResMicroCourse) contents);
            return;
        }
        if (contents instanceof ResNotice) {
            m40704Z(holder, resource, (ResNotice) contents);
            return;
        }
        if (contents instanceof ExcellentCourse) {
            m40701W(holder, resource, (ExcellentCourse) contents);
        } else {
            if (contents instanceof ResLive) {
                m40706b0(holder, resource, (ResLive) contents);
                return;
            }
            m40672y(holder.f36005a, C25727R.drawable.ic_resource_default);
            holder.f36007c.setText("该版本暂不支持查看");
            holder.f36007c.setVisibility(0);
        }
    }

    /* renamed from: L */
    public final void m40690L(C10675g holder, int position) {
        CloudDiskFile1 cloudDiskFile1M40732v = m40732v(position);
        int itemViewType = getItemViewType(position);
        if (itemViewType == 1) {
            m40687I(holder, cloudDiskFile1M40732v);
        } else if (itemViewType == 0) {
            m40688J(holder, cloudDiskFile1M40732v);
        } else if (itemViewType == 2) {
            m40689K(holder, cloudDiskFile1M40732v);
        }
    }

    /* renamed from: S */
    public final void m40697S(C10675g holder, final Resource resource, AppInfo app) {
        m40721p(holder, m40670u(app), ImageUrlBuilder.m98169l(app.getLogoUrl()).m98180k(120).m98171b());
    }

    /* renamed from: T */
    public final void m40698T(C10675g holder, Resource resource, RssChannelInfo channel) {
        String logoUrl = channel.getLogoUrl();
        if (C26117w.m106865q(logoUrl)) {
            logoUrl = channel.getImgUrl();
        }
        String strM98171b = ImageUrlBuilder.m98169l(logoUrl).m98180k(120).m98171b();
        if (C26117w.m106852d(resource.getCataid(), "100000011")) {
            m40721p(holder, -1, strM98171b);
        } else if (C26117w.m106852d(resource.getCataid(), "100000012")) {
            m40721p(holder, C8207R.drawable.iv_audio_nomal, strM98171b);
        } else {
            m40721p(holder, -1, strM98171b);
        }
    }

    /* renamed from: a0 */
    public final void m40705a0(C10675g holder, Resource resource, Region region) {
        m40721p(holder, -1, ImageUrlBuilder.m98169l(region.getAppLogo()).m98180k(120).m98171b());
    }

    /* renamed from: e0 */
    public final void m40709e0(C10675g holder, Resource resource, ResVideo video) {
        m40721p(holder, -1, ImageUrlBuilder.m98169l(video.getImgUrl()).m98180k(120).m98171b());
    }

    /* renamed from: f0 */
    public final void m40710f0(C10675g holder, Resource resource, ResWeb resWeb) {
        m40721p(holder, -1, ImageUrlBuilder.m98169l(resWeb.getResLogo()).m98180k(120).m98171b());
    }

    /* renamed from: g0 */
    public final void m40711g0(C10675g holder, Resource resource, FolderInfo folder) {
        if (C26117w.m106852d(resource.getCataid(), "100000014")) {
            C26119y.m106942q(this.f35960a, ImageUrlBuilder.m98169l(folder.getLogopath()).m98180k(120).m98171b(), holder.f36005a, C25727R.drawable.ic_resource_default);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C10674f) {
            m40686H((C10674f) holder, m40732v(position));
            return;
        }
        if (holder instanceof C10677i) {
            m40735w0((C10677i) holder, m40732v(position));
        } else if (holder instanceof C10675g) {
            m40690L((C10675g) holder, position);
        } else {
            m40685G((C10673e) holder, m40732v(position));
        }
    }

    /* renamed from: q */
    public boolean m40723q(CloudDiskFile1 cloudDiskFile1) {
        Resource resource;
        if (!cloudDiskFile1.isIsfile()) {
            return false;
        }
        if (cloudDiskFile1.getExtinfo() != null && (resource = (Resource) C0133a.m637b(cloudDiskFile1.getExtinfo(), Resource.class)) != null) {
            if (C26117w.m106852d("100000019", resource.getCataid())) {
                CloudDiskFile1 cloudDiskFile1M39488k = C10355f0.m39488k(resource);
                if (cloudDiskFile1M39488k == null) {
                    return false;
                }
                return m40725r(cloudDiskFile1M39488k.getSuffix());
            }
            return m40727s(resource);
        }
        if (C26117w.m106852d(cloudDiskFile1.getFiletype(), CloudDiskFile1.RES_TYPE.SPEED_CLASS.name())) {
            if (this.f35973n != 1) {
                return false;
            }
            return true;
        }
        String suffix = cloudDiskFile1.getSuffix();
        String name = cloudDiskFile1.getName();
        if (C26117w.m106865q(suffix)) {
            suffix = name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
        }
        return m40725r(suffix);
    }

    /* renamed from: v0 */
    public final void m40733v0(C10677i holder, Resource resource, ResWeb resWeb) {
        String resContent;
        SourceConfig sourceConfig = resWeb.getSourceConfig();
        if (sourceConfig != null) {
            resContent = sourceConfig.getSourceDetail();
            if (resContent == null) {
                String str = "";
                if (C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000001")) {
                    if (C26117w.m106865q(sourceConfig.getAuthor())) {
                        resContent = "";
                    } else {
                        resContent = "" + sourceConfig.getAuthor();
                    }
                    if (!C26117w.m106865q(sourceConfig.getMagname())) {
                        if (!C26117w.m106865q(resContent)) {
                            resContent = resContent + C3734b.f7400h;
                        }
                        resContent = resContent + sourceConfig.getMagname();
                    }
                } else if (!C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000006")) {
                    resContent = "";
                } else {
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
                        resContent = str + "(" + sourceConfig.getIssue() + ")";
                    } else {
                        resContent = str;
                    }
                    if (!C26117w.m106865q(sourceConfig.getPage())) {
                        if (!C26117w.m106865q(resContent)) {
                            resContent = resContent + Constants.COLON_SEPARATOR;
                        }
                        resContent = resContent + sourceConfig.getPage() + C3734b.f7400h;
                    }
                }
            }
        } else {
            resContent = null;
        }
        if (C33960f.m137127c(resContent)) {
            resContent = resWeb.getResContent();
        }
        if (!C26117w.m106865q(resContent)) {
            holder.f36017g.setText(resContent);
            holder.f36018h.setVisibility(0);
        } else {
            holder.f36018h.setVisibility(8);
        }
        C26119y.m106942q(this.f35960a, ImageUrlBuilder.m98169l(resWeb.getResLogo()).m98180k(120).m98171b(), holder.f36012b, C8207R.drawable.ic_resource_web_link);
    }

    /* renamed from: w0 */
    public final void m40735w0(C10677i holder, CloudDiskFile1 item) {
        if (C26117w.m106867s(item.getExtinfo())) {
            return;
        }
        Resource resource = (Resource) C0133a.m637b(item.getExtinfo(), Resource.class);
        holder.f36013c.setVisibility(8);
        holder.f36013c.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        holder.f36013c.setText(item.getName());
        holder.f36013c.setVisibility(0);
        holder.f36015e.setVisibility(8);
        holder.f36020j.setVisibility(8);
        if (resource.getTopsign() == 1) {
            holder.f36016f.setVisibility(0);
        } else {
            holder.f36016f.setVisibility(8);
        }
        holder.f36018h.setVisibility(8);
        Object contents = resource.getContents();
        if (contents instanceof AppInfo) {
            m40676B(holder, resource, (AppInfo) contents);
        } else if (contents instanceof RssChannelInfo) {
            m40680D(holder, resource, (RssChannelInfo) contents);
        } else if (contents instanceof Clazz) {
            m40684F(holder, resource, (Clazz) contents);
        } else if (contents instanceof Course) {
            m40691M(holder, resource, (Course) contents);
        } else if (contents instanceof FolderInfo) {
            m40738z0(holder, resource, (FolderInfo) contents);
        } else if (contents instanceof ResVideo) {
            m40731u0(holder, resource, (ResVideo) contents);
        } else if (contents instanceof ResWeb) {
            m40733v0(holder, resource, (ResWeb) contents);
        } else if (contents instanceof Region) {
            m40724q0(holder, resource, (Region) contents);
        } else if (contents instanceof YunPan) {
            m40681D0(holder, resource, (YunPan) contents);
        } else if (contents instanceof ResTopic) {
            m40730t0(holder, resource, (ResTopic) contents);
        } else if (contents instanceof ResNote) {
            m40728s0(holder, resource, (ResNote) contents);
        } else if (contents instanceof NoteBook) {
            m40716l0(holder, resource, (NoteBook) contents);
        } else if (contents instanceof ResMicroCourse) {
            m40714j0(holder, resource, (ResMicroCourse) contents);
        } else if (contents instanceof ResNotice) {
            m40717m0(holder, resource, (ResNotice) contents);
        } else if (contents instanceof ExcellentCourse) {
            m40694P(holder, resource, (ExcellentCourse) contents);
        } else if (contents instanceof ResLive) {
            m40726r0(holder, resource, (ResLive) contents);
        } else {
            m40672y(holder.f36012b, C25727R.drawable.ic_resource_default);
            holder.f36013c.setText("该版本暂不支持查看");
            holder.f36013c.setVisibility(0);
        }
        holder.f36022l.setOnCheckedChangeListener(null);
        if (this.f35963d == 1) {
            holder.f36022l.setVisibility(0);
            InterfaceC10676h interfaceC10676h = this.f35964e;
            if (interfaceC10676h != null) {
                boolean zMo39983a = interfaceC10676h.mo39983a(item);
                if (m40723q(item)) {
                    holder.f36022l.setEnabled(true);
                    holder.f36022l.setChecked(zMo39983a);
                    holder.f36022l.setButtonDrawable(C25727R.drawable.checkbox_group_member);
                    holder.f36022l.setOnCheckedChangeListener(new C10669a(item));
                } else {
                    holder.f36022l.setEnabled(false);
                    holder.f36022l.setChecked(false);
                    holder.f36022l.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
                    holder.f36022l.setOnCheckedChangeListener(null);
                }
            }
            if (this.f35976q) {
                holder.f36022l.setVisibility(8);
                return;
            } else {
                holder.f36022l.setVisibility(0);
                return;
            }
        }
        holder.f36022l.setVisibility(8);
    }

    /* renamed from: z0 */
    public final void m40738z0(C10677i holder, Resource resource, FolderInfo folder) {
        if (C26117w.m106852d(resource.getCataid(), "100000014")) {
            C26119y.m106942q(this.f35960a, ImageUrlBuilder.m98169l(folder.getLogopath()).m98180k(120).m98171b(), holder.f36012b, C25727R.drawable.ic_resource_default);
        }
    }
}
