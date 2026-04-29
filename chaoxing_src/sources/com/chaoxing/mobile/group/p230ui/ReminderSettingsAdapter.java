package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.RemindListBean;
import com.chaoxing.mobile.group.Topic;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ReminderSettingsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f53452a;

    /* renamed from: b */
    public boolean f53453b = false;

    /* renamed from: c */
    public List<RemindListBean> f53454c;

    /* renamed from: d */
    public InterfaceC15294h f53455d;

    /* renamed from: e */
    public String[] f53456e;

    /* renamed from: f */
    public InterfaceC15295i f53457f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        FOLDER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ReminderSettingsAdapter$a */
    public class ViewOnClickListenerC15287a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RemindListBean f53458a;

        /* renamed from: b */
        public final /* synthetic */ C15293g f53459b;

        public ViewOnClickListenerC15287a(final RemindListBean val$folder, final C15293g val$holder) {
            this.f53458a = val$folder;
            this.f53459b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ReminderSettingsAdapter.this.f53457f != null) {
                boolean zMo59080b = ReminderSettingsAdapter.this.f53457f.mo59080b(this.f53458a);
                this.f53459b.f53481h.setChecked(!zMo59080b);
                ReminderSettingsAdapter.this.f53457f.mo59079a(!zMo59080b, this.f53458a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ReminderSettingsAdapter$b */
    public class ViewOnLongClickListenerC15288b implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ C15293g f53461a;

        /* renamed from: b */
        public final /* synthetic */ RemindListBean f53462b;

        public ViewOnLongClickListenerC15288b(final C15293g val$holder, final RemindListBean val$folder) {
            this.f53461a = val$holder;
            this.f53462b = val$folder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ReminderSettingsAdapter.this.f53455d != null) {
                ReminderSettingsAdapter.this.f53455d.mo59072a(this.f53461a.f53474a, this.f53462b);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ReminderSettingsAdapter$c */
    public class ViewOnClickListenerC15289c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C15293g f53464a;

        /* renamed from: b */
        public final /* synthetic */ RemindListBean f53465b;

        public ViewOnClickListenerC15289c(final C15293g val$holder, final RemindListBean val$folder) {
            this.f53464a = val$holder;
            this.f53465b = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ReminderSettingsAdapter.this.f53455d != null) {
                ReminderSettingsAdapter.this.f53455d.mo59074c(this.f53464a.f53474a, this.f53465b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ReminderSettingsAdapter$d */
    public class ViewOnClickListenerC15290d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C15293g f53467a;

        /* renamed from: b */
        public final /* synthetic */ RemindListBean f53468b;

        public ViewOnClickListenerC15290d(final C15293g val$holder, final RemindListBean val$folder) {
            this.f53467a = val$holder;
            this.f53468b = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ReminderSettingsAdapter.this.f53455d != null) {
                ReminderSettingsAdapter.this.f53455d.mo59076e(this.f53467a.f53474a, this.f53468b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ReminderSettingsAdapter$e */
    public class ViewOnClickListenerC15291e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RemindListBean f53470a;

        /* renamed from: b */
        public final /* synthetic */ C15293g f53471b;

        public ViewOnClickListenerC15291e(final RemindListBean val$folder, final C15293g val$holder) {
            this.f53470a = val$folder;
            this.f53471b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ReminderSettingsAdapter.this.f53453b) {
                if (ReminderSettingsAdapter.this.f53457f != null) {
                    boolean zMo59080b = ReminderSettingsAdapter.this.f53457f.mo59080b(this.f53470a);
                    this.f53471b.f53481h.setChecked(!zMo59080b);
                    ReminderSettingsAdapter.this.f53457f.mo59079a(!zMo59080b, this.f53470a);
                }
            } else if (ReminderSettingsAdapter.this.f53455d != null) {
                ReminderSettingsAdapter.this.f53455d.mo59078g(this.f53470a, this.f53471b.f53475b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ReminderSettingsAdapter$f */
    public class C15292f implements CompoundButton.OnCheckedChangeListener {
        public C15292f() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ReminderSettingsAdapter$g */
    public class C15293g extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TopicFolderListItem f53474a;

        /* renamed from: b */
        public View f53475b;

        /* renamed from: c */
        public TextView f53476c;

        /* renamed from: d */
        public TextView f53477d;

        /* renamed from: e */
        public TextView f53478e;

        /* renamed from: f */
        public TextView f53479f;

        /* renamed from: g */
        public View f53480g;

        /* renamed from: h */
        public CheckBox f53481h;

        public C15293g(View convertView) {
            super(convertView);
            this.f53474a = (TopicFolderListItem) convertView;
            this.f53475b = convertView.findViewById(C8207R.id.content_view);
            this.f53476c = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f53477d = (TextView) convertView.findViewById(C8207R.id.tv_desc);
            this.f53478e = (TextView) convertView.findViewById(C8207R.id.tv_edit);
            this.f53479f = (TextView) convertView.findViewById(C8207R.id.tv_delete);
            this.f53480g = convertView.findViewById(C8207R.id.view_cover);
            this.f53481h = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ReminderSettingsAdapter$h */
    public interface InterfaceC15294h {
        /* renamed from: a */
        void mo59072a(TopicFolderListItem itemView, RemindListBean folder);

        /* renamed from: b */
        boolean mo59073b(RemindListBean item);

        /* renamed from: c */
        void mo59074c(TopicFolderListItem itemView, RemindListBean folder);

        /* renamed from: d */
        void mo59075d(RemindListBean folder, boolean checked);

        /* renamed from: e */
        void mo59076e(TopicFolderListItem itemView, RemindListBean folder);

        /* renamed from: f */
        boolean mo59077f(RemindListBean item);

        /* renamed from: g */
        void mo59078g(RemindListBean item, View pView);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ReminderSettingsAdapter$i */
    public interface InterfaceC15295i {
        /* renamed from: a */
        void mo59079a(boolean selected, RemindListBean resource);

        /* renamed from: b */
        boolean mo59080b(RemindListBean resource);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: u */
    public final void m59066u(CheckBox pCheckBox, Topic topic, RemindListBean folder) {
        InterfaceC15294h interfaceC15294h;
        InterfaceC15294h interfaceC15294h2;
        pCheckBox.setOnCheckedChangeListener(null);
        boolean zMo59077f = false;
        if (this.f53453b) {
            pCheckBox.setVisibility(0);
        } else {
            pCheckBox.setVisibility(8);
        }
        if ((folder == null || (interfaceC15294h2 = this.f53455d) == null) ? false : interfaceC15294h2.mo59073b(folder)) {
            pCheckBox.setChecked(true);
        } else {
            if (folder != null && (interfaceC15294h = this.f53455d) != null) {
                zMo59077f = interfaceC15294h.mo59077f(folder);
            }
            pCheckBox.setChecked(zMo59077f);
        }
        if (!pCheckBox.isEnabled()) {
            pCheckBox.setButtonDrawable(C8207R.drawable.checkbox_unnable);
        } else {
            pCheckBox.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            pCheckBox.setOnCheckedChangeListener(new C15292f());
        }
    }

    /* renamed from: q */
    private Context m59061q() {
        return this.f53452a;
    }

    /* renamed from: A */
    public final String m59062A(String weeks) {
        String[] strArrSplit = weeks.split("、");
        if (strArrSplit[0].length() == 2) {
            return weeks;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            if (TextUtils.equals(strArrSplit[i11], "星期一")) {
                sb2.append(this.f53456e[0]);
            } else if (TextUtils.equals(strArrSplit[i11], "星期二")) {
                sb2.append(this.f53456e[1]);
            } else if (TextUtils.equals(strArrSplit[i11], "星期三")) {
                sb2.append(this.f53456e[2]);
            } else if (TextUtils.equals(strArrSplit[i11], "星期四")) {
                sb2.append(this.f53456e[3]);
            } else if (TextUtils.equals(strArrSplit[i11], "星期五")) {
                sb2.append(this.f53456e[4]);
            } else if (TextUtils.equals(strArrSplit[i11], "星期六")) {
                sb2.append(this.f53456e[5]);
            } else if (TextUtils.equals(strArrSplit[i11], "星期日")) {
                sb2.append(this.f53456e[6]);
            }
            if (i11 != strArrSplit.length - 1) {
                sb2.append("、");
            }
        }
        return sb2.toString();
    }

    public Object getItem(int position) {
        return this.f53454c.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f53454c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return ViewType.FOLDER.ordinal();
    }

    /* renamed from: r */
    public final String m59063r(RemindListBean folder) {
        StringBuilder sb2 = new StringBuilder();
        if (folder == null) {
            return "";
        }
        String strM59071z = m59071z(folder.getStartTime());
        if (strM59071z.length() != 5) {
            return "";
        }
        sb2.append(strM59071z);
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        String strM59071z2 = m59071z(folder.getEndTime());
        if (strM59071z2.length() != 5) {
            return "";
        }
        sb2.append(strM59071z2);
        sb2.append(" ");
        sb2.append(folder.getWeeks());
        return sb2.toString();
    }

    /* renamed from: t */
    public boolean m59065t() {
        return this.f53453b;
    }

    /* renamed from: v */
    public void m59067v(boolean pChoiceModel) {
        this.f53453b = pChoiceModel;
    }

    /* renamed from: w */
    public final void m59068w(final C15293g holder, final RemindListBean folder) {
        m59066u(holder.f53481h, null, folder);
        if (this.f53453b) {
            InterfaceC15295i interfaceC15295i = this.f53457f;
            if (interfaceC15295i != null) {
                holder.f53481h.setChecked(interfaceC15295i.mo59080b(folder));
            }
            holder.f53481h.setOnClickListener(new ViewOnClickListenerC15287a(folder, holder));
        }
        holder.f53478e.setVisibility(8);
        holder.f53479f.setVisibility(8);
        if (folder != null) {
            StringBuffer stringBuffer = new StringBuffer();
            String[] namesList = folder.getNamesList();
            if (namesList == null || namesList.length <= 0) {
                holder.f53476c.setText("");
            } else {
                for (String str : namesList) {
                    stringBuffer.append(str + "、");
                }
                if (!TextUtils.isEmpty(stringBuffer.toString()) && stringBuffer.substring(stringBuffer.length() - 1, stringBuffer.length()).equals("、")) {
                    stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                }
                holder.f53476c.setText(stringBuffer.toString().trim() + "");
            }
            holder.f53477d.setText(m59063r(folder));
        }
        holder.f53478e.setVisibility(0);
        holder.f53479f.setVisibility(0);
        holder.f53475b.setOnLongClickListener(new ViewOnLongClickListenerC15288b(holder, folder));
        if (this.f53453b) {
            holder.f53475b.setOnLongClickListener(null);
            holder.f53474a.setCanSlide(false);
        } else {
            holder.f53474a.setCanSlide(true);
        }
        holder.f53479f.setOnClickListener(new ViewOnClickListenerC15289c(holder, folder));
        holder.f53478e.setOnClickListener(new ViewOnClickListenerC15290d(holder, folder));
        holder.f53475b.setTag(holder);
        holder.f53475b.setOnClickListener(new ViewOnClickListenerC15291e(folder, holder));
    }

    /* renamed from: x */
    public void m59069x(InterfaceC15294h onFolderOperationListener) {
        this.f53455d = onFolderOperationListener;
    }

    /* renamed from: y */
    public void m59070y(InterfaceC15295i onItemSelectedListener) {
        this.f53457f = onItemSelectedListener;
    }

    /* renamed from: z */
    public final String m59071z(String time) {
        StringBuilder sb2 = new StringBuilder();
        if (TextUtils.isEmpty(time)) {
            return sb2.toString();
        }
        if (time.length() == 5) {
            return time;
        }
        String[] strArrSplit = time.split(Constants.COLON_SEPARATOR);
        if (strArrSplit.length != 2) {
            return sb2.toString();
        }
        if (strArrSplit[0].length() < 2) {
            sb2.append("0");
            sb2.append(strArrSplit[0]);
            sb2.append(Constants.COLON_SEPARATOR);
        } else {
            sb2.append(strArrSplit[0]);
            sb2.append(Constants.COLON_SEPARATOR);
        }
        if (strArrSplit[1].length() < 2) {
            sb2.append("0");
            sb2.append(strArrSplit[1]);
        } else {
            sb2.append(strArrSplit[1]);
        }
        return sb2.toString();
    }

    public ReminderSettingsAdapter(Context context, List<RemindListBean> folderList) {
        this.f53456e = null;
        this.f53452a = context;
        this.f53454c = folderList;
        new BitmapFactory.Options().inPreferredConfig = Bitmap.Config.RGB_565;
        this.f53456e = context.getResources().getStringArray(C8207R.array.remind_value);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder pViewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(pViewHolder, position);
        getItemViewType(position);
        m59068w((C15293g) pViewHolder, (RemindListBean) getItem(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new C15293g(LayoutInflater.from(m59061q()).inflate(C8207R.layout.item_setting_reminder, (ViewGroup) null));
    }

    /* renamed from: s */
    public int m59064s() {
        return ViewType.values().length;
    }
}
