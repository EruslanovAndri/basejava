import com.urise.webapp.model.*;
import com.urise.webapp.util.ConsoleFormatter;
import java.time.YearMonth;
import java.util.List;

public class ResumeTestData {
    public static void main(String[] args) {
        Resume resume = new Resume("Григорий Кислин");
        String phone = "+7(921) 855-0482";
        resume.addContact(ContactType.PHONE, phone);
        resume.addContact(ContactType.SKYPE, "skype.eruslanov");
        resume.addContact(ContactType.EMAIL, "eruslanov84as@mail.com");

        TextSection objective = new TextSection(
                "Ведущий стажировок и корпоративного обучения" +
                        " по Java Web и Enterprise технологиям");
        resume.addSection(SectionType.OBJECTIVE, List.of(objective));

        TextSection personal = new TextSection(
                "Аналитический склад ума, сильная логика, креативность, " +
                        "инициативность. Пурист кода и архитектуры.");

        resume.addSection(SectionType.PERSONAL, List.of(personal));

        ListSection achievements = new ListSection(
                List.of("Организация команды и успешная реализация Java проектов для сторонних заказчиков:" +
                                "приложения автопарк на стеке Spring Cloud/микросервисы," +
                                "система мониторинга показателей спортсменов на Spring Boot," +
                                "участие в проекте МЭШ на Play-2," +
                                "многомодульный Spring Boot + Vaadin проект для комплексных DIY смет.",
                        "С 2013 года: разработка проектов " +
                                "\"Разработка Web приложения\"," +
                                "\"Java Enterprise\"," +
                                "\"Многомодульный maven. Многопоточность. XML (JAXB/StAX)." +
                                "Веб сервисы (JAX-RS/SOAP). Удаленное взаимодействие (JMS/AKKA). " +
                                "Организация онлайн стажировок и ведение проектов. Более 3500 выпускников.",
                        "Реализация двухфакторной аутентификации для" +
                                "онлайн платформы управления проектами Wrike." +
                                "Интеграция с Twilio, DuoSecurity," +
                                "Google Authenticator, Jira, Zendesk.",
                        "Налаживание процесса разработки и непрерывной интеграции ERP системы River BPM." +
                                "Интеграция с 1С, Bonita BPM, CMIS, LDAP. Разработка приложения управления " +
                                "окружением на стеке: Scala/Play/Anorm/JQuery." +
                                "Разработка SSO аутентификации и" +
                                "авторизации различных ERP модулей, интеграция CIFS/SMB java сервера."));

        resume.addSection(SectionType.ACHIEVEMENTS, List.of(achievements));

        ListSection qualifications = new ListSection(
                List.of("JEE AS: GlassFish (v2.1, v3), OC4J, JBoss, Tomcat, Jetty, WebLogic, WSO2",
                        "Version control: Subversion, Git, Mercury, ClearCase, Perforce",
                        "DB: PostgreSQL(наследование, pgplsql, PL/Python), Redis (Jedis), H2, Oracle,MySQL," +
                                "SQLite, MS SQL, HSQLDB",
                        "Languages: Java, Scala, Python/Jython/PL-Python, JavaScript, Groovy"));

        resume.addSection(SectionType.QUALIFICATIONS, List.of(qualifications));

        BackgroundSection javaOnlineProject = new BackgroundSection(
                new Organization("Java Online Projects", "javaops.ru"),
                List.of(new BackgroundSection.Affiliation(
                        YearMonth.of(2013, 10),
                        null,
                        "Автор проекта.",
                        List.of("Создание, организация и проведение Java онлайн проектов и стажировок.")))
        );

        BackgroundSection wrike = new BackgroundSection(
                new Organization("Wrike", "wrike.com"),
                List.of(new BackgroundSection.Affiliation(
                        YearMonth.of(2014, 10),
                        YearMonth.of(2016, 01),
                        "Старший разработчик (backend)",
                        List.of("Проектирование и разработка онлайн платформы управления проектами Wrike" +
                                        "(Java 8 API, Maven, Spring, MyBatis," +
                                        " Guava, Vaadin, PostgreSQL, Redis). ",
                                "Двухфакторная аутентификация, авторизация по OAuth1, OAuth2, JWT SSO.")
                ))
        );

        BackgroundSection ritCenter = new BackgroundSection(
                new Organization("RIT Center", null),
                List.of(new BackgroundSection.Affiliation(
                        YearMonth.of(2012, 04),
                        YearMonth.of(2014, 10),
                        "Java архитектор",
                        List.of("Организация процесса разработки системы ERP для разных окружений:" +
                                        "релизная политика, версионирование, ведение CI (Jenkins)," +
                                        "миграция базы (кастомизация Flyway), конфигурирование системы" +
                                        "(pgBoucer, Nginx), AAA via SSO.",
                                "Архитектура БД и серверной части системы.",
                                "Разработка интеграционных сервисов: CMIS, BPMN2, 1C (WebServices)," +
                                        "сервисов общего назначения (почта, экспорт в pdf, doc, html).",
                                "Интеграция Alfresco JLAN для online редактирование из браузера" +
                                        "документов MS Office.",
                                "Maven + plugin development, Ant, Apache Commons," +
                                        "Spring security, Spring MVC," +
                                        "Tomcat,WSO2, xcmis, OpenCmis, Bonita, " +
                                        "Python scripting, Unix shell remote" +
                                        "scripting via ssh tunnels, PL/Python.")
                ))
        );

        resume.addSection(SectionType.EXPERIENCE, List.of(javaOnlineProject, wrike, ritCenter));

        BackgroundSection coursera = new BackgroundSection(
                new Organization("Coursera", "coursera.org"),
                List.of(new BackgroundSection.Affiliation(
                        YearMonth.of(2013, 03),
                        YearMonth.of(2013, 05),
                        null,
                        List.of("Functional Programming Principles in Scala' by Martin Odersky")
                ))
        );

        BackgroundSection luxoft = new BackgroundSection(
                new Organization("Luxoft", "luxoft-training.ru"),
                List.of(new BackgroundSection.Affiliation(
                        YearMonth.of(2011, 03),
                        YearMonth.of(2011, 04),
                        null,
                        List.of("Курс Объектно-ориентированный анализ ИС.",
                                "Концептуальное моделирование на UML."
                        )
                ))
        );

        BackgroundSection ifmo = new BackgroundSection(
                new Organization("Санкт-Петербургский национальный исследовательский университет информационных" +
                        " технологий, механики и оптики", "ifmo.ru"),
                List.of(new BackgroundSection.Affiliation(
                                YearMonth.of(1993, 9),
                                YearMonth.of(1996, 7),
                                null,
                                List.of("Аспирантура (программист С, С++)")
                        ),
                        new BackgroundSection.Affiliation(
                        YearMonth.of(1987, 9),
                        YearMonth.of(1993, 7),
                        null,
                        List.of("Инженер (программист Fortran, C)")))
        );

        resume.addSection(SectionType.EDUCATION, List.of(coursera, luxoft, ifmo));
        System.out.println(ConsoleFormatter.format(resume));
    }
}