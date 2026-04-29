package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.CommModuleSetupBean;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p740le.C37443h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CommModuleSetupAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f50695a;

    /* renamed from: b */
    public List<CommModuleSetupBean> f50696b;

    /* renamed from: c */
    public InterfaceC14635d f50697c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        FOLDER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommModuleSetupAdapter$a */
    public class C14632a implements TextView.OnEditorActionListener {
        public C14632a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommModuleSetupAdapter$b */
    public class C14633b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ CommModuleSetupBean f50699a;

        public C14633b(final CommModuleSetupBean val$setupBean) {
            this.f50699a = val$setupBean;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (CommModuleSetupAdapter.this.f50697c != null) {
                CommModuleSetupAdapter.this.f50697c.mo56499a(this.f50699a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommModuleSetupAdapter$c */
    public class C14634c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f50701a;

        /* renamed from: b */
        public SwitchButton f50702b;

        public C14634c(View convertView) {
            super(convertView);
            this.f50701a = (TextView) convertView.findViewById(C8207R.id.tv_showname);
            this.f50702b = (SwitchButton) convertView.findViewById(C8207R.id.sb_discuss);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CommModuleSetupAdapter$d */
    public interface InterfaceC14635d {
        /* renamed from: a */
        void mo56499a(CommModuleSetupBean commModuleSetupBean);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: o */
    private Context m56494o() {
        return this.f50695a;
    }

    public Object getItem(int position) {
        return this.f50696b.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f50696b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return ViewType.FOLDER.ordinal();
    }

    /* renamed from: q */
    public final void m56496q(final C14634c holder, final CommModuleSetupBean setupBean) {
        holder.f50701a.setText(setupBean.getShowName());
        if (setupBean.getOpen() == 0) {
            holder.f50702b.setChecked(false);
        } else {
            holder.f50702b.setChecked(true);
        }
        holder.f50702b.setOnEditorActionListener(new C14632a());
        holder.f50702b.setOnCheckedChangeListener(new C14633b(setupBean));
    }

    /* renamed from: r */
    public void m56497r(InterfaceC14635d onItemSelectedListener) {
        this.f50697c = onItemSelectedListener;
    }

    public CommModuleSetupAdapter(Context context, List<CommModuleSetupBean> list) {
        this.f50695a = context;
        this.f50696b = list;
        new BitmapFactory.Options().inPreferredConfig = Bitmap.Config.RGB_565;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder pViewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(pViewHolder, position);
        getItemViewType(position);
        m56496q((C14634c) pViewHolder, (CommModuleSetupBean) getItem(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new C14634c(LayoutInflater.from(m56494o()).inflate(C8207R.layout.item_community_modulesetup, (ViewGroup) null));
    }

    /* renamed from: p */
    public int m56495p() {
        return ViewType.values().length;
    }

    /* renamed from: s */
    public void m56498s(View view) {
        C37443h.m153811b(view);
    }
}
