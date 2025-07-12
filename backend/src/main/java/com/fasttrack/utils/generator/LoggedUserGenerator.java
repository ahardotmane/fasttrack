package com.fasttrack.utils.generator;


import com.fasttrack.entities.auth.User;
import com.fasttrack.services.LoggedUserService;
import com.fasttrack.services.imp.LoggedUserServiceImp;
import org.hibernate.Session;
import org.hibernate.tuple.ValueGenerator;


/**
 * Generate a User for hibernate to audit the creator or updater of an entity
 * @author medam
 */
public class LoggedUserGenerator implements ValueGenerator<User> {
    private static LoggedUserService loggedUserGenerator = LoggedUserServiceImp.getInstance();

    @Override
    public User generateValue(Session session, Object o) {
        return session
                .createQuery("from User where username = :username", User.class)
                .setParameter("username", loggedUserGenerator.getUsernameSafe())
                .getSingleResultOrNull();
    }
}
