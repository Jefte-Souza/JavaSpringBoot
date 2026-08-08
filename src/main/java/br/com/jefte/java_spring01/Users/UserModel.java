package br.com.jefte.java_spring01.Users;

import br.com.jefte.java_spring01.Quests.QuestsModel;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity //transforma uma classe em uma entidade do banco de dados
@Table(name = "tb_register")
public class UserModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String emal;
    private int age;
    
    //um User pode ter uma única Quest (muitos para um)
    @ManyToOne 
    @JoinColumn(name = "quests_id") //(Foreing key) chave estrangeira
    private QuestsModel quests;
    //private List<QuestsModel> quests
    
    public UserModel() {
    }

    public UserModel(String name, String emal, int age) {
        this.name = name;
        this.emal = emal;
        this.age = age;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmal() {
        return emal;
    }

    public void setEmal(String emal) {
        this.emal = emal;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    

}
