package com.chaoxing.mobile.resource;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SubjectListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: f */
    public static final int f77270f = 0;

    /* renamed from: g */
    public static final int f77271g = 1;

    /* renamed from: a */
    public Context f77272a;

    /* renamed from: b */
    public List<Resource> f77273b;

    /* renamed from: c */
    public boolean f77274c;

    /* renamed from: d */
    public String f77275d;

    /* renamed from: e */
    public InterfaceC21060b f77276e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.SubjectListAdapter$a */
    public class ViewOnClickListenerC21059a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f77277a;

        public ViewOnClickListenerC21059a(final Resource val$folder) {
            this.f77277a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (SubjectListAdapter.this.f77276e != null) {
                SubjectListAdapter.this.f77276e.mo82596a(this.f77277a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectListAdapter$b */
    public interface InterfaceC21060b {
        /* renamed from: a */
        void mo82596a(Resource folder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectListAdapter$c */
    public static class C21061c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f77279a;

        /* renamed from: b */
        public TextView f77280b;

        /* renamed from: c */
        public TextView f77281c;

        /* renamed from: d */
        public TextView f77282d;

        /* renamed from: e */
        public TextView f77283e;

        /* renamed from: f */
        public TextView f77284f;

        public C21061c(View itemView) {
            super(itemView);
            this.f77279a = (RoundedImageView) itemView.findViewById(C8207R.id.ga_icon);
            this.f77280b = (TextView) itemView.findViewById(C8207R.id.tv_title);
            this.f77281c = (TextView) itemView.findViewById(C8207R.id.tv_tag);
            this.f77282d = (TextView) itemView.findViewById(C8207R.id.tv_content);
            this.f77283e = (TextView) itemView.findViewById(C8207R.id.tv_folder);
            this.f77284f = (TextView) itemView.findViewById(C8207R.id.tvRightArrow);
        }
    }

    /* renamed from: o */
    private SpannableString m83071o(String text, String lightText, SpannableString span) {
        if (text == null) {
            text = "";
        }
        if (!C26117w.m106865q(lightText)) {
            ArrayList<Integer> arrayList = new ArrayList();
            m83072p(text, lightText, 0, arrayList);
            for (Integer num : arrayList) {
                span.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), num.intValue(), num.intValue() + lightText.length(), 33);
            }
        }
        return span;
    }

    /* renamed from: p */
    private static List<Integer> m83072p(String text, String key, int fromIndex, List<Integer> result) {
        String upperCase = key.replaceAll(" ", "").toUpperCase();
        String upperCase2 = text.toUpperCase();
        int iIndexOf = upperCase2.indexOf(upperCase, fromIndex);
        if (iIndexOf >= 0) {
            result.add(Integer.valueOf(iIndexOf));
        }
        return (iIndexOf < 0 || iIndexOf == text.length() + (-1)) ? result : m83072p(upperCase2, upperCase, iIndexOf + 1, result);
    }

    public Object getItem(int position) {
        return this.f77273b.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Resource> list = this.f77273b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C21061c(LayoutInflater.from(this.f77272a).inflate(C8207R.layout.item_res_suject_new, parent, false));
    }

    /* renamed from: q */
    public final void m83073q(C21061c holder, final Resource item, FolderInfo folder) {
        holder.f77279a.setScaleType(ImageView.ScaleType.FIT_XY);
        holder.f77279a.setImageResource(C25727R.drawable.ic_folder_private);
        if (folder.getCfid() == -1) {
            holder.f77279a.setVisibility(8);
        } else {
            holder.f77279a.setVisibility(0);
        }
        holder.f77280b.setText(folder.getFolderName());
        holder.f77280b.setVisibility(0);
        if (item.getTopsign() == 1) {
            holder.f77281c.setText(C8207R.string.common_stick);
            holder.f77281c.setVisibility(0);
        }
        holder.f77284f.setVisibility(0);
        if (!this.f77274c || C26117w.m106865q(this.f77275d)) {
            return;
        }
        SpannableString spannableString = new SpannableString(folder.getFolderName());
        if (folder.getFolderName().contains(this.f77275d)) {
            holder.f77280b.setText(m83071o(folder.getFolderName(), this.f77275d, spannableString));
        }
    }

    /* renamed from: r */
    public void m83074r(boolean fromSearch) {
        this.f77274c = fromSearch;
    }

    /* renamed from: s */
    public void m83075s(String searchKey) {
        this.f77275d = searchKey;
    }

    /* renamed from: t */
    public final void m83076t(C21061c holder, Resource item, AppInfo appInfo) {
        holder.f77279a.setScaleType(ImageView.ScaleType.CENTER_CROP);
        C26119y.m106942q(this.f77272a, ImageUrlBuilder.m98169l(appInfo.getLogoUrl()).m98180k(120).m98171b(), holder.f77279a, C25727R.drawable.ic_resource_default);
        holder.f77280b.setText(appInfo.getName());
        holder.f77280b.setVisibility(0);
        String author = appInfo.getAuthor();
        if (!C26117w.m106867s(author)) {
            holder.f77282d.setText(author);
            holder.f77282d.setVisibility(0);
        }
        if (item.getTopsign() == 1) {
            holder.f77281c.setText(C8207R.string.common_stick);
            holder.f77281c.setVisibility(0);
        }
        if (this.f77274c) {
            Resource parent = item.getParent();
            if (parent != null) {
                FolderInfo folderInfoM83141a = C21081a0.m83141a(parent);
                holder.f77283e.setOnClickListener(null);
                if (folderInfoM83141a.getCfid() == -1) {
                    holder.f77283e.setTextColor(Color.parseColor("#FF999999"));
                } else {
                    holder.f77283e.setTextColor(Color.parseColor("#FF0099FF"));
                    holder.f77283e.setOnClickListener(new ViewOnClickListenerC21059a(parent));
                }
                holder.f77283e.setText(folderInfoM83141a.getFolderName());
                holder.f77283e.setVisibility(0);
            }
            SpannableString spannableString = new SpannableString(appInfo.getName());
            SpannableString spannableString2 = new SpannableString(author);
            if (C26117w.m106865q(this.f77275d)) {
                return;
            }
            if (appInfo.getName().contains(this.f77275d)) {
                holder.f77280b.setText(m83071o(appInfo.getName(), this.f77275d, spannableString));
            } else if (author.contains(this.f77275d)) {
                holder.f77282d.setText(m83071o(author, this.f77275d, spannableString2));
            }
        }
    }

    /* renamed from: u */
    public void m83077u(InterfaceC21060b viewClickListener) {
        this.f77276e = viewClickListener;
    }

    public SubjectListAdapter(Context context, List<Resource> subjectList) {
        this.f77272a = context;
        this.f77273b = subjectList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C21061c c21061c = (C21061c) holder;
        Resource resource = (Resource) getItem(position);
        c21061c.f77280b.setVisibility(8);
        c21061c.f77282d.setVisibility(8);
        c21061c.f77283e.setVisibility(8);
        c21061c.f77281c.setVisibility(8);
        c21061c.f77284f.setVisibility(8);
        Object objM82675A = ResourceClassBridge.m82675A(resource);
        if (objM82675A instanceof FolderInfo) {
            m83073q(c21061c, resource, (FolderInfo) objM82675A);
        } else if (objM82675A instanceof AppInfo) {
            m83076t(c21061c, resource, (AppInfo) objM82675A);
        }
    }
}
