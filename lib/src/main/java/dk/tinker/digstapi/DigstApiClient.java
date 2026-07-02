package dk.tinker.digstapi;

import dk.tinker.digstapi.client.api.AccessRequestsApi;
import dk.tinker.digstapi.client.api.AccessesApi;
import dk.tinker.digstapi.client.api.AuthorizationServerApi;
import dk.tinker.digstapi.client.api.BulkReceiptsApi;
import dk.tinker.digstapi.client.api.CitizenLookupApi;
import dk.tinker.digstapi.client.api.ContactGroupsApi;
import dk.tinker.digstapi.client.api.ContactPointsApi;
import dk.tinker.digstapi.client.api.ContactSubscriptionsApi;
import dk.tinker.digstapi.client.api.ContactsApi;
import dk.tinker.digstapi.client.api.ContactsSubscriptionVerificationApi;
import dk.tinker.digstapi.client.api.DirectPrivilegesApi;
import dk.tinker.digstapi.client.api.DocumentsApi;
import dk.tinker.digstapi.client.api.EventsApi;
import dk.tinker.digstapi.client.api.ExemptionsApi;
import dk.tinker.digstapi.client.api.FilesApi;
import dk.tinker.digstapi.client.api.FoldersApi;
import dk.tinker.digstapi.client.api.IdentitiesApi;
import dk.tinker.digstapi.client.api.IdentityGroupsApi;
import dk.tinker.digstapi.client.api.MailboxesApi;
import dk.tinker.digstapi.client.api.MeMosApi;
import dk.tinker.digstapi.client.api.MeMosBulkApi;
import dk.tinker.digstapi.client.api.MessagesApi;
import dk.tinker.digstapi.client.api.OrganisationLookupInfoApi;
import dk.tinker.digstapi.client.api.OrganisationSubscriptionsApi;
import dk.tinker.digstapi.client.api.OrganisationSystemsApi;
import dk.tinker.digstapi.client.api.OrganisationsApi;
import dk.tinker.digstapi.client.api.PrivilegeTypesApi;
import dk.tinker.digstapi.client.api.ReceiptsApi;
import dk.tinker.digstapi.client.api.SessionManagementEndpointApi;
import dk.tinker.digstapi.client.api.SettingsApi;
import dk.tinker.digstapi.client.api.SshPublicKeyApi;
import dk.tinker.digstapi.client.api.StandardSystemTemplatesApi;
import dk.tinker.digstapi.client.api.SystemFetchesApi;
import dk.tinker.digstapi.client.api.TenantsApi;
import dk.tinker.digstapi.client.api.UnreadApi;
import dk.tinker.digstapi.client.api.UserConsentEndpointsApi;
import dk.tinker.digstapi.client.api.ValidationsApi;
import dk.tinker.digstapi.client.api.VerificationsApi;
import dk.tinker.digstapi.client.invoker.ApiClient;

import java.util.function.Supplier;

/**
 * Single configured entry point to every Digital Post API resource. Wraps the generated
 * {@link ApiClient} (base URL + auth) and hands out one typed *Api instance per API tag.
 */
public final class DigstApiClient {

    public static final String DEFAULT_BASE_URI = "https://test.digitalpost.dk/apis/v1";

    private final ApiClient apiClient;

    private DigstApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public static DigstApiClient create() {
        return create(DEFAULT_BASE_URI);
    }

    public static DigstApiClient create(String baseUri) {
        ApiClient client = new ApiClient();
        client.setBasePath(baseUri);
        return new DigstApiClient(client);
    }

    public static DigstApiClient wrap(ApiClient apiClient) {
        return new DigstApiClient(apiClient);
    }

    /** Sets a static bearer token (see the {@code bearer-key} security scheme in the spec). */
    public DigstApiClient withBearerToken(String token) {
        apiClient.setRequestInterceptor(builder -> builder.header("Authorization", "Bearer " + token));
        return this;
    }

    /** Sets a bearer token supplier, invoked fresh on every request (e.g. after OAuth refresh). */
    public DigstApiClient withBearerToken(Supplier<String> tokenSupplier) {
        apiClient.setRequestInterceptor(builder -> builder.header("Authorization", "Bearer " + tokenSupplier.get()));
        return this;
    }

    public ApiClient apiClient() {
        return apiClient;
    }

    public AccessRequestsApi accessRequests() {
        return new AccessRequestsApi(apiClient);
    }

    public AccessesApi accesses() {
        return new AccessesApi(apiClient);
    }

    public AuthorizationServerApi authorizationServer() {
        return new AuthorizationServerApi(apiClient);
    }

    public BulkReceiptsApi bulkReceipts() {
        return new BulkReceiptsApi(apiClient);
    }

    public CitizenLookupApi citizenLookup() {
        return new CitizenLookupApi(apiClient);
    }

    public ContactGroupsApi contactGroups() {
        return new ContactGroupsApi(apiClient);
    }

    public ContactPointsApi contactPoints() {
        return new ContactPointsApi(apiClient);
    }

    public ContactSubscriptionsApi contactSubscriptions() {
        return new ContactSubscriptionsApi(apiClient);
    }

    public ContactsApi contacts() {
        return new ContactsApi(apiClient);
    }

    public ContactsSubscriptionVerificationApi contactsSubscriptionVerification() {
        return new ContactsSubscriptionVerificationApi(apiClient);
    }

    public DirectPrivilegesApi directPrivileges() {
        return new DirectPrivilegesApi(apiClient);
    }

    public DocumentsApi documents() {
        return new DocumentsApi(apiClient);
    }

    public EventsApi events() {
        return new EventsApi(apiClient);
    }

    public ExemptionsApi exemptions() {
        return new ExemptionsApi(apiClient);
    }

    public FilesApi files() {
        return new FilesApi(apiClient);
    }

    public FoldersApi folders() {
        return new FoldersApi(apiClient);
    }

    public IdentitiesApi identities() {
        return new IdentitiesApi(apiClient);
    }

    public IdentityGroupsApi identityGroups() {
        return new IdentityGroupsApi(apiClient);
    }

    public MailboxesApi mailboxes() {
        return new MailboxesApi(apiClient);
    }

    public MeMosApi memos() {
        return new MeMosApi(apiClient);
    }

    public MeMosBulkApi memosBulk() {
        return new MeMosBulkApi(apiClient);
    }

    public MessagesApi messages() {
        return new MessagesApi(apiClient);
    }

    public OrganisationLookupInfoApi organisationLookupInfo() {
        return new OrganisationLookupInfoApi(apiClient);
    }

    public OrganisationSubscriptionsApi organisationSubscriptions() {
        return new OrganisationSubscriptionsApi(apiClient);
    }

    public OrganisationSystemsApi organisationSystems() {
        return new OrganisationSystemsApi(apiClient);
    }

    public OrganisationsApi organisations() {
        return new OrganisationsApi(apiClient);
    }

    public PrivilegeTypesApi privilegeTypes() {
        return new PrivilegeTypesApi(apiClient);
    }

    public ReceiptsApi receipts() {
        return new ReceiptsApi(apiClient);
    }

    public SessionManagementEndpointApi sessionManagement() {
        return new SessionManagementEndpointApi(apiClient);
    }

    public SettingsApi settings() {
        return new SettingsApi(apiClient);
    }

    public SshPublicKeyApi sshPublicKey() {
        return new SshPublicKeyApi(apiClient);
    }

    public StandardSystemTemplatesApi standardSystemTemplates() {
        return new StandardSystemTemplatesApi(apiClient);
    }

    public SystemFetchesApi systemFetches() {
        return new SystemFetchesApi(apiClient);
    }

    public TenantsApi tenants() {
        return new TenantsApi(apiClient);
    }

    public UnreadApi unread() {
        return new UnreadApi(apiClient);
    }

    public UserConsentEndpointsApi userConsentEndpoints() {
        return new UserConsentEndpointsApi(apiClient);
    }

    public ValidationsApi validations() {
        return new ValidationsApi(apiClient);
    }

    public VerificationsApi verifications() {
        return new VerificationsApi(apiClient);
    }
}
