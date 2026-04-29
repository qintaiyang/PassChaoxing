package com.chaoxing.mobile.note.p238ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17342n;
import com.chaoxing.mobile.note.viewmodel.NoteBookEditModel;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.p267ui.ContactsPersonActivity;
import com.chaoxing.study.contacts.p267ui.GroupMemberFragment;
import com.chaoxing.study.contacts.p267ui.PersonGroupMemberFragment;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.fanzhou.widget.SwipeExpandableListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p899qv.C39327a;
import p963tb.C40266a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteBookEditFragment extends BaseFragment implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* renamed from: v */
    public static final String f64268v = "params";

    /* renamed from: w */
    public static final int f64269w = 9814;

    /* renamed from: e */
    public TextView f64270e;

    /* renamed from: f */
    public Button f64271f;

    /* renamed from: g */
    public Button f64272g;

    /* renamed from: h */
    public ImageView f64273h;

    /* renamed from: i */
    public EditText f64274i;

    /* renamed from: j */
    public View f64275j;

    /* renamed from: k */
    public TextView f64276k;

    /* renamed from: l */
    public RadioGroup f64277l;

    /* renamed from: m */
    public LinearLayout f64278m;

    /* renamed from: n */
    public LinearLayout f64279n;

    /* renamed from: o */
    public LinearLayout f64280o;

    /* renamed from: p */
    public LinearLayout f64281p;

    /* renamed from: q */
    public SwipeListView f64282q;

    /* renamed from: r */
    public View f64283r;

    /* renamed from: s */
    public C17890h f64284s;

    /* renamed from: t */
    public View f64285t;

    /* renamed from: u */
    public NoteBookEditModel f64286u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C17882a();
        public int from;
        public NoteBook hejiNoteBook;
        public NoteBook noteBook;
        public int openedState;
        public NoteBook pNoteBook;
        public double sort;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.NoteBookEditFragment$Params$a */
        public class C17882a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel in2) {
                return new Params(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        public Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.noteBook = (NoteBook) in2.readParcelable(NoteBook.class.getClassLoader());
            this.pNoteBook = (NoteBook) in2.readParcelable(NoteBook.class.getClassLoader());
            this.openedState = in2.readInt();
            this.from = in2.readInt();
            this.sort = in2.readDouble();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.noteBook, flags);
            dest.writeParcelable(this.pNoteBook, flags);
            dest.writeInt(this.openedState);
            dest.writeInt(this.from);
            dest.writeDouble(this.sort);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookEditFragment$a */
    public class C17883a implements Observer<List<Parcelable>> {
        public C17883a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Parcelable> parcelables) {
            NoteBookEditFragment.this.m69972J9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookEditFragment$b */
    public class C17884b implements TextWatcher {
        public C17884b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            NoteBookEditFragment.this.m69988K9();
            String strTrim = s11.toString().trim();
            String string = s11.toString();
            if (string.length() > 16) {
                NoteBookEditFragment.this.f64274i.setText(string.substring(0, 16));
                NoteBookEditFragment.this.f64274i.setSelection(16);
                C6518a.m23606k(NoteBookEditFragment.this.getActivity(), "最多16个字哦").m23623s();
            }
            if (C26115u.m106829l(strTrim)) {
                NoteBookEditFragment.this.f64273h.setVisibility(8);
            } else if (NoteBookEditFragment.this.f64273h.getVisibility() == 8) {
                NoteBookEditFragment.this.f64273h.setVisibility(0);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookEditFragment$c */
    public class C17885c implements Observer<Boolean> {
        public C17885c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            if (aBoolean == null) {
                aBoolean = Boolean.FALSE;
            }
            NoteBookEditFragment.this.m69990O9(aBoolean.booleanValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookEditFragment$d */
    public class C17886d implements Observer<TData<String>> {
        public C17886d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData == null) {
                NoteBookEditFragment.this.f64275j.setVisibility(8);
                return;
            }
            int result = stringTData.getResult();
            if (result == -500) {
                NoteBookEditFragment.this.f64275j.setVisibility(8);
                if (TextUtils.isEmpty(stringTData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(NoteBookEditFragment.this.getActivity(), stringTData.getErrorMsg()).m23623s();
                return;
            }
            if (result != 1) {
                NoteBookEditFragment.this.f64275j.setVisibility(8);
                NoteBookEditFragment.this.m69997w9();
            } else {
                NoteBookEditFragment noteBookEditFragment = NoteBookEditFragment.this;
                noteBookEditFragment.m69992Q9(noteBookEditFragment.f64286u.m73460y());
                NoteBookEditFragment.this.m69997w9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookEditFragment$e */
    public class C17887e implements Observer<TData<String>> {
        public C17887e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            NoteBookEditFragment.this.f64275j.setVisibility(8);
            if (data == null || data.getResult() == 1) {
                return;
            }
            String errorMsg = data.getErrorMsg();
            if (TextUtils.isEmpty(errorMsg)) {
                errorMsg = C40266a.f146609h;
            }
            C6518a.m23606k(NoteBookEditFragment.this.getActivity(), errorMsg).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookEditFragment$f */
    public class C17888f implements Observer<TData<String>> {
        public C17888f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            if (data == null) {
                NoteBookEditFragment.this.f64275j.setVisibility(8);
                return;
            }
            if (data.getResult() == 1 && data.getData() != null) {
                NoteBookEditFragment.this.m69989M9();
                return;
            }
            NoteBookEditFragment.this.f64275j.setVisibility(8);
            String errorMsg = data.getErrorMsg();
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "抱歉，请稍后再试";
            }
            C6518a.m23606k(NoteBookEditFragment.this.getActivity(), errorMsg).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookEditFragment$g */
    public class DialogInterfaceOnClickListenerC17889g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Object f64293a;

        public DialogInterfaceOnClickListenerC17889g(final Object val$object) {
            this.f64293a = val$object;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoteBookEditFragment.this.f64286u.m73430R(this.f64293a);
            NoteBookEditFragment.this.m69988K9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteBookEditFragment$h */
    public class C17890h extends BaseAdapter {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.NoteBookEditFragment$h$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ Object f64296a;

            public a(final Object val$obj) {
                this.f64296a = val$obj;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                NoteBookEditFragment.this.m69991P9(this.f64296a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C17890h() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (NoteBookEditFragment.this.f64286u.m73457v().getValue() == null) {
                return 0;
            }
            return NoteBookEditFragment.this.f64286u.m73457v().getValue().size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            if (NoteBookEditFragment.this.f64286u.m73457v().getValue() == null) {
                return null;
            }
            return NoteBookEditFragment.this.f64286u.m73457v().getValue().get(position);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = NoteBookEditFragment.this.getActivity().getLayoutInflater().inflate(C8207R.layout.fragment_notebook_edit_item, (ViewGroup) null);
            }
            View viewFindViewById = convertView.findViewById(C8207R.id.viewTopline);
            if (position == 0) {
                viewFindViewById.setVisibility(0);
            } else {
                viewFindViewById.setVisibility(8);
            }
            TextView textView = (TextView) convertView.findViewById(C8207R.id.tv_name);
            TextView textView2 = (TextView) convertView.findViewById(C8207R.id.tvType);
            convertView.findViewById(C8207R.id.rl_icon).setVisibility(0);
            CircleImageView circleImageView = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar);
            CircleImageView circleImageView2 = (CircleImageView) convertView.findViewById(C8207R.id.ga_avatar);
            if (NoteBookEditFragment.this.f64286u.m73457v().getValue() == null || position >= NoteBookEditFragment.this.f64286u.m73457v().getValue().size()) {
                convertView.setVisibility(8);
                return convertView;
            }
            Parcelable parcelable = NoteBookEditFragment.this.f64286u.m73457v().getValue().get(position);
            if (parcelable instanceof PersonGroup) {
                textView2.setText("[" + NoteBookEditFragment.this.getString(C8207R.string.notebook_edit_persongroup) + "]");
                textView.setText(((PersonGroup) parcelable).getName());
                circleImageView.setVisibility(8);
                circleImageView2.setVisibility(0);
                circleImageView2.setBackgroundResource(C8207R.drawable.notebook_persongroup_icon);
            } else if (parcelable instanceof Group) {
                Group group = (Group) parcelable;
                textView2.setText("[" + NoteBookEditFragment.this.getString(C8207R.string.notebook_edit_group) + "]");
                textView.setText(group.getName());
                circleImageView.setVisibility(8);
                circleImageView2.setVisibility(0);
                circleImageView2.setBackgroundResource(0);
                C26119y.m106942q(NoteBookEditFragment.this.getContext(), ImageUrlBuilder.m98169l(group.getLogo()).m98180k(120).m98171b(), circleImageView2, C25727R.drawable.icon_user_head_portrait);
            } else if (parcelable instanceof ContactPersonInfo) {
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parcelable;
                textView2.setText("人");
                textView.setText(contactPersonInfo.getName());
                circleImageView.setVisibility(0);
                circleImageView2.setVisibility(8);
                C26119y.m106942q(NoteBookEditFragment.this.getContext(), contactPersonInfo.getPic(), circleImageView, C25727R.drawable.icon_user_head_portrait);
            } else if (parcelable instanceof ContactsDepartmentInfo) {
                ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) parcelable;
                textView2.setText("[" + NoteBookEditFragment.this.getString(C8207R.string.notebook_edit_persongroup) + "]");
                textView.setText(contactsDepartmentInfo.getName());
                circleImageView.setVisibility(8);
                circleImageView2.setVisibility(0);
                ComponentCallbacks2C5403c.m17354E(NoteBookEditFragment.this.getContext()).m17596x(circleImageView2);
                if (contactsDepartmentInfo.getCustom() == 1) {
                    circleImageView2.setImageResource(C8207R.drawable.ic_notebook_team);
                } else {
                    circleImageView2.setImageResource(C8207R.drawable.ic_notebook_department);
                }
            }
            convertView.findViewById(C8207R.id.icon_next).setOnClickListener(new a(parcelable));
            convertView.setVisibility(0);
            return convertView;
        }
    }

    /* renamed from: O9 */
    public final void m69990O9(boolean enable) {
        if (enable) {
            this.f64272g.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f64272g.setVisibility(0);
            this.f64272g.setClickable(true);
        } else {
            this.f64272g.setTextColor(Color.parseColor("#999999"));
            this.f64272g.setVisibility(0);
            this.f64272g.setClickable(false);
        }
    }

    /* renamed from: B9 */
    private void m69966B9() {
        this.f64270e.setText(this.f64286u.m73417E());
        if (this.f64286u.m73459x() == null || this.f64286u.m73459x().getCategory() != 5) {
            this.f64274i.setHint(getString(C8207R.string.bookCollections_createfolder_hint));
        } else {
            this.f64274i.setHint(getString(C8207R.string.heji_createfolder_hint));
        }
        this.f64274i.setFocusable(true);
        this.f64274i.setFocusableInTouchMode(true);
        this.f64274i.requestFocus();
        this.f64274i.setText(this.f64286u.m73460y().getName());
        EditText editText = this.f64274i;
        editText.setSelection(editText.length());
        this.f64271f.setTextSize(16.0f);
        this.f64271f.setTextColor(getResources().getColor(C8207R.color.account_gray));
        this.f64275j.setVisibility(8);
        this.f64276k.setText(getString(C8207R.string.note_saving));
        m69967C9();
        m69987G9();
        m69986F9();
        m69974N9();
        m69988K9();
        m69971I9();
        m69970H9();
    }

    /* renamed from: C9 */
    private void m69967C9() {
        this.f64282q.m107074y();
        this.f64282q.setHasMoreData(false);
        this.f64282q.m107217F(SwipeExpandableListView.f100625c0);
        this.f64282q.addHeaderView(this.f64285t, null, true);
        this.f64282q.setItemsCanFocus(true);
        this.f64282q.m107067A();
        C17890h c17890h = new C17890h();
        this.f64284s = c17890h;
        this.f64282q.setAdapter((BaseAdapter) c17890h);
    }

    /* renamed from: D9 */
    private void m69968D9() {
        this.f64272g.setOnClickListener(this);
        this.f64271f.setOnClickListener(this);
        this.f64273h.setOnClickListener(this);
        this.f64278m.setOnClickListener(this);
        this.f64279n.setOnClickListener(this);
        this.f64281p.setOnClickListener(this);
        this.f64280o.setOnClickListener(this);
        this.f64282q.setOnItemClickListener(this);
        this.f64274i.addTextChangedListener(new C17884b());
    }

    /* renamed from: H9 */
    private void m69970H9() {
        this.f64286u.m73422J();
    }

    /* renamed from: I9 */
    private void m69971I9() {
        try {
            this.f64286u.m73457v().observe(getViewLifecycleOwner(), new C17883a());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J9 */
    public void m69972J9() {
        C17890h c17890h = this.f64284s;
        if (c17890h != null) {
            c17890h.notifyDataSetChanged();
        }
    }

    /* renamed from: L9 */
    private void m69973L9() {
        if (TextUtils.isEmpty(this.f64286u.m73460y().getUsersGroupId()) && this.f64286u.m73416D().isEmpty()) {
            m69989M9();
            return;
        }
        if (this.f64286u.m73420H() == null && !this.f64286u.m73416D().isEmpty()) {
            m69998y9();
            return;
        }
        if (this.f64286u.m73420H() == null && this.f64286u.m73416D().isEmpty()) {
            this.f64286u.m73446i0("");
        }
        m69989M9();
    }

    /* renamed from: N9 */
    private void m69974N9() {
        this.f64272g.setText(getString(C8207R.string.note_Save));
        this.f64272g.setTextSize(16.0f);
        this.f64272g.setVisibility(0);
        try {
            this.f64286u.m73455t().observe(getViewLifecycleOwner(), new C17885c());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private void initView(final View view) {
        this.f64270e = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f64274i = (EditText) this.f64285t.findViewById(C8207R.id.editName);
        this.f64273h = (ImageView) this.f64285t.findViewById(C8207R.id.iv_delete);
        this.f64271f = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f64272g = (Button) view.findViewById(C8207R.id.btnRight);
        this.f64275j = view.findViewById(C8207R.id.pbWait);
        this.f64276k = (TextView) view.findViewById(C8207R.id.tvLoading);
        this.f64283r = this.f64285t.findViewById(C8207R.id.vgOpenStatus);
        this.f64277l = (RadioGroup) this.f64285t.findViewById(C8207R.id.rg_status);
        this.f64278m = (LinearLayout) this.f64285t.findViewById(C8207R.id.ll_personnal);
        this.f64281p = (LinearLayout) this.f64285t.findViewById(C8207R.id.ll_shareToFriend);
        this.f64279n = (LinearLayout) this.f64285t.findViewById(C8207R.id.ll_public);
        this.f64280o = (LinearLayout) this.f64285t.findViewById(C8207R.id.ll_share);
        this.f64282q = (SwipeListView) view.findViewById(C8207R.id.f26739lv);
        if (C39327a.f143039q) {
            this.f64281p.setVisibility(8);
            this.f64280o.setVisibility(8);
        }
        m69968D9();
    }

    /* renamed from: r9 */
    private void m69983r9() {
        this.f64277l.clearFocus();
        this.f64278m.clearFocus();
        this.f64279n.clearFocus();
        this.f64280o.clearFocus();
        this.f64281p.clearFocus();
    }

    /* renamed from: x9 */
    private int m69984x9() {
        int checkedRadioButtonId = this.f64277l.getCheckedRadioButtonId();
        if (checkedRadioButtonId == C8207R.id.rb_public_note) {
            return 3;
        }
        if (checkedRadioButtonId == C8207R.id.rb_share_note) {
            return 2;
        }
        return checkedRadioButtonId == C8207R.id.rb_shareToFriend_note ? 1 : 0;
    }

    /* renamed from: A9 */
    public void m69985A9() {
        C8162a.m31301a(this.f64274i);
    }

    /* renamed from: F9 */
    public final void m69986F9() {
        int openedState = this.f64286u.m73460y().getOpenedState();
        if (openedState == 0) {
            this.f64277l.check(C8207R.id.rb_personnal_note);
            return;
        }
        if (openedState == 1) {
            this.f64277l.check(C8207R.id.rb_shareToFriend_note);
        } else if (openedState == 2) {
            this.f64277l.check(C8207R.id.rb_share_note);
        } else if (openedState == 3) {
            this.f64277l.check(C8207R.id.rb_public_note);
        }
    }

    /* renamed from: G9 */
    public final void m69987G9() {
        if (this.f64286u.m73420H() != null) {
            this.f64283r.setVisibility(8);
        } else if (ServiceAppConfig.getCurConfig().getNotefolderIsPrivate() == 1) {
            this.f64283r.setVisibility(8);
        }
    }

    /* renamed from: K9 */
    public final void m69988K9() {
        this.f64286u.m73427O(this.f64274i.getText() == null ? "" : this.f64274i.getText().toString(), m69984x9(), this.f64277l.getCheckedRadioButtonId() == C8207R.id.rb_share_note);
    }

    /* renamed from: M9 */
    public final void m69989M9() {
        String strTrim = this.f64274i.getText() == null ? "" : this.f64274i.getText().toString().trim();
        this.f64275j.setVisibility(0);
        this.f64286u.m73431S(strTrim, m69984x9()).observe(this, new C17886d());
    }

    /* renamed from: P9 */
    public void m69991P9(final Object object) {
        new CustomerDialog(getActivity()).m24858C(C6759c.m24571b(C8207R.string.comment__delete_message)).m24864I(getString(C8207R.string.comment_cancle), null).m24869N(getString(C8207R.string.comment_delete), new DialogInterfaceOnClickListenerC17889g(object)).show();
    }

    /* renamed from: Q9 */
    public void m69992Q9(NoteBook noteBook) {
        this.f64286u.m73449m0(noteBook).observe(this, new C17887e());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 9814) {
            if (resultCode != -1 || data == null) {
                super.onActivityResult(requestCode, resultCode, data);
                return;
            }
            int intExtra = data.getIntExtra("isFromGroup", 0);
            if (intExtra == 2) {
                this.f64286u.m73452q(data.getParcelableArrayListExtra("selectPersonGroups"));
            } else if (intExtra == 1) {
                this.f64286u.m73451p(data.getParcelableArrayListExtra("selectedGroupItems"));
            } else if (intExtra == 3) {
                this.f64286u.m73453r(data.getParcelableArrayListExtra("selectedItems"));
            } else if (intExtra == 4) {
                this.f64286u.m73450o(data.getParcelableArrayListExtra("selectedDeptItems"));
            } else if (intExtra == 5) {
                ArrayList<Group> parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedGroupItems");
                ArrayList<ContactsDepartmentInfo> parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedDeptItems");
                this.f64286u.m73451p(parcelableArrayListExtra);
                this.f64286u.m73450o(parcelableArrayListExtra2);
            }
            m69988K9();
        }
    }

    /* renamed from: s9 */
    public void m69993s9(ContactsDepartmentInfo departmentInfo, Activity mActivity) {
        if (departmentInfo != null) {
            Intent intent = new Intent(mActivity, (Class<?>) ContactsPersonActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable("dept", departmentInfo);
            intent.putExtras(bundle);
            mActivity.startActivity(intent);
        }
    }

    /* renamed from: t9 */
    public void m69994t9(Group group, Activity mActivity) {
        if (group != null) {
            Bundle bundle = new Bundle();
            bundle.putString("groupId", group.getId());
            C8107h.m31046a(mActivity, GroupMemberFragment.class, bundle);
        }
    }

    /* renamed from: u9 */
    public void m69995u9(PersonGroup personGroup, Activity mActivity) {
        if (personGroup != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("personGroup", personGroup);
            bundle.putBoolean("isShowAll", false);
            C8107h.m31046a(mActivity, PersonGroupMemberFragment.class, bundle);
        }
    }

    /* renamed from: v9 */
    public void m69996v9(ContactPersonInfo contactPersonInfo, Activity mActivity) {
        if (contactPersonInfo != null) {
            mActivity.startActivity(C24702w.m101054a(mActivity, contactPersonInfo.getPuid()));
        }
    }

    /* renamed from: y9 */
    public void m69998y9() {
        if (this.f64286u.m73416D().size() > 100) {
            C6518a.m23606k(getActivity(), "共享给个人人数超过限制，建议去创建分组").m23623s();
        } else {
            this.f64275j.setVisibility(0);
            this.f64286u.m73418F().observe(this, new C17888f());
        }
    }

    /* renamed from: z9 */
    public void m69999z9(Fragment fragment, int requestCode) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("selectedGroupItems", (ArrayList) this.f64286u.m73414B());
        bundle.putParcelableArrayList("selectPersonGroups", (ArrayList) this.f64286u.m73415C());
        bundle.putParcelableArrayList("selectedItems", (ArrayList) this.f64286u.m73416D());
        bundle.putParcelableArrayList("selectedDeptItems", (ArrayList) this.f64286u.m73413A());
        bundle.putString(C17342n.f61941v, this.f64286u.m73419G());
        C8107h.m31050e(fragment, NoteBookSelectContactFragment.class, bundle, requestCode);
    }

    /* renamed from: E9 */
    private void m69969E9() {
        int i11;
        NoteBook noteBook;
        double d11;
        NoteBook noteBook2;
        NoteBook noteBook3;
        int i12;
        Params params;
        Bundle arguments = getArguments();
        boolean z11 = false;
        if (arguments != null && (params = (Params) arguments.getParcelable("params")) != null) {
            noteBook = params.noteBook;
            noteBook2 = params.pNoteBook;
            noteBook3 = params.hejiNoteBook;
            i11 = params.openedState;
            i12 = params.from;
            d11 = params.sort;
        } else {
            i11 = -1;
            noteBook = null;
            d11 = 0.0d;
            noteBook2 = null;
            noteBook3 = null;
            i12 = 0;
        }
        if (noteBook == null) {
            noteBook = new NoteBook();
            noteBook.setName("");
            if (i11 <= 0) {
                i11 = 0;
            }
            noteBook.setOpenedState(i11);
        } else {
            z11 = true;
        }
        if (noteBook2 != null) {
            noteBook.setOpenedState(noteBook2.getOpenedState());
        }
        int openedState = noteBook.getOpenedState();
        String usersGroupId = noteBook.getUsersGroupId();
        this.f64286u.m73433U(z11);
        this.f64286u.m73434V(i12);
        this.f64286u.m73439a0(openedState);
        this.f64286u.m73437Y(noteBook);
        this.f64286u.m73436X(noteBook3);
        this.f64286u.m73447j0(noteBook2);
        this.f64286u.m73446i0(usersGroupId);
        this.f64286u.m73438Z(d11);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f64286u = (NoteBookEditModel) new ViewModelProvider(this).get(NoteBookEditModel.class);
        m69969E9();
        m69966B9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f64271f)) {
            m69985A9();
            getActivity().setResult(0);
            getActivity().finish();
        } else if (v11.equals(this.f64272g)) {
            m69973L9();
        } else if (v11.equals(this.f64273h)) {
            this.f64274i.setText("");
            this.f64274i.setSelection(0);
        } else if (v11.getId() == C8207R.id.ll_personnal) {
            this.f64277l.check(C8207R.id.rb_personnal_note);
            m69985A9();
            this.f64286u.clear();
            m69988K9();
            m69983r9();
        } else if (v11.getId() == C8207R.id.ll_public) {
            this.f64277l.check(C8207R.id.rb_public_note);
            m69985A9();
            this.f64286u.clear();
            m69988K9();
            m69983r9();
        } else if (v11.getId() == C8207R.id.ll_shareToFriend) {
            this.f64277l.check(C8207R.id.rb_shareToFriend_note);
            m69985A9();
            this.f64286u.clear();
            m69988K9();
            m69983r9();
        } else if (v11.getId() == C8207R.id.ll_share) {
            this.f64277l.check(C8207R.id.rb_share_note);
            m69985A9();
            m69999z9(this, 9814);
            this.f64286u.m73429Q();
            m69988K9();
            m69983r9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_notebook_edit, container, false);
        this.f64285t = inflater.inflate(C8207R.layout.fragment_notebook_edit_header, (ViewGroup) null);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        Object itemAtPosition = parent.getItemAtPosition(position);
        if (itemAtPosition != null && getActivity() != null) {
            this.f64282q.m107220N();
            if (itemAtPosition instanceof PersonGroup) {
                m69995u9((PersonGroup) itemAtPosition, getActivity());
            } else if (itemAtPosition instanceof Group) {
                m69994t9((Group) itemAtPosition, getActivity());
            } else if (itemAtPosition instanceof ContactPersonInfo) {
                m69996v9((ContactPersonInfo) itemAtPosition, getActivity());
            } else if (itemAtPosition instanceof ContactsDepartmentInfo) {
                m69993s9((ContactsDepartmentInfo) itemAtPosition, getActivity());
            }
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initView(view);
    }

    /* renamed from: w9 */
    public void m69997w9() {
        getActivity().setResult(-1, new Intent());
        getActivity().finish();
    }
}
