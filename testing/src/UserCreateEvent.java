public class UserCreateEvent extends Event{
    private User user;

    public UserCreateEvent(User user){
        this.user = user;
    }

    public User getUser(){
        return user;
    }
}
