package com.chaoxing.widget;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.reader.document.HighLightInfo;
import com.chaoxing.reader.note.PdfNoteView;
import com.chaoxing.reader.util.C23889n;
import com.chaoxing.reader.util.C23891p;
import com.chaoxing.widget.PdgNoteListAdapter;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.w3c.dom.DOMException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReadNoteListManager {
    private int bookType;
    private Button btnEdit;
    private Button btnRefresh;
    private Button btnSwitchMine;
    private Button btnSwitchOthers;
    private CheckBox cbShareMyNote;
    private String loginUserName;
    private ListView lvNotes;
    private ListView lvUsers;
    private BookCatalogManager mBookCatalogManager;
    private Button mBtnViewHideNote;
    private Context mContext;
    private C23889n mNoteXmlParser;
    private PdgNoteListAdapter mPdfNoteAdapter;
    private PdfNoteView mPdfNoteView;
    private C23891p mPdfNoteXmlParser;
    private ReadNoteManager mReadNoteManager;
    private Handler noteHandler;
    private List<Map<String, Object>> noteList;
    private NoteListHandler noteListHandler;
    private View noteListPopupView;
    private String nowUserName;
    private List<Map<String, Object>> pdfNoteList;
    private TextView tvShareMyNote;
    private PdgSharedUsersAdapter userAdapter;
    private ArrayList<String> userList;
    private View vNoNote;
    private View vNoteListVerticalDivider;
    private boolean mViewNote = true;
    protected int mReadMode = 0;
    private boolean isEditMode = false;
    private View.OnClickListener mViewHideNoteClickListener = new View.OnClickListener() { // from class: com.chaoxing.widget.ReadNoteListManager.5
        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ReadNoteListManager.this.mViewNote) {
                ReadNoteListManager.this.mViewNote = false;
                ReadNoteListManager.this.mBtnViewHideNote.setText(C25727R.string.view_note);
                Message message = new Message();
                message.what = 1;
                message.arg1 = 0;
                ReadNoteListManager.this.mReadNoteManager.onNotifyMessage(message);
            } else {
                ReadNoteListManager.this.mViewNote = true;
                ReadNoteListManager.this.mBtnViewHideNote.setText(C25727R.string.hide_note);
                Message message2 = new Message();
                message2.what = 1;
                message2.arg1 = 1;
                ReadNoteListManager.this.mReadNoteManager.onNotifyMessage(message2);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    };
    private CompoundButton.OnCheckedChangeListener cbListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.chaoxing.widget.ReadNoteListManager.6
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                ReadNoteListManager.this.noteHandler.obtainMessage(0, 1, 0).sendToTarget();
            } else {
                ReadNoteListManager.this.noteHandler.obtainMessage(0, 0, 0).sendToTarget();
            }
        }
    };
    private int mNoteListType = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class NoteDeleteListener implements PdgNoteListAdapter.OnNoteDeleteListener {
        public NoteDeleteListener() {
        }

        @Override // com.chaoxing.widget.PdgNoteListAdapter.OnNoteDeleteListener
        public void onDelete(int position) {
            Dialog dialogCreateAlertDlg = ReadNoteListManager.this.createAlertDlg(ReadNoteListManager.this.mContext.getString(C25727R.string.note_sure_to_delete_page), position);
            dialogCreateAlertDlg.show();
            C6778g.m24682d().m24683a(dialogCreateAlertDlg);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class NoteListHandler extends Handler {
        public static final int REFRESH_NOTELIST = 0;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public NoteListHandler() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 0) {
                if (ReadNoteListManager.this.mPdfNoteAdapter != null) {
                    ReadNoteListManager.this.mPdfNoteAdapter.notifyDataSetChanged();
                }
                ReadNoteListManager.this.setNoNoteViewVisibility();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class NoteListItemComparator implements Comparator<Map<String, Object>> {
        public NoteListItemComparator() {
        }

        @Override // java.util.Comparator
        public int compare(Map<String, Object> note1, Map<String, Object> note2) throws NumberFormatException {
            String str = (String) note1.get("pageNum");
            String str2 = (String) note2.get("pageNum");
            int iIntValue = ((Integer) note1.get("pageType")).intValue();
            int iIntValue2 = ((Integer) note2.get("pageType")).intValue();
            if (iIntValue > iIntValue2) {
                return 1;
            }
            if (iIntValue < iIntValue2) {
                return -1;
            }
            int i11 = Integer.parseInt(str);
            int i12 = Integer.parseInt(str2);
            if (i11 > i12) {
                return 1;
            }
            return i11 < i12 ? -1 : 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class NoteListViewItemListener implements AdapterView.OnItemClickListener {
        public NoteListViewItemListener() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) throws NumberFormatException {
            int iIntValue;
            int i11;
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (ReadNoteListManager.this.bookType != 51 && ReadNoteListManager.this.bookType != 2 && ReadNoteListManager.this.bookType != 100) {
                i11 = Integer.parseInt((String) ((Map) ReadNoteListManager.this.noteList.get(position)).get("pageNum"));
                iIntValue = ((Integer) ((Map) ReadNoteListManager.this.noteList.get(position)).get("pageType")).intValue();
            } else if (ReadNoteListManager.this.pdfNoteList != null) {
                i11 = Integer.parseInt(((Map) ReadNoteListManager.this.pdfNoteList.get(position)).get("pageNum").toString());
                iIntValue = Integer.parseInt(((Map) ReadNoteListManager.this.pdfNoteList.get(position)).get("pageType").toString());
            } else {
                iIntValue = 6;
                i11 = 1;
            }
            ReadNoteListManager.this.noteHandler.obtainMessage(1, iIntValue, i11).sendToTarget();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class PdfNoteListItemComparator implements Comparator<Map<String, Object>> {
        public PdfNoteListItemComparator() {
        }

        @Override // java.util.Comparator
        public int compare(Map<String, Object> note1, Map<String, Object> note2) throws NumberFormatException {
            String str = (String) note1.get("pageNum");
            String str2 = (String) note2.get("pageNum");
            int i11 = Integer.parseInt(note1.get("pageNum").toString());
            int i12 = Integer.parseInt(note2.get("pageNum").toString());
            if (i11 > i12) {
                return 1;
            }
            if (i11 < i12) {
                return -1;
            }
            int i13 = Integer.parseInt(str);
            int i14 = Integer.parseInt(str2);
            if (i13 > i14) {
                return 1;
            }
            return i13 < i14 ? -1 : 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class UserListOnItemClickListener implements AdapterView.OnItemClickListener {
        public UserListOnItemClickListener() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ReadNoteListManager readNoteListManager = ReadNoteListManager.this;
            readNoteListManager.nowUserName = (String) readNoteListManager.userList.get(position);
            ReadNoteListManager.this.userAdapter.setSelectedPos(position);
            ReadNoteListManager.this.userAdapter.notifyDataSetChanged();
            ReadNoteListManager.this.noteHandler.obtainMessage(2, ReadNoteListManager.this.nowUserName).sendToTarget();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    private void deleteOldNoteList(int position) throws DOMException, NumberFormatException {
        if (position == -1) {
            this.mNoteXmlParser.m97117B();
            this.noteList.clear();
            this.mPdfNoteAdapter.notifyDataSetChanged();
        } else {
            this.mNoteXmlParser.m97118C(String.valueOf(Integer.parseInt((String) this.noteList.get(position).get("pageNum"))), String.valueOf(((Integer) this.noteList.get(position).get("pageType")).intValue()));
            this.noteList.remove(position);
            this.mPdfNoteAdapter.notifyDataSetChanged();
        }
    }

    private void deletePdfNoteList(int position) throws DOMException, NumberFormatException {
        if (position == -1) {
            this.mPdfNoteXmlParser.m97212r();
            this.mNoteXmlParser.m97117B();
            this.noteList.clear();
            this.pdfNoteList.clear();
            this.mPdfNoteAdapter.notifyDataSetChanged();
            PdfNoteView pdfNoteView = this.mPdfNoteView;
            if (pdfNoteView != null) {
                pdfNoteView.m96065c0();
                return;
            }
            return;
        }
        Map<String, Object> map = this.pdfNoteList.get(position);
        if (((Boolean) map.get("txtNote")).booleanValue()) {
            for (HighLightInfo highLightInfo : (List) map.get("t_HIGH")) {
                this.mPdfNoteXmlParser.m97211q(highLightInfo.mXmlParent, highLightInfo.mXmlSelf);
                PdfNoteView pdfNoteView2 = this.mPdfNoteView;
                if (pdfNoteView2 != null) {
                    pdfNoteView2.m96063b0(highLightInfo);
                }
            }
        }
        if (((Boolean) map.get("haszoomimg")).booleanValue()) {
            this.mNoteXmlParser.m97118C(String.valueOf(Integer.parseInt((String) map.get("pageNum"))), String.valueOf(((Integer) map.get("pageType")).intValue()));
        }
        this.pdfNoteList.remove(position);
        this.mPdfNoteAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNoteList() {
        List<Map<String, Object>> list = this.noteList;
        if (list != null) {
            list.clear();
            this.noteList = null;
        }
        List<Map<String, Object>> list2 = this.pdfNoteList;
        if (list2 != null) {
            list2.clear();
            this.pdfNoteList = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteNoteList(int position) throws DOMException, NumberFormatException {
        int i11 = this.bookType;
        if (i11 == 51 || i11 == 2 || i11 == 100) {
            deletePdfNoteList(position);
        } else {
            deleteOldNoteList(position);
        }
        setNoNoteViewVisibility();
    }

    private void setBtnOnClickListener() {
        this.btnRefresh.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.widget.ReadNoteListManager.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ReadNoteListManager.this.noteHandler.obtainMessage(4, ReadNoteListManager.this.nowUserName).sendToTarget();
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.btnSwitchMine.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.widget.ReadNoteListManager.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ReadNoteListManager.this.btnSwitchMine.setSelected(true);
                ReadNoteListManager.this.btnSwitchOthers.setSelected(false);
                ReadNoteListManager.this.btnSwitchMine.setTextColor(ReadNoteListManager.this.mContext.getResources().getColor(C25727R.color.read_pdg_catalog_text_selected));
                ReadNoteListManager.this.btnSwitchOthers.setTextColor(Color.rgb(102, 102, 102));
                ReadNoteListManager.this.mNoteListType = 0;
                ReadNoteListManager.this.lvUsers.setVisibility(8);
                ReadNoteListManager.this.btnRefresh.setVisibility(8);
                ReadNoteListManager.this.mBtnViewHideNote.setVisibility(0);
                ReadNoteListManager.this.btnEdit.setVisibility(0);
                ReadNoteListManager.this.vNoteListVerticalDivider.setVisibility(8);
                if (ReadNoteListManager.this.loginUserName != null && ReadNoteListManager.this.loginUserName.length() > 0 && !ReadNoteListManager.this.loginUserName.equalsIgnoreCase("unRegister")) {
                    ReadNoteListManager.this.showShareMyNoteButton(0);
                } else {
                    ReadNoteListManager.this.showShareMyNoteButton(8);
                }
                ReadNoteListManager.this.noteHandler.obtainMessage(3).sendToTarget();
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.btnSwitchOthers.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.widget.ReadNoteListManager.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ReadNoteListManager.this.btnSwitchMine.setSelected(false);
                ReadNoteListManager.this.btnSwitchOthers.setSelected(true);
                ReadNoteListManager.this.btnSwitchMine.setTextColor(Color.rgb(102, 102, 102));
                ReadNoteListManager.this.btnSwitchOthers.setTextColor(ReadNoteListManager.this.mContext.getResources().getColor(C25727R.color.read_pdg_catalog_text_selected));
                ReadNoteListManager.this.mNoteListType = 1;
                ReadNoteListManager.this.lvUsers.setVisibility(0);
                ReadNoteListManager.this.btnRefresh.setVisibility(0);
                ReadNoteListManager.this.btnEdit.setVisibility(8);
                ReadNoteListManager.this.mBtnViewHideNote.setVisibility(8);
                ReadNoteListManager.this.showShareMyNoteButton(8);
                ReadNoteListManager.this.vNoteListVerticalDivider.setVisibility(0);
                ReadNoteListManager.this.clearNoteList();
                if (ReadNoteListManager.this.nowUserName != null) {
                    ReadNoteListManager.this.noteHandler.obtainMessage(2, ReadNoteListManager.this.nowUserName).sendToTarget();
                } else {
                    if (ReadNoteListManager.this.bookType != 51 && ReadNoteListManager.this.bookType != 2 && ReadNoteListManager.this.bookType != 100) {
                        if (ReadNoteListManager.this.noteList != null) {
                            ReadNoteListManager.this.noteList.clear();
                        }
                    } else {
                        if (ReadNoteListManager.this.noteList != null) {
                            ReadNoteListManager.this.noteList.clear();
                        }
                        if (ReadNoteListManager.this.pdfNoteList != null) {
                            ReadNoteListManager.this.pdfNoteList.clear();
                        }
                    }
                    ReadNoteListManager.this.noteHandler.obtainMessage(4, ReadNoteListManager.this.nowUserName).sendToTarget();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.mBtnViewHideNote.setOnClickListener(this.mViewHideNoteClickListener);
        this.btnEdit.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.widget.ReadNoteListManager.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (ReadNoteListManager.this.mPdfNoteAdapter.isEditMode()) {
                    ReadNoteListManager.this.mPdfNoteAdapter.setEditMode(false);
                    ReadNoteListManager.this.mPdfNoteAdapter.notifyDataSetChanged();
                    ReadNoteListManager.this.btnEdit.setText(ReadNoteListManager.this.mContext.getResources().getString(C25727R.string.edit));
                    ReadNoteListManager.this.isEditMode = false;
                    ReadNoteListManager.this.mBookCatalogManager.showBtnBack();
                } else {
                    ReadNoteListManager.this.mPdfNoteAdapter.setEditMode(true);
                    ReadNoteListManager.this.mPdfNoteAdapter.notifyDataSetChanged();
                    ReadNoteListManager.this.btnEdit.setText(ReadNoteListManager.this.mContext.getResources().getString(C25727R.string.done));
                    ReadNoteListManager.this.isEditMode = true;
                    ReadNoteListManager.this.mBookCatalogManager.hiddenBtnBack();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        });
    }

    public Dialog createAlertDlg(String msg, final int position) {
        return new AlertDialog.Builder(this.mContext).setTitle(C25727R.string.note_alert).setMessage(msg).setPositiveButton(C25727R.string.note_ok, new DialogInterface.OnClickListener() { // from class: com.chaoxing.widget.ReadNoteListManager.7
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) throws DOMException, NumberFormatException {
                ReadNoteListManager.this.deleteNoteList(position);
            }
        }).setNegativeButton(C25727R.string.note_cancle, (DialogInterface.OnClickListener) null).create();
    }

    public C23891p getPdfNoteXmlParser() {
        return this.mPdfNoteXmlParser;
    }

    public C23889n getmNoteXmlParser() {
        return this.mNoteXmlParser;
    }

    public List<Map<String, Object>> noteCombine(List<Map<String, Object>> pdfnolist) throws NumberFormatException {
        ArrayList arrayList = new ArrayList();
        List<Map<String, Object>> list = this.noteList;
        if (list != null && pdfnolist != null) {
            if (list.size() == 0 && pdfnolist.size() > 0) {
                for (Map<String, Object> map : pdfnolist) {
                    map.put("haszoomimg", Boolean.FALSE);
                    map.put("txtNote", Boolean.TRUE);
                    arrayList.add(map);
                }
            } else if (this.noteList.size() > 0 && pdfnolist.size() == 0) {
                for (Map<String, Object> map2 : this.noteList) {
                    map2.put("txtNote", Boolean.FALSE);
                    arrayList.add(map2);
                }
            } else if (this.noteList.size() > 0 && pdfnolist.size() > 0) {
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    if (i11 >= this.noteList.size() && i12 >= pdfnolist.size()) {
                        break;
                    }
                    Map<String, Object> map3 = i11 < this.noteList.size() ? this.noteList.get(i11) : null;
                    Map<String, Object> map4 = i12 < pdfnolist.size() ? pdfnolist.get(i12) : null;
                    if (map3 != null && map4 != null) {
                        int i13 = Integer.parseInt(map3.get("pageNum").toString());
                        int i14 = Integer.parseInt(map4.get("pageNum").toString());
                        if (i13 == i14) {
                            map3.put("t_HIGH", map4.get("t_HIGH"));
                            map3.put("txtNote", Boolean.TRUE);
                            arrayList.add(map3);
                            i11++;
                        } else if (i13 > i14) {
                            map4.put("haszoomimg", Boolean.FALSE);
                            map4.put("txtNote", Boolean.TRUE);
                            arrayList.add(map4);
                        } else {
                            map3.put("txtNote", Boolean.FALSE);
                            arrayList.add(map3);
                            i11++;
                        }
                        i12++;
                    } else if (map3 == null && map4 != null) {
                        map4.put("haszoomimg", Boolean.FALSE);
                        map4.put("txtNote", Boolean.TRUE);
                        arrayList.add(map4);
                        i12++;
                    } else if (map3 != null && map4 == null) {
                        map3.put("txtNote", Boolean.FALSE);
                        arrayList.add(map3);
                        i11++;
                    }
                }
            }
        }
        return arrayList;
    }

    public void notifyDataSetChanged() {
        this.noteListHandler.obtainMessage(0).sendToTarget();
    }

    public void refreshNoteList() throws NumberFormatException {
        int i11 = this.bookType;
        if (i11 == 51 || i11 == 2 || i11 == 100) {
            refreshPdfNoteList();
        } else {
            refreshOldNoteList();
        }
        setNoNoteViewVisibility();
    }

    public void refreshOldNoteList() throws NumberFormatException {
        if (this.mNoteXmlParser == null) {
            return;
        }
        List<Map<String, Object>> list = this.noteList;
        if (list != null) {
            list.clear();
            this.noteList = null;
        }
        this.noteList = new ArrayList();
        NoteListItemComparator noteListItemComparator = new NoteListItemComparator();
        this.mNoteXmlParser.m97146s(this.noteList, this.noteListHandler);
        Collections.sort(this.noteList, noteListItemComparator);
        PdgNoteListAdapter pdgNoteListAdapter = new PdgNoteListAdapter(this.mContext, this.noteList);
        this.mPdfNoteAdapter = pdgNoteListAdapter;
        pdgNoteListAdapter.setOnNoteDeleteListener(new NoteDeleteListener());
        this.mPdfNoteAdapter.setEditMode(this.isEditMode);
        this.lvNotes.setAdapter((ListAdapter) this.mPdfNoteAdapter);
        this.noteListHandler.sendEmptyMessage(0);
    }

    public void refreshPdfNoteList() throws NumberFormatException {
        if (this.mPdfNoteXmlParser == null || this.mNoteXmlParser == null) {
            return;
        }
        List<Map<String, Object>> list = this.noteList;
        if (list != null) {
            list.clear();
            this.noteList = null;
        }
        List<Map<String, Object>> list2 = this.pdfNoteList;
        if (list2 != null) {
            list2.clear();
            this.pdfNoteList = null;
        }
        this.noteList = new ArrayList();
        NoteListItemComparator noteListItemComparator = new NoteListItemComparator();
        this.mNoteXmlParser.m97146s(this.noteList, null);
        Collections.sort(this.noteList, noteListItemComparator);
        List<Map<String, Object>> listM97204j = this.mPdfNoteXmlParser.m97204j();
        PdfNoteListItemComparator pdfNoteListItemComparator = new PdfNoteListItemComparator();
        if (listM97204j != null) {
            Collections.sort(listM97204j, pdfNoteListItemComparator);
        }
        this.pdfNoteList = noteCombine(listM97204j);
        PdgNoteListAdapter pdgNoteListAdapter = new PdgNoteListAdapter(this.mContext, this.pdfNoteList);
        this.mPdfNoteAdapter = pdgNoteListAdapter;
        pdgNoteListAdapter.setOnNoteDeleteListener(new NoteDeleteListener());
        this.mPdfNoteAdapter.setEditMode(this.isEditMode);
        this.lvNotes.setAdapter((ListAdapter) this.mPdfNoteAdapter);
        this.noteListHandler.sendEmptyMessage(0);
    }

    public void setBookCatalogManager(BookCatalogManager mBookCatalogManager) {
        this.mBookCatalogManager = mBookCatalogManager;
    }

    public void setBookType(int booktype) {
        this.bookType = booktype;
    }

    public void setNoNoteViewVisibility() {
        if (this.btnSwitchOthers.isSelected()) {
            this.vNoNote.setVisibility(8);
            return;
        }
        PdgNoteListAdapter pdgNoteListAdapter = this.mPdfNoteAdapter;
        if (pdgNoteListAdapter == null || pdgNoteListAdapter.getCount() <= 0) {
            this.vNoNote.setVisibility(0);
        } else {
            this.vNoNote.setVisibility(8);
        }
    }

    public void setNoteShared(boolean isShared) {
        CheckBox checkBox = this.cbShareMyNote;
        if (checkBox != null) {
            checkBox.setChecked(isShared);
        }
    }

    public void setPdfNoteView(PdfNoteView pdfNoteView) {
        this.mPdfNoteView = pdfNoteView;
    }

    public void setPdfNoteXmlParser(C23891p mPdfNoteXmlParser) {
        this.mPdfNoteXmlParser = mPdfNoteXmlParser;
    }

    public void setReadNoteManager(ReadNoteManager mReadNoteManager) {
        this.mReadNoteManager = mReadNoteManager;
    }

    public void setUserList(String shareList) {
        try {
            JSONArray jSONArray = new JSONArray(shareList);
            this.userList.clear();
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string = jSONArray.getJSONObject(i11).getString("user_name");
                if (string != null && !string.equalsIgnoreCase(this.loginUserName)) {
                    this.userList.add(string);
                }
            }
            this.userAdapter.notifyDataSetChanged();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void setUserName(String userName) {
        this.loginUserName = userName;
    }

    public void setViewNote(boolean vis) {
        this.mViewNote = vis;
    }

    public void setmNoteXmlParser(C23889n mNoteXmlParser) {
        this.mNoteXmlParser = mNoteXmlParser;
    }

    public void showShareMyNoteButton(int visibility) {
        CheckBox checkBox = this.cbShareMyNote;
        if (checkBox != null) {
            checkBox.setVisibility(visibility);
        }
        TextView textView = this.tvShareMyNote;
        if (textView != null) {
            textView.setVisibility(visibility);
        }
    }

    public ReadNoteListManager(Context context, int layoutId, Handler noteHandler, C23889n noteXmlParser) {
        this.mContext = context;
        this.noteHandler = noteHandler;
        this.mNoteXmlParser = noteXmlParser;
        initViews(context, layoutId);
        this.noteListHandler = new NoteListHandler();
        this.lvNotes.setOnItemClickListener(new NoteListViewItemListener());
        setBtnOnClickListener();
        this.cbShareMyNote.setOnCheckedChangeListener(this.cbListener);
        this.userList = new ArrayList<>();
        PdgSharedUsersAdapter pdgSharedUsersAdapter = new PdgSharedUsersAdapter(context, C25727R.layout.pdg_note_user_list_item, this.userList);
        this.userAdapter = pdgSharedUsersAdapter;
        this.lvUsers.setAdapter((ListAdapter) pdgSharedUsersAdapter);
        this.lvUsers.setOnItemClickListener(new UserListOnItemClickListener());
        this.btnSwitchMine.setSelected(true);
        this.btnSwitchOthers.setSelected(false);
        this.btnSwitchMine.setTextColor(context.getResources().getColor(C25727R.color.read_pdg_catalog_text_selected));
        this.btnSwitchOthers.setTextColor(Color.rgb(102, 102, 102));
        this.vNoteListVerticalDivider.setVisibility(8);
        this.mBtnViewHideNote.setText(C25727R.string.hide_note);
    }

    public View getRootView() throws NumberFormatException {
        String str;
        refreshNoteList();
        if (this.mNoteListType == 1 && ((str = this.nowUserName) == null || str.length() <= 0)) {
            clearNoteList();
        }
        return this.noteListPopupView;
    }

    public void initViews(Context context, int layoutId) {
        View viewInflate = LayoutInflater.from(context).inflate(layoutId, (ViewGroup) null);
        this.noteListPopupView = viewInflate;
        this.lvNotes = (ListView) viewInflate.findViewById(C25727R.id.note_list_lv_list);
        this.lvUsers = (ListView) this.noteListPopupView.findViewById(C25727R.id.note_list_lv_users);
        this.btnEdit = (Button) this.noteListPopupView.findViewById(C25727R.id.btn_edit_note_list);
        this.btnRefresh = (Button) this.noteListPopupView.findViewById(C25727R.id.btn_note_refresh);
        this.btnSwitchOthers = (Button) this.noteListPopupView.findViewById(C25727R.id.btnOthersNote);
        this.btnSwitchMine = (Button) this.noteListPopupView.findViewById(C25727R.id.btnMyNote);
        this.cbShareMyNote = (CheckBox) this.noteListPopupView.findViewById(C25727R.id.cbShareMyNote);
        this.tvShareMyNote = (TextView) this.noteListPopupView.findViewById(C25727R.id.tvShareMyNote);
        this.mBtnViewHideNote = (Button) this.noteListPopupView.findViewById(C25727R.id.btn_view_hide_note);
        this.vNoteListVerticalDivider = this.noteListPopupView.findViewById(C25727R.id.note_list_vertical_divider);
        this.vNoNote = this.noteListPopupView.findViewById(C25727R.id.vNoNote);
    }
}
