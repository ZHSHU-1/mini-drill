import java.util.Scanner;

public class SimpleDrill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word1 = "apple 苹果";
        String word2 = "cat 哈基米";
        String word3 = "banana 香蕉";
        String word4 = "pear 梨";
        String word5 = "dog 狗";
        System.out.println("欢迎来到简单单词记忆测试！");
        System.out.println("=================================");
        int count = 0;
        while (true) {
            if (count == 3) {
                count = 0;
            }
            String line;
            if (count == 0) {
                line = word1;
            } else if (count == 1) {
                line = word2;
            } else if (count == 2) {
                line = word3;
            } else if (count == 3) {
                line = word4;
            } else {
                line = word5;
            }
            count ++;
            int space = line.indexOf(' ');
            String english = line.substring(0, space);
            String chinese = line.substring(space + 1);
            System.out.println("中文意思" + chinese);

            int score = 0;

            for(int chance = 1; chance <=3; chance++){
                System.out.println("请输入英文单词：");
                String answer = sc.nextLine();
                if(answer.equals(english)){
                    score = (4 - chance) * 10;
                    System.out.println("回答正确！得分：" + score + "。");
                    break;
                }else{
                    System.out.println("回答错误！还有：" + (3 - chance) + "次机会。");
                }
            }
            if (score == 0){
                System.out.println("正确答案是：" + english + "。");
            }
            System.out.println("是否继续下一轮？（y/n）");
            String yn = sc.nextLine();
            if (yn.equals("n")){
                break;
            }
        }
        System.out.println("再见！");
    }
}
