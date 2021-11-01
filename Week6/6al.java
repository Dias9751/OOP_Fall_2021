class TestStackOfIntegers {
    public static void main(String[] args) {
      StackOfIntegers stack = new StackOfIntegers(5);     // этот класс находится в 6bl.java, но может быть использован здесь
      
      for (int i = 0; i < 10; i++)
        stack.push(i);
      
      while (!stack.empty())
        System.out.print(stack.pop() + " ");  
    }
  }