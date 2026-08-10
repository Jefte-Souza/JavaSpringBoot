package br.com.jefte.java_spring01.Quests;

import java.util.List;
import br.com.jefte.java_spring01.Users.UserModel;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Table (name = "tb_quests")
@AllArgsConstructor
@Data
public class QuestsModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String questName;
    private String difficulty;
    //private UserModel user;

    //um para muitos
    @OneToMany(mappedBy = "quests")
    private List<UserModel> user;


}
