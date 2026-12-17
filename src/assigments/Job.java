package assigments;

public class Job {
    private String jobID , studentName, documentName;
    private int pages;


    public Job(String jobID, String studentName, String documentName, int pages) {
        this.jobID = jobID;
        this.studentName = studentName;
        this.documentName = documentName;
        this.pages = pages;
    }

    public String getJobID() {
        return jobID;
    }

    public void setJobID(String jobID) {
        this.jobID = jobID;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    @Override
    public String toString() {
        return "Job{" + jobID + '\'' + studentName + '\'' + documentName + '\'' + pages +'}';
    }
}
