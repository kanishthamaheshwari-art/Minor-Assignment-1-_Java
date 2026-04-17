package models;

public abstract class User 
{
    private String name;
    private String email;
    private String password;
    public User(String name, String email, String password) 
    {
        this.name = name;
        this.email = email;
        this.password = password;
    }
    public abstract String getRole();
    public String getName() 
    {
        return name;
    }
    public String getEmail() 
    {
        return email;
    }
    public String getPassword()
    {
        return password;
    }
    public boolean checkPassword(String password) 
    {
        return this.password.equals(password);
    }
    public void setName(String name) 
    {
        this.name = name;
    }
}