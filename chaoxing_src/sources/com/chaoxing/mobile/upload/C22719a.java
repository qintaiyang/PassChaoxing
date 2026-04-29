package com.chaoxing.mobile.upload;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.upload.C22721c;
import com.chaoxing.upload.entity.UploadFileInfo;
import java.util.ArrayList;
import java.util.List;
import p524dt.C32654b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.upload.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22719a extends BaseAdapter {

    /* renamed from: a */
    public Context f83984a;

    /* renamed from: c */
    public LayoutInflater f83986c;

    /* renamed from: d */
    public C22721c.a f83987d;

    /* renamed from: e */
    public final String f83988e = C22719a.class.getSimpleName();

    /* renamed from: b */
    public List<UploadFileInfo> f83985b = new ArrayList();

    /* renamed from: a */
    public void m91051a(View view, Context context, int position) {
        UploadFileInfo uploadFileInfo = this.f83985b.get(position);
        UploadView uploadView = (UploadView) view;
        uploadView.setEventAdapter(this.f83987d);
        UploadFileInfo book = uploadView.getBook();
        if (book == null || !uploadFileInfo.getUpid().equals(book.getUpid())) {
            m91053c(uploadFileInfo, uploadView);
        }
    }

    /* renamed from: b */
    public List<UploadFileInfo> m91052b() {
        return this.f83985b;
    }

    /* renamed from: d */
    public void m91054d(List<UploadFileInfo> books) {
        this.f83985b = books;
    }

    /* renamed from: e */
    public void m91055e(C22721c.a eventAdapter) {
        this.f83987d = eventAdapter;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f83985b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f83985b.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        int i11 = C8207R.layout.book_upload_item;
        if (convertView == null) {
            convertView = this.f83986c.inflate(i11, (ViewGroup) null);
        }
        m91051a(convertView, this.f83984a, position);
        return convertView;
    }

    public C22719a(Context context) {
        this.f83984a = context;
        this.f83986c = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    /* renamed from: c */
    public final void m91053c(UploadFileInfo newBook, UploadView view) {
        UploadFileInfo book = view.getBook();
        if (book != null) {
            String upid = book.getUpid();
            if (C32654b.m132772p(upid)) {
                C32654b.m132774s(upid, view);
            }
        }
        view.m91048t();
        view.setBook(newBook);
        view.m91047s(newBook);
        view.setOnClickListener(view);
        String strValueOf = String.valueOf(newBook.getUpid());
        C6335d.m22919d().mo22909i(this.f83988e, "newBookId=" + strValueOf);
        if (C32654b.m132772p(strValueOf)) {
            C32654b.m132762d(strValueOf, view);
        }
        if (C32654b.m132770n(strValueOf)) {
            view.mo23741f(strValueOf);
        }
    }
}
