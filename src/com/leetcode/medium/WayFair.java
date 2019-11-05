package com.leetcode.medium;

public class WayFair
{
    String[] str;

    public WayFair(String[] str)
    {
        this.str = str;
    }
    public static void main(String [] arg)
    {
//		String[] str ={" "};
//		String[] str = {"+6b25","+10b20","-2b25","-b10","+2b","-b3","+50","-19"};
        String[] str = {"+6b25", "+50", "-2b25","+10b20","-50"};
        WayFair obj = new WayFair(str);
        int result = obj.Calculate_lbs();
        System.out.println("Number of lbs: "+result);
    }

    public int Calculate_lbs()
    {
        int result = 0;
        int numOfBoxes = 0;
        int numOfLbs = 0;
        for(int i=0; i<str.length; i++)
        {
            String rawData = str[i].toString();
            char firstchar = rawData.charAt(0);

            if((firstchar == '+' || firstchar=='-') && rawData.indexOf('b') > -1)
            {
                String boxes = rawData.substring(1, rawData.indexOf('b')).trim();
                String lbs = rawData.substring(rawData.indexOf('b')+1).trim();

//				System.out.println("boxes: "+boxes+" "+boxes.length());
//				System.out.println("lbs: "+lbs+" "+lbs.length());

                //Finding Number of boxes.
                if(boxes.length() > 0)
                {
                    char[] ch = boxes.toCharArray();

                    int box=0;
                    for(int j=0; j<ch.length; j++)
                    {
                        int temp = ch[j] - '0';
                        box = box * 10 +temp;
                    }
                    numOfBoxes = box;
                }
                else
                {
                    numOfBoxes=1;
                }
//				System.out.println("lbs: "+lbs+" "+lbs.length());

                //Finding lbs.
                if(lbs.length() > 0)
                {
                    char[] ch2 = lbs.toCharArray();

                    int lb=0;
                    for(int j=0; j<ch2.length; j++)
                    {
                        int temp = ch2[j] - '0';
                        lb = lb * 10 +temp;
                    }
                    numOfLbs = lb;
                }
                else
                    numOfLbs = 1;

                if(firstchar=='+')
                    result += (numOfBoxes * numOfLbs);
                else
                    result -= (numOfBoxes * numOfLbs);

                System.out.println("result: "+result);

            }
            else if((rawData.indexOf('b') < 0) && (firstchar == '+' || firstchar=='-'))
            {
                //This section with work on values like +50, -50

                String lbs = rawData.substring(1, rawData.length()).trim();
                char[] value =lbs.toCharArray();
                int lb=0;

                for(int j=0; j<value.length; j++)
                {
                    int temp = value[j] - '0';
                    lb = lb * 10 +temp;
                }
                numOfLbs = lb;

                if(firstchar=='+')
                    result += numOfLbs;
                else
                    result -= numOfLbs;

                System.out.println("result: "+result);
            }
            else
            {
                System.out.println("Invalid entry @ index "+i);
            }
        }
        return result;
    }
}

