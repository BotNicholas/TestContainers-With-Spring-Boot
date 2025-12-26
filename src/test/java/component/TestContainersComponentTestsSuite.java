package component;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        UsersComponentTest.class,
})
public class TestContainersComponentTestsSuite {
}
