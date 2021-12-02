//Complete this code or write your own from scratch
import java.util.*;
import java.io.*;

class Solution1{
	public static void main(String []argh)
	{
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		Scanner in = new Scanner(System.in);
		Integer n=in.nextInt();
		in.nextLine();
		for(int i=0;i<n;i++)
		{
			String name=in.nextLine();
			int phone=in.nextInt();
			in.nextLine();
			map.put(name, phone);
		}

        Set<Map.Entry<String, Integer>> entrySet = map.entrySet();

		Integer cnt =0;
		while(in.hasNext())
		{
			String s = in.nextLine();
			
			for (Map.Entry<String, Integer> iterator : entrySet){

				String t = iterator.getKey();

				if (t.equals(s)) System.out.println(iterator.getKey() + "=" + iterator.getValue());
				else cnt++;

			}

			if (cnt == n) System.out.println("Not found");
			cnt =0;
		}
	}
}

//entrySet().stream().findFirst().get().getKey()