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
import com.fanzhou.C25727R;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.note.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23759a extends BaseAdapter {

    /* renamed from: a */
    public Context f88847a;

    /* renamed from: b */
    public List<Map<String, Object>> f88848b;

    /* renamed from: c */
    public List<Map<String, Object>> f88849c;

    /* renamed from: d */
    public List<Map<String, Object>> f88850d;

    /* renamed from: e */
    public List<Map<String, Object>> f88851e;

    /* renamed from: f */
    public List<Map<String, Object>> f88852f;

    /* renamed from: g */
    public List<Map<String, Object>> f88853g;

    /* renamed from: h */
    public LayoutInflater f88854h;

    /* renamed from: i */
    public int f88855i;

    /* renamed from: j */
    public int f88856j = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.a$a */
    public final class a {

        /* renamed from: a */
        public ImageView f88857a;

        /* renamed from: b */
        public TextView f88858b;

        /* renamed from: c */
        public TextView f88859c;

        public a() {
        }
    }

    /* renamed from: b */
    public void m96120b(int readMode) {
        this.f88856j = readMode;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f88848b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f88848b.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) throws Resources.NotFoundException {
        View viewInflate;
        a aVar;
        String str;
        if (convertView == null) {
            aVar = new a();
            viewInflate = this.f88854h.inflate(this.f88855i, (ViewGroup) null);
            aVar.f88857a = (ImageView) viewInflate.findViewById(C25727R.id.note_iv_thumbnail);
            aVar.f88858b = (TextView) viewInflate.findViewById(C25727R.id.note_tv_pageNum);
            aVar.f88859c = (TextView) viewInflate.findViewById(C25727R.id.note_tv_noteTypes);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        if (this.f88856j == 1) {
            int color = this.f88847a.getResources().getColor(C25727R.color.night_mode_text_color);
            aVar.f88858b.setTextColor(color);
            aVar.f88859c.setTextColor(color);
            aVar.f88857a.setBackgroundResource(C25727R.drawable.book_widget_cover_bg_night);
        } else {
            int color2 = this.f88847a.getResources().getColor(C25727R.color.read_set_text_color);
            aVar.f88858b.setTextColor(color2);
            aVar.f88859c.setTextColor(color2);
            aVar.f88857a.setBackgroundResource(C25727R.drawable.book_widget_cover_bg);
        }
        String str2 = (String) this.f88848b.get(position).get("pageNum");
        String str3 = "";
        switch (((Integer) this.f88848b.get(position).get("pageType")).intValue()) {
            case 1:
                str = "封面页";
                break;
            case 2:
                str = "书名页";
                break;
            case 3:
                str = "版权页";
                break;
            case 4:
                str = "前言页";
                break;
            case 5:
                str = "目录页";
                break;
            case 6:
                str = "正文页";
                break;
            case 7:
                str = "插页";
                break;
            case 8:
                str = "附录页";
                break;
            case 9:
                str = "封底页";
                break;
            default:
                str = "";
                break;
        }
        if (str2 != null) {
            aVar.f88858b.setText(str + "第" + str2 + "页：");
        }
        Map<String, Object> map = this.f88848b.get(position);
        this.f88849c = (List) map.get("lines");
        this.f88850d = (List) map.get("liberalLs");
        this.f88851e = (List) map.get("highLts");
        this.f88852f = (List) map.get("notes");
        this.f88853g = (List) map.get(SocializeProtocolConstants.LINKS);
        Bitmap bitmap = (Bitmap) map.get("bitmap");
        if (bitmap != null) {
            aVar.f88857a.setVisibility(0);
            aVar.f88857a.setImageBitmap(bitmap);
        } else {
            aVar.f88857a.setVisibility(8);
        }
        List<Map<String, Object>> list = this.f88849c;
        if (list != null && list.size() > 0) {
            str3 = "" + String.format("直线（%d）  ", Integer.valueOf(this.f88849c.size()));
        }
        List<Map<String, Object>> list2 = this.f88850d;
        if (list2 != null && list2.size() > 0) {
            str3 = str3 + String.format("自由线（%d）  ", Integer.valueOf(this.f88850d.size()));
        }
        List<Map<String, Object>> list3 = this.f88851e;
        if (list3 != null && list3.size() > 0) {
            str3 = str3 + String.format("高亮线（%d）  ", Integer.valueOf(this.f88851e.size()));
        }
        List<Map<String, Object>> list4 = this.f88853g;
        if (list4 != null && list4.size() > 0) {
            str3 = str3 + String.format("超链接（%d）", Integer.valueOf(this.f88853g.size()));
        }
        List<Map<String, Object>> list5 = this.f88852f;
        if (list5 != null && list5.size() > 0) {
            str3 = str3 + String.format("批注（%d）", Integer.valueOf(this.f88852f.size()));
        }
        aVar.f88859c.setText(str3);
        return viewInflate;
    }

    public C23759a(Context context, List<Map<String, Object>> noteList, int layoutResId) {
        this.f88847a = context;
        this.f88848b = noteList;
        this.f88854h = LayoutInflater.from(context);
        this.f88855i = layoutResId;
    }
}
