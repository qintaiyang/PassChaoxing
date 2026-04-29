package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.bean.Segment;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.toolbar.WebTitleTabView;
import com.chaoxing.mobile.webapp.p260ui.toolbar.WebToolbar;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.WebClient;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SEGMENT_CONTROL")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23265t extends AbstractC22898a {

    /* renamed from: k */
    public int f85817k;

    /* renamed from: l */
    public List<Segment> f85818l;

    /* renamed from: m */
    public WebTitleTabView f85819m;

    /* renamed from: n */
    public WebToolbar f85820n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.t$a */
    public class a extends WebTitleTabView.AbstractC23361a {
        public a() {
        }

        @Override // com.chaoxing.mobile.webapp.p260ui.toolbar.WebTitleTabView.AbstractC23361a
        /* renamed from: a */
        public int mo93204a() {
            if (C23265t.this.f85818l == null) {
                return 0;
            }
            return C23265t.this.f85818l.size();
        }

        @Override // com.chaoxing.mobile.webapp.p260ui.toolbar.WebTitleTabView.AbstractC23361a
        /* renamed from: b */
        public int mo93205b() {
            return C23265t.this.f85817k;
        }

        @Override // com.chaoxing.mobile.webapp.p260ui.toolbar.WebTitleTabView.AbstractC23361a
        /* renamed from: c */
        public String mo93206c(int position) {
            return ((Segment) C23265t.this.f85818l.get(position)).getTitle();
        }

        @Override // com.chaoxing.mobile.webapp.p260ui.toolbar.WebTitleTabView.AbstractC23361a
        /* renamed from: d */
        public void mo93207d(int position) {
            C23265t.this.f84533d.m106535e(((Segment) C23265t.this.f85818l.get(position)).getOption());
        }
    }

    /* renamed from: J */
    public final void m93202J(String value) {
        if (value != null) {
            try {
                this.f85818l.clear();
                JSONObject jSONObject = new JSONObject(value);
                this.f85817k = jSONObject.optInt("defaultIndex");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("segments");
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i11);
                    Segment segment = new Segment();
                    segment.setTitle(jSONObject2.optString("title"));
                    segment.setOption(jSONObject2.optString("option"));
                    segment.setIndex(i11);
                    this.f85818l.add(segment);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: K */
    public final void m93203K() {
        if (this.f85820n != null) {
            if (this.f85819m == null) {
                this.f85819m = new WebTitleTabView(this.f84530a);
            }
            this.f85820n.m93645i(this.f85819m, new LinearLayout.LayoutParams(-1, -1));
            this.f85819m.setAdapter(new a());
            this.f85819m.m93641c();
        }
    }

    public C23265t(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85818l = new ArrayList();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m93202J(value);
        m93203K();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: y */
    public void mo91920y(View rootView) {
        super.mo91920y(rootView);
        this.f85820n = (WebToolbar) rootView.findViewById(C25727R.id.web_view_fragment_toolbar);
    }
}
