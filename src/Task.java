public class Task {
    //fields
    private String title;
    private String description;
    private boolean completed;

    public Task(String title,String description) { // instructions
        this.title = title;
        this.description = description;
        this.completed = completed;
    }

        public void DisplayTask() { // printing the task
            System.out.println("title: " + title);
            System.out.println("description: " + description);
            System.out.println("completed: " + completed);
            System.out.println();


        }



    public void markComplete() { // method to mark completed as true
        this.completed = true;

    }

    }

