import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

interface ExternalApi { String getData(); }
class MyService {
    private ExternalApi externalApi;
    MyService(ExternalApi externalApi) { this.externalApi = externalApi; }
    String fetchData() { return externalApi.getData(); }
}
class MockingStubbingTest {
    @Test
    void testMockingAndStubbing() {
        ExternalApi mockApi = mock(ExternalApi.class);
        when(mockApi.getData()).thenReturn("Mock Data");
        MyService service = new MyService(mockApi);
        assertEquals("Mock Data", service.fetchData());
    }
}
