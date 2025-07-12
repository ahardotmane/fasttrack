package com.fasttrack.entities.audit;

import com.fasttrack.repositories.HistoryLogRepository;
import com.fasttrack.services.LoggedUserService;
import com.fasttrack.utils.enumeration.HistoryLogAction;
import jakarta.persistence.PostPersist;
import jakarta.persistence.PostRemove;
import jakarta.persistence.PostUpdate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class HistoryLogListener {
    private static final Logger logger = LoggerFactory.getLogger(HistoryLogListener.class);
    static private LoggedUserService loggedUserService;
    static private HistoryLogRepository historyLogRepository;

    @Autowired
    public void initLoggedUserService(LoggedUserService loggedUserService)
    {
        HistoryLogListener.loggedUserService = loggedUserService;
    }

    @Autowired
    public void initIHistoryLog_Repository(HistoryLogRepository historyLogRepository)
    {
        HistoryLogListener.historyLogRepository = historyLogRepository;
    }

    @PostPersist
    public void postPersist(AbstractAudit entity) {
        addData(entity,HistoryLogAction.INSERT);
    }

    @PostUpdate
    public void postUpdate(AbstractAudit entity) {
        addData(entity,HistoryLogAction.UPDATE);
    }

    @PostRemove
    public void postRemove(AbstractAudit entity) {
        addData(entity,HistoryLogAction.DELETE);
    }

    private void addData(AbstractAudit entity, HistoryLogAction action){
        try {
            Object id = entity.getId();
            String insertedId = id==null?"Not specified":id.toString();
            HistoryLog log = HistoryLog
                    .builder()
                    .insertedId(insertedId)
                    .action(action)
                    .entityName(entity.getClass().getCanonicalName())
                    .username(loggedUserService.getUsernameSafe())
                    .build();
            historyLogRepository.save(log);
        }catch (Throwable e){
            logger.warn("Could not save HistoryLog because: {}",e.getMessage());
        }
    }
}
