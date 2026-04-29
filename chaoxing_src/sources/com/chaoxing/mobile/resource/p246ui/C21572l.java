package com.chaoxing.mobile.resource.p246ui;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.ui.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21572l {

    /* renamed from: a */
    public static final String f79309a = C40267b.f146614d + "phone/coursecontroller/factors?type=hb&folderid=%s&title=%s";

    /* renamed from: a */
    public static void m85063a(Activity mActivity, FolderInfo folderInfo) {
        Intent intent = new Intent(mActivity, (Class<?>) CreateSubjectActivity.class);
        intent.putExtra("folderId", folderInfo.getCfid() + "");
        intent.putExtra("title", folderInfo.getFolderName());
        intent.putExtra("type", 30721);
        mActivity.startActivity(intent);
    }

    /* renamed from: b */
    public static void m85064b(Activity mActivity, NoteBook noteBook) {
        if (noteBook == null) {
            return;
        }
        Intent intent = new Intent(mActivity, (Class<?>) CreateSubjectActivity.class);
        intent.putExtra("folderId", noteBook.getCid());
        intent.putExtra("title", noteBook.getName());
        intent.putExtra("type", 30722);
        mActivity.startActivity(intent);
    }

    /* renamed from: c */
    public static void m85065c(Activity mActivity, ArrayList<NoteBook> noteBooks, ArrayList<Note> notes) {
        if (noteBooks == null && notes == null) {
            return;
        }
        Intent intent = new Intent(mActivity, (Class<?>) CreateSubjectActivity.class);
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("flag", "1");
            if (noteBooks != null && !noteBooks.isEmpty()) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<NoteBook> it = noteBooks.iterator();
                while (it.hasNext()) {
                    NoteBook next = it.next();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("title", next.getName());
                    jSONObject2.put(CreateSubjectActivity.f78510I, next.getCid());
                    jSONArray2.put(jSONObject2);
                }
                jSONObject.put("noteFolderList", jSONArray2);
            }
            if (notes != null && !notes.isEmpty()) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator<Note> it2 = notes.iterator();
                while (it2.hasNext()) {
                    Note next2 = it2.next();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("title", next2.getTitle());
                    jSONObject3.put("noteId", next2.getCid());
                    jSONArray3.put(jSONObject3);
                }
                jSONObject.put("noteList", jSONArray3);
            }
            jSONArray.put(jSONObject);
            intent.putExtra(CreateSubjectActivity.f78512K, jSONArray.toString());
            intent.putExtra("type", 30722);
            mActivity.startActivity(intent);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d */
    public static void m85066d(Activity mActivity, FolderInfo folderInfo) {
        Intent intent = new Intent(mActivity, (Class<?>) CreateSubjectActivity.class);
        intent.putExtra("folderId", folderInfo.getCfid() + "");
        intent.putExtra("title", folderInfo.getFolderName());
        intent.putExtra("type", 30723);
        mActivity.startActivity(intent);
    }

    /* renamed from: e */
    public static void m85067e(Activity mActivity, Resource resource) {
        if (resource == null) {
            return;
        }
        m85063a(mActivity, (FolderInfo) ResourceClassBridge.m82675A(resource));
    }
}
