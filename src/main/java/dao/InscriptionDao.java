package dao;

import java.util.List;

public interface InscriptionDao {

    void inscription(Long playerId, List<Long> tournamentsIds, boolean paid);

}
