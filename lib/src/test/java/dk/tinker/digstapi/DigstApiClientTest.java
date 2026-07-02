package dk.tinker.digstapi;

import org.junit.jupiter.api.Test;

import java.net.http.HttpRequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class DigstApiClientTest {

    @Test
    void defaultBaseUriIsTestEnvironment() {
        DigstApiClient client = DigstApiClient.create();
        assertEquals("https://test.digitalpost.dk/apis/v1", DigstApiClient.DEFAULT_BASE_URI);
        assertNotNull(client.mailboxes());
    }

    @Test
    void withBearerTokenAddsAuthorizationHeader() {
        DigstApiClient client = DigstApiClient.create().withBearerToken("my-token");

        HttpRequest.Builder builder = HttpRequest.newBuilder().uri(java.net.URI.create("https://example.org"));
        client.apiClient().getRequestInterceptor().accept(builder);

        HttpRequest request = builder.GET().build();
        assertEquals("Bearer my-token", request.headers().firstValue("Authorization").orElseThrow());
    }

    @Test
    void exposesEveryApiTag() {
        DigstApiClient client = DigstApiClient.create();

        assertNotNull(client.accessRequests());
        assertNotNull(client.accesses());
        assertNotNull(client.authorizationServer());
        assertNotNull(client.bulkReceipts());
        assertNotNull(client.citizenLookup());
        assertNotNull(client.contactGroups());
        assertNotNull(client.contactPoints());
        assertNotNull(client.contactSubscriptions());
        assertNotNull(client.contacts());
        assertNotNull(client.contactsSubscriptionVerification());
        assertNotNull(client.directPrivileges());
        assertNotNull(client.documents());
        assertNotNull(client.events());
        assertNotNull(client.exemptions());
        assertNotNull(client.files());
        assertNotNull(client.folders());
        assertNotNull(client.identities());
        assertNotNull(client.identityGroups());
        assertNotNull(client.mailboxes());
        assertNotNull(client.memos());
        assertNotNull(client.memosBulk());
        assertNotNull(client.messages());
        assertNotNull(client.organisationLookupInfo());
        assertNotNull(client.organisationSubscriptions());
        assertNotNull(client.organisationSystems());
        assertNotNull(client.organisations());
        assertNotNull(client.privilegeTypes());
        assertNotNull(client.receipts());
        assertNotNull(client.sessionManagement());
        assertNotNull(client.settings());
        assertNotNull(client.sshPublicKey());
        assertNotNull(client.standardSystemTemplates());
        assertNotNull(client.systemFetches());
        assertNotNull(client.tenants());
        assertNotNull(client.unread());
        assertNotNull(client.userConsentEndpoints());
        assertNotNull(client.validations());
        assertNotNull(client.verifications());
    }
}
