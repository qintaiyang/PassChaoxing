package com.chaoxing.mobile.messagecenter;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import bw.C3029b;
import com.chaoxing.mobile.C8207R;
import com.nostra13.universalimageloader.core.ImageLoader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p1044wa.C41172a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.messagecenter.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17166e extends ArrayAdapter<MessageProfile> {

    /* renamed from: d */
    public static final int f61359d = C8207R.layout.item_message;

    /* renamed from: a */
    public Context f61360a;

    /* renamed from: b */
    public LayoutInflater f61361b;

    /* renamed from: c */
    public ImageLoader f61362c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.messagecenter.e$a */
    public class a extends C41172a {

        /* renamed from: a */
        public final /* synthetic */ ImageView f61363a;

        /* renamed from: b */
        public final /* synthetic */ String f61364b;

        public a(final ImageView val$ivImg, final String val$logoimg) {
            this.f61363a = val$ivImg;
            this.f61364b = val$logoimg;
        }

        @Override // p1044wa.C41172a, com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingComplete(String path, View arg1, Bitmap bitmap) throws IOException {
            if (bitmap == null) {
                return;
            }
            ImageView imageView = this.f61363a;
            if (imageView != null) {
                imageView.setVisibility(0);
                this.f61363a.setImageBitmap(bitmap);
            }
            File fileM4686e = C3029b.m4691j().m4686e("images");
            if (!fileM4686e.exists()) {
                fileM4686e.mkdirs();
            }
            C17166e.this.m66574b(bitmap, new File(fileM4686e, Math.abs(this.f61364b.hashCode()) + ".png"));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.messagecenter.e$b */
    public static class b {

        /* renamed from: a */
        public TextView f61366a;

        /* renamed from: b */
        public TextView f61367b;

        /* renamed from: c */
        public TextView f61368c;

        /* renamed from: d */
        public ImageView f61369d;
    }

    /* renamed from: b */
    public boolean m66574b(Bitmap bitmap, File saveFile) throws IOException {
        if (bitmap != null && saveFile != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(saveFile);
                bitmap.compress(Bitmap.CompressFormat.PNG, 80, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                m66573a(saveFile);
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    public C17166e(Context context, List<MessageProfile> messageList) {
        super(context, f61359d, messageList);
        this.f61360a = context;
        this.f61361b = LayoutInflater.from(context);
        this.f61362c = ImageLoader.getInstance();
    }

    /* renamed from: a */
    public final void m66573a(File file) {
        if (file == null) {
            return;
        }
        this.f61360a.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        b bVar;
        if (convertView == null) {
            convertView = this.f61361b.inflate(f61359d, (ViewGroup) null);
            bVar = new b();
            bVar.f61366a = (TextView) convertView.findViewById(C8207R.id.tvTitle);
            bVar.f61367b = (TextView) convertView.findViewById(C8207R.id.tvAuthor);
            bVar.f61368c = (TextView) convertView.findViewById(C8207R.id.tvPublishTime);
            bVar.f61369d = (ImageView) convertView.findViewById(C8207R.id.ivImg);
            convertView.setTag(bVar);
        } else {
            bVar = (b) convertView.getTag();
        }
        MessageProfile messageProfile = (MessageProfile) getItem(position);
        if (messageProfile.getUnread() == 0) {
            bVar.f61366a.setTextColor(this.f61360a.getResources().getColor(C8207R.color.normal_gray));
            bVar.f61367b.setTextColor(this.f61360a.getResources().getColor(C8207R.color.normal_gray));
            bVar.f61368c.setTextColor(this.f61360a.getResources().getColor(C8207R.color.normal_gray));
        } else {
            bVar.f61366a.setTextColor(this.f61360a.getResources().getColor(R.color.black));
            bVar.f61367b.setTextColor(this.f61360a.getResources().getColor(R.color.black));
            bVar.f61368c.setTextColor(this.f61360a.getResources().getColor(R.color.black));
        }
        bVar.f61366a.setText("[" + messageProfile.getTypename() + "]  " + messageProfile.getTitle());
        bVar.f61367b.setText(messageProfile.getSendername());
        bVar.f61368c.setText(new SimpleDateFormat("yyyy/MM/dd HH/mm", Locale.getDefault()).format(new Date(messageProfile.getSendtime())));
        bVar.f61369d.setVisibility(8);
        bVar.f61369d.setImageResource(R.color.transparent);
        if (messageProfile.getLogoimg() == null && messageProfile.getLogoimg().trim().equals("")) {
            return convertView;
        }
        m66575c(bVar.f61369d, messageProfile.getLogoimg());
        return convertView;
    }

    /* renamed from: c */
    public final void m66575c(final ImageView ivImg, final String logoimg) {
        File fileM4686e = C3029b.m4691j().m4686e("images");
        if (!fileM4686e.exists()) {
            fileM4686e.mkdirs();
        }
        File file = new File(fileM4686e, Math.abs(logoimg.hashCode()) + ".png");
        if (file.exists()) {
            ivImg.setVisibility(0);
            this.f61362c.displayImage(Uri.fromFile(file).toString(), ivImg);
        } else {
            this.f61362c.loadImage(logoimg, new a(ivImg, logoimg));
        }
    }
}
