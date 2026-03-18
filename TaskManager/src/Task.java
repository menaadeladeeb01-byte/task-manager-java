public class Task {
    private String title ;
    private boolean isDone ;

    Task(){}

    Task(String title ){
        this.title = title ;
        this.isDone = false ;
    }
    public void Undo (){
        isDone = false ;
    }

    public void MarkDone(){
        isDone = true;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isDone() {
        return isDone;
    }

    public void setDone(boolean done) {
        isDone = done;
    }
}
