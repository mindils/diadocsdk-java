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

public class DiadocApi {
    protected final DiadocHttpClient diadocHttpClient;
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

    public DiadocApi(String apiClientId, String url) {
        this(apiClientId, url, (HttpHost)null, (ConnectionSettings)null);
    }

    public DiadocApi(String apiClientId, String url, @Nullable HttpHost proxyHost, @Nullable ConnectionSettings connectionSettings) {
        this(new DiadocHttpClient(apiClientId, url, proxyHost, connectionSettings));
    }

    public DiadocApi(DiadocHttpClient diadocHttpClient) {
        if (diadocHttpClient == null) {
            throw new IllegalArgumentException("diadocHttpClient cannot be null");
        }
        this.diadocHttpClient = diadocHttpClient;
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


    /**
     * Установить токен авторизации напрямую
     * @param authToken токен авторизации
     */
    public void setAuthToken(String authToken) {
        if (authToken == null || authToken.isEmpty()) {
            throw new IllegalArgumentException("authToken cannot be null or empty");
        }
        this.diadocHttpClient.setCredentials(authToken);
    }

    /**
     * Получить текущий токен авторизации
     * @return токен или null если не авторизован
     */
    public String getAuthToken() {
        return this.diadocHttpClient.getAuthToken();
    }

    /**
     * Проверить, авторизован ли клиент
     * @return true если авторизован
     */
    public boolean isAuthenticated() {
        return this.diadocHttpClient.isAuthenticated();
    }

    public SimpleAuthenticateClient getSimpleAuthClient() {
        return this.simpleAuthClient;
    }

    @Deprecated
    public AuthManager getAuthManager() {
        return this.authManager;
    }

    public OrganizationClient getOrganizationClient() {
        return this.organizationClient;
    }

    public DepartmentClient getDepartmentClient() {
        return this.departmentClient;
    }

    public EmployeeClient getEmployeeClient() {
        return this.employeeClient;
    }

    public UserClient getUserClient() {
        return this.userClient;
    }

    public CounteragentClient getCounteragentClient() {
        return this.counteragentClient;
    }

    public GenerateClient getGenerateClient() {
        return this.generateClient;
    }

    public ShelfClient getShelfClient() {
        return this.shelfClient;
    }

    public MessageClient getMessageClient() {
        return this.messageClient;
    }

    public TemplateClient getTemplateClient() {
        return this.templateClient;
    }

    @Deprecated
    public TemplateClient templateClient() {
        return this.templateClient;
    }

    public DocumentClient getDocumentClient() {
        return this.documentClient;
    }

    public EventsClient getEventsClient() {
        return this.eventsClient;
    }

    public ParseClient getParseClient() {
        return this.parseClient;
    }

    public PrintFormClient getPrintFormClient() {
        return this.printFormClient;
    }

    public SignClient getSignClient() {
        return this.signClient;
    }

    public DocumentTypeClient getDocumentTypeClient() {
        return this.documentTypeClient;
    }

    public DocflowClient getDocflowClient() {
        return this.docflowClient;
    }

    public PowerOfAttorneyClient getPowerOfAttorneyClient() {
        return this.powerOfAttorneyClient;
    }

    public EmployeePowerOfAttorneyClient getEmployeePowerOfAttorneyClient() {
        return this.employeePowerOfAttorneyClient;
    }

    public DocumentWorkflowClient getDocumentWorkflowClient() {
        return this.documentWorkflowClient;
    }

    @Deprecated
    public DocumentWorkflowClient gDocumentWorkflowClient() {
        return this.documentWorkflowClient;
    }

    public DiadocHttpClient getDiadocHttpClient() {
        return this.diadocHttpClient;
    }

    public void setSolutionInfo(String solutionInfo) {
        this.diadocHttpClient.setSolutionInfo(solutionInfo);
    }
}