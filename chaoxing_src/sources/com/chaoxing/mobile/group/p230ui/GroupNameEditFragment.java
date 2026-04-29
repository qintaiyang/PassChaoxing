package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8744l2;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupImage;
import com.chaoxing.mobile.group.LearningCommunity;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.viewmodel.TopicListViewModel;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupNameEditFragment extends ChangeAvatarBaseFragmet implements View.OnClickListener {

    /* renamed from: P */
    public static final int f52105P = 6;

    /* renamed from: Q */
    public static final int f52106Q = 65456;

    /* renamed from: A */
    public EditText f52107A;

    /* renamed from: B */
    public View f52108B;

    /* renamed from: C */
    public EditText f52109C;

    /* renamed from: D */
    public View f52110D;

    /* renamed from: E */
    public GroupAvatar f52111E;

    /* renamed from: F */
    public ImageView f52112F;

    /* renamed from: G */
    public Group f52113G;

    /* renamed from: H */
    public String f52114H;

    /* renamed from: I */
    public String f52115I;

    /* renamed from: J */
    public InputMethodManager f52116J;

    /* renamed from: K */
    public Uri f52117K;

    /* renamed from: N */
    public TopicListViewModel f52120N;

    /* renamed from: t */
    public Activity f52123t;

    /* renamed from: u */
    public LoaderManager f52124u;

    /* renamed from: v */
    public Bundle f52125v;

    /* renamed from: w */
    public TextView f52126w;

    /* renamed from: x */
    public Button f52127x;

    /* renamed from: y */
    public Button f52128y;

    /* renamed from: z */
    public ImageView f52129z;

    /* renamed from: s */
    public int f52122s = 25;

    /* renamed from: L */
    public boolean f52118L = true;

    /* renamed from: M */
    public boolean f52119M = true;

    /* renamed from: O */
    public DataLoader.OnCompleteListener f52121O = new C14935c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupNameEditFragment$a */
    public class C14933a implements TextWatcher {
        public C14933a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String strTrim = s11.toString().trim();
            if (strTrim.length() > 25) {
                GroupNameEditFragment.this.f52107A.setText(strTrim.substring(0, 25));
                GroupNameEditFragment.this.f52107A.setSelection(25);
                C6518a.m23606k(GroupNameEditFragment.this.f52123t, String.format(GroupNameEditFragment.this.getString(C8207R.string.group_interduce_message), 25)).m23623s();
            }
            if (C26115u.m106829l(strTrim)) {
                GroupNameEditFragment.this.f52129z.setVisibility(8);
            } else if (GroupNameEditFragment.this.f52129z.getVisibility() == 8) {
                GroupNameEditFragment.this.f52129z.setVisibility(0);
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupNameEditFragment$b */
    public class C14934b implements TextWatcher {
        public C14934b() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            String strTrim = s11.toString().trim();
            if (strTrim.length() > 200) {
                GroupNameEditFragment.this.f52109C.setText(strTrim.substring(0, 200));
                GroupNameEditFragment.this.f52109C.setSelection(200);
                C6518a.m23606k(GroupNameEditFragment.this.f52123t, String.format(GroupNameEditFragment.this.getString(C8207R.string.group_interduce_message), 200)).m23623s();
            }
            if (C26115u.m106829l(strTrim)) {
                GroupNameEditFragment.this.f52112F.setVisibility(4);
            } else if (GroupNameEditFragment.this.f52112F.getVisibility() == 8) {
                GroupNameEditFragment.this.f52112F.setVisibility(0);
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupNameEditFragment$c */
    public class C14935c implements DataLoader.OnCompleteListener {
        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            if (loaderId == 6) {
                DataParser.parseResultStatus(context, result);
            } else {
                if (loaderId != 65456) {
                    return;
                }
                DataParser.parseResultStatus(context, result);
            }
        }

        public C14935c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupNameEditFragment$d */
    public class C14936d implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ String f52133a;

        public C14936d(final String val$finalBbsid) {
            this.f52133a = val$finalBbsid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            GroupNameEditFragment.this.f52120N.m61686f(GroupNameEditFragment.this.getContext(), uriFile, this.f52133a, GroupNameEditFragment.this.f52113G.getId());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupNameEditFragment$e */
    public class C14937e implements Observer<Result> {
        public C14937e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            GroupNameEditFragment.this.m57889T9(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupNameEditFragment$f */
    public class C14938f implements GroupManager.InterfaceC13817p {
        public C14938f() {
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13817p
        /* renamed from: a */
        public boolean mo53089a(Group dull, Group edge) {
            if (dull == null) {
                return false;
            }
            dull.setLogo_img(edge.getLogo_img());
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupNameEditFragment$g */
    public class C14939g implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f52137a;

        /* renamed from: b */
        public HashMap<String, File> f52138b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupNameEditFragment$g$a */
        public class a implements GroupManager.InterfaceC13817p {
            public a() {
            }

            @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13817p
            /* renamed from: a */
            public boolean mo53089a(Group dull, Group edge) {
                if (dull == null) {
                    return false;
                }
                dull.setLogo_img(edge.getLogo_img());
                return true;
            }
        }

        public C14939g() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 == 6) {
                DataLoader dataLoader = new DataLoader(GroupNameEditFragment.this.f52123t, args);
                dataLoader.setOnCompleteListener(GroupNameEditFragment.this.f52121O);
                return dataLoader;
            }
            if (id2 != 65456) {
                return null;
            }
            args.putSerializable("fieldsMap", this.f52137a);
            args.putSerializable("filesMap", this.f52138b);
            DataLoader dataLoader2 = new DataLoader(GroupNameEditFragment.this.f52123t, args);
            dataLoader2.setOnCompleteListener(GroupNameEditFragment.this.f52121O);
            return dataLoader2;
        }

        public C14939g(HashMap<String, String> fieldsMap, HashMap<String, File> filesMap) {
            this.f52137a = fieldsMap;
            this.f52138b = filesMap;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x00b9  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00bd  */
        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            String str;
            int id2 = loader.getId();
            GroupNameEditFragment.this.f52124u.destroyLoader(id2);
            GroupNameEditFragment.this.f52108B.setVisibility(8);
            boolean z11 = true;
            if (data.getStatus() == 1) {
                if (id2 == 6) {
                    GroupNameEditFragment.this.f52118L = true;
                    if (GroupNameEditFragment.this.f52114H != null) {
                        GroupNameEditFragment.this.f52113G.setName(GroupNameEditFragment.this.f52114H);
                    }
                    if (GroupNameEditFragment.this.f52115I != null) {
                        GroupNameEditFragment.this.f52113G.setIntroduce(GroupNameEditFragment.this.f52115I);
                    }
                    List<LearningCommunity> extendItem = GroupNameEditFragment.this.f52113G.getExtendItem();
                    if (extendItem != null) {
                        for (LearningCommunity learningCommunity : extendItem) {
                            int type = learningCommunity.getType();
                            C6335d.m22919d().mo22935D("l = " + learningCommunity.toString());
                            if (type == 6) {
                                break;
                            }
                        }
                        z11 = false;
                        C8744l2 c8744l2M33520e = C8744l2.m33520e(GroupNameEditFragment.this.f52123t);
                        String id3 = GroupNameEditFragment.this.f52113G.getId();
                        String name = GroupNameEditFragment.this.f52113G.getName();
                        if (!z11) {
                            str = "6";
                        } else {
                            str = "";
                        }
                        c8744l2M33520e.m33527j(id3, name, str);
                        C6518a.m23606k(GroupNameEditFragment.this.f52123t, data.getMessage()).m23623s();
                    } else {
                        z11 = false;
                        C8744l2 c8744l2M33520e2 = C8744l2.m33520e(GroupNameEditFragment.this.f52123t);
                        String id32 = GroupNameEditFragment.this.f52113G.getId();
                        String name2 = GroupNameEditFragment.this.f52113G.getName();
                        if (!z11) {
                        }
                        c8744l2M33520e2.m33527j(id32, name2, str);
                        C6518a.m23606k(GroupNameEditFragment.this.f52123t, data.getMessage()).m23623s();
                    }
                } else if (id2 == 65456) {
                    GroupNameEditFragment.this.f52119M = true;
                    try {
                        GroupImage groupImageM57884V9 = GroupNameEditFragment.this.m57884V9(new JSONObject(data.getRawData()).optJSONObject("data").getString("logo"));
                        if (groupImageM57884V9 != null) {
                            GroupNameEditFragment.this.f52113G.setLogo_img(groupImageM57884V9);
                            GroupManager.m53092I(GroupNameEditFragment.this.f52123t).m53153r0(GroupNameEditFragment.this.f52123t, GroupNameEditFragment.this.f52113G, new a());
                        }
                    } catch (Exception unused) {
                    }
                }
                if (GroupNameEditFragment.this.f52118L && GroupNameEditFragment.this.f52119M) {
                    Intent intent = new Intent();
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("group", GroupNameEditFragment.this.f52113G);
                    intent.putExtra("data", bundle);
                    GroupNameEditFragment.this.f52123t.setResult(-1, intent);
                    GroupNameEditFragment.this.f52123t.finish();
                    return;
                }
                return;
            }
            String message = data.getMessage();
            if (C26117w.m106865q(message)) {
                message = "抱歉，小组信息修改失败~~(>_<)~~，请稍后再试";
            }
            C6518a.m23606k(GroupNameEditFragment.this.f52123t, message).m23623s();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: S9 */
    public final void m57888S9(String groupName, String newInstruction) {
        String bbsid;
        this.f52118L = false;
        this.f52124u.destroyLoader(6);
        this.f52108B.setVisibility(0);
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        Group group = this.f52113G;
        if (group == null) {
            bbsid = "";
        } else if (TextUtils.isEmpty(group.getBbsid())) {
            arrayList.add(new BasicNameValuePair("id", this.f52113G.getId()));
            bbsid = "";
        } else {
            bbsid = this.f52113G.getBbsid();
            arrayList.add(new BasicNameValuePair("bbsid", bbsid));
        }
        if (groupName != null) {
            arrayList.add(new BasicNameValuePair("name", groupName));
        }
        if (newInstruction != null) {
            arrayList.add(new BasicNameValuePair("introduce", newInstruction));
        }
        arrayList.add(new BasicNameValuePair("puid", AccountManager.m97946E().m97969F().getPuid()));
        bundle.putString("apiUrl", C21883s.m87104id(arrayList, bbsid));
        this.f52124u.initLoader(6, bundle, new C14939g());
    }

    /* renamed from: Z9 */
    public final void m57893Z9() {
        this.f52119M = false;
        this.f52124u.destroyLoader(65456);
        this.f52108B.setVisibility(0);
        Group group = this.f52113G;
        UriFile.factory().mo22841d().mo22828a(getContext(), this.f52117K).observe(this, new C14936d((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52113G.getBbsid()));
        this.f52120N.m61683c().observe(this, new C14937e());
    }

    /* renamed from: W9 */
    private void m57885W9() {
        if (this.f52113G.getLogo_img() != null) {
            this.f52111E.setImage(this.f52113G.getLogo_img().getLitimg());
        } else {
            this.f52111E.setImage(this.f52113G.getPhotoList());
        }
    }

    private void initView(View view) {
        TextView textView = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f52126w = textView;
        textView.setText(getString(C8207R.string.edit_group_info_title));
        EditText editText = (EditText) view.findViewById(C8207R.id.editGroupName);
        this.f52107A = editText;
        editText.requestFocus();
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.iv_delete);
        this.f52129z = imageView;
        imageView.setOnClickListener(this);
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f52127x = button;
        button.setOnClickListener(this);
        Button button2 = (Button) view.findViewById(C8207R.id.btnRight);
        this.f52128y = button2;
        button2.setText(C8207R.string.btn_right_save);
        this.f52128y.setTextColor(getResources().getColor(C8207R.color.user_change_btn));
        this.f52128y.setTextSize(16.0f);
        this.f52128y.setVisibility(0);
        this.f52128y.setOnClickListener(this);
        View viewFindViewById = view.findViewById(C8207R.id.pbWait);
        this.f52108B = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f52109C = (EditText) view.findViewById(C8207R.id.groupIntroduct);
        View viewFindViewById2 = view.findViewById(C8207R.id.rlAvatar);
        this.f52110D = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        GroupAvatar groupAvatar = (GroupAvatar) view.findViewById(C8207R.id.ivAvatar);
        this.f52111E = groupAvatar;
        groupAvatar.setImageResource(C8207R.drawable.default_group_head);
        ImageView imageView2 = (ImageView) view.findViewById(C8207R.id.ivIntroductlear);
        this.f52112F = imageView2;
        imageView2.setOnClickListener(this);
        this.f52107A.addTextChangedListener(new C14933a());
        this.f52109C.addTextChangedListener(new C14934b());
        Group group = this.f52113G;
        if (group != null) {
            this.f52107A.setText(group.getName());
            EditText editText2 = this.f52107A;
            editText2.setSelection(editText2.getText().length());
            if (!C26117w.m106865q(this.f52113G.getIntroduce())) {
                this.f52109C.setText(this.f52113G.getIntroduce());
            }
            m57885W9();
        }
        this.f52107A.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.chaoxing.mobile.group.ui.v0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z11) {
                C6784m.m24778n(this.f56724a.f52129z, z11 ? 0 : 4);
            }
        });
        this.f52109C.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.chaoxing.mobile.group.ui.w0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z11) {
                C6784m.m24778n(this.f56746a.f52112F, z11 ? 0 : 4);
            }
        });
        this.f52112F.setVisibility(4);
    }

    /* renamed from: T9 */
    public final void m57889T9(Result data) {
        this.f52119M = true;
        try {
            GroupImage groupImageM57884V9 = m57884V9(new JSONObject(data.getRawData()).optJSONObject("data").getString("logo"));
            if (groupImageM57884V9 != null) {
                this.f52113G.setLogo_img(groupImageM57884V9);
                GroupManager.m53092I(this.f52123t).m53153r0(this.f52123t, this.f52113G, new C14938f());
            }
        } catch (Exception unused) {
        }
        if (this.f52118L && this.f52119M) {
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putParcelable("group", this.f52113G);
            intent.putExtra("data", bundle);
            this.f52123t.setResult(-1, intent);
            this.f52123t.finish();
        }
    }

    /* renamed from: U9 */
    public void m57890U9() {
        this.f52116J.hideSoftInputFromWindow(this.f52107A.getWindowToken(), 0);
    }

    /* renamed from: X9 */
    public void m57891X9(Uri uri) {
        if (uri == null) {
            return;
        }
        this.f52111E.setImage(uri);
    }

    /* renamed from: Y9 */
    public final void m57892Y9() {
        this.f52114H = this.f52107A.getText().toString().trim();
        this.f52115I = this.f52109C.getText().toString().trim();
        String introduce = this.f52113G.getIntroduce() == null ? "" : this.f52113G.getIntroduce();
        if (C26117w.m106852d(this.f52114H, this.f52113G.getName()) && C26117w.m106852d(this.f52115I, introduce) && this.f52117K == null) {
            m57890U9();
            this.f52123t.finish();
            return;
        }
        if (C26115u.m106829l(this.f52114H)) {
            C6518a.m23606k(this.f52123t, "小组名不能为空").m23623s();
            return;
        }
        if (C26117w.m106852d(this.f52114H, this.f52113G.getName())) {
            this.f52114H = null;
        }
        if (C26117w.m106852d(this.f52115I, introduce)) {
            this.f52115I = null;
        }
        String str = this.f52114H;
        if (str != null || this.f52115I != null) {
            m57888S9(str, this.f52115I);
        }
        if (this.f52117K != null) {
            m57893Z9();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* renamed from: V9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GroupImage m57884V9(String logoUrl) throws NumberFormatException {
        int i11;
        String[] strArrSplit;
        String[] strArrSplit2;
        if (C26117w.m106865q(logoUrl)) {
            return null;
        }
        GroupImage groupImage = new GroupImage();
        String[] strArrSplit3 = logoUrl.substring(logoUrl.lastIndexOf("?")).split("&");
        if (strArrSplit3.length > 0 && (strArrSplit2 = strArrSplit3[0].split("=")) != null && strArrSplit2.length > 1) {
            String str = strArrSplit2[1];
            if (!C26117w.m106865q(str)) {
                i11 = Integer.parseInt(str);
            }
        } else {
            i11 = 1024;
        }
        if (strArrSplit3.length > 1 && (strArrSplit = strArrSplit3[1].split("=")) != null && strArrSplit.length > 1) {
            String str2 = strArrSplit[1];
            if (!C26117w.m106865q(str2)) {
                i11 = Integer.parseInt(str2);
            }
        }
        groupImage.setImgUrl(logoUrl);
        groupImage.setWidth(i11);
        groupImage.setHeight(1024);
        groupImage.setLitimg(logoUrl);
        groupImage.setLitWidth(i11);
        groupImage.setLitHeight(1024);
        return groupImage;
    }

    @Override // com.chaoxing.mobile.group.p230ui.ChangeAvatarBaseFragmet, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f52123t = activity;
        this.f52124u = getLoaderManager();
        this.f52116J = (InputMethodManager) this.f52123t.getApplicationContext().getSystemService("input_method");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f52127x)) {
            m57890U9();
            this.f52123t.finish();
        } else if (v11.equals(this.f52128y)) {
            if (this.f52113G == null) {
                C6518a.m23606k(this.f52123t, "获取小组信息失败").m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else {
                m57890U9();
                m57892Y9();
            }
        } else if (v11.equals(this.f52129z)) {
            this.f52107A.setText("");
        } else if (v11.equals(this.f52110D)) {
            m57890U9();
            m56489t9(this.f52113G.getLogo_img().getLitimg());
        } else if (v11.equals(this.f52112F)) {
            this.f52109C.setText("");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_group_edite, container, false);
        Bundle arguments = getArguments();
        this.f52125v = arguments;
        if (arguments != null) {
            this.f52113G = (Group) arguments.getParcelable("group");
        }
        this.f52120N = (TopicListViewModel) new ViewModelProvider(this).get(TopicListViewModel.class);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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

    @Override // com.chaoxing.mobile.group.p230ui.ChangeAvatarBaseFragmet
    /* renamed from: w9 */
    public void mo53564w9(Uri uri) {
        m57891X9(uri);
        this.f52117K = uri;
    }
}
