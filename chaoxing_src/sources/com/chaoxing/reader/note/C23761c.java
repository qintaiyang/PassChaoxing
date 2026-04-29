package com.chaoxing.reader.note;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.reader.document.HighLightInfo;
import com.fanzhou.C25727R;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.note.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23761c extends BaseAdapter {

    /* renamed from: a */
    public Context f88867a;

    /* renamed from: b */
    public List<Map<String, Object>> f88868b;

    /* renamed from: c */
    public LayoutInflater f88869c;

    /* renamed from: d */
    public String[] f88870d;

    /* renamed from: e */
    public int f88871e = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.c$a */
    public final class a {

        /* renamed from: a */
        public TextView f88872a;

        /* renamed from: b */
        public TextView f88873b;

        /* renamed from: c */
        public TextView f88874c;

        /* renamed from: d */
        public TextView f88875d;

        /* renamed from: e */
        public TextView f88876e;

        /* renamed from: f */
        public TextView f88877f;

        /* renamed from: g */
        public ImageView f88878g;

        public a() {
        }
    }

    /* renamed from: a */
    public final List<String> m96121a(List<HighLightInfo> hlist) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i11 = 0; i11 < hlist.size(); i11++) {
            HighLightInfo highLightInfo = hlist.get(i11);
            int i12 = highLightInfo.noteType;
            if (i12 == 1 || i12 == 2) {
                arrayList.add((i11 + 1) + C3734b.f7400h + highLightInfo.tipText);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public final String m96122b(Map<String, Object> pageNote) {
        List list = (List) pageNote.get("lines");
        List list2 = (List) pageNote.get("liberalLs");
        List list3 = (List) pageNote.get("highLts");
        List list4 = (List) pageNote.get("notes");
        List list5 = (List) pageNote.get(SocializeProtocolConstants.LINKS);
        String str = "";
        if (list != null && list.size() > 0) {
            str = "" + String.format("直线（%d）  ", Integer.valueOf(list.size()));
        }
        if (list2 != null && list2.size() > 0) {
            str = str + String.format("自由线（%d）  ", Integer.valueOf(list2.size()));
        }
        if (list3 != null && list3.size() > 0) {
            str = str + String.format("高亮线（%d）  ", Integer.valueOf(list3.size()));
        }
        if (list5 != null && list5.size() > 0) {
            str = str + String.format("超链接（%d）", Integer.valueOf(list5.size()));
        }
        if (list4 == null || list4.size() <= 0) {
            return str;
        }
        return str + String.format("批注（%d）", Integer.valueOf(list4.size()));
    }

    /* renamed from: d */
    public void m96124d(int readMode) {
        this.f88871e = readMode;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f88868b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f88868b.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) throws Resources.NotFoundException, NumberFormatException {
        View viewInflate;
        a aVar;
        if (convertView == null) {
            aVar = new a();
            viewInflate = this.f88869c.inflate(C25727R.layout.book_note_list_item_txt, (ViewGroup) null);
            aVar.f88872a = (TextView) viewInflate.findViewById(C25727R.id.note_iv_tip_txt0);
            aVar.f88873b = (TextView) viewInflate.findViewById(C25727R.id.note_iv_tip_txt1);
            aVar.f88874c = (TextView) viewInflate.findViewById(C25727R.id.note_iv_tip_txt2);
            aVar.f88875d = (TextView) viewInflate.findViewById(C25727R.id.note_iv_tip_txt3);
            aVar.f88876e = (TextView) viewInflate.findViewById(C25727R.id.note_iv_pageinfo);
            aVar.f88877f = (TextView) viewInflate.findViewById(C25727R.id.note_iv_noteTypes);
            aVar.f88878g = (ImageView) viewInflate.findViewById(C25727R.id.note_tv_thumbnail);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        int i11 = Integer.parseInt(this.f88868b.get(position).get("pageType").toString());
        int i12 = Integer.parseInt(this.f88868b.get(position).get("pageNum").toString());
        String str = this.f88870d[i11];
        aVar.f88876e.setText(str + "第" + i12 + "页");
        Map<String, Object> map = this.f88868b.get(position);
        Bitmap bitmap = (Bitmap) map.get("bitmap");
        if (bitmap != null) {
            aVar.f88878g.setVisibility(0);
            aVar.f88878g.setImageBitmap(bitmap);
        } else {
            aVar.f88878g.setVisibility(8);
        }
        if (((Boolean) this.f88868b.get(position).get("haszoomimg")).booleanValue()) {
            aVar.f88877f.setVisibility(0);
            aVar.f88877f.setText(m96122b(map));
            if (((Boolean) this.f88868b.get(position).get("txtNote")).booleanValue()) {
                List<HighLightInfo> list = (List) this.f88868b.get(position).get("t_HIGH");
                new ArrayList().clear();
                m96123c(aVar, m96121a(list), true);
            } else {
                aVar.f88872a.setVisibility(8);
                aVar.f88873b.setVisibility(8);
                aVar.f88874c.setVisibility(8);
                aVar.f88875d.setVisibility(8);
            }
        } else {
            aVar.f88877f.setVisibility(8);
            List<HighLightInfo> list2 = (List) this.f88868b.get(position).get("t_HIGH");
            new ArrayList();
            m96123c(aVar, m96121a(list2), false);
        }
        if (this.f88871e == 1) {
            int color = this.f88867a.getResources().getColor(C25727R.color.night_mode_text_color);
            aVar.f88872a.setTextColor(color);
            aVar.f88876e.setTextColor(color);
            aVar.f88877f.setTextColor(color);
            aVar.f88873b.setTextColor(color);
            aVar.f88874c.setTextColor(color);
            aVar.f88875d.setTextColor(color);
            aVar.f88878g.setBackgroundResource(C25727R.drawable.book_widget_cover_bg_night);
            return viewInflate;
        }
        int color2 = this.f88867a.getResources().getColor(C25727R.color.read_set_text_color);
        aVar.f88872a.setTextColor(color2);
        aVar.f88876e.setTextColor(color2);
        aVar.f88877f.setTextColor(color2);
        aVar.f88873b.setTextColor(color2);
        aVar.f88874c.setTextColor(color2);
        aVar.f88875d.setTextColor(color2);
        aVar.f88878g.setBackgroundResource(C25727R.drawable.book_widget_cover_bg);
        return viewInflate;
    }

    public C23761c(Context context, List<Map<String, Object>> noteList) {
        this.f88867a = context;
        this.f88868b = noteList;
        this.f88869c = LayoutInflater.from(context);
        this.f88870d = this.f88867a.getResources().getStringArray(C25727R.array.page_type);
    }

    /* renamed from: c */
    public final void m96123c(a listItemView, List<String> tipTexts, boolean haspnote) {
        int size = tipTexts.size();
        if (size < 0) {
            return;
        }
        if (haspnote) {
            if (size != 0) {
                if (size != 1) {
                    if (size != 2) {
                        listItemView.f88872a.setVisibility(0);
                        listItemView.f88872a.setText(tipTexts.get(0));
                        listItemView.f88873b.setVisibility(0);
                        listItemView.f88873b.setText(tipTexts.get(1));
                        listItemView.f88874c.setVisibility(0);
                        listItemView.f88874c.setText(tipTexts.get(2));
                        listItemView.f88875d.setVisibility(8);
                        return;
                    }
                    listItemView.f88872a.setVisibility(0);
                    listItemView.f88872a.setText(tipTexts.get(0));
                    listItemView.f88873b.setVisibility(0);
                    listItemView.f88873b.setText(tipTexts.get(1));
                    listItemView.f88874c.setVisibility(8);
                    listItemView.f88875d.setVisibility(8);
                    return;
                }
                listItemView.f88872a.setVisibility(0);
                listItemView.f88872a.setText(tipTexts.get(0));
                listItemView.f88873b.setVisibility(8);
                listItemView.f88874c.setVisibility(8);
                listItemView.f88875d.setVisibility(8);
                return;
            }
            listItemView.f88872a.setVisibility(8);
            listItemView.f88873b.setVisibility(8);
            listItemView.f88874c.setVisibility(8);
            listItemView.f88875d.setVisibility(8);
            return;
        }
        if (size != 0) {
            if (size != 1) {
                if (size != 2) {
                    if (size != 3) {
                        listItemView.f88872a.setVisibility(0);
                        listItemView.f88872a.setText(tipTexts.get(0));
                        listItemView.f88873b.setVisibility(0);
                        listItemView.f88873b.setText(tipTexts.get(1));
                        listItemView.f88874c.setVisibility(0);
                        listItemView.f88874c.setText(tipTexts.get(2));
                        listItemView.f88875d.setVisibility(0);
                        listItemView.f88875d.setText(tipTexts.get(3));
                        return;
                    }
                    listItemView.f88872a.setVisibility(0);
                    listItemView.f88872a.setText(tipTexts.get(0));
                    listItemView.f88873b.setVisibility(0);
                    listItemView.f88873b.setText(tipTexts.get(1));
                    listItemView.f88874c.setVisibility(0);
                    listItemView.f88874c.setText(tipTexts.get(2));
                    listItemView.f88875d.setVisibility(8);
                    return;
                }
                listItemView.f88872a.setVisibility(0);
                listItemView.f88872a.setText(tipTexts.get(0));
                listItemView.f88873b.setVisibility(0);
                listItemView.f88873b.setText(tipTexts.get(1));
                listItemView.f88874c.setVisibility(8);
                listItemView.f88875d.setVisibility(8);
                return;
            }
            listItemView.f88872a.setVisibility(0);
            listItemView.f88872a.setText(tipTexts.get(0));
            listItemView.f88873b.setVisibility(8);
            listItemView.f88874c.setVisibility(8);
            listItemView.f88875d.setVisibility(8);
            return;
        }
        listItemView.f88872a.setVisibility(8);
        listItemView.f88873b.setVisibility(8);
        listItemView.f88874c.setVisibility(8);
        listItemView.f88875d.setVisibility(8);
    }
}
