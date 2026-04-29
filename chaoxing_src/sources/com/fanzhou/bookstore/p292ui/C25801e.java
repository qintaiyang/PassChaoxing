package com.fanzhou.bookstore.p292ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Book;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import java.util.Map;
import p1000uv.C40573a;
import p1135yv.C41778e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.bookstore.ui.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25801e extends BaseAdapter {

    /* renamed from: a */
    public Context f98767a;

    /* renamed from: b */
    public InterfaceC6834g f98768b;

    /* renamed from: c */
    public List<Map<String, C40573a>> f98769c;

    /* renamed from: d */
    public int f98770d;

    /* renamed from: e */
    public LayoutInflater f98771e;

    /* renamed from: f */
    public C25836a f98772f;

    /* renamed from: g */
    public int f98773g;

    /* renamed from: h */
    public int f98774h;

    /* renamed from: i */
    public b f98775i;

    /* renamed from: j */
    public final String f98776j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.e$a */
    public class a implements c {

        /* renamed from: a */
        public final /* synthetic */ d f98777a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.fanzhou.bookstore.ui.e$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC42198a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ C40573a f98779a;

            public ViewOnClickListenerC42198a(final C40573a val$dataEntry) {
                this.f98779a = val$dataEntry;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (C25801e.this.f98775i != null) {
                    C25801e.this.f98775i.mo105331a(this.f98779a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public a(final d val$viewHolder) {
            this.f98777a = val$viewHolder;
        }

        @Override // com.fanzhou.bookstore.p292ui.C25801e.c
        /* renamed from: a */
        public void mo105323a(C40573a dataEntry) {
            C25801e.this.m105366p(dataEntry, this.f98777a);
        }

        @Override // com.fanzhou.bookstore.p292ui.C25801e.c
        /* renamed from: b */
        public void mo105324b(C40573a loginEntry) {
            C25801e.this.m105366p(loginEntry, this.f98777a);
        }

        @Override // com.fanzhou.bookstore.p292ui.C25801e.c
        /* renamed from: c */
        public void mo105325c(C40573a dirEntry) {
            C25801e.this.m105366p(dirEntry, this.f98777a);
        }

        @Override // com.fanzhou.bookstore.p292ui.C25801e.c
        /* renamed from: f */
        public void mo105328f(C40573a logoutEntry) {
            C25801e.this.m105366p(logoutEntry, this.f98777a);
        }

        @Override // com.fanzhou.bookstore.p292ui.C25801e.c
        /* renamed from: d */
        public void mo105326d() {
            C6335d.m22919d().mo22909i(C25801e.this.f98776j, "listview item 未获取到数据");
            this.f98777a.f98784d.setVisibility(8);
        }

        @Override // com.fanzhou.bookstore.p292ui.C25801e.c
        /* renamed from: e */
        public void mo105327e(final C40573a dataEntry) {
            Bitmap bitmapM105612q;
            if (dataEntry.m165062h() != null) {
                this.f98777a.f98782b.setText(dataEntry.m165062h());
            } else {
                this.f98777a.f98782b.setText("");
            }
            if (dataEntry.m165055a() != null) {
                this.f98777a.f98783c.setText(C25801e.this.m105359i(dataEntry.m165055a()));
                this.f98777a.f98783c.setMaxLines(1);
                this.f98777a.f98783c.setVisibility(0);
            } else {
                this.f98777a.f98783c.setText("");
                this.f98777a.f98783c.setVisibility(8);
            }
            this.f98777a.f98781a.setVisibility(0);
            if (dataEntry.m165057c() != null && dataEntry.m165057c().getLinkhref() != null) {
                String strM4699h = C3030c.m4699h(String.valueOf(C26104j.m106658d(dataEntry.m165057c().getLinkhref())));
                if (C25801e.this.f98774h != 0 && C25801e.this.f98773g != 0) {
                    bitmapM105612q = C25801e.this.f98772f.m105614s(strM4699h, new C41778e(C25801e.this.f98773g, C25801e.this.f98774h));
                } else {
                    bitmapM105612q = C25801e.this.f98772f.m105612q(strM4699h);
                }
                if (bitmapM105612q != null) {
                    this.f98777a.f98781a.setImageBitmap(bitmapM105612q);
                    this.f98777a.f98781a.setScaleType(ImageView.ScaleType.FIT_XY);
                }
            }
            this.f98777a.f98786f.setVisibility(0);
            if (!C26115u.m106829l(dataEntry.f147990l)) {
                Book bookM105364n = C25801e.this.m105364n(dataEntry.f147990l);
                if (bookM105364n != null) {
                    this.f98777a.f98786f.setVisibility(0);
                    this.f98777a.f98787g.setVisibility(4);
                    this.f98777a.f98786f.setEnabled(false);
                    if (bookM105364n.getCompleted() == 1) {
                        this.f98777a.f98786f.setImageResource(C25727R.drawable.opds_downloaded);
                    } else {
                        this.f98777a.f98786f.setImageResource(C25727R.drawable.book_offline_downloading);
                    }
                } else if (dataEntry.f147991m == 1) {
                    this.f98777a.f98786f.setVisibility(4);
                    this.f98777a.f98787g.setVisibility(0);
                } else {
                    this.f98777a.f98787g.setVisibility(4);
                    this.f98777a.f98786f.setImageResource(C25727R.drawable.opds_download);
                    this.f98777a.f98786f.setEnabled(true);
                }
                this.f98777a.f98786f.setOnClickListener(new ViewOnClickListenerC42198a(dataEntry));
                return;
            }
            this.f98777a.f98786f.setVisibility(4);
            this.f98777a.f98787g.setVisibility(4);
        }

        /* renamed from: g */
        public final Spanned m105367g(String content) {
            if (C6782k.m24737l(content)) {
                return Html.fromHtml("");
            }
            return Html.fromHtml(content.replaceAll("\n|\t", ""));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.e$b */
    public interface b {
        /* renamed from: a */
        void mo105331a(C40573a dataEntry);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.e$c */
    public interface c {
        /* renamed from: a */
        void mo105323a(C40573a dataEntry);

        /* renamed from: b */
        void mo105324b(C40573a loginEntry);

        /* renamed from: c */
        void mo105325c(C40573a dirEntry);

        /* renamed from: d */
        void mo105326d();

        /* renamed from: e */
        void mo105327e(C40573a dataEntry);

        /* renamed from: f */
        void mo105328f(C40573a logoutEntry);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.e$d */
    public class d {

        /* renamed from: a */
        public ImageView f98781a;

        /* renamed from: b */
        public TextView f98782b;

        /* renamed from: c */
        public TextView f98783c;

        /* renamed from: d */
        public View f98784d;

        /* renamed from: e */
        public TextView f98785e;

        /* renamed from: f */
        public ImageView f98786f;

        /* renamed from: g */
        public ProgressBar f98787g;

        public d() {
        }

        public /* synthetic */ d(C25801e c25801e, a aVar) {
            this();
        }
    }

    public C25801e(Context context, List<Map<String, C40573a>> entryList) {
        this.f98772f = C25836a.m105597h();
        this.f98776j = C25801e.class.getSimpleName();
        this.f98767a = context;
        this.f98769c = entryList;
        this.f98770d = C25727R.layout.rss_cata_list_item;
        this.f98771e = LayoutInflater.from(context);
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int position) {
        return true;
    }

    /* renamed from: g */
    public void m105357g(Map<String, C40573a> channelInfo) {
        this.f98769c.add(channelInfo);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f98769c.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        d dVar;
        if (convertView == null) {
            dVar = new d(this, null);
            viewInflate = this.f98771e.inflate(this.f98770d, (ViewGroup) null);
            dVar.f98784d = viewInflate;
            dVar.f98782b = (TextView) viewInflate.findViewById(C25727R.id.tvRssCataItemName);
            dVar.f98783c = (TextView) viewInflate.findViewById(C25727R.id.tvRssCataItemAbstract);
            dVar.f98785e = (TextView) viewInflate.findViewById(C25727R.id.tvRssCataItemAbstract2);
            dVar.f98781a = (ImageView) viewInflate.findViewById(C25727R.id.iCover);
            dVar.f98786f = (ImageView) viewInflate.findViewById(C25727R.id.ivDownloadState);
            dVar.f98787g = (ProgressBar) viewInflate.findViewById(C25727R.id.pbwaitDownload);
            viewInflate.setTag(dVar);
        } else {
            viewInflate = convertView;
            dVar = (d) convertView.getTag();
        }
        m105363m(new a(dVar), this.f98769c.get(position));
        return viewInflate;
    }

    /* renamed from: h */
    public void m105358h() {
        this.f98769c.clear();
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public Map<String, C40573a> getItem(int position) {
        return this.f98769c.get(position);
    }

    /* renamed from: m */
    public void m105363m(c entryTypeHandler, Map<String, C40573a> map) {
        C40573a c40573a = map.get("dir");
        C40573a c40573a2 = map.get("data");
        C40573a c40573a3 = map.get("login");
        C40573a c40573a4 = map.get("logout");
        C40573a c40573a5 = map.get("register");
        if (c40573a4 != null) {
            entryTypeHandler.mo105328f(c40573a4);
            return;
        }
        if (c40573a3 != null) {
            entryTypeHandler.mo105324b(c40573a3);
            return;
        }
        if (c40573a != null) {
            entryTypeHandler.mo105325c(c40573a);
            return;
        }
        if (c40573a2 != null) {
            entryTypeHandler.mo105327e(c40573a2);
        } else if (c40573a5 != null) {
            entryTypeHandler.mo105323a(c40573a5);
        } else {
            entryTypeHandler.mo105326d();
        }
    }

    /* renamed from: n */
    public final Book m105364n(String ssid) {
        InterfaceC6834g interfaceC6834g = this.f98768b;
        if (interfaceC6834g == null || !interfaceC6834g.isExist(ssid)) {
            return null;
        }
        return this.f98768b.get(ssid, SqliteShelfDao.BOOK_INFO_MAPPER);
    }

    /* renamed from: o */
    public void m105365o(b addToBookShelfListener) {
        this.f98775i = addToBookShelfListener;
    }

    /* renamed from: i */
    public final String m105359i(String autorname) {
        if (C6782k.m24737l(autorname)) {
            return "作者：未知";
        }
        if (!autorname.contains("作者")) {
            autorname = "作者：" + autorname;
        }
        String strReplaceAll = autorname.replaceAll("\n|\t", "");
        int iIndexOf = strReplaceAll.indexOf("http:");
        if (iIndexOf != -1) {
            return strReplaceAll.substring(0, iIndexOf);
        }
        return strReplaceAll;
    }

    /* renamed from: j */
    public final String m105360j(C40573a item) {
        if (item.m165060f() != null && item.m165060f().getLinkhref() != null) {
            return item.m165060f().getLinkhref();
        }
        C6335d.m22919d().mo22907e(this.f98776j, "error! book url is null!");
        return "";
    }

    /* renamed from: k */
    public final String m105361k(C40573a item) {
        if (item.m165057c() != null && item.m165057c().getLinkhref() != null) {
            return item.m165057c().getLinkhref();
        }
        C6335d.m22919d().mo22907e(this.f98776j, "error! book cover url is null!");
        return "";
    }

    /* renamed from: p */
    public void m105366p(C40573a entry, d viewHolder) {
        if (entry.m165062h() != null) {
            viewHolder.f98782b.setText(entry.m165062h().trim());
        } else {
            viewHolder.f98782b.setText("");
        }
        if (entry.m165055a() != null && !entry.m165055a().trim().equals("")) {
            viewHolder.f98783c.setText(m105359i(entry.m165055a().replaceAll("\n|\t", "")));
            viewHolder.f98783c.setVisibility(0);
        } else {
            viewHolder.f98782b.setPadding(8, 16, 8, 16);
            viewHolder.f98783c.setVisibility(8);
        }
        if (entry.m165057c() == null && viewHolder.f98781a.getVisibility() != 8) {
            viewHolder.f98781a.setVisibility(8);
        }
    }

    public C25801e(Context context, List<Map<String, C40573a>> entryList, int layout) {
        this.f98772f = C25836a.m105597h();
        this.f98776j = C25801e.class.getSimpleName();
        this.f98767a = context;
        this.f98769c = entryList;
        this.f98770d = layout;
        this.f98771e = LayoutInflater.from(context);
    }

    public C25801e(Context context, List<Map<String, C40573a>> entryList, InterfaceC6834g shelfDao, int layout, int coverWidth, int coverHeight) {
        this.f98772f = C25836a.m105597h();
        this.f98776j = C25801e.class.getSimpleName();
        this.f98767a = context;
        this.f98769c = entryList;
        this.f98770d = layout;
        this.f98768b = shelfDao;
        this.f98773g = (int) C6514d.m23592a(context, coverWidth);
        this.f98774h = (int) C6514d.m23592a(context, coverHeight);
        this.f98771e = LayoutInflater.from(context);
    }
}
