import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

interface ExternalApi { String getData(); }
class MyService {
    private ExternalApi externalApi;
    MyService(ExternalApi externalApi) { this.externalApi = externalApi; }
    void fetchData() { externalApi.getData(); }
}
class VerifyingInteractionsTest {
    @Test
    void testVerifyInteraction() {
        ExternalApi mockApi = mock(ExternalApi.class);
        MyService service = new MyService(mockApi);
        service.fetchData();
        verify(mockApi).getData();
    }
}
