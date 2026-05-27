import java.util.Scanner;
class TaskManager {
	int n;
	String[] tasks;
	boolean[] completed;
	void create(Scanner sc) {
		System.out.println("Enter Number of Tasks");
		n=sc.nextInt();
		sc.nextLine();
		tasks=new String[n];
		completed=new boolean[n];
		System.out.println("List your tasks");
		for(int i=0;i<tasks.length;i++) {
			tasks[i]=sc.nextLine();
			completed[i]=false;
		}
	}
	void displayTasks() {
		System.out.println("Your tasks");
		for(int i=0;i<tasks.length;i++) {
			System.out.println((i+1)+"."+tasks[i]);
		}
	} 
	void completedTasks(Scanner sc) {
		String taskFinish;
		for(int i=0;i<tasks.length;i++) {
			System.out.println(tasks[i]);
			taskFinish=sc.nextLine();
			if(taskFinish.equalsIgnoreCase("Finish")) {
				completed[i]=true;
			}
		}
	}
	void trackStatus() {
		int count=0;
		for(int i=0;i<tasks.length;i++) {
			if(!completed[i]) {
				//System.out.println("Task completed");
				count++;
			}
			
		}
		if(count>0) {
			System.out.println("Need to complete "+count+" tasks");
			}
	}
}

class Music {
	void musicUnlockOrLock(TaskManager t) {
		//TaskManager t=new TaskManager();
		int count=0;
		for(int i=0;i<t.completed.length;i++) {
			if(t.completed[i]==true) 
				count++;
		}
		if(count==(t.completed.length)) {
			System.out.println("All Task are completed ");
			System.out.println("Music unlocked");
		}
		else {
			System.out.println("Tasks are not completed!");
			System.out.println("Music is Locked");
		}
	}
	
}
class Main {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		TaskManager tr=new TaskManager();
		tr.create(sc);
		tr.displayTasks();
		tr.completedTasks(sc);
		tr.trackStatus();
		Music m=new Music();
		m.musicUnlockOrLock(tr);
	}
}
