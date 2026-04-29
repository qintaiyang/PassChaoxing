package com.iflytek.cloud.util;

import android.text.TextUtils;
import com.baidu.speech.asr.SpeechConstant;
import com.iflytek.cloud.msc.util.log.DebugLog;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class UserWords {

    /* renamed from: a */
    private Hashtable<String, ArrayList<String>> f106087a;

    public UserWords() {
        this.f106087a = null;
        this.f106087a = new Hashtable<>();
    }

    /* renamed from: a */
    private boolean m113319a(ArrayList<String> arrayList, String str) {
        if (arrayList == null || arrayList.contains(str)) {
            return false;
        }
        arrayList.add(str);
        return true;
    }

    public ArrayList<String> getWords() {
        return getWords("default");
    }

    public boolean putWord(String str) {
        return putWord("default", str);
    }

    public boolean putWords(ArrayList<String> arrayList) {
        return putWords("default", arrayList);
    }

    public ArrayList<String> getKeys() {
        Hashtable<String, ArrayList<String>> hashtable = this.f106087a;
        if (hashtable == null || hashtable.isEmpty()) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<String> it = this.f106087a.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public ArrayList<String> getWords(String str) {
        return this.f106087a.get(str);
    }

    public boolean hasKey(String str) {
        return this.f106087a.containsKey(str);
    }

    public boolean putWord(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        ArrayList<String> words = getWords(str);
        if (words != null) {
            m113319a(words, str2);
            return true;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        m113319a(arrayList, str2);
        this.f106087a.put(str, arrayList);
        return true;
    }

    public boolean putWords(String str, ArrayList<String> arrayList) {
        if (TextUtils.isEmpty(str) || arrayList == null) {
            return false;
        }
        ArrayList<String> words = getWords(str);
        if (words != null) {
            m113320a(words, arrayList);
            return true;
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        m113320a(arrayList2, arrayList);
        this.f106087a.put(str, arrayList2);
        return true;
    }

    /* renamed from: a */
    private boolean m113320a(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        if (arrayList == null || arrayList2 == null) {
            return false;
        }
        Iterator<String> it = arrayList2.iterator();
        while (it.hasNext()) {
            m113319a(arrayList, it.next());
        }
        return true;
    }

    public String toString() {
        return m113317a();
    }

    public UserWords(String str) {
        this.f106087a = null;
        this.f106087a = new Hashtable<>();
        m113318a(str);
    }

    /* renamed from: a */
    private void m113318a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                DebugLog.LogD("userword is null...");
                return;
            }
            JSONArray jSONArray = new JSONObject(new JSONTokener(str)).getJSONArray("userword");
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i11);
                JSONArray jSONArray2 = jSONObject.getJSONArray(SpeechConstant.WP_WORDS);
                ArrayList<String> arrayList = new ArrayList<>();
                for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                    String string = jSONArray2.get(i12).toString();
                    if (!arrayList.contains(string)) {
                        arrayList.add(string);
                    }
                }
                this.f106087a.put(jSONObject.get("name").toString(), arrayList);
            }
        } catch (JSONException e11) {
            DebugLog.LogE(e11);
        }
    }

    /* renamed from: a */
    private String m113317a() {
        try {
            if (this.f106087a == null) {
                DebugLog.LogD("mwords is null...");
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry<String, ArrayList<String>> entry : this.f106087a.entrySet()) {
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    jSONArray2.put(it.next());
                }
                jSONObject2.put(SpeechConstant.WP_WORDS, jSONArray2);
                jSONObject2.put("name", entry.getKey());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("userword", jSONArray);
            return jSONObject.toString();
        } catch (JSONException e11) {
            DebugLog.LogE(e11);
            return null;
        }
    }
}
