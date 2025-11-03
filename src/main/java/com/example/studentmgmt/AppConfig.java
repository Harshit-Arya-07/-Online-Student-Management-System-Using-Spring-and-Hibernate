package com.example.studentmgmt;

import com.example.studentmgmt.dao.CourseDAO;
import com.example.studentmgmt.dao.CourseDAOImpl;
import com.example.studentmgmt.dao.PaymentDAO;
import com.example.studentmgmt.dao.PaymentDAOImpl;
import com.example.studentmgmt.dao.StudentDAO;
import com.example.studentmgmt.dao.StudentDAOImpl;
import com.example.studentmgmt.service.CourseService;
import com.example.studentmgmt.service.FeeService;
import com.example.studentmgmt.service.PaymentService;
import com.example.studentmgmt.service.StudentService;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
@EnableTransactionManagement
public class AppConfig {

    @Bean
    public DataSource dataSource() {
        // Read from env vars with sensible defaults
        String url = System.getenv().getOrDefault("DB_URL", "jdbc:h2:mem:studentdb;DB_CLOSE_DELAY=-1;MODE=MySQL");
        String username = System.getenv().getOrDefault("DB_USERNAME", "sa");
        String password = System.getenv().getOrDefault("DB_PASSWORD", "");
        String driver = System.getenv().getOrDefault("DB_DRIVER", url.startsWith("jdbc:mysql") ? "com.mysql.cj.jdbc.Driver" : "org.h2.Driver");

        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setDriverClassName(driver);
        ds.setUrl(url);
        ds.setUsername(username);
        ds.setPassword(password);
        return ds;
    }

    @Bean
    public LocalSessionFactoryBean sessionFactory(DataSource dataSource) {
        LocalSessionFactoryBean factoryBean = new LocalSessionFactoryBean();
        factoryBean.setDataSource(dataSource);
        factoryBean.setPackagesToScan("com.example.studentmgmt.model");
        Properties props = new Properties();
        String url = System.getenv().getOrDefault("DB_URL", "jdbc:h2:mem:studentdb;DB_CLOSE_DELAY=-1;MODE=MySQL");
        String dialect = url.startsWith("jdbc:mysql") ? "org.hibernate.dialect.MySQL8Dialect" : "org.hibernate.dialect.H2Dialect";
        props.setProperty("hibernate.dialect", dialect);
        props.setProperty("hibernate.show_sql", System.getenv().getOrDefault("HIBERNATE_SHOW_SQL", "true"));
        props.setProperty("hibernate.format_sql", "true");
        props.setProperty("hibernate.hbm2ddl.auto", System.getenv().getOrDefault("HIBERNATE_DDL_AUTO", "update"));
        props.setProperty("hibernate.current_session_context_class", "org.springframework.orm.hibernate5.SpringSessionContext");
        factoryBean.setHibernateProperties(props);
        return factoryBean;
    }

    @Bean
    public HibernateTransactionManager transactionManager(SessionFactory sessionFactory) {
        return new HibernateTransactionManager(sessionFactory);
    }

    // DAOs
    @Bean
    public StudentDAO studentDAO(SessionFactory sessionFactory) {
        return new StudentDAOImpl(sessionFactory);
    }

    @Bean
    public CourseDAO courseDAO(SessionFactory sessionFactory) {
        return new CourseDAOImpl(sessionFactory);
    }

    @Bean
    public PaymentDAO paymentDAO(SessionFactory sessionFactory) {
        return new PaymentDAOImpl(sessionFactory);
    }

    // Services
    @Bean
    public StudentService studentService(StudentDAO studentDAO, CourseDAO courseDAO) {
        return new StudentService(studentDAO, courseDAO);
    }

    @Bean
    public CourseService courseService(CourseDAO courseDAO) {
        return new CourseService(courseDAO);
    }

    @Bean
    public FeeService feeService(StudentDAO studentDAO, PaymentDAO paymentDAO) {
        return new FeeService(studentDAO, paymentDAO);
    }

    @Bean
    public PaymentService paymentService(PaymentDAO paymentDAO) {
        return new PaymentService(paymentDAO);
    }
}
