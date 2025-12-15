package Diadoc.Api;

import Diadoc.Api.auth.AuthManager;
import Diadoc.Api.auth.SimpleAuthenticateClient;
import Diadoc.Api.counteragent.CounteragentClient;
import Diadoc.Api.department.DepartmentClient;
import Diadoc.Api.docflow.DocflowClient;
import Diadoc.Api.document.DocumentClient;
import Diadoc.Api.documentType.DocumentTypeClient;
import Diadoc.Api.documentWorkflow.DocumentWorkflowClient;
import Diadoc.Api.employee.EmployeeClient;
import Diadoc.Api.employeePowersOfAttorney.EmployeePowerOfAttorneyClient;
import Diadoc.Api.events.EventsClient;
import Diadoc.Api.generateTitle.GenerateClient;
import Diadoc.Api.httpClient.DiadocHttpClient;
import Diadoc.Api.message.MessageClient;
import Diadoc.Api.organizations.OrganizationClient;
import Diadoc.Api.parse.ParseClient;
import Diadoc.Api.powersOfAttorney.PowerOfAttorneyClient;
import Diadoc.Api.print.PrintFormClient;
import Diadoc.Api.shelf.ShelfClient;
import Diadoc.Api.sign.SignClient;
import Diadoc.Api.template.TemplateClient;
import Diadoc.Api.user.UserClient;
import org.apache.http.HttpHost;
import org.jetbrains.annotations.Nullable;

/**
 * Главный класс Diadoc API.
 *
 * Пример использования (авторизация по логину/паролю):
 * <pre>
 * // Создаём API клиент
 * DiadocApi api = new DiadocApi("your-api-key", "https://diadoc-api.kontur.ru");
 *
 * // Авторизуемся
 * api.getSimpleAuthClient().authenticate("login@example.com", "password");
 *
 * // Получаем организации
 * var orgs = api.getOrganizationClient().getMyOrganizations();
 * for (var org : orgs.getOrganizationsList()) {
 *     System.out.println(org.getFullName());
 * }
 * </pre>
 */
public class DiadocApi {

    protected final DiadocHttpClient diadocHttpClient;

    // Клиенты
    private final SimpleAuthenticateClient simpleAuthClient;
    private final AuthManager authManager;
    private final OrganizationClient organizationClient;
    private final DepartmentClient departmentClient;
    private final EmployeeClient employeeClient;
    private final UserClient userClient;
    private final CounteragentClient counteragentClient;
    private final GenerateClient generateClient;
    private final ShelfClient shelfClient;
    private final MessageClient messageClient;
    private final TemplateClient templateClient;
    private final DocumentClient documentClient;
    private final EventsClient eventsClient;
    private final ParseClient parseClient;
    private final PrintFormClient printFormClient;
    private final SignClient signClient;
    private final DocumentTypeClient documentTypeClient;
    private final DocflowClient docflowClient;
    private final PowerOfAttorneyClient powerOfAttorneyClient;
    private final EmployeePowerOfAttorneyClient employeePowerOfAttorneyClient;
    private final DocumentWorkflowClient documentWorkflowClient;

    /**
     * Создать API с указанием API ключа и URL
     */
    public DiadocApi(String apiClientId, String url) {
        this(apiClientId, url, null, null);
    }

    /**
     * Создать API с прокси и настройками соединения
     */
    public DiadocApi(String apiClientId, String url,
                     @Nullable HttpHost proxyHost,
                     @Nullable ConnectionSettings connectionSettings) {
        this(new DiadocHttpClient(apiClientId, url, proxyHost, connectionSettings));
    }

    /**
     * Создать API с кастомным HTTP клиентом
     */
    public DiadocApi(DiadocHttpClient diadocHttpClient) {
        if (diadocHttpClient == null) {
            throw new IllegalArgumentException("diadocHttpClient cannot be null");
        }

        this.diadocHttpClient = diadocHttpClient;

        // Инициализируем клиенты
        this.simpleAuthClient = new SimpleAuthenticateClient(diadocHttpClient);
        this.authManager = new AuthManager(diadocHttpClient);
        this.organizationClient = new OrganizationClient(diadocHttpClient);
        this.departmentClient = new DepartmentClient(diadocHttpClient);
        this.employeeClient = new EmployeeClient(diadocHttpClient);
        this.userClient = new UserClient(diadocHttpClient);
        this.counteragentClient = new CounteragentClient(diadocHttpClient);
        this.generateClient = new GenerateClient(diadocHttpClient);
        this.shelfClient = new ShelfClient(diadocHttpClient);
        this.messageClient = new MessageClient(diadocHttpClient);
        this.templateClient = new TemplateClient(diadocHttpClient);
        this.documentClient = new DocumentClient(diadocHttpClient);
        this.eventsClient = new EventsClient(diadocHttpClient);
        this.parseClient = new ParseClient(diadocHttpClient);
        this.printFormClient = new PrintFormClient(diadocHttpClient);
        this.signClient = new SignClient(diadocHttpClient);
        this.documentTypeClient = new DocumentTypeClient(diadocHttpClient);
        this.docflowClient = new DocflowClient(diadocHttpClient);
        this.powerOfAttorneyClient = new PowerOfAttorneyClient(diadocHttpClient);
        this.employeePowerOfAttorneyClient = new EmployeePowerOfAttorneyClient(diadocHttpClient);
        this.documentWorkflowClient = new DocumentWorkflowClient(diadocHttpClient);
    }

    // === Клиенты авторизации ===

    /**
     * Простой клиент авторизации (логин/пароль, без КриптоПро)
     */
    public SimpleAuthenticateClient getSimpleAuthClient() {
        return simpleAuthClient;
    }

    /**
     * @deprecated Используйте {@link #getSimpleAuthClient()} для авторизации по логину/паролю
     */
    @Deprecated
    public AuthManager getAuthManager() {
        return authManager;
    }

    // === Клиенты API ===

    public OrganizationClient getOrganizationClient() {
        return organizationClient;
    }

    public DepartmentClient getDepartmentClient() {
        return departmentClient;
    }

    public EmployeeClient getEmployeeClient() {
        return employeeClient;
    }

    public UserClient getUserClient() {
        return userClient;
    }

    public CounteragentClient getCounteragentClient() {
        return counteragentClient;
    }

    public GenerateClient getGenerateClient() {
        return generateClient;
    }

    public ShelfClient getShelfClient() {
        return shelfClient;
    }

    public MessageClient getMessageClient() {
        return messageClient;
    }

    public TemplateClient getTemplateClient() {
        return templateClient;
    }

    /**
     * @deprecated Используйте {@link #getTemplateClient()}
     */
    @Deprecated
    public TemplateClient templateClient() {
        return templateClient;
    }

    public DocumentClient getDocumentClient() {
        return documentClient;
    }

    public EventsClient getEventsClient() {
        return eventsClient;
    }

    public ParseClient getParseClient() {
        return parseClient;
    }

    public PrintFormClient getPrintFormClient() {
        return printFormClient;
    }

    public SignClient getSignClient() {
        return signClient;
    }

    public DocumentTypeClient getDocumentTypeClient() {
        return documentTypeClient;
    }

    public DocflowClient getDocflowClient() {
        return docflowClient;
    }

    public PowerOfAttorneyClient getPowerOfAttorneyClient() {
        return powerOfAttorneyClient;
    }

    public EmployeePowerOfAttorneyClient getEmployeePowerOfAttorneyClient() {
        return employeePowerOfAttorneyClient;
    }

    public DocumentWorkflowClient getDocumentWorkflowClient() {
        return documentWorkflowClient;
    }

    /**
     * @deprecated Используйте {@link #getDocumentWorkflowClient()}
     */
    @Deprecated
    public DocumentWorkflowClient gDocumentWorkflowClient() {
        return documentWorkflowClient;
    }

    /**
     * Получить HTTP клиент (для низкоуровневого доступа)
     */
    public DiadocHttpClient getDiadocHttpClient() {
        return diadocHttpClient;
    }

    /**
     * Установить информацию о решении
     */
    public void setSolutionInfo(String solutionInfo) {
        diadocHttpClient.setSolutionInfo(solutionInfo);
    }
}