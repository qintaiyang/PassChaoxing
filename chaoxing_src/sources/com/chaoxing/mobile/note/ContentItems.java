package com.chaoxing.mobile.note;

import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import junit.framework.C35212b;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ContentItems extends ArrayList<Parcelable> {
    public static final int CONTENT_TYPE_IMAGE = 2;
    public static final int CONTENT_TYPE_TEXT = 1;
    private static final String IMG_PREFIX = "（№♂◎┟ξψ┽";
    private static final String IMG_SUFFIX = "）";
    private ArrayList<NoteImage> list_all_note_image = new ArrayList<>();
    private Context mContext;
    private C40302u sqliteNoteImgDao;

    private NoteImage getNoteImage(List<NoteImage> imageList, String imgId) {
        if (imageList != null && !imageList.isEmpty() && !TextUtils.isEmpty(imgId)) {
            for (NoteImage noteImage : imageList) {
                if (TextUtils.equals(noteImage.getCode(), imgId)) {
                    return noteImage;
                }
            }
        }
        return null;
    }

    public void setContentText(String content) {
        int iIndexOf;
        clear();
        this.list_all_note_image.clear();
        if (TextUtils.isEmpty(content)) {
            add(new NoteText(""));
            return;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int iIndexOf2 = content.indexOf(IMG_PREFIX, i11);
            if (iIndexOf2 == -1 || (iIndexOf = content.indexOf(IMG_SUFFIX, iIndexOf2)) < 0) {
                break;
            }
            int i13 = (iIndexOf - iIndexOf2) - 8;
            if (i13 < 32 || i13 > 65) {
                i11 = iIndexOf + 1;
            } else {
                String strSubstring = content.substring(i12, iIndexOf2);
                String strSubstring2 = content.substring(iIndexOf2 + 8, iIndexOf);
                NoteImage noteImageM163666m = this.sqliteNoteImgDao.m163666m(strSubstring2);
                if (noteImageM163666m == null || (TextUtils.isEmpty(noteImageM163666m.getLocalPath()) && TextUtils.isEmpty(noteImageM163666m.getImgUrl()))) {
                    noteImageM163666m = new NoteImage();
                    noteImageM163666m.setCode(strSubstring2);
                }
                this.list_all_note_image.add(noteImageM163666m);
                i11 = iIndexOf + 1;
                add(new NoteText(strSubstring));
                add(noteImageM163666m);
                i12 = i11;
            }
        }
        add(new NoteText(content.substring(i12, content.length())));
    }

    public ArrayList<NoteImage> getAllNoteImages() {
        return this.list_all_note_image;
    }

    public String getContentText() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<Parcelable> it = iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof NoteText) {
                sb2.append(((NoteText) next).getText());
            } else {
                sb2.append(IMG_PREFIX);
                sb2.append(((NoteImage) next).getCode());
                sb2.append(IMG_SUFFIX);
            }
        }
        return sb2.toString();
    }

    public ArrayList<NoteImage> getNoteImages() {
        ArrayList<NoteImage> arrayList = new ArrayList<>();
        Iterator<Parcelable> it = iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof NoteImage) {
                arrayList.add((NoteImage) next);
            }
        }
        return arrayList;
    }

    public String getTxtContentText() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<Parcelable> it = iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof NoteText) {
                String text = ((NoteText) next).getText();
                if (!TextUtils.isEmpty(text)) {
                    sb2.append(text);
                    sb2.append("\n");
                }
            }
        }
        if (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == '\n') {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    public ContentItems(Context mContext) {
        this.mContext = mContext;
        this.sqliteNoteImgDao = C40302u.m163653k(mContext);
    }

    public String createTitle() {
        Iterator<Parcelable> it = iterator();
        String strTrim = "";
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Parcelable next = it.next();
            if (next instanceof NoteText) {
                strTrim = ((NoteText) next).getText().trim();
                String[] strArrSplit = strTrim.split("\n");
                int length = strArrSplit.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        break;
                    }
                    String str = strArrSplit[i11];
                    if (!"".equals(str.trim())) {
                        strTrim = str.trim();
                        break;
                    }
                    i11++;
                }
                if (!TextUtils.isEmpty(strTrim)) {
                    if (strTrim.length() > 30) {
                        strTrim = strTrim.substring(0, 28) + C35212b.f133044f;
                    }
                }
            }
        }
        if (TextUtils.isEmpty(strTrim) && !getNoteImages().isEmpty()) {
            return strTrim + "[图片]";
        }
        return strTrim;
    }

    public int getContentType(int postion) {
        if (get(postion) instanceof NoteText) {
            return 1;
        }
        return 2;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        if (size() > 1) {
            return false;
        }
        Iterator<Parcelable> it = iterator();
        if (!it.hasNext()) {
            return true;
        }
        Parcelable next = it.next();
        if (!(next instanceof NoteText)) {
            return false;
        }
        return TextUtils.isEmpty(((NoteText) next).getText().trim());
    }

    public void setContentText2(String content) {
        int iIndexOf;
        clear();
        this.list_all_note_image.clear();
        if (TextUtils.isEmpty(content)) {
            add(new NoteText(""));
            return;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int iIndexOf2 = content.indexOf(IMG_PREFIX, i11);
            if (iIndexOf2 == -1 || (iIndexOf = content.indexOf(IMG_SUFFIX, iIndexOf2)) < 0) {
                break;
            }
            int i13 = (iIndexOf - iIndexOf2) - 8;
            if (i13 >= 32 && i13 <= 65) {
                String strSubstring = content.substring(i12, iIndexOf2);
                String strSubstring2 = content.substring(iIndexOf2 + 8, iIndexOf);
                NoteImage noteImage = new NoteImage();
                noteImage.setCode(strSubstring2);
                this.list_all_note_image.add(noteImage);
                i11 = iIndexOf + 1;
                add(new NoteText(strSubstring));
                add(noteImage);
                i12 = i11;
            } else {
                i11 = iIndexOf + 1;
            }
        }
        C40302u.m163653k(this.mContext).m163668o(this.list_all_note_image);
        add(new NoteText(content.substring(i12, content.length())));
    }

    public void updateItems() {
        setContentText(getContentText());
    }

    public void updateNoteImgDb() {
        Iterator<Parcelable> it = iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof NoteImage) {
                this.sqliteNoteImgDao.m163676y((NoteImage) next);
            }
        }
    }

    public void setContentText(Note note) {
        int iIndexOf;
        if (note == null) {
            return;
        }
        clear();
        this.list_all_note_image.clear();
        String content = note.getContent();
        if (TextUtils.isEmpty(content)) {
            add(new NoteText(""));
            return;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int iIndexOf2 = content.indexOf(IMG_PREFIX, i11);
            if (iIndexOf2 == -1 || (iIndexOf = content.indexOf(IMG_SUFFIX, iIndexOf2)) < 0) {
                break;
            }
            int i13 = (iIndexOf - iIndexOf2) - 8;
            if (i13 < 32 || i13 > 65) {
                i11 = iIndexOf + 1;
            } else {
                String strSubstring = content.substring(i12, iIndexOf2);
                String strSubstring2 = content.substring(iIndexOf2 + 8, iIndexOf);
                NoteImage noteImageM163666m = this.sqliteNoteImgDao.m163666m(strSubstring2);
                if (noteImageM163666m == null) {
                    noteImageM163666m = getNoteImage(note.getImgs(), strSubstring2);
                }
                if (noteImageM163666m == null || (TextUtils.isEmpty(noteImageM163666m.getLocalPath()) && TextUtils.isEmpty(noteImageM163666m.getImgUrl()))) {
                    noteImageM163666m = new NoteImage();
                    noteImageM163666m.setCode(strSubstring2);
                }
                this.list_all_note_image.add(noteImageM163666m);
                i11 = iIndexOf + 1;
                add(new NoteText(strSubstring));
                add(noteImageM163666m);
                i12 = i11;
            }
        }
        add(new NoteText(content.substring(i12, content.length())));
    }
}
