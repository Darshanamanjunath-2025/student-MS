package smsproject.sms;

public class Student {
	private int stdID;
	private String stdName;
	private String stdUSN;
	private int stdSem;
	private String stdEmail;
	private long stdContact;
	private Dept stdDept;
	public int getStdID() {
		return stdID;
	}
	public String getStdName() {
		return stdName;
	}
	public String getStdUSN() {
		return stdUSN;
	}
	public int getStdSem() {
		return stdSem;
	}
	public String getStdEmail() {
		return stdEmail;
	}
	public long getStdContact() {
		return stdContact;
	}
	public Dept getStdDept() {
		return stdDept;
	}
	public Student(int stdID, String stdName, String stdUSN, int stdSem, String stdEmail, long stdContact,
			Dept stdDept) {
		super();
		this.stdID = stdID;
		this.stdName = stdName;
		this.stdUSN = stdUSN;
		this.stdSem = stdSem;
		this.stdEmail = stdEmail;
		this.stdContact = stdContact;
		this.stdDept = stdDept;
	}
	@Override
	public String toString() {
		return "Student [stdID=" + stdID + ", stdName=" + stdName + ", stdUSN=" + stdUSN + ", stdSem=" + stdSem
				+ ", stdEmail=" + stdEmail + ", stdContact=" + stdContact + ", stdDept=" + stdDept + "]";
	}
	
}
