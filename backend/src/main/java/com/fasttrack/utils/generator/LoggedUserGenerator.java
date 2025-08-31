package com.fasttrack.utils.generator;


import com.fasttrack.entities.auth.User;
import com.fasttrack.services.LoggedUserService;
import com.fasttrack.services.imp.LoggedUserServiceImp;
import jakarta.persistence.FlushModeType;
import org.hibernate.Session;
import org.hibernate.tuple.ValueGenerator;


/**
 * Generate a User for hibernate to audit the creator or updater of an entity
 * @author medam
 */
public class LoggedUserGenerator implements ValueGenerator<User> {

    @Override
    public User generateValue(Session session, Object o) {
        session.setFlushMode(FlushModeType.COMMIT);
        LoggedUserService loggedUserService = LoggedUserServiceImp.getInstance();
        if(loggedUserService==null) return null;
        return session
                .createQuery("from User where email = :username", User.class)
                .setParameter("username", loggedUserService.getUsernameSafe())
                .getSingleResultOrNull();
    }
}
