package m2gdil.ugb.sat.service.dto;

public class RegisterRecruteurDTO {

  
    
    private String login;
    private String password;
    
      public RegisterRecruteurDTO() {
        }
    

    public String getLogin() {
        return login;
    }
    

    public String getPassword() {
        return password;
    }

    public void setLogin(String login){
        this.login=login;
    }
    public void setPassword(String password) {
        this.password = password;
    }
}
