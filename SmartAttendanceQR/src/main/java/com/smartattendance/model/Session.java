package com.smartattendance.model;

import java.sql.Date;

public class Session {

    private int sessionId;
    private String className;
    private String qrCode;
    private Date sessionDate;

    public Session(){}

    public Session(String className,String qrCode,Date sessionDate){
        this.className=className;
        this.qrCode=qrCode;
        this.sessionDate=sessionDate;
    }

    public int getSessionId() { return sessionId; }
    public void setSessionId(int sessionId) { this.sessionId = sessionId; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public String getQrCode() { return qrCode; }
    public void setQrCode(String qrCode) { this.qrCode = qrCode; }

    public Date getSessionDate() { return sessionDate; }
    public void setSessionDate(Date sessionDate) { this.sessionDate = sessionDate; }
}