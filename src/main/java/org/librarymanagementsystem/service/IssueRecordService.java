package org.librarymanagementsystem.service;

import org.librarymanagementsystem.Status;
import org.librarymanagementsystem.dao.IssueRecordDao;
import org.librarymanagementsystem.entity.IssueRecord;

import java.util.List;

public class IssueRecordService {
    IssueRecordDao issueRecordDao = new IssueRecordDao();
    public List<IssueRecord> findPendingRecord(int memberId, int bookId) {
        Status status = Status.Issued;
        List<IssueRecord> issueRecords = issueRecordDao.findRecord(memberId,bookId,status);
        return issueRecords;
    };

    public boolean isRecordPending(int issueId) {
        IssueRecord record = issueRecordDao.checkRecordPending(issueId,Status.Issued);
        return record != null;
    }

}
