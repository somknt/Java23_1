
public class Task {
	
	String title;
	String dueDate;
	int priority;
	
	Task(String t, String d, int p){
		
		this.title = t;
		this.dueDate = d;
		this.priority = p;
		
	}
	
	void showInfo() {
		System.out.println("「" + title + "」は期限:" + dueDate + "優先度:" + priority );
		
	}
	
}
