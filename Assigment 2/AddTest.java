import org.junit.*;
public class AddTest{
    @Test
    public void TestforAdd(){
        Add add_var= new Add();
        Assert.assertEquals(7, add_var.addNumbers(3,4));

    }
}