import java.util.Scanner;
class TaskManager {
	private int n;
	privateString[] tasks;
	private boolean[] completed;
  public void setTasks(String[] tasks) {
        	this.tasks=tasks;
        }
  public String[] getTasks() {
        	return tasks;
        }
        
  public void setCompletedTasks(boolean[] completed)
        {
        	this.completed=completed;
        }
  public boolean[] getCompletedTasks() {
        	return completed;
        }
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

public class AppLock {
	void lockApp() {
		System.out.println("App is locked");
		
	}
	void unlockApp() {
		System.out.println("App is unlocked");
	}
}

class Youtube extends AppLock {
	void youtubeLockorUnlock(TaskManager t) {
                //TaskManager t=new TaskManager();
                AppLock a=new AppLock();
                int count=0;
                for(int i=0;i<t.getCompletedTasks().length;i++) {
                        if(t.getCompletedTasks()[i]==true) 
                                count++;
                }
                if(count==(t.getCompletedTasks().length)) {
                      //  System.out.println("All Task are completed ");
                       // System.out.println("Youtube  unlocked");
                       a.unlockApp();
                }
                else {
                        //System.out.println("Tasks are not completed!");
                        //System.out.println("Youtube is Locked");
                        a.lockApp();
                }
        }
}

class Music {
	void musicUnlockOrLock(TaskManager t) {
		//TaskManager t=new TaskManager();
		int count=0;
		for(int i=0;i<t.getCompletedTasks().length;i++) {
			if(t.getCompletedTasks()[i]) 
				count++;
		}
		if(count==(t.getCompletedTasks().length)) {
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
		Music m=new Music();
        while(true) {
            System.out.println("1.Add Tasks\n 2.Show Tasks\n 3.Completed Tasks\n 4.Track Status\n 5.Music status\n 6.Exit\n");
            System.out.println("Enter your choice");
            int choice=sc.nextInt();
            sc.nextLine();
            switch(choice) {
                 case 1:
                	     tr.create(sc);
                			  break;
                	case 2:
                			  tr.displayTasks();
                			  break;
                	case 3:
                			  tr.completedTasks(sc);
                			  break;
                	case 4:
                			  tr.trackStatus();
                			  break;
                 case 5:
                      m.musicUnlockOrLock(tr);
                			  break;
                	case 6:
                			 System.exit(0);
                	default:
                			 System.out.println("Wrong choice");
                	}
        }
	}
}
