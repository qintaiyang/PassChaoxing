package com.chaoxing.mobile.resource;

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
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.ExcellentCourse;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.android.material.imageview.ShapeableImageView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RvResCourseAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public int f77086a;

    /* renamed from: b */
    public Context f77087b;

    /* renamed from: c */
    public LayoutInflater f77088c;

    /* renamed from: d */
    public InterfaceC21012f f77089d;

    /* renamed from: e */
    public InterfaceC21013g f77090e;

    /* renamed from: f */
    public List<Resource> f77091f;

    /* renamed from: g */
    public int f77092g;

    /* renamed from: h */
    public boolean f77093h;

    /* renamed from: i */
    public boolean f77094i;

    /* renamed from: j */
    public String f77095j;

    /* renamed from: k */
    public boolean f77096k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ShowMode {
        NORMAL,
        EDIT,
        MOVE,
        OTHER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        FOLDER,
        RESOURCE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.RvResCourseAdapter$a */
    public class C21007a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f77097a;

        public C21007a(final Resource val$item) {
            this.f77097a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            RvResCourseAdapter.this.f77090e.m82912b(isChecked, this.f77097a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.RvResCourseAdapter$b */
    public class C21008b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f77099a;

        public C21008b(final Resource val$item) {
            this.f77099a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            RvResCourseAdapter.this.f77090e.m82912b(isChecked, this.f77099a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.RvResCourseAdapter$c */
    public class ViewOnClickListenerC21009c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f77101a;

        public ViewOnClickListenerC21009c(final Resource val$folder) {
            this.f77101a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (RvResCourseAdapter.this.f77089d != null) {
                RvResCourseAdapter.this.f77089d.mo82470b0(this.f77101a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.RvResCourseAdapter$d */
    public class ViewOnClickListenerC21010d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f77103a;

        public ViewOnClickListenerC21010d(final Resource val$folder) {
            this.f77103a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (RvResCourseAdapter.this.f77089d != null) {
                RvResCourseAdapter.this.f77089d.mo82470b0(this.f77103a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.RvResCourseAdapter$f */
    public interface InterfaceC21012f {
        /* renamed from: b0 */
        void mo82470b0(Resource resource);

        /* renamed from: c0 */
        int mo82472c0(Resource item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.RvResCourseAdapter$g */
    public interface InterfaceC21013g {
        /* renamed from: a */
        boolean m82911a(Resource item);

        /* renamed from: b */
        void m82912b(boolean checked, Resource item);

        /* renamed from: c */
        boolean m82913c(Resource item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: p */
    public final void m82902p(ShapeableImageView gaIcon, String iconUrl, int defaultIcon) {
        gaIcon.setVisibility(0);
        if (C26117w.m106865q(iconUrl)) {
            if (this.f77092g == ShowMode.NORMAL.ordinal()) {
                gaIcon.setImageResource(C8207R.drawable.ic_default_image);
                return;
            } else {
                gaIcon.setImageResource(C8207R.drawable.ic_default_image);
                return;
            }
        }
        if (this.f77092g == ShowMode.NORMAL.ordinal() && !this.f77094i) {
            C26119y.m106944r(this.f77087b, ImageUrlBuilder.m98169l(iconUrl).m98180k(120).m98171b(), gaIcon, defaultIcon, defaultIcon);
        } else {
            String strM98171b = ImageUrlBuilder.m98169l(iconUrl).m98180k(120).m98171b();
            Context context = this.f77087b;
            int i11 = C8207R.drawable.ic_default_image;
            C26119y.m106944r(context, strM98171b, gaIcon, i11, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.RvResCourseAdapter$e */
    public static class C21011e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public CheckBox f77105a;

        /* renamed from: b */
        public View f77106b;

        /* renamed from: c */
        public RoundedImageView f77107c;

        /* renamed from: d */
        public TextView f77108d;

        /* renamed from: e */
        public TextView f77109e;

        /* renamed from: f */
        public TextView f77110f;

        /* renamed from: g */
        public TextView f77111g;

        /* renamed from: h */
        public TextView f77112h;

        /* renamed from: i */
        public ImageView f77113i;

        /* renamed from: j */
        public View f77114j;

        /* renamed from: k */
        public View f77115k;

        public C21011e(View convertView) {
            super(convertView);
            this.f77105a = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            this.f77106b = convertView.findViewById(C8207R.id.icon);
            this.f77108d = (TextView) convertView.findViewById(C8207R.id.tv_title);
            this.f77109e = (TextView) convertView.findViewById(C8207R.id.tv_top_tag);
            this.f77110f = (TextView) convertView.findViewById(C8207R.id.tv_content);
            this.f77111g = (TextView) convertView.findViewById(C8207R.id.tv_folder);
            this.f77112h = (TextView) convertView.findViewById(C8207R.id.tv_arrow);
            this.f77113i = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
            this.f77107c = (RoundedImageView) convertView.findViewById(C8207R.id.ga_folder);
            this.f77114j = convertView.findViewById(C8207R.id.divider);
            this.f77115k = convertView.findViewById(C8207R.id.rl_content);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.RvResCourseAdapter$h */
    public static class C21014h extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public CheckBox f77116a;

        /* renamed from: b */
        public View f77117b;

        /* renamed from: c */
        public View f77118c;

        /* renamed from: d */
        public ShapeableImageView f77119d;

        /* renamed from: e */
        public RoundedImageView f77120e;

        /* renamed from: f */
        public TextView f77121f;

        /* renamed from: g */
        public TextView f77122g;

        /* renamed from: h */
        public TextView f77123h;

        /* renamed from: i */
        public TextView f77124i;

        /* renamed from: j */
        public TextView f77125j;

        /* renamed from: k */
        public TextView f77126k;

        /* renamed from: l */
        public TextView f77127l;

        /* renamed from: m */
        public ImageView f77128m;

        /* renamed from: n */
        public View f77129n;

        /* renamed from: o */
        public View f77130o;

        public C21014h(View convertView) {
            super(convertView);
            this.f77116a = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            this.f77117b = convertView.findViewById(C8207R.id.icon);
            this.f77119d = (ShapeableImageView) convertView.findViewById(C8207R.id.ga_icon);
            this.f77121f = (TextView) convertView.findViewById(C8207R.id.tv_red_count);
            this.f77122g = (TextView) convertView.findViewById(C8207R.id.tv_title);
            this.f77123h = (TextView) convertView.findViewById(C8207R.id.tv_tag);
            this.f77124i = (TextView) convertView.findViewById(C8207R.id.tv_top_tag);
            this.f77125j = (TextView) convertView.findViewById(C8207R.id.tv_content);
            this.f77126k = (TextView) convertView.findViewById(C8207R.id.tv_folder);
            this.f77127l = (TextView) convertView.findViewById(C8207R.id.tv_arrow);
            this.f77128m = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
            this.f77120e = (RoundedImageView) convertView.findViewById(C8207R.id.ga_folder);
            this.f77118c = convertView.findViewById(C8207R.id.rl_icon_course);
            this.f77129n = convertView.findViewById(C8207R.id.divider);
            this.f77130o = convertView.findViewById(C8207R.id.rl_content);
        }
    }

    /* renamed from: r */
    private SpannableString m82891r(String text, String lightText, SpannableString span) {
        if (text == null) {
            text = "";
        }
        if (!C26117w.m106865q(lightText)) {
            ArrayList<Integer> arrayList = new ArrayList();
            m82892s(text, lightText, 0, arrayList);
            for (Integer num : arrayList) {
                span.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), num.intValue(), num.intValue() + lightText.length(), 33);
            }
        }
        return span;
    }

    /* renamed from: s */
    private static List<Integer> m82892s(String text, String key, int fromIndex, List<Integer> result) {
        String upperCase = key.replaceAll(" ", "").toUpperCase();
        String upperCase2 = text.toUpperCase();
        int iIndexOf = upperCase2.indexOf(upperCase, fromIndex);
        if (iIndexOf >= 0) {
            result.add(Integer.valueOf(iIndexOf));
        }
        return (iIndexOf < 0 || iIndexOf == text.length() + (-1)) ? result : m82892s(upperCase2, upperCase, iIndexOf + 1, result);
    }

    /* renamed from: A */
    public void m82893A(boolean fromSearch) {
        this.f77094i = fromSearch;
    }

    /* renamed from: B */
    public void m82894B(InterfaceC21012f itemListener) {
        this.f77089d = itemListener;
    }

    /* renamed from: C */
    public void m82895C(String searchKey) {
        this.f77095j = searchKey;
    }

    /* renamed from: D */
    public void m82896D(int mode) {
        this.f77086a = mode;
    }

    /* renamed from: E */
    public void m82897E(InterfaceC21013g onCheckedChangedListener) {
        this.f77090e = onCheckedChangedListener;
    }

    /* renamed from: F */
    public final void m82898F(C21014h holder, final Resource item) {
        if (this.f77092g != ShowMode.EDIT.ordinal()) {
            holder.f77116a.setVisibility(8);
            return;
        }
        holder.f77116a.setVisibility(0);
        holder.f77116a.setOnCheckedChangeListener(null);
        holder.f77116a.setChecked(this.f77090e.m82913c(item));
        holder.f77116a.setOnCheckedChangeListener(new C21007a(item));
    }

    /* renamed from: G */
    public void m82899G(int showMode) {
        this.f77092g = showMode;
    }

    /* renamed from: H */
    public void m82900H(boolean showRedCount) {
        this.f77093h = showRedCount;
    }

    /* renamed from: I */
    public void m82901I(boolean sortable) {
        this.f77096k = sortable;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f77091f.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == ViewType.FOLDER.ordinal()) {
            return new C21011e(this.f77088c.inflate(C8207R.layout.rv_item_course_folder, parent, false));
        }
        if (viewType == ViewType.RESOURCE.ordinal()) {
            return new C21014h(this.f77088c.inflate(C8207R.layout.rv_item_res_other_course, parent, false));
        }
        return null;
    }

    /* renamed from: q */
    public Resource m82903q(int position) {
        return this.f77091f.get(position);
    }

    /* renamed from: t */
    public final void m82904t(C21014h holder, Resource resource, Clazz clazz) {
        holder.f77120e.setVisibility(8);
        holder.f77118c.setVisibility(0);
        ComponentCallbacks2C5403c.m17354E(this.f77087b).load(clazz.course.imageurl).mo17535b(new C5576h().mo18308f().mo18334w0(100, 100)).m17547m1(holder.f77119d);
        String str = clazz.course.name;
        holder.f77122g.setText(str);
        holder.f77122g.setVisibility(0);
        String str2 = clazz.course.teacherfactor;
        if (C26117w.m106867s(str2)) {
            holder.f77125j.setVisibility(8);
        } else {
            holder.f77125j.setText(str2);
            holder.f77125j.setVisibility(0);
        }
        if (this.f77086a == 26929) {
            holder.f77123h.setVisibility(8);
        } else {
            holder.f77123h.setVisibility(0);
        }
        if (this.f77094i) {
            Resource parent = resource.getParent();
            if (parent != null) {
                holder.f77126k.setVisibility(0);
                holder.f77126k.setText(C21081a0.m83141a(parent).getFolderName());
                if (parent.getCfid() == -2) {
                    holder.f77126k.setTextColor(this.f77087b.getResources().getColor(C8207R.color.gray_999999));
                    holder.f77126k.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                    holder.f77126k.setOnClickListener(null);
                } else {
                    holder.f77126k.setTextColor(this.f77087b.getResources().getColor(C8207R.color.blue_0099ff));
                    holder.f77126k.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                    holder.f77126k.setOnClickListener(new ViewOnClickListenerC21009c(parent));
                }
            } else {
                holder.f77126k.setVisibility(8);
            }
            SpannableString spannableString = new SpannableString(str);
            SpannableString spannableString2 = new SpannableString(str2);
            if (C26117w.m106865q(this.f77095j)) {
                return;
            }
            if (str.contains(this.f77095j)) {
                holder.f77122g.setText(m82891r(str, this.f77095j, spannableString));
            } else if (str2.contains(this.f77095j)) {
                holder.f77125j.setText(m82891r(str2, this.f77095j, spannableString2));
            }
        }
    }

    /* renamed from: u */
    public final void m82905u(C21014h holder, Resource resource, Course course) {
        holder.f77120e.setVisibility(8);
        holder.f77118c.setVisibility(0);
        m82902p(holder.f77119d, course.imageurl, C8207R.drawable.ic_default_image);
        holder.f77122g.setText(course.name);
        holder.f77122g.setVisibility(0);
        String str = course.teacherfactor;
        if (C26117w.m106867s(str)) {
            holder.f77125j.setVisibility(8);
        } else {
            holder.f77125j.setVisibility(0);
        }
        holder.f77125j.setText(str);
        if (this.f77086a == 26929) {
            holder.f77123h.setVisibility(8);
        } else {
            holder.f77123h.setVisibility(0);
        }
        if (this.f77094i) {
            Resource parent = resource.getParent();
            if (parent != null) {
                holder.f77126k.setVisibility(0);
                holder.f77126k.setText(C21081a0.m83141a(parent).getFolderName());
                if (parent.getCfid() == -2) {
                    holder.f77126k.setTextColor(this.f77087b.getResources().getColor(C8207R.color.gray_999999));
                    holder.f77126k.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                    holder.f77126k.setOnClickListener(null);
                } else {
                    holder.f77126k.setTextColor(this.f77087b.getResources().getColor(C8207R.color.blue_0099ff));
                    holder.f77126k.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                    holder.f77126k.setOnClickListener(new ViewOnClickListenerC21010d(parent));
                }
            } else {
                holder.f77126k.setVisibility(8);
            }
            SpannableString spannableString = new SpannableString(course.name);
            SpannableString spannableString2 = new SpannableString(str);
            if (C26117w.m106865q(this.f77095j)) {
                return;
            }
            if (course.name.contains(this.f77095j)) {
                holder.f77122g.setText(m82891r(course.name, this.f77095j, spannableString));
            } else if (str.contains(this.f77095j)) {
                holder.f77125j.setText(m82891r(str, this.f77095j, spannableString2));
            }
        }
    }

    /* renamed from: v */
    public final void m82906v(C21014h holder, Resource item) {
        int iMo82472c0;
        holder.f77122g.setVisibility(8);
        holder.f77125j.setVisibility(8);
        holder.f77123h.setVisibility(8);
        holder.f77126k.setVisibility(8);
        holder.f77120e.setVisibility(8);
        holder.f77118c.setVisibility(8);
        if (item.getTopsign() == 1) {
            holder.f77124i.setVisibility(0);
        } else {
            holder.f77124i.setVisibility(8);
        }
        if (this.f77096k) {
            holder.f77128m.setVisibility(0);
        } else {
            holder.f77128m.setVisibility(8);
        }
        Object objM82675A = ResourceClassBridge.m82675A(item);
        m82898F(holder, item);
        if (objM82675A instanceof Clazz) {
            m82904t(holder, item, (Clazz) objM82675A);
        } else if (objM82675A instanceof Course) {
            m82905u(holder, item, (Course) objM82675A);
        } else if (objM82675A instanceof ExcellentCourse) {
            m82907w(holder, item, (ExcellentCourse) objM82675A);
        }
        holder.f77127l.setVisibility(8);
        if ((this.f77092g == ShowMode.NORMAL.ordinal() || this.f77094i) && (objM82675A instanceof FolderInfo)) {
            holder.f77127l.setVisibility(0);
        }
        holder.f77121f.setVisibility(8);
        if (!this.f77093h || (iMo82472c0 = this.f77089d.mo82472c0(item)) <= 0) {
            return;
        }
        if (iMo82472c0 > 99) {
            iMo82472c0 = 99;
        }
        holder.f77121f.setText(iMo82472c0 + "");
        holder.f77121f.setVisibility(0);
    }

    /* renamed from: w */
    public final void m82907w(C21014h holder, Resource item, ExcellentCourse course) {
        holder.f77120e.setVisibility(8);
        holder.f77118c.setVisibility(0);
        m82902p(holder.f77119d, course.getImageurl(), C8207R.drawable.ic_default_image);
        holder.f77122g.setText(course.getName());
        holder.f77122g.setVisibility(0);
        holder.f77125j.setText(course.getTeacherfactor());
        holder.f77125j.setVisibility(0);
    }

    /* renamed from: x */
    public final void m82908x(C21011e holder, Resource item, FolderInfo folder) {
        holder.f77107c.setVisibility(0);
        holder.f77107c.setImageResource(C8207R.drawable.ic_course_folder);
        if (folder.getCfid() == -1 || folder.getCfid() == -2) {
            holder.f77106b.setVisibility(8);
        } else {
            holder.f77106b.setVisibility(0);
        }
        holder.f77108d.setText(folder.getFolderName());
        holder.f77108d.setVisibility(0);
        if (this.f77092g == ShowMode.MOVE.ordinal()) {
            if (this.f77090e.m82911a(item)) {
                holder.f77108d.setTextColor(-13421773);
            } else {
                holder.f77108d.setTextColor(-6710887);
            }
        }
        holder.f77111g.setVisibility(8);
        holder.f77114j.setVisibility(0);
        if (this.f77094i) {
            SpannableString spannableString = new SpannableString(folder.getFolderName());
            if (C26117w.m106865q(this.f77095j) || !folder.getFolderName().contains(this.f77095j)) {
                return;
            }
            holder.f77108d.setText(m82891r(folder.getFolderName(), this.f77095j, spannableString));
        }
    }

    /* renamed from: y */
    public final void m82909y(C21011e holder, final Resource item) {
        if (this.f77092g != ShowMode.EDIT.ordinal()) {
            holder.f77105a.setVisibility(8);
            return;
        }
        holder.f77105a.setVisibility(0);
        holder.f77105a.setOnCheckedChangeListener(null);
        holder.f77105a.setChecked(this.f77090e.m82913c(item));
        holder.f77105a.setOnCheckedChangeListener(new C21008b(item));
    }

    /* renamed from: z */
    public final void m82910z(C21011e holder, Resource item) {
        holder.f77108d.setVisibility(8);
        holder.f77110f.setVisibility(8);
        holder.f77111g.setVisibility(8);
        holder.f77107c.setVisibility(8);
        m82909y(holder, item);
        Object objM82675A = ResourceClassBridge.m82675A(item);
        if (item.getTopsign() == 1) {
            holder.f77109e.setVisibility(0);
        } else {
            holder.f77109e.setVisibility(8);
        }
        if (this.f77096k) {
            holder.f77113i.setVisibility(0);
        } else {
            holder.f77113i.setVisibility(8);
        }
        boolean z11 = objM82675A instanceof FolderInfo;
        if (z11) {
            m82908x(holder, item, (FolderInfo) objM82675A);
        }
        holder.f77112h.setVisibility(8);
        if ((this.f77092g == ShowMode.NORMAL.ordinal() || this.f77094i) && z11) {
            holder.f77112h.setVisibility(0);
        }
        if (this.f77093h) {
            this.f77089d.mo82472c0(item);
        }
    }

    public RvResCourseAdapter(Context context, List<Resource> courseList) {
        this.f77087b = context;
        this.f77091f = courseList;
        this.f77088c = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (C26117w.m106852d(m82903q(position).getCataid(), "100000017")) {
            return ViewType.FOLDER.ordinal();
        }
        return ViewType.RESOURCE.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Resource resourceM82903q = m82903q(position);
        if (holder instanceof C21011e) {
            m82910z((C21011e) holder, resourceM82903q);
        } else if (holder instanceof C21014h) {
            m82906v((C21014h) holder, resourceM82903q);
        }
    }
}
