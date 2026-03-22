class CoreLogic {
    protected void performDefaultTask() { System.out.println("Core task"); }
}
class CustomLogic extends CoreLogic {
    void doTask() { performDefaultTask(); }
}
public class FragileBaseClass {
    public static void main(String[] args) { new CustomLogic().doTask(); }
}