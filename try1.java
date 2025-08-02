import java.util.Scanner; // 1. 导入Scanner类

public class try1 {
    public static void main(String[] args) {
        // 2. 创建一个Scanner对象，关联标准输入流 System.in
        Scanner scanner = new Scanner(System.in);

      // --- 读取字符串 ---
        System.out.print("请输入您的名字: ");
        String name = scanner.nextLine(); // 读取一整行文本

        // --- 读取整数 ---
        System.out.print("请输入您的年龄: ");
        int age = scanner.nextInt(); // 读取一个整数

        // --- 读取浮点数 ---
        System.out.print("请输入您的薪水: ");
        double salary = scanner.nextDouble(); // 读取一个双精度浮点数

        // **重要提示：一个常见的陷阱**
        // 当你使用 nextInt() 或 nextDouble() 后，紧接着要使用 nextLine() 时，
        // 需要额外加一个 scanner.nextLine() 来消耗掉之前输入数字后留下的换行符。
        scanner.nextLine(); // 消耗掉上面输入薪水后留下的换行符

        System.out.print("请输入您的座右铭: ");
        String motto = scanner.nextLine();

        // --- 输出结果 ---
        System.out.println("\n--- 输入信息确认 ---");
        System.out.println("名字: " + name);
        System.out.println("年龄: " + age);
        System.out.println("薪水: " + salary);
        System.out.println("座右铭: " + motto);

        // 4. 关闭scanner对象，这是一个好习惯
        scanner.close();
    }
}