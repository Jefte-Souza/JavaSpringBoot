package br.com.jefte.java_spring01.Users;

import br.com.jefte.java_spring01.Quests.QuestsModel;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity //transforma uma classe em uma entidade do banco de dados
@Table(name = "tb_register")
@AllArgsConstructor //Lombok: criando um construtor com todos os arquimentos usando a dependência Lombok
@Data //Lombok: cria todos os getter e setters usando o lombok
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
    
 
    

}
