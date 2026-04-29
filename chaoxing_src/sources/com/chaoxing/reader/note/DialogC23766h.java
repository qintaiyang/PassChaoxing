package com.chaoxing.reader.note;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.reader.util.C23892q;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.note.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DialogC23766h extends Dialog {

    /* renamed from: z */
    public static final String[] f88910z = {"", "封面页", "书名页", "版权页", "前言页", "目录页", "正文页", "插页", "附录页", "封底页"};

    /* renamed from: a */
    public Context f88911a;

    /* renamed from: b */
    public RadioButton f88912b;

    /* renamed from: c */
    public RadioButton f88913c;

    /* renamed from: d */
    public Button f88914d;

    /* renamed from: e */
    public Button f88915e;

    /* renamed from: f */
    public View.OnClickListener f88916f;

    /* renamed from: g */
    public View.OnClickListener f88917g;

    /* renamed from: h */
    public View.OnClickListener f88918h;

    /* renamed from: i */
    public EditText f88919i;

    /* renamed from: j */
    public EditText f88920j;

    /* renamed from: k */
    public EditText f88921k;

    /* renamed from: l */
    public C23765g f88922l;

    /* renamed from: m */
    public TextView f88923m;

    /* renamed from: n */
    public TextView f88924n;

    /* renamed from: o */
    public PopupWindow f88925o;

    /* renamed from: p */
    public int f88926p;

    /* renamed from: q */
    public int f88927q;

    /* renamed from: r */
    public int f88928r;

    /* renamed from: s */
    public int f88929s;

    /* renamed from: t */
    public int f88930t;

    /* renamed from: u */
    public int f88931u;

    /* renamed from: v */
    public HashMap<Integer, Integer> f88932v;

    /* renamed from: w */
    public int f88933w;

    /* renamed from: x */
    public CompoundButton.OnCheckedChangeListener f88934x;

    /* renamed from: y */
    public CompoundButton.OnCheckedChangeListener f88935y;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.h$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC23766h.this.m96213y(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.h$b */
    public class b implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ ListView f88937a;

        public b(final ListView val$lvPageTypes) {
            this.f88937a = val$lvPageTypes;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            Map map = (Map) this.f88937a.getAdapter().getItem(position);
            DialogC23766h.this.f88919i.setText((CharSequence) map.get("pageType"));
            DialogC23766h.this.f88926p = ((Integer) map.get("pageTypeI")).intValue();
            if (DialogC23766h.this.f88926p != 6) {
                DialogC23766h.this.f88923m.setVisibility(8);
                DialogC23766h.this.f88924n.setVisibility(8);
            } else {
                DialogC23766h.this.f88924n.setVisibility(0);
                DialogC23766h.this.f88923m.setVisibility(0);
            }
            DialogC23766h.this.f88925o.dismiss();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.h$c */
    public class c implements CompoundButton.OnCheckedChangeListener {
        public c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                DialogC23766h.this.m96207s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.h$d */
    public class d implements CompoundButton.OnCheckedChangeListener {
        public d() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                DialogC23766h.this.m96206r();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.h$e */
    public class e implements TextWatcher {

        /* renamed from: a */
        public int f88941a;

        /* renamed from: b */
        public int f88942b;

        /* renamed from: c */
        public int f88943c;

        /* renamed from: d */
        public int f88944d;

        public e(int spage, int epage) {
            this.f88943c = spage;
            this.f88944d = epage;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) throws NumberFormatException {
            if (s11 != null) {
                this.f88941a = DialogC23766h.this.f88920j.getSelectionStart();
                this.f88942b = DialogC23766h.this.f88920j.getSelectionEnd();
                String strTrim = s11.toString().trim();
                if (strTrim == null || strTrim.length() <= 0) {
                    return;
                }
                int i11 = Integer.parseInt(strTrim);
                if (i11 > this.f88944d || i11 < this.f88943c) {
                    s11.delete(this.f88941a - 1, this.f88942b);
                    int i12 = this.f88941a;
                    DialogC23766h.this.f88920j.setText(s11);
                    DialogC23766h.this.f88920j.setSelection(i12);
                    C6518a.m23605j(DialogC23766h.this.f88911a, C25727R.string.input_page_no_error).m23623s();
                }
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    public DialogC23766h(Context context) {
        super(context);
        this.f88926p = 6;
        this.f88934x = new c();
        this.f88935y = new d();
    }

    /* renamed from: k */
    public final int m96199k(int pageType, int pageNum) {
        int iIntValue = this.f88932v.get(Integer.valueOf(pageType)).intValue();
        if (pageNum <= 0 || pageNum > iIntValue) {
            return iIntValue;
        }
        return 0;
    }

    /* renamed from: l */
    public final boolean m96200l(String str) {
        return Pattern.compile("^[1-9]\\d*$").matcher(str).matches();
    }

    /* renamed from: m */
    public final boolean m96201m(int pageNum) {
        return pageNum >= this.f88928r && pageNum <= this.f88929s;
    }

    /* renamed from: n */
    public final List<Map<String, Object>> m96202n() {
        ArrayList arrayList = new ArrayList();
        if (this.f88932v != null && f88910z != null) {
            int i11 = 1;
            while (true) {
                String[] strArr = f88910z;
                if (i11 >= strArr.length) {
                    break;
                }
                if (this.f88932v.get(Integer.valueOf(i11)) != null && this.f88932v.get(Integer.valueOf(i11)).intValue() > 0 && i11 != 7) {
                    HashMap map = new HashMap();
                    map.put("pageType", strArr[i11]);
                    map.put("pageTypeI", Integer.valueOf(i11));
                    arrayList.add(map);
                }
                i11++;
            }
        }
        return arrayList;
    }

    /* renamed from: o */
    public C23765g m96203o() {
        return this.f88922l;
    }

    /* renamed from: p */
    public void m96204p() {
        C23765g c23765g = this.f88922l;
        if (c23765g == null) {
            return;
        }
        if (c23765g.m96180h() != 3) {
            if (this.f88922l.m96180h() == 0) {
                m96206r();
                this.f88921k.setText(this.f88922l.m96181i());
                return;
            }
            return;
        }
        m96207s();
        if (this.f88922l.m96178f() <= 0) {
            return;
        }
        int iM96178f = this.f88922l.m96178f();
        this.f88926p = iM96178f;
        this.f88919i.setText(f88910z[iM96178f]);
        this.f88920j.setText(String.valueOf(this.f88922l.m96177e()));
    }

    /* renamed from: q */
    public final void m96205q() {
        this.f88912b = (RadioButton) findViewById(C25727R.id.rbtnInnerLink);
        this.f88913c = (RadioButton) findViewById(C25727R.id.rbtnHttpLink);
        this.f88914d = (Button) findViewById(C25727R.id.btnNoteLinkEditOK);
        this.f88915e = (Button) findViewById(C25727R.id.btnNoteLinkEditCancle);
        this.f88920j = (EditText) findViewById(C25727R.id.etPageNo);
        this.f88919i = (EditText) findViewById(C25727R.id.etPageType);
        this.f88921k = (EditText) findViewById(C25727R.id.etHttpLink);
        this.f88923m = (TextView) findViewById(C25727R.id.page_range);
        this.f88924n = (TextView) findViewById(C25727R.id.page_info_range);
    }

    /* renamed from: r */
    public final void m96206r() {
        this.f88912b.setChecked(false);
        this.f88912b.setTextColor(this.f88930t);
        this.f88919i.setTextColor(this.f88930t);
        this.f88920j.setTextColor(this.f88930t);
        this.f88913c.setTextColor(this.f88931u);
        this.f88921k.setTextColor(this.f88931u);
        this.f88921k.setEnabled(true);
        this.f88919i.setEnabled(false);
        this.f88920j.setEnabled(false);
        this.f88927q = 0;
    }

    /* renamed from: s */
    public final void m96207s() {
        this.f88928r = this.f88933w;
        int iIntValue = this.f88932v.get(Integer.valueOf(this.f88926p)).intValue();
        int i11 = this.f88928r;
        int i12 = (iIntValue + i11) - 1;
        this.f88929s = i12;
        if (i11 > 1) {
            this.f88929s = i12 - i11;
            this.f88920j.setText("" + this.f88928r);
        }
        this.f88923m.setText(this.f88928r + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.f88929s);
        this.f88920j.addTextChangedListener(new e(this.f88928r, this.f88929s));
        this.f88913c.setChecked(false);
        this.f88913c.setTextColor(this.f88930t);
        this.f88921k.setTextColor(this.f88930t);
        this.f88912b.setTextColor(this.f88931u);
        this.f88919i.setTextColor(this.f88931u);
        this.f88920j.setTextColor(this.f88931u);
        this.f88921k.setEnabled(false);
        this.f88919i.setEnabled(true);
        this.f88920j.setEnabled(true);
        this.f88927q = 3;
    }

    /* renamed from: t */
    public void m96208t(C23765g noteLink) {
        this.f88922l = noteLink;
    }

    /* renamed from: u */
    public boolean m96209u() {
        if (this.f88922l == null) {
            return false;
        }
        int i11 = this.f88927q;
        if (i11 != 3) {
            if (i11 == 0) {
                String string = this.f88921k.getText().toString();
                if (string == null || string.equals("")) {
                    C6518a.m23605j(this.f88911a, C25727R.string.note_url_not_null).m23623s();
                } else {
                    if (!string.startsWith("http://")) {
                        C6518a.m23605j(this.f88911a, C25727R.string.note_url_format_error).m23623s();
                        return false;
                    }
                    this.f88922l.m96187o(this.f88927q);
                    this.f88922l.m96188p(string);
                }
            }
            return false;
        }
        String string2 = this.f88920j.getText().toString();
        if (string2 == null || string2.equals("")) {
            C6518a.m23605j(this.f88911a, C25727R.string.note_pageno_not_null).m23623s();
            return false;
        }
        if (!m96200l(string2)) {
            C6518a.m23605j(this.f88911a, C25727R.string.note_pageno_positive_integer).m23623s();
            return false;
        }
        int iM97222b = C23892q.m97222b(string2);
        int i12 = this.f88926p;
        if (i12 != 6) {
            int iM96199k = m96199k(i12, iM97222b);
            if (iM96199k != 0) {
                Context context = this.f88911a;
                C6518a.m23606k(context, context.getString(C25727R.string.note_pageno_range_error, f88910z[this.f88926p], Integer.valueOf(iM96199k))).m23623s();
                return false;
            }
        } else if (!m96201m(iM97222b)) {
            Context context2 = this.f88911a;
            C6518a.m23606k(context2, context2.getString(C25727R.string.note_page_range_error, Integer.valueOf(this.f88928r), Integer.valueOf(this.f88929s))).m23623s();
            return false;
        }
        this.f88922l.m96187o(this.f88927q);
        this.f88922l.m96185m(this.f88926p);
        this.f88922l.m96184l(iM97222b);
        return true;
    }

    /* renamed from: v */
    public void m96210v(View.OnClickListener listener) {
        this.f88917g = listener;
    }

    /* renamed from: w */
    public void m96211w(View.OnClickListener listener) {
        this.f88916f = listener;
    }

    /* renamed from: x */
    public void m96212x(HashMap<Integer, Integer> pageInfo, int startPage) {
        this.f88932v = pageInfo;
        this.f88933w = startPage;
    }

    /* renamed from: y */
    public void m96213y(View v11) {
        PopupWindow popupWindow = this.f88925o;
        if (popupWindow == null || !popupWindow.isShowing()) {
            View viewInflate = LayoutInflater.from(this.f88911a).inflate(C25727R.layout.book_note_link_pagetypes_popup, (ViewGroup) null);
            ListView listView = (ListView) viewInflate.findViewById(C25727R.id.lvNoteLinkPageTypes);
            listView.setAdapter((ListAdapter) new SimpleAdapter(this.f88911a, m96202n(), C25727R.layout.book_note_link_edit_pagetype_item, new String[]{"pageType"}, new int[]{C25727R.id.tvText}));
            listView.setOnItemClickListener(new b(listView));
            this.f88925o = new PopupWindow(viewInflate, -2, -2);
            this.f88925o.setBackgroundDrawable(new ColorDrawable(686869));
            this.f88925o.setFocusable(true);
            this.f88925o.setOutsideTouchable(false);
            this.f88925o.showAsDropDown(v11);
            C6778g.m24682d().m24684b(this.f88925o);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.book_note_edit_link);
        m96205q();
        this.f88930t = this.f88911a.getResources().getColor(C25727R.color.link_edit_text_content_disable);
        this.f88931u = this.f88911a.getResources().getColor(C25727R.color.link_edit_text_content);
        this.f88913c.setOnCheckedChangeListener(this.f88935y);
        this.f88912b.setOnCheckedChangeListener(this.f88934x);
        this.f88915e.setOnClickListener(this.f88917g);
        this.f88914d.setOnClickListener(this.f88916f);
        this.f88912b.setChecked(true);
        this.f88919i.setOnClickListener(new a());
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        m96204p();
    }

    public DialogC23766h(Context context, int theme) {
        super(context, theme);
        this.f88926p = 6;
        this.f88934x = new c();
        this.f88935y = new d();
        this.f88911a = context;
    }
}
