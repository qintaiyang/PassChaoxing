package com.chaoxing.aicore.platform.learning.model;

import androidx.annotation.NonNull;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.platform.learning.LearningAnalysisData;
import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningRobot implements Serializable {
    private List<LearningClazz> clazzList;
    private List<LearningSource> commonQuestions;
    private CozeCourse cozeCourse;
    private List<LearningDislike> dislikes;
    private List<LearningSource> learningDataSource;
    private String learningDesc;
    private int mode;
    private String robotIcon;
    private final String robotId;
    private String robotName;
    private List<LearningSource> specialDataDataSource;
    private String specialDesc;
    private LearningWelcome welcome;
    private LearningAnalysisData lastAnaData = new LearningAnalysisData();
    private LearningAnalysisData curAnaData = new LearningAnalysisData();

    public List<LearningClazz> getClazzList() {
        return this.clazzList;
    }

    public List<LearningSource> getCommonQuestions() {
        return this.commonQuestions;
    }

    public CozeCourse getCozeCourse() {
        return this.cozeCourse;
    }

    @NonNull
    public LearningAnalysisData getCurAnaData() {
        return this.curAnaData;
    }

    public List<LearningDislike> getDislikes() {
        return this.dislikes;
    }

    @NonNull
    public LearningAnalysisData getLastAnaData() {
        return this.lastAnaData;
    }

    public List<LearningSource> getLearningDataSource() {
        return this.learningDataSource;
    }

    public String getLearningDesc() {
        return this.learningDesc;
    }

    public int getMode() {
        return this.mode;
    }

    public String getRobotIcon() {
        return this.robotIcon;
    }

    public String getRobotId() {
        return this.robotId;
    }

    public String getRobotName() {
        return this.robotName;
    }

    public List<LearningSource> getSpecialDataDataSource() {
        return this.specialDataDataSource;
    }

    public String getSpecialDesc() {
        return this.specialDesc;
    }

    public LearningWelcome getWelcome() {
        return this.welcome;
    }

    public void resetAnalysisData() {
        this.lastAnaData = new LearningAnalysisData();
        this.curAnaData = new LearningAnalysisData();
    }

    public void setClazzList(List<LearningClazz> clazzList) {
        this.clazzList = clazzList;
    }

    public void setCommonQuestions(List<LearningSource> commonQuestions) {
        this.commonQuestions = commonQuestions;
    }

    public void setCozeCourse(CozeCourse cozeCourse) {
        this.cozeCourse = cozeCourse;
    }

    public void setDislikes(List<LearningDislike> dislikes) {
        this.dislikes = dislikes;
    }

    public void setLastAnaData(LearningAnalysisData lastAnaData) {
        this.lastAnaData = lastAnaData;
    }

    public void setLearningDataSource(List<LearningSource> learningDataSource) {
        this.learningDataSource = learningDataSource;
    }

    public void setLearningDesc(String learningDesc) {
        this.learningDesc = learningDesc;
    }

    public void setMode(int mode) {
        this.mode = mode;
    }

    public void setRobotIcon(String robotIcon) {
        this.robotIcon = robotIcon;
    }

    public void setRobotName(String robotName) {
        this.robotName = robotName;
    }

    public void setSpecialDataDataSource(List<LearningSource> specialDataDataSource) {
        this.specialDataDataSource = specialDataDataSource;
    }

    public void setSpecialDesc(String specialDesc) {
        this.specialDesc = specialDesc;
    }

    public void setWelcome(LearningWelcome welcome) {
        this.welcome = welcome;
    }

    public LearningRobot(String robotId) {
        this.robotId = robotId;
    }
}
