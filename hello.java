class Hello
{
  public static void main(String a[] )
  {
    int num = 10;
    String name = "Duy";
    String name2 = new String("Duy");
    char c = 'A';
    byte b = 10000;
    System.out.println(name2 ==name);
    System.out.println(name2.equals(name));
    System.out.println("Hello World"+ " " + name + " " + num);
  }
}
