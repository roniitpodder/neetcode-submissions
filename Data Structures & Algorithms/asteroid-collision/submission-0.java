class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack=new Stack<>();
        for(int i:asteroids){
            while(!stack.isEmpty() && stack.peek()>0 && i<0 && stack.peek()<-i)
                stack.pop();
            if(stack.isEmpty() || i>0 || stack.peek()<0) stack.push(i);
            else if(stack.peek()==-i) stack.pop();
        }
        int[] a = new int[stack.size()];
        int i = 0;
        for(int x : stack)
            a[i++] = x;
        return a;
    }
}