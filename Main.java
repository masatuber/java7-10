public class Main {
  public static void main(String[] args) {
    new A();
  }
  
  public class B extends A {
    @Override
    public void hello() { // 同じシグネチャでOK（オーバーライド）
      System.out.println("B");
    }
  }
}
